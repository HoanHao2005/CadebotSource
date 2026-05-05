package com.ubtechinc.umap.task.location;

import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.Point;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestLocationMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes.dex */
public class RelocationTask extends BaseUMapTask<RelocationRequest, BaseResponse<RelocationRequest, Location>> {
    private static final int MODE_PART_RELOCATION = 1;
    private static final int MODE_QRCODE_RELOCATION = 3;
    private static final long RELOCATE_TIMEOUT = 60000;
    private static final String TAG = "RelocationTask";
    boolean asyncTaskSuccess;
    CodeException exception;
    Location location;
    Object lock = new Object();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 9;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<RelocationRequest, Location> run() {
        BaseResponse<RelocationRequest, Location> response = new BaseResponse<>();
        response.setOriginRequest((RelocationRequest) this.request);
        if (this.request == 0) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " RelocationTask run---request is numm");
            return response;
        }
        float x = ((RelocationRequest) this.request).getX();
        float y = ((RelocationRequest) this.request).getY();
        float theta = ((RelocationRequest) this.request).getX();
        boolean byRemoteClient = ((RelocationRequest) this.request).isByRemoteClient();
        long startWaitTime = System.currentTimeMillis();
        LogUtils.d(UMapConst.TAG, " RelocationTask run----x: " + x + "; y: " + y + "; theta: " + theta);
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        this.asyncTaskSuccess = false;
        MapService.INSTANCE.get().relocate(new RequestLocationMsg(1, x, y, 0.0f), extraParams).timeout(60000L).fail((FailCallback) new FailCallback<CodeException>() { // from class: com.ubtechinc.umap.task.location.RelocationTask.2
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(CodeException e) {
                synchronized (RelocationTask.this.lock) {
                    RelocationTask.this.asyncTaskSuccess = false;
                    RelocationTask.this.exception = e;
                    RelocationTask.this.lock.notifyAll();
                }
            }
        }).done((DoneCallback) new DoneCallback<Location>() { // from class: com.ubtechinc.umap.task.location.RelocationTask.1
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(Location location) {
                synchronized (RelocationTask.this.lock) {
                    RelocationTask.this.location = location;
                    RelocationTask.this.asyncTaskSuccess = true;
                    RelocationTask.this.lock.notifyAll();
                }
            }
        }).start();
        synchronized (this.lock) {
            try {
                try {
                    this.lock.wait(60000L);
                    if (System.currentTimeMillis() - startWaitTime >= 60000) {
                        response.setCode(4);
                        LogUtils.d(UMapConst.TAG, " RelocationTask run async relocate timeout");
                        return response;
                    }
                    if (!this.asyncTaskSuccess) {
                        LogUtils.d(UMapConst.TAG, " RelocationTask run relocate fail 2222");
                        response.setCode(3);
                        UMapCodeUtils.convertCodeByTcp(response, this.exception);
                        return response;
                    }
                    response.setCode(0);
                    if (this.location == null) {
                        this.location = new Location(new Point(x, y), theta, theta);
                    }
                    response.setData(this.location);
                    UMapManager.getInstance().getMapOperateObserver().m151x12e35633(x, y, theta, byRemoteClient);
                    LogUtils.d(UMapConst.TAG, " RelocationTask run relocate  success 2222");
                    return response;
                } catch (InterruptedException e) {
                    LogUtils.d(UMapConst.TAG, " RelocationTask run wait InterruptedException: " + e.getMessage());
                    response.setCode(3);
                    return response;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
