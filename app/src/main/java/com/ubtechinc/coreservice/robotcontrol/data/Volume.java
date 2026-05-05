package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/Volume;", RobotConst.EMPTY_STR, "()V", "MODE_DAY", RobotConst.EMPTY_STR, "MODE_NIGHT", "MSG_GET", "MSG_GET_RES", "MSG_SET", "MSG_SET_RES", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Volume {
    public static final Volume INSTANCE = new Volume();
    public static final String MODE_DAY = "day";
    public static final String MODE_NIGHT = "night";
    public static final String MSG_GET = "request_get_volume";
    public static final String MSG_GET_RES = "response_get_volume";
    public static final String MSG_SET = "request_set_volume";
    public static final String MSG_SET_RES = "response_set_volume";

    private Volume() {
    }
}
