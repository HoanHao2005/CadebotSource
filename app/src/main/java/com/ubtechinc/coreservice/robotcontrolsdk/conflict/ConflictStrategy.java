package com.ubtechinc.coreservice.robotcontrolsdk.conflict;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConflictStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/ConflictStrategy;", RobotConst.EMPTY_STR, "()V", "ABORT", RobotConst.EMPTY_STR, "FIX", "IGNORE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConflictStrategy {
    public static final int ABORT = 2;
    public static final int FIX = 1;
    public static final int IGNORE = 0;
    public static final ConflictStrategy INSTANCE = new ConflictStrategy();

    private ConflictStrategy() {
    }
}
