package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: PushMode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/PushMode;", RobotConst.EMPTY_STR, "type", RobotConst.EMPTY_STR, "mode", "(Ljava/lang/String;Ljava/lang/String;)V", "getMode", "()Ljava/lang/String;", "setMode", "(Ljava/lang/String;)V", "getType", "setType", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PushMode {
    private String mode;
    private String type;

    public PushMode(String type, String mode) {
        this.type = type;
        this.mode = mode;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getType() {
        return this.type;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
