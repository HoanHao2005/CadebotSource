package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtrobot.async.Deferred;
import com.ubtrobot.async.Promise;
import java.lang.Throwable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: DeferredObject.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0005B#\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0016J\u0017\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/DeferredObject;", "D", "F", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AbsPromise;", "Lcom/ubtrobot/async/Deferred;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "runOn", "Lkotlinx/coroutines/CoroutineDispatcher;", "responseOn", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;)V", "promise", "Lcom/ubtrobot/async/Promise;", "reject", RobotConst.EMPTY_STR, "(Ljava/lang/Throwable;)Z", "resolve", "(Ljava/lang/Object;)Z", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeferredObject<D, F extends Throwable> extends AbsPromise<D, F> implements Deferred<D, F> {
    public DeferredObject() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ DeferredObject(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RobotControlManager.INSTANCE.get().getScope() : coroutineScope, (i & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher, (i & 4) != 0 ? Dispatchers.getMain() : mainCoroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeferredObject(CoroutineScope scope, CoroutineDispatcher runOn, CoroutineDispatcher responseOn) {
        super(scope, runOn, responseOn);
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(runOn, "runOn");
        Intrinsics.checkNotNullParameter(responseOn, "responseOn");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Deferred
    public boolean resolve(D resolve) {
        return super.resolve(resolve);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise, com.ubtrobot.async.Deferred
    public boolean reject(F reject) {
        return super.reject(reject);
    }

    @Override // com.ubtrobot.async.Deferred
    public Promise<D, F> promise() {
        return this;
    }
}
