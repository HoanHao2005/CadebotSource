package com.ubtechinc.coreservice.robotcontrolsdk.service.map;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.gson.reflect.TypeToken;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapDownloadInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.GetLogicPointsResponse;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.GetNoiseResponse;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.SaveLoginPointsResponse;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ReflectUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.db.DBConst;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: MapLogicParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ>\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010+\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017J>\u0010,\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006-"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapLogicParser;", RobotConst.EMPTY_STR, "mapService", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;)V", "getMapService", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "logicPointsToRoutes", "Ljava/util/ArrayList;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapRoute;", "Lkotlin/collections/ArrayList;", "logicPoints", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", "parseAddPoints", RobotConst.EMPTY_STR, "responseCode", RobotConst.EMPTY_STR, FieldConst.SESSION_ID, RobotConst.EMPTY_STR, "errMsg", "msg", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "parseBooleanResult", "parseChgMap", "parseChgPoints", "parseDelMap", "parseDelPoints", "parseDeleteFtpFile", "parseGetDownloadInfo", "parseGetLogicPoints", "parseGetMapInfo", "parseGetMapList", "parseGetNoise", "parseGetVirtualPath", "parseGetVirtualWall", "parseGetZones", "parseNotifyUploadResultInfo", "parseSaveMap", "parseSavePoints", "parseSetMapImg", "parseSetNoise", "parseSetVirtualPath", "parseSetVirtualWall", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapLogicParser {
    private final MapService mapService;

    public MapLogicParser(MapService mapService) {
        Intrinsics.checkNotNullParameter(mapService, "mapService");
        this.mapService = mapService;
    }

    public final MapService getMapService() {
        return this.mapService;
    }

    public final void parseGetMapInfo(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                LogicMapInfo mapInfo = (LogicMapInfo) JsonDecoder.INSTANCE.decode(msg, LogicMapInfo.class);
                if (mapInfo == null) {
                    task.reject(new CodeException(1003));
                    return;
                } else {
                    task.resolve(mapInfo);
                    return;
                }
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseGetMapList(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                Type type = new TypeToken<List<? extends LogicMapInfo>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapLogicParser$parseGetMapList$1$type$1
                }.getType();
                JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(type, "type");
                List mapList = (List) companion.decode(msg, type);
                if (mapList == null) {
                    mapList = new ArrayList(0);
                }
                task.resolve(mapList);
                return;
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseSaveMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseChgMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseDelMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetLogicPoints(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        LogicMapPoint logicMapPoint;
        if (task != null) {
            boolean z = true;
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                GetLogicPointsResponse response = (GetLogicPointsResponse) JsonDecoder.INSTANCE.decode(msg, GetLogicPointsResponse.class);
                if (response == null) {
                    if (task.getOperatorType() == 1) {
                        task.reject(new CodeException(1003));
                        return;
                    }
                    if (task.getOperatorType() == 100) {
                        task.reject(new CodeException(1003));
                        return;
                    } else if (task.getOperatorType() == 101) {
                        task.reject(new CodeException(1003));
                        return;
                    } else {
                        task.reject(new CodeException(1003));
                        return;
                    }
                }
                if (task.getOperatorType() == 1) {
                    List<LogicMapPoint> list = response.getList();
                    if (list == null || (logicMapPoint = list.get(0)) == null) {
                        logicMapPoint = null;
                    }
                    task.resolve(logicMapPoint);
                    return;
                }
                if (task.getOperatorType() == 100) {
                    List routes = null;
                    List<LogicMapPoint> list2 = response.getList();
                    if (list2 != null && !list2.isEmpty()) {
                        z = false;
                    }
                    if (!z) {
                        List routes2 = logicPointsToRoutes(response.getList());
                        routes = routes2;
                    }
                    task.resolve(routes);
                    return;
                }
                if (task.getOperatorType() == 101) {
                    List routes3 = null;
                    List<LogicMapPoint> list3 = response.getList();
                    if (!(list3 == null || list3.isEmpty())) {
                        List routes4 = logicPointsToRoutes(response.getList());
                        routes3 = routes4;
                    }
                    MapRoute route = null;
                    if (task.getOriginRequestParam() != null && (task.getOriginRequestParam() instanceof String)) {
                        List list4 = routes3;
                        if (list4 != null && !list4.isEmpty()) {
                            z = false;
                        }
                        if (!z) {
                            Object originRequestParam = task.getOriginRequestParam();
                            if (originRequestParam == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            String routeId = (String) originRequestParam;
                            Iterator<MapRoute> it = routes3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                MapRoute item = it.next();
                                if (item != null && Intrinsics.areEqual(routeId, item.getId())) {
                                    route = item;
                                    break;
                                }
                            }
                        }
                    }
                    task.resolve(route);
                    return;
                }
                task.resolve(response.getList());
                return;
            }
            if (task.getOperatorType() == 1) {
                task.reject(new CodeException(1003));
                return;
            }
            if (task.getOperatorType() == 100) {
                task.reject(new CodeException(1003));
            } else if (task.getOperatorType() == 101) {
                task.reject(new CodeException(1003));
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final ArrayList<MapRoute> logicPointsToRoutes(List<? extends LogicMapPoint> logicPoints) {
        LogicMapPoint routeItem;
        ArrayList<MapRoute> arrayList = new ArrayList<>();
        ArrayList<LogicMapPoint> routePoints = new ArrayList();
        List<? extends LogicMapPoint> list = logicPoints;
        if (!(list == null || list.isEmpty())) {
            Map itemMaps = new ArrayMap();
            for (LogicMapPoint item : logicPoints) {
                if (item != null) {
                    if (Intrinsics.areEqual("route", item.getPointType())) {
                        routePoints.add(item);
                    } else if (item.getPointId() != null) {
                        itemMaps.put(item.getPointId(), item);
                    }
                }
            }
            if ((!routePoints.isEmpty()) && (!itemMaps.isEmpty())) {
                for (LogicMapPoint item2 : routePoints) {
                    if (item2 != null) {
                        String params = item2.getParams();
                        if (!TextUtils.isEmpty(params)) {
                            Intrinsics.checkNotNull(params);
                            Collection $this$toTypedArray$iv = new Regex("\\|\\-\\|").split(params, 0);
                            Object[] array = $this$toTypedArray$iv.toArray(new String[0]);
                            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            String[] ids = (String[]) array;
                            if (ids != null) {
                                if (!(ids.length == 0)) {
                                    ArrayList routeItems = new ArrayList(ids.length);
                                    for (String itemId : ids) {
                                        if (!TextUtils.isEmpty(itemId) && (routeItem = (LogicMapPoint) itemMaps.get(itemId)) != null) {
                                            routeItems.add(routeItem);
                                        }
                                    }
                                    arrayList.add(new MapRoute(item2.getPointId(), item2.getNickname(), routeItems));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void parseSavePoints(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.reject(new CodeException(responseCode));
            } else {
                if (msg != null) {
                    JSONObject jsonObj = new JSONObject((String) msg);
                    String md5 = jsonObj.optString("md5");
                    int total = jsonObj.optInt("total");
                    task.resolve(new SaveLoginPointsResponse(true, total, md5));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
    }

    public final void parseAddPoints(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseChgPoints(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseDelPoints(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetDownloadInfo(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                MapDownloadInfo mapDownloadInfo = (MapDownloadInfo) JsonDecoder.INSTANCE.decode(msg, MapDownloadInfo.class);
                if (mapDownloadInfo == null || TextUtils.isEmpty(mapDownloadInfo.getFtpUrl())) {
                    task.reject(new CodeException(responseCode, "no download url or url is empty"));
                    return;
                }
                String ftpUrl = mapDownloadInfo.getFtpUrl();
                Intrinsics.checkNotNull(ftpUrl);
                int lastIndex = StringsKt.lastIndexOf$default((CharSequence) ftpUrl, File.separatorChar, 0, false, 6, (Object) null);
                String ftpUrl2 = mapDownloadInfo.getFtpUrl();
                Intrinsics.checkNotNull(ftpUrl2);
                int len = ftpUrl2.length();
                if (lastIndex >= 0 && lastIndex < len) {
                    String ftpUrl3 = mapDownloadInfo.getFtpUrl();
                    Intrinsics.checkNotNull(ftpUrl3);
                    String strSubstring = ftpUrl3.substring(0, lastIndex);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    mapDownloadInfo.setDir(strSubstring);
                    int start = lastIndex + 1;
                    if (start < len) {
                        String ftpUrl4 = mapDownloadInfo.getFtpUrl();
                        Intrinsics.checkNotNull(ftpUrl4);
                        String strSubstring2 = ftpUrl4.substring(start);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                        mapDownloadInfo.setFileName(strSubstring2);
                    }
                }
                task.resolve(mapDownloadInfo);
                return;
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseNotifyUploadResultInfo(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetVirtualWall(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
                Type type = new TypeToken<List<VirtualWallLine>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapLogicParser$parseGetVirtualWall$lambda-12$$inlined$genericType$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…eList<VirtualWallLine>>()");
                List lines = (List) companion.decode(msg, type);
                task.resolve(lines);
                return;
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseSetVirtualWall(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetVirtualPath(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
                Type type = new TypeToken<List<VirtualPathLine>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapLogicParser$parseGetVirtualPath$lambda-14$$inlined$genericType$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…eList<VirtualPathLine>>()");
                List lines = (List) companion.decode(msg, type);
                task.resolve(lines);
                return;
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseSetVirtualPath(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetNoise(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                GetNoiseResponse response = (GetNoiseResponse) JsonDecoder.INSTANCE.decode(msg, GetNoiseResponse.class);
                task.resolve(response != null ? response.getList() : null);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseSetNoise(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseSetMapImg(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseDeleteFtpFile(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseBooleanResult(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseGetZones(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
                Type type = new TypeToken<List<Zone>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapLogicParser$parseGetZones$lambda-21$$inlined$genericType$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType<MutableList<Zone>>()");
                List datas = (List) companion.decode(msg, type);
                task.resolve(datas);
                return;
            }
            task.reject(new CodeException(responseCode));
        }
    }
}
