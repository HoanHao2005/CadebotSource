package com.ubtechinc.umap.task.write;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ImageUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.LogicMapData;
import com.ubtechinc.umap.data.MapInfo0;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.ftp.FtpConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.read.UMapFileReader;
import com.ubtechinc.umap.utils.DateUtils;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.UMapFileDecoder;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UMapWriteTask extends BaseUMapTask<WriteRequest, BaseResponse> {
    final String TAG = "UMapWriteTask";

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 4;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        return super.cancel();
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
    public BaseResponse run() {
        UMapData.MetaData metaData;
        if (!isCanceled()) {
            setState(1);
            BaseResponse response = new BaseResponse();
            response.setOriginRequest(this.request);
            Context context = UMapManager.getInstance().getContext();
            String mapId = ((WriteRequest) this.request).getMapId();
            if (TextUtils.isEmpty(mapId)) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run mapId is null or empty");
                return response;
            }
            UMapData uMapData = ((WriteRequest) this.request).getUMapData();
            if (uMapData == null) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run uMapData is null");
                return response;
            }
            int resultCode = checkLocalFileSysValid();
            if (resultCode != 0) {
                response.setCode(resultCode);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run file sys illegal resultCode: " + resultCode);
                return response;
            }
            Gson gson = new GsonBuilder().serializeNulls().create();
            LogicMapData logicMapData = ((WriteRequest) this.request).getMapData();
            try {
                LogicMapData newLogicData = (LogicMapData) logicMapData.clone();
                MapInfo0 mapInfo = newLogicData.getMapInfo();
                if (mapInfo != null) {
                    mapInfo.setMapImgData(null);
                }
                byte[] mapDataBytes = gson.toJson(newLogicData).getBytes(FtpConst.ENCODING_UTF8);
                byte[] umapDataBytes = gson.toJson(uMapData).getBytes(FtpConst.ENCODING_UTF8);
                int totalSize = mapDataBytes.length + umapDataBytes.length;
                if (!MapFileUtils.isSdStorageSpaceEnough(totalSize)) {
                    response.setCode(1002);
                    return response;
                }
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run check storage space exception: " + resultCode);
            }
            File mapsFolder = MapFileUtils.getMapsDir(context);
            File mapFile = new File(mapsFolder, mapId);
            if (!mapFile.exists() || !mapFile.isDirectory()) {
                response.setCode(1003);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run mapFile not exists");
                return response;
            }
            UMapData writeUMapData = getWriteriteUMapData(uMapData, mapFile);
            if (writeUMapData == null) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run writeUMapData is null");
                return response;
            }
            ((WriteRequest) this.request).setUMapData(writeUMapData);
            String modifyTimeStr = DateUtils.generateMapModifyTime();
            if (!TextUtils.isEmpty(modifyTimeStr) && (metaData = writeUMapData.getMetadata()) != null) {
                metaData.setModifyTime(DateUtils.generateMapModifyTime());
            }
            UMapFileWriter uMapFileWriter = new UMapFileWriter();
            if (!uMapFileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run write map.umap file fail");
                return response;
            }
            MapImageFileWriter imageFileWriter = new MapImageFileWriter();
            if (((WriteRequest) this.request).isRecoverMapImage()) {
                if (!imageFileWriter.write(mapFile, (WriteRequest) this.request)) {
                    response.setCode(UMapCode.ERR_WRITE_U_MAP);
                    LogUtils.d(UMapConst.TAG, " UMapWriteTask run write map.png or map_thumbnail file fail");
                    return response;
                }
            } else {
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run is not recoverMapImage");
            }
            MapIdJsonFileWriter mapIdJsonFileWriter = new MapIdJsonFileWriter();
            if (!mapIdJsonFileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run write mapid.json file fail");
                return response;
            }
            MapJsonFileWriter mapJsonFileWriter = new MapJsonFileWriter();
            if (!mapJsonFileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run write map.json file fail");
                return response;
            }
            MapMd5FileWriter md5FileWriter = new MapMd5FileWriter();
            if (!md5FileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(UMapConst.TAG, " UMapWriteTask run write md5 file fail");
                return response;
            }
            response.setData(md5FileWriter.getWritedMd5());
            response.setMapZipMd5(md5FileWriter.getWritedMd5());
            return response;
        }
        LogUtils.d(UMapConst.TAG, " UMapWriteTask run task canceled");
        return null;
    }

    private boolean writeUMap(UMapData uMapData, File mapFile) {
        return writeUMapData(uMapData, mapFile);
    }

    private boolean writeMapImage(UMapData uMapData, File umapFile) {
        UMapData.MetaData metaData;
        int[][] mapData = uMapData.getMapdata();
        if (mapData == null || mapData.length < 1 || (metaData = uMapData.getMetadata()) == null || metaData.getWidth() == 0 || metaData.getHeight() == 0) {
            return false;
        }
        String parent = umapFile.getParent();
        Log.e("zip path", RobotConst.EMPTY_STR + parent);
        File pngMap = new File(parent, UMapConst.MapFile.MAP_PNG_FILE_NAME);
        File thumbnailPngMap = new File(parent, UMapConst.MapFile.MAP_THUMBNAIL_FILE_NAME);
        Bitmap bitmap = UMapFileDecoder.umapDataToBitmap(mapData, metaData.getWidth(), metaData.getHeight());
        if (bitmap == null) {
            return false;
        }
        try {
            ImageUtils.saveBitmapAsPng(bitmap, pngMap);
            ImageUtils.saveBitmapAsPngThumbnail(bitmap, thumbnailPngMap);
            return true;
        } catch (Throwable e) {
            try {
                e.printStackTrace();
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return false;
            } finally {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }

    private boolean writeMapPw(UMapData uMapData, File umapFile) {
        return false;
    }

    private boolean writeDotMap() {
        return false;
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

    private UMapData getOriginUMapData(File mapFile) {
        UMapFileReader uMapFileReader = new UMapFileReader();
        return uMapFileReader.read(mapFile, ((WriteRequest) this.request).getMapId());
    }

    private boolean writeUMapData(UMapData uMapData, File mapFile) {
        return new UMapFileWriter().write(mapFile, (WriteRequest) this.request);
    }

    private UMapData getWriteriteUMapData(UMapData uMapData, File mapFile) {
        UMapData writeUMapData = getOriginUMapData(mapFile);
        if (writeUMapData == null) {
            return null;
        }
        switch (((WriteRequest) this.request).getOperateType()) {
            case 1:
                if (((WriteRequest) this.request).isRecoverMapImage()) {
                    writeUMapData.setMapdata(uMapData.getMapdata());
                }
                return writeUMapData;
            case 2:
                writeUMapData.setPoints(uMapData.getPoints());
                return writeUMapData;
            case 64:
                writeUMapData.setQrCodes(uMapData.getQrCodes());
                return writeUMapData;
            case 128:
                writeUMapData.setTracks(uMapData.getTracks());
                return writeUMapData;
            case 256:
                writeUMapData.setVirtualWalls(uMapData.getVirtualWalls());
                return writeUMapData;
            case 512:
                writeUMapData.setZones(uMapData.getZones());
                return writeUMapData;
            default:
                writeUMapData.setPoints(uMapData.getPoints());
                writeUMapData.setQrCodes(uMapData.getQrCodes());
                writeUMapData.setTracks(uMapData.getTracks());
                writeUMapData.setVirtualWalls(uMapData.getVirtualWalls());
                writeUMapData.setZones(uMapData.getZones());
                if (((WriteRequest) this.request).isRecoverMapImage()) {
                    writeUMapData.setMapdata(uMapData.getMapdata());
                }
                return writeUMapData;
        }
    }
}
