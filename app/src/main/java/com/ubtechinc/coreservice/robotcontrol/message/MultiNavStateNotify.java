package com.ubtechinc.coreservice.robotcontrol.message;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MultiNavStateNotify.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/MultiNavStateNotify;", RobotConst.EMPTY_STR, "multiPlanState", RobotConst.EMPTY_STR, "multiAvoidState", "multiWaitingState", "(III)V", "getMultiAvoidState", "()I", "setMultiAvoidState", "(I)V", "getMultiPlanState", "setMultiPlanState", "getMultiWaitingState", "setMultiWaitingState", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MultiNavStateNotify {
    private int multiAvoidState;
    private int multiPlanState;
    private int multiWaitingState;

    public MultiNavStateNotify() {
        this(0, 0, 0, 7, null);
    }

    public MultiNavStateNotify(int multiPlanState, int multiAvoidState, int multiWaitingState) {
        this.multiPlanState = multiPlanState;
        this.multiAvoidState = multiAvoidState;
        this.multiWaitingState = multiWaitingState;
    }

    public /* synthetic */ MultiNavStateNotify(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? -1 : i, (i4 & 2) != 0 ? -1 : i2, (i4 & 4) != 0 ? -1 : i3);
    }

    public final int getMultiAvoidState() {
        return this.multiAvoidState;
    }

    public final int getMultiPlanState() {
        return this.multiPlanState;
    }

    public final int getMultiWaitingState() {
        return this.multiWaitingState;
    }

    public final void setMultiAvoidState(int i) {
        this.multiAvoidState = i;
    }

    public final void setMultiPlanState(int i) {
        this.multiPlanState = i;
    }

    public final void setMultiWaitingState(int i) {
        this.multiWaitingState = i;
    }
}
