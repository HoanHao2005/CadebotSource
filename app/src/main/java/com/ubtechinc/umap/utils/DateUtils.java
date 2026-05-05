package com.ubtechinc.umap.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class DateUtils {
    public static final String PATTERN_AUTO_CREATE_MAP_MODIFY_TIME = "yyyyMMdd_HHmmss";

    public static String format(String time) {
        SimpleDateFormat sf1 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        SimpleDateFormat sf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date = sf1.parse(time);
            String format = sf2.format(date);
            return format;
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String format(long timeMill, String pattern) {
        Date date = new Date(timeMill);
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    public static String generateMapModifyTime() {
        return format(System.currentTimeMillis(), PATTERN_AUTO_CREATE_MAP_MODIFY_TIME);
    }
}
