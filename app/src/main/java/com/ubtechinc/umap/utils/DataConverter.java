package com.ubtechinc.umap.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.ElementContent;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.MapInfo0;
import com.ubtechinc.umap.data.MapJsonFileData;
import com.ubtechinc.umap.data.MapJsonPoint;
import com.ubtechinc.umap.data.MapJsonRelateId;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.PointContentItem;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.data.ZoneContentItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DataConverter {
    public static UMapData.MetaData mapInfoToUMapMeta(MapInfo0 mapInfo) {
        if (mapInfo == null) {
            return null;
        }
        UMapData.MetaData metaData = new UMapData.MetaData();
        metaData.setWidth(mapInfo.getWidth());
        metaData.setHeight(mapInfo.getHeight());
        metaData.setResolution(mapInfo.getResolution());
        metaData.setModifyTime(mapInfo.getModifyTime());
        metaData.setNegate(mapInfo.getNegate());
        metaData.setFreeThresh(mapInfo.getFreeThresh());
        metaData.setOccupied_thresh(mapInfo.getOccupied_thresh());
        metaData.setOrigin(mapInfo.getOrigin());
        return metaData;
    }

    public static UMapData.MetaData logicMapInfoToUMapMeta(UMapData.MetaData metaData, MapInfo mapInfo) {
        if (mapInfo == null) {
            return null;
        }
        if (metaData == null) {
            metaData = new UMapData.MetaData();
        }
        metaData.setWidth(mapInfo.getWidth());
        metaData.setHeight(mapInfo.getHeight());
        metaData.setResolution(mapInfo.getResolution());
        metaData.setModifyTime(DateUtils.generateMapModifyTime());
        metaData.setOrigin(mapInfo.getOrigin());
        return metaData;
    }

    public static MapInfo0 uMapMetaToMapInfo(UMapData.MetaData metaData) {
        if (metaData == null) {
            return null;
        }
        MapInfo0 mapInfo = new MapInfo0();
        mapInfo.setWidth(metaData.getWidth());
        mapInfo.setHeight(metaData.getHeight());
        mapInfo.setResolution(metaData.getResolution());
        mapInfo.setModifyTime(metaData.getModifyTime());
        mapInfo.setNegate(metaData.getNegate());
        mapInfo.setFreeThresh(metaData.getFreeThresh());
        mapInfo.setOccupied_thresh(metaData.getOccupied_thresh());
        mapInfo.setOrigin(metaData.getOrigin());
        return mapInfo;
    }

    public static MapInfo uMapInfoToLogicMapInfo(MapInfo mapInfo, UMapData.MetaData metaData) {
        if (metaData == null) {
            return null;
        }
        if (mapInfo == null) {
            mapInfo = new MapInfo();
        }
        mapInfo.setWidth(metaData.getWidth());
        mapInfo.setHeight(metaData.getHeight());
        mapInfo.setResolution(metaData.getResolution());
        mapInfo.setOrigin(metaData.getOrigin());
        return mapInfo;
    }

    public static LogicMapInfo mapInfoToLogicMapInfo(MapInfo0 mapInfo) {
        if (mapInfo == null) {
            return null;
        }
        LogicMapInfo logicMapInfo = new LogicMapInfo(mapInfo.getId(), mapInfo.getMapId(), mapInfo.getMapFile(), mapInfo.getMapStatus(), mapInfo.getNickname(), mapInfo.getMapParam(), mapInfo.getFloorNum(), mapInfo.getOwnerId());
        logicMapInfo.setId(mapInfo.getId());
        logicMapInfo.setMapId(mapInfo.getMapId());
        logicMapInfo.setMapFile(mapInfo.getMapFile());
        logicMapInfo.setMapStatus(mapInfo.getMapStatus());
        logicMapInfo.setNickname(mapInfo.getNickname());
        logicMapInfo.setMapParam(mapInfo.getMapParam());
        logicMapInfo.setFloorNum(mapInfo.getFloorNum());
        logicMapInfo.setOwnerId(mapInfo.getOwnerId());
        logicMapInfo.setPermanent(mapInfo.getPermanent());
        return logicMapInfo;
    }

    public static MapInfo0 logicMapInfoToMapInfo(LogicMapInfo logicMapInfo) {
        return logicMapInfoToMapInfo(logicMapInfo, null);
    }

    public static MapInfo0 logicMapInfoToMapInfo(LogicMapInfo logicMapInfo, MapInfo0 mapInfo) {
        if (logicMapInfo == null) {
            return null;
        }
        if (mapInfo == null) {
            mapInfo = new MapInfo0();
        }
        mapInfo.setId(logicMapInfo.getId());
        mapInfo.setMapId(logicMapInfo.getMapId());
        mapInfo.setMapFile(logicMapInfo.getMapFile());
        mapInfo.setMapStatus(logicMapInfo.getMapStatus());
        mapInfo.setNickname(logicMapInfo.getNickname());
        mapInfo.setMapParam(logicMapInfo.getMapParam());
        mapInfo.setFloorNum(logicMapInfo.getFloorNum());
        mapInfo.setOwnerId(logicMapInfo.getOwnerId());
        mapInfo.setPermanent(logicMapInfo.getPermanent());
        return mapInfo;
    }

    public static List<QrcodePoint> uMapQrCodesToQrCodes(List<UMapData.QrCode> upoints) {
        if (upoints == null || upoints.isEmpty()) {
            return null;
        }
        int size = upoints.size();
        List<QrcodePoint> points = new ArrayList<>(size);
        for (UMapData.QrCode item : upoints) {
            if (item != null) {
                QrcodePoint point = new QrcodePoint();
                point.setId(item.getId());
                point.setKeyFrameIndex(item.getKeyFrame_index());
                point.setOffestX(item.getOffest_x());
                point.setOffestY(item.getOffest_y());
                point.setOffsetTheta(item.getOffset_theta());
                point.setX(item.getX());
                point.setY(item.getY());
                point.setTheta(item.getTheta());
                points.add(point);
            }
        }
        return points;
    }

    public static List<UMapData.QrCode> qrCodesToUMapQrCodes(List<QrcodePoint> qrcodes) {
        if (qrcodes == null || qrcodes.isEmpty()) {
            return null;
        }
        int size = qrcodes.size();
        List<UMapData.QrCode> points = new ArrayList<>(size);
        for (QrcodePoint item : qrcodes) {
            if (item != null) {
                UMapData.QrCode point = new UMapData.QrCode();
                point.setId(item.getId());
                point.setKeyFrame_index(item.getKeyFrameIndex());
                point.setOffest_x(item.getOffestX());
                point.setOffest_y(item.getOffestY());
                point.setOffset_theta(item.getOffsetTheta());
                point.setX(item.getX());
                point.setY(item.getY());
                point.setTheta(item.getTheta());
                points.add(point);
            }
        }
        return points;
    }

    public static List<LogicMapPoint> uMapPointsToLogicMapPoints(List<UMapData.Point> upoints) {
        if (upoints == null || upoints.isEmpty()) {
            return null;
        }
        int size = upoints.size();
        List<LogicMapPoint> newPoints = new ArrayList<>(size);
        for (UMapData.Point item : upoints) {
            if (item != null) {
                LogicMapPoint point = new LogicMapPoint(0, item.getId(), null, null, null, (float) item.getX(), (float) item.getY(), (float) item.getTheta(), 0, 0, null);
                newPoints.add(point);
            }
        }
        return newPoints;
    }

    public static List<UMapData.Point> pointsToUMapPoints(List<LogicMapPoint> points) {
        if (points == null || points.isEmpty()) {
            return null;
        }
        int size = points.size();
        List<UMapData.Point> newPoints = new ArrayList<>(size);
        for (LogicMapPoint item : points) {
            if (item != null) {
                UMapData.Point point = new UMapData.Point();
                point.setId(item.getPointId());
                point.setX(item.getX());
                point.setY(item.getY());
                point.setTheta(item.getTheta());
                newPoints.add(point);
            }
        }
        return newPoints;
    }

    public static void updatePointsByUMapData(List<LogicMapPoint> points, UMapData uMapData) {
        List<UMapData.Point> uMapPoints;
        LogicMapPoint point;
        if (points == null || points.isEmpty() || uMapData == null || (uMapPoints = uMapData.getPoints()) == null || uMapPoints.isEmpty()) {
            return;
        }
        Map<String, LogicMapPoint> maps = new ArrayMap<>(points.size());
        for (LogicMapPoint logicMapPoint : points) {
            if (logicMapPoint != null) {
                maps.put(logicMapPoint.getPointId(), logicMapPoint);
            }
        }
        for (UMapData.Point uPoint : uMapPoints) {
            if (uPoint != null) {
                String pointId = uPoint.getId();
                if (!TextUtils.isEmpty(pointId) && (point = maps.get(pointId)) != null) {
                    point.setX((float) uPoint.getX());
                    point.setY((float) uPoint.getY());
                    point.setTheta((float) uPoint.getTheta());
                }
            }
        }
    }

    public static void updatePointByUMapData(LogicMapPoint point, UMapData uMapData) {
        List<UMapData.Point> uMapPoints;
        if (point == null || uMapData == null || (uMapPoints = uMapData.getPoints()) == null || uMapPoints.isEmpty()) {
            return;
        }
        for (UMapData.Point uPoint : uMapPoints) {
            if (uPoint != null) {
                String pointId = uPoint.getId();
                if (!TextUtils.isEmpty(pointId) && pointId.equals(point.getPointId())) {
                    point.setX((float) uPoint.getX());
                    point.setY((float) uPoint.getY());
                    point.setTheta((float) uPoint.getTheta());
                }
            }
        }
    }

    public static void updateQrCodesByUMapData(List<QrcodePoint> datas, UMapData uMapData) {
        List<UMapData.QrCode> uMapDatas;
        QrcodePoint data;
        if (datas == null || datas.isEmpty() || uMapData == null || (uMapDatas = uMapData.getQrCodes()) == null || uMapDatas.isEmpty()) {
            return;
        }
        Map<String, QrcodePoint> maps = new ArrayMap<>(datas.size());
        for (QrcodePoint point : datas) {
            if (point != null) {
                maps.put(point.getId(), point);
            }
        }
        for (UMapData.QrCode uData : uMapDatas) {
            if (uData != null) {
                String pointId = uData.getId();
                if (!TextUtils.isEmpty(pointId) && (data = maps.get(pointId)) != null) {
                    data.setX((float) uData.getX());
                    data.setY((float) uData.getY());
                    data.setTheta((float) uData.getTheta());
                    data.setOffestX((float) uData.getOffest_x());
                    data.setOffestY((float) uData.getOffest_y());
                    data.setOffsetTheta((float) uData.getOffset_theta());
                    data.setKeyFrameIndex(uData.getKeyFrame_index());
                }
            }
        }
    }

    public static List<VirtualPathLine> updateTracksByUMapData(List<VirtualPathLine> datas, UMapData uMapData) {
        if (uMapData == null) {
            return null;
        }
        return uMapData.getTracks();
    }

    public static List<VirtualWallLine> updateVirtualWallsByUMapData(List<VirtualWallLine> datas, UMapData uMapData) {
        if (uMapData == null) {
            return null;
        }
        return uMapData.getVirtualWalls();
    }

    public static List<Zone> updateZonesByUMapData(List<Zone> datas, UMapData uMapData) {
        if (uMapData == null) {
            return null;
        }
        return uMapData.getZones();
    }

    public static UMapData mapFileDataToUMapData(UMapData uMapData, MapFileData mapData, int[][] mapImgData) {
        if (mapData == null) {
            return uMapData;
        }
        if (uMapData == null) {
            uMapData = new UMapData();
        }
        if (mapData != null) {
            MapInfo mapInfo = mapData.getMapInfo();
            if (mapInfo != null && mapImgData != null && mapImgData.length > 0) {
                uMapData.setMapdata(mapImgData);
            }
            Map<String, Point> pointMap = mapData.getPointMap();
            uMapData.setQrCodes(toUMapQrCodes(MapDataUtils.getPointByType("qrcode", mapData.getPointList())));
            List<Path> tracks = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_PATH, mapData.getPathList());
            uMapData.setTracks(toUMapTracks(tracks, pointMap));
            List<Path> virtualWalls = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_WALL, mapData.getPathList());
            uMapData.setVirtualWalls(toUMapVirtualWalls(virtualWalls, pointMap));
        }
        return uMapData;
    }

    public static MapJsonFileData mapFileDataToMapJsonFileData(MapJsonFileData mapJsonFileData, MapFileData mapData) {
        if (mapData == null) {
            return mapJsonFileData;
        }
        if (mapJsonFileData == null) {
            mapJsonFileData = new MapJsonFileData();
        }
        if (mapData != null) {
            Map<String, Point> pointMap = mapData.getPointMap();
            mapJsonFileData.setAllPoints(toMapJsonPoints(mapData.getPointList()));
            List<Point> qrCodes = MapDataUtils.getPointByType("qrcode", mapData.getPointList());
            mapJsonFileData.setTag_points(toMapJsonQrCodeRelateIds(qrCodes));
            List<Path> tracks = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_PATH, mapData.getPathList());
            mapJsonFileData.setVirtual_paths(toMapJsonRelateIds(tracks));
            List<Path> virtualWalls = MapDataUtils.getPathByType(MapElementType.LINE_VIRTUAL_WALL, mapData.getPathList());
            mapJsonFileData.setVirtual_walls(toMapJsonRelateIds(virtualWalls));
            List<com.ubtechinc.umap.data.Zone> zones = mapData.getZoneList();
            mapJsonFileData.setZones(toMapJsonZones(zones, pointMap));
        }
        return mapJsonFileData;
    }

    public static List<UMapData.QrCode> toUMapQrCodes(List<Point> points) {
        if (points == null || points.isEmpty()) {
            return null;
        }
        List<UMapData.QrCode> qrCodes = new ArrayList<>();
        Gson gson = new Gson();
        for (Point item : points) {
            if (item != null) {
                UMapData.QrCode qrCode = new UMapData.QrCode();
                String id = item.getExternalId();
                if (TextUtils.isEmpty(id)) {
                    id = item.getName();
                }
                qrCode.setId(id);
                Point.Position position = item.getPosition();
                if (position != null) {
                    qrCode.setX(position.getX());
                    qrCode.setY(position.getY());
                }
                Point.Attitude attitude = item.getAttitude();
                if (attitude != null) {
                    double z = attitude.getYaw();
                    qrCode.setTheta(z);
                }
                PointContentItem.OriginCoordinate originCoordinate = MapDataUtils.getPointOriginCoordinate(item, null, gson);
                if (originCoordinate != null) {
                    qrCode.setKeyFrame_index(originCoordinate.getKeyFrame_index());
                    qrCode.setOffset_theta(originCoordinate.getOffset_theta());
                    qrCode.setOffest_y(originCoordinate.getOffset_y());
                    qrCode.setOffest_x(originCoordinate.getOffset_x());
                } else {
                    qrCode.setKeyFrame_index(-1);
                    qrCode.setOffset_theta(0.0d);
                    qrCode.setOffest_y(0.0d);
                    qrCode.setOffest_x(0.0d);
                }
                qrCodes.add(qrCode);
            }
        }
        return qrCodes;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine> toUMapTracks(java.util.List<com.ubtechinc.umap.data.Path> r17, java.util.Map<java.lang.String, com.ubtechinc.umap.data.Point> r18) {
        /*
            r0 = r18
            r1 = 0
            if (r17 == 0) goto L9f
            boolean r2 = r17.isEmpty()
            if (r2 == 0) goto Ld
            goto L9f
        Ld:
            if (r0 == 0) goto L9e
            boolean r2 = r18.isEmpty()
            if (r2 == 0) goto L17
            goto L9e
        L17:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r17.iterator()
        L20:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9d
            java.lang.Object r3 = r2.next()
            com.ubtechinc.umap.data.Path r3 = (com.ubtechinc.umap.data.Path) r3
            if (r3 != 0) goto L2f
            goto L20
        L2f:
            java.util.List r4 = r3.getPointList()
            if (r4 == 0) goto L99
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3c
            goto L20
        L3c:
            com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine r5 = new com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine
            r5.<init>()
            java.lang.String r6 = "line"
            r5.setType(r6)
            int r6 = r4.size()
            int r7 = r6 * 2
            float[] r7 = new float[r7]
            r8 = 0
            r9 = 0
            r8 = 0
        L51:
            if (r8 >= r6) goto L8f
            java.lang.Object r10 = r4.get(r8)
            com.ubtechinc.umap.data.Element r10 = (com.ubtechinc.umap.data.Element) r10
            if (r10 != 0) goto L5c
            goto L6f
        L5c:
            java.lang.String r11 = r10.getExternalId()
            java.lang.Object r12 = r0.get(r11)
            com.ubtechinc.umap.data.Point r12 = (com.ubtechinc.umap.data.Point) r12
            if (r12 != 0) goto L69
            goto L6f
        L69:
            com.ubtechinc.umap.data.Point$Position r13 = r12.getPosition()
            if (r12 != 0) goto L73
        L6f:
            r15 = r2
            r16 = r3
            goto L89
        L73:
            int r14 = r9 + 1
            r15 = r2
            r16 = r3
            double r2 = r13.getX()
            float r2 = (float) r2
            r7[r9] = r2
            int r2 = r14 + 1
            r9 = r2
            double r2 = r13.getY()
            float r2 = (float) r2
            r7[r14] = r2
        L89:
            int r8 = r8 + 1
            r2 = r15
            r3 = r16
            goto L51
        L8f:
            r15 = r2
            r16 = r3
            r5.setData(r7)
            r1.add(r5)
            goto L20
        L99:
            r15 = r2
            r16 = r3
            goto L20
        L9d:
            return r1
        L9e:
            return r1
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.utils.DataConverter.toUMapTracks(java.util.List, java.util.Map):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine> toUMapVirtualWalls(java.util.List<com.ubtechinc.umap.data.Path> r17, java.util.Map<java.lang.String, com.ubtechinc.umap.data.Point> r18) {
        /*
            r0 = r18
            r1 = 0
            if (r17 == 0) goto L9f
            boolean r2 = r17.isEmpty()
            if (r2 == 0) goto Ld
            goto L9f
        Ld:
            if (r0 == 0) goto L9e
            boolean r2 = r18.isEmpty()
            if (r2 == 0) goto L17
            goto L9e
        L17:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r17.iterator()
        L20:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9d
            java.lang.Object r3 = r2.next()
            com.ubtechinc.umap.data.Path r3 = (com.ubtechinc.umap.data.Path) r3
            if (r3 != 0) goto L2f
            goto L20
        L2f:
            java.util.List r4 = r3.getPointList()
            if (r4 == 0) goto L99
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3c
            goto L20
        L3c:
            com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine r5 = new com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine
            r5.<init>()
            java.lang.String r6 = "line"
            r5.setType(r6)
            int r6 = r4.size()
            int r7 = r6 * 2
            float[] r7 = new float[r7]
            r8 = 0
            r9 = 0
            r8 = 0
        L51:
            if (r8 >= r6) goto L8f
            java.lang.Object r10 = r4.get(r8)
            com.ubtechinc.umap.data.Element r10 = (com.ubtechinc.umap.data.Element) r10
            if (r10 != 0) goto L5c
            goto L6f
        L5c:
            java.lang.String r11 = r10.getExternalId()
            java.lang.Object r12 = r0.get(r11)
            com.ubtechinc.umap.data.Point r12 = (com.ubtechinc.umap.data.Point) r12
            if (r12 != 0) goto L69
            goto L6f
        L69:
            com.ubtechinc.umap.data.Point$Position r13 = r12.getPosition()
            if (r12 != 0) goto L73
        L6f:
            r15 = r2
            r16 = r3
            goto L89
        L73:
            int r14 = r9 + 1
            r15 = r2
            r16 = r3
            double r2 = r13.getX()
            float r2 = (float) r2
            r7[r9] = r2
            int r2 = r14 + 1
            r9 = r2
            double r2 = r13.getY()
            float r2 = (float) r2
            r7[r14] = r2
        L89:
            int r8 = r8 + 1
            r2 = r15
            r3 = r16
            goto L51
        L8f:
            r15 = r2
            r16 = r3
            r5.setData(r7)
            r1.add(r5)
            goto L20
        L99:
            r15 = r2
            r16 = r3
            goto L20
        L9d:
            return r1
        L9e:
            return r1
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.utils.DataConverter.toUMapVirtualWalls(java.util.List, java.util.Map):java.util.List");
    }

    public static List<MapJsonPoint> toMapJsonPoints(List<Point> points) {
        if (points == null || points.isEmpty()) {
            return null;
        }
        List<MapJsonPoint> datas = new ArrayList<>();
        Gson gson = new Gson();
        for (Point item : points) {
            if (item != null) {
                MapJsonPoint jsonPoint = new MapJsonPoint();
                jsonPoint.setPoint_id(item.getExternalId());
                Point.Position position = item.getPosition();
                if (position != null) {
                    jsonPoint.setX(position.getX());
                    jsonPoint.setY(position.getY());
                }
                Point.Attitude attitude = item.getAttitude();
                if (attitude != null) {
                    double z = attitude.getYaw();
                    jsonPoint.setTheta(z);
                }
                PointContentItem.OriginCoordinate originCoordinate = MapDataUtils.getPointOriginCoordinate(item, null, gson);
                if (originCoordinate != null) {
                    jsonPoint.setKeyFrame_index(originCoordinate.getKeyFrame_index());
                    jsonPoint.setOffset_theta(originCoordinate.getOffset_theta());
                    jsonPoint.setOffset_y(originCoordinate.getOffset_y());
                    jsonPoint.setOffset_x(originCoordinate.getOffset_x());
                } else {
                    jsonPoint.setKeyFrame_index(-1);
                    jsonPoint.setOffset_theta(0.0d);
                    jsonPoint.setOffset_y(0.0d);
                    jsonPoint.setOffset_x(0.0d);
                }
                datas.add(jsonPoint);
            }
        }
        return datas;
    }

    public static List<Zone> toMapJsonZones(List<com.ubtechinc.umap.data.Zone> zones, Map<String, Point> pointMap) {
        List<Element> pointList;
        List<ElementContent> contentList;
        if (zones == null || zones.isEmpty() || pointMap == null || pointMap.isEmpty()) {
            return null;
        }
        List<Zone> datas = new ArrayList<>();
        Gson gson = new Gson();
        for (com.ubtechinc.umap.data.Zone item : zones) {
            if (item != null && (pointList = item.getPointList()) != null && !pointList.isEmpty() && (contentList = item.getContentList()) != null && !contentList.isEmpty()) {
                String type = null;
                ZoneContentItem zoneContentItem = null;
                Iterator<ElementContent> it = contentList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ElementContent elementContent = it.next();
                    if (contentList != null) {
                        String type2 = elementContent.getCode();
                        if (!TextUtils.isEmpty(type2)) {
                            String jsonStr = elementContent.getContent();
                            if (!TextUtils.isEmpty(jsonStr)) {
                                try {
                                    zoneContentItem = (ZoneContentItem) gson.fromJson(jsonStr, ZoneContentItem.class);
                                    type = type2;
                                } catch (Throwable e) {
                                    e.printStackTrace();
                                    type = type2;
                                }
                            } else {
                                type = type2;
                            }
                        } else {
                            type = type2;
                        }
                    }
                }
                Zone data = new Zone();
                data.setType(type);
                if (zoneContentItem != null) {
                    data.setSpeedLimit(zoneContentItem.getLimit_speed());
                } else {
                    data.setSpeedLimit(0.3f);
                }
                int l = pointList.size();
                double[] floats = new double[l * 2];
                int index = 0;
                for (int i = 0; i < l; i++) {
                    Element element = pointList.get(i);
                    if (element != null) {
                        String pointId = element.getExternalId();
                        Point point = pointMap.get(pointId);
                        if (point != null) {
                            Point.Position position = point.getPosition();
                            if (point != null) {
                                int index2 = index + 1;
                                floats[index] = position.getX();
                                index = index2 + 1;
                                floats[index2] = position.getY();
                            }
                        }
                    }
                }
                data.setData(floats);
                datas.add(data);
            }
        }
        return datas;
    }

    public static List<MapJsonRelateId> toMapJsonRelateIds(List<Path> paths) {
        List<Element> pointList;
        if (paths == null || paths.isEmpty()) {
            return null;
        }
        List<MapJsonRelateId> datas = new ArrayList<>();
        for (Path item : paths) {
            if (item != null && (pointList = item.getPointList()) != null && !pointList.isEmpty()) {
                MapJsonRelateId data = new MapJsonRelateId();
                data.setType(MapElementType.LINE_UMAP);
                int l = pointList.size();
                String[] ids = new String[l];
                int index = 0;
                for (int i = 0; i < l; i++) {
                    Element element = pointList.get(i);
                    if (element != null) {
                        String pointId = element.getExternalId();
                        ids[index] = pointId;
                        index++;
                    }
                }
                data.setData(ids);
                datas.add(data);
            }
        }
        return datas;
    }

    public static String[] toMapJsonQrCodeRelateIds(List<Point> points) {
        int l = points == null ? 0 : points.size();
        if (l < 1) {
            return null;
        }
        String[] datas = new String[l];
        int index = 0;
        for (int i = 0; i < l; i++) {
            Point item = points.get(i);
            if (item != null) {
                String pointId = item.getExternalId();
                if (TextUtils.isEmpty(pointId)) {
                    pointId = item.getName();
                }
                datas[index] = pointId;
                index++;
            }
        }
        return datas;
    }

    public static List<MapJsonPoint> uMapPointsToMapJsonPoints(List<UMapData.Point> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        int size = datas.size();
        List<MapJsonPoint> newPoints = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            UMapData.Point item = datas.get(i);
            if (item != null) {
                MapJsonPoint point = new MapJsonPoint();
                point.setPoint_id(item.getId());
                point.setX(item.getX());
                point.setY(item.getY());
                point.setTheta(item.getTheta());
                point.setKeyFrame_index(item.getKeyFrameIndex());
                point.setOffset_y(item.getOffestY());
                point.setOffset_x(item.getOffsetX());
                point.setOffset_theta(item.getOffsetTheta());
                newPoints.add(point);
            }
        }
        return newPoints;
    }

    public static List<MapJsonPoint> uMapQrCodesToMapJsonPoints(List<UMapData.QrCode> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        int size = datas.size();
        List<MapJsonPoint> newPoints = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            UMapData.QrCode item = datas.get(i);
            if (item != null) {
                MapJsonPoint point = new MapJsonPoint();
                point.setPoint_id(item.getId());
                point.setX(item.getX());
                point.setY(item.getY());
                point.setTheta(item.getTheta());
                point.setKeyFrame_index(item.getKeyFrame_index());
                point.setOffset_y(item.getOffest_y());
                point.setOffset_x(item.getOffest_x());
                newPoints.add(point);
            }
        }
        return newPoints;
    }
}
