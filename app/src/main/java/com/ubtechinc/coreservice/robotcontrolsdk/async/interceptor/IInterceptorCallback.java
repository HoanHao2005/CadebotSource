package com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IInterceptorCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptorCallback;", RobotConst.EMPTY_STR, "onIntercptorFinish", RobotConst.EMPTY_STR, "success", RobotConst.EMPTY_STR, "code", RobotConst.EMPTY_STR, "exception", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "result", "onStart", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IInterceptorCallback {
    void onIntercptorFinish(boolean success, int code, CodeException exception, Object result);

    void onStart();
}
