package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConst.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/StatusCode;", RobotConst.EMPTY_STR, "()V", "CANCEL", RobotConst.EMPTY_STR, "FAIL", "FAIL_TIMEOUT", "FAIL_UN_CONN", "FAIL_UN_INIT", "NONE", "PENDING", "SUCCESS", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StatusCode {
    public static final int CANCEL = 3;
    public static final int FAIL = 1;
    public static final int FAIL_TIMEOUT = 6;
    public static final int FAIL_UN_CONN = 5;
    public static final int FAIL_UN_INIT = 4;
    public static final StatusCode INSTANCE = new StatusCode();
    public static final int NONE = -1;
    public static final int PENDING = 0;
    public static final int SUCCESS = 2;

    private StatusCode() {
    }
}
