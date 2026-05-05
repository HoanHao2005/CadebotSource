package com.ubtechinc.umap.task.read;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.LogicMapData;
import com.ubtechinc.umap.data.MapIdJsonFileData;
import com.ubtechinc.umap.data.MapInfo0;
import com.ubtechinc.umap.data.MapJsonFileData;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.DataConverter;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LogicMapDataReadTask extends BaseUMapTask<ReadRequest, BaseResponse> {
    final String TAG = "LogicMapDataReadTask";
    private int requestTimes = 0;

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 1;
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

    /* JADX WARN: Can't wrap try/catch for region: R(19:68|163|69|(2:149|71)|75|(2:77|(3:79|80|81)(1:82))(1:83)|(2:153|86)|87|162|(1:104)(4:(3:151|90|(1:92))|95|96|(3:98|99|100)(8:101|102|103|124|158|125|126|137))|105|(5:(2:108|109)(1:110)|155|111|112|(4:147|114|115|116)(1:119))|122|123|124|158|125|126|137) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02a9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02aa, code lost:
    
        r19 = r1;
     */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.BaseResponse run() {
        /*
            Method dump skipped, instruction units count: 769
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.read.LogicMapDataReadTask.run():com.ubtechinc.umap.response.BaseResponse");
    }

    private Object readMapIdJsonFirst(Context context, File dir, String mapId, UMapData uMapData, MapIdJsonFileData mapIdJsonFileData, boolean updateByUMapData) {
        switch (((ReadRequest) this.request).getReadType()) {
            case 1:
                MapInfo0 mapInfo = DataConverter.logicMapInfoToMapInfo(mapIdJsonFileData.getLogicMapInfo(), DataConverter.uMapMetaToMapInfo(uMapData.getMetadata()));
                if (TextUtils.isEmpty(mapInfo.getMapId())) {
                    mapInfo.setMapId(mapId);
                }
                mapInfo.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                mapInfo.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                mapInfo.getImageProviderPath();
                mapInfo.getThumbnailProviderPath();
                return mapInfo;
            case 2:
                MapIdJsonFileData.PointObj pointObj = mapIdJsonFileData.getPointObj();
                if (pointObj != null) {
                    List<LogicMapPoint> logicMapPoints = pointObj.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(logicMapPoints, uMapData);
                    }
                    return logicMapPoints;
                }
                break;
            case 4:
                MapIdJsonFileData.PointObj pointObj2 = mapIdJsonFileData.getPointObj();
                if (pointObj2 != null) {
                    List<LogicMapPoint> logicMapPoints2 = filterPointByType(((ReadRequest) this.request).getTargetType(), pointObj2.getList());
                    if (updateByUMapData) {
                        if (updateByUMapData) {
                            DataConverter.updatePointsByUMapData(logicMapPoints2, uMapData);
                        }
                        DataConverter.updatePointsByUMapData(pointObj2.getList(), uMapData);
                    }
                    return logicMapPoints2;
                }
                break;
            case 8:
                MapIdJsonFileData.PointObj pointObj3 = mapIdJsonFileData.getPointObj();
                if (pointObj3 != null) {
                    LogicMapPoint point = filterPointById(((ReadRequest) this.request).getTargetId(), pointObj3.getList());
                    if (updateByUMapData) {
                        DataConverter.updatePointByUMapData(point, uMapData);
                    }
                    return point;
                }
                break;
            case 16:
                MapIdJsonFileData.PointObj pointObj4 = mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points = null;
                if (pointObj4 != null) {
                    points = pointObj4.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(points, uMapData);
                    }
                }
                List<MapRoute> routes = mapIdJsonFileData.getRoutes();
                buildFullRoutes(routes, points);
                return routes;
            case 32:
                List<MapRoute> routes2 = mapIdJsonFileData.getRoutes();
                MapIdJsonFileData.PointObj pointObj45 = mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points2 = null;
                if (pointObj45 != null) {
                    points2 = pointObj45.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(points2, uMapData);
                    }
                }
                MapRoute route = filterRouteById(((ReadRequest) this.request).getTargetId(), routes2);
                Object parseResult = buildFullRoute(route, points2);
                return parseResult;
            case 64:
                List<QrcodePoint> qrcodePoints = mapIdJsonFileData.getQrCodes();
                if (updateByUMapData) {
                    qrcodePoints = DataConverter.uMapQrCodesToQrCodes(uMapData.getQrCodes());
                }
                List<QrcodePoint> parseResult2 = qrcodePoints;
                return parseResult2;
            case 128:
                List<VirtualPathLine> tracks = mapIdJsonFileData.getTracks();
                if (updateByUMapData) {
                    tracks = uMapData == null ? tracks : uMapData.getTracks();
                }
                List<VirtualPathLine> parseResult3 = tracks;
                return parseResult3;
            case 256:
                List<VirtualWallLine> virtualWalls = mapIdJsonFileData.getVirtualWalls();
                if (updateByUMapData) {
                    virtualWalls = uMapData == null ? virtualWalls : uMapData.getVirtualWalls();
                }
                List<VirtualWallLine> parseResult4 = virtualWalls;
                return parseResult4;
            case 512:
                List<Zone> zones = mapIdJsonFileData.getZones();
                if (updateByUMapData) {
                    zones = uMapData == null ? zones : uMapData.getZones();
                }
                List<Zone> parseResult5 = zones;
                return parseResult5;
            default:
                LogicMapData mapData = new LogicMapData();
                MapInfo0 mapInfo2 = DataConverter.logicMapInfoToMapInfo(mapIdJsonFileData.getLogicMapInfo(), DataConverter.uMapMetaToMapInfo(uMapData.getMetadata()));
                mapInfo2.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                mapInfo2.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                mapInfo2.getImageProviderPath();
                mapInfo2.getThumbnailProviderPath();
                mapData.setMapInfo(mapInfo2);
                if (TextUtils.isEmpty(mapInfo2.getMapId())) {
                    mapInfo2.setMapId(mapId);
                }
                MapIdJsonFileData.PointObj pointObj1 = mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points10 = pointObj1 == null ? null : pointObj1.getList();
                List<QrcodePoint> qrcodePoints10 = mapIdJsonFileData.getQrCodes();
                List<VirtualPathLine> tracks10 = mapIdJsonFileData.getTracks();
                List<VirtualWallLine> virtualWalls10 = mapIdJsonFileData.getVirtualWalls();
                List<Zone> zones10 = mapIdJsonFileData.getZones();
                if (updateByUMapData && uMapData != null) {
                    DataConverter.updatePointsByUMapData(points10, uMapData);
                    qrcodePoints10 = DataConverter.uMapQrCodesToQrCodes(uMapData.getQrCodes());
                    tracks10 = uMapData.getTracks();
                    virtualWalls10 = uMapData.getVirtualWalls();
                    zones10 = uMapData.getZones();
                }
                mapData.setPoints(points10);
                mapData.setQrCodes(qrcodePoints10);
                List<MapRoute> routes10 = mapIdJsonFileData.getRoutes();
                buildFullRoutes(routes10, points10);
                mapData.setRoutes(routes10);
                mapData.setTracks(tracks10);
                mapData.setVirtualWalls(virtualWalls10);
                mapData.setZones(zones10);
                MapMd5Reader mapMd5Reader = new MapMd5Reader();
                String md5 = mapMd5Reader.read(dir, mapId);
                mapData.setMapFilesMd5(md5);
                return mapData;
        }
        return null;
    }

    private Object readMapJsonFirst(Context context, File dir, String mapId, UMapData uMapData, MapJsonFileData mapJsonFileData, MapIdJsonFileData mapIdJsonFileData, boolean updateByUMapData) {
        switch (((ReadRequest) this.request).getReadType()) {
            case 1:
                MapInfo0 mapInfo = DataConverter.logicMapInfoToMapInfo(mapIdJsonFileData.getLogicMapInfo(), DataConverter.uMapMetaToMapInfo(mapJsonFileData.getMetadata()));
                if (TextUtils.isEmpty(mapInfo.getMapId())) {
                    mapInfo.setMapId(mapId);
                }
                mapInfo.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                mapInfo.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                mapInfo.getImageProviderPath();
                mapInfo.getThumbnailProviderPath();
                return mapInfo;
            case 2:
                MapIdJsonFileData.PointObj pointObj = mapIdJsonFileData.getPointObj();
                if (pointObj != null) {
                    List<LogicMapPoint> logicMapPoints = pointObj.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(logicMapPoints, uMapData);
                    }
                    return logicMapPoints;
                }
                break;
            case 4:
                MapIdJsonFileData.PointObj pointObj2 = mapIdJsonFileData.getPointObj();
                if (pointObj2 != null) {
                    List<LogicMapPoint> logicMapPoints2 = filterPointByType(((ReadRequest) this.request).getTargetType(), pointObj2.getList());
                    if (updateByUMapData) {
                        if (updateByUMapData) {
                            DataConverter.updatePointsByUMapData(logicMapPoints2, uMapData);
                        }
                        DataConverter.updatePointsByUMapData(pointObj2.getList(), uMapData);
                    }
                    return logicMapPoints2;
                }
                break;
            case 8:
                MapIdJsonFileData.PointObj pointObj3 = mapIdJsonFileData.getPointObj();
                if (pointObj3 != null) {
                    LogicMapPoint point = filterPointById(((ReadRequest) this.request).getTargetId(), pointObj3.getList());
                    if (updateByUMapData) {
                        DataConverter.updatePointByUMapData(point, uMapData);
                    }
                    return point;
                }
                break;
            case 16:
                MapIdJsonFileData.PointObj pointObj4 = mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points = null;
                if (pointObj4 != null) {
                    points = pointObj4.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(points, uMapData);
                    }
                }
                List<MapRoute> routes = mapIdJsonFileData.getRoutes();
                buildFullRoutes(routes, points);
                return routes;
            case 32:
                List<MapRoute> routes2 = mapIdJsonFileData.getRoutes();
                MapIdJsonFileData.PointObj pointObj45 = mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points2 = null;
                if (pointObj45 != null) {
                    points2 = pointObj45.getList();
                    if (updateByUMapData) {
                        DataConverter.updatePointsByUMapData(points2, uMapData);
                    }
                }
                MapRoute route = filterRouteById(((ReadRequest) this.request).getTargetId(), routes2);
                Object parseResult = buildFullRoute(route, points2);
                return parseResult;
            case 64:
                List<UMapData.QrCode> qrcodePoints = mapJsonFileData.getQrCodes();
                if (updateByUMapData) {
                    qrcodePoints = uMapData.getQrCodes();
                }
                Object parseResult2 = DataConverter.uMapQrCodesToQrCodes(qrcodePoints);
                return parseResult2;
            case 128:
                List<VirtualPathLine> tracks = mapJsonFileData.getTracks();
                if (updateByUMapData) {
                    tracks = uMapData == null ? tracks : uMapData.getTracks();
                }
                List<VirtualPathLine> parseResult3 = tracks;
                return parseResult3;
            case 256:
                List<VirtualWallLine> virtualWalls = mapJsonFileData.getVirtualWalls();
                if (updateByUMapData) {
                    virtualWalls = uMapData == null ? virtualWalls : uMapData.getVirtualWalls();
                }
                List<VirtualWallLine> parseResult4 = virtualWalls;
                return parseResult4;
            case 512:
                List<Zone> zones = mapJsonFileData.getZones();
                if (updateByUMapData) {
                    zones = uMapData == null ? zones : uMapData.getZones();
                }
                List<Zone> parseResult5 = zones;
                return parseResult5;
            default:
                LogicMapData mapData = new LogicMapData();
                MapInfo0 mapInfo2 = mapIdJsonFileData == null ? null : DataConverter.logicMapInfoToMapInfo(mapIdJsonFileData.getLogicMapInfo(), DataConverter.uMapMetaToMapInfo(mapJsonFileData.getMetadata()));
                if (mapInfo2 != null) {
                    mapInfo2.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                    mapInfo2.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                    mapInfo2.getImageProviderPath();
                    mapInfo2.getThumbnailProviderPath();
                    mapData.setMapInfo(mapInfo2);
                    if (TextUtils.isEmpty(mapInfo2.getMapId())) {
                        mapInfo2.setMapId(mapId);
                    }
                }
                MapIdJsonFileData.PointObj pointObj1 = mapIdJsonFileData == null ? null : mapIdJsonFileData.getPointObj();
                List<LogicMapPoint> points10 = pointObj1 == null ? null : pointObj1.getList();
                List<UMapData.QrCode> qrcodePoints10 = mapJsonFileData.getQrCodes();
                List<VirtualPathLine> tracks10 = mapJsonFileData.getTracks();
                List<VirtualWallLine> virtualWalls10 = mapJsonFileData.getVirtualWalls();
                List<Zone> zones10 = mapJsonFileData.getZones();
                if (updateByUMapData && uMapData != null) {
                    DataConverter.updatePointsByUMapData(points10, uMapData);
                    qrcodePoints10 = uMapData.getQrCodes();
                    tracks10 = uMapData.getTracks();
                    virtualWalls10 = uMapData.getVirtualWalls();
                    zones10 = uMapData.getZones();
                }
                mapData.setPoints(points10);
                mapData.setQrCodes(DataConverter.uMapQrCodesToQrCodes(qrcodePoints10));
                List<MapRoute> routes10 = mapIdJsonFileData != null ? mapIdJsonFileData.getRoutes() : null;
                buildFullRoutes(routes10, points10);
                mapData.setRoutes(routes10);
                mapData.setTracks(tracks10);
                mapData.setVirtualWalls(virtualWalls10);
                mapData.setZones(zones10);
                MapMd5Reader mapMd5Reader = new MapMd5Reader();
                String md5 = mapMd5Reader.read(dir, mapId);
                mapData.setMapFilesMd5(md5);
                return mapData;
        }
        return null;
    }

    private Object readUMap(Context context, String mapId, UMapData uMapData) {
        switch (((ReadRequest) this.request).getReadType()) {
            case 1:
                MapInfo0 mapInfo = DataConverter.uMapMetaToMapInfo(uMapData.getMetadata());
                mapInfo.setMapId(mapId);
                mapInfo.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                mapInfo.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                mapInfo.getImageProviderPath();
                mapInfo.getThumbnailProviderPath();
                return mapInfo;
            case 2:
                List<LogicMapPoint> logicMapPoints = DataConverter.uMapPointsToLogicMapPoints(uMapData.getPoints());
                return logicMapPoints;
            case 4:
            case 16:
            case 32:
                return null;
            case 8:
                List<LogicMapPoint> logicMapPoints2 = DataConverter.uMapPointsToLogicMapPoints(uMapData.getPoints());
                Object parseResult = filterPointById(((ReadRequest) this.request).getTargetId(), logicMapPoints2);
                return parseResult;
            case 64:
                List<UMapData.QrCode> qrcodePoints = uMapData.getQrCodes();
                Object parseResult2 = DataConverter.uMapQrCodesToQrCodes(qrcodePoints);
                return parseResult2;
            case 128:
                List<VirtualPathLine> tracks = uMapData.getTracks();
                return tracks;
            case 256:
                List<VirtualWallLine> virtualWalls = uMapData.getVirtualWalls();
                return virtualWalls;
            case 512:
                List<Zone> zones = uMapData.getZones();
                return zones;
            default:
                LogicMapData mapData = new LogicMapData();
                MapInfo0 mapInfo2 = DataConverter.uMapMetaToMapInfo(uMapData.getMetadata());
                if (mapInfo2 != null) {
                    mapInfo2.setMapId(mapId);
                    mapInfo2.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
                    mapInfo2.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
                    mapInfo2.getImageProviderPath();
                    mapInfo2.getThumbnailProviderPath();
                    mapData.setMapInfo(mapInfo2);
                }
                List<LogicMapPoint> points10 = DataConverter.uMapPointsToLogicMapPoints(uMapData.getPoints());
                List<UMapData.QrCode> qrcodePoints10 = uMapData.getQrCodes();
                List<VirtualPathLine> tracks10 = uMapData.getTracks();
                List<VirtualWallLine> virtualWalls10 = uMapData.getVirtualWalls();
                List<Zone> zones10 = uMapData.getZones();
                mapData.setPoints(points10);
                mapData.setQrCodes(DataConverter.uMapQrCodesToQrCodes(qrcodePoints10));
                mapData.setRoutes(null);
                mapData.setTracks(tracks10);
                mapData.setVirtualWalls(virtualWalls10);
                mapData.setZones(zones10);
                return mapData;
        }
    }

    private List<MapRoute> buildFullRoutes(List<MapRoute> routes, List<LogicMapPoint> points) {
        String[] ids;
        if (routes == null || routes.isEmpty() || points == null || points.isEmpty()) {
            return routes;
        }
        Map<String, LogicMapPoint> maps = new ArrayMap<>(points.size());
        for (LogicMapPoint point : points) {
            if (point != null) {
                String pointId = point.getPointId();
                if (!TextUtils.isEmpty(pointId)) {
                    maps.put(pointId, point);
                }
            }
        }
        for (MapRoute route : routes) {
            if (route != null) {
                String idsStr = route.getPointIds();
                if (!TextUtils.isEmpty(idsStr) && (ids = idsStr.split("\\|\\-\\|")) != null && ids.length > 1) {
                    ArrayList<LogicMapPoint> routeItems = new ArrayList<>(ids.length);
                    for (String itemId : ids) {
                        if (!TextUtils.isEmpty(itemId)) {
                            LogicMapPoint routeItem = maps.get(itemId);
                            routeItems.add(routeItem);
                        }
                    }
                    route.setPoints(routeItems);
                }
            }
        }
        return routes;
    }

    private MapRoute buildFullRoute(MapRoute route, List<LogicMapPoint> points) {
        String[] ids;
        if (route == null || points == null || points.isEmpty()) {
            return route;
        }
        Map<String, LogicMapPoint> maps = new ArrayMap<>(points.size());
        for (LogicMapPoint point : points) {
            if (point != null) {
                maps.put(point.getPointId(), point);
            }
        }
        String idsStr = route.getPointIds();
        if (!TextUtils.isEmpty(idsStr) && (ids = idsStr.split("\\|\\-\\|")) != null && ids.length < 1) {
            ArrayList<LogicMapPoint> routeItems = new ArrayList<>(ids.length);
            for (String itemId : ids) {
                if (!TextUtils.isEmpty(itemId)) {
                    LogicMapPoint routeItem = maps.get(itemId);
                    routeItems.add(routeItem);
                }
            }
            route.setPoints(routeItems);
        }
        return route;
    }

    private JSONObject getUMapDataJsonObj(String jsonStr) {
        try {
            JSONObject jsonRootObj = new JSONObject(jsonStr);
            return jsonRootObj;
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    private List<LogicMapPoint> filterPointByType(String type, List<LogicMapPoint> points) {
        if (TextUtils.isEmpty(type) || points == null || points.isEmpty()) {
            return null;
        }
        List<LogicMapPoint> newPoints = new ArrayList<>();
        for (LogicMapPoint item : points) {
            if (item != null && type.equals(item.getPointType())) {
                newPoints.add(item);
            }
        }
        return newPoints;
    }

    private LogicMapPoint filterPointById(String id, List<LogicMapPoint> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (LogicMapPoint item : points) {
                if (item != null && id.equals(item.getPointId())) {
                    return item;
                }
            }
        }
        return null;
    }

    private MapRoute filterRouteById(String id, List<MapRoute> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (MapRoute item : points) {
                if (item != null && id.equals(item.getId())) {
                    return item;
                }
            }
        }
        return null;
    }
}
