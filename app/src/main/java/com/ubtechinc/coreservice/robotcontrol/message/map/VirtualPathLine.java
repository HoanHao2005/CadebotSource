package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VirtualPathLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, "type", RobotConst.EMPTY_STR, "([FLjava/lang/String;)V", "getData", "()[F", "setData", "([F)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VirtualPathLine {
    private float[] data;
    private String type;

    public VirtualPathLine() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public VirtualPathLine(float[] data, String type) {
        this.data = data;
        this.type = type;
    }

    public /* synthetic */ VirtualPathLine(float[] fArr, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fArr, (i & 2) != 0 ? null : str);
    }

    public final float[] getData() {
        return this.data;
    }

    public final void setData(float[] fArr) {
        this.data = fArr;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
