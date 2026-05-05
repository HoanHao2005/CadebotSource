package com.com.ubtech.carbot.devconfigsdk.utils;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SPHelper {
    public static final String COMMA_REPLACEMENT = "__COMMA__";
    public static Context context;

    public static void checkContext() {
        if (context == null) {
            throw new IllegalStateException("context has not been initialed");
        }
    }

    public static void init(Application application) {
        context = application.getApplicationContext();
    }

    public static synchronized void addListener(ContentObserver observer) {
        checkContext();
        try {
            ContentResolver cr = context.getContentResolver();
            Uri uri = Uri.parse("content://com.ubt.sp.helper");
            new ContentValues();
            cr.registerContentObserver(uri, true, observer);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static synchronized void removeListener(ContentObserver observer) {
        checkContext();
        try {
            ContentResolver cr = context.getContentResolver();
            cr.unregisterContentObserver(observer);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static synchronized void save(String name, Boolean t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/boolean/" + name);
        ContentValues cv = new ContentValues();
        cv.put("value", t);
        cr.update(uri, cv, null, null);
    }

    public static synchronized void save(String name, String t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/string/" + name);
        ContentValues cv = new ContentValues();
        cv.put("value", t);
        cr.update(uri, cv, null, null);
    }

    public static synchronized void save(String name, Integer t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/int/" + name);
        ContentValues cv = new ContentValues();
        cv.put("value", t);
        cr.update(uri, cv, null, null);
    }

    public static synchronized void save(String name, Long t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/long/" + name);
        ContentValues cv = new ContentValues();
        cv.put("value", t);
        cr.update(uri, cv, null, null);
    }

    public static synchronized void save(String name, Float t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/boolean/" + name);
        ContentValues cv = new ContentValues();
        cv.put("value", t);
        cr.update(uri, cv, null, null);
    }

    public static synchronized void save(String name, Set<String> t) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/string_set/" + name);
        ContentValues cv = new ContentValues();
        Set<String> convert = new HashSet<>();
        for (String string : t) {
            convert.add(string.replace(",", "__COMMA__"));
        }
        cv.put("value", convert.toString());
        cr.update(uri, cv, null, null);
    }

    public static String getString(String name, String defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/string/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return defaultValue;
        }
        return rtn;
    }

    public static int getInt(String name, int defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/int/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return defaultValue;
        }
        return Integer.parseInt(rtn);
    }

    public static float getFloat(String name, float defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/float/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return defaultValue;
        }
        return Float.parseFloat(rtn);
    }

    public static boolean getBoolean(String name, boolean defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/boolean/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return defaultValue;
        }
        return Boolean.parseBoolean(rtn);
    }

    public static long getLong(String name, long defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/long/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return defaultValue;
        }
        return Long.parseLong(rtn);
    }

    public static Set<String> getStringSet(String name, Set<String> defaultValue) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/string_set/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null") || !rtn.matches("\\[.*\\]")) {
            return defaultValue;
        }
        String sub = rtn.substring(1, rtn.length() - 1);
        String[] spl = sub.split(", ");
        Set<String> returns = new HashSet<>();
        for (String t : spl) {
            returns.add(t.replace("__COMMA__", ", "));
        }
        return returns;
    }

    public static boolean contains(String name) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/contain/" + name);
        String rtn = cr.getType(uri);
        if (rtn == null || rtn.equals("null")) {
            return false;
        }
        return Boolean.parseBoolean(rtn);
    }

    public static void remove(String name) {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/long/" + name);
        cr.delete(uri, null, null);
    }

    public static void clear() {
        checkContext();
        ContentResolver cr = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/clean");
        cr.delete(uri, null, null);
    }

    public static Map<String, ?> getAll() {
        ContentResolver cr;
        int nameIndex;
        int typeIndex;
        checkContext();
        ContentResolver cr2 = context.getContentResolver();
        Uri uri = Uri.parse("content://com.ubt.sp.helper/get_all");
        Cursor cursor = cr2.query(uri, null, null, null, null);
        HashMap resultMap = new HashMap();
        if (cursor != null && cursor.moveToFirst()) {
            int nameIndex2 = cursor.getColumnIndex("cursor_name");
            int typeIndex2 = cursor.getColumnIndex("cursor_type");
            int valueIndex = cursor.getColumnIndex("cursor_value");
            while (true) {
                String key = cursor.getString(nameIndex2);
                String type = cursor.getString(typeIndex2);
                Object value = null;
                if (type.equalsIgnoreCase("string")) {
                    value = cursor.getString(valueIndex);
                    if (!((String) value).contains("__COMMA__")) {
                        cr = cr2;
                        nameIndex = nameIndex2;
                        typeIndex = typeIndex2;
                    } else {
                        String str = (String) value;
                        if (!str.matches("\\[.*\\]")) {
                            cr = cr2;
                            nameIndex = nameIndex2;
                            typeIndex = typeIndex2;
                        } else {
                            String sub = str.substring(1, str.length() - 1);
                            String[] spl = sub.split(", ");
                            Set<String> returns = new HashSet<>();
                            cr = cr2;
                            int length = spl.length;
                            nameIndex = nameIndex2;
                            int nameIndex3 = 0;
                            while (nameIndex3 < length) {
                                int i = length;
                                String t = spl[nameIndex3];
                                returns.add(t.replace("__COMMA__", ", "));
                                nameIndex3++;
                                length = i;
                                typeIndex2 = typeIndex2;
                            }
                            typeIndex = typeIndex2;
                            value = returns;
                        }
                    }
                } else {
                    cr = cr2;
                    nameIndex = nameIndex2;
                    typeIndex = typeIndex2;
                    if (type.equalsIgnoreCase("boolean")) {
                        value = cursor.getString(valueIndex);
                    } else if (type.equalsIgnoreCase("int")) {
                        value = Integer.valueOf(cursor.getInt(valueIndex));
                    } else if (type.equalsIgnoreCase("long")) {
                        value = Long.valueOf(cursor.getLong(valueIndex));
                    } else if (type.equalsIgnoreCase("float")) {
                        value = Float.valueOf(cursor.getFloat(valueIndex));
                    } else if (type.equalsIgnoreCase("string_set")) {
                        value = cursor.getString(valueIndex);
                    }
                }
                resultMap.put(key, value);
                if (!cursor.moveToNext()) {
                    break;
                }
                cr2 = cr;
                nameIndex2 = nameIndex;
                typeIndex2 = typeIndex;
            }
            cursor.close();
        }
        return resultMap;
    }
}
