package com.ubtechinc.coreservice.robotcontrolsdk.service.nofity;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.RadarMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.DataListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnHumanListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnRadarDataListener;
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

/* JADX INFO: compiled from: RadarService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\rH\u0016R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/RadarService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRadarService;", "()V", "humanListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnHumanListener;", "getHumanListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "humanListeners$delegate", "Lkotlin/Lazy;", "mHumanIn", RobotConst.EMPTY_STR, "mHumanInOutDistance", RobotConst.EMPTY_STR, "radarDataListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnRadarDataListener;", "getRadarDataListeners", "radarDataListeners$delegate", "addHumanListener", RobotConst.EMPTY_STR, "listener", "addRadarListener", "getHumanInOutDistance", "isHumanIn", "removeHumanListener", "removeRadarListener", "setHumanInOutDistance", "distance", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RadarService implements IRadarService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "RadarService";
    private boolean mHumanIn;
    private float mHumanInOutDistance = 2.0f;

    /* JADX INFO: renamed from: radarDataListeners$delegate, reason: from kotlin metadata */
    private final Lazy radarDataListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnRadarDataListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.RadarService$radarDataListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<OnRadarDataListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    /* JADX INFO: renamed from: humanListeners$delegate, reason: from kotlin metadata */
    private final Lazy humanListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnHumanListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.RadarService$humanListeners$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SyncListWrapper<OnHumanListener> invoke() {
            return new SyncListWrapper<>();
        }
    });

    public RadarService() {
        NotifyManager.INSTANCE.get().addRadarListener(new DataListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.nofity.RadarService.1
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.DataListener
            public void onDataListener(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                RadarMsg state = (RadarMsg) JsonDecoder.INSTANCE.decode(data, RadarMsg.class);
                if (state == null) {
                    return;
                }
                float minDistance = state.getMin_distance();
                boolean valid = state.getData_validity();
                if (valid) {
                    if (!RadarService.this.getRadarDataListeners().getList().isEmpty()) {
                        SyncListWrapper radarDataListeners = RadarService.this.getRadarDataListeners();
                        RadarService radarService = RadarService.this;
                        synchronized (radarDataListeners) {
                            for (T item : radarService.getRadarDataListeners().getList()) {
                                item.onDistanceChanged(minDistance);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    boolean humanIn = minDistance <= RadarService.this.mHumanInOutDistance;
                    if (LogConfig.enableTcpAll()) {
                        LogUtils.i(RadarService.TAG, " humanIn " + humanIn + ", last state humanIn " + RadarService.this.mHumanIn);
                    }
                    if (humanIn != RadarService.this.mHumanIn) {
                        RadarService.this.mHumanIn = humanIn;
                        if (true ^ RadarService.this.getHumanListeners().getList().isEmpty()) {
                            SyncListWrapper humanListeners = RadarService.this.getHumanListeners();
                            RadarService radarService2 = RadarService.this;
                            synchronized (humanListeners) {
                                Iterator it = radarService2.getHumanListeners().getList().iterator();
                                while (it.hasNext()) {
                                    OnHumanListener humanItem = (OnHumanListener) it.next();
                                    if (humanItem != null) {
                                        if (radarService2.mHumanIn) {
                                            humanItem.onHumanIn();
                                        } else {
                                            humanItem.onHumanOut();
                                        }
                                    } else {
                                        it.remove();
                                    }
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                LogUtils.w(RadarService.TAG, " state.valid is false, ignore it");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SyncListWrapper<OnRadarDataListener> getRadarDataListeners() {
        return (SyncListWrapper) this.radarDataListeners.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SyncListWrapper<OnHumanListener> getHumanListeners() {
        return (SyncListWrapper) this.humanListeners.getValue();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    public void setHumanInOutDistance(float distance) {
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, " setHumanInOutDistance " + distance);
        }
        this.mHumanInOutDistance = distance;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    /* JADX INFO: renamed from: getHumanInOutDistance, reason: from getter */
    public float getMHumanInOutDistance() {
        return this.mHumanInOutDistance;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    public void addRadarListener(OnRadarDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "add radarListener ");
        }
        getRadarDataListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    public void removeRadarListener(OnRadarDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "remove radarListener ");
        }
        getRadarDataListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    public void addHumanListener(OnHumanListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "addHuman Listener ");
        }
        getHumanListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    public void removeHumanListener(OnHumanListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpAll()) {
            LogUtils.i(TAG, "remove HumanListener ");
        }
        getHumanListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRadarService
    /* JADX INFO: renamed from: isHumanIn, reason: from getter */
    public boolean getMHumanIn() {
        return this.mHumanIn;
    }

    /* JADX INFO: compiled from: RadarService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/RadarService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRadarService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IRadarService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: RadarService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/RadarService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/RadarService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/nofity/RadarService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final RadarService instance = new RadarService();

        private INSTANCE() {
        }

        public final RadarService getInstance() {
            return instance;
        }
    }
}
