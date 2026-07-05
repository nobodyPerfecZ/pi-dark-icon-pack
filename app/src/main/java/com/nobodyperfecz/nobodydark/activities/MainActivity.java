package com.nobodyperfecz.nobodydark.activities;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nobodyperfecz.nobodydark.R;
import com.nobodyperfecz.nobodydark.fragments.StartFragment;
import com.nobodyperfecz.nobodydark.licenses.License;
import com.nobodyperfecz.nobodydark.utils.SystemLanguage;

import candybar.lib.activities.CandyBarMainActivity;
import candybar.lib.fragments.AboutFragment;
import candybar.lib.fragments.ApplyFragment;
import candybar.lib.fragments.FAQsFragment;
import candybar.lib.fragments.IconsBaseFragment;
import candybar.lib.fragments.RequestFragment;
import candybar.lib.fragments.SettingsFragment;
import candybar.lib.helpers.IntentHelper;
import candybar.lib.utils.Extras;

public class MainActivity extends CandyBarMainActivity {

    public static final String TAG_START = "start";

    private BottomNavigationView mBottomNav;
    private String mCurrentTag = "";
    private boolean mSyncingNav = false;
    private boolean mResolvingSystemLanguage = false;

    @NonNull
    @Override
    public ActivityConfiguration onInit() {
        return new ActivityConfiguration()
                .setLicenseCheckerEnabled(License.isLicenseCheckerEnabled())
                .setLicenseKey(License.getLicenseKey())
                .setRandomString(License.getRandomString())
                .setDonationProductsId(License.getDonationProductsId())
                .setPremiumRequestProducts(License.getPremiumRequestProductsId(), License.getPremiumRequestProductsCount());
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        // "System" language: give the library a real locale for the whole creation
        // window (attachBaseContext AND the library's onCreate re-apply the stored
        // locale); the sentinel is restored at the end of onCreate.
        mResolvingSystemLanguage = SystemLanguage.begin(newBase);
        super.attachBaseContext(newBase);
    }

    @Override
    public void onConfigurationChanged(@NonNull android.content.res.Configuration newConfig) {
        // The library re-applies the stored locale here as well.
        boolean began = SystemLanguage.begin(this);
        super.onConfigurationChanged(newConfig);
        SystemLanguage.end(this, began);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // The drawer is replaced by bottom navigation: lock it and drop the hamburger.
        // Library-only resources are addressed via candybar.lib.R (non-transitive R classes).
        DrawerLayout drawerLayout = findViewById(candybar.lib.R.id.drawer_layout);
        drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
        hideNavigationIcon();

        mBottomNav = findViewById(R.id.bottom_navigation);
        mBottomNav.setOnItemSelectedListener(item -> {
            if (mSyncingNav) return true;
            int id = item.getItemId();
            if (id == R.id.bottom_nav_start) showFragment(TAG_START);
            else if (id == R.id.bottom_nav_icons) showFragment(Extras.Tag.ICONS.value);
            else if (id == R.id.bottom_nav_apply) showFragment(Extras.Tag.APPLY.value);
            else if (id == R.id.bottom_nav_request) showFragment(Extras.Tag.REQUEST.value);
            return true;
        });

        // Registered after super.onCreate so it takes precedence over the library's
        // back handler, which would navigate to the library home fragment.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                FragmentManager fm = getSupportFragmentManager();
                if (fm.getBackStackEntryCount() > 0) {
                    fm.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
                    onSearchExpanded(false);
                    return;
                }
                if (!TAG_START.equals(mCurrentTag)) {
                    showFragment(TAG_START);
                    return;
                }
                finish();
            }
        });

        // Home screen shortcuts (apply/request/wallpapers) load their own fragment in
        // super.onCreate — only take over with the start page on a plain launch.
        if (IntentHelper.sAction == IntentHelper.ACTION_DEFAULT) {
            showFragment(TAG_START);
        }

        // Restore the "System" sentinel swapped out in attachBaseContext.
        SystemLanguage.end(this, mResolvingSystemLanguage);
        mResolvingSystemLanguage = false;
    }

    @Override
    public void onSearchExpanded(boolean expand) {
        super.onSearchExpanded(expand);
        if (!expand) hideNavigationIcon();
    }

    public void showFragment(@NonNull String tag) {
        if (tag.equals(mCurrentTag)) return;

        Fragment fragment;
        int titleRes;
        int navItemId;
        if (Extras.Tag.ICONS.value.equals(tag)) {
            fragment = new IconsBaseFragment();
            titleRes = candybar.lib.R.string.navigation_view_icons;
            navItemId = R.id.bottom_nav_icons;
        } else if (Extras.Tag.APPLY.value.equals(tag)) {
            fragment = new ApplyFragment();
            titleRes = candybar.lib.R.string.navigation_view_apply;
            navItemId = R.id.bottom_nav_apply;
        } else if (Extras.Tag.REQUEST.value.equals(tag)) {
            fragment = new RequestFragment();
            titleRes = candybar.lib.R.string.navigation_view_request;
            navItemId = R.id.bottom_nav_request;
        } else if (Extras.Tag.SETTINGS.value.equals(tag)) {
            fragment = new SettingsFragment();
            titleRes = candybar.lib.R.string.navigation_view_settings;
            navItemId = R.id.bottom_nav_start;
        } else if (Extras.Tag.FAQS.value.equals(tag)) {
            fragment = new FAQsFragment();
            titleRes = candybar.lib.R.string.navigation_view_faqs;
            navItemId = R.id.bottom_nav_start;
        } else if (Extras.Tag.ABOUT.value.equals(tag)) {
            fragment = new AboutFragment();
            titleRes = candybar.lib.R.string.navigation_view_about;
            navItemId = R.id.bottom_nav_start;
        } else {
            fragment = new StartFragment();
            titleRes = candybar.lib.R.string.navigation_view_home;
            navItemId = R.id.bottom_nav_start;
            tag = TAG_START;
        }

        FragmentManager fm = getSupportFragmentManager();
        if (fm.getBackStackEntryCount() > 0) {
            fm.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
            onSearchExpanded(false);
        }

        FragmentTransaction ft = fm.beginTransaction().replace(R.id.container, fragment, tag);
        try {
            ft.commit();
        } catch (Exception e) {
            ft.commitAllowingStateLoss();
        }

        mCurrentTag = tag;

        TextView toolbarTitle = findViewById(R.id.toolbar_title);
        if (toolbarTitle != null) toolbarTitle.setText(titleRes);

        mSyncingNav = true;
        mBottomNav.setSelectedItemId(navItemId);
        mSyncingNav = false;
    }

    private void hideNavigationIcon() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) toolbar.post(() -> toolbar.setNavigationIcon(null));
    }
}
