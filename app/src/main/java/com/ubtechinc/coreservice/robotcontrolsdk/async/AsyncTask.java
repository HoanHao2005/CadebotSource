package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptChainProcessor;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptorParams;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtrobot.async.AlwaysCallback;
import com.ubtrobot.async.CancelledCallback;
import com.ubtrobot.async.Deferred;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.lang.Throwable;
import java.util.concurrent.TimeUnit;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AsyncTask.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B;\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020PH\u0016J.\u0010Q\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0018\u0010R\u001a\u0014\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u0001\u0018\u00010SH\u0016J'\u0010T\u001a\u00020N2\u0006\u0010U\u001a\u00020\u000f2\b\u0010V\u001a\u0004\u0018\u00018\u00002\b\u0010W\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010XJ\b\u0010Y\u001a\u00020\u001bH\u0016J\u001e\u0010Z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010R\u001a\u0004\u0018\u00010[H\u0016J\b\u0010\\\u001a\u00020NH\u0016J\u0010\u0010]\u001a\u00020N2\u0006\u0010^\u001a\u00020\u000fH\u0016J\r\u0010_\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010`J&\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0010\u0010R\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010bH\u0016J\u001e\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015J&\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0010\u0010R\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0001\u0018\u00010dH\u0016J\r\u0010e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00108J \u0010e\u001a\u00028\u00002\u0006\u0010R\u001a\u00020'2\b\u0010f\u001a\u0004\u0018\u00010gH\u0096\u0002¢\u0006\u0002\u0010hJ\r\u0010i\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010`J\u001f\u0010j\u001a\u00028\u00002\u0006\u0010R\u001a\u00020'2\b\u0010f\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0002\u0010hJ\u0010\u0010\u001a\u001a\u00020N2\u0006\u0010k\u001a\u00020\u001bH\u0016J\u0010\u0010&\u001a\u00020N2\u0006\u0010J\u001a\u00020'H\u0016J\b\u0010l\u001a\u00020\u001bH\u0016J\b\u0010m\u001a\u00020\u001bH\u0016J\b\u0010n\u001a\u00020\u001bH\u0016J\b\u0010o\u001a\u00020\u001bH\u0016J\u0006\u0010p\u001a\u00020\u001bJ\b\u0010q\u001a\u00020NH\u0002J\b\u0010r\u001a\u00020NH\u0016J\b\u0010s\u001a\u00020NH&J\u0006\u0010t\u001a\u00020NJ\u0015\u0010W\u001a\u00020\u001b2\b\u0010W\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010uJ\u0010\u0010v\u001a\u00020N2\u0006\u0010O\u001a\u00020PH\u0016J\u0015\u0010w\u001a\u00020\u001b2\b\u0010w\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010xJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010y\u001a\u00020\tJ\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010y\u001a\u00020\tJ\u0014\u0010z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0016J\b\u0010{\u001a\u00020\u000fH\u0016J\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010J\u001a\u00020'R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u0010\u0013R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0007R\u001a\u0010J\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010)\"\u0004\bL\u0010+¨\u0006|"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "D", "F", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncPromise;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "runOn", "Lkotlinx/coroutines/CoroutineDispatcher;", "responseOn", "deferred", "Lcom/ubtrobot/async/Deferred;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/ubtrobot/async/Deferred;)V", "conflictStrategyVal", RobotConst.EMPTY_STR, "getConflictStrategyVal", "()I", "setConflictStrategyVal", "(I)V", "extraParams", "Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;", "getExtraParams", "()Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;", "setExtraParams", "(Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;)V", "ignoreInterceptFail", RobotConst.EMPTY_STR, "getIgnoreInterceptFail", "()Z", "setIgnoreInterceptFail", "(Z)V", "intercepterChainProcessor", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptChainProcessor;", "getIntercepterChainProcessor", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptChainProcessor;", "setIntercepterChainProcessor", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptChainProcessor;)V", "interceptorTimeout", RobotConst.EMPTY_STR, "getInterceptorTimeout", "()J", "setInterceptorTimeout", "(J)V", "mDeferred", "getMDeferred", "()Lcom/ubtrobot/async/Deferred;", "setMDeferred", "(Lcom/ubtrobot/async/Deferred;)V", "mStarted", "operatorType", "getOperatorType", "setOperatorType", "originRequestParam", RobotConst.EMPTY_STR, "getOriginRequestParam", "()Ljava/lang/Object;", "setOriginRequestParam", "(Ljava/lang/Object;)V", "originRequestTitle", RobotConst.EMPTY_STR, "getOriginRequestTitle", "()Ljava/lang/String;", "setOriginRequestTitle", "(Ljava/lang/String;)V", "getResponseOn", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setResponseOn", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getRunOn", "setRunOn", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "timeout", "getTimeout", "setTimeout", "addInterceptor", RobotConst.EMPTY_STR, "intercepter", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptor;", "always", "p0", "Lcom/ubtrobot/async/AlwaysCallback;", "callAlways", "code", "result", "reject", "(ILjava/lang/Object;Ljava/lang/Throwable;)V", "cancel", "cancelled", "Lcom/ubtrobot/async/CancelledCallback;", "clearInterceptor", "conflictStrategy", "strategy", "createTimeoutException", "()Ljava/lang/Throwable;", "done", "Lcom/ubtrobot/async/DoneCallback;", "fail", "Lcom/ubtrobot/async/FailCallback;", "get", "p1", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "getFail", "getInterruptibly", "ignore", "isCanceled", "isPending", "isRejected", "isResolved", "isStarted", "observeCancel", "onCancel", "onStart", "realStart", "(Ljava/lang/Throwable;)Z", "removeInterceptor", "resolve", "(Ljava/lang/Object;)Z", "dispatcher", "start", "state", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AsyncTask<D, F extends Throwable> implements AsyncPromise<D, F> {
    private volatile int conflictStrategyVal;
    private ExtraParams extraParams;
    private volatile boolean ignoreInterceptFail;
    private InterceptChainProcessor intercepterChainProcessor;
    private volatile long interceptorTimeout;
    private Deferred<D, F> mDeferred;
    private volatile boolean mStarted;
    private int operatorType;
    private Object originRequestParam;
    private String originRequestTitle;
    private CoroutineDispatcher responseOn;
    private CoroutineDispatcher runOn;
    private CoroutineScope scope;
    private long timeout;

    public AsyncTask() {
        this(null, null, null, null, 15, null);
    }

    public abstract void onStart();

    public AsyncTask(CoroutineScope scope, CoroutineDispatcher runOn, CoroutineDispatcher responseOn, Deferred<D, F> deferred) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(runOn, "runOn");
        Intrinsics.checkNotNullParameter(responseOn, "responseOn");
        this.scope = scope;
        this.runOn = runOn;
        this.responseOn = responseOn;
        this.mDeferred = deferred == null ? new DeferredObject(this.scope, this.runOn, this.responseOn) : deferred;
        this.timeout = RobotConst.SEND_TIMEOUT;
        observeCancel();
    }

    public /* synthetic */ AsyncTask(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher, Deferred deferred, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RobotControlManager.INSTANCE.get().getScope() : coroutineScope, (i & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher, (i & 4) != 0 ? Dispatchers.getMain() : mainCoroutineDispatcher, (i & 8) != 0 ? null : deferred);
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

    public Deferred<D, F> getMDeferred() {
        return this.mDeferred;
    }

    public void setMDeferred(Deferred<D, F> deferred) {
        Intrinsics.checkNotNullParameter(deferred, "<set-?>");
        this.mDeferred = deferred;
    }

    public final int getOperatorType() {
        return this.operatorType;
    }

    public final void setOperatorType(int i) {
        this.operatorType = i;
    }

    public final Object getOriginRequestParam() {
        return this.originRequestParam;
    }

    public final void setOriginRequestParam(Object obj) {
        this.originRequestParam = obj;
    }

    public final String getOriginRequestTitle() {
        return this.originRequestTitle;
    }

    public final void setOriginRequestTitle(String str) {
        this.originRequestTitle = str;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final void setTimeout(long j) {
        this.timeout = j;
    }

    public final InterceptChainProcessor getIntercepterChainProcessor() {
        return this.intercepterChainProcessor;
    }

    public final void setIntercepterChainProcessor(InterceptChainProcessor interceptChainProcessor) {
        this.intercepterChainProcessor = interceptChainProcessor;
    }

    public final int getConflictStrategyVal() {
        return this.conflictStrategyVal;
    }

    public final void setConflictStrategyVal(int i) {
        this.conflictStrategyVal = i;
    }

    public final long getInterceptorTimeout() {
        return this.interceptorTimeout;
    }

    public final void setInterceptorTimeout(long j) {
        this.interceptorTimeout = j;
    }

    public final boolean getIgnoreInterceptFail() {
        return this.ignoreInterceptFail;
    }

    public final void setIgnoreInterceptFail(boolean z) {
        this.ignoreInterceptFail = z;
    }

    public final ExtraParams getExtraParams() {
        return this.extraParams;
    }

    public final void setExtraParams(ExtraParams extraParams) {
        this.extraParams = extraParams;
    }

    private final void observeCancel() {
        getMDeferred().cancelled(new CancelledCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.CancelledCallback
            public final void onCancelled() {
                AsyncTask.m114observeCancel$lambda0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: observeCancel$lambda-0, reason: not valid java name */
    public static final void m114observeCancel$lambda0(AsyncTask this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onCancel();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncTask(CoroutineScope scope) {
        this(scope, Dispatchers.getDefault(), Dispatchers.getMain(), null, 8, null);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    public final AsyncTask<D, F> runOn(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (getMDeferred() instanceof AbsPromise) {
            ((AbsPromise) getMDeferred()).runOn(dispatcher);
        }
        this.runOn = dispatcher;
        return this;
    }

    public final AsyncTask<D, F> responseOn(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (getMDeferred() instanceof AbsPromise) {
            ((AbsPromise) getMDeferred()).responseOn(dispatcher);
        }
        this.responseOn = dispatcher;
        return this;
    }

    public static /* synthetic */ AsyncTask timeout$default(AsyncTask asyncTask, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: timeout");
        }
        if ((i & 1) != 0) {
            j = RobotConst.SEND_TIMEOUT;
        }
        return asyncTask.timeout(j);
    }

    public final AsyncTask<D, F> timeout(long timeout) {
        this.timeout = timeout;
        return this;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public AsyncTask<D, F> start() {
        Deferred<D, F> mDeferred = getMDeferred();
        Intrinsics.checkNotNull(mDeferred);
        synchronized (mDeferred) {
            if (!this.mStarted) {
                this.mStarted = true;
                LogUtils.d("AsyncTask start intercepterChainProcessor: " + this.intercepterChainProcessor);
                InterceptChainProcessor interceptChainProcessor = this.intercepterChainProcessor;
                if (interceptChainProcessor == null) {
                    realStart();
                } else if (interceptChainProcessor != null) {
                    interceptChainProcessor.process(this);
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask$realStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncTask.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask$realStart$1", f = "AsyncTask.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AsyncTask<D, F> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AsyncTask<D, F> asyncTask, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = asyncTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.this$0.isPending()) {
                        return Unit.INSTANCE;
                    }
                    this.this$0.onStart();
                    if (this.this$0.getTimeout() != -1) {
                        this.label = 1;
                        if (DelayKt.delay(this.this$0.getTimeout(), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anonymousClass1 = this;
                        if (!anonymousClass1.this$0.isResolved() && anonymousClass1.this$0.isPending()) {
                            AsyncTask<D, F> asyncTask = anonymousClass1.this$0;
                            asyncTask.reject(asyncTask.createTimeoutException());
                            anonymousClass1.this$0.onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    anonymousClass1 = this;
                    ResultKt.throwOnFailure($result);
                    if (!anonymousClass1.this$0.isResolved()) {
                        AsyncTask<D, F> asyncTask2 = anonymousClass1.this$0;
                        asyncTask2.reject(asyncTask2.createTimeoutException());
                        anonymousClass1.this$0.onCancel();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void realStart() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, this.runOn, null, new AnonymousClass1(this, null), 2, null);
    }

    public F createTimeoutException() {
        return new CodeException(6, "request is timeout");
    }

    /* JADX INFO: renamed from: isStarted, reason: from getter */
    public final boolean getMStarted() {
        return this.mStarted;
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean cancel() {
        boolean z;
        synchronized (getMDeferred()) {
            if (!this.mStarted) {
                z = false;
            } else {
                getMDeferred().cancel();
                InterceptChainProcessor interceptChainProcessor = this.intercepterChainProcessor;
                if (interceptChainProcessor != null) {
                    interceptChainProcessor.cancel();
                }
                z = true;
            }
        }
        return z;
    }

    public void onCancel() {
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean isCanceled() {
        return isCanceled();
    }

    public final boolean resolve(D resolve) {
        return getMDeferred().resolve(resolve);
    }

    public final boolean reject(F reject) {
        return getMDeferred().reject(reject);
    }

    public final void callAlways(int code, D result, F reject) {
        if (getMDeferred() instanceof AbsPromise) {
            ((AbsPromise) getMDeferred()).triggerAlwaysLocked(code, result, reject);
        }
    }

    @Override // com.ubtrobot.async.Promise
    /* JADX INFO: renamed from: state */
    public int get_state() {
        return getMDeferred().get_state();
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isPending() {
        return getMDeferred().isPending();
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isResolved() {
        return getMDeferred().isResolved();
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isRejected() {
        return getMDeferred().isRejected();
    }

    @Override // com.ubtrobot.async.Promise
    public AsyncTask<D, F> done(DoneCallback<? super D> p0) {
        getMDeferred().done(p0);
        return this;
    }

    @Override // com.ubtrobot.async.Promise
    public AsyncTask<D, F> fail(FailCallback<? super F> p0) {
        getMDeferred().fail(p0);
        return this;
    }

    @Override // com.ubtrobot.async.Promise
    public AsyncTask<D, F> cancelled(CancelledCallback p0) {
        getMDeferred().cancelled(p0);
        return this;
    }

    @Override // com.ubtrobot.async.Promise
    public AsyncTask<D, F> always(AlwaysCallback<? super D, ? super F> p0) {
        getMDeferred().always(p0);
        return this;
    }

    @Override // com.ubtrobot.async.Promise
    public D get() {
        return getMDeferred().get();
    }

    @Override // com.ubtrobot.async.Promise
    public D get(long p0, TimeUnit p1) {
        return getMDeferred().get(p0, p1);
    }

    @Override // com.ubtrobot.async.Promise
    public D getInterruptibly(long p0, TimeUnit p1) {
        return getMDeferred().getInterruptibly(p0, p1);
    }

    @Override // com.ubtrobot.async.Promise
    public F getFail() {
        return getMDeferred().getFail();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void addInterceptor(IInterceptor intercepter) {
        Intrinsics.checkNotNullParameter(intercepter, "intercepter");
        if (this.intercepterChainProcessor == null) {
            this.intercepterChainProcessor = new InterceptChainProcessor();
        }
        InterceptChainProcessor interceptChainProcessor = this.intercepterChainProcessor;
        if (interceptChainProcessor != null) {
            interceptChainProcessor.addInterceptor(intercepter);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void removeInterceptor(IInterceptor intercepter) {
        Intrinsics.checkNotNullParameter(intercepter, "intercepter");
        InterceptChainProcessor interceptChainProcessor = this.intercepterChainProcessor;
        if (interceptChainProcessor != null) {
            interceptChainProcessor.removeInterceptor(intercepter);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void clearInterceptor() {
        InterceptChainProcessor interceptChainProcessor = this.intercepterChainProcessor;
        if (interceptChainProcessor != null) {
            interceptChainProcessor.clearInterceptor();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void conflictStrategy(int strategy) {
        InterceptorParams params;
        this.conflictStrategyVal = strategy;
        InterceptChainProcessor it = this.intercepterChainProcessor;
        if (it != null) {
            try {
                int size = it.getInterceptors().size();
                int i = 0;
                while (i < size) {
                    i++;
                    IInterceptor item = it.getInterceptors().get(i);
                    if ((item instanceof MapConflictInterceptor) && (params = item.interceptorParams()) != null) {
                        params.setStrategy(strategy);
                    }
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void interceptorTimeout(long timeout) {
        this.interceptorTimeout = timeout;
        InterceptChainProcessor it = this.intercepterChainProcessor;
        if (it != null) {
            try {
                int size = it.getInterceptors().size();
                int i = 0;
                while (i < size) {
                    i++;
                    IInterceptor item = it.getInterceptors().get(i);
                    InterceptorParams params = item.interceptorParams();
                    if (params != null) {
                        params.setTimeout(timeout);
                    }
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncPromise
    public void ignoreInterceptFail(boolean ignore) {
        this.ignoreInterceptFail = ignore;
        InterceptChainProcessor it = this.intercepterChainProcessor;
        if (it != null) {
            try {
                int size = it.getInterceptors().size();
                int i = 0;
                while (i < size) {
                    i++;
                    IInterceptor item = it.getInterceptors().get(i);
                    InterceptorParams params = item.interceptorParams();
                    if (params != null) {
                        params.setIgnoreInterceptFail(ignore);
                    }
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ AsyncTask extraParams$default(AsyncTask asyncTask, ExtraParams extraParams, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extraParams");
        }
        if ((i & 1) != 0) {
            extraParams = null;
        }
        return asyncTask.extraParams(extraParams);
    }

    public final AsyncTask<D, F> extraParams(ExtraParams extraParams) {
        this.extraParams = extraParams;
        return this;
    }
}
