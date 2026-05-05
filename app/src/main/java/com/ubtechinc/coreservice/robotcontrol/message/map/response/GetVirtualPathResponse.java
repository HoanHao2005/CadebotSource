package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GetVirtualPathResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetVirtualPathResponse;", RobotConst.EMPTY_STR, MapJsonKey.POINTS.LIST, RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GetVirtualPathResponse {
    private List<VirtualPathLine> list;

    public GetVirtualPathResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GetVirtualPathResponse(List<VirtualPathLine> list) {
        this.list = list;
    }

    public /* synthetic */ GetVirtualPathResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public final List<VirtualPathLine> getList() {
        return this.list;
    }

    public final void setList(List<VirtualPathLine> list) {
        this.list = list;
    }
}
