package com.ubtechinc.umap.module;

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
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapReader {
    RunTask getGroups(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Group>>> callback);

    RunTask getLatestMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, LatestMapData>> callback);

    void getLocalMapList(IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>> callback);

    RunTask getMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback);

    RunTask getMapData(String mapId, Boolean updateByUMap, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback);

    RunTask getMapData(String mapId, boolean readMd5, IUMapCallback<BaseResponse<ReadRequest, MapFileData>> callback);

    RunTask getMapExtras(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapFileData.Extras>> callback);

    String getMapImagePath(String mapId);

    RunTask getMapInfo(String mapId, IUMapCallback<BaseResponse<ReadRequest, MapInfo>> callback);

    RunTask getMapMd5(String mapId, IUMapCallback<BaseResponse<ReadRequest, String>> callback);

    RunTask getMapVersion(String mapId, IUMapCallback<BaseResponse<ReadRequest, Integer>> callback);

    RunTask getPalletSize(String mapId, IUMapCallback<BaseResponse<ReadRequest, Integer>> callback);

    RunTask getPointById(String mapId, String pointId, IUMapCallback<BaseResponse<ReadRequest, Point>> callback);

    RunTask getPoints(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback);

    RunTask getPointsByType(String mapId, String[] pointTypes, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback);

    RunTask getQrCodes(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Point>>> callback);

    RunTask getRoute(String mapId, String routeId, IUMapCallback<BaseResponse<ReadRequest, Path>> callback);

    RunTask getRoutes(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback);

    RunTask getTracks(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback);

    RunTask getUMapData(String mapId, IUMapCallback<BaseResponse<ReadRequest, LogicMapData>> callback);

    RunTask getVirtualWalls(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Path>>> callback);

    RunTask getZones(String mapId, IUMapCallback<BaseResponse<ReadRequest, List<Zone>>> callback);

    RunTask isPointOnRoadNetwork(String mapId, String pointId, IUMapCallback<BaseResponse<ReadRequest, Boolean>> callback);

    <T> RunTask newReadMapTask(ReadRequest request, IUMapCallback<BaseResponse<ReadRequest, T>> callback);
}
