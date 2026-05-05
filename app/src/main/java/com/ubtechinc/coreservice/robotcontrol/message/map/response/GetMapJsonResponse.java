package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GetMapJsonResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0002\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetMapJsonResponse;", RobotConst.EMPTY_STR, "md5", RobotConst.EMPTY_STR, "virtualPaths", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", "virtualWalls", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualWallLine;", "qrcodes", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "zones", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Zone;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMd5", "()Ljava/lang/String;", "setMd5", "(Ljava/lang/String;)V", "getQrcodes", "()Ljava/util/List;", "setQrcodes", "(Ljava/util/List;)V", "getVirtualPaths", "setVirtualPaths", "getVirtualWalls", "setVirtualWalls", "getZones", "setZones", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GetMapJsonResponse {
    private String md5;
    private List<? extends QrcodePoint> qrcodes;
    private List<VirtualPathLine> virtualPaths;
    private List<VirtualWallLine> virtualWalls;
    private List<Zone> zones;

    public GetMapJsonResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public GetMapJsonResponse(String md5, List<VirtualPathLine> list, List<VirtualWallLine> list2, List<? extends QrcodePoint> list3, List<Zone> list4) {
        this.md5 = md5;
        this.virtualPaths = list;
        this.virtualWalls = list2;
        this.qrcodes = list3;
        this.zones = list4;
    }

    public /* synthetic */ GetMapJsonResponse(String str, List list, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3, (i & 16) != 0 ? null : list4);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final List<VirtualPathLine> getVirtualPaths() {
        return this.virtualPaths;
    }

    public final void setVirtualPaths(List<VirtualPathLine> list) {
        this.virtualPaths = list;
    }

    public final List<VirtualWallLine> getVirtualWalls() {
        return this.virtualWalls;
    }

    public final void setVirtualWalls(List<VirtualWallLine> list) {
        this.virtualWalls = list;
    }

    public final List<QrcodePoint> getQrcodes() {
        return this.qrcodes;
    }

    public final void setQrcodes(List<? extends QrcodePoint> list) {
        this.qrcodes = list;
    }

    public final List<Zone> getZones() {
        return this.zones;
    }

    public final void setZones(List<Zone> list) {
        this.zones = list;
    }
}
