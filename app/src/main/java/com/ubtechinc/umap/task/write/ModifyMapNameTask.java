package com.ubtechinc.umap.task.write;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.read.MapReadTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ModifyMapNameTask extends BaseUMapTask<ModifyMapNameRequest, BaseResponse<? extends BaseRequest, String>> {
    final String TAG = "ModifyMapNameTask";

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 2;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        return super.cancel();
    }

    private int checkLocalFileSysValid() {
        if (this.request == 0) {
            return UMapCode.ERR_PARAM;
        }
        UMapManager.getInstance().getContext();
        if (MapFileUtils.isSdEnable()) {
            return 0;
        }
        return 1001;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse run() throws Throwable {
        if (!isCanceled()) {
            setState(1);
            BaseResponse response = new BaseResponse();
            response.setOriginRequest(this.request);
            Context context = UMapManager.getInstance().getContext();
            String mapId = ((ModifyMapNameRequest) this.request).getMapId();
            String newMapName = ((ModifyMapNameRequest) this.request).getNewMapName();
            if (TextUtils.isEmpty(mapId) || TextUtils.isEmpty(newMapName)) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run mapId is null or empty");
                return response;
            }
            ReadRequest readRequest = new ReadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
            MapReadTask task = new MapReadTask();
            task.setRequest(readRequest);
            BaseResponse<ReadRequest, MapFileData> readResponse = task.run();
            MapFileData mapData = readResponse.getData();
            if (readResponse == null || !readResponse.isSuccess() || mapData == null) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run read fail");
                return response;
            }
            MapInfo mapInfo = mapData.getMapInfo();
            if (mapInfo == null) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run mapData is null");
                return response;
            }
            if (TextUtils.equals(newMapName, mapInfo.getMapName())) {
                String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                String md5 = Md5Utils.getFileMD5(mapzipfile, true);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run mapName not change and return true md5: " + md5);
                response.setData(md5);
                return response;
            }
            mapInfo.setMapName(((ModifyMapNameRequest) this.request).getNewMapName());
            int resultCode = checkLocalFileSysValid();
            if (resultCode != 0) {
                response.setCode(resultCode);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run file sys illegal resultCode: " + resultCode);
                return response;
            }
            File mapsFolder = MapFileUtils.getMapsDir(context);
            File mapFile = new File(mapsFolder, mapId);
            if (!mapFile.exists() || !mapFile.isDirectory()) {
                response.setCode(1003);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run mapFile not exists");
                return response;
            }
            WriteRequest writeRequest = new WriteRequest.Builder().setMapFileData(mapData).setMapImageData(null).setRecoverMapImage(false).setTimeout(180000L).setRetryTimes(3).build();
            MapIdJsonFileWriter mapIdJsonFileWriter = new MapIdJsonFileWriter();
            if (!mapIdJsonFileWriter.write(mapFile, writeRequest)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run write mapid.json file fail");
                return response;
            }
            String md52 = null;
            if (ZipUtils.tarGz(mapFile.getAbsolutePath(), null).booleanValue()) {
                String mapzipfile2 = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                md52 = Md5Utils.getFileMD5(mapzipfile2, true);
            }
            if (TextUtils.isEmpty(md52)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run generate md5 fail");
                return response;
            }
            LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run generate md5: " + md52);
            response.setData(md52);
            response.setMapZipMd5(md52);
            if (response.isSuccess()) {
                UMapManager.getInstance().getMapOperateObserver().m148xe840b1ed(mapId, ((ModifyMapNameRequest) this.request).getNewMapName(), md52, ((ModifyMapNameRequest) this.request).isByRemoteClient());
            }
            return response;
        }
        LogUtils.d(UMapConst.TAG, " ModifyMapNameTask run task canceled");
        return null;
    }
}
