package com.ubtechinc.coreservice.robotcontrolsdk;

import android.content.Intent;
import android.os.IBinder;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.delivery.common.utils.ForgroundService;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotControlSdkService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\"\u0010\u0011\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016¨\u0006\u0014"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/RobotControlSdkService;", "Lcom/ubtechinc/delivery/common/utils/ForgroundService;", "()V", "getChannelId", RobotConst.EMPTY_STR, "getChannelTitle", "getContentText", "getContentTitle", "getNotifyId", RobotConst.EMPTY_STR, "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", RobotConst.EMPTY_STR, "onDestroy", "onStartCommand", MapJsonKey.POINTS.KEY_FLAGS, "startId", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotControlSdkService extends ForgroundService {
    @Override // com.ubtechinc.delivery.common.utils.ForgroundService, android.app.Service
    public void onCreate() {
        super.onCreate();
        RobotControlManager.INSTANCE.get().init(this);
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService
    public String getContentText() {
        return "RobotControlSdk";
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService
    public String getContentTitle() {
        return "RobotControlSdk";
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService
    public int getNotifyId() {
        return 65800;
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService
    public String getChannelId() {
        return "10108";
    }

    @Override // com.ubtechinc.delivery.common.utils.ForgroundService
    public String getChannelTitle() {
        return "RobotControlSdk";
    }
}
