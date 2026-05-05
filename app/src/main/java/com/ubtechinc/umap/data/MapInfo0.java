package com.ubtechinc.umap.data;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.MapJsonKey;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.utils.MapFileUtils;

/* JADX INFO: loaded from: classes.dex */
public class MapInfo0 extends UMapData.MetaData {

    @SerializedName(MapJsonKey.MAPINFO.KEY_FLOOR_NUM)
    int floorNum;
    private int id = 0;

    @SerializedName(MapJsonKey.MAPINFO.KEY_FILE_NAME)
    String mapFile;

    @SerializedName("map_name")
    private String mapId;
    private int[][] mapImgData;
    private String mapImgPath;
    private String mapImgProviderPath;

    @SerializedName(MapJsonKey.MAPINFO.KEY_PARAM)
    String mapParam;

    @SerializedName(MapJsonKey.MAPINFO.KEY_STATUS)
    int mapStatus;
    private String mapThumbnailPath;
    private String mapThumbnailProviderPath;
    String nickname;
    int ownerId;
    String permanent;

    public String getImageProviderPath() {
        if (TextUtils.isEmpty(this.mapImgProviderPath)) {
            String providerAuth = UMapManager.getInstance().getProviderAuth();
            if (!TextUtils.isEmpty(providerAuth)) {
                Context context = UMapManager.getInstance().getContext();
                this.mapImgProviderPath = MapFileUtils.getMapImageProviderUri(context, this.mapId, context.getPackageName(), providerAuth);
            }
        }
        return this.mapImgProviderPath;
    }

    public String getThumbnailProviderPath() {
        if (TextUtils.isEmpty(this.mapThumbnailProviderPath)) {
            String providerAuth = UMapManager.getInstance().getProviderAuth();
            if (!TextUtils.isEmpty(providerAuth)) {
                Context context = UMapManager.getInstance().getContext();
                this.mapThumbnailProviderPath = MapFileUtils.getMapThumbnailProviderUri(context, this.mapId, context.getPackageName(), providerAuth);
            }
        }
        return this.mapThumbnailProviderPath;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMapId() {
        return this.mapId;
    }

    public void setMapId(String mapId) {
        this.mapId = mapId;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getMapImgPath() {
        return this.mapImgPath;
    }

    public void setMapImgPath(String mapImgPath) {
        this.mapImgPath = mapImgPath;
    }

    public String getMapThumbnailPath() {
        return this.mapThumbnailPath;
    }

    public void setMapThumbnailPath(String mapThumbnailPath) {
        this.mapThumbnailPath = mapThumbnailPath;
    }

    public int[][] getMapImgData() {
        return this.mapImgData;
    }

    public void setMapImgData(int[][] mapImgData) {
        this.mapImgData = mapImgData;
    }

    public int getFloorNum() {
        return this.floorNum;
    }

    public void setFloorNum(int floorNum) {
        this.floorNum = floorNum;
    }

    public int getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public int getMapStatus() {
        return this.mapStatus;
    }

    public void setMapStatus(int mapStatus) {
        this.mapStatus = mapStatus;
    }

    public String getMapFile() {
        return this.mapFile;
    }

    public void setMapFile(String mapFile) {
        this.mapFile = mapFile;
    }

    public String getMapParam() {
        return this.mapParam;
    }

    public void setMapParam(String mapParam) {
        this.mapParam = mapParam;
    }

    public String getPermanent() {
        return this.permanent;
    }

    public void setPermanent(String permanent) {
        this.permanent = permanent;
    }
}
