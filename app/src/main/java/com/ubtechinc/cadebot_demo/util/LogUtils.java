package com.ubtechinc.cadebot_demo.util;

import android.util.Log;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;

/* JADX INFO: loaded from: classes3.dex */
public class LogUtils {
    private static String sTag = RobotConst.EMPTY_STR;

    public static void setTag(String tag) {
        sTag = tag;
    }

    public static void d(String message) {
        Log.d(sTag, message);
    }

    public static void d(String tag, String message) {
        Log.d(sTag, tag + " " + message);
    }

    public static void i(String message) {
        Log.i(sTag, message);
    }

    public static void i(String tag, String message) {
        Log.i(sTag, tag + " " + message);
    }

    public static void w(String message) {
        Log.w(sTag, message);
    }

    public static void w(String tag, String message) {
        Log.w(sTag, tag + " " + message);
    }

    public static void e(String message) {
        Log.e(sTag, message);
    }

    public static void e(String tag, String message) {
        Log.e(sTag, tag + " " + message);
    }

    public static void e(String tag, String message, Throwable throwable) {
        Log.e(sTag, tag + " " + message, throwable);
    }
}
