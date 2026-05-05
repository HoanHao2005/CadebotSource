package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WithMd5Response.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/WithMd5Response;", RobotConst.EMPTY_STR, "success", RobotConst.EMPTY_STR, "md5", RobotConst.EMPTY_STR, "(ZLjava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "setMd5", "(Ljava/lang/String;)V", "getSuccess", "()Z", "setSuccess", "(Z)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WithMd5Response {
    private String md5;
    private boolean success;

    public WithMd5Response() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public WithMd5Response(boolean success, String md5) {
        this.success = success;
        this.md5 = md5;
    }

    public /* synthetic */ WithMd5Response(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : str);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
