package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.DiagnosisTitle;
import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.data.TCP_TITLE;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.UslamStatusData;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$roboMsgListener$2;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotMsgListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BaseRobotControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0010\b&\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0010\u00105\u001a\u0002002\u0006\u00106\u001a\u00020!H\u0016J\u0010\u00107\u001a\u0002002\u0006\u00106\u001a\u000208H\u0016J\b\u00109\u001a\u00020'H\u0016J\b\u0010:\u001a\u000200H\u0016J\b\u0010;\u001a\u000200H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020'H\u0016J\b\u0010?\u001a\u000202H\u0016J\b\u0010@\u001a\u000202H\u0016J\b\u0010\u001d\u001a\u000202H\u0016J\b\u0010A\u001a\u000202H\u0016J\b\u0010B\u001a\u000202H\u0016J\b\u0010C\u001a\u000200H\u0016J>\u0010D\u001a\u00020=2\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u0010I\u001a\u00020=H\u0016J\b\u0010J\u001a\u00020=H\u0016J\b\u0010K\u001a\u00020=H\u0016J\u0013\u0010L\u001a\b\u0012\u0004\u0012\u00020'0MH&¢\u0006\u0002\u0010NJP\u0010O\u001a\u0002002\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u0001042\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010(H\u0016JP\u0010Q\u001a\u0002002\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u0001042\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010(H\u0016JP\u0010R\u001a\u0002002\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u0001042\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010(H\u0016JP\u0010S\u001a\u0002002\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u0001042\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010(H&JP\u0010T\u001a\u0002002\u0006\u0010E\u001a\u0002022\u0006\u0010>\u001a\u00020'2\u0006\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010'2\b\u0010H\u001a\u0004\u0018\u00010'2\b\u00103\u001a\u0004\u0018\u0001042\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010(H\u0016J\b\u0010U\u001a\u000200H\u0016J\b\u0010V\u001a\u000200H\u0016J\b\u0010W\u001a\u000200H\u0016J\u0010\u0010X\u001a\u00020=2\u0006\u00106\u001a\u00020!H\u0016J\u0018\u0010Y\u001a\u0002002\u000e\u0010P\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(H\u0016J\u0010\u0010Z\u001a\u0002002\u0006\u00106\u001a\u000208H\u0016J\b\u0010[\u001a\u000200H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b\"\u0010#R/\u0010%\u001a\u0016\u0012\u0004\u0012\u00020'\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(0&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\b¨\u0006]"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateService;", "()V", "currUslamCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "getCurrUslamCode", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setCurrUslamCode", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "currUslamCodeLock", "Ljava/lang/Object;", "getCurrUslamCodeLock", "()Ljava/lang/Object;", "currUslamCodeLock$delegate", "Lkotlin/Lazy;", "currUslamStatusData", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/UslamStatusData;", "getCurrUslamStatusData", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/UslamStatusData;", "currUslamStatusData$delegate", "roboMsgListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "getRoboMsgListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "roboMsgListener$delegate", "robotConnState", "getRobotConnState", "setRobotConnState", "robotState", "getRobotState", "setRobotState", "robotStateListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateListener;", "getRobotStateListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "robotStateListeners$delegate", "tasks", "Ljava/util/concurrent/ConcurrentHashMap;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "getTasks", "()Ljava/util/concurrent/ConcurrentHashMap;", "tasks$delegate", "tcpServiceConnState", "getTcpServiceConnState", "setTcpServiceConnState", "_onReceiveUslamMsg", RobotConst.EMPTY_STR, "code", RobotConst.EMPTY_STR, "msg", RobotConst.EMPTY_STR, "addRobotStateListener", "listener", "addTcpConnListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ITcpConnListener;", "childName", "clearRobotStateListener", "clearTcpConnListener", "excludeTaskTitle", RobotConst.EMPTY_STR, FieldConst.TITLE, "getRobotConnectState", "getRobotServiceConnectState", "getTcpConnState", "getUslamCode", "init", "isRemoveTask", "statusCode", "responseCode", FieldConst.SESSION_ID, "errMsg", "isRobotConnected", "isRobotServiceConnected", "isTcpConnected", "listenerTitles", RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onReceiveFailMsg", DBConst.COLUMN.TASK, "onReceiveFailUnInTaskMsg", "onReceivePending", "onReceiveSuccessMsg", "onReceiveSuccessUnInTaskMsg", "onRobotConnected", "onRobotDisConnected", "onRobotDisConnecting", "removeRobotStateListener", "removeTask", "removeTcpConnListener", "updateTcpServiceConnState", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseRobotControl implements IRobotStateService {
    public static final String TAG = "BaseRobotControl";

    /* JADX INFO: renamed from: tasks$delegate, reason: from kotlin metadata */
    private final Lazy tasks = LazyKt.lazy(new Function0<ConcurrentHashMap<String, AsyncTask<?, ?>>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$tasks$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, AsyncTask<?, ?>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    /* JADX INFO: renamed from: robotStateListeners$delegate, reason: from kotlin metadata */
    private final Lazy robotStateListeners = LazyKt.lazy(new Function0<SyncListWrapper<IRobotStateListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$robotStateListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<IRobotStateListener> invoke() {
            return new SyncListWrapper<>();
        }
    });
    private AtomicInteger robotState = new AtomicInteger(-1);
    private AtomicInteger tcpServiceConnState = new AtomicInteger(-1);
    private AtomicInteger robotConnState = new AtomicInteger(-1);

    /* JADX INFO: renamed from: currUslamCodeLock$delegate, reason: from kotlin metadata */
    private final Lazy currUslamCodeLock = LazyKt.lazy(new Function0<Object>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$currUslamCodeLock$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object();
        }
    });

    /* JADX INFO: renamed from: currUslamStatusData$delegate, reason: from kotlin metadata */
    private final Lazy currUslamStatusData = LazyKt.lazy(new Function0<UslamStatusData>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$currUslamStatusData$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final UslamStatusData invoke() {
            return new UslamStatusData(0, 0.0f, 0.0f, 0.0f, 15, null);
        }
    });
    private AtomicInteger currUslamCode = new AtomicInteger(MapConst.USLAM_UN_RECEIVE);

    /* JADX INFO: renamed from: roboMsgListener$delegate, reason: from kotlin metadata */
    private final Lazy roboMsgListener = LazyKt.lazy(new Function0<BaseRobotControl$roboMsgListener$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$roboMsgListener$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$roboMsgListener$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final BaseRobotControl baseRobotControl = this.this$0;
            return new RobotMsgListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$roboMsgListener$2.1
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00e0  */
                @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotMsgListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onReceiveMsg(int r17, java.lang.String r18, int r19, java.lang.String r20, java.lang.String r21, java.lang.Object r22) {
                    /*
                        Method dump skipped, instruction units count: 962
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl$roboMsgListener$2.AnonymousClass1.onReceiveMsg(int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.Object):void");
                }
            };
        }
    });

    public abstract String[] listenerTitles();

    public abstract void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task);

    public final ConcurrentHashMap<String, AsyncTask<?, ?>> getTasks() {
        return (ConcurrentHashMap) this.tasks.getValue();
    }

    public final SyncListWrapper<IRobotStateListener> getRobotStateListeners() {
        return (SyncListWrapper) this.robotStateListeners.getValue();
    }

    public final AtomicInteger getRobotState() {
        return this.robotState;
    }

    public final void setRobotState(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.robotState = atomicInteger;
    }

    public final AtomicInteger getTcpServiceConnState() {
        return this.tcpServiceConnState;
    }

    public final void setTcpServiceConnState(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.tcpServiceConnState = atomicInteger;
    }

    public AtomicInteger getRobotConnState() {
        return this.robotConnState;
    }

    public void setRobotConnState(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.robotConnState = atomicInteger;
    }

    public final Object getCurrUslamCodeLock() {
        return this.currUslamCodeLock.getValue();
    }

    public UslamStatusData getCurrUslamStatusData() {
        return (UslamStatusData) this.currUslamStatusData.getValue();
    }

    public final AtomicInteger getCurrUslamCode() {
        return this.currUslamCode;
    }

    public final void setCurrUslamCode(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.currUslamCode = atomicInteger;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public int getRobotServiceConnectState() {
        return this.tcpServiceConnState.get();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public boolean isRobotServiceConnected() {
        return RobotControlManager.INSTANCE.get().isBindedService();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public int getRobotConnectState() {
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "getRobotConnectState robotConnState: " + getRobotConnState().get());
        }
        return getRobotConnState().get();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public boolean isRobotConnected() {
        return getRobotConnState().get() == 2;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public int getRobotState() {
        return this.robotState.get();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public int getUslamCode() {
        return this.currUslamCode.get();
    }

    public void _onReceiveUslamMsg(int code, Object msg) {
        this.currUslamCode.set(code);
    }

    public final RobotMsgListener getRoboMsgListener() {
        return (RobotMsgListener) this.roboMsgListener.getValue();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void init() {
        String str;
        String result;
        String[] titles = listenerTitles();
        int size = titles.length;
        LogUtils.d(childName() + " init() size: " + size);
        int i = size + 5;
        String[] strArr = new String[i];
        int i2 = 0;
        while (i2 < i) {
            if (i2 < size) {
                result = titles[i2];
            } else {
                if (i2 == size) {
                    str = TCP_TITLE.TCP_STATE_INIT_FAIL;
                } else if (i2 == size + 1) {
                    str = TCP_TITLE.TCP_STATE_CON_FAIL;
                } else if (i2 == size + 2) {
                    str = TCP_TITLE.TCP_STATE_CON_ED;
                } else if (i2 == size + 3) {
                    str = TCP_TITLE.TCP_STATE_DISCONNECT_ING;
                } else {
                    str = i2 == size + 4 ? TCP_TITLE.TCP_STATE_DISCONNECT_ED : RobotConst.EMPTY_STR;
                }
                result = str;
            }
            strArr[i2] = result;
            i2++;
        }
        for (String str2 : strArr) {
            LogUtils.d(childName() + " init() title: " + str2);
            RobotControlManager.INSTANCE.get().addListener(str2, getRoboMsgListener());
        }
    }

    public String childName() {
        return TAG;
    }

    public boolean excludeTaskTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return StringsKt.startsWith$default(title, Navigation.MSG_NOTIFY_TAG, false, 2, (Object) null);
    }

    public boolean isRemoveTask(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "removeTask,  title: " + title + ", sessionId: " + sessionId);
        }
        return (MapUtils.INSTANCE.isASyncSuccess(responseCode) || Intrinsics.areEqual(title, DiagnosisTitle.MSG_DIAGNOSIS_INFO_RESPONSE)) ? false : true;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void addRobotStateListener(IRobotStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getRobotStateListeners().add(listener);
        switch (this.robotState.get()) {
            case -1:
            case 0:
            case 3:
            case 6:
                break;
            case 1:
            case 4:
            case 5:
            default:
                listener.onRobotDisconnected();
                break;
            case 2:
                listener.onRobotConnected();
                break;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public boolean removeRobotStateListener(IRobotStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getRobotStateListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void clearRobotStateListener() {
        getRobotStateListeners().clear();
    }

    public void updateTcpServiceConnState() {
        int i;
        AtomicInteger atomicInteger = this.tcpServiceConnState;
        if (RobotControlManager.INSTANCE.get().isBindedService()) {
            i = 2;
        } else {
            i = 5;
        }
        atomicInteger.set(i);
    }

    public void onRobotDisConnected() {
        if (getRobotStateListeners() == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onRobotDisConnected");
        }
        synchronized (getRobotStateListeners()) {
            Iterator<IRobotStateListener> it = getRobotStateListeners().getList().iterator();
            while (it.hasNext()) {
                IRobotStateListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onRobotDisconnected();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public void onRobotDisConnecting() {
        if (getRobotStateListeners() == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onRobotDisConnecting");
        }
        synchronized (getRobotStateListeners()) {
            Iterator<IRobotStateListener> it = getRobotStateListeners().getList().iterator();
            while (it.hasNext()) {
                IRobotStateListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onRobotDisconnecting();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public void onRobotConnected() {
        if (getRobotStateListeners() == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onRobotConnected");
        }
        synchronized (getRobotStateListeners()) {
            Iterator<IRobotStateListener> it = getRobotStateListeners().getList().iterator();
            while (it.hasNext()) {
                IRobotStateListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onRobotConnected();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public void onReceivePending(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    public void onReceiveFailMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (statusCode) {
            case 1:
            case 5:
            case 6:
                if (task != null) {
                    task.reject(new CodeException(statusCode, errMsg));
                }
                TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
                break;
        }
    }

    public void onReceiveSuccessUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    public void onReceiveFailUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    public void removeTask(AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            Iterator<Map.Entry<String, AsyncTask<?, ?>>> it = getTasks().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, AsyncTask<?, ?>> next = it.next();
                if (next == null) {
                    it.remove();
                } else if (Intrinsics.areEqual(next.getValue(), task)) {
                    it.remove();
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void addTcpConnListener(ITcpConnListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RobotControlManager.INSTANCE.get().addTcpStateListener(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void removeTcpConnListener(ITcpConnListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RobotControlManager.INSTANCE.get().removeTcpStateListener(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public void clearTcpConnListener() {
        RobotControlManager.INSTANCE.get().clearTcpStateListener();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public int getTcpConnState() {
        return RobotControlManager.INSTANCE.get().getTcpConnState().get();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateService
    public boolean isTcpConnected() {
        return RobotControlManager.INSTANCE.get().isTcpConnected();
    }
}
