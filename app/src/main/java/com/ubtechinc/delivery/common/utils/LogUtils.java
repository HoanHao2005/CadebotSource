package com.ubtechinc.delivery.common.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtils {
    private static String sTag = "CoreService";
    private static boolean DEBUG = true;

    public static void setTag(String tag) {
        sTag = tag;
    }

    public static void d(String message) {
        if (DEBUG) {
            Log.d(sTag, message);
        }
    }

    public static void d(String tag, String message) {
        if (DEBUG) {
            Log.d(sTag, tag + message);
        }
    }

    public static void i(String message) {
        Log.i(sTag, message);
    }

    public static void i(String tag, String message) {
        Log.i(sTag, tag + message);
    }

    public static void w(String message) {
        Log.w(sTag, message);
    }

    public static void w(String tag, String message) {
        Log.w(sTag, tag + message);
    }

    public static void e(String message) {
        Log.e(sTag, message);
    }

    public static void e(String tag, String message) {
        Log.e(sTag, tag + message);
    }

    public static void e(String tag, String message, Throwable throwable) {
        Log.e(sTag, tag + message, throwable);
    }
}
