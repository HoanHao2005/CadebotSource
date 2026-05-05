package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor;
import com.ubtrobot.async.Promise;
import java.lang.Throwable;
import kotlin.Metadata;

/* JADX INFO: compiled from: AsyncPromise.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0006H&J\u0012\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\u0012\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H&¨\u0006\u0015"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncPromise;", "D", "F", RobotConst.EMPTY_STR, "Lcom/ubtrobot/async/Promise;", "addInterceptor", RobotConst.EMPTY_STR, "intercepter", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptor;", "clearInterceptor", "conflictStrategy", "strategy", RobotConst.EMPTY_STR, "ignoreInterceptFail", "ignore", RobotConst.EMPTY_STR, "interceptorTimeout", "timeout", RobotConst.EMPTY_STR, "removeInterceptor", "start", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AsyncPromise<D, F extends Throwable> extends Promise<D, F> {
    void addInterceptor(IInterceptor intercepter);

    void clearInterceptor();

    void conflictStrategy(int strategy);

    void ignoreInterceptFail(boolean ignore);

    void interceptorTimeout(long timeout);

    void removeInterceptor(IInterceptor intercepter);

    AsyncPromise<D, F> start();

    /* JADX INFO: compiled from: AsyncPromise.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void conflictStrategy$default(AsyncPromise asyncPromise, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: conflictStrategy");
            }
            if ((i2 & 1) != 0) {
                i = 0;
            }
            asyncPromise.conflictStrategy(i);
        }

        public static /* synthetic */ void interceptorTimeout$default(AsyncPromise asyncPromise, long j, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interceptorTimeout");
            }
            if ((i & 1) != 0) {
                j = 0;
            }
            asyncPromise.interceptorTimeout(j);
        }

        public static /* synthetic */ void ignoreInterceptFail$default(AsyncPromise asyncPromise, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ignoreInterceptFail");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            asyncPromise.ignoreInterceptFail(z);
        }
    }
}
