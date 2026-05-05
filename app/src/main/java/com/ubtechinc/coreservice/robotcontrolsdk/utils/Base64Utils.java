package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import android.text.TextUtils;
import android.util.Base64;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class Base64Utils {
    public static String encode(String s) {
        return null;
    }

    public static byte[] decode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = Base64.decode(str, 0);
            int j = bytes.length;
            for (int i = 0; i < j; i++) {
                if (bytes[i] < 0) {
                    bytes[i] = (byte) (bytes[i] + UByte.MIN_VALUE);
                }
            }
            return bytes;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
