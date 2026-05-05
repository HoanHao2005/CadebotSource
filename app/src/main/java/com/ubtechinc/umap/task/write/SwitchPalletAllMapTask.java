package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPalletAllMapTask extends BaseUMapTask<WriteRequest, BaseResponse<WriteRequest, Map<String, Boolean>>> {
    final String TAG = "SwitchPalletAllMapTask";
    Gson gson = new Gson();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 8;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        super.cancel();
        return true;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<WriteRequest, Map<String, Boolean>> run() throws Throwable {
        boolean result;
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " SwitchPalletAllMapTask run task canceled");
            return null;
        }
        setState(1);
        BaseResponse<WriteRequest, Map<String, Boolean>> response = new BaseResponse<>();
        response.setOriginRequest((WriteRequest) this.request);
        UMapManager.getInstance().getContext();
        List<String> mapIds = null;
        try {
            mapIds = (List) ((WriteRequest) this.request).getExtraValue();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        if (mapIds == null || mapIds.isEmpty()) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " SwitchPalletAllMapTask run mapIds is null or empty");
            return response;
        }
        Map<String, Boolean> resultMap = new ArrayMap<>();
        WriteRequest singleRequest = new WriteRequest.Builder().setTimeout(420000L).setRetryTimes(3).build();
        int totalCount = mapIds.size();
        int successCount = 0;
        for (String mapId : mapIds) {
            if (!TextUtils.isEmpty(mapId)) {
                singleRequest.setMapId(mapId);
                SwitchPalletMapTask task = new SwitchPalletMapTask();
                task.setRequest(singleRequest);
                BaseResponse<WriteRequest, Boolean> taskResponse = task.run();
                if (taskResponse == null || !taskResponse.isSuccess()) {
                    result = false;
                } else {
                    result = true;
                    successCount++;
                }
                resultMap.put(mapId, Boolean.valueOf(result));
            }
        }
        if (successCount != totalCount) {
            response.setCode(6000);
            response.setMessage("successCode:" + successCount);
        }
        response.setData(resultMap);
        return response;
    }
}
