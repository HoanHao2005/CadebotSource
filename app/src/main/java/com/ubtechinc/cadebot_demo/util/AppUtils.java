package com.ubtechinc.cadebot_demo.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.inputmethod.InputMethodManager;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;

/* JADX INFO: loaded from: classes3.dex */
public class AppUtils {
    private static final String TAG = "AppUtils, ";
    private static Context context;

    private AppUtils() {
    }

    public static Context getContext() {
        return context;
    }

    public static void setContext(Context context2) {
        context = context2.getApplicationContext();
    }

    public static Application getApp() {
        return (Application) context;
    }

    public static Application getApplication() {
        return (Application) context;
    }

    public static void hideInputMethod(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager.isActive() && activity.getCurrentFocus() != null && activity.getCurrentFocus().getWindowToken() != null) {
            inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
        }
    }

    public static String getAppVersion() {
        Context context2 = context;
        if (context2 == null) {
            return RobotConst.EMPTY_STR;
        }
        try {
            PackageManager pm = context2.getPackageManager();
            PackageInfo pi = pm.getPackageInfo(context.getPackageName(), 0);
            String version = pi.versionName;
            return version;
        } catch (Exception e) {
            LogUtils.e(TAG, " getAppVersion error: " + e.getMessage(), e);
            e.printStackTrace();
            return RobotConst.EMPTY_STR;
        }
    }

    public static void goLauncher(Activity activity) {
        try {
            Intent intent = new Intent("com.ubtechinc.intent.emotion");
            intent.setFlags(268435456);
            activity.startActivity(intent);
            activity.finish();
        } catch (Exception e) {
            LogUtils.e(TAG, " go Launcher error: " + e.getMessage(), e);
            e.printStackTrace();
        }
    }

    public static String getString(int res) {
        return getContext().getString(res);
    }

    public static int getColor(int res) {
        return getContext().getResources().getColor(res);
    }

    public static String[] getStringArray(int id) {
        return getContext().getResources().getStringArray(id);
    }

    public static Drawable getDrawable(int res) {
        return getContext().getResources().getDrawable(res);
    }
}
