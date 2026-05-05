package com.ubtechinc.cadebot_demo.nav;

import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes4.dex */
public interface NaviConst {
    public static final float DEFAULT_SPEED;
    public static final int NAV_TYPE_CRUISE = 1;
    public static final int NAV_TYPE_DELIVERY = 0;
    public static final int NAV_TYPE_RETURN = 2;
    public static final String NAV_TYPE_SP_NAME = "navi_type";
    public static final float[] SPEEDS;
    public static final int[] NAVI_TYPE_VALUES = {0, 1, 2};
    public static final int[] NAVI_TYPE_STR_RES = {R.string.navi_type_deliver, R.string.navi_type_cruise, R.string.navi_type_return};
    public static final float[] SPEEDSMode = {0.3f, 0.4f, 0.5f, 0.6f};

    static {
        float[] fArr = {0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f, 0.9f, 1.0f};
        SPEEDS = fArr;
        DEFAULT_SPEED = fArr[1];
    }
}
