package com.ubtechinc.umap.module;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.LatestMapData;
import com.ubtechinc.umap.data.LocalMapData;
import com.ubtechinc.umap.data.LogicMapData;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.Zone;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.read.GetLocalMapTask;
import com.ubtechinc.umap.task.read.MapReadLatestTask;
import com.ubtechinc.umap.task.read.MapReadTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class UMapReader implements IUMapReader {
    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback) {
        return getMapData(mapId, false, callback);
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapData(String mapId, boolean readMd5, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback) {
        ReadRequest request = new ReadRequest.Builder().setMapId(mapId).setReadMd5(readMd5).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapData(String mapId, Boolean updateByUMap, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback) {
        ReadRequest request = new ReadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setUpdateByUMap(updateByUMap.booleanValue()).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getUMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, LogicMapData>> callback) {
        ReadRequest request = new ReadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setReadOnlyUMapData(true).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getLatestMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, LatestMapData>> callback) {
        ReadRequest request = new ReadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setReadOnlyUMapData(true).build();
        MapReadLatestTask task = new MapReadLatestTask();
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapInfo(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapInfo>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(1).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public String getMapImagePath(String mapId) throws XmlPullParserException, IOException {
        if (TextUtils.isEmpty(mapId)) {
            return null;
        }
        Context context = UMapManager.getInstance().getContext();
        if (UMapManager.getInstance().isProviderOwner()) {
            String path = MapFileUtils.generateMapImagePath(context, mapId);
            return path;
        }
        String providerAuth = UMapManager.getInstance().getProviderAuth();
        if (TextUtils.isEmpty(providerAuth)) {
            return null;
        }
        String path2 = MapFileUtils.getMapImageProviderUri(context, mapId, context.getPackageName(), providerAuth);
        return path2;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getPoints(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(2).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getPointsByType(String mapId, String[] pointTypes, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(4).setTargetTypes(pointTypes).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getPointById(String mapId, String pointId, IUMapCallback<BaseResponse<ReadRequest, Point>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(8).setTargetId(pointId).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getGroups(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Group>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(2048).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getQrCodes(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(64).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getRoutes(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(16).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getRoute(String mapId, String routeId, IUMapCallback<BaseResponse<ReadRequest, Path>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(32).setTargetId(routeId).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getTracks(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(128).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getVirtualWalls(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(256).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getZones(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Zone>>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(512).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapMd5(String mapId, IUMapCallback<BaseResponse<ReadRequest, String>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(4096).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapExtras(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapFileData.Extras>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(8192).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getPalletSize(String mapId, IUMapCallback<BaseResponse<ReadRequest, Integer>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(32768).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask getMapVersion(String mapId, IUMapCallback<BaseResponse<ReadRequest, Integer>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(16384).setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public RunTask isPointOnRoadNetwork(String mapId, String pointId, IUMapCallback<BaseResponse<ReadRequest, Boolean>> callback) {
        ReadRequest request = new ReadRequest.Builder().setReadType(65536).setMapId(mapId).setTargetId(pointId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newReadMapTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public <T> RunTask newReadMapTask(ReadRequest request, IUMapCallback<BaseResponse<ReadRequest, T>> callback) {
        if (request == null) {
            return null;
        }
        MapReadTask task = new MapReadTask();
        task.setRequest(request);
        return new RunTask(task, callback);
    }

    @Override // com.ubtechinc.umap.module.IUMapReader
    public void getLocalMapList(IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>> callback) {
        new GetLocalMapTask(callback).run();
    }
}
