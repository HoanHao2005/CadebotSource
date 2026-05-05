package com.ubtechinc.coreservice.robotcontrolsdk.service.odom;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.OdomMsg;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IOdomService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OdomService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0002\u0017\u0018B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0002\u0010\u000bJP\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0016¨\u0006\u0019"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/odom/OdomService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IOdomService;", "()V", "getOdom", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/delivery/common/exception/CodeException;", "listenerTitles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "()[Ljava/lang/String;", "onReceiveSuccessMsg", RobotConst.EMPTY_STR, "statusCode", RobotConst.EMPTY_STR, FieldConst.TITLE, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", RobotConst.EMPTY_STR, DBConst.COLUMN.TASK, "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OdomService extends BaseRobotControl implements IOdomService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ODOM_KEY = "name";
    public static final String ODOM_VALUE = "total_odom";
    public static final String REQUEST_GET_ODOM = "request_get_dbconfig";
    public static final String RESPONSE_GET_ODOM = "response_get_dbconfig";
    public static final String TAG = "OdomService";

    public OdomService() {
        init();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void onReceiveSuccessMsg(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (Intrinsics.areEqual(title, "response_get_dbconfig")) {
            LogUtils.i(TAG, "onReceiveSuccessMsg : title: " + title + "  ;  msg:  " + msg + " ; task: " + task);
            if (task != null) {
                OdomMsg result = (OdomMsg) JsonDecoder.INSTANCE.decode(msg, OdomMsg.class);
                if (result != null) {
                    task.resolve(result.getValue());
                } else {
                    task.reject(new CodeException());
                }
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{"request_get_dbconfig", "response_get_dbconfig"};
    }

    /* JADX INFO: compiled from: OdomService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/odom/OdomService$Companion;", RobotConst.EMPTY_STR, "()V", "ODOM_KEY", RobotConst.EMPTY_STR, "ODOM_VALUE", "REQUEST_GET_ODOM", "RESPONSE_GET_ODOM", "TAG", "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IOdomService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IOdomService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: OdomService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/odom/OdomService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/odom/OdomService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/odom/OdomService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final OdomService instance = new OdomService();

        private INSTANCE() {
        }

        public final OdomService getInstance() {
            return instance;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IOdomService
    public AsyncTask<Float, CodeException> getOdom() {
        LogUtils.i(TAG, " get Odom ");
        return new AsyncTask<Float, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.odom.OdomService$getOdom$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject json = new JSONObject();
                json.put("name", OdomService.ODOM_VALUE);
                RobotControlManager.INSTANCE.get().sendMsg("request_get_dbconfig", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : json, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }
}
