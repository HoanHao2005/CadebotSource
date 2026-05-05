package com.ubtechinc.umap.utils;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.data.UMapJsonKey;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UMapFileDecoder {
    public static UMapData decodeUMapData(String jsonStr) {
        if (TextUtils.isEmpty(jsonStr)) {
            return null;
        }
        JSONObject jsonRootObj = null;
        try {
            jsonRootObj = new JSONObject(jsonStr);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return decodeUMapData(jsonRootObj, null);
    }

    public static UMapData decodeUMapData(JSONObject jsonRootObj, Gson gson) {
        UMapData mapData = null;
        if (jsonRootObj == null) {
            return null;
        }
        if (gson == null) {
            gson = new Gson();
        }
        try {
            mapData = new UMapData();
            UMapData.MetaData metaData = decodeUMapInfo(jsonRootObj, gson);
            if (metaData == null) {
                return null;
            }
            mapData.setMetadata(metaData);
            int[][] imgData = decodeUMapImgData(jsonRootObj);
            if (imgData == null) {
                return null;
            }
            mapData.setMapdata(imgData);
            mapData.setPoints(decodeUMapPoints(jsonRootObj, gson, "point"));
            mapData.setQrCodes(decodeUMapQrcodes(jsonRootObj, gson, UMapJsonKey.KEY_QRCODES));
            mapData.setTracks(decodeUMapTracks(jsonRootObj, gson, "virtual_path"));
            mapData.setVirtualWalls(decodeUMapVirtualWalls(jsonRootObj, gson, "virtual_wall"));
            mapData.setWayPaths(decodeUMapLines(jsonRootObj, gson, UMapJsonKey.KEY_WAY_PATHS));
            mapData.setCliffDatas(decodeUMapLines(jsonRootObj, gson, UMapJsonKey.KEY_CLIFF_DATAS));
            mapData.setLimitSpeedAreas(decodeUMapLines(jsonRootObj, gson, UMapJsonKey.KEY_LIMIT_SPEED_AREAS));
            mapData.setZones(decodeUMapZones(jsonRootObj, gson, "zone"));
            return mapData;
        } catch (Exception e) {
            return mapData;
        }
    }

    public static UMapData.MetaData decodeUMapInfo(JSONObject jsonRootObj, Gson gson) {
        if (jsonRootObj != null && jsonRootObj.has(UMapJsonKey.KEY_METADATA)) {
            try {
                String jsonStr = jsonRootObj.get(UMapJsonKey.KEY_METADATA).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                return (UMapData.MetaData) gson.fromJson(jsonStr, UMapData.MetaData.class);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static int[][] decodeUMapImgData(JSONObject jsonRootObj) {
        if (jsonRootObj != null && jsonRootObj.has(UMapJsonKey.KEY_MAPDATA)) {
            try {
                JSONArray jsonArray = jsonRootObj.getJSONArray(UMapJsonKey.KEY_MAPDATA);
                int il = jsonArray.length();
                int[][] mapData = new int[il][];
                for (int i = 0; i < il; i++) {
                    JSONArray rowArray = jsonArray.getJSONArray(i);
                    int jl = rowArray.length();
                    int[] rows = new int[jl];
                    for (int j = 0; j < jl; j++) {
                        rows[j] = rowArray.getInt(j);
                    }
                    mapData[i] = rows;
                }
                return mapData;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<UMapData.Point> decodeUMapPoints(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<UMapData.Point>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.1
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<UMapData.QrCode> decodeUMapQrcodes(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<UMapData.QrCode>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.2
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<MapRoute> decodeUMapRoutes(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<MapRoute>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.3
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<UMapData.Line> decodeUMapLines(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<UMapData.Line>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.4
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<VirtualPathLine> decodeUMapTracks(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<VirtualPathLine>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.5
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<VirtualWallLine> decodeUMapVirtualWalls(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<VirtualWallLine>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.6
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static List<Zone> decodeUMapZones(JSONObject jsonRootObj, Gson gson, String key) {
        if (jsonRootObj != null && jsonRootObj.has(key)) {
            try {
                String jsonStr = jsonRootObj.get(key).toString();
                if (gson == null) {
                    gson = new Gson();
                }
                Type listType = new TypeToken<ArrayList<Zone>>() { // from class: com.ubtechinc.umap.utils.UMapFileDecoder.7
                }.getType();
                return (List) gson.fromJson(jsonStr, listType);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static Bitmap umapDataToBitmap(int[][] mapData, int imgWidth, int imgHeight) {
        int color;
        if (mapData == null || mapData.length < 1) {
            return null;
        }
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(imgWidth, imgHeight, Bitmap.Config.RGB_565);
            for (int row = 0; row < imgHeight; row++) {
                int[] rowData = mapData[row];
                int rl = rowData.length;
                for (int rawDataIndex = 0; rawDataIndex < rl; rawDataIndex++) {
                    int data = rowData[rawDataIndex];
                    for (int i = 0; i < 16; i++) {
                        int tmp = ((3 << (i * 2)) & data) >>> (i * 2);
                        switch (tmp) {
                            case 0:
                                color = 0;
                                break;
                            case 1:
                                color = 16777215;
                                break;
                            case 2:
                                color = UMapConst.COLOR_UNKNOWN;
                                break;
                            default:
                                color = UMapConst.COLOR_UNKNOWN;
                                break;
                        }
                        int col = (rawDataIndex * 16) + i;
                        if (col < imgWidth) {
                            bitmap.setPixel(col, row, color);
                        }
                    }
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        return bitmap;
    }
}
