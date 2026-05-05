package com.ubtechinc.coreservice.robotcontrolsdk.service.map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.GetMapJsonResponse;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ReflectUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MapJsonItemParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\fJ>\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\fJc\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapJsonItemParser;", RobotConst.EMPTY_STR, "()V", "parseGetMapJsonItems", RobotConst.EMPTY_STR, "responseCode", RobotConst.EMPTY_STR, FieldConst.SESSION_ID, RobotConst.EMPTY_STR, "errMsg", "msg", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "parseSetMapJsonItems", "toMapJsonItemCmdContent", "Lorg/json/JSONObject;", "mapId", "virtualPaths", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", "virtualWalls", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualWallLine;", "qrcodes", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "zones", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Zone;", "objects", RobotConst.EMPTY_STR, "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;[Ljava/lang/Object;)Lorg/json/JSONObject;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapJsonItemParser {
    public static final MapJsonItemParser INSTANCE = new MapJsonItemParser();

    private MapJsonItemParser() {
    }

    public final JSONObject toMapJsonItemCmdContent(String mapId, List<VirtualPathLine> virtualPaths, List<VirtualWallLine> virtualWalls, List<? extends QrcodePoint> qrcodes, List<Zone> zones, Object[] objects) throws JSONException {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Gson gsonObj = new Gson();
        JSONObject backArr = new JSONObject();
        backArr.put("map_name", mapId);
        if (qrcodes != null) {
            JSONArray inArr = new JSONArray(gsonObj.toJson(qrcodes));
            backArr.put("qrcode", inArr);
        }
        if (zones != null) {
            JSONArray inArr2 = new JSONArray(gsonObj.toJson(zones));
            backArr.put("zone", inArr2);
        }
        if (virtualPaths != null) {
            JSONArray inArr3 = new JSONArray(gsonObj.toJson(virtualPaths));
            backArr.put("virtual_path", inArr3);
        }
        if (virtualWalls != null) {
            JSONArray inArr4 = new JSONArray(gsonObj.toJson(virtualWalls));
            backArr.put("virtual_wall", inArr4);
        }
        return backArr;
    }

    public final void parseGetMapJsonItems(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        LogUtils.d("parseGetMapJsonItems 000 msg：" + msg);
        if (task != null) {
            LogUtils.d("parseGetMapJsonItems 111 responseCode: " + responseCode);
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                LogUtils.d("parseGetMapJsonItems 222");
                if (msg != null) {
                    JSONObject initJsonObj = new JSONObject((String) msg);
                    GetMapJsonResponse backObj = new GetMapJsonResponse(null, null, null, null, null, 31, null);
                    backObj.setMd5(initJsonObj.optString("md5"));
                    JSONArray jsonArr = initJsonObj.optJSONArray("qrcode");
                    if (jsonArr != null) {
                        JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                        String string = jsonArr.toString();
                        ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
                        Type type = new TypeToken<List<QrcodePoint>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapJsonItemParser$parseGetMapJsonItems$lambda-8$lambda-4$$inlined$genericType$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…tableList<QrcodePoint>>()");
                        backObj.setQrcodes((List) companion.decode(string, type));
                    }
                    JSONArray jsonArr2 = initJsonObj.optJSONArray("zone");
                    if (jsonArr2 != null) {
                        JsonDecoder.Companion companion2 = JsonDecoder.INSTANCE;
                        String string2 = jsonArr2.toString();
                        ReflectUtils reflectUtils2 = ReflectUtils.INSTANCE;
                        Type type2 = new TypeToken<List<Zone>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapJsonItemParser$parseGetMapJsonItems$lambda-8$lambda-5$$inlined$genericType$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "ReflectUtils.genericType<MutableList<Zone>>()");
                        backObj.setZones((List) companion2.decode(string2, type2));
                    }
                    JSONArray jsonArr3 = initJsonObj.optJSONArray("virtual_path");
                    LogUtils.d("parseGetMapJsonItems 333 jsonArr： " + jsonArr3);
                    if (jsonArr3 != null) {
                        JsonDecoder.Companion companion3 = JsonDecoder.INSTANCE;
                        String string3 = jsonArr3.toString();
                        ReflectUtils reflectUtils3 = ReflectUtils.INSTANCE;
                        Type type3 = new TypeToken<List<VirtualPathLine>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapJsonItemParser$parseGetMapJsonItems$lambda-8$lambda-6$$inlined$genericType$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "ReflectUtils.genericType…eList<VirtualPathLine>>()");
                        backObj.setVirtualPaths((List) companion3.decode(string3, type3));
                    }
                    JSONArray jsonArr4 = initJsonObj.optJSONArray("virtual_wall");
                    LogUtils.d("parseGetMapJsonItems 444 jsonArr： " + jsonArr4);
                    if (jsonArr4 != null) {
                        JsonDecoder.Companion companion4 = JsonDecoder.INSTANCE;
                        String string4 = jsonArr4.toString();
                        ReflectUtils reflectUtils4 = ReflectUtils.INSTANCE;
                        Type type4 = new TypeToken<List<VirtualWallLine>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapJsonItemParser$parseGetMapJsonItems$lambda-8$lambda-7$$inlined$genericType$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type4, "ReflectUtils.genericType…eList<VirtualWallLine>>()");
                        backObj.setVirtualWalls((List) companion4.decode(string4, type4));
                    }
                    LogUtils.d("parseGetMapJsonItems 555");
                    task.resolve(backObj);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseSetMapJsonItems(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.reject(new CodeException(responseCode));
            } else {
                if (msg != null) {
                    JSONObject jsonObj = new JSONObject((String) msg);
                    String md5 = jsonObj.optString("md5");
                    task.resolve(new WithMd5Response(true, md5));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
    }
}
