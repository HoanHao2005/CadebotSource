package com.ubtechinc.coreservice.robotcontrol.message.map;

import android.text.TextUtils;
import androidx.core.app.FrameMetricsAggregator;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrcodePoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0010\u0010*\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0000R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001c¨\u0006+"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", RobotConst.EMPTY_STR, "id", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "name", "keyFrameIndex", RobotConst.EMPTY_STR, "offestX", "offestY", "offsetTheta", "(Ljava/lang/String;DDDLjava/lang/String;IDDD)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getKeyFrameIndex", "()I", "setKeyFrameIndex", "(I)V", "getName", "setName", "getOffestX", "()D", "setOffestX", "(D)V", "getOffestY", "setOffestY", "getOffsetTheta", "setOffsetTheta", "getTheta", "setTheta", "getX", "setX", "getY", "setY", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, "isChanged", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class QrcodePoint {
    private String id;

    @SerializedName("keyFrame_index")
    private int keyFrameIndex;
    private String name;

    @SerializedName("offest_x")
    private double offestX;

    @SerializedName("offest_y")
    private double offestY;

    @SerializedName("offset_theta")
    private double offsetTheta;
    private double theta;
    private double x;
    private double y;

    public QrcodePoint() {
        this(null, 0.0d, 0.0d, 0.0d, null, 0, 0.0d, 0.0d, 0.0d, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public QrcodePoint(String id, double x, double y, double theta, String name, int keyFrameIndex, double offestX, double offestY, double offsetTheta) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.theta = theta;
        this.name = name;
        this.keyFrameIndex = keyFrameIndex;
        this.offestX = offestX;
        this.offestY = offestY;
        this.offsetTheta = offsetTheta;
    }

    public /* synthetic */ QrcodePoint(String str, double d, double d2, double d3, String str2, int i, double d4, double d5, double d6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0.0d : d, (i2 & 4) != 0 ? 0.0d : d2, (i2 & 8) != 0 ? 0.0d : d3, (i2 & 16) == 0 ? str2 : null, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? 0.0d : d4, (i2 & 128) != 0 ? 0.0d : d5, (i2 & 256) == 0 ? d6 : 0.0d);
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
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

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final int getKeyFrameIndex() {
        return this.keyFrameIndex;
    }

    public final void setKeyFrameIndex(int i) {
        this.keyFrameIndex = i;
    }

    public final double getOffestX() {
        return this.offestX;
    }

    public final void setOffestX(double d) {
        this.offestX = d;
    }

    public final double getOffestY() {
        return this.offestY;
    }

    public final void setOffestY(double d) {
        this.offestY = d;
    }

    public final double getOffsetTheta() {
        return this.offsetTheta;
    }

    public final void setOffsetTheta(double d) {
        this.offsetTheta = d;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof QrcodePoint)) {
            return false;
        }
        return TextUtils.equals(this.id, ((QrcodePoint) other).id);
    }

    public final boolean isChanged(QrcodePoint other) {
        if (Intrinsics.areEqual(this, other)) {
            if (this.x == other.x) {
                if (this.y == other.y) {
                    if (!(this.theta == other.theta)) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
