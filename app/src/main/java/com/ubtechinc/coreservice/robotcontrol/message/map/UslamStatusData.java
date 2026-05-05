package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UslamStatusData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/UslamStatusData;", RobotConst.EMPTY_STR, "code", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "(IFFF)V", "getCode", "()I", "setCode", "(I)V", "getTheta", "()F", "setTheta", "(F)V", "getX", "setX", "getY", "setY", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UslamStatusData {
    private int code;
    private float theta;
    private float x;
    private float y;

    public UslamStatusData() {
        this(0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public UslamStatusData(int code, float x, float y, float theta) {
        this.code = code;
        this.x = x;
        this.y = y;
        this.theta = theta;
    }

    public /* synthetic */ UslamStatusData(int i, float f, float f2, float f3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapConst.USLAM_UN_RECEIVE : i, (i2 & 2) != 0 ? 0.0f : f, (i2 & 4) != 0 ? 0.0f : f2, (i2 & 8) != 0 ? 0.0f : f3);
    }

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final float getTheta() {
        return this.theta;
    }

    public final void setTheta(float f) {
        this.theta = f;
    }
}
