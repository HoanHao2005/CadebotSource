package com.ubtechinc.umap.request;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.data.LogicMapData;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo0;
import com.ubtechinc.umap.data.MetaData;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.utils.MapDataUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WriteRequest extends BaseRequest {
    protected Object extraValue;
    protected LogicMapData mapData;
    protected MapFileData mapFileData;
    protected int[][] mapImageData;
    protected int operateType;
    protected boolean recoverMapImage;
    protected UMapData uMapData;

    public int getOperateType() {
        return this.operateType;
    }

    public UMapData getUMapData() {
        return this.uMapData;
    }

    public LogicMapData getMapData() {
        return this.mapData;
    }

    public void setUMapData(UMapData uMapData) {
        this.uMapData = uMapData;
    }

    public boolean isRecoverMapImage() {
        return this.recoverMapImage;
    }

    public MapFileData getMapFileData() {
        return this.mapFileData;
    }

    public int[][] getMapImageData() {
        return this.mapImageData;
    }

    public Object getExtraValue() {
        return this.extraValue;
    }

    public void setExtraValue(Object extraValue) {
        this.extraValue = extraValue;
    }

    public static class Builder {
        WriteRequest request = new WriteRequest();

        public Builder setMapId(String mapId) {
            this.request.mapId = mapId;
            return this;
        }

        public Builder setOperateType(int operateType) {
            this.request.operateType = operateType;
            return this;
        }

        public Builder setUMapData(UMapData uMapData) {
            this.request.uMapData = uMapData;
            return this;
        }

        public Builder setMapData(LogicMapData mapData) {
            MapInfo0 mapInfo;
            this.request.mapData = mapData;
            if (mapData != null && (mapInfo = mapData.getMapInfo()) != null && !TextUtils.isEmpty(mapInfo.getMapId())) {
                this.request.mapId = mapInfo.getMapId();
            }
            return this;
        }

        private void initUMapData() {
            if (this.request.uMapData == null) {
                this.request.uMapData = new UMapData();
            }
        }

        private void initLogicMapData() {
            if (this.request.mapData == null) {
                this.request.mapData = new LogicMapData();
            }
        }

        public Builder setPoints(List<LogicMapPoint> points) {
            initLogicMapData();
            this.request.mapData.setPoints(points);
            return this;
        }

        public Builder setQrcodes(List<QrcodePoint> points) {
            initLogicMapData();
            this.request.mapData.setQrCodes(points);
            return this;
        }

        public Builder setRoutes(List<MapRoute> datas) {
            initLogicMapData();
            this.request.mapData.setRoutes(datas);
            return this;
        }

        public Builder setTracks(List<VirtualPathLine> datas) {
            initLogicMapData();
            this.request.mapData.setTracks(datas);
            return this;
        }

        public Builder setVirtualWalls(List<VirtualWallLine> datas) {
            initLogicMapData();
            this.request.mapData.setVirtualWalls(datas);
            return this;
        }

        public Builder setZones(List<Zone> datas) {
            initLogicMapData();
            this.request.mapData.setZones(datas);
            return this;
        }

        public Builder setRecoverMapImage(boolean recoverMapImage) {
            this.request.recoverMapImage = recoverMapImage;
            return this;
        }

        public Builder setRetryTimes(int retryTimes) {
            this.request.retryTimes = retryTimes;
            return this;
        }

        public Builder setTimeout(long timeout) {
            this.request.timeout = timeout;
            return this;
        }

        public Builder setVersion(int version) {
            initLogicMapData();
            MetaData metaData = this.request.mapData.getMetaData();
            if (metaData == null) {
                metaData = new MetaData();
                metaData.setVersion(1);
                this.request.mapData.setMetaData(metaData);
            }
            metaData.setVersion(version);
            return this;
        }

        public Builder setPalletSize(int palletSize) {
            initLogicMapData();
            MetaData metaData = this.request.mapData.getMetaData();
            if (metaData == null) {
                metaData = new MetaData();
                metaData.setVersion(1);
                this.request.mapData.setMetaData(metaData);
            }
            metaData.setPalletSize(palletSize);
            return this;
        }

        public Builder setResponseOnUiThread(boolean responseOnUiThread) {
            this.request.responseOnUiThread = responseOnUiThread;
            return this;
        }

        public Builder setToPackage(String toPackage) {
            this.request.toPackage = toPackage;
            return this;
        }

        public Builder setMapFileData(MapFileData mapFileData) {
            this.request.mapFileData = mapFileData;
            if (mapFileData != null && !TextUtils.isEmpty(mapFileData.getExternalId())) {
                WriteRequest writeRequest = this.request;
                writeRequest.mapId = writeRequest.getMapId();
            }
            return this;
        }

        public Builder setMapImageData(int[][] mapImageData) {
            this.request.mapImageData = mapImageData;
            return this;
        }

        public Builder setExtraValue(Object extraValue) {
            this.request.extraValue = extraValue;
            return this;
        }

        public Builder setReadMd5(boolean readMd5) {
            this.request.readMd5 = readMd5;
            return this;
        }

        public Builder setByRemoteClient(boolean byRemoteClient) {
            this.request.byRemoteClient = byRemoteClient;
            return this;
        }

        public WriteRequest build() {
            return build(true);
        }

        public WriteRequest build(boolean buildFullMapFileData) {
            if (this.request.mapFileData != null) {
                this.request.mapFileData.setVersion(2);
            }
            if (buildFullMapFileData && this.request.mapFileData != null) {
                MapDataUtils.buildMapDataMap(this.request.mapFileData);
            }
            String mapId = this.request.mapFileData == null ? null : this.request.mapFileData.getExternalId();
            if (TextUtils.isEmpty(this.request.mapId)) {
                this.request.mapId = mapId;
            } else if (TextUtils.isEmpty(mapId)) {
                String mapId2 = this.request.mapId;
                if (this.request.mapFileData != null) {
                    this.request.mapFileData.setExternalId(mapId2);
                }
            }
            return this.request;
        }
    }
}
