package com.ubtechinc.coreservice.robotcontrolsdk.service.nofity;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.DataListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifyManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018H\u0016¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002JP\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\u00162\b\u0010$\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0010\u0010%\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&H\u0016JP\u0010'\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\u00162\b\u0010$\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0010\u0010%\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&H\u0016J\u000e\u0010(\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007¨\u0006-"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "()V", "batteryDataListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/DataListener;", "getBatteryDataListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "batteryDataListeners$delegate", "Lkotlin/Lazy;", "emergencyDataListeners", "getEmergencyDataListeners", "emergencyDataListeners$delegate", "radarDataListeners", "getRadarDataListeners", "radarDataListeners$delegate", "addBatteryDataListener", RobotConst.EMPTY_STR, "listener", "addEmergencyDataListener", "addRadarListener", "childName", RobotConst.EMPTY_STR, "listenerTitles", RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "notifyData", "listWrapper", "msg", RobotConst.EMPTY_STR, "onReceiveSuccessMsg", "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "onReceiveSuccessUnInTaskMsg", "removeBatteryDataListener", "removeEmergencyDataListener", "removeRadarListener", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotifyManager extends BaseRobotControl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MSG_NOTIFY_BATTERY = "notify_battery_info";
    public static final String MSG_NOTIFY_EMR = "notify_emr_status";
    public static final String MSG_NOTIFY_RADAR_DISTANCE = "notify_lidar_min_distance";
    public static final String TAG = "NotifyManager";

    /* JADX INFO: renamed from: radarDataListeners$delegate, reason: from kotlin metadata */
    private final Lazy radarDataListeners = LazyKt.lazy(new Function0<SyncListWrapper<DataListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.NotifyManager$radarDataListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<DataListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    /* JADX INFO: renamed from: batteryDataListeners$delegate, reason: from kotlin metadata */
    private final Lazy batteryDataListeners = LazyKt.lazy(new Function0<SyncListWrapper<DataListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.NotifyManager$batteryDataListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<DataListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    /* JADX INFO: renamed from: emergencyDataListeners$delegate, reason: from kotlin metadata */
    private final Lazy emergencyDataListeners = LazyKt.lazy(new Function0<SyncListWrapper<DataListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.NotifyManager$emergencyDataListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<DataListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    public NotifyManager() {
        init();
    }

    private final SyncListWrapper<DataListener> getRadarDataListeners() {
        return (SyncListWrapper) this.radarDataListeners.getValue();
    }

    private final SyncListWrapper<DataListener> getBatteryDataListeners() {
        return (SyncListWrapper) this.batteryDataListeners.getValue();
    }

    private final SyncListWrapper<DataListener> getEmergencyDataListeners() {
        return (SyncListWrapper) this.emergencyDataListeners.getValue();
    }

    public final void addRadarListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "add radarListener ");
        }
        getRadarDataListeners().add(listener);
    }

    public final void removeRadarListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "remove radarListener ");
        }
        getRadarDataListeners().remove(listener);
    }

    public final void addBatteryDataListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "add  batteryStateListener ");
        }
        getBatteryDataListeners().add(listener);
    }

    public final void removeBatteryDataListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "remove batteryStateListener ");
        }
        getBatteryDataListeners().remove(listener);
    }

    public final void addEmergencyDataListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "add  addEmergencyDataListener ");
        }
        getEmergencyDataListeners().add(listener);
    }

    public final void removeEmergencyDataListener(DataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "remove removeEmergencyDataListener ");
        }
        getEmergencyDataListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessUnInTaskMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -280284227:
                if (title.equals(MSG_NOTIFY_EMR)) {
                    if (LogConfig.enableTcpAll()) {
                        LogUtils.i(TAG, "onReceiveSuccessUnInTaskMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
                    }
                    notifyData(getEmergencyDataListeners(), msg);
                    break;
                }
                break;
            case 1499062486:
                if (title.equals("notify_battery_info")) {
                    if (LogConfig.enableTcpAll()) {
                        LogUtils.i(TAG, "onReceiveSuccessUnInTaskMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
                    }
                    notifyData(getBatteryDataListeners(), msg);
                    break;
                }
                break;
            case 1505368031:
                if (title.equals(MSG_NOTIFY_RADAR_DISTANCE)) {
                    if (LogConfig.enableTcpAll()) {
                        LogUtils.i(TAG, "onReceiveSuccessUnInTaskMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
                    }
                    notifyData(getRadarDataListeners(), msg);
                    break;
                }
                break;
        }
    }

    private final void notifyData(SyncListWrapper<DataListener> listWrapper, Object msg) {
        if (listWrapper.getList().size() == 0 || msg == null) {
            return;
        }
        synchronized (listWrapper) {
            Iterator<DataListener> it = listWrapper.getList().iterator();
            while (it.hasNext()) {
                DataListener item = it.next();
                if (item == null) {
                    it.remove();
                } else {
                    item.onDataListener(msg);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{MSG_NOTIFY_RADAR_DISTANCE, "notify_battery_info", MSG_NOTIFY_EMR};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String childName() {
        return TAG;
    }

    /* JADX INFO: compiled from: NotifyManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager$Companion;", RobotConst.EMPTY_STR, "()V", "MSG_NOTIFY_BATTERY", RobotConst.EMPTY_STR, "MSG_NOTIFY_EMR", "MSG_NOTIFY_RADAR_DISTANCE", "TAG", "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NotifyManager get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: NotifyManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/NotifyManager;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final NotifyManager instance = new NotifyManager();

        private INSTANCE() {
        }

        public final NotifyManager getInstance() {
            return instance;
        }
    }
}
