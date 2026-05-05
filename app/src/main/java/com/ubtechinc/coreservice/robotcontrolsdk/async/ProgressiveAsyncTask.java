package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtrobot.async.ProgressCallback;
import java.lang.Throwable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ProgressiveAsyncTask.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u0003*\u0004\b\u0002\u0010\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0005B!\b\u0016\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB?\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007¢\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00028\u0002¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", "D", "F", RobotConst.EMPTY_STR, "P", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "deferred", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveDeferredObject;", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveDeferredObject;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "runOn", "Lkotlinx/coroutines/CoroutineDispatcher;", "responseOn", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveDeferredObject;)V", "progress", "callback", "Lcom/ubtrobot/async/ProgressCallback;", "report", RobotConst.EMPTY_STR, "(Ljava/lang/Object;)Z", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ProgressiveAsyncTask<D, F extends Throwable, P> extends AsyncTask<D, F> {
    public ProgressiveAsyncTask() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProgressiveAsyncTask(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, ProgressiveDeferredObject progressiveDeferredObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        coroutineScope = (i & 1) != 0 ? RobotControlManager.INSTANCE.get().getScope() : coroutineScope;
        coroutineDispatcher = (i & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher;
        coroutineDispatcher2 = (i & 4) != 0 ? Dispatchers.getMain() : coroutineDispatcher2;
        this(coroutineScope, coroutineDispatcher, coroutineDispatcher2, (i & 8) != 0 ? new ProgressiveDeferredObject(coroutineScope, coroutineDispatcher, coroutineDispatcher2) : progressiveDeferredObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressiveAsyncTask(CoroutineScope scope, CoroutineDispatcher runOn, CoroutineDispatcher responseOn, ProgressiveDeferredObject<D, F, P> deferred) {
        super(scope, runOn, responseOn, deferred);
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(runOn, "runOn");
        Intrinsics.checkNotNullParameter(responseOn, "responseOn");
        Intrinsics.checkNotNullParameter(deferred, "deferred");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressiveAsyncTask(ProgressiveDeferredObject<D, F, P> deferred) {
        this(RobotControlManager.INSTANCE.get().getScope(), Dispatchers.getDefault(), Dispatchers.getMain(), deferred);
        Intrinsics.checkNotNullParameter(deferred, "deferred");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressiveAsyncTask(CoroutineScope scope) {
        this(scope, Dispatchers.getDefault(), Dispatchers.getMain(), new ProgressiveDeferredObject(scope, Dispatchers.getDefault(), Dispatchers.getMain()));
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    public final boolean report(P progress) {
        return ((ProgressiveDeferredObject) getMDeferred()).report(progress);
    }

    public final ProgressiveAsyncTask<D, F, P> progress(ProgressCallback<? super P> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ProgressiveDeferredObject) getMDeferred()).progress(callback);
        return this;
    }
}
