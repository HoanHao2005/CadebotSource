package com.ubtechinc.coreservice.robotcontrolsdk.exception;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AdverScreenException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/exception/AdverScreenException;", RobotConst.EMPTY_STR, "message", RobotConst.EMPTY_STR, "cause", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AdverScreenException extends Throwable {
    public AdverScreenException(String message, Throwable cause) {
        super(message, cause);
    }

    public /* synthetic */ AdverScreenException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, th);
    }
}
