package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.Property;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryTypeMsg;
import com.ubtechinc.coreservice.robotcontrol.message.FactoryConfigMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LinuxTimeMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ModuleVersionMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ResetChassisMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.EnumCons;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.SoftPowerListener;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IPropertyService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0016\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0007H&J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J*\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u001e\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000bH&J\u0016\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0016\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u0007H&J\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010%\u001a\u00020$H&J\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010%\u001a\u00020$H&J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u0007H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010)\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0\u0007H&J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010,\u001a\u00020\u000bH&J\u001c\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010.\u001a\u00020\u000bH&J\u001c\u0010/\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00100\u001a\u00020\u000bH&J\u001c\u00101\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00100\u001a\u00020\u000bH&J$\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH&J \u00104\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000bH&J$\u00105\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000bH&J\u001c\u00109\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00100\u001a\u00020\u000bH&J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010;\u001a\u00020\u001aH&J\u001c\u0010<\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010=\u001a\u00020\u000bH&J\u001c\u0010>\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00100\u001a\u00020\u000bH&J(\u0010?\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u001e\u001a\u00020\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000bH&J \u0010@\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010A\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00072\u0006\u00100\u001a\u00020\u000bH&J\u001c\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010C\u001a\u00020DH&¨\u0006E"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IPropertyService;", RobotConst.EMPTY_STR, "addSoftPowerListener", RobotConst.EMPTY_STR, "softPowerListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/SoftPowerListener;", "clearCalibrate", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryTypeMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getAbyssDetection", RobotConst.EMPTY_STR, "getBatteryType", "getCruiseReversalSpeed", "getCruiseSpeed", "getFactoryConfig", "Lcom/ubtechinc/coreservice/robotcontrol/message/FactoryConfigMsg;", "name", "getLanguage", "getLinuxTime", "Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg;", "getLinuxVersion", "getMealSpeed", "getModuleVersion", "Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg;", "getNavigationType", "Lcom/ubtechinc/coreservice/robotcontrolsdk/EnumCons$NavigationType;", "getPlacidlyMode", "getPlacidlySpeed", "getProperty", "key", "defaultVal", "getPushMode", "getReversalSpeed", "getTraySize", "powerOff", RobotConst.EMPTY_STR, "delay", "reboot", "rebootChassis", "removeSoftPowerListener", "resetChassis", "Lcom/ubtechinc/coreservice/robotcontrol/message/ResetChassisMsg;", "setAbyssDetection", "switch", "setBatteryType", "batteryType", "setCruiseReversalSpeed", Property.SPEED_MEAL, "setCruiseSpeed", "setFactoryConfig", "value", "setLanguage", "setLinuxTime", "time", RobotConst.EMPTY_STR, "zone", "setMealsSpeed", "setNavigationType", "type", "setPlacidlyMode", "mode", "setPlacidlySpeed", "setProperty", "setPushMode", "setReversalSpeed", "setTraySize", "isNormal", RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IPropertyService {
    void addSoftPowerListener(SoftPowerListener softPowerListener);

    AsyncTask<BatteryTypeMsg, CodeException> clearCalibrate();

    AsyncTask<String, CodeException> getAbyssDetection();

    AsyncTask<BatteryTypeMsg, CodeException> getBatteryType();

    AsyncTask<String, CodeException> getCruiseReversalSpeed();

    AsyncTask<String, CodeException> getCruiseSpeed();

    AsyncTask<FactoryConfigMsg, CodeException> getFactoryConfig(String name);

    AsyncTask<String, CodeException> getLanguage();

    AsyncTask<LinuxTimeMsg, CodeException> getLinuxTime();

    AsyncTask<String, CodeException> getLinuxVersion();

    AsyncTask<String, CodeException> getMealSpeed();

    AsyncTask<ModuleVersionMsg, CodeException> getModuleVersion();

    AsyncTask<EnumCons.NavigationType, CodeException> getNavigationType();

    AsyncTask<String, CodeException> getPlacidlyMode();

    AsyncTask<String, CodeException> getPlacidlySpeed();

    AsyncTask<String, CodeException> getProperty(String key, String defaultVal);

    AsyncTask<String, CodeException> getPushMode();

    AsyncTask<String, CodeException> getReversalSpeed();

    AsyncTask<FactoryConfigMsg, CodeException> getTraySize();

    AsyncTask<Integer, CodeException> powerOff(int delay);

    AsyncTask<Integer, CodeException> reboot(int delay);

    AsyncTask<Integer, CodeException> rebootChassis();

    void removeSoftPowerListener(SoftPowerListener softPowerListener);

    AsyncTask<ResetChassisMsg, CodeException> resetChassis();

    AsyncTask<Integer, CodeException> setAbyssDetection(String str);

    AsyncTask<BatteryTypeMsg, CodeException> setBatteryType(String batteryType);

    AsyncTask<Integer, CodeException> setCruiseReversalSpeed(String speed);

    AsyncTask<Integer, CodeException> setCruiseSpeed(String speed);

    AsyncTask<FactoryConfigMsg, CodeException> setFactoryConfig(String name, String value);

    AsyncTask<Integer, CodeException> setLanguage(String value);

    AsyncTask<Integer, CodeException> setLinuxTime(long time, String zone);

    AsyncTask<Integer, CodeException> setMealsSpeed(String speed);

    AsyncTask<Integer, CodeException> setNavigationType(EnumCons.NavigationType type);

    AsyncTask<Integer, CodeException> setPlacidlyMode(String mode);

    AsyncTask<Integer, CodeException> setPlacidlySpeed(String speed);

    AsyncTask<Integer, CodeException> setProperty(String key, String value);

    AsyncTask<Integer, CodeException> setPushMode(String value);

    AsyncTask<Integer, CodeException> setReversalSpeed(String speed);

    AsyncTask<FactoryConfigMsg, CodeException> setTraySize(boolean isNormal);

    /* JADX INFO: compiled from: IPropertyService.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncTask getProperty$default(IPropertyService iPropertyService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProperty");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return iPropertyService.getProperty(str, str2);
        }

        public static /* synthetic */ AsyncTask setProperty$default(IPropertyService iPropertyService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProperty");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return iPropertyService.setProperty(str, str2);
        }

        public static /* synthetic */ AsyncTask setPushMode$default(IPropertyService iPropertyService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPushMode");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return iPropertyService.setPushMode(str);
        }

        public static /* synthetic */ AsyncTask setLanguage$default(IPropertyService iPropertyService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLanguage");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return iPropertyService.setLanguage(str);
        }
    }
}
