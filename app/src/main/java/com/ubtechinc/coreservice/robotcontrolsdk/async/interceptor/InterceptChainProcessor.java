package com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.NetUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterceptChainProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u001e\u0010\u0019\u001a\u00020\u00172\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00172\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001bJ\u0016\u0010\u001f\u001a\u00020\u00172\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001bJ\u001e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001bJ\u000e\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptChainProcessor;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "getTAG", "()Ljava/lang/String;", "canceled", RobotConst.EMPTY_STR, "getCanceled", "()Z", "setCanceled", "(Z)V", "interceptors", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptor;", "getInterceptors", "()Ljava/util/List;", "interceptors$delegate", "Lkotlin/Lazy;", "addInterceptor", "interceptor", "cancel", RobotConst.EMPTY_STR, "clearInterceptor", "doRejectTaskAfterFail", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "exception", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "doTaskAfterProcessInterceptor", "process", "processInterceptor", "index", RobotConst.EMPTY_STR, "removeInterceptor", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InterceptChainProcessor {
    private volatile boolean canceled;
    private final String TAG = "InterceptChainProcessor";

    /* JADX INFO: renamed from: interceptors$delegate, reason: from kotlin metadata */
    private final Lazy interceptors = LazyKt.lazy(new Function0<List<IInterceptor>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptChainProcessor$interceptors$2
        @Override // kotlin.jvm.functions.Function0
        public final List<IInterceptor> invoke() {
            return new ArrayList();
        }
    });

    public final String getTAG() {
        return this.TAG;
    }

    public final List<IInterceptor> getInterceptors() {
        return (List) this.interceptors.getValue();
    }

    public final boolean getCanceled() {
        return this.canceled;
    }

    public final void setCanceled(boolean z) {
        this.canceled = z;
    }

    public final void process(AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LogUtils.d(this.TAG + " process 000");
        if (getInterceptors().isEmpty()) {
            doTaskAfterProcessInterceptor(task);
            return;
        }
        LogUtils.d(this.TAG + " process 111");
        synchronized (this) {
            this.canceled = false;
            Unit unit = Unit.INSTANCE;
        }
        processInterceptor(0, task);
    }

    public final void processInterceptor(final int index, final AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LogUtils.d(this.TAG + " processInterceptor 000");
        synchronized (this) {
            if (this.canceled) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            LogUtils.d(this.TAG + " processInterceptor 111 index: " + index + ", size: " + getInterceptors().size());
            if (index >= getInterceptors().size()) {
                doTaskAfterProcessInterceptor(task);
                return;
            }
            final IInterceptor interceptor = getInterceptors().get(index);
            if (interceptor == null) {
                processInterceptor(index + 1, task);
            } else {
                interceptor.process(task, new IInterceptorCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptChainProcessor.processInterceptor.2
                    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptorCallback
                    public void onStart() {
                        LogUtils.d(InterceptChainProcessor.this.getTAG() + " onStart " + interceptor.getClass().getName());
                    }

                    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptorCallback
                    public void onIntercptorFinish(boolean success, int code, CodeException exception, Object result) {
                        LogUtils.d(InterceptChainProcessor.this.getTAG() + " onIntercptorFinish " + interceptor.getClass().getName() + " code: " + code + ", exception: " + exception + ", result: " + result);
                        if (success) {
                            InterceptChainProcessor.this.processInterceptor(index + 1, task);
                            return;
                        }
                        InterceptorParams params = interceptor.interceptorParams();
                        if (params != null && params.getIgnoreInterceptFail()) {
                            InterceptChainProcessor.this.processInterceptor(index + 1, task);
                        } else {
                            InterceptChainProcessor.this.doRejectTaskAfterFail(task, exception == null ? new CodeException(code, NetUtils.TYPE_UNKNOW) : exception);
                        }
                    }
                });
            }
        }
    }

    public final void doTaskAfterProcessInterceptor(AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this) {
            if (this.canceled) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            task.realStart();
        }
    }

    public final void doRejectTaskAfterFail(AsyncTask<?, ?> task, CodeException exception) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(exception, "exception");
        synchronized (this) {
            if (this.canceled) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            task.reject(exception);
            ((BaseRobotControl) MapService.INSTANCE.get()).removeTask(task);
        }
    }

    public final void cancel() {
        synchronized (this) {
            this.canceled = true;
            Unit unit = Unit.INSTANCE;
        }
        try {
            int size = getInterceptors().size();
            if (size < 1) {
                return;
            }
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                IInterceptor item = getInterceptors().get(i);
                if (item != null) {
                    item.cancel();
                }
                i = i2;
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public final boolean addInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return getInterceptors().add(interceptor);
    }

    public final boolean removeInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return getInterceptors().remove(interceptor);
    }

    public final void clearInterceptor() {
        getInterceptors().clear();
    }
}
