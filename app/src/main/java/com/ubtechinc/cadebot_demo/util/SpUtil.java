package com.ubtechinc.cadebot_demo.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;

/* JADX INFO: loaded from: classes3.dex */
public class SpUtil {
    private static final String SP_NAME = "carbot_demo_sp";

    public static boolean setString(Context context, String key, String value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        return editor.commit();
    }

    public static String getString(Context context, String key) {
        return getString(context, SP_NAME, key, RobotConst.EMPTY_STR);
    }

    public static String getStringDefault(Context context, String key, String defaultValue) {
        return getString(context, SP_NAME, key, defaultValue);
    }

    public static boolean setString(Context context, String fileName, String key, String value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        return editor.commit();
    }

    public static boolean setInt(Context context, String key, int value) {
        return setInt(context, SP_NAME, key, value);
    }

    public static boolean setInt(Context context, String fileName, String key, int value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(key, value);
        return editor.commit();
    }

    public static boolean setLong(Context context, String key, long value) {
        return setLong(context, SP_NAME, key, value);
    }

    public static boolean setLong(Context context, String fileName, String key, long value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putLong(key, value);
        return editor.commit();
    }

    public static String getString(Context context, String fileName, String key) {
        return getString(context, fileName, key, RobotConst.EMPTY_STR);
    }

    public static String getString(Context context, String fileName, String key, String defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        String value = sharedPreferences.getString(key, defaultValue);
        return value;
    }

    public static int getInt(Context context, String key, int defaultValue) {
        return getInt(context, SP_NAME, key, defaultValue);
    }

    public static int getInt(Context context, String fileName, String key) {
        return getInt(context, fileName, key, -1);
    }

    public static int getInt(Context context, String fileName, String key, int defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        return sharedPreferences.getInt(key, defaultValue);
    }

    public static long getLong(Context context, String fileName, String key) {
        return getLong(context, fileName, key, -1L);
    }

    public static long getLong(Context context, String key, long defaultValue) {
        return getLong(context, SP_NAME, key, defaultValue);
    }

    public static long getLong(Context context, String fileName, String key, long defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        return sharedPreferences.getLong(key, defaultValue);
    }

    public static float getFloat(Context context, String fileName, String key) {
        return getFloat(context, fileName, key, -1.0f);
    }

    public static float getFloat(Context context, String fileName, String key, float defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        return sharedPreferences.getFloat(key, defaultValue);
    }

    public static boolean setFloat(Context context, String fileName, String key, float value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putFloat(key, value);
        return editor.commit();
    }

    public static boolean getBoolean(Context context, String key, boolean defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        return sharedPreferences.getBoolean(key, defaultValue);
    }

    public static boolean getBoolean(Context context, String fileName, String key, boolean defaultValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        return sharedPreferences.getBoolean(key, defaultValue);
    }

    public static boolean setBoolean(Context context, String key, boolean value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        return editor.commit();
    }

    public static boolean setBoolean(Context context, String fileName, String key, boolean value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        return editor.commit();
    }

    public static boolean remove(Context context, String fileName, String key) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(key);
        return editor.commit();
    }

    public static boolean clear(Context context, String fileName) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        return editor.commit();
    }

    public static boolean contains(Context context, String fileName, String key) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        return sharedPreferences.contains(key);
    }
}
