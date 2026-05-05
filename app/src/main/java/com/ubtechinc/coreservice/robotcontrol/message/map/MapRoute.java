package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapRoute.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapRoute;", RobotConst.EMPTY_STR, "id", RobotConst.EMPTY_STR, "name", "points", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "pointIds", "getPointIds", "setPointIds", "getPoints", "()Ljava/util/List;", "setPoints", "(Ljava/util/List;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class MapRoute {
    private String id;
    private String name;
    private String pointIds;
    private List<? extends LogicMapPoint> points;

    public MapRoute() {
        this(null, null, null, 7, null);
    }

    public MapRoute(String id, String name, List<? extends LogicMapPoint> list) {
        this.id = id;
        this.name = name;
        this.points = list;
    }

    public /* synthetic */ MapRoute(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<LogicMapPoint> getPoints() {
        return this.points;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPoints(List<? extends LogicMapPoint> list) {
        this.points = list;
    }

    public final String getPointIds() {
        return this.pointIds;
    }

    public final void setPointIds(String str) {
        this.pointIds = str;
    }
}
