package com.ubtechinc.coreservice.robotcontrolsdk.service.nofity;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.EmergencyMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IEmergencyStopService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.DataListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.EmergencyStateListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.utils.LogUtils;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmergencyService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IEmergencyStopService;", "()V", "emergencyStateListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/EmergencyStateListener;", "getEmergencyStateListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "emergencyStateListener$delegate", "Lkotlin/Lazy;", "mStateValue", RobotConst.EMPTY_STR, "addEmergencyListener", RobotConst.EMPTY_STR, "listener", "isEmergencyStop", RobotConst.EMPTY_STR, "onSateChanged", "state", "onStateChanged", "removeEmergencyListener", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EmergencyService implements IEmergencyStopService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int NOT_EMERGENCY = 0;
    public static final String TAG = "EmergencyStopService";

    /* JADX INFO: renamed from: emergencyStateListener$delegate, reason: from kotlin metadata */
    private final Lazy emergencyStateListener = LazyKt.lazy(new Function0<SyncListWrapper<EmergencyStateListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.EmergencyService$emergencyStateListener$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<EmergencyStateListener> invoke() {
            return new SyncListWrapper<>();
        }
    });
    private int mStateValue;

    public EmergencyService() {
        NotifyManager.INSTANCE.get().addEmergencyDataListener(new DataListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.EmergencyService.1
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.DataListener
            public void onDataListener(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                EmergencyMsg state = (EmergencyMsg) JsonDecoder.INSTANCE.decode(data, EmergencyMsg.class);
                if (state != null) {
                    EmergencyService emergencyService = EmergencyService.this;
                    boolean changed = false;
                    synchronized (EmergencyService.class) {
                        if (emergencyService.mStateValue != state.getEmr_stop()) {
                            LogUtils.i(EmergencyService.TAG, " on receive emergency data (" + state + ")");
                            emergencyService.mStateValue = state.getEmr_stop();
                            changed = true;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    if (changed) {
                        emergencyService.onStateChanged();
                    }
                }
            }
        });
    }

    private final SyncListWrapper<EmergencyStateListener> getEmergencyStateListener() {
        return (SyncListWrapper) this.emergencyStateListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChanged() {
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "on emergence state changed " + this.mStateValue);
        }
        synchronized (getEmergencyStateListener()) {
            Iterator<EmergencyStateListener> it = getEmergencyStateListener().getList().iterator();
            while (it.hasNext()) {
                EmergencyStateListener item = it.next();
                if (item == null) {
                    it.remove();
                } else {
                    onSateChanged(this.mStateValue, item);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void onSateChanged(int state, EmergencyStateListener listener) {
        if (state != 0) {
            listener.onEmergencyStop();
        } else {
            listener.releaseEmergencyStop();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IEmergencyStopService
    public boolean isEmergencyStop() {
        return this.mStateValue != 0;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IEmergencyStopService
    public void addEmergencyListener(EmergencyStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEmergencyStateListener().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IEmergencyStopService
    public void removeEmergencyListener(EmergencyStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEmergencyStateListener().remove(listener);
    }

    /* JADX INFO: compiled from: EmergencyService.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService$Companion;", RobotConst.EMPTY_STR, "()V", "NOT_EMERGENCY", RobotConst.EMPTY_STR, "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EmergencyService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: EmergencyService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/EmergencyService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final EmergencyService instance = new EmergencyService();

        private INSTANCE() {
        }

        public final EmergencyService getInstance() {
            return instance;
        }
    }
}
