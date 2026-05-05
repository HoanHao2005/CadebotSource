package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapMetaData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapMetaData;", RobotConst.EMPTY_STR, "width", RobotConst.EMPTY_STR, "height", "resolution", "origin", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Origin;", "(FFFLcom/ubtechinc/coreservice/robotcontrol/message/map/response/Origin;)V", "getHeight", "()F", "setHeight", "(F)V", "getOrigin", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Origin;", "setOrigin", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Origin;)V", "getResolution", "setResolution", "getWidth", "setWidth", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapMetaData {
    private float height;
    private Origin origin;
    private float resolution;
    private float width;

    public MapMetaData(float width, float height, float resolution, Origin origin) {
        this.width = width;
        this.height = height;
        this.resolution = resolution;
        this.origin = origin;
    }

    public /* synthetic */ MapMetaData(float f, float f2, float f3, Origin origin, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, origin);
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final float getResolution() {
        return this.resolution;
    }

    public final void setResolution(float f) {
        this.resolution = f;
    }

    public final Origin getOrigin() {
        return this.origin;
    }

    public final void setOrigin(Origin origin) {
        this.origin = origin;
    }
}
