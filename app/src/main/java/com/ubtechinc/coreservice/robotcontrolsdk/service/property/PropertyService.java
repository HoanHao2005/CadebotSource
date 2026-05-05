package com.ubtechinc.coreservice.robotcontrolsdk.service.property;

import com.ubtechinc.coreservice.robotcontrol.data.Battery;
import com.ubtechinc.coreservice.robotcontrol.data.Chassis;
import com.ubtechinc.coreservice.robotcontrol.data.FactoryConfig;
import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.Property;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryTypeMsg;
import com.ubtechinc.coreservice.robotcontrol.message.FactoryConfigMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LinuxTimeMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ModuleVersionMsg;
import com.ubtechinc.coreservice.robotcontrol.message.PropertyMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ResetChassisMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrol.message.SetLinuxTime;
import com.ubtechinc.coreservice.robotcontrolsdk.EnumCons;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.SoftPowerListener;
import com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$roboMsgListener$2;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.Timestamp;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotMsgListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PropertyService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \\2\u00020\u0001:\u0002\\]B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\"\u001a\u00020\u0011H\u0016J\u0016\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J(\u0010.\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010/\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u0011H\u0016J\u0016\u00101\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0016\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0014\u00103\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0006\u00104\u001a\u00020\u0017J\u0011\u00105\u001a\b\u0012\u0004\u0012\u00020\u001106¢\u0006\u0002\u00107J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010:\u001a\u000209H\u0016J\u001c\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010:\u001a\u000209H\u0016J\u0014\u0010<\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u0010\u0010=\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0016\u0010>\u001a\u00020\u00172\u000e\u0010?\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0012J\u0014\u0010@\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001b0\u0012H\u0016J\u001c\u0010B\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010C\u001a\u00020\u0011H\u0016J\u001c\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010E\u001a\u00020\u0011H\u0016J\u001c\u0010F\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010G\u001a\u00020\u0011H\u0016J\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010G\u001a\u00020\u0011H\u0016J$\u0010I\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u0011H\u0016J\u001e\u0010K\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010J\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010L\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0011H\u0016J\u001c\u0010P\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010G\u001a\u00020\u0011H\u0016J\u001c\u0010Q\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010R\u001a\u00020+H\u0016J\u001c\u0010S\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010T\u001a\u00020\u0011H\u0016J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010G\u001a\u00020\u0011H\u0016J&\u0010V\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010/\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010\u0011H\u0016J\u001e\u0010W\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010J\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010X\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010G\u001a\u00020\u0011H\u0016J\u001c\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010Z\u001a\u00020[H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR/\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u0006^"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/property/PropertyService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IPropertyService;", "()V", "roboMsgListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "getRoboMsgListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "roboMsgListener$delegate", "Lkotlin/Lazy;", "softPowerListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/SoftPowerListener;", "getSoftPowerListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "softPowerListeners$delegate", "tasks", "Ljava/util/concurrent/ConcurrentHashMap;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "getTasks", "()Ljava/util/concurrent/ConcurrentHashMap;", "tasks$delegate", "addSoftPowerListener", RobotConst.EMPTY_STR, "softPowerListener", "clearCalibrate", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryTypeMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getAbyssDetection", "getBatteryType", "getCruiseReversalSpeed", "getCruiseSpeed", "getFactoryConfig", "Lcom/ubtechinc/coreservice/robotcontrol/message/FactoryConfigMsg;", "name", "getLanguage", "getLinuxTime", "Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg;", "getLinuxVersion", "getMealSpeed", "getModuleVersion", "Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg;", "getNavigationType", "Lcom/ubtechinc/coreservice/robotcontrolsdk/EnumCons$NavigationType;", "getPlacidlyMode", "getPlacidlySpeed", "getProperty", "key", "defaultVal", "getPushMode", "getReversalSpeed", "getTraySize", "init", "listenerTitles", RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "powerOff", RobotConst.EMPTY_STR, "delay", "reboot", "rebootChassis", "removeSoftPowerListener", "removeTask", DBConst.COLUMN.TASK, "resetChassis", "Lcom/ubtechinc/coreservice/robotcontrol/message/ResetChassisMsg;", "setAbyssDetection", "switch", "setBatteryType", "batteryType", "setCruiseReversalSpeed", Property.SPEED_MEAL, "setCruiseSpeed", "setFactoryConfig", "value", "setLanguage", "setLinuxTime", "time", RobotConst.EMPTY_STR, "zone", "setMealsSpeed", "setNavigationType", "type", "setPlacidlyMode", "mode", "setPlacidlySpeed", "setProperty", "setPushMode", "setReversalSpeed", "setTraySize", "isNormal", RobotConst.EMPTY_STR, "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PropertyService implements IPropertyService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "PropertyService";

    /* JADX INFO: renamed from: roboMsgListener$delegate, reason: from kotlin metadata */
    private final Lazy roboMsgListener;

    /* JADX INFO: renamed from: softPowerListeners$delegate, reason: from kotlin metadata */
    private final Lazy softPowerListeners;

    /* JADX INFO: renamed from: tasks$delegate, reason: from kotlin metadata */
    private final Lazy tasks;

    public /* synthetic */ PropertyService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PropertyService() {
        this.tasks = LazyKt.lazy(new Function0<ConcurrentHashMap<String, AsyncTask<?, ?>>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$tasks$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<String, AsyncTask<?, ?>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.softPowerListeners = LazyKt.lazy(new Function0<SyncListWrapper<SoftPowerListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$softPowerListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<SoftPowerListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.roboMsgListener = LazyKt.lazy(new Function0<PropertyService$roboMsgListener$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$roboMsgListener$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$roboMsgListener$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final PropertyService propertyService = this.this$0;
                return new RobotMsgListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$roboMsgListener$2.1
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:114:0x02a7  */
                    @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotMsgListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void onReceiveMsg(int r10, java.lang.String r11, int r12, java.lang.String r13, java.lang.String r14, java.lang.Object r15) {
                        /*
                            Method dump skipped, instruction units count: 920
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$roboMsgListener$2.AnonymousClass1.onReceiveMsg(int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.Object):void");
                    }
                };
            }
        });
        init();
    }

    public final ConcurrentHashMap<String, AsyncTask<?, ?>> getTasks() {
        return (ConcurrentHashMap) this.tasks.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SyncListWrapper<SoftPowerListener> getSoftPowerListeners() {
        return (SyncListWrapper) this.softPowerListeners.getValue();
    }

    public final RobotMsgListener getRoboMsgListener() {
        return (RobotMsgListener) this.roboMsgListener.getValue();
    }

    public final String[] listenerTitles() {
        return new String[]{Property.MSG_GET_PROPERTY_RES, Property.MSG_SET_PROPERTY_RES, Property.RESPONSE_CHASSIS_REBOOT, Property.RESPONSE_CHASSIS_POWER_OFF, Property.RESPONSE_GET_MODULE_VERSION, Property.TCP_RESPONSE_SET_TIME, Property.RESPONSE_RESET_CHASSIS, Property.TCP_RESPONSE_GET_TIME, Chassis.MSG_NOTIFY_POWER_OFF, Battery.RESPONSE_BATTERY_TYPE, FactoryConfig.RESPONSE_FACTORY_CONFIG};
    }

    public final void init() {
        String[] titles = listenerTitles();
        for (String str : titles) {
            RobotControlManager.INSTANCE.get().addListener(str, getRoboMsgListener());
        }
    }

    public final void removeTask(AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Iterator<Map.Entry<String, AsyncTask<?, ?>>> it = getTasks().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, AsyncTask<?, ?>> next = it.next();
            if (next == null) {
                it.remove();
            } else if (Intrinsics.areEqual(next.getValue(), task)) {
                it.remove();
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getProperty(final String key, final String defaultVal) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getProperty$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Property.MSG_GET_PROPERTY, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new PropertyMsg(key, defaultVal), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setProperty(final String key, final String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$setProperty$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOriginRequestParam(key);
                RobotControlManager.INSTANCE.get().sendMsg(Property.MSG_SET_PROPERTY, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new PropertyMsg(key, value), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getLinuxVersion() {
        return getProperty(Property.KEY_LINUX_VERSION, RobotConst.EMPTY_STR);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> reboot(final int delay) {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$reboot$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("reset_time", delay);
                RobotControlManager.INSTANCE.get().sendMsg(Property.REQUEST_CHASSIS_REBOOT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> powerOff(final int delay) {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$powerOff$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("power_off_time", delay);
                RobotControlManager.INSTANCE.get().sendMsg(Property.REQUEST_CHASSIS_POWER_OFF, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getPushMode() {
        return getProperty(Property.KEY_PUSH_MODE, DebugKt.DEBUG_PROPERTY_VALUE_OFF);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setPushMode(String value) {
        return setProperty(Property.KEY_PUSH_MODE, value == null ? DebugKt.DEBUG_PROPERTY_VALUE_OFF : value);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getLanguage() {
        return getProperty(Property.KEY_LANGUAGE, Property.LANG_ZH);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setLanguage(String value) {
        boolean zAreEqual = Intrinsics.areEqual(value, Locale.CHINESE.getLanguage());
        String str = Property.LANG_ZH;
        if (!zAreEqual) {
            if (Intrinsics.areEqual(value, Locale.ENGLISH.getLanguage())) {
                str = Property.LANG_EN;
            } else if (Intrinsics.areEqual(value, Locale.KOREAN.getLanguage())) {
                str = Property.LANG_KO;
            } else if (Intrinsics.areEqual(value, Locale.JAPANESE.getLanguage())) {
                str = Property.LANG_JA;
            } else if (value != null) {
                str = value;
            }
        }
        String newVal = str;
        return setProperty(Property.KEY_LANGUAGE, newVal);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<ModuleVersionMsg, CodeException> getModuleVersion() {
        return new AsyncTask<ModuleVersionMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getModuleVersion$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Property.REQUEST_GET_MODULE_VERSION, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<ResetChassisMsg, CodeException> resetChassis() {
        return new AsyncTask<ResetChassisMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$resetChassis$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("key", "core_config");
                json.put("value", "1");
                RobotControlManager.INSTANCE.get().sendMsg(Property.REQUEST_RESET_CHASSIS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> rebootChassis() {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$rebootChassis$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("key", "core_config");
                json.put("value", "1");
                RobotControlManager.INSTANCE.get().sendMsg(Property.REQUEST_REBOOT_CHASSIS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
                resolve(0);
                this.this$0.getTasks().remove(sessionId);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setLinuxTime(long time, final String zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        LogUtils.d(TAG, "设置时间：" + time + " ,时区： " + zone);
        final String date = Timestamp.INSTANCE.transToString(time);
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$setLinuxTime$asyncTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Property.TCP_REQUEST_SET_TIME, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new SetLinuxTime(date, zone), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<LinuxTimeMsg, CodeException> getLinuxTime() {
        LogUtils.d(TAG, "getLinuxTime()");
        return new AsyncTask<LinuxTimeMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getLinuxTime$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Property.TCP_REQUEST_GET_TIME, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public void addSoftPowerListener(SoftPowerListener softPowerListener) {
        Intrinsics.checkNotNullParameter(softPowerListener, "softPowerListener");
        getSoftPowerListeners().add(softPowerListener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public void removeSoftPowerListener(SoftPowerListener softPowerListener) {
        Intrinsics.checkNotNullParameter(softPowerListener, "softPowerListener");
        getSoftPowerListeners().remove(softPowerListener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setMealsSpeed(String speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        return setProperty(Property.SPEED_MEAL, speed);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setReversalSpeed(String speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        return setProperty(Property.SPEED_REVERSAL, speed);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setPlacidlyMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return setProperty(Property.MODE_PLACIDLY, mode);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setPlacidlySpeed(String speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        return setProperty(Property.SPEED_PLACIDLY, speed);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setCruiseSpeed(String speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        return setProperty(Property.SPEED_CRUISE, speed);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setCruiseReversalSpeed(String speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        return setProperty(Property.CRUISE_REVERSAL, speed);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getMealSpeed() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.SPEED_MEAL, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getReversalSpeed() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.SPEED_REVERSAL, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getPlacidlySpeed() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.SPEED_PLACIDLY, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getPlacidlyMode() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.MODE_PLACIDLY, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getCruiseSpeed() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.SPEED_CRUISE, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getCruiseReversalSpeed() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.CRUISE_REVERSAL, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<BatteryTypeMsg, CodeException> getBatteryType() {
        LogUtils.d(TAG, "getBatteryType()");
        return new AsyncTask<BatteryTypeMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getBatteryType$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Battery.REQUEST_GET_BATTERY_TYPE, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<BatteryTypeMsg, CodeException> setBatteryType(final String batteryType) {
        Intrinsics.checkNotNullParameter(batteryType, "batteryType");
        LogUtils.d(TAG, "setBatteryType(): " + batteryType);
        return new AsyncTask<BatteryTypeMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$setBatteryType$asyncTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("battery_type", batteryType);
                RobotControlManager.INSTANCE.get().sendMsg(Battery.REQUEST_SET_BATTERY_TYPE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<String, CodeException> getAbyssDetection() {
        return IPropertyService.DefaultImpls.getProperty$default(this, Property.ABYSS_DETECTION, null, 2, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setAbyssDetection(String str) {
        Intrinsics.checkNotNullParameter(str, "switch");
        return setProperty(Property.ABYSS_DETECTION, str);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<FactoryConfigMsg, CodeException> setTraySize(boolean isNormal) {
        return setFactoryConfig("carbot_footprint_model", isNormal ? "SMALL" : "BIG");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<FactoryConfigMsg, CodeException> getTraySize() {
        return getFactoryConfig("carbot_footprint_model");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<BatteryTypeMsg, CodeException> clearCalibrate() {
        LogUtils.d(TAG, "clearCalibrate()");
        return new AsyncTask<BatteryTypeMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$clearCalibrate$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("battery_type", "clear_calibrate");
                RobotControlManager.INSTANCE.get().sendMsg(Battery.REQUEST_SET_BATTERY_TYPE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<Integer, CodeException> setNavigationType(EnumCons.NavigationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return setProperty(Navigation.MSG_NAVIGATION_TYPE, type.getValue());
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<EnumCons.NavigationType, CodeException> getNavigationType() {
        return new AsyncTask<EnumCons.NavigationType, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getNavigationType$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Property.MSG_GET_PROPERTY, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new PropertyMsg(Navigation.MSG_NAVIGATION_TYPE, RobotConst.EMPTY_STR), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<FactoryConfigMsg, CodeException> setFactoryConfig(final String name, final String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        LogUtils.d(TAG, "setFactoryConfig(), name: " + name + ", value: " + value);
        return new AsyncTask<FactoryConfigMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$setFactoryConfig$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("mode", "set");
                json.put("name", name);
                json.put("value", value);
                RobotControlManager.INSTANCE.get().sendMsg(FactoryConfig.REQUEST_FACTORY_CONFIG, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IPropertyService
    public AsyncTask<FactoryConfigMsg, CodeException> getFactoryConfig(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LogUtils.d(TAG, "getFactoryConfig(), name: " + name);
        return new AsyncTask<FactoryConfigMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService$getFactoryConfig$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("mode", "get");
                json.put("name", name);
                RobotControlManager.INSTANCE.get().sendMsg(FactoryConfig.RESPONSE_FACTORY_CONFIG, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    /* JADX INFO: compiled from: PropertyService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/property/PropertyService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IPropertyService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IPropertyService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: PropertyService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/property/PropertyService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/property/PropertyService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/property/PropertyService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final PropertyService instance = new PropertyService(null);

        private INSTANCE() {
        }

        public final PropertyService getInstance() {
            return instance;
        }
    }
}
