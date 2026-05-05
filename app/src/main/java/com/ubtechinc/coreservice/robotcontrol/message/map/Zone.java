package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Zone.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B3\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tB'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/Zone;", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_THETA, RobotConst.EMPTY_STR, "type", RobotConst.EMPTY_STR, "speedLimit", "([DFLjava/lang/String;F)V", "([DFLjava/lang/String;)V", "getData", "()[D", "setData", "([D)V", "getSpeedLimit", "()F", "setSpeedLimit", "(F)V", "getTheta", "setTheta", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Zone {

    @SerializedName("point")
    private double[] data;
    private float speedLimit;
    private float theta;
    private String type;

    public Zone() {
        this(null, 0.0f, null, 7, null);
    }

    public Zone(double[] data, float theta, String type) {
        this.data = data;
        this.theta = theta;
        this.type = type;
    }

    public /* synthetic */ Zone(double[] dArr, float f, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dArr, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? null : str);
    }

    public final double[] getData() {
        return this.data;
    }

    public final void setData(double[] dArr) {
        this.data = dArr;
    }

    public final float getTheta() {
        return this.theta;
    }

    public final void setTheta(float f) {
        this.theta = f;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final float getSpeedLimit() {
        return this.speedLimit;
    }

    public final void setSpeedLimit(float f) {
        this.speedLimit = f;
    }

    public /* synthetic */ Zone(double[] dArr, float f, String str, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dArr, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? null : str, (i & 8) != 0 ? 0.0f : f2);
    }

    public Zone(double[] data, float theta, String type, float speedLimit) {
        this(data, theta, type);
        this.speedLimit = speedLimit;
    }
}
