package com.ubtechinc.umap.data;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapFileData implements Cloneable {
    private String externalId;
    private Extras extras;
    private List<Group> groupList;
    private Map<String, Group> groupMap;
    private List<Line> lineList;
    private Map<String, Line> lineMap;
    private String mapImgPath;
    private String mapImgProviderPath;
    private MapInfo mapInfo;
    private String mapMd5;
    private String mapThumbnailPath;
    private String mapThumbnailProviderPath;
    private long modifyTime;
    private List<Path> pathList;
    private List<Point> pointList;
    private Map<String, Point> pointMap;
    private String robotMapId;
    private int version;
    private List<Zone> zoneList;

    public String getRobotMapId() {
        return this.robotMapId;
    }

    public void setRobotMapId(String robotMapId) {
        this.robotMapId = robotMapId;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Extras getExtras() {
        return this.extras;
    }

    public void setExtras(Extras extras) {
        this.extras = extras;
    }

    public String getMapMd5() {
        return this.mapMd5;
    }

    public void setMapMd5(String mapMd5) {
        this.mapMd5 = mapMd5;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public void setModifyTime(long modifyTime) {
        this.modifyTime = modifyTime;
    }

    public MapInfo getMapInfo() {
        return this.mapInfo;
    }

    public void setMapInfo(MapInfo mapInfo) {
        this.mapInfo = mapInfo;
    }

    public List<Group> getGroupList() {
        return this.groupList;
    }

    public void setGroupList(List<Group> groupList) {
        this.groupList = groupList;
    }

    public List<Point> getPointList() {
        return this.pointList;
    }

    public void setPointList(List<Point> pointList) {
        this.pointList = pointList;
    }

    public List<Path> getPathList() {
        return this.pathList;
    }

    public void setPathList(List<Path> pathList) {
        this.pathList = pathList;
    }

    public List<Line> getLineList() {
        return this.lineList;
    }

    public void setLineList(List<Line> lineList) {
        this.lineList = lineList;
    }

    public List<Zone> getZoneList() {
        return this.zoneList;
    }

    public void setZoneList(List<Zone> zoneList) {
        this.zoneList = zoneList;
    }

    public Map<String, Group> getGroupMap() {
        return this.groupMap;
    }

    public void setGroupMap(Map<String, Group> groupMap) {
        this.groupMap = groupMap;
    }

    public Map<String, Point> getPointMap() {
        return this.pointMap;
    }

    public void setPointMap(Map<String, Point> pointMap) {
        this.pointMap = pointMap;
    }

    public Map<String, Line> getLineMap() {
        return this.lineMap;
    }

    public void setLineMap(Map<String, Line> lineMap) {
        this.lineMap = lineMap;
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

    public void setMapThumbnailProviderPath(String mapThumbnailProviderPath) {
        this.mapThumbnailProviderPath = mapThumbnailProviderPath;
    }

    public void fixIds() {
        if (TextUtils.isEmpty(this.externalId)) {
            this.externalId = this.robotMapId;
        }
        List<Group> list = this.groupList;
        if (list != null) {
            for (Group item : list) {
                if (item != null) {
                    item.fixIds();
                }
            }
        }
        List<Point> list2 = this.pointList;
        if (list2 != null) {
            for (Point item2 : list2) {
                if (item2 != null) {
                    item2.fixIds();
                }
            }
        }
        List<Line> list3 = this.lineList;
        if (list3 != null) {
            for (Line item3 : list3) {
                if (item3 != null) {
                    item3.fixIds();
                }
            }
        }
        List<Path> list4 = this.pathList;
        if (list4 != null) {
            for (Path item4 : list4) {
                if (item4 != null) {
                    item4.fixIds();
                }
            }
        }
        List<Zone> list5 = this.zoneList;
        if (list5 != null) {
            for (Zone item5 : list5) {
                if (item5 != null) {
                    item5.fixIds();
                }
            }
        }
    }

    public boolean externalIdNullExists() {
        if (TextUtils.isEmpty(this.externalId)) {
            LogUtils.d("externalIdNullExists map.externalId is null");
            return true;
        }
        List<Group> list = this.groupList;
        if (list != null) {
            for (Group item : list) {
                if (item != null && item.externalIdNullExists()) {
                    LogUtils.d("externalIdNullExists Group{name: " + item.getName() + ", externalId: " + item.getExternalId() + "].externalId is null");
                    return true;
                }
            }
        }
        List<Point> list2 = this.pointList;
        if (list2 != null) {
            for (Point item2 : list2) {
                if (item2 != null) {
                    if ("qrcode".equals(item2.getDefaulType()) && !TextUtils.isEmpty(item2.getName()) && ((!TextUtils.isEmpty(item2.getExternalId()) && TextUtils.equals(item2.getExternalId(), item2.getId())) || !TextUtils.equals(item2.getExternalId(), item2.getName()))) {
                        item2.setExternalId(item2.getName());
                        LogUtils.d("externalIdNullExists qrcode{name: " + item2.getName() + ", externalId: " + item2.getExternalId() + "].externalId is null");
                        return true;
                    }
                    if (item2.externalIdNullExists()) {
                        return true;
                    }
                }
            }
        }
        List<Line> list3 = this.lineList;
        if (list3 != null) {
            for (Line item3 : list3) {
                if (item3 != null && item3.externalIdNullExists()) {
                    LogUtils.d("externalIdNullExists Line{name: " + item3.getName() + ", externalId: " + item3.getExternalId() + "].externalId is null");
                    return true;
                }
            }
        }
        List<Path> list4 = this.pathList;
        if (list4 != null) {
            for (Path item4 : list4) {
                if (item4 != null && item4.externalIdNullExists()) {
                    LogUtils.d("externalIdNullExists Path{name: " + item4.getName() + ", externalId: " + item4.getExternalId() + "].externalId is null");
                    return true;
                }
            }
        }
        List<Zone> list5 = this.zoneList;
        if (list5 != null) {
            for (Zone item5 : list5) {
                if (item5 != null && item5.externalIdNullExists()) {
                    LogUtils.d("externalIdNullExists Zone{name: " + item5.getName() + ", externalId: " + item5.getExternalId() + "].externalId is null");
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static class Extras {
        private int palletSize;

        public int getPalletSize() {
            return this.palletSize;
        }

        public void setPalletSize(int palletSize) {
            this.palletSize = palletSize;
        }
    }
}
