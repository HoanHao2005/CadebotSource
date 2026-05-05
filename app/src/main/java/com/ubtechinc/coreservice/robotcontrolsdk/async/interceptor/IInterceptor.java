package com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: IInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptor;", RobotConst.EMPTY_STR, "cancel", RobotConst.EMPTY_STR, "interceptorParams", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;", "isCanceled", RobotConst.EMPTY_STR, "process", "owner", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "callback", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptorCallback;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IInterceptor {
    void cancel();

    InterceptorParams interceptorParams();

    boolean isCanceled();

    void process(AsyncTask<?, ?> owner, IInterceptorCallback callback);
}
