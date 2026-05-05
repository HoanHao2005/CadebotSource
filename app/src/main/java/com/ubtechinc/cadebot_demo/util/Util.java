package com.ubtechinc.cadebot_demo.util;

import com.ubtechinc.cadebot_demo.CadebotApplication;

/* JADX INFO: loaded from: classes3.dex */
public class Util {
    public static int dp2px(float dp) {
        float density = CadebotApplication.getApp().getResources().getDisplayMetrics().density;
        return (int) (((double) (dp * density)) + 0.5d);
    }
}
