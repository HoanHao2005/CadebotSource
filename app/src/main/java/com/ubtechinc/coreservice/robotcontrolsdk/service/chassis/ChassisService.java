package com.ubtechinc.coreservice.robotcontrolsdk.service.chassis;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.Chassis;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ChassisPoseMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnChassisPoseChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChassisService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 32\u00020\u00012\u00020\u0002:\u000234B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016J\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0002\u0010#J\u0012\u0010$\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002JP\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"2\b\u0010,\u001a\u0004\u0018\u00010-2\u0010\u0010.\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010/H\u0016JP\u00100\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"2\b\u0010,\u001a\u0004\u0018\u00010-2\u0010\u0010.\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010/H\u0016J\u0010\u00101\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u00102\u001a\u00020\u001aH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017¨\u00065"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IChassisService;", "()V", "_chassisPose", "Lcom/ubtechinc/coreservice/robotcontrol/message/ChassisPoseMsg;", "chassisPoseDelayRunnable", "Ljava/lang/Runnable;", "getChassisPoseDelayRunnable", "()Ljava/lang/Runnable;", "chassisPoseDelayRunnable$delegate", "Lkotlin/Lazy;", "lastChassisPoseUpdateTime", RobotConst.EMPTY_STR, "paser", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisResponseParser;", "getPaser", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisResponseParser;", "paser$delegate", "poseChangeListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnChassisPoseChangeListener;", "getPoseChangeListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "poseChangeListeners$delegate", "addPoseListener", RobotConst.EMPTY_STR, "listener", "clearPoseListener", "doSetCurrChassisPose", "pose", "getCurrChassisPose", "listenerTitles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onChassisPoseChange", "onReceiveSuccessMsg", "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "onReceiveSuccessUnInTaskMsg", "removePoseListener", "resetCurrChassisPose", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChassisService extends BaseRobotControl implements IChassisService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "ChassisService";
    private ChassisPoseMsg _chassisPose;
    private long lastChassisPoseUpdateTime;

    /* JADX INFO: renamed from: chassisPoseDelayRunnable$delegate, reason: from kotlin metadata */
    private final Lazy chassisPoseDelayRunnable = LazyKt.lazy(new ChassisService$chassisPoseDelayRunnable$2(this));

    /* JADX INFO: renamed from: paser$delegate, reason: from kotlin metadata */
    private final Lazy paser = LazyKt.lazy(new Function0<ChassisResponseParser>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.chassis.ChassisService$paser$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ChassisResponseParser invoke() {
            return new ChassisResponseParser();
        }
    });

    /* JADX INFO: renamed from: poseChangeListeners$delegate, reason: from kotlin metadata */
    private final Lazy poseChangeListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnChassisPoseChangeListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.chassis.ChassisService$poseChangeListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<OnChassisPoseChangeListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    private final Runnable getChassisPoseDelayRunnable() {
        return (Runnable) this.chassisPoseDelayRunnable.getValue();
    }

    private final ChassisResponseParser getPaser() {
        return (ChassisResponseParser) this.paser.getValue();
    }

    private final SyncListWrapper<OnChassisPoseChangeListener> getPoseChangeListeners() {
        return (SyncListWrapper) this.poseChangeListeners.getValue();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService
    /* JADX INFO: renamed from: getCurrChassisPose, reason: from getter */
    public ChassisPoseMsg get_chassisPose() {
        return this._chassisPose;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService
    public void resetCurrChassisPose() {
        ChassisPoseMsg $this$resetCurrChassisPose_u24lambda_u2d0 = this._chassisPose;
        if ($this$resetCurrChassisPose_u24lambda_u2d0 != null && System.currentTimeMillis() - this.lastChassisPoseUpdateTime > 10000) {
            $this$resetCurrChassisPose_u24lambda_u2d0.setX(0.0d);
            $this$resetCurrChassisPose_u24lambda_u2d0.setY(0.0d);
            $this$resetCurrChassisPose_u24lambda_u2d0.setTheta(0.0d);
            $this$resetCurrChassisPose_u24lambda_u2d0.setLinearSpeed(0.0d);
            $this$resetCurrChassisPose_u24lambda_u2d0.setAngleSpeed(0.0d);
        }
    }

    public final void doSetCurrChassisPose(ChassisPoseMsg pose) {
        synchronized (ChassisPoseMsg.class) {
            this._chassisPose = pose;
            long currTime = System.currentTimeMillis();
            long capTime = currTime - this.lastChassisPoseUpdateTime;
            if (capTime < 60) {
                ThreadUtils.INSTANCE.removeRunnable(getChassisPoseDelayRunnable());
                ThreadUtils.INSTANCE.runInMainDelay(getChassisPoseDelayRunnable(), capTime);
            } else {
                this.lastChassisPoseUpdateTime = System.currentTimeMillis();
                onChassisPoseChange(pose);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChassisPoseChange(ChassisPoseMsg pose) {
        if (pose == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(MapService.TAG, "onChassisPoseChange pose: " + pose);
        }
        synchronized (getPoseChangeListeners()) {
            Iterator<OnChassisPoseChangeListener> it = getPoseChangeListeners().getList().iterator();
            while (it.hasNext()) {
                OnChassisPoseChangeListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onChassisPoseChange(pose);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService
    public void addPoseListener(OnChassisPoseChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPoseChangeListeners().add(listener);
        ChassisPoseMsg it = this._chassisPose;
        if (it != null) {
            listener.onChassisPoseChange(it);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService
    public void removePoseListener(OnChassisPoseChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPoseChangeListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IChassisService
    public void clearPoseListener(OnChassisPoseChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPoseChangeListeners().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (Intrinsics.areEqual(title, Chassis.MSG_NOTIFY_POSE)) {
            getPaser().paseNotifyPose(this, responseCode, msg);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{Chassis.MSG_NOTIFY_POSE};
    }

    /* JADX INFO: compiled from: ChassisService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IChassisService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IChassisService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: ChassisService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final ChassisService instance = new ChassisService();

        private INSTANCE() {
        }

        public final ChassisService getInstance() {
            return instance;
        }
    }
}
