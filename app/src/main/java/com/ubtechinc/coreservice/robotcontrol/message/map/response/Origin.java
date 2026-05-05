package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Origin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Origin;", RobotConst.EMPTY_STR, "pose", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;)V", "getPose", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "setPose", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Origin {
    private Pose pose;

    public Origin() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Origin(Pose pose) {
        this.pose = pose;
    }

    public /* synthetic */ Origin(Pose pose, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pose);
    }

    public final Pose getPose() {
        return this.pose;
    }

    public final void setPose(Pose pose) {
        this.pose = pose;
    }
}
