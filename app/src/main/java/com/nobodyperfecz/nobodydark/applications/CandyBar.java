package com.nobodyperfecz.nobodydark.applications;

import android.content.Context;
import android.content.res.Resources;

import androidx.annotation.NonNull;

import com.nobodyperfecz.nobodydark.R;
import com.nobodyperfecz.nobodydark.utils.SystemLanguage;

import candybar.lib.applications.CandyBarApplication;

public class CandyBar extends CandyBarApplication {

    @Override
    protected void attachBaseContext(Context base) {
        // Capture the device locale before the library overrides the JVM default.
        SystemLanguage.captureInitialLocale(
                Resources.getSystem().getConfiguration().getLocales().get(0));
        super.attachBaseContext(base);
    }

    @Override
    public void onCreate() {
        // The library applies the stored locale in onCreate — resolve the "System"
        // sentinel for that window.
        boolean began = SystemLanguage.begin(this);
        super.onCreate();
        SystemLanguage.end(this, began);
    }

    @NonNull
    @Override
    public Class<?> getDrawableClass() {
        return R.drawable.class;
    }

    @NonNull
    @Override
    public Configuration onInit() {
        Configuration configuration = new Configuration();

        configuration.setGenerateAppFilter(true);
        configuration.setGenerateAppMap(true);
        configuration.setGenerateThemeResources(true);

        return configuration;
    }
}
