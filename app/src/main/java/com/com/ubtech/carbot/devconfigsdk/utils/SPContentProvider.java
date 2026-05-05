package com.com.ubtech.carbot.devconfigsdk.utils;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SPContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        Map<String, ?> all;
        String[] path = uri.getPath().split("/");
        String type = path[1];
        if (type.equals("get_all") && (all = SPHelperImpl.getAll(getContext())) != null) {
            MatrixCursor cursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
            Set<String> keySet = all.keySet();
            for (String key : keySet) {
                Object[] rows = new Object[3];
                rows[0] = key;
                rows[2] = all.get(key);
                if (rows[2] instanceof Boolean) {
                    rows[1] = "boolean";
                } else if (rows[2] instanceof String) {
                    rows[1] = "string";
                } else if (rows[2] instanceof Integer) {
                    rows[1] = "int";
                } else if (rows[2] instanceof Long) {
                    rows[1] = "long";
                } else if (rows[2] instanceof Float) {
                    rows[1] = "float";
                }
                cursor.addRow(rows);
            }
            return cursor;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        String[] path = uri.getPath().split("/");
        String type = path[1];
        String key = path[2];
        if (type.equals("contain")) {
            return SPHelperImpl.contains(getContext(), key) + RobotConst.EMPTY_STR;
        }
        return RobotConst.EMPTY_STR + SPHelperImpl.get(getContext(), key, type);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        String[] path = uri.getPath().split("/");
        String str = path[1];
        String key = path[2];
        Object obj = values.get("value");
        Uri returnUri = null;
        if (obj != null) {
            SPHelperImpl.save(getContext(), key, obj);
            returnUri = uri;
        }
        if (returnUri != null) {
            getContext().getContentResolver().notifyChange(returnUri, null);
        }
        return returnUri;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        String[] path = uri.getPath().split("/");
        String type = path[1];
        if (type.equals("clean")) {
            SPHelperImpl.clear(getContext());
            getContext().getContentResolver().notifyChange(uri, null);
            return 1;
        }
        String key = path[2];
        if (SPHelperImpl.contains(getContext(), key)) {
            SPHelperImpl.remove(getContext(), key);
            getContext().getContentResolver().notifyChange(uri, null);
            return 1;
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        Uri returnUri = insert(uri, values);
        return returnUri == null ? 0 : 1;
    }
}
