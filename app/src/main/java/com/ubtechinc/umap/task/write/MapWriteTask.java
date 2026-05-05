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
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.ftp.FtpConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.read.UMapFileReader;
import com.ubtechinc.umap.utils.DataConverter;
import com.ubtechinc.umap.utils.DateUtils;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.UMapFileDecoder;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MapWriteTask extends BaseUMapTask<WriteRequest, BaseResponse> {
    final String TAG = "WriteMapFileTask";

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 2;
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
        String str;
        String str2;
        String mapzipfile;
        UMapData.MetaData metaData;
        int totalSize;
        if (!isCanceled()) {
            setState(1);
            BaseResponse response = new BaseResponse();
            response.setOriginRequest(this.request);
            Context context = UMapManager.getInstance().getContext();
            String mapId = ((WriteRequest) this.request).getMapId();
            if (TextUtils.isEmpty(mapId)) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " WriteMapFileTask run mapId is null or empty");
                return response;
            }
            MapFileData mapData = ((WriteRequest) this.request).getMapFileData();
            if (mapData == null) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " WriteMapFileTask run mapData is null");
                return response;
            }
            int resultCode = checkLocalFileSysValid();
            if (resultCode != 0) {
                response.setCode(resultCode);
                LogUtils.d(UMapConst.TAG, " WriteMapFileTask run file sys illegal resultCode: " + resultCode);
                return response;
            }
            int[][] imgData = ((WriteRequest) this.request).isRecoverMapImage() ? ((WriteRequest) this.request).getMapImageData() : null;
            Gson gson = new GsonBuilder().serializeNulls().create();
            try {
                MapFileData newLogicData = (MapFileData) mapData.clone();
                byte[] mapDataBytes = gson.toJson(newLogicData).getBytes(FtpConst.ENCODING_UTF8);
                int imgLength = imgData == null ? 0 : imgData.length;
                totalSize = (mapDataBytes.length * 2) + (imgLength * 4);
                str = UMapConst.TAG;
            } catch (Throwable th) {
                e = th;
                str = UMapConst.TAG;
            }
            try {
                if (!MapFileUtils.isSdStorageSpaceEnough(totalSize)) {
                    response.setCode(1002);
                    return response;
                }
                str2 = str;
            } catch (Throwable th2) {
                e = th2;
                e.printStackTrace();
                str2 = str;
                LogUtils.d(str2, " WriteMapFileTask run check storage space exception: " + resultCode);
            }
            File mapsFolder = MapFileUtils.getMapsDir(context);
            File mapFile = new File(mapsFolder, mapId);
            if (!mapFile.exists() || !mapFile.isDirectory()) {
                response.setCode(1003);
                LogUtils.d(str2, " WriteMapFileTask run mapFile not exists");
                return response;
            }
            UMapData uMapData = DataConverter.mapFileDataToUMapData(null, mapData, imgData);
            UMapData writeUMapData = getWriteriteUMapData(uMapData, mapFile);
            if (writeUMapData == null) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(str2, " WriteMapFileTask run writeUMapData is null");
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
                LogUtils.d(str2, " WriteMapFileTask run write map.umap file fail");
                return response;
            }
            MapImageFileWriter imageFileWriter = new MapImageFileWriter();
            if (((WriteRequest) this.request).isRecoverMapImage()) {
                if (!imageFileWriter.write(mapFile, (WriteRequest) this.request)) {
                    response.setCode(UMapCode.ERR_WRITE_U_MAP);
                    LogUtils.d(str2, " WriteMapFileTask run write map.png or map_thumbnail file fail");
                    return response;
                }
            } else {
                LogUtils.d(str2, " WriteMapFileTask run is not recoverMapImage");
            }
            MapJsonFileWriter mapJsonFileWriter = new MapJsonFileWriter();
            if (!mapJsonFileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(str2, " WriteMapFileTask run write map.json file fail");
                return response;
            }
            MapIdJsonFileWriter mapIdJsonFileWriter = new MapIdJsonFileWriter();
            if (!mapIdJsonFileWriter.write(mapFile, (WriteRequest) this.request)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(str2, " WriteMapFileTask run write mapid.json file fail");
                return response;
            }
            String md5 = mapFile.getAbsolutePath();
            if (!ZipUtils.tarGz(md5, null).booleanValue()) {
                mapzipfile = null;
            } else {
                String mapzipfile2 = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                mapzipfile = Md5Utils.getFileMD5(mapzipfile2, true);
            }
            if (TextUtils.isEmpty(mapzipfile)) {
                response.setCode(UMapCode.ERR_WRITE_U_MAP);
                LogUtils.d(str2, " WriteMapFileTask run generate md5 fail");
                return response;
            }
            response.setData(mapzipfile);
            response.setMapZipMd5(mapzipfile);
            if (response.isSuccess()) {
                UMapManager.getInstance().getMapOperateObserver().m150x37db952b(mapId, mapzipfile, ((WriteRequest) this.request).isByRemoteClient());
            }
            return response;
        }
        LogUtils.d(UMapConst.TAG, " WriteMapFileTask run task canceled");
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private UMapData getWriteriteUMapData(UMapData uMapData, File mapFile) {
        int[][] imgData;
        int[][] imgData2;
        UMapData writeUMapData = getOriginUMapData(mapFile);
        if (writeUMapData == null) {
            return null;
        }
        switch (((WriteRequest) this.request).getOperateType()) {
            case 1:
                if (((WriteRequest) this.request).isRecoverMapImage() && (imgData = uMapData.getMapdata()) != null && imgData.length > 0) {
                    writeUMapData.setMapdata(imgData);
                }
                return writeUMapData;
            case 2:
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
                writeUMapData.setQrCodes(uMapData.getQrCodes());
                writeUMapData.setTracks(uMapData.getTracks());
                writeUMapData.setVirtualWalls(uMapData.getVirtualWalls());
                if (((WriteRequest) this.request).isRecoverMapImage() && (imgData2 = uMapData.getMapdata()) != null && imgData2.length > 0) {
                    writeUMapData.setMapdata(imgData2);
                }
                return writeUMapData;
        }
    }
}
