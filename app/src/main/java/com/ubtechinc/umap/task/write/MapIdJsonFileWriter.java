package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.google.gson.GsonBuilder;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.Element;
import com.ubtechinc.umap.data.ElementContent;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.Line;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.MapJsonKey;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.Zone;
import com.ubtechinc.umap.request.WriteRequest;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MapIdJsonFileWriter implements IMapFileWriter {
    static final String TAG = "MapIdJsonFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        String jsonStr;
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: map dir is null or request is null");
            return false;
        }
        MapFileData mapData = request.getMapFileData();
        if (mapData == null) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: mapData is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: create image file fail");
                return false;
            }
        }
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        new GsonBuilder().serializeNulls().setPrettyPrinting().create();
        boolean result = false;
        try {
            fileWriter = new FileWriter(file);
            bufferedWriter = new BufferedWriter(fileWriter);
            jsonStr = mapFileDataToJsonStr(mapData);
        } finally {
            try {
            } finally {
            }
        }
        if (TextUtils.isEmpty(jsonStr)) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: mapFileDataToJsonStr fail");
            return false;
        }
        bufferedWriter.write(jsonStr);
        result = true;
        LogUtils.d(UMapConst.TAG, " MapIdJsonFileWriter write: write success");
        return result;
    }

    private String mapFileDataToJsonStr(MapFileData mapData) {
        if (mapData == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("robotMapId", mapData.getRobotMapId());
            jSONObject.put("externalId", mapData.getExternalId());
            jSONObject.put("version", mapData.getVersion());
            MapFileData.Extras extras = mapData.getExtras();
            JSONObject extrasObj = new JSONObject();
            if (extras == null) {
                extrasObj.put("palletSize", 32);
            } else {
                extrasObj.put("palletSize", extras.getPalletSize());
            }
            jSONObject.put("extras", extrasObj);
            jSONObject.put("modifyTime", mapData.getModifyTime());
            JSONObject mapInfoObj = new JSONObject();
            MapInfo mapInfo = mapData.getMapInfo();
            if (mapInfo != null) {
                mapInfoObj.put("width", mapInfo.getWidth());
                mapInfoObj.put("height", mapInfo.getHeight());
                mapInfoObj.put("resolution", mapInfo.getResolution());
                JSONArray originObj = new JSONArray();
                double[] origin = mapInfo.getOrigin();
                if (origin != null) {
                    for (double d : origin) {
                        originObj.put(d);
                    }
                }
                mapInfoObj.put("origin", originObj);
                mapInfoObj.put("mapName", mapInfo.getMapName());
                mapInfoObj.put("mapName", mapInfo.getMapName());
                mapInfoObj.put(MapJsonKey.MAPINFO.KEY_OWNER_ID, mapInfo.getOwnerId());
                mapInfoObj.put("floorNum", mapInfo.getFloorNum());
                mapInfoObj.put("floorName", mapInfo.getFloorName());
            }
            jSONObject.put("mapInfo", mapInfoObj);
            jSONObject.put("groupList", buildGroupJsonArray(mapData.getGroupList()));
            jSONObject.put("pointList", buildPointJsonArray(mapData.getPointList()));
            jSONObject.put("pathList", buildPathJsonArray(mapData.getPathList()));
            jSONObject.put("lineList", buildLineJsonArray(mapData.getLineList()));
            jSONObject.put("zoneList", buildZoneJsonArray(mapData.getZoneList()));
            jSONObject.put(MapJsonKey.KEY_MAP_INFO, buildOldVersionMapInfo(mapData.getExternalId(), mapInfo));
            jSONObject.put("point", buildOldPointsJson(mapData.getExternalId(), mapData.getPointList(), mapData.getGroupMap()));
            return jSONObject.toString();
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    private JSONArray buildGroupJsonArray(List<Group> groups) {
        if (groups == null || groups.isEmpty()) {
            return null;
        }
        JSONArray groupArray = new JSONArray();
        int l = groups.size();
        for (int i = 0; i < l; i++) {
            Group group = groups.get(i);
            if (group != null) {
                JSONObject groupObj = new JSONObject();
                try {
                    groupObj.put("id", group.getId());
                    groupObj.put("externalId", group.getExternalId());
                    groupObj.put("tempId", group.getTempId());
                    groupObj.put("name", group.getName());
                    groupObj.put("pointList", buildPointListJsonArray(group.getPointList()));
                    groupArray.put(groupObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return groupArray;
    }

    private JSONArray buildPointJsonArray(List<Point> datas) {
        double x;
        double z;
        double y;
        List<Point> list = datas;
        if (list != null && !datas.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            int l = datas.size();
            int i = 0;
            while (i < l) {
                Point data = list.get(i);
                if (data != null) {
                    JSONObject dataObj = new JSONObject();
                    try {
                        dataObj.put("id", data.getId());
                        dataObj.put("externalId", data.getExternalId());
                        dataObj.put("tempId", data.getTempId());
                        dataObj.put("name", data.getName());
                        dataObj.put("groupId", data.getGroupId());
                        dataObj.put("externalGroupId", data.getExternalGroupId());
                        dataObj.put("tempGroupId", data.getTempGroupId());
                        Point.Attitude attitude = data.getAttitude();
                        JSONObject attitudeObj = new JSONObject();
                        double pitch = 0.0d;
                        double roll = 0.0d;
                        double yaw = 0.0d;
                        if (attitude != null) {
                            pitch = attitude.getPitch();
                            roll = attitude.getRoll();
                            yaw = attitude.getYaw();
                        }
                        attitudeObj.put("pitch", pitch);
                        attitudeObj.put("roll", roll);
                        attitudeObj.put("yaw", yaw);
                        dataObj.put("attitude", attitudeObj);
                        Point.Position position = data.getPosition();
                        JSONObject positionObj = new JSONObject();
                        if (position == null) {
                            x = 0.0d;
                            z = 0.0d;
                            y = 0.0d;
                        } else {
                            double x2 = position.getX();
                            double y2 = position.getY();
                            double z2 = position.getZ();
                            x = x2;
                            z = z2;
                            y = y2;
                        }
                        positionObj.put(MapJsonKey.POINTS.KEY_X, x);
                        positionObj.put(MapJsonKey.POINTS.KEY_Y, y);
                        positionObj.put("z", z);
                        dataObj.put("position", positionObj);
                    } catch (Throwable th) {
                        e = th;
                    }
                    try {
                        dataObj.put("contentList", buildContentListJsonArray(data.getContentList()));
                        jSONArray.put(dataObj);
                    } catch (Throwable th2) {
                        e = th2;
                        e.printStackTrace();
                    }
                }
                i++;
                list = datas;
            }
            return jSONArray;
        }
        return null;
    }

    private JSONArray buildPathJsonArray(List<Path> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        JSONArray jsonArray = new JSONArray();
        int l = datas.size();
        for (int i = 0; i < l; i++) {
            Path data = datas.get(i);
            if (data != null) {
                JSONObject dataObj = new JSONObject();
                try {
                    dataObj.put("id", data.getId());
                    dataObj.put("externalId", data.getExternalId());
                    dataObj.put("tempId", data.getTempId());
                    dataObj.put("name", data.getName());
                    dataObj.put("pointList", buildPointListJsonArray(data.getPointList()));
                    dataObj.put("contentList", buildContentListJsonArray(data.getContentList()));
                    jsonArray.put(dataObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return jsonArray;
    }

    private JSONArray buildLineJsonArray(List<Line> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        JSONArray jsonArray = new JSONArray();
        int l = datas.size();
        for (int i = 0; i < l; i++) {
            Line data = datas.get(i);
            if (data != null) {
                JSONObject dataObj = new JSONObject();
                try {
                    dataObj.put("id", data.getId());
                    dataObj.put("externalId", data.getExternalId());
                    dataObj.put("tempId", data.getTempId());
                    dataObj.put("name", data.getName());
                    dataObj.put("externalStartPointId", data.getExternalStartPointId());
                    dataObj.put("externalEndPointId", data.getExternalEndPointId());
                    dataObj.put("tempStartPointId", data.getTempStartPointId());
                    dataObj.put("tempEndPointId", data.getTempEndPointId());
                    dataObj.put("tempEndPointId", data.getTempEndPointId());
                    dataObj.put("startPointId", data.getStartPointId());
                    dataObj.put("endPointId", data.getEndPointId());
                    dataObj.put("bidirectional", data.getBidirectional());
                    dataObj.put("orientation", data.getOrientation());
                    dataObj.put("contentList", buildContentListJsonArray(data.getContentList()));
                    jsonArray.put(dataObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return jsonArray;
    }

    private JSONArray buildZoneJsonArray(List<Zone> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        JSONArray jsonArray = new JSONArray();
        int l = datas.size();
        for (int i = 0; i < l; i++) {
            Zone data = datas.get(i);
            if (data != null) {
                JSONObject dataObj = new JSONObject();
                try {
                    dataObj.put("id", data.getId());
                    dataObj.put("externalId", data.getExternalId());
                    dataObj.put("tempId", data.getTempId());
                    dataObj.put("name", data.getName());
                    dataObj.put("pointList", buildPointListJsonArray(data.getPointList()));
                    dataObj.put("edgeList", buildEdgeListJsonArray(data.getEdgeList()));
                    dataObj.put("contentList", buildContentListJsonArray(data.getContentList()));
                    jsonArray.put(dataObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return jsonArray;
    }

    private JSONArray buildPointListJsonArray(List<Element> pointList) {
        if (pointList == null || pointList.isEmpty()) {
            return null;
        }
        JSONArray pointArray = new JSONArray();
        int len = pointList.size();
        for (int i = 0; i < len; i++) {
            Element element = pointList.get(i);
            if (element != null) {
                JSONObject elementObj = new JSONObject();
                try {
                    elementObj.put("id", element.getId());
                    elementObj.put("externalId", element.getExternalId());
                    elementObj.put("tempId", element.getTempId());
                    pointArray.put(elementObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return pointArray;
    }

    private JSONArray buildEdgeListJsonArray(List<Element> pointList) {
        if (pointList == null || pointList.isEmpty()) {
            return null;
        }
        JSONArray pointArray = new JSONArray();
        int len = pointList.size();
        for (int i = 0; i < len; i++) {
            Element element = pointList.get(i);
            if (element != null) {
                JSONObject elementObj = new JSONObject();
                try {
                    elementObj.put("id", element.getId());
                    elementObj.put("externalId", element.getExternalId());
                    elementObj.put("tempId", element.getTempId());
                    pointArray.put(elementObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return pointArray;
    }

    private JSONArray buildContentListJsonArray(List<ElementContent> datas) {
        if (datas == null || datas.isEmpty()) {
            return null;
        }
        JSONArray jsonArray = new JSONArray();
        int len = datas.size();
        for (int i = 0; i < len; i++) {
            ElementContent item = datas.get(i);
            if (item != null) {
                JSONObject itemObj = new JSONObject();
                try {
                    itemObj.put("code", item.getCode());
                    itemObj.put("content", item.getContent());
                    itemObj.put("robotModelType", item.getRobotModelType());
                    jsonArray.put(itemObj);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return jsonArray;
    }

    private JSONObject buildOldVersionMapInfo(String mapId, MapInfo mapInfo) {
        if (mapInfo == null) {
            return null;
        }
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put(MapJsonKey.MAPINFO.KEY_FLOOR_NUM, mapInfo.getOwnerId());
            jsonObject.put("id", 0);
            jsonObject.put(MapJsonKey.MAPINFO.KEY_FILE_NAME, mapId);
            jsonObject.put("map_name", mapId);
            jsonObject.put(MapJsonKey.MAPINFO.KEY_PARAM, (Object) null);
            jsonObject.put(MapJsonKey.MAPINFO.KEY_STATUS, 0);
            jsonObject.put("nickname", mapInfo.getMapName());
            jsonObject.put(MapJsonKey.MAPINFO.KEY_OWNER_ID, mapInfo.getOwnerId());
            jsonObject.put("permanent", (Object) null);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return jsonObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject buildOldPointsJson(java.lang.String r27, java.util.List<com.ubtechinc.umap.data.Point> r28, java.util.Map<java.lang.String, com.ubtechinc.umap.data.Group> r29) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.write.MapIdJsonFileWriter.buildOldPointsJson(java.lang.String, java.util.List, java.util.Map):org.json.JSONObject");
    }
}
