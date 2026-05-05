package com.ubtechinc.umap.task.upgrade;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.module.upgrade.MapUpgradeManager;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.UpgradeRequest;
import com.ubtechinc.umap.request.UpgradeSingleRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeMapFilesTask extends BaseUMapTask<UpgradeRequest, BaseResponse<UpgradeRequest, Map<String, BaseResponse<UpgradeSingleRequest, MapFileData>>>> {
    final String TAG = "UpgradeMapFilesTask";
    Gson gson = new Gson();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 6;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        super.cancel();
        return true;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<UpgradeRequest, Map<String, BaseResponse<UpgradeSingleRequest, MapFileData>>> run() {
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UpgradeMapFilesTask run task canceled");
            return null;
        }
        int i = 1;
        setState(1);
        BaseResponse<UpgradeRequest, Map<String, BaseResponse<UpgradeSingleRequest, MapFileData>>> response = new BaseResponse<>();
        response.setOriginRequest((UpgradeRequest) this.request);
        UMapManager.getInstance().getContext();
        List<String> mapIds = ((UpgradeRequest) this.request).getMapIds();
        if (mapIds == null || mapIds.isEmpty()) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UpgradeMapFilesTask run mapIds is null or empty");
            return response;
        }
        Map<String, BaseResponse<UpgradeSingleRequest, MapFileData>> resultMap = new ArrayMap<>();
        UpgradeSingleRequest singleRequest = new UpgradeSingleRequest.Builder().setTimeout(3000000L).setRetryTimes(3).build();
        mapIds.size();
        int successCount = 0;
        BaseResponse<UpgradeSingleRequest, MapFileData> taskResponse = null;
        for (String mapId : mapIds) {
            if (!TextUtils.isEmpty(mapId)) {
                singleRequest.setMapId(mapId);
                singleRequest.setAutoUploadToRobot(((UpgradeRequest) this.request).isAutoUploadToRobot());
                singleRequest.setAutoFixIds(((UpgradeRequest) this.request).isAutoFixIds());
                singleRequest.setReadMd5(((UpgradeRequest) this.request).isReadMd5());
                int requestTimes = ((UpgradeRequest) this.request).getRetryTimes() + i;
                if (requestTimes < i) {
                    requestTimes = 1;
                }
                boolean result = false;
                while (true) {
                    if (requestTimes <= 0) {
                        break;
                    }
                    UpgradeMapFileTask task = new UpgradeMapFileTask();
                    task.setRequest(singleRequest);
                    taskResponse = task.run();
                    requestTimes--;
                    if (taskResponse == null || !taskResponse.isSuccess()) {
                        result = false;
                    } else {
                        result = true;
                        successCount++;
                        break;
                    }
                }
                resultMap.put(mapId, taskResponse);
                if (result && taskResponse != null && taskResponse.isHadAutoUpgraded()) {
                    BaseResponse<BaseRequest, Object> upgradeResponse = new BaseResponse<>();
                    upgradeResponse.setOriginRequest(taskResponse.getOriginRequest());
                    upgradeResponse.setHadAutoUpgraded(taskResponse.isHadAutoUpgraded());
                    upgradeResponse.setMapZipMd5(taskResponse.getMapZipMd5());
                    upgradeResponse.setCode(taskResponse.getCode());
                    MapUpgradeManager.getInstance().notifyMapUpgradeResult(upgradeResponse);
                }
                i = 1;
            }
        }
        response.setCode(0);
        response.setHadAutoUpgraded(false);
        response.setData(resultMap);
        return response;
    }
}
