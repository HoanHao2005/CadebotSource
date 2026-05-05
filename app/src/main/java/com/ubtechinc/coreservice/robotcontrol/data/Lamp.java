package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/Lamp;", RobotConst.EMPTY_STR, "()V", "LIGHTING_EFFECT_BLUE_ALWAYS", RobotConst.EMPTY_STR, "LIGHTING_EFFECT_BLUE_BREATH", "LIGHTING_EFFECT_BLUE_FLASH", "LIGHTING_EFFECT_BLUE_MARQUEE_CYCLE", "LIGHTING_EFFECT_BLUE_MARQUEE_ONE_TIME", "LIGHTING_EFFECT_GREEN_ALWAYS", "LIGHTING_EFFECT_GREEN_BREATH", "LIGHTING_EFFECT_NONE", "LIGHTING_EFFECT_RED_ALWAYS", "LIGHTING_EFFECT_RED_BREATH", "LIGHTING_EFFECT_RED_FLASH", "LIGHTING_EFFECT_SMALL_BLUE_BREATH", "LIGHTING_EFFECT_SMALL_YELLOW_BREATH", "MSG_SET_RGB_PRESET_REQUEST", RobotConst.EMPTY_STR, "MSG_SET_RGB_PRESET_RESPONSE", "MSG_SET_RGB_REQUEST", "MSG_SET_RGB_RESPONSE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Lamp {
    public static final Lamp INSTANCE = new Lamp();
    public static final int LIGHTING_EFFECT_BLUE_ALWAYS = 0;
    public static final int LIGHTING_EFFECT_BLUE_BREATH = 1;
    public static final int LIGHTING_EFFECT_BLUE_FLASH = 2;
    public static final int LIGHTING_EFFECT_BLUE_MARQUEE_CYCLE = 3;
    public static final int LIGHTING_EFFECT_BLUE_MARQUEE_ONE_TIME = 12;
    public static final int LIGHTING_EFFECT_GREEN_ALWAYS = 5;
    public static final int LIGHTING_EFFECT_GREEN_BREATH = 4;
    public static final int LIGHTING_EFFECT_NONE = 11;
    public static final int LIGHTING_EFFECT_RED_ALWAYS = 7;
    public static final int LIGHTING_EFFECT_RED_BREATH = 8;
    public static final int LIGHTING_EFFECT_RED_FLASH = 6;
    public static final int LIGHTING_EFFECT_SMALL_BLUE_BREATH = 10;
    public static final int LIGHTING_EFFECT_SMALL_YELLOW_BREATH = 9;
    public static final String MSG_SET_RGB_PRESET_REQUEST = "request_bottom_set_rgb_preset";
    public static final String MSG_SET_RGB_PRESET_RESPONSE = "response_bottom_set_rgb_preset";
    public static final String MSG_SET_RGB_REQUEST = "request_bottom_set_rgb";
    public static final String MSG_SET_RGB_RESPONSE = "response_bottom_set_rgb";

    private Lamp() {
    }
}
