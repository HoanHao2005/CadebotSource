package com.com.ubtech.carbot.devconfigsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class SPHelperImpl {
    private static final String MAINSPNAME = "ubt_sp";
    private static final String TAG = "SPHelperImpl";
    private static SoftReference<Map<String, Object>> sCacheMap;

    SPHelperImpl() {
    }

    private static SharedPreferences getSP(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(MAINSPNAME, 0);
    }

    private static Object getCachedValue(String name) {
        Map<String, Object> map;
        SoftReference<Map<String, Object>> softReference = sCacheMap;
        if (softReference != null && (map = softReference.get()) != null) {
            return map.get(name);
        }
        return null;
    }

    private static void setValueToCached(String name, Object value) {
        Map<String, Object> map;
        SoftReference<Map<String, Object>> softReference = sCacheMap;
        if (softReference == null) {
            map = new HashMap<>();
            sCacheMap = new SoftReference<>(map);
        } else {
            map = softReference.get();
            if (map == null) {
                map = new HashMap();
                sCacheMap = new SoftReference<>(map);
            }
        }
        map.put(name, value);
    }

    private static void cleanCachedValue() {
        Map<String, Object> map;
        SoftReference<Map<String, Object>> softReference = sCacheMap;
        if (softReference != null && (map = softReference.get()) != null) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static synchronized <T> void save(Context context, String name, T t) {
        SharedPreferences sp = getSP(context);
        if (sp == null) {
            return;
        }
        if (t.equals(getCachedValue(name))) {
            return;
        }
        SharedPreferences.Editor editor = sp.edit();
        if (t instanceof Boolean) {
            editor.putBoolean(name, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(name, (String) t);
        }
        if (t instanceof Integer) {
            editor.putInt(name, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(name, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(name, ((Float) t).floatValue());
        }
        editor.commit();
        setValueToCached(name, t);
    }

    static String get(Context context, String name, String type) {
        Object value = getCachedValue(name);
        if (value != null) {
            return value + RobotConst.EMPTY_STR;
        }
        Object value2 = get_impl(context, name, type);
        setValueToCached(name, value2);
        return value2 + RobotConst.EMPTY_STR;
    }

    private static Object get_impl(Context context, String name, String type) {
        if (!contains(context, name)) {
            return null;
        }
        if (type.equalsIgnoreCase("string")) {
            return getString(context, name, null);
        }
        if (type.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(getBoolean(context, name, false));
        }
        if (type.equalsIgnoreCase("int")) {
            return Integer.valueOf(getInt(context, name, 0));
        }
        if (type.equalsIgnoreCase("long")) {
            return Long.valueOf(getLong(context, name, 0L));
        }
        if (type.equalsIgnoreCase("float")) {
            return Float.valueOf(getFloat(context, name, 0.0f));
        }
        if (type.equalsIgnoreCase("string_set")) {
            return getString(context, name, null);
        }
        return null;
    }

    static String getString(Context context, String name, String defaultValue) {
        SharedPreferences sp = getSP(context);
        return sp == null ? defaultValue : sp.getString(name, defaultValue);
    }

    static int getInt(Context context, String name, int defaultValue) {
        SharedPreferences sp = getSP(context);
        return sp == null ? defaultValue : sp.getInt(name, defaultValue);
    }

    static float getFloat(Context context, String name, float defaultValue) {
        SharedPreferences sp = getSP(context);
        return sp == null ? defaultValue : sp.getFloat(name, defaultValue);
    }

    static boolean getBoolean(Context context, String name, boolean defaultValue) {
        SharedPreferences sp = getSP(context);
        return sp == null ? defaultValue : sp.getBoolean(name, defaultValue);
    }

    static long getLong(Context context, String name, long defaultValue) {
        SharedPreferences sp = getSP(context);
        return sp == null ? defaultValue : sp.getLong(name, defaultValue);
    }

    static boolean contains(Context context, String name) {
        SharedPreferences sp = getSP(context);
        if (sp == null) {
            return false;
        }
        return sp.contains(name);
    }

    static void remove(Context context, String name) {
        SharedPreferences sp = getSP(context);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editor = sp.edit();
        editor.remove(name);
        editor.commit();
    }

    static void clear(Context context) {
        SharedPreferences sp = getSP(context);
        SharedPreferences.Editor editor = sp.edit();
        editor.clear();
        editor.commit();
        cleanCachedValue();
    }

    static Map<String, ?> getAll(Context context) {
        SharedPreferences sp = getSP(context);
        return sp.getAll();
    }
}
