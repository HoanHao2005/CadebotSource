package com.ubtechinc.umap.module;

import android.util.ArrayMap;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.request.UpgradeRequest;
import com.ubtechinc.umap.request.UpgradeSingleRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.IRealRunTask;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.delete.UMapDeleteTask;
import com.ubtechinc.umap.task.location.RelocationTask;
import com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask;
import com.ubtechinc.umap.task.upgrade.UpgradeMapFilesTask;
import com.ubtechinc.umap.task.write.MapWriteTask;
import com.ubtechinc.umap.task.write.ModifyMapNameTask;
import com.ubtechinc.umap.task.write.SwitchPalletAllMapTask;
import com.ubtechinc.umap.task.write.SwitchPalletMapTask;
import com.ubtechinc.umap.task.write.UseMapTask;
import com.ubtechinc.umap.utils.UMapUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UMapEditor implements IUMapEditor {
    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask writeMap(MapFileData logicMapData, IUMapCallback<BaseResponse> callback) {
        RunTask runTask = writeMap(logicMapData, null, false, callback);
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask writeMap(MapFileData logicMapData, int[][] mapImageData, boolean recoverMapImage, IUMapCallback<BaseResponse> callback) {
        WriteRequest request = new WriteRequest.Builder().setMapFileData(logicMapData).setMapImageData(mapImageData).setRecoverMapImage(recoverMapImage).setTimeout(180000L).setRetryTimes(3).build();
        RunTask runTask = newWriteMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask deleteMap(String mapId, IUMapCallback<BaseResponse> callback) {
        BaseRequest request = new BaseRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newDeleteMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask upgradeMap(String mapId, boolean autoUploadToRobot, boolean autoFixIds, IUMapCallback<BaseResponse> callback) {
        UpgradeSingleRequest request = new UpgradeSingleRequest.Builder().setMapId(mapId).setReadMd5(true).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setAutoUploadToRobot(autoUploadToRobot).setAutoFixIds(autoFixIds).build();
        IRealRunTask task = new UpgradeMapFileTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask upgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback) {
        UpgradeRequest request = new UpgradeRequest.Builder().setMapIds(mapIds).setReadMd5(true).setTimeout(3000000L).setRetryTimes(3).setAutoUploadToRobot(false).build();
        IRealRunTask task = new UpgradeMapFilesTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public Map<String, RunTask> concurrentUpgradeAllMaps(List<String> mapIds, IUMapCallback<BaseResponse> callback) {
        Map<String, RunTask> taskMap = new ArrayMap<>();
        if (mapIds == null) {
            return taskMap;
        }
        for (String mapId : mapIds) {
            UpgradeSingleRequest request = new UpgradeSingleRequest.Builder().setMapId(mapId).setReadMd5(true).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setAutoUploadToRobot(false).build();
            IRealRunTask task = new UpgradeMapFileTask();
            task.setRequest(request);
            RunTask runTask = new RunTask(task, callback);
            runTask.execute();
            taskMap.put(mapId, runTask);
        }
        return taskMap;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask useMap(String mapId, IUMapCallback<BaseResponse> callback) {
        WriteRequest request = new WriteRequest.Builder().setMapId(mapId).setTimeout(UMapUtils.getSetMapTotalTimeout()).setRetryTimes(3).build();
        IRealRunTask task = new UseMapTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask useMap(WriteRequest request, IUMapCallback<BaseResponse> callback) {
        IRealRunTask task = new UseMapTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask switchPalletSize(String mapId, int palletSize, IUMapCallback<BaseResponse> callback) {
        WriteRequest request = new WriteRequest.Builder().setMapId(mapId).setExtraValue(Integer.valueOf(palletSize)).setTimeout(420000L).setRetryTimes(3).build();
        IRealRunTask task = new SwitchPalletMapTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask switchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback) {
        WriteRequest request = new WriteRequest.Builder().setExtraValue(mapIds).setTimeout(4200000L).setRetryTimes(3).build();
        IRealRunTask task = new SwitchPalletAllMapTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public Map<String, RunTask> concurrentSwitchAllMapPalletSize(List<String> mapIds, int palletSize, IUMapCallback<BaseResponse> callback) {
        Map<String, RunTask> taskMap = new ArrayMap<>();
        if (mapIds == null) {
            return taskMap;
        }
        for (String mapId : mapIds) {
            WriteRequest request = new WriteRequest.Builder().setMapId(mapId).setExtraValue(Integer.valueOf(palletSize)).setTimeout(420000L).setRetryTimes(3).build();
            IRealRunTask task = new SwitchPalletMapTask();
            task.setRequest(request);
            RunTask runTask = new RunTask(task, callback);
            runTask.execute();
            taskMap.put(mapId, runTask);
        }
        return taskMap;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask newWriteMapTask(WriteRequest request, IUMapCallback<BaseResponse> callback) {
        if (request == null) {
            return null;
        }
        IRealRunTask task = new MapWriteTask();
        task.setRequest(request);
        return new RunTask(task, callback);
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask newDeleteMapTask(BaseRequest request, IUMapCallback<BaseResponse> callback) {
        if (request == null) {
            return null;
        }
        IRealRunTask task = new UMapDeleteTask();
        task.setRequest(request);
        return new RunTask(task, callback);
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask modifyMapName(String mapId, String newMapName, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback) {
        ModifyMapNameRequest request = new ModifyMapNameRequest.Builder().setMapId(mapId).setNewMapName(newMapName).setTimeout(180000L).setRetryTimes(3).build();
        ModifyMapNameTask modifyMapNameTask = new ModifyMapNameTask();
        modifyMapNameTask.setRequest(request);
        RunTask runTask = new RunTask(modifyMapNameTask, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask modifyMapName(ModifyMapNameRequest request, IUMapCallback<BaseResponse<? extends BaseRequest, String>> callback) {
        ModifyMapNameTask modifyMapNameTask = new ModifyMapNameTask();
        modifyMapNameTask.setRequest(request);
        RunTask runTask = new RunTask(modifyMapNameTask, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask relocation(float x, float y, float theta, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback) {
        RelocationRequest request = new RelocationRequest.Builder().setTimeout(MapConst.RELOCATE_TIMEOUT).setRetryTimes(3).setByRemoteClient(false).build();
        return newRelocationTask(request, callback);
    }

    @Override // com.ubtechinc.umap.module.IUMapEditor
    public RunTask newRelocationTask(RelocationRequest request, IUMapCallback<BaseResponse<RelocationRequest, Location>> callback) {
        RelocationTask relocationTask = new RelocationTask();
        relocationTask.setRequest(request);
        RunTask runTask = new RunTask(relocationTask, callback);
        runTask.execute();
        return runTask;
    }
}
