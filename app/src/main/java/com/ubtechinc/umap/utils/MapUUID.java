package com.ubtechinc.umap.utils;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class MapUUID {
    public static String uuid() {
        return UUID.randomUUID().toString();
    }

    public static String generateUUID() {
        return generateUUID(null);
    }

    public static String generateUUID(String preStr) {
        long currTime = System.currentTimeMillis();
        int random = (int) (Math.random() * 999999.0d);
        String uuid = uuid();
        if (!TextUtils.isEmpty(uuid)) {
            uuid = uuid.replaceAll("-", RobotConst.EMPTY_STR);
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(preStr)) {
            sb.append(preStr).append("-");
        }
        sb.append(uuid).append("-").append(currTime).append("-").append(random);
        return sb.toString();
    }
}
