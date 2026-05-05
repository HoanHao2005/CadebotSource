package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.NoiseArea;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetNoiseResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetNoiseResponse;", RobotConst.EMPTY_STR, MapJsonKey.POINTS.LIST, RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/NoiseArea;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GetNoiseResponse {
    private List<NoiseArea> list;

    public GetNoiseResponse(List<NoiseArea> list) {
        this.list = list;
    }

    public final List<NoiseArea> getList() {
        return this.list;
    }

    public final void setList(List<NoiseArea> list) {
        this.list = list;
    }
}
