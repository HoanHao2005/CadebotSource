package com.ubtechinc.umap.module;

import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapEditor {
    Map<String, RunTask> concurrentSwitchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback);

    Map<String, RunTask> concurrentUpgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback);

    RunTask deleteMap(String mapId, IUMapCallback<BaseResponse> callback);

    RunTask modifyMapName(ModifyMapNameRequest request, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback);

    RunTask modifyMapName(String mapId, String newMapName, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback);

    RunTask newDeleteMapTask(BaseRequest request, IUMapCallback<BaseResponse> callback);

    RunTask newRelocationTask(RelocationRequest request, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback);

    RunTask newWriteMapTask(WriteRequest request, IUMapCallback<BaseResponse> callback);

    RunTask relocation(float x, float y, float theta, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback);

    RunTask switchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback);

    RunTask switchPalletSize(String mapId, int palletSize, IUMapCallback<BaseResponse> callback);

    RunTask upgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback);

    RunTask upgradeMap(String mapId, boolean autoUploadToRobot, boolean autoFixIds, IUMapCallback<BaseResponse> callback);

    RunTask useMap(WriteRequest request, IUMapCallback<BaseResponse> callback);

    RunTask useMap(String mapId, IUMapCallback<BaseResponse> callback);

    RunTask writeMap(MapFileData logicMapData, IUMapCallback<BaseResponse> callback);

    RunTask writeMap(MapFileData logicMapData, int[][] mapImageData, boolean recoverMapImage, IUMapCallback<BaseResponse> callback);
}
