package com.nobodyperfecz.nobodydark.fragments;

import android.content.res.XmlResourceParser;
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
import com.nobodyperfecz.nobodydark.activities.MainActivity;

import org.xmlpull.v1.XmlPullParser;

import candybar.lib.utils.Extras;

public class StartFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_start, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView description = view.findViewById(R.id.start_description);
        description.setText(HtmlCompat.fromHtml(
                getString(R.string.home_description), HtmlCompat.FROM_HTML_MODE_LEGACY));

        TextView iconCount = view.findViewById(R.id.start_icon_count);
        iconCount.setText(String.valueOf(countIcons()));

        MainActivity activity = (MainActivity) requireActivity();
        view.findViewById(R.id.start_settings).setOnClickListener(v ->
                activity.showFragment(Extras.Tag.SETTINGS.value));
        view.findViewById(R.id.start_faqs).setOnClickListener(v ->
                activity.showFragment(Extras.Tag.FAQS.value));
        view.findViewById(R.id.start_about).setOnClickListener(v ->
                activity.showFragment(Extras.Tag.ABOUT.value));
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
