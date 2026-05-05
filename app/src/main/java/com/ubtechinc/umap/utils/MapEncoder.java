package com.ubtechinc.umap.utils;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class MapEncoder {
    public static int[][] bitmapToMapData(Bitmap bitmap) {
        int temp;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int[][] mapData = new int[height][];
        int maxRawDataIndex = width / 16;
        for (int row = 0; row < height; row++) {
            int[] rowData = new int[maxRawDataIndex];
            for (int rawDataIndex = 0; rawDataIndex < maxRawDataIndex; rawDataIndex++) {
                int data = 0;
                for (int i = 0; i < 16; i++) {
                    int col = (rawDataIndex * 16) + i;
                    if (col < width) {
                        int color = bitmap.getPixel(col, row) & 16777215;
                        int gray = (((color & 255) + ((65280 & color) >>> 8)) + ((16711680 & color) >>> 16)) / 3;
                        if (Math.abs(gray - 205) < 20) {
                            temp = 2;
                        } else if (gray < 50) {
                            temp = 0;
                        } else {
                            temp = 1;
                        }
                        data |= (temp & 3) << (i * 2);
                    }
                }
                rowData[rawDataIndex] = data;
            }
            mapData[row] = rowData;
        }
        return mapData;
    }
}
