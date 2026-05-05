package com.ubtechinc.umap.data;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LatestMapData {
    private String externalId;
    private String mapImgPath;
    private String mapImgProviderPath;
    private MapInfo mapInfo;
    private String mapThumbnailPath;
    private String mapThumbnailProviderPath;
    private Map<String, MapJsonPoint> pointMap;
    private List<MapJsonPoint> points;
    private Map<String, MapJsonPoint> qrCodeMap;
    private List<MapJsonPoint> qrCodes;

    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public MapInfo getMapInfo() {
        return this.mapInfo;
    }

    public void setMapInfo(MapInfo mapInfo) {
        this.mapInfo = mapInfo;
    }

    public List<MapJsonPoint> getPoints() {
        return this.points;
    }

    public void setPoints(List<MapJsonPoint> points) {
        this.points = points;
    }

    public List<MapJsonPoint> getQrCodes() {
        return this.qrCodes;
    }

    public void setQrCodes(List<MapJsonPoint> qrCodes) {
        this.qrCodes = qrCodes;
    }

    public Map<String, MapJsonPoint> getPointMap() {
        return this.pointMap;
    }

    public void setPointMap(Map<String, MapJsonPoint> pointMap) {
        this.pointMap = pointMap;
    }

    public Map<String, MapJsonPoint> getQrCodeMap() {
        return this.qrCodeMap;
    }

    public void setQrCodeMap(Map<String, MapJsonPoint> qrCodeMap) {
        this.qrCodeMap = qrCodeMap;
    }

    public String getMapImgPath() {
        return this.mapImgPath;
    }

    public void setMapImgPath(String mapImgPath) {
        this.mapImgPath = mapImgPath;
    }

    public String getMapImgProviderPath() {
        if (TextUtils.isEmpty(this.mapImgProviderPath)) {
            String providerAuth = UMapManager.getInstance().getProviderAuth();
            if (!TextUtils.isEmpty(providerAuth)) {
                Context context = UMapManager.getInstance().getContext();
                this.mapImgProviderPath = MapFileUtils.getMapImageProviderUri(context, this.externalId, context.getPackageName(), providerAuth);
            }
        }
        return this.mapImgProviderPath;
    }

    public void setMapImgProviderPath(String mapImgProviderPath) {
        this.mapImgProviderPath = mapImgProviderPath;
    }

    public String getMapThumbnailPath() {
        return this.mapThumbnailPath;
    }

    public void setMapThumbnailPath(String mapThumbnailPath) {
        this.mapThumbnailPath = mapThumbnailPath;
    }

    public String getMapThumbnailProviderPath() {
        if (TextUtils.isEmpty(this.mapThumbnailProviderPath)) {
            String providerAuth = UMapManager.getInstance().getProviderAuth();
            if (!TextUtils.isEmpty(providerAuth)) {
                Context context = UMapManager.getInstance().getContext();
                this.mapThumbnailProviderPath = MapFileUtils.getMapThumbnailProviderUri(context, this.externalId, context.getPackageName(), providerAuth);
            }
        }
        return this.mapThumbnailProviderPath;
    }
}
