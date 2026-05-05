package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConst.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/RobotConst;", RobotConst.EMPTY_STR, "()V", "CRL_FAIL", RobotConst.EMPTY_STR, "CRL_SUCCESS", "DEFAULT_TIMEOUT", RobotConst.EMPTY_STR, "EMPTY_STR", RobotConst.EMPTY_STR, "PRIORITY_DEFAULT", "PRIORITY_HIGHEST", "PRIORITY_MIN", "SEND_TIMEOUT", "UN_SET_TIMEOUT", "WAIT_RES_ALWAYS", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotConst {
    public static final int CRL_FAIL = 1;
    public static final int CRL_SUCCESS = 0;
    public static final long DEFAULT_TIMEOUT = 5000;
    public static final String EMPTY_STR = "";
    public static final RobotConst INSTANCE = new RobotConst();
    public static final int PRIORITY_DEFAULT = 10;
    public static final int PRIORITY_HIGHEST = 100;
    public static final int PRIORITY_MIN = 0;
    public static final long SEND_TIMEOUT = 12000;
    public static final long UN_SET_TIMEOUT = -2;
    public static final long WAIT_RES_ALWAYS = -1;

    private RobotConst() {
    }
}
