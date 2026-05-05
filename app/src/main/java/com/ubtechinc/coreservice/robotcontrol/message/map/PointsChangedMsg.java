package com.ubtechinc.coreservice.robotcontrol.message.map;

import androidx.core.app.FrameMetricsAggregator;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointsChangedMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b!\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0002\u0010\u000fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006*"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointsChangedMsg;", RobotConst.EMPTY_STR, "header", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointChangeHeaderMsg;", "pointId", RobotConst.EMPTY_STR, "keyFrameIndex", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "offsetX", "offsetY", "offsetTheta", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointChangeHeaderMsg;Ljava/lang/String;IDDDDDD)V", "getHeader", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointChangeHeaderMsg;", "setHeader", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointChangeHeaderMsg;)V", "getKeyFrameIndex", "()I", "setKeyFrameIndex", "(I)V", "getOffsetTheta", "()D", "setOffsetTheta", "(D)V", "getOffsetX", "setOffsetX", "getOffsetY", "setOffsetY", "getPointId", "()Ljava/lang/String;", "setPointId", "(Ljava/lang/String;)V", "getTheta", "setTheta", "getX", "setX", "getY", "setY", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PointsChangedMsg {

    @SerializedName("m_header")
    private PointChangeHeaderMsg header;

    @SerializedName("keyframe_index")
    private int keyFrameIndex;

    @SerializedName("offest_theta")
    private double offsetTheta;

    @SerializedName("offest_x")
    private double offsetX;

    @SerializedName("offest_y")
    private double offsetY;

    @SerializedName("id")
    private String pointId;

    @SerializedName("pose_theta")
    private double theta;

    @SerializedName("pose_x")
    private double x;

    @SerializedName("pose_y")
    private double y;

    public PointsChangedMsg() {
        this(null, null, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public PointsChangedMsg(PointChangeHeaderMsg header, String pointId, int keyFrameIndex, double x, double y, double theta, double offsetX, double offsetY, double offsetTheta) {
        this.header = header;
        this.pointId = pointId;
        this.keyFrameIndex = keyFrameIndex;
        this.x = x;
        this.y = y;
        this.theta = theta;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetTheta = offsetTheta;
    }

    public /* synthetic */ PointsChangedMsg(PointChangeHeaderMsg pointChangeHeaderMsg, String str, int i, double d, double d2, double d3, double d4, double d5, double d6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : pointChangeHeaderMsg, (i2 & 2) == 0 ? str : null, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? 0.0d : d, (i2 & 16) != 0 ? 0.0d : d2, (i2 & 32) != 0 ? 0.0d : d3, (i2 & 64) != 0 ? 0.0d : d4, (i2 & 128) != 0 ? 0.0d : d5, (i2 & 256) == 0 ? d6 : 0.0d);
    }

    public final PointChangeHeaderMsg getHeader() {
        return this.header;
    }

    public final void setHeader(PointChangeHeaderMsg pointChangeHeaderMsg) {
        this.header = pointChangeHeaderMsg;
    }

    public final String getPointId() {
        return this.pointId;
    }

    public final void setPointId(String str) {
        this.pointId = str;
    }

    public final int getKeyFrameIndex() {
        return this.keyFrameIndex;
    }

    public final void setKeyFrameIndex(int i) {
        this.keyFrameIndex = i;
    }

    public final double getX() {
        return this.x;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final double getY() {
        return this.y;
    }

    public final void setY(double d) {
        this.y = d;
    }

    public final double getTheta() {
        return this.theta;
    }

    public final void setTheta(double d) {
        this.theta = d;
    }

    public final double getOffsetX() {
        return this.offsetX;
    }

    public final void setOffsetX(double d) {
        this.offsetX = d;
    }

    public final double getOffsetY() {
        return this.offsetY;
    }

    public final void setOffsetY(double d) {
        this.offsetY = d;
    }

    public final double getOffsetTheta() {
        return this.offsetTheta;
    }

    public final void setOffsetTheta(double d) {
        this.offsetTheta = d;
    }
}
