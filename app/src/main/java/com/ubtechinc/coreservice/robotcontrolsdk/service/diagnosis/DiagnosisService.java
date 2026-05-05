package com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.DiagnosisTitle;
import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryMsg;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ClearMotorErrorMsg;
import com.ubtechinc.coreservice.robotcontrol.message.Diagnosis;
import com.ubtechinc.coreservice.robotcontrol.message.DiagnosisInfoListMsg;
import com.ubtechinc.coreservice.robotcontrol.message.MotoErrorNotifyMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrol.message.WarmInfoMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IBatteryListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IMotorListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IWarmInfoListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DiagnosisService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0002Z[B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0006H\u0016J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0016H\u0016J\u0010\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u001fH\u0016J\b\u0010*\u001a\u00020%H\u0016J\u0016\u0010+\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020.0,H\u0016J\b\u0010/\u001a\u00020%H\u0016J0\u00100\u001a\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u000203\u0018\u000102\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000204012\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001f06H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u001fH\u0016J\u0014\u0010:\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u00020.0,J\u0016\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020.0,H\u0016J\n\u0010=\u001a\u0004\u0018\u00010\fH\u0016J\u001e\u0010>\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u00020.0,2\u0006\u0010?\u001a\u00020@H\u0016J\u0014\u0010A\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u00020.0,J\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001f0CH\u0016¢\u0006\u0002\u0010DJ\u0010\u0010E\u001a\u00020%2\b\u0010F\u001a\u0004\u0018\u00010\u0012J\u000e\u0010G\u001a\u00020%2\u0006\u0010H\u001a\u00020\u0014JP\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020@2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020@2\b\u0010L\u001a\u0004\u0018\u00010\u001f2\b\u0010M\u001a\u0004\u0018\u00010\u001f2\b\u0010N\u001a\u0004\u0018\u00010O2\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010,H\u0016JP\u0010Q\u001a\u00020%2\u0006\u0010J\u001a\u00020@2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020@2\b\u0010L\u001a\u0004\u0018\u00010\u001f2\b\u0010M\u001a\u0004\u0018\u00010\u001f2\b\u0010N\u001a\u0004\u0018\u00010O2\u0010\u0010P\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010,H\u0016J\u0010\u0010R\u001a\u00020%2\b\u0010S\u001a\u0004\u0018\u00010 J\u0010\u0010T\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0006H\u0016J\u0010\u0010U\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0016H\u0016J\u0010\u0010V\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aH\u0016J$\u0010W\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010O\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020X012\u0006\u0010Y\u001a\u00020\u001fH\u0016R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\bR!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001b\u0010\bR)\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020 0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b!\u0010\"¨\u0006\\"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IDiagnosisService;", "()V", "batteryListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IBatteryListener;", "getBatteryListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "batteryListeners$delegate", "Lkotlin/Lazy;", "lastBattery", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryMsg;", "getLastBattery", "()Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryMsg;", "setLastBattery", "(Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryMsg;)V", "lastNotityBattery", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "lastNotityMotorMessage", "Lcom/ubtechinc/coreservice/robotcontrol/message/MotoErrorNotifyMsg;", "motoListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IMotorListener;", "getMotoListeners", "motoListeners$delegate", "warmListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IWarmInfoListener;", "getWarmListeners", "warmListeners$delegate", "warmMsgs", "Ljava/util/concurrent/ConcurrentHashMap;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/WarmInfoMsg;", "getWarmMsgs", "()Ljava/util/concurrent/ConcurrentHashMap;", "warmMsgs$delegate", "addBatteryListener", RobotConst.EMPTY_STR, "listener", "addMotorListener", "addWarmListener", "childName", "clearBatteryListener", "clearMotorError", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/ClearMotorErrorMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "clearWarmListener", "diagnosis", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/Diagnosis;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisProgress;", "ids", RobotConst.EMPTY_STR, "excludeTaskTitle", RobotConst.EMPTY_STR, FieldConst.TITLE, "getAllDiagnosisInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/DiagnosisInfoListMsg;", "getBatteryInfo", "getBatteryMsg", "getDiagnosisInfo", "key", RobotConst.EMPTY_STR, "getWarnDiagnosisInfo", "listenerTitles", RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onBatteryInfoChange", "batteryInfo", "onMotorInfoChange", "info", "onReceiveSuccessMsg", "statusCode", "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "onReceiveSuccessUnInTaskMsg", "onReceiveWarmInfo", "warmInfo", "removeBatteryListener", "removeMotorListener", "removeWarmListener", "repair", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/RepairProgress;", "id", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DiagnosisService extends BaseRobotControl implements IDiagnosisService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: batteryListeners$delegate, reason: from kotlin metadata */
    private final Lazy batteryListeners;
    private BatteryMsg lastBattery;
    private BatteryNotifyMsg lastNotityBattery;
    private MotoErrorNotifyMsg lastNotityMotorMessage;

    /* JADX INFO: renamed from: motoListeners$delegate, reason: from kotlin metadata */
    private final Lazy motoListeners;

    /* JADX INFO: renamed from: warmListeners$delegate, reason: from kotlin metadata */
    private final Lazy warmListeners;

    /* JADX INFO: renamed from: warmMsgs$delegate, reason: from kotlin metadata */
    private final Lazy warmMsgs;

    public /* synthetic */ DiagnosisService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DiagnosisService() {
        this.warmMsgs = LazyKt.lazy(new Function0<ConcurrentHashMap<String, WarmInfoMsg>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$warmMsgs$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<String, WarmInfoMsg> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.warmListeners = LazyKt.lazy(new Function0<SyncListWrapper<IWarmInfoListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$warmListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<IWarmInfoListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.batteryListeners = LazyKt.lazy(new Function0<SyncListWrapper<IBatteryListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$batteryListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<IBatteryListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.motoListeners = LazyKt.lazy(new Function0<SyncListWrapper<IMotorListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$motoListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<IMotorListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
    }

    public final ConcurrentHashMap<String, WarmInfoMsg> getWarmMsgs() {
        return (ConcurrentHashMap) this.warmMsgs.getValue();
    }

    public final SyncListWrapper<IWarmInfoListener> getWarmListeners() {
        return (SyncListWrapper) this.warmListeners.getValue();
    }

    public final SyncListWrapper<IBatteryListener> getBatteryListeners() {
        return (SyncListWrapper) this.batteryListeners.getValue();
    }

    public final SyncListWrapper<IMotorListener> getMotoListeners() {
        return (SyncListWrapper) this.motoListeners.getValue();
    }

    public final BatteryMsg getLastBattery() {
        return this.lastBattery;
    }

    public final void setLastBattery(BatteryMsg batteryMsg) {
        this.lastBattery = batteryMsg;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public boolean excludeTaskTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return StringsKt.startsWith$default(title, Navigation.MSG_NOTIFY_TAG, false, 2, (Object) null) || "response_get_battery_info".equals(title);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        WarmInfoMsg warmMsg;
        Intrinsics.checkNotNullParameter(title, "title");
        if (LogConfig.enableTcpAll()) {
            LogUtils.d("Priority log: ", "onReceiveSuccessUnInTaskMsg : title: " + title + "  ;  msg:  " + msg);
        }
        switch (title.hashCode()) {
            case -1107762593:
                if (title.equals(DiagnosisTitle.MSG_DIAGNOSIS_INFO_RESPONSE)) {
                    DiagnosisInfoListMsg list = (DiagnosisInfoListMsg) JsonDecoder.INSTANCE.decode(msg, DiagnosisInfoListMsg.class);
                    if (task != null) {
                        task.resolve(list);
                    }
                    break;
                }
                break;
            case -1091045039:
                if (title.equals("notify_warn_info") && (warmMsg = (WarmInfoMsg) JsonDecoder.INSTANCE.decode(msg, WarmInfoMsg.class)) != null) {
                    WarmInfoMsg lastMsg = getWarmMsgs().get(warmMsg.getType());
                    if (Intrinsics.areEqual(warmMsg, lastMsg)) {
                        long recevieTime = warmMsg.getRecevieTime();
                        Intrinsics.checkNotNull(lastMsg);
                        if (recevieTime - lastMsg.getRecevieTime() < 10000) {
                        }
                    }
                    getWarmMsgs().put(warmMsg.getType(), warmMsg);
                    onReceiveWarmInfo(warmMsg);
                }
                break;
            case -672476728:
                if (title.equals(DiagnosisTitle.MSG_MOTOR_ERROR)) {
                    LogUtils.d(BaseRobotControl.TAG, "DiagnosisTitle.MSG_MOTOR_ERROR：" + msg);
                    MotoErrorNotifyMsg motorMessage = (MotoErrorNotifyMsg) JsonDecoder.INSTANCE.decode(msg, MotoErrorNotifyMsg.class);
                    if (motorMessage != null) {
                        MotoErrorNotifyMsg motoErrorNotifyMsg = this.lastNotityMotorMessage;
                        if (motoErrorNotifyMsg != null) {
                            Intrinsics.checkNotNull(motoErrorNotifyMsg);
                            if (!motoErrorNotifyMsg.isChange(motorMessage)) {
                            }
                        }
                        onMotorInfoChange(motorMessage);
                        this.lastNotityMotorMessage = motorMessage;
                        break;
                    }
                }
                break;
            case 1499062486:
                if (title.equals("notify_battery_info")) {
                    BatteryNotifyMsg batteryNotifyMsg = (BatteryNotifyMsg) JsonDecoder.INSTANCE.decode(msg, BatteryNotifyMsg.class);
                    if (batteryNotifyMsg == null || !Intrinsics.areEqual(batteryNotifyMsg, this.lastNotityBattery)) {
                        onBatteryInfoChange(batteryNotifyMsg);
                        this.lastNotityBattery = batteryNotifyMsg;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (LogConfig.enableTcpAll()) {
            LogUtils.d("Priority log: ", "onReceiveSuccessMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
        }
        switch (title.hashCode()) {
            case -1107762593:
                if (title.equals(DiagnosisTitle.MSG_DIAGNOSIS_INFO_RESPONSE)) {
                    DiagnosisInfoListMsg list = (DiagnosisInfoListMsg) JsonDecoder.INSTANCE.decode(msg, DiagnosisInfoListMsg.class);
                    if (LogConfig.enableTcpAll()) {
                        LogUtils.d(BaseRobotControl.TAG, "aaaaaaaaa：" + task);
                    }
                    if (task != null) {
                        task.resolve(list);
                    }
                    TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
                    break;
                }
                break;
            case -1091045039:
                if (title.equals("notify_warn_info")) {
                    WarmInfoMsg warmMsg = (WarmInfoMsg) JsonDecoder.INSTANCE.decode(msg, WarmInfoMsg.class);
                    if (warmMsg != null) {
                        WarmInfoMsg lastMsg = getWarmMsgs().get(warmMsg.getType());
                        if (!Intrinsics.areEqual(warmMsg, lastMsg) && (lastMsg == null || warmMsg.getRecevieTime() - lastMsg.getRecevieTime() >= 1500)) {
                            getWarmMsgs().put(warmMsg.getType(), warmMsg);
                            onReceiveWarmInfo(warmMsg);
                        }
                    }
                    TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
                    break;
                }
                break;
            case 41770535:
                if (title.equals("response_get_battery_info")) {
                    BatteryMsg batteryMsg = (BatteryMsg) JsonDecoder.INSTANCE.decode(msg, BatteryMsg.class);
                    if (batteryMsg == null || !Intrinsics.areEqual(batteryMsg, this.lastBattery)) {
                        if (task != null) {
                            task.resolve(batteryMsg);
                        }
                        this.lastBattery = batteryMsg;
                        TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
                    }
                    break;
                }
                break;
            case 1499062486:
                if (title.equals("notify_battery_info")) {
                    BatteryNotifyMsg batteryNotifyMsg = (BatteryNotifyMsg) JsonDecoder.INSTANCE.decode(msg, BatteryNotifyMsg.class);
                    if (batteryNotifyMsg == null || !Intrinsics.areEqual(batteryNotifyMsg, this.lastNotityBattery)) {
                        onBatteryInfoChange(batteryNotifyMsg);
                        this.lastNotityBattery = batteryNotifyMsg;
                    }
                    break;
                }
                break;
            case 1829787288:
                if (title.equals(DiagnosisTitle.MSG_RESPONSE_CLEAR_MOTOR_ERROR)) {
                    LogUtils.d(BaseRobotControl.TAG, "MSG_RESPONSE_CLEAR_MOTOR_ERROR：" + task);
                    ClearMotorErrorMsg clearMessage = (ClearMotorErrorMsg) JsonDecoder.INSTANCE.decode(msg, ClearMotorErrorMsg.class);
                    MotoErrorNotifyMsg motoErrorNotifyMsg = this.lastNotityMotorMessage;
                    if (motoErrorNotifyMsg != null) {
                        Intrinsics.checkNotNull(motoErrorNotifyMsg);
                        motoErrorNotifyMsg.reset();
                        MotoErrorNotifyMsg motoErrorNotifyMsg2 = this.lastNotityMotorMessage;
                        Intrinsics.checkNotNull(motoErrorNotifyMsg2);
                        onMotorInfoChange(motoErrorNotifyMsg2);
                    }
                    if (task != null) {
                        task.resolve(clearMessage);
                    }
                    TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
                    break;
                }
                break;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{DiagnosisTitle.MSG_NOTIFY, "response_get_battery_info", "notify_battery_info", "notify_warn_info", DiagnosisTitle.MSG_DIAGNOSIS_INFO_RESPONSE, DiagnosisTitle.MSG_MOTOR_ERROR, DiagnosisTitle.MSG_RESPONSE_CLEAR_MOTOR_ERROR};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public ProgressiveAsyncTask<List<Diagnosis>, CodeException, DiagnosisProgress> diagnosis(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return (ProgressiveAsyncTask) new ProgressiveAsyncTask<List<? extends Diagnosis>, CodeException, DiagnosisProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$diagnosis$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(DiagnosisTitle.MSG_DIAGNOSIS, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public ProgressiveAsyncTask<Object, CodeException, RepairProgress> repair(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ProgressiveAsyncTask<Object, CodeException, RepairProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$repair$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(DiagnosisTitle.MSG_DIAGNOSIS, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public AsyncTask<BatteryMsg, CodeException> getBatteryInfo() {
        return new AsyncTask<BatteryMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$getBatteryInfo$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_get_battery_info", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public AsyncTask<ClearMotorErrorMsg, CodeException> clearMotorError() {
        return new AsyncTask<ClearMotorErrorMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$clearMotorError$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(DiagnosisTitle.MSG_REQUEST_CLEAR_MOTOR_ERROR, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new ClearMotorErrorMsg(), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void addWarmListener(IWarmInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getWarmListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void removeWarmListener(IWarmInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getWarmListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void clearWarmListener() {
        getWarmListeners().clear();
    }

    public final void onReceiveWarmInfo(WarmInfoMsg warmInfo) {
        if (warmInfo == null) {
            return;
        }
        synchronized (getWarmListeners()) {
            Iterator<IWarmInfoListener> it = getWarmListeners().getList().iterator();
            while (it.hasNext()) {
                IWarmInfoListener item = it.next();
                if (item == null) {
                    it.remove();
                } else {
                    item.onReceiveWarmInfo(warmInfo);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void addBatteryListener(IBatteryListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryListeners().add(listener);
        BatteryNotifyMsg it = this.lastNotityBattery;
        if (it != null) {
            listener.onBatteryChange(it);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void removeBatteryListener(IBatteryListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void clearBatteryListener() {
        getBatteryListeners().clear();
    }

    public final AsyncTask<DiagnosisInfoListMsg, CodeException> getWarnDiagnosisInfo() {
        return getDiagnosisInfo(-1);
    }

    public final AsyncTask<DiagnosisInfoListMsg, CodeException> getAllDiagnosisInfo() {
        return getDiagnosisInfo(0);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public AsyncTask<DiagnosisInfoListMsg, CodeException> getDiagnosisInfo(final int key) {
        AsyncTask<DiagnosisInfoListMsg, CodeException> asyncTask = new AsyncTask<DiagnosisInfoListMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService$getDiagnosisInfo$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("key", key);
                RobotControlManager.INSTANCE.get().sendMsg(DiagnosisTitle.MSG_DIAGNOSIS_INFO, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(BaseRobotControl.TAG, "   request_get_diagnostic_info ; Task: " + asyncTask);
        }
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public BatteryMsg getBatteryMsg() {
        BatteryNotifyMsg it = this.lastNotityBattery;
        if (it != null) {
            return new BatteryMsg(it.getSoc(), it.getBatteryStatus(), it.getTemperature(), it.getVoltage(), it.getConnectStatus());
        }
        return null;
    }

    public final void onBatteryInfoChange(BatteryNotifyMsg batteryInfo) {
        if (batteryInfo == null) {
            return;
        }
        synchronized (getBatteryListeners()) {
            Iterator<IBatteryListener> it = getBatteryListeners().getList().iterator();
            while (it.hasNext()) {
                IBatteryListener item = it.next();
                if (item == null) {
                    it.remove();
                } else {
                    item.onBatteryChange(batteryInfo);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void addMotorListener(IMotorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MotoErrorNotifyMsg it = this.lastNotityMotorMessage;
        if (it != null) {
            listener.onMotorChange(it);
        }
        synchronized (getMotoListeners()) {
            getMotoListeners().add(listener);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IDiagnosisService
    public void removeMotorListener(IMotorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (getMotoListeners()) {
            getMotoListeners().remove(listener);
        }
    }

    public final void onMotorInfoChange(MotoErrorNotifyMsg info) {
        Intrinsics.checkNotNullParameter(info, "info");
        synchronized (getMotoListeners()) {
            Iterator<IMotorListener> it = getMotoListeners().getList().iterator();
            while (it.hasNext()) {
                IMotorListener item = it.next();
                if (item == null) {
                    it.remove();
                } else {
                    item.onMotorChange(info);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String childName() {
        return "DiagnosisService";
    }

    /* JADX INFO: compiled from: DiagnosisService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisService$Companion;", RobotConst.EMPTY_STR, "()V", "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IDiagnosisService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IDiagnosisService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: DiagnosisService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final DiagnosisService instance = new DiagnosisService(null);

        private INSTANCE() {
        }

        public final DiagnosisService getInstance() {
            return instance;
        }
    }
}
