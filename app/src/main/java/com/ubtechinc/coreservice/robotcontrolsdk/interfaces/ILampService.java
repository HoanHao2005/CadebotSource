package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ILampService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0004H&J$\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H&JT\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H&¨\u0006\u0012"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ILampService;", RobotConst.EMPTY_STR, "setLampEffects", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/delivery/common/exception/CodeException;", "type", "setLampPreset", "device_type", "preset_mode", "setLampRGB", "mode", "red", "green", "blue", "frequency", TypedValues.TransitionType.S_DURATION, FieldConst.PRIORITY, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ILampService {
    AsyncTask<Integer, CodeException> setLampEffects(int type);

    AsyncTask<Integer, CodeException> setLampPreset(int device_type, int preset_mode);

    AsyncTask<Integer, CodeException> setLampRGB(int device_type, int mode, int red, int green, int blue, int frequency, int duration, int priority);
}
