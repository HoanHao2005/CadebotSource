package com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterceptorParam.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;", RobotConst.EMPTY_STR, FieldConst.TITLE, RobotConst.EMPTY_STR, "strategy", RobotConst.EMPTY_STR, "timeout", RobotConst.EMPTY_STR, "ignoreInterceptFail", RobotConst.EMPTY_STR, "(Ljava/lang/String;IJZ)V", "getIgnoreInterceptFail", "()Z", "setIgnoreInterceptFail", "(Z)V", "getStrategy", "()I", "setStrategy", "(I)V", "getTimeout", "()J", "setTimeout", "(J)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InterceptorParams {
    private boolean ignoreInterceptFail;
    private int strategy;
    private long timeout;
    private String title;

    public InterceptorParams(String title, int strategy, long timeout, boolean ignoreInterceptFail) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.strategy = strategy;
        this.timeout = timeout;
        this.ignoreInterceptFail = ignoreInterceptFail;
    }

    public /* synthetic */ InterceptorParams(String str, int i, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? -2L : j, (i2 & 8) != 0 ? false : z);
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public final void setStrategy(int i) {
        this.strategy = i;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final void setTimeout(long j) {
        this.timeout = j;
    }

    public final boolean getIgnoreInterceptFail() {
        return this.ignoreInterceptFail;
    }

    public final void setIgnoreInterceptFail(boolean z) {
        this.ignoreInterceptFail = z;
    }
}
