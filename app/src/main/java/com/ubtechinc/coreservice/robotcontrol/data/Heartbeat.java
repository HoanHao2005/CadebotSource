package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/Heartbeat;", RobotConst.EMPTY_STR, "()V", "MSG_SEND", RobotConst.EMPTY_STR, "MSG_SEND_RES", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Heartbeat {
    public static final Heartbeat INSTANCE = new Heartbeat();
    public static final String MSG_SEND = "request_heartbeat";
    public static final String MSG_SEND_RES = "response_heartbeat";

    private Heartbeat() {
    }
}
