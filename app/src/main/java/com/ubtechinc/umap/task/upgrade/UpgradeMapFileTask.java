package com.ubtechinc.umap.task.upgrade;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.ElementContent;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.Line;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapIdJsonFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.MapJsonFileData;
import com.ubtechinc.umap.data.OldMapIdJsonFileData;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.PointContentItem;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.data.Zone;
import com.ubtechinc.umap.data.ZoneContentItem;
import com.ubtechinc.umap.request.UpgradeSingleRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.read.MapJsonFileReader;
import com.ubtechinc.umap.task.read.UMapFileReader;
import com.ubtechinc.umap.task.upload.UMapUploadTask;
import com.ubtechinc.umap.task.write.MapIdJsonFileWriter;
import com.ubtechinc.umap.task.write.MapJsonFileWriter;
import com.ubtechinc.umap.task.write.MapWriteTask;
import com.ubtechinc.umap.utils.DataConverter;
import com.ubtechinc.umap.utils.MapDataUtils;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.MapUUID;
import com.ubtechinc.umap.utils.UMapUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeMapFileTask extends BaseUMapTask<UpgradeSingleRequest, BaseResponse<UpgradeSingleRequest, MapFileData>> {
    final String TAG = "UpgradeFileTask";
    Gson gson = new Gson();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 6;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        super.cancel();
        return true;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0322 A[Catch: all -> 0x0330, TRY_LEAVE, TryCatch #6 {all -> 0x0330, blocks: (B:123:0x0315, B:124:0x0322), top: B:169:0x0304 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021b  */
    /* JADX WARN: Type inference failed for: r0v46, types: [com.google.gson.Gson] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.BaseResponse<com.ubtechinc.umap.request.UpgradeSingleRequest, com.ubtechinc.umap.data.MapFileData> run() {
        /*
            Method dump skipped, instruction units count: 935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask.run():com.ubtechinc.umap.response.BaseResponse");
    }

    private BaseResponse<UpgradeSingleRequest, MapFileData> writeToFileAndUpload(String mapId, File mapFolder, MapFileData fileData, boolean isByNewVersionFixId, BaseResponse<UpgradeSingleRequest, MapFileData> response) {
        if (fileData == null) {
            return response;
        }
        MapWriteTask mapWriteFileTask = new MapWriteTask();
        WriteRequest writeRequest = new WriteRequest.Builder().setMapId(mapId).setMapFileData(fileData).setTimeout(180000L).setRetryTimes(3).build(false);
        mapWriteFileTask.setRequest(writeRequest);
        BaseResponse writeResponse = mapWriteFileTask.run();
        if (writeResponse == null || !writeResponse.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: upgrade write file fail");
            response.setCode(writeResponse == null ? UMapCode.ERR_WRITE_U_MAP : writeResponse.getCode());
            if (writeResponse != null) {
                response.setOriginCode(writeResponse.getOriginCode());
            }
            return response;
        }
        MapInfo mapInfo = fileData.getMapInfo();
        int ownerId = mapInfo == null ? 0 : mapInfo.getOwnerId();
        boolean hadTarGz = false;
        if (((UpgradeSingleRequest) this.request).isAutoUploadToRobot()) {
            UploadRequest uploadRequest = new UploadRequest.Builder().setMapId(mapId).setOwnerId(ownerId).setUsingMap(false).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
            UMapUploadTask uploadTask = new UMapUploadTask(new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask.2
                @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                public void onProgressChange(UploadRequest request, float process) {
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onStart() {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: upgrade upload start");
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onSuccess(BaseResponse<UploadRequest, Boolean> response2) {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: upgrade upload onSuccess");
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onFail(CodeException exception) {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: upgrade upload onFail");
                }
            });
            uploadTask.setRequest(uploadRequest);
            BaseResponse uploadResponse = uploadTask.run();
            if (uploadResponse == null || !uploadResponse.isSuccess()) {
                LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: upgrade write file fail");
                response.setCode(uploadResponse == null ? 2002 : uploadResponse.getCode());
                if (uploadResponse != null) {
                    response.setOriginCode(uploadResponse.getOriginCode());
                }
                return response;
            }
            hadTarGz = true;
        }
        response.setHadAutoUpgraded(true);
        if (((UpgradeSingleRequest) this.request).isReadMd5()) {
            response.setMapZipMd5(UMapUtils.readMapZipMd5(mapId, mapFolder, !hadTarGz));
        }
        return response;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private MapFileData toNewMapFileData(Context context, String mapId, File mapFolder, File mapIdJsonFile, String mapIdJsonFileStr) {
        List<Path> paths;
        int size;
        MapFileData fileData = null;
        Gson gson = new Gson();
        try {
            OldMapIdJsonFileData oldFileData = (OldMapIdJsonFileData) gson.fromJson(mapIdJsonFileStr, OldMapIdJsonFileData.class);
            new UMapFileReader();
            MapJsonFileReader mapJsonFileReader = new MapJsonFileReader();
            MapJsonFileData mapJsonFileData = mapJsonFileReader.read(mapFolder, mapId);
            if (mapJsonFileData == null) {
                return null;
            }
            Map<String, UMapData.Point> uMapPointMap = new ArrayMap<>();
            Map<String, UMapData.QrCode> uMapQrcodeMap = new ArrayMap<>();
            List<UMapData.Point> uMapPoints = mapJsonFileData.getPoints();
            List<UMapData.QrCode> uMapQrcoddes = mapJsonFileData.getQrCodes();
            if (uMapPoints != null) {
                for (UMapData.Point item : uMapPoints) {
                    MapFileData fileData2 = fileData;
                    String id = item.getId();
                    if (TextUtils.isEmpty(id)) {
                        fileData = fileData2;
                    } else {
                        uMapPointMap.put(id, item);
                        fileData = fileData2;
                    }
                }
            }
            if (uMapQrcoddes != null) {
                for (UMapData.QrCode item2 : uMapQrcoddes) {
                    String id2 = item2.getId();
                    if (!TextUtils.isEmpty(id2)) {
                        uMapQrcodeMap.put(id2, item2);
                    }
                }
            }
            MapFileData fileData3 = new MapFileData();
            fileData3.setVersion(2);
            fileData3.setExternalId(mapId);
            UMapData.MetaData metaData = mapJsonFileData.getMetadata();
            fileData3.setModifyTime(System.currentTimeMillis());
            fileData3.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
            fileData3.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
            fileData3.getMapImgProviderPath();
            fileData3.getMapThumbnailProviderPath();
            MapInfo logicMapInfo = DataConverter.uMapInfoToLogicMapInfo(null, metaData);
            fileData3.setMapInfo(setMapInfoByOldMapInfo(logicMapInfo, oldFileData.getLogicMapInfo()));
            MapIdJsonFileData.PointObj pointObj = oldFileData.getPointObj();
            List<LogicMapPoint> oldPoints = pointObj == null ? null : pointObj.getList();
            List<Point> points = toPointsByOld(fileData3, oldPoints, uMapPointMap);
            List<Point> points2 = points == null ? new ArrayList<>() : points;
            fileData3.setPointList(points2);
            List<Point> qrcodePoints = toPointsByQrcodes(mapJsonFileData.getQrCodes(), uMapQrcodeMap);
            if (qrcodePoints != null) {
                points2.addAll(qrcodePoints);
            }
            Collection<? extends Path> tracks = toTracksByOldTracks(points2, mapJsonFileData.getTracks());
            List<Path> paths2 = new ArrayList<>();
            if (tracks != null) {
                paths = paths2;
                paths.addAll(tracks);
            } else {
                paths = paths2;
            }
            List<Path> virtualWalls = toVirtualWallsByOld(points2, mapJsonFileData.getVirtualWalls());
            if (virtualWalls != null) {
                paths.addAll(virtualWalls);
            }
            fileData3.setPathList(paths);
            List<Line> lines = new ArrayList<>();
            List<Zone> zones = toZonesByOld(points2, lines, mapJsonFileData.getZones());
            fileData3.setZoneList(zones);
            int size2 = points2 == null ? 0 : points2.size();
            Map<String, Point> pointMap = new ArrayMap<>(size2);
            if (size2 > 0) {
                int i = 0;
                while (i < size2) {
                    List<Point> points3 = points2;
                    Point point = points2.get(i);
                    if (point == null) {
                        size = size2;
                    } else {
                        size = size2;
                        String pointId = point.getExternalId();
                        if (!TextUtils.isEmpty(pointId)) {
                            pointMap.put(pointId, point);
                        }
                    }
                    i++;
                    size2 = size;
                    points2 = points3;
                }
            }
            fileData3.setPointMap(pointMap);
            return fileData3;
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    private MapFileData toNewMapFileDataV2(Context context, String mapId, File mapFolder, File mapIdJsonFile, String mapIdJsonFileStr) {
        MapFileData fileData = null;
        Gson gson = new Gson();
        try {
            fileData = (MapFileData) gson.fromJson(mapIdJsonFileStr, MapFileData.class);
            if (TextUtils.isEmpty(fileData.getExternalId())) {
                fileData.setExternalId(mapId);
            }
            fileData.fixIds();
            fileData.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
            fileData.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
            fileData.getMapImgProviderPath();
            fileData.getMapThumbnailProviderPath();
            MapDataUtils.buildMapDataMap(fileData);
            LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: read success");
        } catch (Throwable e) {
            e.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade: gson parse to obj with exception: " + e.getMessage());
        }
        return fileData;
    }

    private BaseResponse<UpgradeSingleRequest, MapFileData> writeToFileAndUploadV2(File mapFolder, String mapId, MapFileData fileData, BaseResponse<UpgradeSingleRequest, MapFileData> response) {
        WriteRequest writeRequest = new WriteRequest.Builder().setMapId(mapId).setMapFileData(fileData).setTimeout(180000L).setRetryTimes(3).build(false);
        UMapFileReader uMapFileReader = new UMapFileReader();
        UMapData uMapData = uMapFileReader.read(mapFolder, mapId);
        writeRequest.setUMapData(uMapData);
        MapJsonFileWriter mapJsonFileWriter = new MapJsonFileWriter();
        if (!mapJsonFileWriter.write(mapFolder, writeRequest)) {
            response.setCode(UMapCode.ERR_WRITE_U_MAP);
            LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2: write map.json file fail");
            return response;
        }
        fileData.setVersion(2);
        MapIdJsonFileWriter mapIdJsonFileWriter = new MapIdJsonFileWriter();
        if (!mapIdJsonFileWriter.write(mapFolder, writeRequest)) {
            response.setCode(UMapCode.ERR_WRITE_U_MAP);
            LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2： write mapid.json file fail");
            return response;
        }
        MapInfo mapInfo = fileData.getMapInfo();
        int ownerId = mapInfo == null ? 0 : mapInfo.getOwnerId();
        boolean hadTarGz = false;
        if (((UpgradeSingleRequest) this.request).isAutoUploadToRobot()) {
            UploadRequest uploadRequest = new UploadRequest.Builder().setMapId(mapId).setOwnerId(ownerId).setUsingMap(false).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
            UMapUploadTask uploadTask = new UMapUploadTask(new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask.3
                @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                public void onProgressChange(UploadRequest request, float process) {
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onStart() {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2:  upgrade upload start");
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onSuccess(BaseResponse<UploadRequest, Boolean> response2) {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2: upgrade upload onSuccess");
                }

                @Override // com.ubtechinc.umap.callback.IUMapCallback
                public void onFail(CodeException exception) {
                    LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2: upgrade upload onFail");
                }
            });
            uploadTask.setRequest(uploadRequest);
            BaseResponse uploadResponse = uploadTask.run();
            if (uploadResponse == null || !uploadResponse.isSuccess()) {
                LogUtils.d(UMapConst.TAG, " UpgradeFileTask upgrade writeToFileAndUploadV2: upgrade write file fail");
                response.setCode(uploadResponse == null ? 2002 : uploadResponse.getCode());
                if (uploadResponse != null) {
                    response.setOriginCode(uploadResponse.getOriginCode());
                }
                return response;
            }
            hadTarGz = true;
        }
        response.setHadAutoUpgraded(true);
        if (((UpgradeSingleRequest) this.request).isReadMd5()) {
            response.setMapZipMd5(UMapUtils.readMapZipMd5(mapId, mapFolder, !hadTarGz));
        }
        return response;
    }

    private MapInfo setMapInfoByOldMapInfo(MapInfo logicMapInfo, LogicMapInfo oldMapInfo) {
        if (oldMapInfo == null) {
            return logicMapInfo;
        }
        if (logicMapInfo == null) {
            logicMapInfo = new MapInfo();
        }
        logicMapInfo.setFloorNum(oldMapInfo.getFloorNum());
        logicMapInfo.setMapName(oldMapInfo.getNickname());
        logicMapInfo.setOwnerId(oldMapInfo.getOwnerId());
        return logicMapInfo;
    }

    private List<Point> toPointsByOld(MapFileData fileData, List<LogicMapPoint> oldPoints, Map<String, UMapData.Point> oldPointMap) {
        Group group;
        boolean oldPointMapEnable;
        int size;
        boolean isGroup;
        Iterator<LogicMapPoint> it;
        UMapData.Point uMapPoint;
        Map<String, UMapData.Point> map = oldPointMap;
        boolean oldPointMapEnable2 = false;
        int size2 = oldPoints == null ? 0 : oldPoints.size();
        List<Point> points = new ArrayList<>(size2);
        int size3 = 1;
        if (size2 < 1) {
            return points;
        }
        Map<String, Group> groupMap = new ArrayMap<>();
        List<Group> groups = new ArrayList<>();
        if (map != null && !oldPointMap.isEmpty()) {
            oldPointMapEnable2 = true;
        }
        Iterator<LogicMapPoint> it2 = oldPoints.iterator();
        while (it2.hasNext()) {
            LogicMapPoint item = it2.next();
            if (item != null) {
                String type = item.getPointType();
                boolean isGroup2 = MapElementType.GROUP.equals(type);
                Point point = null;
                if (isGroup2) {
                    oldPointMapEnable = oldPointMapEnable2;
                    size = size2;
                    isGroup = isGroup2;
                    it = it2;
                } else {
                    point = new Point();
                    String pointId = item.getPointId();
                    point.setExternalId(pointId);
                    point.setName(item.getNickname());
                    List<ElementContent> elementContents = new ArrayList<>(size3);
                    ElementContent elementContent = new ElementContent();
                    if (!oldPointMapEnable2 || (uMapPoint = map.get(pointId)) == null) {
                        oldPointMapEnable = oldPointMapEnable2;
                        size = size2;
                    } else {
                        PointContentItem pointContentItem = new PointContentItem();
                        PointContentItem.OriginCoordinate originCoordinate = new PointContentItem.OriginCoordinate();
                        originCoordinate.setKeyFrame_index(uMapPoint.getKeyFrameIndex());
                        oldPointMapEnable = oldPointMapEnable2;
                        size = size2;
                        originCoordinate.setOffset_theta(uMapPoint.getOffsetTheta());
                        originCoordinate.setOffset_x(uMapPoint.getOffsetX());
                        originCoordinate.setOffset_y(uMapPoint.getOffestY());
                        pointContentItem.setOriginCoordinate(originCoordinate);
                        elementContent.setContent(this.gson.toJson(pointContentItem));
                    }
                    elementContent.setCode(type);
                    elementContents.add(elementContent);
                    point.setContentList(elementContents);
                    Point.Position position = new Point.Position();
                    position.setX(item.getX());
                    position.setY(item.getY());
                    point.setPosition(position);
                    Point.Attitude attitude = new Point.Attitude();
                    isGroup = isGroup2;
                    it = it2;
                    attitude.setYaw(item.getTheta());
                    point.setAttitude(attitude);
                }
                String groupName = item.getGroupName();
                if (!TextUtils.isEmpty(groupName)) {
                    Group group2 = groupMap.get(groupName);
                    if (group2 == null) {
                        group2 = new Group();
                        group2.setExternalId(MapUUID.generateUUID());
                        group2.setName(groupName);
                        groupMap.put(groupName, group2);
                        groups.add(group2);
                    }
                    List<Element> elements = group2.getPointList();
                    if (elements == null) {
                        elements = new ArrayList();
                        group2.setPointList(elements);
                    }
                    if (point != null) {
                        point.setExternalGroupId(group2.getExternalId());
                        elements.add(point);
                    }
                }
                points.add(point);
                map = oldPointMap;
                size2 = size;
                it2 = it;
                oldPointMapEnable2 = oldPointMapEnable;
                size3 = 1;
            }
        }
        Map<String, Group> newGroupMap = new ArrayMap<>();
        for (Map.Entry<String, Group> entry : groupMap.entrySet()) {
            if (entry != null && (group = entry.getValue()) != null) {
                newGroupMap.put(group.getExternalId(), group);
            }
        }
        fileData.setGroupMap(newGroupMap);
        fileData.setGroupList(groups);
        return points;
    }

    private List<Point> toPointsByQrcodes(List<UMapData.QrCode> oldPoints, Map<String, UMapData.QrCode> oldPointMap) {
        Iterator<UMapData.QrCode> it;
        UMapData.QrCode uMapPoint;
        boolean oldPointMapEnable = false;
        int size = oldPoints == null ? 0 : oldPoints.size();
        List<Point> points = new ArrayList<>(size);
        int i = 1;
        if (size < 1) {
            return points;
        }
        if (oldPointMap != null && !oldPointMap.isEmpty()) {
            oldPointMapEnable = true;
        }
        Iterator<UMapData.QrCode> it2 = oldPoints.iterator();
        while (it2.hasNext()) {
            UMapData.QrCode item = it2.next();
            if (item != null) {
                Point point = new Point();
                String id = item.getId();
                if (TextUtils.isEmpty(id)) {
                    id = MapUUID.generateUUID();
                }
                String pointId = id;
                point.setExternalId(pointId);
                point.setName(id);
                List<ElementContent> elementContents = new ArrayList<>(i);
                ElementContent elementContent = new ElementContent();
                elementContent.setCode("qrcode");
                if (!oldPointMapEnable || (uMapPoint = oldPointMap.get(id)) == null) {
                    it = it2;
                } else {
                    PointContentItem pointContentItem = new PointContentItem();
                    PointContentItem.OriginCoordinate originCoordinate = new PointContentItem.OriginCoordinate();
                    originCoordinate.setKeyFrame_index(uMapPoint.getKeyFrame_index());
                    it = it2;
                    originCoordinate.setOffset_theta(uMapPoint.getOffset_theta());
                    originCoordinate.setOffset_x(uMapPoint.getOffest_x());
                    originCoordinate.setOffset_y(uMapPoint.getOffest_y());
                    pointContentItem.setOriginCoordinate(originCoordinate);
                    elementContent.setContent(this.gson.toJson(pointContentItem));
                }
                elementContents.add(elementContent);
                point.setContentList(elementContents);
                Point.Position position = new Point.Position();
                position.setX(item.getX());
                position.setY(item.getY());
                point.setPosition(position);
                Point.Attitude attitude = new Point.Attitude();
                attitude.setYaw(item.getTheta());
                point.setAttitude(attitude);
                points.add(point);
                it2 = it;
                i = 1;
            }
        }
        return points;
    }

    private List<Path> toTracksByOldTracks(List<Point> points, List<VirtualPathLine> oldPoints) {
        int size = oldPoints == null ? 0 : oldPoints.size();
        List<Path> paths = new ArrayList<>(size);
        int i = 1;
        if (size < 1) {
            return paths;
        }
        List<Point> newPoints = new ArrayList<>();
        Iterator<VirtualPathLine> it = oldPoints.iterator();
        while (it.hasNext()) {
            VirtualPathLine item = it.next();
            if (item != null) {
                float[] datas = item.getData();
                if (datas == null) {
                    i = 1;
                } else if (datas.length >= i) {
                    Path path = new Path();
                    path.setExternalId(MapUUID.generateUUID());
                    List<ElementContent> elementContents = new ArrayList<>(i);
                    ElementContent elementContent = new ElementContent();
                    elementContent.setCode(MapElementType.LINE_VIRTUAL_PATH);
                    elementContents.add(elementContent);
                    path.setContentList(elementContents);
                    List<Element> elements = new ArrayList<>();
                    int i2 = 0;
                    int l = datas.length;
                    while (i2 < l && i2 + 1 < l) {
                        Point point = new Point();
                        point.setExternalId(MapUUID.generateUUID());
                        List<ElementContent> pointContents = new ArrayList<>(i);
                        ElementContent pointContent = new ElementContent();
                        pointContent.setCode(MapElementType.NODE_POINT_TRACK);
                        pointContents.add(pointContent);
                        point.setContentList(pointContents);
                        Point.Position position = new Point.Position();
                        position.setX(datas[i2]);
                        position.setY(datas[i2 + 1]);
                        point.setPosition(position);
                        i2 += 2;
                        newPoints.add(point);
                        elements.add(point);
                        size = size;
                        it = it;
                        item = item;
                        i = 1;
                    }
                    path.setPointList(elements);
                    paths.add(path);
                    size = size;
                    it = it;
                    i = 1;
                }
            }
        }
        if (points != null) {
            points.addAll(newPoints);
        }
        return paths;
    }

    private List<Path> toVirtualWallsByOld(List<Point> points, List<VirtualWallLine> oldPoints) {
        int size = oldPoints == null ? 0 : oldPoints.size();
        List<Path> paths = new ArrayList<>(size);
        int i = 1;
        if (size < 1) {
            return paths;
        }
        List<Point> newPoints = new ArrayList<>();
        Iterator<VirtualWallLine> it = oldPoints.iterator();
        while (it.hasNext()) {
            VirtualWallLine item = it.next();
            if (item != null) {
                float[] datas = item.getData();
                if (datas == null) {
                    i = 1;
                } else if (datas.length >= i) {
                    Path path = new Path();
                    path.setExternalId(MapUUID.generateUUID());
                    List<ElementContent> elementContents = new ArrayList<>(i);
                    ElementContent elementContent = new ElementContent();
                    elementContent.setCode(MapElementType.LINE_VIRTUAL_WALL);
                    elementContents.add(elementContent);
                    path.setContentList(elementContents);
                    List<Element> elements = new ArrayList<>();
                    int i2 = 0;
                    int l = datas.length;
                    while (i2 < l && i2 + 1 < l) {
                        Point point = new Point();
                        point.setExternalId(MapUUID.generateUUID());
                        List<ElementContent> pointContents = new ArrayList<>(i);
                        ElementContent pointContent = new ElementContent();
                        pointContent.setCode(MapElementType.NODE_POINT_VIRTUAL_WALL);
                        pointContents.add(pointContent);
                        point.setContentList(pointContents);
                        Point.Position position = new Point.Position();
                        position.setX(datas[i2]);
                        position.setY(datas[i2 + 1]);
                        point.setPosition(position);
                        i2 += 2;
                        newPoints.add(point);
                        elements.add(point);
                        size = size;
                        it = it;
                        item = item;
                        i = 1;
                    }
                    path.setPointList(elements);
                    paths.add(path);
                    size = size;
                    it = it;
                    i = 1;
                }
            }
        }
        if (points != null) {
            points.addAll(newPoints);
        }
        return paths;
    }

    private List<Zone> toZonesByOld(List<Point> points, List<Line> lines, List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> oldPoints) {
        List<Line> newLines;
        int size = oldPoints == null ? 0 : oldPoints.size();
        List<Zone> zones = new ArrayList<>(size);
        int i = 1;
        if (size < 1) {
            return zones;
        }
        List<Point> newPoints = new ArrayList<>();
        List<Line> newLines2 = new ArrayList<>();
        Iterator<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> it = oldPoints.iterator();
        while (it.hasNext()) {
            com.ubtechinc.coreservice.robotcontrol.message.map.Zone item = it.next();
            if (item != null) {
                double[] datas = item.getData();
                if (datas == null) {
                    i = 1;
                } else if (datas.length >= 8) {
                    String type = item.getType();
                    if (!TextUtils.isEmpty(type)) {
                        Zone zone = new Zone();
                        zone.setExternalId(MapUUID.generateUUID());
                        List<ElementContent> elementContents = new ArrayList<>(i);
                        ElementContent elementContent = new ElementContent();
                        elementContent.setCode(type);
                        ZoneContentItem zoneContentItem = new ZoneContentItem();
                        zoneContentItem.setLimit_speed(0.3f);
                        elementContent.setContent(this.gson.toJson(zoneContentItem));
                        elementContents.add(elementContent);
                        zone.setContentList(elementContents);
                        List<Element> elements = new ArrayList<>();
                        int l = datas.length;
                        int size2 = size;
                        int size3 = 0;
                        while (true) {
                            if (size3 >= l) {
                                newLines = newLines2;
                                break;
                            }
                            newLines = newLines2;
                            if (size3 + 1 >= l) {
                                break;
                            }
                            Point point = new Point();
                            int l2 = l;
                            point.setExternalId(MapUUID.generateUUID());
                            Iterator<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> it2 = it;
                            List<ElementContent> pointContents = new ArrayList<>(1);
                            ElementContent pointContent = new ElementContent();
                            String code = MapElementType.NODE_POINT_SLOPE_ZONE;
                            if (MapElementType.ZONE_SLOPE.equals(type)) {
                                code = MapElementType.NODE_POINT_SLOPE_ZONE;
                            } else if (MapElementType.ZONE_SAFE.equals(type)) {
                                code = MapElementType.NODE_POINT_SAFE_ZONE;
                            } else if (MapElementType.ZONE_SLOW.equals(type)) {
                                code = MapElementType.NODE_POINT_SLOW_ZONE;
                            }
                            pointContent.setCode(code);
                            pointContents.add(pointContent);
                            point.setContentList(pointContents);
                            Point.Position position = new Point.Position();
                            position.setX(datas[size3]);
                            position.setY(datas[size3 + 1]);
                            point.setPosition(position);
                            size3 += 2;
                            newPoints.add(point);
                            elements.add(point);
                            newLines2 = newLines;
                            item = item;
                            l = l2;
                            it = it2;
                        }
                        zone.setPointList(elements);
                        zones.add(zone);
                        newLines2 = newLines;
                        size = size2;
                        it = it;
                        i = 1;
                    }
                }
            }
        }
        if (points != null) {
            points.addAll(newPoints);
        }
        return zones;
    }
}
