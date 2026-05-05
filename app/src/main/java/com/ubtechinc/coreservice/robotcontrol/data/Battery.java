package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/Battery;", RobotConst.EMPTY_STR, "()V", "MSG_GET_BATTERY", RobotConst.EMPTY_STR, "MSG_GET_BATTERY_RES", "MSG_NOTIFY_BATTERY", "MSG_NOTIFY_BATTERY_INFO", "REQUEST_GET_BATTERY_TYPE", "REQUEST_SET_BATTERY_TYPE", "RESPONSE_BATTERY_TYPE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Battery {
    public static final Battery INSTANCE = new Battery();
    public static final String MSG_GET_BATTERY = "request_get_battery_info";
    public static final String MSG_GET_BATTERY_RES = "response_get_battery_info";
    public static final String MSG_NOTIFY_BATTERY = "notify_battery_info";
    public static final String MSG_NOTIFY_BATTERY_INFO = "notify_battery_info";
    public static final String REQUEST_GET_BATTERY_TYPE = "request_get_battery_type";
    public static final String REQUEST_SET_BATTERY_TYPE = "request_set_battery_type";
    public static final String RESPONSE_BATTERY_TYPE = "response_battery_type";

    private Battery() {
    }
}
