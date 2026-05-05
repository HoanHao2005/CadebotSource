package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtrobot.async.AlwaysCallback;
import com.ubtrobot.async.CancelledCallback;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import com.ubtrobot.async.ProgressCallback;
import com.ubtrobot.async.ProgressiveDeferred;
import com.ubtrobot.async.ProgressivePromise;
import java.lang.Throwable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: ProgressiveDeferredObject.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u0003*\u0004\b\u0002\u0010\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00052\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006B#\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ6\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u001a\u0010\u0012\u001a\u0016\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u0000\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J*\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0017H\u0016J*\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u0019H\u0016J*\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00020\u000fH\u0016J\u001a\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0011H\u0016J\u0017\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010 R\u001e\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\b\u0000\u0012\u00028\u0002\u0018\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveDeferredObject;", "D", "F", RobotConst.EMPTY_STR, "P", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AbsPromise;", "Lcom/ubtrobot/async/ProgressiveDeferred;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "runOn", "Lkotlinx/coroutines/CoroutineDispatcher;", "responseOn", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;)V", "progressCallbacks", RobotConst.EMPTY_STR, "Lcom/ubtrobot/async/ProgressCallback;", "always", "Lcom/ubtrobot/async/ProgressivePromise;", "callback", "Lcom/ubtrobot/async/AlwaysCallback;", "cancelled", "Lcom/ubtrobot/async/CancelledCallback;", "done", "Lcom/ubtrobot/async/DoneCallback;", "fail", "Lcom/ubtrobot/async/FailCallback;", "progress", "promise", "reject", RobotConst.EMPTY_STR, "(Ljava/lang/Throwable;)Z", "report", "(Ljava/lang/Object;)Z", "resolve", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProgressiveDeferredObject<D, F extends Throwable, P> extends AbsPromise<D, F> implements ProgressiveDeferred<D, F, P> {
    private final List<ProgressCallback<? super P>> progressCallbacks;

    public ProgressiveDeferredObject() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ ProgressiveDeferredObject(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RobotControlManager.INSTANCE.get().getScope() : coroutineScope, (i & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher, (i & 4) != 0 ? Dispatchers.getMain() : mainCoroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressiveDeferredObject(CoroutineScope scope, CoroutineDispatcher runOn, CoroutineDispatcher responseOn) {
        super(scope, runOn, responseOn);
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(runOn, "runOn");
        Intrinsics.checkNotNullParameter(responseOn, "responseOn");
        this.progressCallbacks = new LinkedList();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Deferred
    public boolean resolve(D resolve) {
        return super.resolve(resolve);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Deferred
    public boolean reject(F reject) {
        return super.reject(reject);
    }

    @Override // com.ubtrobot.async.ProgressiveDeferred
    public boolean report(P progress) {
        boolean z;
        synchronized (this) {
            if (!isPending()) {
                z = false;
            } else {
                Iterator<ProgressCallback<? super P>> it = this.progressCallbacks.iterator();
                while (it.hasNext()) {
                    BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new ProgressiveDeferredObject$report$1$1(this, it.next(), progress, null), 3, null);
                }
                z = true;
            }
        }
        return z;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> done(DoneCallback<? super D> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.done((DoneCallback) callback);
        return this;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> always(AlwaysCallback<? super D, ? super F> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.always((AlwaysCallback) callback);
        return this;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> fail(FailCallback<? super F> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.fail((FailCallback) callback);
        return this;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> cancelled(CancelledCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.cancelled(callback);
        return this;
    }

    @Override // com.ubtrobot.async.ProgressivePromise
    public ProgressivePromise<D, F, P> progress(ProgressCallback<? super P> callback) {
        ProgressiveDeferredObject<D, F, P> progressiveDeferredObject;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (isPending()) {
                this.progressCallbacks.add(callback);
            }
            progressiveDeferredObject = this;
        }
        return progressiveDeferredObject;
    }

    @Override // com.ubtrobot.async.Deferred
    public ProgressivePromise<D, F, P> promise() {
        return this;
    }
}
