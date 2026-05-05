package com.ubtechinc.cadebot_demo.adver;

/* JADX INFO: loaded from: classes11.dex */
public class ClickHelper {
    private static long lastClickAdverSwitch = 0;

    public static boolean isFastDoubleAdverSwitchClick(Long spaceTime) {
        long time = System.currentTimeMillis();
        long timeD = time - lastClickAdverSwitch;
        if (0 < timeD && timeD < spaceTime.longValue()) {
            return true;
        }
        if (lastClickAdverSwitch == 0) {
            lastClickAdverSwitch = time;
            return false;
        }
        lastClickAdverSwitch = time;
        return false;
    }
}
