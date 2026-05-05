package com.ubtechinc.umap.module;

import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.editor.UMapRemoteEditorTask;
import com.ubtechinc.umap.utils.UMapUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UMapRemoteEditor extends UMapEditor {
    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask writeMap(MapFileData logicMapData, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support writeMap by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask writeMap(MapFileData logicMapData, int[][] mapImageData, boolean recoverMapImage, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support writeMap by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask deleteMap(String mapId, IUMapCallback<BaseResponse> callback) {
        BaseRequest request = new BaseRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setByRemoteClient(true).build();
        LogUtils.d(UMapConst.TAG, "UMapRemoteEditor deleteMap mapId: " + mapId);
        UMapRemoteEditorTask<BaseRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(3);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask upgradeMap(String mapId, boolean autoUploadToRobot, boolean autoFixIds, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support upgradeMap by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask upgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support upgradeAllMaps by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public Map<String, RunTask> concurrentUpgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support concurrentUpgradeAllMaps by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask switchPalletSize(String mapId, int palletSize, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support switchPalletSize by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask switchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support switchAllMapPalletSize by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public Map<String, RunTask> concurrentSwitchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support concurrentSwitchAllMapPalletSize by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask newWriteMapTask(WriteRequest request, IUMapCallback<BaseResponse> callback) {
        if (callback != null) {
            CodeException exception = new CodeException(3, "un support newWriteMapTask by remote editor");
            callback.onFail(exception);
            return null;
        }
        return null;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask newDeleteMapTask(BaseRequest request, IUMapCallback<BaseResponse> callback) {
        if (request != null) {
            request.setByRemoteClient(true);
        }
        UMapRemoteEditorTask<BaseRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(3);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask modifyMapName(String mapId, String newMapName, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback) {
        ModifyMapNameRequest request = new ModifyMapNameRequest.Builder().setMapId(mapId).setNewMapName(newMapName).setTimeout(180000L).setRetryTimes(3).setByRemoteClient(true).build();
        LogUtils.d(UMapConst.TAG, "UMapRemoteEditor modifyMapName mapId: " + mapId + "; newMapName: " + newMapName);
        UMapRemoteEditorTask<ModifyMapNameRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(6);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask modifyMapName(ModifyMapNameRequest request, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback) {
        if (request != null) {
            request.setByRemoteClient(true);
        }
        UMapRemoteEditorTask<ModifyMapNameRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(6);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask useMap(String mapId, IUMapCallback<BaseResponse> callback) {
        WriteRequest request = new WriteRequest.Builder().setMapId(mapId).setTimeout(UMapUtils.getSetMapTotalTimeout()).setRetryTimes(3).setByRemoteClient(true).build();
        LogUtils.d(UMapConst.TAG, "UMapRemoteEditor useMap: " + mapId);
        UMapRemoteEditorTask<WriteRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(1);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask useMap(WriteRequest request, IUMapCallback<BaseResponse> callback) {
        if (request != null) {
            request.setByRemoteClient(true);
        }
        UMapRemoteEditorTask<WriteRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(1);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask relocation(float x, float y, float theta, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback) {
        RelocationRequest request = new RelocationRequest.Builder().setTimeout(MapConst.RELOCATE_TIMEOUT).setRetryTimes(3).setByRemoteClient(true).build();
        UMapRemoteEditorTask<BaseRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(7);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.UMapEditor, com.ubtechinc.umap.module.IUMapEditor
    public RunTask newRelocationTask(RelocationRequest request, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback) {
        if (request != null) {
            request.setByRemoteClient(true);
        }
        UMapRemoteEditorTask<BaseRequest> task = new UMapRemoteEditorTask<>();
        task.setRequest(request);
        task.setEditorType(7);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }
}
