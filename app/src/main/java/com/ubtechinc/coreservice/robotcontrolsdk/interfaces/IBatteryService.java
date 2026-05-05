package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryCalibrationListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IBatteryService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH&J\n\u0010\f\u001a\u0004\u0018\u00010\nH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0010\u001a\u00020\u000eH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&¨\u0006\u0013"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IBatteryService;", RobotConst.EMPTY_STR, "addBatteryListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/BatteryStateListener;", "addCalibrationListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/BatteryCalibrationListener;", "getBatteryInfo", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getBatteryInfoCached", "isChargeDock", RobotConst.EMPTY_STR, "isChargeLine", "isCharging", "removeBatteryListener", "removeCalibrationListener", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IBatteryService {
    void addBatteryListener(BatteryStateListener listener);

    void addCalibrationListener(BatteryCalibrationListener listener);

    AsyncTask<BatteryNotifyMsg, CodeException> getBatteryInfo();

    BatteryNotifyMsg getBatteryInfoCached();

    boolean isChargeDock();

    boolean isChargeLine();

    boolean isCharging();

    void removeBatteryListener(BatteryStateListener listener);

    void removeCalibrationListener(BatteryCalibrationListener listener);
}
