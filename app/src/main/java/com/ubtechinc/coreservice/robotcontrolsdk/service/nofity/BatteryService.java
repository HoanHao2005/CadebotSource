package com.ubtechinc.coreservice.robotcontrolsdk.service.nofity;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryCalibrationListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: BatteryService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u000256B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0016J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0002\u0010'JP\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010&2\b\u0010.\u001a\u0004\u0018\u00010&2\b\u0010/\u001a\u0004\u0018\u0001002\u0010\u00101\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0016JP\u00102\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010&2\b\u0010.\u001a\u0004\u0018\u00010&2\b\u0010/\u001a\u0004\u0018\u0001002\u0010\u00101\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0016J\u0010\u00103\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0016J\u0010\u00104\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u00067"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IBatteryService;", "()V", "batteryCalibrationListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/BatteryCalibrationListener;", "getBatteryCalibrationListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "batteryCalibrationListener$delegate", "Lkotlin/Lazy;", "batteryStateListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/BatteryStateListener;", "getBatteryStateListener", "batteryStateListener$delegate", "cachedBatteryMsg", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "getCachedBatteryMsg", "()Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "setCachedBatteryMsg", "(Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;)V", "preBatteryMsg", "getPreBatteryMsg", "setPreBatteryMsg", "addBatteryListener", RobotConst.EMPTY_STR, "listener", "addCalibrationListener", "getBatteryInfo", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getBatteryInfoCached", "isChargeDock", RobotConst.EMPTY_STR, "isChargeLine", "isCharging", "listenerTitles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onReceiveSuccessMsg", "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "onReceiveSuccessUnInTaskMsg", "removeBatteryListener", "removeCalibrationListener", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BatteryService extends BaseRobotControl implements IBatteryService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "BatteryService ";
    private BatteryNotifyMsg cachedBatteryMsg;
    private BatteryNotifyMsg preBatteryMsg;

    /* JADX INFO: renamed from: batteryStateListener$delegate, reason: from kotlin metadata */
    private final Lazy batteryStateListener = LazyKt.lazy(new Function0<SyncListWrapper<BatteryStateListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.BatteryService$batteryStateListener$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<BatteryStateListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    /* JADX INFO: renamed from: batteryCalibrationListener$delegate, reason: from kotlin metadata */
    private final Lazy batteryCalibrationListener = LazyKt.lazy(new Function0<SyncListWrapper<BatteryCalibrationListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.BatteryService$batteryCalibrationListener$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<BatteryCalibrationListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    private final SyncListWrapper<BatteryStateListener> getBatteryStateListener() {
        return (SyncListWrapper) this.batteryStateListener.getValue();
    }

    private final SyncListWrapper<BatteryCalibrationListener> getBatteryCalibrationListener() {
        return (SyncListWrapper) this.batteryCalibrationListener.getValue();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public boolean isCharging() {
        BatteryNotifyMsg batteryNotifyMsg = this.cachedBatteryMsg;
        if (batteryNotifyMsg != null && batteryNotifyMsg.getOperateState() == 3) {
            return true;
        }
        BatteryNotifyMsg batteryNotifyMsg2 = this.cachedBatteryMsg;
        return batteryNotifyMsg2 != null && batteryNotifyMsg2.getOperateState() == 240;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public boolean isChargeLine() {
        BatteryNotifyMsg batteryNotifyMsg = this.cachedBatteryMsg;
        return batteryNotifyMsg != null && batteryNotifyMsg.getConnectStatus() == 1;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public boolean isChargeDock() {
        BatteryNotifyMsg batteryNotifyMsg = this.cachedBatteryMsg;
        return batteryNotifyMsg != null && batteryNotifyMsg.getConnectStatus() == 2;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public void addBatteryListener(BatteryStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryStateListener().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public void removeBatteryListener(BatteryStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryStateListener().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    /* JADX INFO: renamed from: getBatteryInfoCached, reason: from getter */
    public BatteryNotifyMsg getCachedBatteryMsg() {
        return this.cachedBatteryMsg;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public void addCalibrationListener(BatteryCalibrationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryCalibrationListener().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public void removeCalibrationListener(BatteryCalibrationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getBatteryCalibrationListener().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService
    public AsyncTask<BatteryNotifyMsg, CodeException> getBatteryInfo() {
        return new AsyncTask<BatteryNotifyMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.BatteryService$getBatteryInfo$task$1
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

    public final BatteryNotifyMsg getCachedBatteryMsg() {
        return this.cachedBatteryMsg;
    }

    public final void setCachedBatteryMsg(BatteryNotifyMsg batteryNotifyMsg) {
        this.cachedBatteryMsg = batteryNotifyMsg;
    }

    public final BatteryNotifyMsg getPreBatteryMsg() {
        return this.preBatteryMsg;
    }

    public final void setPreBatteryMsg(BatteryNotifyMsg batteryNotifyMsg) {
        this.preBatteryMsg = batteryNotifyMsg;
    }

    /* JADX INFO: compiled from: BatteryService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BatteryService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: BatteryService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/BatteryService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final BatteryService instance = new BatteryService();

        private INSTANCE() {
        }

        public final BatteryService getInstance() {
            return instance;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        LogUtils.d(TAG, "onReceiveSuccessMsg : title: " + title + "  ;  msg:  " + msg + " ; sessionId: " + sessionId + " ; errMsg: " + errMsg);
        if (Intrinsics.areEqual(title, "response_get_battery_info")) {
            AsyncTask<?, ?> asyncTask = getTasks().get(sessionId == null ? RobotConst.EMPTY_STR : sessionId);
            if (asyncTask == null) {
                return;
            }
            BatteryNotifyMsg batteryMsg = (BatteryNotifyMsg) JsonDecoder.INSTANCE.decode(msg, BatteryNotifyMsg.class);
            asyncTask.resolve(batteryMsg);
            if (!Intrinsics.areEqual(batteryMsg, this.cachedBatteryMsg)) {
                this.preBatteryMsg = this.cachedBatteryMsg;
                this.cachedBatteryMsg = batteryMsg;
            }
            TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        BatteryNotifyMsg batteryMsg;
        Intrinsics.checkNotNullParameter(title, "title");
        LogUtils.d(TAG, "onReceiveSuccessUnInTaskMsg : title: " + title + "  ;  msg:  " + msg + " ; sessionId: " + sessionId + " ; errMsg: " + errMsg);
        if (Intrinsics.areEqual(title, "notify_battery_info") && (batteryMsg = (BatteryNotifyMsg) JsonDecoder.INSTANCE.decode(msg, BatteryNotifyMsg.class)) != null) {
            int calibrateFlag = batteryMsg.getCalibrateFlag();
            BatteryNotifyMsg batteryNotifyMsg = this.preBatteryMsg;
            LogUtils.d(TAG, "battery change!, " + calibrateFlag + " : " + (batteryNotifyMsg != null ? Integer.valueOf(batteryNotifyMsg.getCalibrateFlag()) : null));
            if (!Intrinsics.areEqual(batteryMsg, this.cachedBatteryMsg)) {
                this.preBatteryMsg = this.cachedBatteryMsg;
                this.cachedBatteryMsg = batteryMsg;
                LogUtils.d(TAG, "battery change!");
                if (getBatteryCalibrationListener().getList().size() != 0) {
                    synchronized (getBatteryCalibrationListener()) {
                        for (BatteryCalibrationListener item : getBatteryCalibrationListener().getList()) {
                            LogUtils.d(TAG, "onBatteryCheck");
                            item.onBatteryCheck(batteryMsg.getCalibrateFlag() == 1);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                if (getBatteryStateListener().getList().size() != 0) {
                    synchronized (getBatteryStateListener()) {
                        for (BatteryStateListener item2 : getBatteryStateListener().getList()) {
                            item2.onBatteryChange(batteryMsg);
                            BatteryNotifyMsg batteryNotifyMsg2 = this.preBatteryMsg;
                            if (!(batteryNotifyMsg2 != null && batteryMsg.getOperateState() == batteryNotifyMsg2.getOperateState())) {
                                if (batteryMsg.getOperateState() == 3 || batteryMsg.getOperateState() == 240) {
                                    item2.onCharging(batteryMsg.getOperateState());
                                } else {
                                    item2.onDisCharge();
                                }
                            } else {
                                BatteryNotifyMsg batteryNotifyMsg3 = this.preBatteryMsg;
                                if (!(batteryNotifyMsg3 != null && batteryMsg.getConnectStatus() == batteryNotifyMsg3.getConnectStatus())) {
                                    if (batteryMsg.getConnectStatus() == 1 || batteryMsg.getConnectStatus() == 2) {
                                        item2.onConnecting(batteryMsg.getConnectStatus());
                                    } else {
                                        item2.onDisconnect();
                                    }
                                }
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{"response_get_battery_info", "notify_battery_info"};
    }
}
