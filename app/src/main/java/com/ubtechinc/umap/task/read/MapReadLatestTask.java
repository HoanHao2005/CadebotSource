package com.ubtechinc.umap.task.read;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.LatestMapData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.MapJsonFileData;
import com.ubtechinc.umap.data.MapJsonPoint;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.download.UMapDownloadTask;
import com.ubtechinc.umap.utils.DataConverter;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapReadLatestTask extends BaseUMapTask<ReadRequest, BaseResponse<ReadRequest, LatestMapData>> {
    final String TAG = "MapReadLatestTask";
    Gson gson = new Gson();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 1;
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

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<ReadRequest, LatestMapData> run() {
        BaseResponse<ReadRequest, LatestMapData> response;
        String[] tagRelateIds;
        String[] tagRelateIds2;
        if (!isCanceled()) {
            setState(1);
            BaseResponse<ReadRequest, LatestMapData> response2 = new BaseResponse<>();
            response2.setOriginRequest((ReadRequest) this.request);
            Context context = UMapManager.getInstance().getContext();
            File mapFolder = null;
            String mapFolderPath = null;
            String customMapFilePath = ((ReadRequest) this.request).getCustomMapFilePath();
            if (!TextUtils.isEmpty(customMapFilePath)) {
                if (customMapFilePath.endsWith(UMapConst.MAP_SUFFIX)) {
                    if (ZipUtils.unTarGz(customMapFilePath, null).booleanValue()) {
                        mapFolderPath = FileUtils.getFolder(customMapFilePath);
                    }
                } else {
                    mapFolderPath = customMapFilePath;
                }
                if (!TextUtils.isEmpty(mapFolderPath)) {
                    mapFolder = new File(customMapFilePath);
                }
            }
            String mapId = ((ReadRequest) this.request).getMapId();
            if (TextUtils.isEmpty(mapId)) {
                response2.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run mapId is null or empty");
                return response2;
            }
            if (mapFolder == null || !mapFolder.exists()) {
                int resultCode = checkLocalFileSysValid();
                if (resultCode != 0) {
                    response2.setCode(resultCode);
                    LogUtils.d(UMapConst.TAG, " MapReadLatestTask run checkLocalFileSysValid is fail resultCode: " + resultCode);
                    return response2;
                }
                File mapsFolder = MapFileUtils.getMapsDir(context);
                mapFolder = new File(mapsFolder, mapId);
                if (mapFolder.exists() && mapFolder.isDirectory()) {
                    response = response2;
                } else {
                    File mapZipFile = new File(mapsFolder, MapFileUtils.getMapZipFileName(mapId));
                    if (!mapZipFile.exists()) {
                        setRunningConflictTask(true);
                        UMapDownloadTask downloadTask = new UMapDownloadTask(new IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.read.MapReadLatestTask.1
                            @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                            public void onProgressChange(DownloadRequest request, float process) {
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run download from robot process: " + process);
                            }

                            @Override // com.ubtechinc.umap.callback.IUMapCallback
                            public void onStart() {
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run download from robot start");
                            }

                            @Override // com.ubtechinc.umap.callback.IUMapCallback
                            public void onSuccess(BaseResponse<DownloadRequest, Boolean> response3) {
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run download from robot success");
                            }

                            @Override // com.ubtechinc.umap.callback.IUMapCallback
                            public void onFail(CodeException exception) {
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run download from robot fail with exception: " + exception.getStateMsg());
                            }
                        });
                        response = response2;
                        DownloadRequest downloadRequest = new DownloadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
                        downloadTask.setRequest(downloadRequest);
                        BaseResponse<DownloadRequest, Boolean> downloadResponse = downloadTask.run();
                        if (downloadResponse != null && downloadResponse.isSuccess()) {
                            File mapZipFile2 = new File(mapsFolder, MapFileUtils.getMapZipFileName(mapId));
                            if (!mapZipFile2.exists()) {
                                response.setCode(1003);
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run file not exists");
                                return response;
                            }
                            synchronized (LogicMapDataReadTask.class) {
                                if (ZipUtils.unTarGz(mapZipFile2.getAbsolutePath(), null).booleanValue()) {
                                    mapFolder = new File(mapsFolder, mapId);
                                    if (!mapFolder.exists()) {
                                        response.setCode(1003);
                                        LogUtils.d(UMapConst.TAG, " MapReadLatestTask run after uzip file not exists");
                                        return response;
                                    }
                                } else {
                                    response.setCode(1004);
                                    LogUtils.d(UMapConst.TAG, " MapReadLatestTask run after uzip fail");
                                    return response;
                                }
                            }
                        } else {
                            response.setCode(1003);
                            LogUtils.d(UMapConst.TAG, " MapReadLatestTask run file not exists");
                            return response;
                        }
                    } else {
                        response = response2;
                        synchronized (LogicMapDataReadTask.class) {
                            if (ZipUtils.unTarGz(mapZipFile.getAbsolutePath(), null).booleanValue()) {
                                mapFolder = new File(mapsFolder, mapId);
                                if (!mapFolder.exists()) {
                                    response.setCode(1003);
                                    LogUtils.d(UMapConst.TAG, " MapReadLatestTask run after uzip file not exists");
                                    return response;
                                }
                            } else {
                                response.setCode(1004);
                                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run after uzip fail");
                                return response;
                            }
                        }
                    }
                }
            } else {
                response = response2;
            }
            MapJsonFileReader mapJsonFileReader = new MapJsonFileReader();
            MapJsonFileData mapJsonFileData = mapJsonFileReader.read(mapFolder, mapId);
            if (mapJsonFileData == null) {
                response.setCode(1005);
                LogUtils.d(UMapConst.TAG, " MapReadLatestTask run read mapJsonFileData is fail");
                return response;
            }
            LatestMapData latestMapData = new LatestMapData();
            latestMapData.setExternalId(mapId);
            latestMapData.setMapImgPath(MapFileUtils.generateMapImagePath(context, mapId));
            latestMapData.setMapThumbnailPath(MapFileUtils.generateMapThumbnailPath(context, mapId));
            latestMapData.getMapImgProviderPath();
            latestMapData.getMapThumbnailProviderPath();
            MapInfo mapInfo = DataConverter.uMapInfoToLogicMapInfo(null, mapJsonFileData.getMetadata());
            latestMapData.setMapInfo(mapInfo);
            List<MapJsonPoint> allPoints = mapJsonFileData.getAllPoints();
            List<MapJsonPoint> qrCodes = null;
            boolean isNewVersion = false;
            if (allPoints == null || allPoints.isEmpty()) {
                allPoints = DataConverter.uMapPointsToMapJsonPoints(mapJsonFileData.getPoints());
                if (allPoints == null) {
                    allPoints = new ArrayList();
                }
                qrCodes = DataConverter.uMapQrCodesToMapJsonPoints(mapJsonFileData.getQrCodes());
                if (qrCodes != null && !qrCodes.isEmpty()) {
                    allPoints.addAll(qrCodes);
                }
            } else {
                isNewVersion = true;
            }
            Map<String, MapJsonPoint> pointMap = new ArrayMap<>();
            if (allPoints != null) {
                for (MapJsonPoint item : allPoints) {
                    MapJsonFileReader mapJsonFileReader2 = mapJsonFileReader;
                    if (item == null) {
                        mapJsonFileReader = mapJsonFileReader2;
                    } else {
                        pointMap.put(item.getPoint_id(), item);
                        mapJsonFileReader = mapJsonFileReader2;
                    }
                }
            }
            if (isNewVersion && (tagRelateIds = mapJsonFileData.getTag_points()) != null) {
                qrCodes = new ArrayList(tagRelateIds.length);
                int length = tagRelateIds.length;
                int i = 0;
                while (i < length) {
                    int i2 = length;
                    String item2 = tagRelateIds[i];
                    if (TextUtils.isEmpty(item2)) {
                        tagRelateIds2 = tagRelateIds;
                    } else {
                        tagRelateIds2 = tagRelateIds;
                        MapJsonPoint point = pointMap.get(item2);
                        if (point != null) {
                            qrCodes.add(point);
                        }
                    }
                    i++;
                    length = i2;
                    tagRelateIds = tagRelateIds2;
                }
            }
            Map<String, MapJsonPoint> qrCodeMap = new ArrayMap<>();
            if (qrCodes != null) {
                Iterator<MapJsonPoint> it = qrCodes.iterator();
                while (it.hasNext()) {
                    MapJsonPoint item3 = it.next();
                    if (item3 != null) {
                        qrCodeMap.put(item3.getPoint_id(), item3);
                        it = it;
                    }
                }
            }
            latestMapData.setPoints(allPoints);
            latestMapData.setQrCodes(qrCodes);
            latestMapData.setPointMap(pointMap);
            latestMapData.setQrCodeMap(qrCodeMap);
            response.setData(latestMapData);
            return response;
        }
        LogUtils.d(UMapConst.TAG, " MapReadLatestTask run task canceled");
        return null;
    }
}
