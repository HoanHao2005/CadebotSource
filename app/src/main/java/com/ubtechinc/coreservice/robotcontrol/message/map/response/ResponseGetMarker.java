package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: ResponseGetMarker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R$\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/ResponseGetMarker;", RobotConst.EMPTY_STR, "markers", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "([Ljava/lang/String;)V", "getMarkers", "()[Ljava/lang/String;", "setMarkers", "[Ljava/lang/String;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResponseGetMarker {
    private String[] markers;

    public ResponseGetMarker(String[] markers) {
        this.markers = markers;
    }

    public final String[] getMarkers() {
        return this.markers;
    }

    public final void setMarkers(String[] strArr) {
        this.markers = strArr;
    }
}
