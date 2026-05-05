package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConst.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/TCP_TITLE;", RobotConst.EMPTY_STR, "()V", "TCP_STATE_CON_ED", RobotConst.EMPTY_STR, "TCP_STATE_CON_FAIL", "TCP_STATE_DISCONNECT_ED", "TCP_STATE_DISCONNECT_ING", "TCP_STATE_INIT_FAIL", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TCP_TITLE {
    public static final TCP_TITLE INSTANCE = new TCP_TITLE();
    public static final String TCP_STATE_CON_ED = "response_tcp_state_con_ed";
    public static final String TCP_STATE_CON_FAIL = "response_tcp_state_con_fail";
    public static final String TCP_STATE_DISCONNECT_ED = "response_tcp_state_disconnected";
    public static final String TCP_STATE_DISCONNECT_ING = "response_tcp_state_disconnect_ing";
    public static final String TCP_STATE_INIT_FAIL = "response_tcp_state_init_fail";

    private TCP_TITLE() {
    }
}
