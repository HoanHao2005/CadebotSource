package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetLogicPointsResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetLogicPointsResponse;", RobotConst.EMPTY_STR, MapJsonKey.POINTS.LIST, RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GetLogicPointsResponse {
    private final List<LogicMapPoint> list;

    /* JADX WARN: Multi-variable type inference failed */
    public GetLogicPointsResponse(List<? extends LogicMapPoint> list) {
        this.list = list;
    }

    public final List<LogicMapPoint> getList() {
        return this.list;
    }
}
