package com.ubtechinc.coreservice.headerpower.util;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtils {
    private static String sTag = "LogUtils";
    private static Boolean isDebug = true;

    public static boolean isDebug() {
        Boolean bool = isDebug;
        return bool != null && bool.booleanValue();
    }

    public static void initLogUtil(Context context) {
        if (context != null && isDebug == null) {
            isDebug = Boolean.valueOf((context.getApplicationInfo() == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true);
        }
    }

    public static void setTag(String tag) {
        sTag = tag;
    }

    public static void d(String message) {
        if (isDebug()) {
            Log.d(sTag, message);
        }
    }

    public static void d(String tag, String message) {
        if (isDebug()) {
            Log.d(sTag, tag + " " + message);
        }
    }

    public static void i(String message) {
        if (isDebug()) {
            Log.i(sTag, message);
        }
    }

    public static void i(String tag, String message) {
        if (isDebug()) {
            Log.i(sTag, tag + " " + message);
        }
    }

    public static void w(String message) {
        if (isDebug()) {
            Log.w(sTag, message);
        }
    }

    public static void w(String tag, String message) {
        if (isDebug()) {
            Log.w(sTag, tag + " " + message);
        }
    }

    public static void e(String message) {
        if (isDebug()) {
            Log.e(sTag, message);
        }
    }

    public static void e(String tag, String message) {
        if (isDebug()) {
            Log.e(sTag, tag + " " + message);
        }
    }

    public static void e(String tag, String message, Throwable throwable) {
        if (isDebug()) {
            Log.e(sTag, tag + " " + message, throwable);
        }
    }
}
