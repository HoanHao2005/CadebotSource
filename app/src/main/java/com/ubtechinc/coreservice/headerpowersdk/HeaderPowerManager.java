package com.ubtechinc.coreservice.headerpowersdk;

import android.content.Context;
import com.ubtechinc.coreservice.headerpower.bean.BoxDoorEntity;
import com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity;
import com.ubtechinc.coreservice.headerpower.bean.DevicesStateEntity;
import com.ubtechinc.coreservice.headerpower.bean.StateEntity;
import com.ubtechinc.coreservice.headerpower.bean.VersionEntity;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener;
import com.ubtechinc.coreservice.headerpowersdk.utils.VersionUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtrobot.async.AsyncTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderPowerManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0002YZB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001cH\u0016J$\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016JT\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J4\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0016J\u001c\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J4\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H\u0016J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u00107\u001a\u00020\u001eH\u0016J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u00107\u001a\u00020\u001eH\u0016J\u0010\u00109\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010;\u001a\u00020<H\u0016J4\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010#\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J\u001c\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010?\u001a\u00020,H\u0016J\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010A\u001a\u00020\u001eJ4\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH\u0016J\u0010\u0010C\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001cH\u0016J$\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\\\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001eH\u0016J$\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001eH\u0016J\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u0006J\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u0006J$\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u001eH\u0016J,\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010T\u001a\u00020U2\u0006\u0010X\u001a\u00020U2\u0006\u0010V\u001a\u00020\u001eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager;", "Lcom/ubtechinc/coreservice/headerpowersdk/IHeaderPowerControl;", "()V", "headerPowerController", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerController;", "getAdvertScreenSwitch", "Lcom/ubtrobot/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerThrowable;", "initManager", RobotConst.EMPTY_STR, "context", "Landroid/content/Context;", "onDestroy", "queryBoxDoorState", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "queryObjectInBoxStatus", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "queryPowerAndDeviceState", "Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "queryState", "Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "queryVersion", "Lcom/ubtechinc/coreservice/headerpower/bean/VersionEntity;", "removeHeaderSensorStatusListener", "listener", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/HeaderSensorStatusListener;", "removeObjectInBoxStatusListener", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/ObjectInBoxStatusListener;", "setAdvertScreenSwitch", RobotConst.EMPTY_STR, "open", "save", "setBoxDoorState", "left_top_start", "left_top_open", "right_top_start", "right_top_open", "left_bottom_start", "left_bottom_open", "right_bottom_start", "right_bottom_open", "setDetectStatus", "left_top", RobotConst.EMPTY_STR, "right_top", "left_bottom", "right_bottom", "setHeaderIRLamp", "setHeaderLighting", "first_level", "second_level", "third_level", "fourth_level", "setHeaderOff", "second", "setHeaderReset", "setHeaderSensorStatusListener", "setHeaderTime", "timeStamp", RobotConst.EMPTY_STR, "setHeaderUVLamp", "setIRLampPower", "power", "setLampEffects", "type", "setObjectCheckThresholdValue", "setObjectInBoxStatusListener", "setPowerAndDeviceState", "deviceId", "setRGBLampEffect", "deviceType", "mode", "r", "g", "b", "frequency", "times", FieldConst.PRIORITY, "expend", "setRGBLampPreset", "startDetect", "stopDetect", "upgradeInfo", "filePath", RobotConst.EMPTY_STR, "upgradeMode", "upgradeInfoHttp", "fileUrl", "Companion", "InstanceHolder", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerManager implements IHeaderPowerControl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int LIGHTING_EFFECT_BLUE_ALWAYS = 0;
    public static final int LIGHTING_EFFECT_BLUE_BREATH = 1;
    public static final int LIGHTING_EFFECT_BLUE_FLASH = 2;
    public static final int LIGHTING_EFFECT_BLUE_MARQUEE_CYCLE = 3;
    public static final int LIGHTING_EFFECT_BLUE_MARQUEE_ONE_TIME = 15;
    public static final int LIGHTING_EFFECT_GREEN_ALWAYS = 5;
    public static final int LIGHTING_EFFECT_GREEN_BREATH = 4;
    public static final int LIGHTING_EFFECT_NONE = 11;
    public static final int LIGHTING_EFFECT_PINK_ALWAYS = 12;
    public static final int LIGHTING_EFFECT_PINK_BREATH = 13;
    public static final int LIGHTING_EFFECT_PINK_FLASH = 14;
    public static final int LIGHTING_EFFECT_RED_ALWAYS = 7;
    public static final int LIGHTING_EFFECT_RED_BREATH = 8;
    public static final int LIGHTING_EFFECT_RED_FLASH = 6;
    public static final int LIGHTING_EFFECT_SMALL_BLUE_BREATH = 10;
    public static final int LIGHTING_EFFECT_SMALL_YELLOW_BREATH = 9;
    private HeaderPowerController headerPowerController;

    public HeaderPowerManager() {
        VersionUtils.INSTANCE.printVersion();
    }

    /* JADX INFO: compiled from: HeaderPowerManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager$Companion;", RobotConst.EMPTY_STR, "()V", "LIGHTING_EFFECT_BLUE_ALWAYS", RobotConst.EMPTY_STR, "LIGHTING_EFFECT_BLUE_BREATH", "LIGHTING_EFFECT_BLUE_FLASH", "LIGHTING_EFFECT_BLUE_MARQUEE_CYCLE", "LIGHTING_EFFECT_BLUE_MARQUEE_ONE_TIME", "LIGHTING_EFFECT_GREEN_ALWAYS", "LIGHTING_EFFECT_GREEN_BREATH", "LIGHTING_EFFECT_NONE", "LIGHTING_EFFECT_PINK_ALWAYS", "LIGHTING_EFFECT_PINK_BREATH", "LIGHTING_EFFECT_PINK_FLASH", "LIGHTING_EFFECT_RED_ALWAYS", "LIGHTING_EFFECT_RED_BREATH", "LIGHTING_EFFECT_RED_FLASH", "LIGHTING_EFFECT_SMALL_BLUE_BREATH", "LIGHTING_EFFECT_SMALL_YELLOW_BREATH", "get", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager;", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HeaderPowerManager get() {
            return InstanceHolder.INSTANCE.getINSTANCE();
        }
    }

    /* JADX INFO: compiled from: HeaderPowerManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u0004¢\u0006\n\n\u0002\b\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager$InstanceHolder;", RobotConst.EMPTY_STR, "()V", "INSTANCE", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager;", "getINSTANCE", "()Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerManager;", "INSTANCE$1", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class InstanceHolder {
        public static final InstanceHolder INSTANCE = new InstanceHolder();

        /* JADX INFO: renamed from: INSTANCE$1, reason: from kotlin metadata */
        private static final HeaderPowerManager INSTANCE = new HeaderPowerManager();

        private InstanceHolder() {
        }

        public final HeaderPowerManager getINSTANCE() {
            return INSTANCE;
        }
    }

    public final void initManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HeaderPowerController headerPowerController = new HeaderPowerController();
        this.headerPowerController = headerPowerController;
        headerPowerController.bind(context);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderTime(long timeStamp) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderTime(timeStamp);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderReset(int second) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderReset(second);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderOff(int second) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderOff(second);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setBoxDoorState(boolean left_top_start, boolean left_top_open, boolean right_top_start, boolean right_top_open, boolean left_bottom_start, boolean left_bottom_open, boolean right_bottom_start, boolean right_bottom_open) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setBoxDoorState(left_top_start, left_top_open, right_top_start, right_top_open, left_bottom_start, left_bottom_open, right_bottom_start, right_bottom_open);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<BoxDoorEntity, HeaderPowerThrowable> queryBoxDoorState() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.queryBoxDoorState();
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setObjectCheckThresholdValue(int left_top, int right_top, int left_bottom, int right_bottom) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setObjectCheckThresholdValue(left_top, right_top, left_bottom, right_bottom);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<DevicesStateEntity, HeaderPowerThrowable> queryPowerAndDeviceState() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.queryPowerAndDeviceState();
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setPowerAndDeviceState(int deviceId, boolean open) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setPowerAndDeviceState(deviceId, open);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setRGBLampPreset(int deviceType, int mode) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setRGBLampPreset(deviceType, mode);
    }

    public final AsyncTask<Integer, HeaderPowerThrowable> setLampEffects(int type) {
        if (type == 15) {
            return setRGBLampEffect(1, 3, 32, 223, 220, 400, 1, 0, 0);
        }
        return setRGBLampPreset(1, type);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setRGBLampEffect(int deviceType, int mode, int r, int g, int b, int frequency, int times, int priority, int expend) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setRGBLampEffect(deviceType, mode, r, g, b, frequency, times, priority, expend);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderLighting(boolean first_level, boolean second_level, boolean third_level, boolean fourth_level) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderLighting(first_level, second_level, third_level, fourth_level);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderUVLamp(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderUVLamp(left_top_open, right_top_open, left_bottom_open, right_bottom_open);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderIRLamp(boolean open) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setHeaderIRLamp(open);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setIRLampPower(byte power) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setIRLampPower(power);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<StateEntity, HeaderPowerThrowable> queryState() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.queryState();
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<BoxObjectStatusEntity, HeaderPowerThrowable> queryObjectInBoxStatus() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.queryObjectInBoxStatus();
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<VersionEntity, HeaderPowerThrowable> queryVersion() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.queryVersion();
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> upgradeInfo(String filePath, int upgradeMode) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.upgradeInfo(filePath, upgradeMode);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> upgradeInfoHttp(String filePath, String fileUrl, int upgradeMode) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.upgradeInfoHttp(filePath, fileUrl, upgradeMode);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void setObjectInBoxStatusListener(ObjectInBoxStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        headerPowerController.setObjectInBoxStatusListener(listener);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void setHeaderSensorStatusListener(HeaderSensorStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        headerPowerController.setHeaderSensorStatusListener(listener);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void removeObjectInBoxStatusListener(ObjectInBoxStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        headerPowerController.removeObjectInBoxStatusListener(listener);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void removeHeaderSensorStatusListener(HeaderSensorStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        headerPowerController.removeHeaderSensorStatusListener(listener);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void onDestroy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        headerPowerController.onDestroy(context);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setDetectStatus(byte left_top, byte right_top, byte left_bottom, byte right_bottom) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setDetectStatus(left_top, right_top, left_bottom, right_bottom);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setAdvertScreenSwitch(boolean open, boolean save) {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.setAdvertScreenSwitch(open, save);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Boolean, HeaderPowerThrowable> getAdvertScreenSwitch() {
        HeaderPowerController headerPowerController = this.headerPowerController;
        if (headerPowerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPowerController");
            headerPowerController = null;
        }
        return headerPowerController.getAdvertScreenSwitch();
    }

    public final AsyncTask<Integer, HeaderPowerThrowable> startDetect() {
        return setDetectStatus((byte) 1, (byte) 1, (byte) 1, (byte) 1);
    }

    public final AsyncTask<Integer, HeaderPowerThrowable> stopDetect() {
        return setDetectStatus((byte) 0, (byte) 0, (byte) 0, (byte) 0);
    }
}
