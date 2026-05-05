package com.ubtechinc.umap.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.Line;
import com.ubtechinc.umap.data.UMapConst;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UMapUtils {
    public static double getMapMeterSize(float widthPx, float heightPx, double resolution) {
        if (resolution == 0.0d) {
            resolution = 0.05d;
        }
        double mapSize = ((double) widthPx) * resolution * ((double) heightPx) * resolution;
        return mapSize;
    }

    public static int getRequestBuildMapTimeout() {
        return 60000;
    }

    public static int getBuildSaveTotalTimeout(double mapSize) {
        int timeout = getRequestStopAndSaveBuildMapTimeout(mapSize);
        return timeout + getDownloadMapToRobotTimeout(mapSize) + getUpdateMapDataTimeout(mapSize) + getWriteMapTimeout(mapSize) + getUploadMapToRobotTimeout(mapSize);
    }

    public static int getEditSaveTotalTimeout(double mapSize) {
        int timeout = getRequestStopAndSaveBuildMapTimeout(mapSize);
        return timeout + getWriteMapTimeout(mapSize) + getUploadMapToRobotTimeout(mapSize);
    }

    public static int getSetMapTotalTimeout() {
        int timeout = getReadMapTimeout(0.0d);
        return timeout + 10000 + 90000 + getReadMapTimeout(0.0d) + 16000 + 10000 + 600000;
    }

    public static int getFullUploadTotalTimeout() {
        int timeout = 10000 + 10000;
        return timeout + 10000 + UMapConst.Timeout.WRITE + 300000;
    }

    public static int getReadMapTimeout(double mapSize) {
        if (mapSize < 1.0d) {
            return 300000;
        }
        return getTimeoutByMapSize(mapSize, 60000);
    }

    public static int getRequestExpandMapTimeout(double mapSize) {
        return getTimeoutByMapSize(mapSize, 60000);
    }

    public static int getExpandSaveTotalTimeout(double mapSize) {
        return getBuildSaveTotalTimeout(mapSize);
    }

    public static int getRequestStopAndSaveBuildMapTimeout(double mapSize) {
        int timeout = getTimeoutByMapSize(mapSize, 60000);
        return timeout;
    }

    public static int getWriteMapTimeout(double mapSize) {
        int timeout = getTimeoutByMapSize(mapSize, UMapConst.Timeout.GET_MAP);
        return timeout;
    }

    public static int getUploadMapToRobotTimeout(double mapSize) {
        int timeout = getTimeoutByMapSize(mapSize, 60000);
        return timeout;
    }

    public static int getDownloadMapToRobotTimeout(double mapSize) {
        int timeout = getTimeoutByMapSize(mapSize, 60000);
        return timeout;
    }

    public static int getUpdateMapDataTimeout(double mapSize) {
        int timeout = getTimeoutByMapSize(mapSize, 16000);
        return timeout;
    }

    public static int getTimeoutByMapSize(double mapSize) {
        return getTimeoutByMapSize(mapSize, UMapConst.Timeout.GET_MAP);
    }

    public static int getTimeoutByMapSize(double mapSize, int defaultBySmall) {
        if (defaultBySmall <= 0) {
            defaultBySmall = UMapConst.Timeout.GET_MAP;
        }
        int timeout = defaultBySmall;
        if (mapSize <= 480.0d || mapSize <= 720.0d) {
            return timeout;
        }
        if (mapSize <= 1024.0d) {
            return 60000;
        }
        if (mapSize <= 2048.0d) {
            return 120000;
        }
        if (mapSize <= 4096.0d) {
            return UMapConst.Timeout.WRITE;
        }
        if (mapSize <= 6400.0d) {
            return 240000;
        }
        if (mapSize <= 8400.0d) {
            return 300000;
        }
        if (mapSize <= 10000.0d) {
            return 360000;
        }
        if (mapSize <= 20000.0d) {
            return UMapConst.Timeout.SWITCH_PALLET;
        }
        if (mapSize <= 30000.0d) {
            return 480000;
        }
        return UMapConst.Timeout.SET_MAX_MAP;
    }

    public static String readMapZipMd5(Context context, String mapId, boolean needTarGzFirst) {
        File mapsFolder = MapFileUtils.getMapsDir(context);
        File mapFolder = new File(mapsFolder, mapId);
        return readMapZipMd5(mapId, mapFolder, true);
    }

    public static String readMapZipMd5(String mapId, File mapFolder, boolean needTarGzFirst) {
        if (mapFolder == null || !mapFolder.exists()) {
            return null;
        }
        if (needTarGzFirst) {
            try {
                if (!ZipUtils.tarGz(mapFolder.getAbsolutePath(), null).booleanValue()) {
                    return null;
                }
            } catch (Throwable e) {
                e.printStackTrace();
                return null;
            }
        }
        String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
        String md5 = Md5Utils.getFileMD5(mapzipfile, true);
        return md5;
    }

    public static boolean isPointOnLines(String pointId, List<Line> lines) {
        if (TextUtils.isEmpty(pointId) || lines == null || lines.isEmpty()) {
            return false;
        }
        for (Line item : lines) {
            if (item != null) {
                String startPointId = item.getExternalStartPointId();
                if (pointId.equals(startPointId)) {
                    return true;
                }
                String endPointId = item.getExternalEndPointId();
                if (pointId.equals(endPointId)) {
                    return true;
                }
            }
        }
        return false;
    }
}
