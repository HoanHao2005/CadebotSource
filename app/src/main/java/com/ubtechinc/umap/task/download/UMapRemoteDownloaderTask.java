package com.ubtechinc.umap.task.download;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.providers.UMapProvider;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;

/* JADX INFO: loaded from: classes.dex */
public class UMapRemoteDownloaderTask extends BaseUMapTask<WriteRequest, BaseResponse> {
    final String TAG = "UMapRemoteDownloaderTask";
    private int requestTimes = 0;

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 3;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse run() {
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UMapRemoteDownloaderTask run task canceled");
            return null;
        }
        setState(1);
        BaseResponse response = new BaseResponse();
        response.setOriginRequest(this.request);
        Context context = UMapManager.getInstance().getContext();
        String mapId = ((WriteRequest) this.request).getMapId();
        if (TextUtils.isEmpty(mapId)) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapRemoteDownloaderTask run mapId is null");
            return response;
        }
        Gson gson = new Gson();
        Cursor cursor = null;
        response.setCode(3);
        response.setMessage("download by content provider fail");
        try {
            cursor = context.getContentResolver().query(UMapProvider.DOWNLOAD_URI, null, gson.toJson(this.request), null, null);
            if (cursor != null && cursor.moveToNext()) {
                int index = cursor.getColumnIndex(UMapProvider.KEY_RESPONSE);
                String responseStr = cursor.getString(index);
                BaseResponse backResponse = (BaseResponse) gson.fromJson(responseStr, (Class) response.getClass());
                response.updateByResponse(backResponse);
            }
        } catch (Throwable e) {
            try {
                e.printStackTrace();
                response.setCode(3);
                response.setMessage("download by content provider fail");
                LogUtils.d(UMapConst.TAG, " UMapRemoteDownloaderTask run read by content provider fail");
                if (cursor != null) {
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        return response;
    }
}
