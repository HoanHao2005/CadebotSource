package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryMsg;
import com.ubtechinc.coreservice.robotcontrol.message.ClearMotorErrorMsg;
import com.ubtechinc.coreservice.robotcontrol.message.Diagnosis;
import com.ubtechinc.coreservice.robotcontrol.message.DiagnosisInfoListMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IBatteryListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IMotorListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IWarmInfoListener;
import com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisProgress;
import com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.RepairProgress;
import com.ubtechinc.delivery.common.exception.CodeException;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDiagnosisService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0016\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\fH&J\b\u0010\u000f\u001a\u00020\u0003H&J0\u0010\u0010\u001a\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&J\u0016\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000e0\fH&J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&J\u001e\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J$\u0010\"\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\u00112\u0006\u0010%\u001a\u00020\u0017H&¨\u0006&"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IDiagnosisService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateService;", "addBatteryListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IBatteryListener;", "addMotorListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IMotorListener;", "addWarmListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IWarmInfoListener;", "clearBatteryListener", "clearMotorError", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/ClearMotorErrorMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "clearWarmListener", "diagnosis", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/Diagnosis;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/DiagnosisProgress;", "ids", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "getBatteryInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryMsg;", "getBatteryMsg", "getDiagnosisInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/DiagnosisInfoListMsg;", "key", RobotConst.EMPTY_STR, "removeBatteryListener", "removeMotorListener", "removeWarmListener", "repair", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/diagnosis/RepairProgress;", "id", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IDiagnosisService extends IRobotStateService {
    void addBatteryListener(IBatteryListener listener);

    void addMotorListener(IMotorListener listener);

    void addWarmListener(IWarmInfoListener listener);

    void clearBatteryListener();

    AsyncTask<ClearMotorErrorMsg, CodeException> clearMotorError();

    void clearWarmListener();

    ProgressiveAsyncTask<List<Diagnosis>, CodeException, DiagnosisProgress> diagnosis(Collection<String> ids);

    AsyncTask<BatteryMsg, CodeException> getBatteryInfo();

    BatteryMsg getBatteryMsg();

    AsyncTask<DiagnosisInfoListMsg, CodeException> getDiagnosisInfo(int key);

    void removeBatteryListener(IBatteryListener listener);

    void removeMotorListener(IMotorListener listener);

    void removeWarmListener(IWarmInfoListener listener);

    ProgressiveAsyncTask<Object, CodeException, RepairProgress> repair(String id);
}
