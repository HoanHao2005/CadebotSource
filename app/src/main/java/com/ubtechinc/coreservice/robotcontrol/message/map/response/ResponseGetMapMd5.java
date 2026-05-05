package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ResponseGetMapMd5.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/ResponseGetMapMd5;", RobotConst.EMPTY_STR, "mapName", RobotConst.EMPTY_STR, "md5", "(Ljava/lang/String;Ljava/lang/String;)V", "getMapName", "()Ljava/lang/String;", "setMapName", "(Ljava/lang/String;)V", "getMd5", "setMd5", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResponseGetMapMd5 {
    private String mapName;
    private String md5;

    public ResponseGetMapMd5() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ResponseGetMapMd5(String mapName, String md5) {
        this.mapName = mapName;
        this.md5 = md5;
    }

    public /* synthetic */ ResponseGetMapMd5(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getMapName() {
        return this.mapName;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final void setMapName(String str) {
        this.mapName = str;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }
}
