package com.ubtechinc.coreservice.robotcontrolsdk.service.voice;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.data.Voice;
import com.ubtechinc.coreservice.robotcontrol.message.BaseResultMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RequestSpeechMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrol.message.SpeechResponseMsg;
import com.ubtechinc.coreservice.robotcontrol.message.VolumeMsg;
import com.ubtechinc.coreservice.robotcontrol.message.VolumeSetMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.db.DBConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002%&B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b0\u0005H\u0016J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0005H\u0016J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\fJP\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\u0010\u0017\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0016J$\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J$\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0016J$\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J0\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010!\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¨\u0006'"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/voice/VoiceService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IVoiceService;", "()V", "getSpeechFiles", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getVolume", "Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeMsg;", "listenerTitles", "()[Ljava/lang/String;", "onReceiveSuccessMsg", RobotConst.EMPTY_STR, "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "saveSpeech", "text", "filePath", "setDayVolume", "value", "setNightVolume", "setVolume", "dayVal", "nightVal", "mode", "speech", "speechFile", "speechText", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VoiceService extends BaseRobotControl implements IVoiceService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ VoiceService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private VoiceService() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        int code;
        String newErrMsg;
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -847427871:
                if (title.equals("response_get_volume") && task != null) {
                    VolumeMsg volumeMsg = (VolumeMsg) JsonDecoder.INSTANCE.decode(msg, VolumeMsg.class);
                    if (volumeMsg == null) {
                        task.reject(new CodeException(responseCode, "volume is null"));
                    } else {
                        task.resolve(volumeMsg);
                    }
                    break;
                }
                break;
            case 635064257:
                if (title.equals(Voice.MSG_SPEECH_RESPONSE) && task != null) {
                    SpeechResponseMsg result = (SpeechResponseMsg) JsonDecoder.INSTANCE.decode(msg, SpeechResponseMsg.class);
                    code = result != null ? result.getErrcode() : 1;
                    if (result == null || (newErrMsg = result.getErrmsg()) == null) {
                        newErrMsg = errMsg;
                    }
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode) || MapUtils.INSTANCE.isResponseSuccess(code)) {
                        task.resolve(Integer.valueOf(code));
                    } else {
                        task.reject(new CodeException(code, newErrMsg));
                    }
                }
                break;
            case 1089377365:
                if (title.equals("response_set_volume") && task != null) {
                    BaseResultMsg result2 = (BaseResultMsg) JsonDecoder.INSTANCE.decode(msg, BaseResultMsg.class);
                    code = result2 != null ? result2.getCode() : 1;
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode) || MapUtils.INSTANCE.isResponseSuccess(code)) {
                        task.resolve(Integer.valueOf(code));
                    } else {
                        task.reject(new CodeException(code, errMsg));
                    }
                }
                break;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{"response_get_volume", "response_set_volume", Voice.MSG_SPEECH_RESPONSE};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<VolumeMsg, CodeException> getVolume() {
        return new AsyncTask<VolumeMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService$getVolume$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_get_volume", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> setVolume(final int dayVal, final int nightVal) {
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService$setVolume$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_set_volume", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new VolumeMsg(nightVal, dayVal), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> setVolume(final String mode, final int value) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService$setVolume$task$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_set_volume", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new VolumeSetMsg(mode, value), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> setNightVolume(int value) {
        return setVolume("night", value);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> setDayVolume(int value) {
        return setVolume("day", value);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> speech(final String mode, final String text, final String filePath) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService$speech$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Voice.MSG_SPEECH, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : new RequestSpeechMsg(mode, text, filePath), (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> speechText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return IVoiceService.DefaultImpls.speech$default(this, Voice.SPEECH_MODE_TXT, text, null, 4, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> speechFile(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return IVoiceService.DefaultImpls.speech$default(this, Voice.SPEECH_MODE_FILE, filePath, null, 4, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<Integer, CodeException> saveSpeech(String text, String filePath) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return speech(Voice.SPEECH_MODE_SAVE_FILE, text, filePath);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IVoiceService
    public AsyncTask<String[], CodeException> getSpeechFiles() {
        return new AsyncTask<String[], CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.voice.VoiceService$getSpeechFiles$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_set_volume", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    /* JADX INFO: compiled from: VoiceService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/voice/VoiceService$Companion;", RobotConst.EMPTY_STR, "()V", "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IVoiceService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IVoiceService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: VoiceService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/voice/VoiceService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/voice/VoiceService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/voice/VoiceService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final VoiceService instance = new VoiceService(null);

        private INSTANCE() {
        }

        public final VoiceService getInstance() {
            return instance;
        }
    }
}
