package com.ubtechinc.coreservice.robotcontrolsdk.service.lamp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.Lamp;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BaseResultMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LampRgbMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LampRgbPresetMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILampService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LampService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\"#B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0002\u0010\u0007JP\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016JT\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0016¨\u0006$"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ILampService;", "()V", "listenerTitles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onReceiveSuccessMsg", RobotConst.EMPTY_STR, "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "setLampEffects", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "type", "setLampPreset", "device_type", "preset_mode", "setLampRGB", "mode", "red", "green", "blue", "frequency", TypedValues.TransitionType.S_DURATION, FieldConst.PRIORITY, "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LampService extends BaseRobotControl implements ILampService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "LampService>>> ";

    public /* synthetic */ LampService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LampService() {
    }

    /* JADX INFO: compiled from: LampService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LampService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: LampService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lamp/LampService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final LampService instance = new LampService(null);

        private INSTANCE() {
        }

        public final LampService getInstance() {
            return instance;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        int code;
        Intrinsics.checkNotNullParameter(title, "title");
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onReceiveSuccessMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
        }
        if (Intrinsics.areEqual(title, Lamp.MSG_SET_RGB_PRESET_RESPONSE)) {
            if (task != null) {
                BaseResultMsg result = (BaseResultMsg) JsonDecoder.INSTANCE.decode(msg, BaseResultMsg.class);
                code = result != null ? result.getCode() : 1;
                if (MapUtils.INSTANCE.isResponseSuccess(responseCode) || MapUtils.INSTANCE.isResponseSuccess(code)) {
                    task.resolve(Integer.valueOf(code));
                } else {
                    task.reject(new CodeException(code, errMsg));
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(title, Lamp.MSG_SET_RGB_RESPONSE) && task != null) {
            BaseResultMsg result2 = (BaseResultMsg) JsonDecoder.INSTANCE.decode(msg, BaseResultMsg.class);
            code = result2 != null ? result2.getCode() : 1;
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode) || MapUtils.INSTANCE.isResponseSuccess(code)) {
                task.resolve(Integer.valueOf(code));
            } else {
                task.reject(new CodeException(code, errMsg));
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{Lamp.MSG_SET_RGB_PRESET_RESPONSE, Lamp.MSG_SET_RGB_RESPONSE};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILampService
    public AsyncTask<Integer, CodeException> setLampEffects(int type) {
        if (type == 12) {
            return setLampRGB(0, 3, 32, 223, 220, 6, 1, 0);
        }
        return setLampPreset(0, type);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILampService
    public AsyncTask<Integer, CodeException> setLampPreset(final int device_type, final int preset_mode) {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lamp.LampService$setLampPreset$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lamp.MSG_SET_RGB_PRESET_REQUEST, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new LampRgbPresetMsg(device_type, preset_mode), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILampService
    public AsyncTask<Integer, CodeException> setLampRGB(final int device_type, final int mode, final int red, final int green, final int blue, final int frequency, final int duration, final int priority) {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lamp.LampService$setLampRGB$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lamp.MSG_SET_RGB_REQUEST, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new LampRgbMsg(device_type, mode, red, green, blue, frequency, duration, priority), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }
}
