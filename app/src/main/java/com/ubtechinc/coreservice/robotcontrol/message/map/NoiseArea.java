package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NoiseArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/NoiseArea;", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, "radius", RobotConst.EMPTY_STR, "type", RobotConst.EMPTY_STR, "([FFLjava/lang/String;)V", "getData", "()[F", "setData", "([F)V", "getRadius", "()F", "setRadius", "(F)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NoiseArea {
    private float[] data;
    private float radius;
    private String type;

    public NoiseArea() {
        this(null, 0.0f, null, 7, null);
    }

    public NoiseArea(float[] data, float radius, String type) {
        this.data = data;
        this.radius = radius;
        this.type = type;
    }

    public /* synthetic */ NoiseArea(float[] fArr, float f, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fArr, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? null : str);
    }

    public final float[] getData() {
        return this.data;
    }

    public final void setData(float[] fArr) {
        this.data = fArr;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
