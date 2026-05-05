package com.ubtechinc.umap.task.read;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.ElementContent;
import com.ubtechinc.umap.data.Line;
import com.ubtechinc.umap.data.LogicMapData;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.MapInfo0;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.DataConverter;
import com.ubtechinc.umap.utils.MapDataUtils;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.UMapUtils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MapReadTask extends BaseUMapTask<ReadRequest, BaseResponse> {
    final String TAG = "MapReadTask";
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

    /* JADX WARN: Removed duplicated region for block: B:113:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032f A[Catch: all -> 0x034f, TryCatch #5 {all -> 0x034f, blocks: (B:130:0x030c, B:132:0x0319, B:134:0x0323, B:136:0x032f, B:137:0x0336, B:138:0x033e), top: B:174:0x030c }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0336 A[Catch: all -> 0x034f, TryCatch #5 {all -> 0x034f, blocks: (B:130:0x030c, B:132:0x0319, B:134:0x0323, B:136:0x032f, B:137:0x0336, B:138:0x033e), top: B:174:0x030c }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d1 A[Catch: all -> 0x01c4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01c4, blocks: (B:76:0x01a5, B:78:0x01b2, B:85:0x01d1, B:89:0x01df), top: B:166:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5 A[Catch: all -> 0x0369, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0369, blocks: (B:74:0x019b, B:83:0x01cb, B:94:0x0204, B:93:0x0200, B:87:0x01d5, B:90:0x01e2), top: B:169:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0200 A[Catch: all -> 0x0369, TryCatch #2 {all -> 0x0369, blocks: (B:74:0x019b, B:83:0x01cb, B:94:0x0204, B:93:0x0200, B:87:0x01d5, B:90:0x01e2), top: B:169:0x019b }] */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.BaseResponse run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.read.MapReadTask.run():com.ubtechinc.umap.response.BaseResponse");
    }

    private Object readMapIdJsonFirst(Context context, File dir, String mapId, UMapData uMapData, MapFileData mapIdJsonFileData, boolean updateByUMapData) {
        switch (((ReadRequest) this.request).getReadType()) {
            case 1:
                MapInfo mapInfo = mapIdJsonFileData.getMapInfo();
                return DataConverter.uMapInfoToLogicMapInfo(mapInfo, uMapData.getMetadata());
            case 2:
                List<Point> points = mapIdJsonFileData.getPointList();
                return points;
            case 4:
                Object parseResult = MapDataUtils.getPointByTypes(((ReadRequest) this.request).getTargetTypes(), mapIdJsonFileData.getPointList());
                return parseResult;
            case 8:
                Object parseResult2 = MapDataUtils.getPointById(((ReadRequest) this.request).getTargetId(), mapIdJsonFileData.getPointList());
                return parseResult2;
            case 16:
                List<Path> pathList = mapIdJsonFileData.getPathList();
                List<Path> routes = MapDataUtils.getPathByType(MapElementType.LINE_ROAD, pathList);
                return MapDataUtils.buildFullPaths(routes, mapIdJsonFileData.getPointMap());
            case 32:
                List<Path> pathList2 = mapIdJsonFileData.getPathList();
                Path route = MapDataUtils.getPathById(((ReadRequest) this.request).getTargetId(), pathList2);
                Object parseResult3 = MapDataUtils.buildFullPath(route, mapIdJsonFileData.getPointMap());
                return parseResult3;
            case 64:
                Object parseResult4 = MapDataUtils.getPointByType("qrcode", mapIdJsonFileData.getPointList());
                return parseResult4;
            case 128:
                List<Path> tracks = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_PATH, mapIdJsonFileData.getPathList());
                return MapDataUtils.buildFullPaths(tracks, mapIdJsonFileData.getPointMap());
            case 256:
                List<Path> virtualWalls = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_WALL, mapIdJsonFileData.getPathList());
                return MapDataUtils.buildFullPaths(virtualWalls, mapIdJsonFileData.getPointMap());
            case 512:
                Object parseResult5 = MapDataUtils.buildFullZones(mapIdJsonFileData.getZoneList(), mapIdJsonFileData.getPointMap());
                return parseResult5;
            case 1024:
                List<Line> roadNetworkLines = MapDataUtils.getLinesByType(MapElementType.LINE_ROAD_NETWORK, mapIdJsonFileData.getLineList(), mapIdJsonFileData.getPointMap());
                return roadNetworkLines;
            case 2048:
                Object parseResult6 = MapDataUtils.getFullGroups(mapIdJsonFileData.getGroupList(), mapIdJsonFileData.getPointMap());
                return parseResult6;
            case 4096:
                String md5 = null;
                if (ZipUtils.tarGz(dir.getAbsolutePath(), null).booleanValue()) {
                    String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                    md5 = Md5Utils.getFileMD5(mapzipfile, true);
                }
                String parseResult7 = md5;
                return parseResult7;
            case 8192:
                MapFileData.Extras extras = mapIdJsonFileData.getExtras();
                return extras;
            case 16384:
                Object parseResult8 = Integer.valueOf(mapIdJsonFileData.getVersion());
                return parseResult8;
            case 32768:
                MapFileData.Extras extras2 = mapIdJsonFileData.getExtras();
                int palletSize = extras2 == null ? 32 : extras2.getPalletSize();
                Object parseResult9 = Integer.valueOf(palletSize);
                return parseResult9;
            case 65536:
                List<Line> roadNetworkLines2 = MapDataUtils.getLinesByType(MapElementType.LINE_ROAD_NETWORK, mapIdJsonFileData.getLineList(), mapIdJsonFileData.getPointMap());
                Object parseResult10 = Boolean.valueOf(UMapUtils.isPointOnLines(((ReadRequest) this.request).getTargetId(), roadNetworkLines2));
                return parseResult10;
            default:
                if (((ReadRequest) this.request).isReadMd5() && ZipUtils.tarGz(dir.getAbsolutePath(), null).booleanValue()) {
                    String mapzipfile2 = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                    String md55 = Md5Utils.getFileMD5(mapzipfile2, true);
                    if (mapIdJsonFileData != null) {
                        mapIdJsonFileData.setMapMd5(md55);
                    }
                }
                return mapIdJsonFileData;
        }
    }

    private Object readUMap(Context context, String mapId, UMapData uMapData) {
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

    private List<Path> buildFullRoutes(List<Path> routes, List<Point> points) {
        List<Element> routePoints;
        Point point;
        if (routes == null || routes.isEmpty() || points == null || points.isEmpty()) {
            return routes;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point2 : points) {
            if (point2 != null) {
                String pointId = point2.getExternalId();
                if (!TextUtils.isEmpty(pointId)) {
                    maps.put(pointId, point2);
                }
            }
        }
        for (Path route : routes) {
            if (route != null) {
                List<Element> routePs = route.getPointList();
                if (routePs != null && !routePs.isEmpty()) {
                    routePoints = new ArrayList<>(routePs.size());
                    for (Element element : routePs) {
                        if (element != null && (point = maps.get(element.getExternalId())) != null) {
                            routePoints.add(point);
                        }
                    }
                } else {
                    routePoints = null;
                }
                route.setPointList(routePoints);
            }
        }
        return routes;
    }

    private Path buildFullRoute(Path route, List<Point> points) {
        List<Element> routePoints;
        Point point;
        if (route == null || points == null || points.isEmpty()) {
            return route;
        }
        Map<String, Point> maps = new ArrayMap<>(points.size());
        for (Point point2 : points) {
            if (point2 != null) {
                maps.put(point2.getExternalId(), point2);
            }
        }
        List<Element> routePs = route.getPointList();
        if (routePs != null && !routePs.isEmpty()) {
            routePoints = new ArrayList<>(routePs.size());
            for (Element element : routePs) {
                if (element != null && (point = maps.get(element.getExternalId())) != null) {
                    routePoints.add(point);
                }
            }
        } else {
            routePoints = null;
        }
        route.setPointList(routePoints);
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

    private List<Point> filterPointByType(String type, List<Point> points) {
        List<ElementContent> contents;
        if (TextUtils.isEmpty(type) || points == null || points.isEmpty()) {
            return null;
        }
        List<Point> newPoints = new ArrayList<>();
        for (Point item : points) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newPoints.add(item);
                    }
                }
            }
        }
        return newPoints;
    }

    private Point filterPointById(String id, List<Point> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (Point item : points) {
                if (item != null && id.equals(item.getExternalId())) {
                    return item;
                }
            }
        }
        return null;
    }

    private Path filterRouteById(String id, List<Path> points) {
        if (!TextUtils.isEmpty(id) && points != null && !points.isEmpty()) {
            for (Path item : points) {
                if (item != null && id.equals(item.getExternalId())) {
                    return item;
                }
            }
        }
        return null;
    }

    private List<Path> filterPathByType(String type, List<Path> paths) {
        List<ElementContent> contents;
        if (TextUtils.isEmpty(type) || paths == null || paths.isEmpty()) {
            return null;
        }
        List<Path> newPoints = new ArrayList<>();
        for (Path item : paths) {
            if (item != null && (contents = item.getContentList()) != null) {
                for (ElementContent itemContent : contents) {
                    if (itemContent != null && type.equals(itemContent.getCode())) {
                        newPoints.add(item);
                    }
                }
            }
        }
        return newPoints;
    }
}
