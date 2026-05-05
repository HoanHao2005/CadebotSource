package com.ubtechinc.coreservice.headerpowersdk;

import android.content.Context;
import com.ubtechinc.coreservice.headerpower.bean.BoxDoorEntity;
import com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity;
import com.ubtechinc.coreservice.headerpower.bean.DevicesStateEntity;
import com.ubtechinc.coreservice.headerpower.bean.StateEntity;
import com.ubtechinc.coreservice.headerpower.bean.VersionEntity;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtrobot.async.AsyncTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: IHeaderPowerControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0018H&J$\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H&JT\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H&J4\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(H&J\u001c\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u001b\u001a\u00020\u0004H&J4\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H&J\u001c\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010/\u001a\u00020\u001aH&J\u001c\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010/\u001a\u00020\u001aH&J\u0010\u00101\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H&J\u001c\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u00103\u001a\u000204H&J4\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H&J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u00107\u001a\u00020(H&J4\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH&J\u0010\u00109\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0018H&J$\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H&J`\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a2\b\b\u0002\u0010C\u001a\u00020\u001a2\b\b\u0002\u0010D\u001a\u00020\u001aH&J$\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010F\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001aH&J$\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u001aH&J,\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010H\u001a\u00020I2\u0006\u0010L\u001a\u00020I2\u0006\u0010J\u001a\u00020\u001aH&¨\u0006M"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/IHeaderPowerControl;", RobotConst.EMPTY_STR, "getAdvertScreenSwitch", "Lcom/ubtrobot/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerThrowable;", "onDestroy", RobotConst.EMPTY_STR, "context", "Landroid/content/Context;", "queryBoxDoorState", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "queryObjectInBoxStatus", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "queryPowerAndDeviceState", "Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "queryState", "Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "queryVersion", "Lcom/ubtechinc/coreservice/headerpower/bean/VersionEntity;", "removeHeaderSensorStatusListener", "listener", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/HeaderSensorStatusListener;", "removeObjectInBoxStatusListener", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/ObjectInBoxStatusListener;", "setAdvertScreenSwitch", RobotConst.EMPTY_STR, "open", "save", "setBoxDoorState", "left_top_start", "left_top_open", "right_top_start", "right_top_open", "left_bottom_start", "left_bottom_open", "right_bottom_start", "right_bottom_open", "setDetectStatus", "left_top", RobotConst.EMPTY_STR, "right_top", "left_bottom", "right_bottom", "setHeaderIRLamp", "setHeaderLighting", "setHeaderOff", "second", "setHeaderReset", "setHeaderSensorStatusListener", "setHeaderTime", "timeStamp", RobotConst.EMPTY_STR, "setHeaderUVLamp", "setIRLampPower", "power", "setObjectCheckThresholdValue", "setObjectInBoxStatusListener", "setPowerAndDeviceState", "deviceId", "setRGBLampEffect", "mode", "r", "g", "b", "frequency", "times", FieldConst.PRIORITY, "expend", "setRGBLampPreset", "deviceType", "upgradeInfo", "filePath", RobotConst.EMPTY_STR, "upgradeMode", "upgradeInfoHttp", "fileUrl", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IHeaderPowerControl {
    AsyncTask<Boolean, HeaderPowerThrowable> getAdvertScreenSwitch();

    void onDestroy(Context context);

    AsyncTask<BoxDoorEntity, HeaderPowerThrowable> queryBoxDoorState();

    AsyncTask<BoxObjectStatusEntity, HeaderPowerThrowable> queryObjectInBoxStatus();

    AsyncTask<DevicesStateEntity, HeaderPowerThrowable> queryPowerAndDeviceState();

    AsyncTask<StateEntity, HeaderPowerThrowable> queryState();

    AsyncTask<VersionEntity, HeaderPowerThrowable> queryVersion();

    void removeHeaderSensorStatusListener(HeaderSensorStatusListener listener);

    void removeObjectInBoxStatusListener(ObjectInBoxStatusListener listener);

    AsyncTask<Integer, HeaderPowerThrowable> setAdvertScreenSwitch(boolean open, boolean save);

    AsyncTask<Integer, HeaderPowerThrowable> setBoxDoorState(boolean left_top_start, boolean left_top_open, boolean right_top_start, boolean right_top_open, boolean left_bottom_start, boolean left_bottom_open, boolean right_bottom_start, boolean right_bottom_open);

    AsyncTask<Integer, HeaderPowerThrowable> setDetectStatus(byte left_top, byte right_top, byte left_bottom, byte right_bottom);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderIRLamp(boolean open);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderLighting(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderOff(int second);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderReset(int second);

    void setHeaderSensorStatusListener(HeaderSensorStatusListener listener);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderTime(long timeStamp);

    AsyncTask<Integer, HeaderPowerThrowable> setHeaderUVLamp(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open);

    AsyncTask<Integer, HeaderPowerThrowable> setIRLampPower(byte power);

    AsyncTask<Integer, HeaderPowerThrowable> setObjectCheckThresholdValue(int left_top, int right_top, int left_bottom, int right_bottom);

    void setObjectInBoxStatusListener(ObjectInBoxStatusListener listener);

    AsyncTask<Integer, HeaderPowerThrowable> setPowerAndDeviceState(int deviceId, boolean open);

    AsyncTask<Integer, HeaderPowerThrowable> setRGBLampEffect(int deviceId, int mode, int r, int g, int b, int frequency, int times, int priority, int expend);

    AsyncTask<Integer, HeaderPowerThrowable> setRGBLampPreset(int deviceType, int mode);

    AsyncTask<Integer, HeaderPowerThrowable> upgradeInfo(String filePath, int upgradeMode);

    AsyncTask<Integer, HeaderPowerThrowable> upgradeInfoHttp(String filePath, String fileUrl, int upgradeMode);

    /* JADX INFO: compiled from: IHeaderPowerControl.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncTask setRGBLampEffect$default(IHeaderPowerControl iHeaderPowerControl, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
            int i11;
            int i12;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRGBLampEffect");
            }
            if ((i10 & 128) == 0) {
                i11 = i8;
            } else {
                i11 = 0;
            }
            if ((i10 & 256) == 0) {
                i12 = i9;
            } else {
                i12 = 0;
            }
            return iHeaderPowerControl.setRGBLampEffect(i, i2, i3, i4, i5, i6, i7, i11, i12);
        }
    }
}
