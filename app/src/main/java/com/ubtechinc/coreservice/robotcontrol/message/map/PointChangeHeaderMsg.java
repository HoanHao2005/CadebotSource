package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointChangeHeaderMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointChangeHeaderMsg;", RobotConst.EMPTY_STR, "timeStamp", RobotConst.EMPTY_STR, "frameId", "(Ljava/lang/String;Ljava/lang/String;)V", "getFrameId", "()Ljava/lang/String;", "setFrameId", "(Ljava/lang/String;)V", "getTimeStamp", "setTimeStamp", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PointChangeHeaderMsg {

    @SerializedName("m_frame_id")
    private String frameId;

    @SerializedName("m_stamp")
    private String timeStamp;

    public PointChangeHeaderMsg() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public PointChangeHeaderMsg(String timeStamp, String frameId) {
        this.timeStamp = timeStamp;
        this.frameId = frameId;
    }

    public /* synthetic */ PointChangeHeaderMsg(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public final void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    public final String getFrameId() {
        return this.frameId;
    }

    public final void setFrameId(String str) {
        this.frameId = str;
    }
}
