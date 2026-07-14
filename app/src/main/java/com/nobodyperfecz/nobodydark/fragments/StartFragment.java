package com.nobodyperfecz.nobodydark.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import com.nobodyperfecz.nobodydark.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

public class StartFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_start, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView description = view.findViewById(R.id.start_description);
        description.setText(
                HtmlCompat.fromHtml(
                        getString(R.string.home_description), HtmlCompat.FROM_HTML_MODE_LEGACY));

        TextView iconCount = view.findViewById(R.id.start_icon_count);
        iconCount.setText(String.valueOf(countIcons()));

        view.findViewById(R.id.start_donate)
                .setOnClickListener(
                        v -> {
                            try {
                                startActivity(
                                        new Intent(
                                                Intent.ACTION_VIEW,
                                                Uri.parse(getString(R.string.start_donate_url))));
                            } catch (ActivityNotFoundException e) {
                                // No browser installed — nothing to do.
                            }
                        });

        computeCoverage(view);
    }

    /**
     * Shows what percentage of the launcher apps installed on this device are themed by the pack —
     * the same appfilter-vs-installed-apps diff the icon request feature uses.
     */
    private void computeCoverage(@NonNull View view) {
        View tile = view.findViewById(R.id.start_coverage);
        TextView percentView = view.findViewById(R.id.start_coverage_percent);
        View missingTile = view.findViewById(R.id.start_missing);
        TextView missingView = view.findViewById(R.id.start_missing_count);
        android.content.Context appContext = requireContext().getApplicationContext();
        new Thread(
                        () -> {
                            Set<String> themedComponents = readAppfilterComponents(appContext);

                            PackageManager pm = appContext.getPackageManager();
                            Intent launcherIntent =
                                    new Intent(Intent.ACTION_MAIN)
                                            .addCategory(Intent.CATEGORY_LAUNCHER);
                            List<ResolveInfo> installed =
                                    pm.queryIntentActivities(launcherIntent, 0);

                            // An app counts as covered if any of its launcher activities is themed.
                            Map<String, Boolean> coveredByPackage = new HashMap<>();
                            String ownPackage = appContext.getPackageName();
                            for (ResolveInfo info : installed) {
                                String packageName = info.activityInfo.packageName;
                                if (ownPackage.equals(packageName)) continue;
                                boolean themed =
                                        themedComponents.contains(
                                                packageName + "/" + info.activityInfo.name);
                                coveredByPackage.merge(packageName, themed, Boolean::logicalOr);
                            }

                            int total = coveredByPackage.size();
                            if (total == 0) return;
                            int covered = 0;
                            for (boolean themed : coveredByPackage.values()) {
                                if (themed) covered++;
                            }
                            int percent = Math.round(100f * covered / total);
                            int missing = total - covered;

                            view.post(
                                    () -> {
                                        if (!isAdded()) return;
                                        percentView.setText(
                                                String.format(
                                                        Locale.getDefault(), "%d%%", percent));
                                        tile.setVisibility(View.VISIBLE);
                                        missingView.setText(String.valueOf(missing));
                                        missingTile.setVisibility(View.VISIBLE);
                                    });
                        })
                .start();
    }

    @NonNull
    private Set<String> readAppfilterComponents(@NonNull android.content.Context context) {
        // Entries look like: component="ComponentInfo{package/activity}"
        Set<String> components = new HashSet<>();
        XmlResourceParser parser = context.getResources().getXml(R.xml.appfilter);
        try {
            int event = parser.getEventType();
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG && "item".equals(parser.getName())) {
                    String component = parser.getAttributeValue(null, "component");
                    if (component != null
                            && component.startsWith("ComponentInfo{")
                            && component.endsWith("}")) {
                        components.add(
                                component.substring(
                                        "ComponentInfo{".length(), component.length() - 1));
                    }
                }
                event = parser.next();
            }
        } catch (Exception ignored) {
        } finally {
            parser.close();
        }
        return components;
    }

    private int countIcons() {
        int count = 0;
        XmlResourceParser parser = getResources().getXml(R.xml.drawable);
        try {
            int event = parser.getEventType();
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG && "item".equals(parser.getName())) {
                    count++;
                }
                event = parser.next();
            }
        } catch (Exception ignored) {
        } finally {
            parser.close();
        }
        return count;
    }
}
