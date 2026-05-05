package com.com.ubtech.carbot.devconfigsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;

/* JADX INFO: loaded from: classes.dex */
public class SpUtils {
    private static String SP_NAME = "ubt_sp";
    private SharedPreferences.Editor editor;
    private SharedPreferences sharedPreferences;

    static class SpUtilsInner {
        protected static final SpUtils instance = new SpUtils();

        SpUtilsInner() {
        }
    }

    public static SpUtils getInstance() {
        return SpUtilsInner.instance;
    }

    public void init(Context context) {
        init(context, SP_NAME, 0);
    }

    public void init(Context context, String fileName) {
        init(context, fileName, 0);
    }

    public void init(Context context, String fileName, int mode) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, mode);
        this.sharedPreferences = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    public SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public boolean setString(String key, String value) {
        this.editor.putString(key, value);
        return this.editor.commit();
    }

    public String getString(String key) {
        return this.sharedPreferences.getString(key, RobotConst.EMPTY_STR);
    }

    public String getString(String key, String defaultValue) {
        String value = this.sharedPreferences.getString(key, defaultValue);
        return value;
    }

    public boolean setInt(String key, int value) {
        this.editor.putInt(key, value);
        return this.editor.commit();
    }

    public int getInt(String key) {
        return getInt(key, -1);
    }

    public int getInt(String key, int defaultValue) {
        return this.sharedPreferences.getInt(key, defaultValue);
    }

    public boolean setLong(String key, long value) {
        this.editor.putLong(key, value);
        return this.editor.commit();
    }

    public long getLong(String key) {
        return getLong(key, -1L);
    }

    public long getLong(String key, long defaultValue) {
        return this.sharedPreferences.getLong(key, defaultValue);
    }

    public float getFloat(String key) {
        return getFloat(key, -1.0f);
    }

    public float getFloat(String key, float defaultValue) {
        return this.sharedPreferences.getFloat(key, defaultValue);
    }

    public boolean setFloat(String key, float value) {
        this.editor.putFloat(key, value);
        return this.editor.commit();
    }

    public boolean getBoolean(String key) {
        return getBoolean(key, false);
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        return this.sharedPreferences.getBoolean(key, defaultValue);
    }

    public boolean setBoolean(String key, boolean value) {
        this.editor.putBoolean(key, value);
        return this.editor.commit();
    }

    public boolean remove(String key) {
        SharedPreferences.Editor editor = this.sharedPreferences.edit();
        editor.remove(key);
        return editor.commit();
    }

    public boolean clear() {
        this.editor.clear();
        return this.editor.commit();
    }

    public boolean contains(String key) {
        return this.sharedPreferences.contains(key);
    }
}
