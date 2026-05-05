package com.ubtechinc.coreservice.robotcontrolsdk.async;

import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtrobot.async.AlwaysCallback;
import com.ubtrobot.async.CancelledCallback;
import com.ubtrobot.async.CancelledException;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import com.ubtrobot.async.Promise;
import java.lang.Throwable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AbsPromise.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B#\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ2\u0010$\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u001a\u0010%\u001a\u0016\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u0000\u0012\b\b\u0000\u0012\u0004\u0018\u00018\u00010\u000fH\u0016J\b\u0010&\u001a\u00020'H\u0016J\u001e\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0011H\u0016J\b\u0010)\u001a\u00020*H\u0002J$\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u000e\u0010%\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0013H\u0016J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u000e\u0010%\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u0017H\u0016J\u000f\u0010-\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010.J*\u0010-\u001a\u0004\u0018\u00018\u00002\u0006\u0010/\u001a\u00020'2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0082\u0002¢\u0006\u0002\u00104J\"\u0010-\u001a\u0004\u0018\u00018\u00002\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0002\u00105J\u000f\u00106\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u00107J!\u00108\u001a\u0004\u0018\u00018\u00002\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0002\u00105J\b\u00109\u001a\u00020'H\u0016J\b\u0010:\u001a\u00020'H\u0016J\b\u0010;\u001a\u00020'H\u0016J\b\u0010<\u001a\u00020'H\u0016J\u0006\u0010=\u001a\u00020*J\u0017\u0010>\u001a\u00020'2\b\u0010>\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010?J\u0017\u0010@\u001a\u00020'2\b\u0010@\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010AJ\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010B\u001a\u00020\bH\u0016J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u00020*H\u0016J\b\u0010D\u001a\u00020\fH\u0016JA\u0010E\u001a\u00020*2\u0016\u0010%\u001a\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\u000f2\u0006\u0010D\u001a\u00020\f2\b\u0010F\u001a\u0004\u0018\u00018\u00002\b\u0010>\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0002\u0010GJ'\u0010E\u001a\u00020*2\u0006\u0010H\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00018\u00002\b\u0010>\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010IJ\b\u0010J\u001a\u00020*H\u0002J\u0010\u0010J\u001a\u00020*2\u0006\u0010%\u001a\u00020\u0011H\u0002J\u0017\u0010K\u001a\u00020*2\b\u0010F\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010LJ'\u0010K\u001a\u00020*2\u000e\u0010%\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00132\b\u0010F\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010MJ\u0015\u0010N\u001a\u00020*2\u0006\u0010O\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010PJ'\u0010N\u001a\u00020*2\u000e\u0010%\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u00172\b\u0010O\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0002\u0010QJ\u0018\u0010R\u001a\u00020*2\u0006\u0010/\u001a\u00020'2\u0006\u00100\u001a\u000201H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00018\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006S"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AbsPromise;", "D", "F", RobotConst.EMPTY_STR, "Lcom/ubtrobot/async/Promise;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "runOn", "Lkotlinx/coroutines/CoroutineDispatcher;", "responseOn", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_state", RobotConst.EMPTY_STR, "alwaysCallbacks", RobotConst.EMPTY_STR, "Lcom/ubtrobot/async/AlwaysCallback;", "cancelledCallback", "Lcom/ubtrobot/async/CancelledCallback;", "doneCallbacks", "Lcom/ubtrobot/async/DoneCallback;", "exception", "Ljava/lang/Throwable;", "failCallbacks", "Lcom/ubtrobot/async/FailCallback;", "getResponseOn", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setResponseOn", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "result", "Ljava/lang/Object;", "getRunOn", "setRunOn", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "always", "callback", "cancel", RobotConst.EMPTY_STR, "cancelled", "clearCallbacksLocked", RobotConst.EMPTY_STR, "done", "fail", "get", "()Ljava/lang/Object;", "interruptibly", "timeout", RobotConst.EMPTY_STR, "unit", "Ljava/util/concurrent/TimeUnit;", "(ZJLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "getFail", "()Ljava/lang/Throwable;", "getInterruptibly", "isCanceled", "isPending", "isRejected", "isResolved", "onClearCallbacks", "reject", "(Ljava/lang/Throwable;)Z", "resolve", "(Ljava/lang/Object;)Z", "dispatcher", "start", "state", "triggerAlwaysLocked", "resolved", "(Lcom/ubtrobot/async/AlwaysCallback;ILjava/lang/Object;Ljava/lang/Throwable;)V", NotificationCompat.CATEGORY_STATUS, "(ILjava/lang/Object;Ljava/lang/Throwable;)V", "triggerCancelledLocked", "triggerDoneLocked", "(Ljava/lang/Object;)V", "(Lcom/ubtrobot/async/DoneCallback;Ljava/lang/Object;)V", "triggerFailLocked", "rejected", "(Ljava/lang/Throwable;)V", "(Lcom/ubtrobot/async/FailCallback;Ljava/lang/Throwable;)V", "waitSafely", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class AbsPromise<D, F extends Throwable> implements Promise<D, F> {
    private int _state;
    private final List<AlwaysCallback<? super D, ? super F>> alwaysCallbacks;
    private final List<CancelledCallback> cancelledCallback;
    private final List<DoneCallback<? super D>> doneCallbacks;
    private F exception;
    private final List<FailCallback<? super F>> failCallbacks;
    private CoroutineDispatcher responseOn;
    private D result;
    private CoroutineDispatcher runOn;
    private CoroutineScope scope;

    public AbsPromise() {
        this(null, null, null, 7, null);
    }

    public AbsPromise(CoroutineScope scope, CoroutineDispatcher runOn, CoroutineDispatcher responseOn) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(runOn, "runOn");
        Intrinsics.checkNotNullParameter(responseOn, "responseOn");
        this.scope = scope;
        this.runOn = runOn;
        this.responseOn = responseOn;
        this.doneCallbacks = new LinkedList();
        this.failCallbacks = new LinkedList();
        this.cancelledCallback = new LinkedList();
        this.alwaysCallbacks = new LinkedList();
    }

    public /* synthetic */ AbsPromise(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RobotControlManager.INSTANCE.get().getScope() : coroutineScope, (i & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher, (i & 4) != 0 ? Dispatchers.getMain() : mainCoroutineDispatcher);
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final void setScope(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.scope = coroutineScope;
    }

    public final CoroutineDispatcher getRunOn() {
        return this.runOn;
    }

    public final void setRunOn(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        this.runOn = coroutineDispatcher;
    }

    public final CoroutineDispatcher getResponseOn() {
        return this.responseOn;
    }

    public final void setResponseOn(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        this.responseOn = coroutineDispatcher;
    }

    @Override // com.ubtrobot.async.Promise
    /* JADX INFO: renamed from: state, reason: from getter */
    public int get_state() {
        return this._state;
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean isCanceled() {
        return this._state == 3;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isPending() {
        return this._state == 0;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isResolved() {
        return this._state == 2;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isRejected() {
        return this._state == 1;
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean cancel() {
        boolean z;
        synchronized (this) {
            if (!isPending()) {
                z = false;
            } else {
                this._state = 3;
                triggerCancelledLocked();
                z = true;
            }
        }
        return z;
    }

    private final void triggerCancelledLocked() {
        for (CancelledCallback callback : this.cancelledCallback) {
            triggerCancelledLocked(callback);
        }
        Iterator<AlwaysCallback<? super D, ? super F>> it = this.alwaysCallbacks.iterator();
        while (it.hasNext()) {
            triggerAlwaysLocked(it.next(), 3, null, null);
        }
        clearCallbacksLocked();
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerCancelledLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AbsPromise.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerCancelledLocked$1", f = "AbsPromise.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class C00271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CancelledCallback $callback;
        int label;
        final /* synthetic */ AbsPromise<D, F> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00271(AbsPromise<D, F> absPromise, CancelledCallback cancelledCallback, Continuation<? super C00271> continuation) {
            super(2, continuation);
            this.this$0 = absPromise;
            this.$callback = cancelledCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00271(this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerCancelledLocked$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AbsPromise.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerCancelledLocked$1$1", f = "AbsPromise.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CancelledCallback $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00071(CancelledCallback cancelledCallback, Continuation<? super C00071> continuation) {
                super(2, continuation);
                this.$callback = cancelledCallback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00071(this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$callback.onCancelled();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(this.this$0.getResponseOn(), new C00071(this.$callback, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerCancelledLocked(CancelledCallback callback) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C00271(this, callback, null), 3, null);
    }

    public Promise<D, F> runOn(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.runOn = dispatcher;
        return this;
    }

    public Promise<D, F> responseOn(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.responseOn = dispatcher;
        return this;
    }

    public boolean resolve(D resolve) {
        boolean z;
        synchronized (this) {
            if (!isPending()) {
                z = false;
            } else {
                this._state = 2;
                this.result = resolve;
                triggerDoneLocked(resolve);
                z = true;
            }
        }
        return z;
    }

    private final void triggerDoneLocked(D resolved) {
        Iterator<DoneCallback<? super D>> it = this.doneCallbacks.iterator();
        while (it.hasNext()) {
            triggerDoneLocked(it.next(), resolved);
        }
        Iterator<AlwaysCallback<? super D, ? super F>> it2 = this.alwaysCallbacks.iterator();
        while (it2.hasNext()) {
            triggerAlwaysLocked(it2.next(), 2, resolved, null);
        }
        clearCallbacksLocked();
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerDoneLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AbsPromise.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerDoneLocked$1", f = "AbsPromise.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class C00281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DoneCallback<? super D> $callback;
        final /* synthetic */ D $resolved;
        int label;
        final /* synthetic */ AbsPromise<D, F> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00281(AbsPromise<D, F> absPromise, DoneCallback<? super D> doneCallback, D d, Continuation<? super C00281> continuation) {
            super(2, continuation);
            this.this$0 = absPromise;
            this.$callback = doneCallback;
            this.$resolved = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00281(this.this$0, this.$callback, this.$resolved, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerDoneLocked$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AbsPromise.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerDoneLocked$1$1", f = "AbsPromise.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ DoneCallback<? super D> $callback;
            final /* synthetic */ D $resolved;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00081(DoneCallback<? super D> doneCallback, D d, Continuation<? super C00081> continuation) {
                super(2, continuation);
                this.$callback = doneCallback;
                this.$resolved = d;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00081(this.$callback, this.$resolved, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$callback.onDone(this.$resolved);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(this.this$0.getResponseOn(), new C00081(this.$callback, this.$resolved, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerDoneLocked(DoneCallback<? super D> callback, D resolved) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C00281(this, callback, resolved, null), 3, null);
    }

    private final void clearCallbacksLocked() {
        this.doneCallbacks.clear();
        this.failCallbacks.clear();
        this.cancelledCallback.clear();
        this.alwaysCallbacks.clear();
        onClearCallbacks();
    }

    public final void onClearCallbacks() {
    }

    public final void triggerAlwaysLocked(int status, D result, F reject) {
        Iterator<AlwaysCallback<? super D, ? super F>> it = this.alwaysCallbacks.iterator();
        while (it.hasNext()) {
            triggerAlwaysLocked(it.next(), status, result, reject);
        }
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerAlwaysLocked$1, reason: invalid class name */
    /* JADX INFO: compiled from: AbsPromise.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerAlwaysLocked$1", f = "AbsPromise.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AlwaysCallback<? super D, ? super F> $callback;
        final /* synthetic */ F $reject;
        final /* synthetic */ D $resolved;
        final /* synthetic */ int $state;
        int label;
        final /* synthetic */ AbsPromise<D, F> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AbsPromise<D, F> absPromise, AlwaysCallback<? super D, ? super F> alwaysCallback, int i, D d, F f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = absPromise;
            this.$callback = alwaysCallback;
            this.$state = i;
            this.$resolved = d;
            this.$reject = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, this.$state, this.$resolved, this.$reject, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerAlwaysLocked$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AbsPromise.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerAlwaysLocked$1$1", f = "AbsPromise.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AlwaysCallback<? super D, ? super F> $callback;
            final /* synthetic */ F $reject;
            final /* synthetic */ D $resolved;
            final /* synthetic */ int $state;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00061(AlwaysCallback<? super D, ? super F> alwaysCallback, int i, D d, F f, Continuation<? super C00061> continuation) {
                super(2, continuation);
                this.$callback = alwaysCallback;
                this.$state = i;
                this.$resolved = d;
                this.$reject = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00061(this.$callback, this.$state, this.$resolved, this.$reject, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$callback.onAlways(this.$state, this.$resolved, this.$reject);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(this.this$0.getResponseOn(), new C00061(this.$callback, this.$state, this.$resolved, this.$reject, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerAlwaysLocked(AlwaysCallback<? super D, ? super F> callback, int state, D resolved, F reject) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(this, callback, state, resolved, reject, null), 3, null);
    }

    public boolean reject(F reject) {
        boolean z;
        if (reject == null) {
            throw new IllegalArgumentException("Argument reject is null.".toString());
        }
        synchronized (this) {
            if (!isPending()) {
                z = false;
            } else {
                z = true;
                this._state = 1;
                this.exception = reject;
                triggerFailLocked(reject);
            }
        }
        return z;
    }

    private final void triggerFailLocked(F rejected) {
        synchronized (this) {
            Iterator<FailCallback<? super F>> it = this.failCallbacks.iterator();
            while (it.hasNext()) {
                triggerFailLocked(it.next(), rejected);
            }
            Iterator<AlwaysCallback<? super D, ? super F>> it2 = this.alwaysCallbacks.iterator();
            while (it2.hasNext()) {
                triggerAlwaysLocked(it2.next(), 1, null, rejected);
            }
            clearCallbacksLocked();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerFailLocked$2, reason: invalid class name */
    /* JADX INFO: compiled from: AbsPromise.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerFailLocked$2", f = "AbsPromise.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FailCallback<? super F> $callback;
        final /* synthetic */ F $rejected;
        int label;
        final /* synthetic */ AbsPromise<D, F> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AbsPromise<D, F> absPromise, FailCallback<? super F> failCallback, F f, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = absPromise;
            this.$callback = failCallback;
            this.$rejected = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$callback, this.$rejected, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerFailLocked$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AbsPromise.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AbsPromise$triggerFailLocked$2$1", f = "AbsPromise.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FailCallback<? super F> $callback;
            final /* synthetic */ F $rejected;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(FailCallback<? super F> failCallback, F f, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = failCallback;
                this.$rejected = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, this.$rejected, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$callback.onFail(this.$rejected);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(this.this$0.getResponseOn(), new AnonymousClass1(this.$callback, this.$rejected, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerFailLocked(FailCallback<? super F> callback, F rejected) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(this, callback, rejected, null), 3, null);
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> cancelled(CancelledCallback callback) {
        AbsPromise<D, F> absPromise;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (isPending()) {
                this.cancelledCallback.add(callback);
                absPromise = this;
            } else {
                if (isCanceled()) {
                    triggerCancelledLocked(callback);
                }
                absPromise = this;
            }
        }
        return absPromise;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: F extends java.lang.Throwable */
    @Override // com.ubtrobot.async.Promise
    public D get() throws CodeException, IllegalStateException, CancelledException, F {
        D d;
        synchronized (this) {
            try {
                try {
                    waitSafely(false, -1L);
                    if (isRejected()) {
                        F f = this.exception;
                        if (f == null) {
                            throw new CodeException(this._state);
                        }
                        throw f;
                    }
                    if (isCanceled()) {
                        throw new CancelledException();
                    }
                    d = this.result;
                } catch (InterruptedException var4) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(var4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    @Override // com.ubtrobot.async.Promise
    public D get(long timeout, TimeUnit unit) throws CodeException, IllegalStateException, CancelledException, TimeoutException {
        try {
            return get(false, timeout, unit);
        } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(var5);
        }
    }

    @Override // com.ubtrobot.async.Promise
    public D getInterruptibly(long timeout, TimeUnit unit) throws CancelledException, InterruptedException, TimeoutException {
        return get(true, timeout, unit);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: F extends java.lang.Throwable */
    private final D get(boolean interruptibly, long timeout, TimeUnit unit) throws CodeException, CancelledException, InterruptedException, F, TimeoutException {
        D d;
        if (unit == null) {
            throw new IllegalArgumentException("Argument unit is null.".toString());
        }
        synchronized (this) {
            waitSafely(interruptibly, unit.toMillis(timeout));
            if (isRejected()) {
                F f = this.exception;
                if (f == null) {
                    throw new CodeException(this._state);
                }
                throw f;
            }
            if (isPending()) {
                throw new TimeoutException();
            }
            if (isCanceled()) {
                throw new CancelledException();
            }
            d = this.result;
        }
        return d;
    }

    private final void waitSafely(boolean interruptibly, long timeout) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        synchronized (this) {
            while (isPending()) {
                if (timeout > 0) {
                    try {
                        long elapsed = System.currentTimeMillis() - startTime;
                        long waitTime = timeout - elapsed;
                        if (waitTime <= 0) {
                            return;
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AbsPromise$waitSafely$1$1(timeout, null), 3, null);
                        }
                    } catch (InterruptedException var12) {
                        Thread.currentThread().interrupt();
                        if (interruptibly) {
                            throw var12;
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtrobot.async.Promise
    public F getFail() {
        F f;
        synchronized (this) {
            f = this.exception;
        }
        return f;
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> done(DoneCallback<? super D> callback) {
        AbsPromise<D, F> absPromise;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (isPending()) {
                this.doneCallbacks.add(callback);
                absPromise = this;
            } else {
                if (isResolved()) {
                    triggerDoneLocked(callback, this.result);
                }
                absPromise = this;
            }
        }
        return absPromise;
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> always(AlwaysCallback<? super D, ? super F> callback) {
        AbsPromise<D, F> absPromise;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (isPending()) {
                this.alwaysCallbacks.add(callback);
                absPromise = this;
            } else if (isResolved()) {
                triggerAlwaysLocked(callback, 2, this.result, null);
                absPromise = this;
            } else {
                if (isRejected()) {
                    triggerAlwaysLocked(callback, 1, null, this.exception);
                }
                if (isCanceled()) {
                    triggerAlwaysLocked(callback, 3, null, null);
                }
                absPromise = this;
            }
        }
        return absPromise;
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> fail(FailCallback<? super F> callback) {
        AbsPromise<D, F> absPromise;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            if (isPending()) {
                this.failCallbacks.add(callback);
                absPromise = this;
            } else {
                if (isRejected()) {
                    triggerFailLocked(callback, this.exception);
                }
                absPromise = this;
            }
        }
        return absPromise;
    }

    public void start() {
    }
}
