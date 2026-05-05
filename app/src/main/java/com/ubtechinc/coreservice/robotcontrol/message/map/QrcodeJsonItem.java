package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: QrcodeJsonItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodeJsonItem;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/IMapJsonItem;", "type", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "mapJsonItemType", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QrcodeJsonItem implements IMapJsonItem {
    private String type;

    public QrcodeJsonItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public QrcodeJsonItem(String type, List<QrcodePoint> list) {
        this.type = type;
    }

    public /* synthetic */ QrcodeJsonItem(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "qrcode" : str, (i & 2) != 0 ? null : list);
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    @Override // com.ubtechinc.coreservice.robotcontrol.message.map.IMapJsonItem
    public String mapJsonItemType() {
        return this.type;
    }
}
