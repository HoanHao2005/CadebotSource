package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.delivery.common.utils.LogUtils;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Closer {
    private static final String TAG = "Closer";

    public static void close(Closeable stream) {
        if (stream == null) {
            return;
        }
        try {
            stream.close();
        } catch (IOException e) {
            if (LogConfig.enableTcpAll()) {
                LogUtils.e(TAG, "printStackTrace()--->", e);
            }
        }
    }
}
