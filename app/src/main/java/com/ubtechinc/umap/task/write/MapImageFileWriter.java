package com.ubtechinc.umap.task.write;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ImageUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.utils.UMapFileDecoder;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapImageFileWriter implements IMapFileWriter {
    static final String TAG = "MapImageFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        boolean result = false;
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: map dir is null or request is null");
            return false;
        }
        if (!request.isRecoverMapImage()) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: request not recover map image, and return true");
            return true;
        }
        UMapData mapData = request.getUMapData();
        if (mapData == null) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: umapdata is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, UMapConst.MapFile.MAP_PNG_FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: create image file fail");
                return false;
            }
        }
        UMapData.MetaData metaData = mapData.getMetadata();
        if (metaData == null) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: metaData is null");
            return false;
        }
        int[][] mapImgData = mapData.getMapdata();
        if (mapImgData == null || mapImgData.length < 1) {
            LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: mapImgData is null");
            return false;
        }
        if (metaData != null && metaData.getWidth() != 0 && metaData.getHeight() != 0) {
            File pngMap = new File(dir, UMapConst.MapFile.MAP_PNG_FILE_NAME);
            File thumbnailPngMap = new File(dir, UMapConst.MapFile.MAP_THUMBNAIL_FILE_NAME);
            Bitmap bitmap = UMapFileDecoder.umapDataToBitmap(mapImgData, metaData.getWidth(), metaData.getHeight());
            if (bitmap == null) {
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: to bitmap is fail");
                return false;
            }
            Bitmap thumbmailBitmap = null;
            try {
                ImageUtils.saveBitmapAsPng(bitmap, pngMap);
                thumbmailBitmap = ImageUtils.createMapThumbnail(bitmap, false);
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: saveBitmapAsPngThumbnail bitmap.w = " + bitmap.getWidth() + "; bitmap.h = " + bitmap.getHeight());
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: saveBitmapAsPngThumbnail thumbmailBitmap.w = " + thumbmailBitmap.getWidth() + "; thumbmailBitmap.h = " + thumbmailBitmap.getHeight());
                boolean compressResult = ImageUtils.saveBitmapAsPngThumbnail(thumbmailBitmap, thumbnailPngMap);
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: saveBitmapAsPngThumbnail 111 compressResult: " + compressResult);
                LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: write png success");
                result = true;
            } catch (Throwable e2) {
                try {
                    LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: write png fail with exception: " + e2.getMessage());
                    e2.printStackTrace();
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    if (thumbmailBitmap != null && !thumbmailBitmap.isRecycled()) {
                    }
                } finally {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    if (thumbmailBitmap != null && !thumbmailBitmap.isRecycled()) {
                        thumbmailBitmap.recycle();
                    }
                }
            }
            return result;
        }
        LogUtils.d(UMapConst.TAG, " MapImageFileWriter write: metaData is null or width == 0 or height == 0");
        return false;
    }
}
