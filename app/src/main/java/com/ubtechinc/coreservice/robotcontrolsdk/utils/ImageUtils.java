package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.StreamUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ImageUtils {
    private static final int HEIGHT = 100;
    private static final int MIDDLE = 50;

    public static Bitmap decodeBitmapFromBase64(String base64Str) {
        byte[] bytes;
        if (TextUtils.isEmpty(base64Str) || (bytes = Base64Utils.decode(base64Str)) == null) {
            return null;
        }
        Bitmap thumbnail = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        return thumbnail;
    }

    public static boolean saveBitmapAsPng(Bitmap bitmap, File file, int quality) {
        boolean result = false;
        try {
            FileOutputStream fos = new FileOutputStream(file);
            result = bitmap.compress(Bitmap.CompressFormat.PNG, quality, fos);
            fos.flush();
            Closer.close(fos);
            return result;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return result;
        } catch (IOException e2) {
            e2.printStackTrace();
            return result;
        }
    }

    public static boolean saveBitmapAsPng(Bitmap bitmap, File file) {
        return saveBitmapAsPng(bitmap, file, 100);
    }

    public static boolean saveBitmapAsPngThumbnail(Bitmap bitmap, File file) {
        return compressBitmapAsPng(bitmap, file, 50, 0);
    }

    private static Bitmap compressImage(Bitmap image, int quality, int maxSize) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int options = quality;
        image.compress(Bitmap.CompressFormat.JPEG, options, baos);
        if (maxSize > 0) {
            while (baos.toByteArray().length > maxSize && options >= 5) {
                baos.reset();
                options -= 10;
                image.compress(Bitmap.CompressFormat.JPEG, options, baos);
            }
        }
        ByteArrayInputStream isBm = new ByteArrayInputStream(baos.toByteArray());
        Bitmap bitmap = BitmapFactory.decodeStream(isBm, null, null);
        StreamUtils.closeStream(isBm);
        StreamUtils.closeStream(baos);
        return bitmap;
    }

    public static boolean compressBitmapAsPng(Bitmap bitmap, File file, int quality, int maxSize) {
        boolean result = false;
        FileOutputStream fos = null;
        try {
            try {
                fos = new FileOutputStream(file);
                result = bitmap.compress(Bitmap.CompressFormat.PNG, quality, fos);
                fos.flush();
                Closer.close(fos);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return result;
        } finally {
            StreamUtils.closeStream(fos);
            StreamUtils.closeStream(null);
            StreamUtils.closeStream(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x019e A[PHI: r2 r16
      0x019e: PHI (r2v4 'result' boolean) = (r2v2 'result' boolean), (r2v5 'result' boolean) binds: [B:90:0x0173, B:104:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r16v5 'fos' java.io.FileOutputStream) = (r16v3 'fos' java.io.FileOutputStream), (r16v6 'fos' java.io.FileOutputStream) binds: [B:90:0x0173, B:104:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean saveMapThumbnail(android.graphics.Bitmap r19, java.io.File r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrolsdk.utils.ImageUtils.saveMapThumbnail(android.graphics.Bitmap, java.io.File, boolean):boolean");
    }

    public static Bitmap createMapThumbnail(Bitmap inputBitmap, boolean recycleInput) {
        if (inputBitmap == null || inputBitmap.isRecycled()) {
            return null;
        }
        float originW = inputBitmap.getWidth();
        float originH = inputBitmap.getHeight();
        int width = (int) (((double) originW) * 0.5d);
        int height = (int) (((double) originH) * 0.5d);
        if (width < height) {
            while (width > 420) {
                width = (int) (((double) width) * 0.85d);
            }
            float scaleSize = width / originW;
            height = (int) (originH * scaleSize);
        } else {
            while (height >= 315) {
                height = (int) (((double) height) * 0.85d);
            }
            float scaleSize2 = height / originH;
            width = (int) (originW * scaleSize2);
        }
        int option = recycleInput ? 2 : 0;
        return ThumbnailUtils.extractThumbnail(inputBitmap, width, height, option);
    }

    public static Bitmap createThumbnail(Bitmap inputBitmap, int width, int height, boolean recycleInput) {
        if (inputBitmap == null || inputBitmap.isRecycled()) {
            return null;
        }
        int originW = inputBitmap.getWidth();
        int originH = inputBitmap.getHeight();
        if (width > originW) {
            width = originW;
        } else if (width <= 0) {
            width = (int) (((double) originW) * 0.5d);
        }
        if (height > originH) {
            height = originH;
        } else if (height <= 0) {
            height = (int) (((double) originH) * 0.5d);
        }
        int option = recycleInput ? 2 : 0;
        return ThumbnailUtils.extractThumbnail(inputBitmap, width, height, option);
    }
}
