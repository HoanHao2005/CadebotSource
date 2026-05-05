package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public class LocalMapData {
    private String dataTime;
    private int floorId;
    private int floorIndex;
    private String floorName;
    private String mapId;
    private String mapName;
    private String md5;
    private String pngMap;
    private String pngUrl;
    private String uploadTime;
    private String url;
    private boolean using;

    public String getMapId() {
        return this.mapId;
    }

    public void setMapId(String mapId) {
        this.mapId = mapId;
    }

    public String getMapName() {
        return this.mapName;
    }

    public void setMapName(String mapName) {
        this.mapName = mapName;
    }

    public int getFloorIndex() {
        return this.floorIndex;
    }

    public void setFloorIndex(int floorIndex) {
        this.floorIndex = floorIndex;
    }

    public int getFloorId() {
        return this.floorId;
    }

    public void setFloorId(int floorId) {
        this.floorId = floorId;
    }

    public String getFloorName() {
        return this.floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public String getPngMap() {
        return this.pngMap;
    }

    public void setPngMap(String pngMap) {
        this.pngMap = pngMap;
    }

    public String getPngUrl() {
        return this.pngUrl;
    }

    public void setPngUrl(String pngUrl) {
        this.pngUrl = pngUrl;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public boolean isUsing() {
        return this.using;
    }

    public void setUsing(boolean using) {
        this.using = using;
    }

    public String getDataTime() {
        return this.dataTime;
    }

    public void setDataTime(String dataTime) {
        this.dataTime = dataTime;
    }

    public String getUploadTime() {
        return this.uploadTime;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }
}
