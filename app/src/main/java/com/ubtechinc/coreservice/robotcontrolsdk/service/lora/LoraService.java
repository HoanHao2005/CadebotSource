package com.ubtechinc.coreservice.robotcontrolsdk.service.lora;

import com.ubtechinc.coreservice.robotcontrol.data.Lora;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.LoraAddrMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraBandMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraConfigMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraNetStateMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoraService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000f\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0002()B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0002\u0010\u0011JP\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\u0010\u001c\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0016J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J$\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0016J<\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0015H\u0016¨\u0006*"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ILoraService;", "()V", "getBand", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraBandMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getLoraAddr", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraAddrMsg;", "getLoraConfig", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraConfigMsg;", "getLoraDevList", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraNetStateMsg;", "listenerTitles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onReceiveSuccessMsg", RobotConst.EMPTY_STR, "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "setBand", "data", "setLoraAddr", "srcAddr", "dstAddr", "setLoraConfig", "bpsChannel", "bpsLevel", "dbmLevel", "transMode", "workMode", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoraService extends BaseRobotControl implements ILoraService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ODOM_KEY = "name";
    public static final String ODOM_VALUE_DEV_LIST = "loraDevList";
    public static final String TAG = "LoraService:: ";

    public /* synthetic */ LoraService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LoraService() {
    }

    /* JADX INFO: compiled from: LoraService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService$Companion;", RobotConst.EMPTY_STR, "()V", "ODOM_KEY", RobotConst.EMPTY_STR, "ODOM_VALUE_DEV_LIST", "TAG", "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LoraService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: LoraService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/lora/LoraService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final LoraService instance = new LoraService(null);

        private INSTANCE() {
        }

        public final LoraService getInstance() {
            return instance;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        LogUtils.d("LoraService::  onReceiveSuccessMsg title: " + title + ", statusCode: " + statusCode + ", responseCode: " + responseCode + ", sessionId: " + sessionId + ", ");
        switch (title.hashCode()) {
            case -2087577085:
                if (title.equals(Lora.RESPONSE_SET_LORA_ADDR)) {
                    LoraAddrMsg result = (LoraAddrMsg) JsonDecoder.INSTANCE.decode(msg, LoraAddrMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result);
                        }
                    }
                }
                break;
            case -2087549881:
                if (title.equals(Lora.RESPONSE_SET_LORA_BAND) && task != null) {
                    if (responseCode != 0) {
                        task.reject(new CodeException(errMsg));
                    } else {
                        task.resolve((String) msg);
                    }
                }
                break;
            case -1254897208:
                if (title.equals(Lora.RESPONSE_GET_LORA_CONFIG)) {
                    LoraConfigMsg result2 = (LoraConfigMsg) JsonDecoder.INSTANCE.decode(msg, LoraConfigMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result2);
                        }
                    }
                }
                break;
            case -344144684:
                if (title.equals(Lora.RESPONSE_SET_LORA_CONFIG)) {
                    LoraConfigMsg result3 = (LoraConfigMsg) JsonDecoder.INSTANCE.decode(msg, LoraConfigMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result3);
                        }
                    }
                }
                break;
            case 361671789:
                if (title.equals(Lora.RESPONSE_GET_LORA_DEV_LIST)) {
                    LoraNetStateMsg result4 = (LoraNetStateMsg) JsonDecoder.INSTANCE.decode(msg, LoraNetStateMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result4);
                        }
                    }
                }
                break;
            case 1433258999:
                if (title.equals(Lora.RESPONSE_GET_LORA_ADDR)) {
                    LoraAddrMsg result5 = (LoraAddrMsg) JsonDecoder.INSTANCE.decode(msg, LoraAddrMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result5);
                        }
                    }
                }
                break;
            case 1433286203:
                if (title.equals(Lora.RESPONSE_GET_LORA_BAND)) {
                    LoraBandMsg result6 = (LoraBandMsg) JsonDecoder.INSTANCE.decode(msg, LoraBandMsg.class);
                    if (task != null) {
                        if (responseCode != 0) {
                            task.reject(new CodeException(errMsg));
                        } else {
                            task.resolve(result6);
                        }
                    }
                }
                break;
        }
        TypeIntrinsics.asMutableMap(getTasks()).remove(sessionId);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{Lora.RESPONSE_SET_LORA_CONFIG, Lora.RESPONSE_GET_LORA_CONFIG, Lora.RESPONSE_SET_LORA_ADDR, Lora.RESPONSE_GET_LORA_ADDR, Lora.RESPONSE_SET_LORA_BAND, Lora.RESPONSE_GET_LORA_BAND, Lora.RESPONSE_GET_LORA_DEV_LIST};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraConfigMsg, CodeException> setLoraConfig(final int bpsChannel, final int bpsLevel, final int dbmLevel, final int transMode, final int workMode) {
        LogUtils.d(TAG, ",setLoraConfig(), bpsChannel: " + bpsChannel + ", bpsLevel: " + bpsLevel + ", dbmLevel: " + dbmLevel + ", transMode: " + transMode + ", workMode: " + workMode);
        return new AsyncTask<LoraConfigMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$setLoraConfig$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("bpsChannel", bpsChannel);
                json.put("bpsLevel", bpsLevel);
                json.put("dbmLevel", dbmLevel);
                json.put("transMode", transMode);
                json.put("workMode", workMode);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_SET_LORA_CONFIG, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraConfigMsg, CodeException> getLoraConfig() {
        LogUtils.d(TAG, ",getLoraConfig()");
        return new AsyncTask<LoraConfigMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$getLoraConfig$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_GET_LORA_CONFIG, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraAddrMsg, CodeException> setLoraAddr(final int srcAddr, final int dstAddr) {
        LogUtils.d(TAG, ",setLoraAddr(), " + srcAddr + " : " + dstAddr);
        return new AsyncTask<LoraAddrMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$setLoraAddr$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("srcAddr", srcAddr);
                json.put("dstAddr", dstAddr);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_SET_LORA_ADDR, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraAddrMsg, CodeException> getLoraAddr() {
        LogUtils.d(TAG, ",getLoraAddr()");
        return new AsyncTask<LoraAddrMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$getLoraAddr$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_GET_LORA_ADDR, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<String, CodeException> setBand(final int data) {
        LogUtils.d(TAG, ",setBand() " + data);
        return new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$setBand$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("data", data);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_SET_LORA_BAND, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraBandMsg, CodeException> getBand() {
        LogUtils.d(TAG, ",getBand()");
        return new AsyncTask<LoraBandMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$getBand$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_GET_LORA_BAND, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.ILoraService
    public AsyncTask<LoraNetStateMsg, CodeException> getLoraDevList() {
        LogUtils.d(TAG, ",getLoraConfig()");
        return new AsyncTask<LoraNetStateMsg, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.lora.LoraService$getLoraDevList$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Lora.REQUEST_GET_LORA_DEV_LIST, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }
        };
    }
}
