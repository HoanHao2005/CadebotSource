package com.ubtechinc.coreservice.robotcontrolsdk;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtech.carbot.devconfigsdk.utils.SPHelper;
import com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface;
import com.ubtechinc.coreservice.robotcontrol.ITcpStateListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$remoteTcpStateListener$2;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ITcpConnListener;
import com.ubtechinc.coreservice.robotcontrolsdk.service.chassis.ChassisService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.VersionUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotMsgListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotServiceStateListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.utils.LogUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RobotControlManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 Z2\u00020\u0001:\u0002Z[B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00105\u001a\u000206¢\u0006\u0002\u00107J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002042\u0006\u00105\u001a\u000206J\u000e\u00108\u001a\u0002012\u0006\u00105\u001a\u00020#J\u0006\u00109\u001a\u000201J\u000e\u0010:\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020<J\u0006\u0010>\u001a\u00020<J\u0012\u0010?\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u00010#J\u0012\u0010@\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u00010#J\u0012\u0010A\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u00010#J\u0012\u0010B\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u00010#J\u000e\u0010C\u001a\u0002012\u0006\u00105\u001a\u000206J\u000e\u0010D\u001a\u0002012\u0006\u00105\u001a\u00020#JF\u0010E\u001a\u0002012\u0006\u00102\u001a\u0002042\n\b\u0002\u0010F\u001a\u0004\u0018\u0001042\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020LJ]\u0010E\u001a\u0002012\u0006\u00102\u001a\u0002042\n\b\u0002\u0010F\u001a\u0004\u0018\u0001042\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\b\b\u0002\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020L¢\u0006\u0002\u0010NJ&\u0010O\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010P\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010SJ\u0006\u0010T\u001a\u000201J\u0006\u0010U\u001a\u000201J\u0006\u0010V\u001a\u000201J\u0006\u0010W\u001a\u000201J\u0006\u0010X\u001a\u000201J\u0012\u0010Y\u001a\u0002012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R!\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0014\u001a\u0004\b$\u0010%R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u0006\\"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager;", RobotConst.EMPTY_STR, "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "inited", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInited", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setInited", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "remoteTcpStateListener", "Lcom/ubtechinc/coreservice/robotcontrol/ITcpStateListener$Stub;", "getRemoteTcpStateListener", "()Lcom/ubtechinc/coreservice/robotcontrol/ITcpStateListener$Stub;", "remoteTcpStateListener$delegate", "Lkotlin/Lazy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "serviceWrapper", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper;", "getServiceWrapper", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper;", "setServiceWrapper", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper;)V", "tcpConnListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ITcpConnListener;", "getTcpConnListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "tcpConnListener$delegate", "tcpConnState", "Ljava/util/concurrent/atomic/AtomicInteger;", "getTcpConnState", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setTcpConnState", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "tcpConnStateFailCode", "getTcpConnStateFailCode", "setTcpConnStateFailCode", "addListener", RobotConst.EMPTY_STR, FieldConst.TITLE, RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "([Ljava/lang/String;Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;)V", "addTcpStateListener", "clearTcpStateListener", "init", "isBindedService", RobotConst.EMPTY_STR, "isInited", "isTcpConnected", "notifyTcpConnected", "notifyTcpConnecting", "notifyTcpDisConnected", "notifyTcpDisConnecting", "removeListener", "removeTcpStateListener", "sendMsg", FieldConst.SESSION_ID, "msg", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", FieldConst.PRIORITY, RobotConst.EMPTY_STR, FieldConst.WAIT_TIME, RobotConst.EMPTY_STR, "listenTitles", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;[Ljava/lang/String;IJ)V", "start", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "serviceListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotServiceStateListener;", "startChassisService", "startDiagnosisService", "startMapService", "startPropertyService", "startVoiceService", "stop", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotControlManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "RobotControlManager";
    public Context context;
    private AtomicBoolean inited;

    /* JADX INFO: renamed from: remoteTcpStateListener$delegate, reason: from kotlin metadata */
    private final Lazy remoteTcpStateListener;
    private CoroutineScope scope;
    private RemoteServiceWrapper serviceWrapper;

    /* JADX INFO: renamed from: tcpConnListener$delegate, reason: from kotlin metadata */
    private final Lazy tcpConnListener;
    private AtomicInteger tcpConnState;
    private AtomicInteger tcpConnStateFailCode;

    public /* synthetic */ RobotControlManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RobotControlManager() {
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
        this.inited = new AtomicBoolean(false);
        this.tcpConnState = new AtomicInteger(0);
        this.tcpConnStateFailCode = new AtomicInteger(0);
        this.tcpConnListener = LazyKt.lazy(new Function0<SyncListWrapper<ITcpConnListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$tcpConnListener$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<ITcpConnListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.remoteTcpStateListener = LazyKt.lazy(new Function0<RobotControlManager$remoteTcpStateListener$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$remoteTcpStateListener$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$remoteTcpStateListener$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final RobotControlManager robotControlManager = this.this$0;
                return new ITcpStateListener.Stub() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$remoteTcpStateListener$2.1
                    @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
                    public void onTcpConnecting() {
                        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                            LogUtils.d(RobotControlManager.TAG, "onTcpConnecting");
                        }
                        robotControlManager.getTcpConnState().set(1);
                        RobotControlManager.notifyTcpConnecting$default(robotControlManager, null, 1, null);
                    }

                    @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
                    public void onTcpConnected() {
                        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                            LogUtils.d(RobotControlManager.TAG, "onTcpConnected");
                        }
                        robotControlManager.getTcpConnStateFailCode().set(0);
                        robotControlManager.getTcpConnState().set(2);
                        RobotControlManager.notifyTcpConnected$default(robotControlManager, null, 1, null);
                    }

                    @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
                    public void onTcpDisConnecting() {
                        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                            LogUtils.d(RobotControlManager.TAG, "onTcpDisConnecting");
                        }
                        robotControlManager.getTcpConnState().set(3);
                        RobotControlManager.notifyTcpDisConnecting$default(robotControlManager, null, 1, null);
                    }

                    @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
                    public void onTcpDisConnected(int code) {
                        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                            LogUtils.d(RobotControlManager.TAG, "onTcpDisConnected code: " + code);
                        }
                        robotControlManager.getTcpConnStateFailCode().set(code);
                        robotControlManager.getTcpConnState().set(3);
                        RobotControlManager.notifyTcpDisConnected$default(robotControlManager, null, 1, null);
                    }
                };
            }
        });
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final void setScope(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.scope = coroutineScope;
    }

    public final RemoteServiceWrapper getServiceWrapper() {
        return this.serviceWrapper;
    }

    public final void setServiceWrapper(RemoteServiceWrapper remoteServiceWrapper) {
        this.serviceWrapper = remoteServiceWrapper;
    }

    public final AtomicBoolean getInited() {
        return this.inited;
    }

    public final void setInited(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.inited = atomicBoolean;
    }

    public final AtomicInteger getTcpConnState() {
        return this.tcpConnState;
    }

    public final void setTcpConnState(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.tcpConnState = atomicInteger;
    }

    public final AtomicInteger getTcpConnStateFailCode() {
        return this.tcpConnStateFailCode;
    }

    public final void setTcpConnStateFailCode(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.tcpConnStateFailCode = atomicInteger;
    }

    public final SyncListWrapper<ITcpConnListener> getTcpConnListener() {
        return (SyncListWrapper) this.tcpConnListener.getValue();
    }

    public final ITcpStateListener.Stub getRemoteTcpStateListener() {
        return (ITcpStateListener.Stub) this.remoteTcpStateListener.getValue();
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        VersionUtils.INSTANCE.printVersion();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        setContext(applicationContext);
        if (!isInited()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(context, null), 3, null);
            start$default(this, context, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: RobotControlManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$init$1", f = "RobotControlManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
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
                    SPHelper.init((Application) this.$context.getApplicationContext());
                    Context applicationContext = this.$context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                    LogConfig.init(applicationContext);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final boolean isInited() {
        return this.inited.get();
    }

    public static /* synthetic */ void start$default(RobotControlManager robotControlManager, Context context, LifecycleOwner lifecycleOwner, RobotServiceStateListener robotServiceStateListener, int i, Object obj) {
        if ((i & 2) != 0) {
            lifecycleOwner = null;
        }
        if ((i & 4) != 0) {
            robotServiceStateListener = null;
        }
        robotControlManager.start(context, lifecycleOwner, robotServiceStateListener);
    }

    public final void start(Context context, LifecycleOwner lifecycleOwner, final RobotServiceStateListener serviceListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.serviceWrapper == null) {
            this.serviceWrapper = RemoteServiceWrapper.INSTANCE.newInstance(context);
        }
        RobotServiceStateListener tempServiceListener = new RobotServiceStateListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager$start$tempServiceListener$1
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotServiceStateListener
            public void onConnected() {
                IRobotControlInterface robotControlService;
                if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                    LogUtils.d(RobotControlManager.TAG, "service connected");
                }
                RobotServiceStateListener robotServiceStateListener = serviceListener;
                if (robotServiceStateListener != null) {
                    robotServiceStateListener.onConnected();
                }
                try {
                    RemoteServiceWrapper serviceWrapper = this.getServiceWrapper();
                    if (serviceWrapper == null || (robotControlService = serviceWrapper.getRobotControlService()) == null) {
                        return;
                    }
                    robotControlService.addTcpStateListener(this.getRemoteTcpStateListener());
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotServiceStateListener
            public void onDisconnected() {
                if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
                    LogUtils.d(RobotControlManager.TAG, "service disconnected");
                }
                RobotServiceStateListener robotServiceStateListener = serviceListener;
                if (robotServiceStateListener != null) {
                    robotServiceStateListener.onDisconnected();
                }
            }
        };
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.bindService(context, lifecycleOwner, tempServiceListener);
        }
    }

    public final boolean isBindedService() {
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            return remoteServiceWrapper.isBindedService();
        }
        return false;
    }

    public static /* synthetic */ void stop$default(RobotControlManager robotControlManager, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        robotControlManager.stop(context);
    }

    public final void stop(Context context) {
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.unBindService(context);
        }
    }

    public final void sendMsg(String title, String sessionId, IRoboMsg msg, RobotMsgListener listener, int priority, long waitTime) {
        Intrinsics.checkNotNullParameter(title, "title");
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.sendMsg(title, sessionId, msg, listener, priority, waitTime);
        }
    }

    public final void sendMsg(String title, String sessionId, Object msg, RobotMsgListener listener, String[] listenTitles, int priority, long waitTime) {
        Intrinsics.checkNotNullParameter(title, "title");
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.sendMsg(title, sessionId, msg, listener, listenTitles, priority, waitTime);
        }
    }

    public final boolean isTcpConnected() {
        return this.tcpConnState.get() == 2;
    }

    public static /* synthetic */ void notifyTcpConnecting$default(RobotControlManager robotControlManager, ITcpConnListener iTcpConnListener, int i, Object obj) {
        if ((i & 1) != 0) {
            iTcpConnListener = null;
        }
        robotControlManager.notifyTcpConnecting(iTcpConnListener);
    }

    public final void notifyTcpConnecting(ITcpConnListener listener) {
        if (listener != null) {
            listener.onTcpConnecting();
            return;
        }
        synchronized (getTcpConnListener()) {
            for (ITcpConnListener item : getTcpConnListener().getList()) {
                item.onTcpConnecting();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void notifyTcpConnected$default(RobotControlManager robotControlManager, ITcpConnListener iTcpConnListener, int i, Object obj) {
        if ((i & 1) != 0) {
            iTcpConnListener = null;
        }
        robotControlManager.notifyTcpConnected(iTcpConnListener);
    }

    public final void notifyTcpConnected(ITcpConnListener listener) {
        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
            LogUtils.d(TAG, " notifyTcpConnected listener：" + (listener != null ? listener.toString() : null));
        }
        if (listener != null) {
            listener.onTcpConnected();
            return;
        }
        if (LogConfig.enableTcpAll() || LogConfig.enableTcpImpl()) {
            LogUtils.d(TAG, " notifyTcpConnected listener size：" + getTcpConnListener().getList().size());
        }
        synchronized (getTcpConnListener()) {
            for (ITcpConnListener item : getTcpConnListener().getList()) {
                LogUtils.d(TAG, " notifyTcpConnected listener‘s item：" + item.toString());
                try {
                    item.onTcpConnected();
                } catch (Throwable e) {
                    e.printStackTrace();
                    LogUtils.d(TAG, " notifyTcpConnected item exception：" + item.toString() + " - " + e.getMessage());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void notifyTcpDisConnecting$default(RobotControlManager robotControlManager, ITcpConnListener iTcpConnListener, int i, Object obj) {
        if ((i & 1) != 0) {
            iTcpConnListener = null;
        }
        robotControlManager.notifyTcpDisConnecting(iTcpConnListener);
    }

    public final void notifyTcpDisConnecting(ITcpConnListener listener) {
        if (listener != null) {
            listener.onTcpDisConnecting();
            return;
        }
        synchronized (getTcpConnListener()) {
            for (ITcpConnListener item : getTcpConnListener().getList()) {
                item.onTcpDisConnecting();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void notifyTcpDisConnected$default(RobotControlManager robotControlManager, ITcpConnListener iTcpConnListener, int i, Object obj) {
        if ((i & 1) != 0) {
            iTcpConnListener = null;
        }
        robotControlManager.notifyTcpDisConnected(iTcpConnListener);
    }

    public final void notifyTcpDisConnected(ITcpConnListener listener) {
        if (listener != null) {
            listener.onTcpDisConnected(this.tcpConnStateFailCode.get());
            return;
        }
        synchronized (getTcpConnListener()) {
            for (ITcpConnListener item : getTcpConnListener().getList()) {
                item.onTcpDisConnected(this.tcpConnStateFailCode.get());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addTcpStateListener(ITcpConnListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getTcpConnListener().add(listener);
        int state = this.tcpConnState.get();
        switch (state) {
            case 1:
                notifyTcpConnecting(listener);
                break;
            case 2:
                notifyTcpConnected(listener);
                break;
            case 3:
                notifyTcpDisConnected(listener);
                break;
            default:
                notifyTcpDisConnected(listener);
                break;
        }
    }

    public final void removeTcpStateListener(ITcpConnListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getTcpConnListener().remove(listener);
    }

    public final void clearTcpStateListener() {
        getTcpConnListener().clear();
    }

    public final void addListener(String title, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.addListener(title, listener);
        }
    }

    public final void addListener(String[] title, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.addListener(title, listener);
        }
    }

    public final void removeListener(RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RemoteServiceWrapper remoteServiceWrapper = this.serviceWrapper;
        if (remoteServiceWrapper != null) {
            remoteServiceWrapper.removeListener(listener);
        }
    }

    public final void startMapService() {
        MapService.INSTANCE.get().init();
    }

    public final void startPropertyService() {
        PropertyService.INSTANCE.get();
    }

    public final void startVoiceService() {
        ((BaseRobotControl) VoiceService.INSTANCE.get()).init();
    }

    public final void startDiagnosisService() {
        DiagnosisService.INSTANCE.get().init();
    }

    public final void startChassisService() {
        ((BaseRobotControl) ChassisService.INSTANCE.get()).init();
    }

    /* JADX INFO: compiled from: RobotControlManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RobotControlManager get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: RobotControlManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlManager;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final RobotControlManager instance = new RobotControlManager(null);

        private INSTANCE() {
        }

        public final RobotControlManager getInstance() {
            return instance;
        }
    }
}
