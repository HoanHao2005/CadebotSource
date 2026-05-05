package com.ubtechinc.coreservice.headerpowersdk;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderPowerThrowable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\tB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerThrowable;", RobotConst.EMPTY_STR, "()V", "code", RobotConst.EMPTY_STR, "(I)V", "msg", RobotConst.EMPTY_STR, "(Ljava/lang/String;)V", "(ILjava/lang/String;)V", "cause", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "Companion", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerThrowable extends Throwable {
    public static final int CODE_TIME_OUT = 1;
    public static final int CODE_UN_KNOW = 2;
    public static final String MSG_UN_KNOW = "UnKnow error!";
    private final int code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderPowerThrowable(int code, String msg, Throwable cause) {
        super(msg, cause);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.code = code;
    }

    public HeaderPowerThrowable() {
        this(2, MSG_UN_KNOW, new Throwable());
    }

    public HeaderPowerThrowable(int code) {
        this(code, MSG_UN_KNOW, new Throwable());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderPowerThrowable(String msg) {
        this(2, msg, new Throwable());
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderPowerThrowable(int code, String msg) {
        this(code, msg, new Throwable());
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
