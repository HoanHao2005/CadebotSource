package com.ubtechinc.coreservice.robotcontrolsdk.service.map;

import android.text.TextUtils;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRealTimeState;
import com.ubtechinc.coreservice.robotcontrol.message.map.Point;
import com.ubtechinc.coreservice.robotcontrol.message.map.Pointer;
import com.ubtechinc.coreservice.robotcontrol.message.map.PointsChangedMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.MapInfoNotify;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.MapMetaData;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Origin;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Pose;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.ResponseDownloadMap;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.ResponseGetMarker;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.ResponseMarker;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ReflectUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.MapJsonKey;
import com.ubtechinc.umap.db.DBConst;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MapResponseParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ#\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J>\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJF\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010 \u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010!\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ:\u0010#\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010$\u001a\u0004\u0018\u00010%J \u0010&\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ \u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ \u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ \u0010)\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ \u0010*\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ \u0010+\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ>\u0010,\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJF\u0010-\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010.\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aJ>\u0010/\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapResponseParser;", RobotConst.EMPTY_STR, "mapService", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;)V", "getMapService", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "filterByName", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/ResponseMarker;", "markders", RobotConst.EMPTY_STR, "name", RobotConst.EMPTY_STR, "notifyDoSetMapInfo", RobotConst.EMPTY_STR, NotificationCompat.CATEGORY_SERVICE, "mapInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseBuildMap", "responseCode", RobotConst.EMPTY_STR, FieldConst.SESSION_ID, "errMsg", "msg", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "parseBuildMapResult", RobotConst.EMPTY_STR, "parseDeleteMap", "parseDownloadMap", "parseGetMapInfo", "parseGetQrCode", "parseImportQrcode", "parseMarker", "parseNavigationResult", "contentObj", "Lorg/json/JSONObject;", "parseNotifyMapInfo", "parseNotifyMapInfoInner", "parseNotifyPointsChanged", "parseNotifyQrcode", "parseNotifyRealState", "parseNotifyScanToQrcode", "parsePointReachable", "parseRelocateResult", "parseStopBuildMap", "parseUploadMap", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapResponseParser {
    private final MapService mapService;

    public MapResponseParser(MapService mapService) {
        Intrinsics.checkNotNullParameter(mapService, "mapService");
        this.mapService = mapService;
    }

    public final MapService getMapService() {
        return this.mapService;
    }

    public final ResponseMarker filterByName(List<ResponseMarker> markders, String name) {
        if (markders == null || TextUtils.isEmpty(name)) {
            return null;
        }
        for (ResponseMarker item : markders) {
            if (item != null && StringsKt.equals$default(name, item.getName(), false, 2, null)) {
                return item;
            }
        }
        return null;
    }

    public final void parseMarker(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            List markers = null;
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                ResponseGetMarker responseGetMarkers = (ResponseGetMarker) JsonDecoder.INSTANCE.decode(msg, ResponseGetMarker.class);
                String[] markerArrs = null;
                if ((responseGetMarkers != null ? responseGetMarkers.getMarkers() : null) == null) {
                } else {
                    markerArrs = responseGetMarkers.getMarkers();
                }
                if (markerArrs == null) {
                    List markers2 = new ArrayList(0);
                    markers = markers2;
                } else {
                    int i = 0;
                    int size = markerArrs.length;
                    List markers3 = new ArrayList(size / 3);
                    markers = markers3;
                    while (i < size) {
                        int i2 = i + 1;
                        String name = markerArrs[i];
                        if (i2 >= size) {
                            break;
                        }
                        int i3 = i2 + 1;
                        float x = Float.parseFloat(markerArrs[i2]);
                        if (i3 >= size) {
                            break;
                        }
                        int i4 = i3 + 1;
                        float y = Float.parseFloat(markerArrs[i3]);
                        if (i4 >= size) {
                            break;
                        }
                        int i5 = i4 + 1;
                        float theta = Float.parseFloat(markerArrs[i4]);
                        ResponseMarker marker = new ResponseMarker(name, x, y, theta);
                        ((ArrayList) markers).add(marker);
                        i = i5;
                    }
                    ((ArrayList) markers).size();
                }
            }
            switch (task.getOperatorType()) {
                case 0:
                    if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.reject(new CodeException(responseCode));
                    } else {
                        task.resolve(markers);
                    }
                    break;
                case 1:
                    if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.reject(new CodeException(responseCode));
                    } else {
                        task.resolve(markers);
                    }
                    break;
                case 2:
                    if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.reject(new CodeException(responseCode));
                    } else {
                        task.resolve(markers);
                    }
                    break;
                case 3:
                    if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.reject(new CodeException(responseCode));
                    } else {
                        task.resolve(markers);
                    }
                    break;
                case 4:
                    if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.reject(new CodeException(responseCode));
                    } else {
                        task.resolve(true);
                    }
                    break;
            }
        }
    }

    public final void parseDownloadMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                ResponseDownloadMap responseDownloadMap = (ResponseDownloadMap) JsonDecoder.INSTANCE.decode(msg, ResponseGetMarker.class);
                if ((responseDownloadMap != null ? responseDownloadMap.getUrl() : null) == null) {
                    task.reject(new CodeException(1003));
                    return;
                } else {
                    String url = responseDownloadMap != null ? responseDownloadMap.getUrl() : null;
                    task.resolve(url);
                    return;
                }
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseUploadMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                ResponseDownloadMap responseDownloadMap = (ResponseDownloadMap) JsonDecoder.INSTANCE.decode(msg, ResponseGetMarker.class);
                if ((responseDownloadMap != null ? responseDownloadMap.getUrl() : null) == null) {
                    task.reject(new CodeException(1003));
                    return;
                } else {
                    String url = responseDownloadMap != null ? responseDownloadMap.getUrl() : null;
                    task.resolve(url);
                    return;
                }
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseDeleteMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseBuildMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isBuildMappCode(responseCode)) {
                if (LogConfig.enableTcpAll()) {
                    LogUtils.d(MapService.TAG, "response_stop_mapping: 异步 responseCode: " + responseCode);
                }
                if (MapUtils.INSTANCE.isSaveMappSuccess(responseCode)) {
                    task.resolve(true);
                    return;
                } else {
                    task.reject(new CodeException(responseCode));
                    return;
                }
            }
            switch (task.getOperatorType()) {
                case 1:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 2:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 3:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 4:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
            }
        }
    }

    public final boolean parseBuildMapResult(MapService service, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(service, "service");
        if (task == null) {
            return false;
        }
        String requestTitle = task.getOriginRequestTitle();
        if (TextUtils.equals(Navigation.MSG_STOP_BUILD_MAP, requestTitle)) {
            LogUtils.d("response_mapping parseBuildMapResult from stop_build_map code: " + responseCode);
            if (MapUtils.INSTANCE.isBuildMappCode(responseCode)) {
                WithMd5Response withMd5Response = new WithMd5Response(false, null, 3, null);
                if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                    if (msg != null) {
                        JSONObject jsonObj = new JSONObject((String) msg);
                        String md5 = jsonObj.optString("md5");
                        withMd5Response.setMd5(md5);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                boolean isSuccess = true;
                if (3000 != responseCode && (task.getOperatorType() == 1 || task.getOperatorType() == 3)) {
                    isSuccess = false;
                }
                if (isSuccess) {
                    task.resolve(withMd5Response);
                } else {
                    task.reject(new CodeException(responseCode));
                }
            } else if (MapService.INSTANCE.get().isBuildingMap()) {
                task.reject(new CodeException(responseCode));
            } else {
                WithMd5Response withMd5Response2 = new WithMd5Response(false, null, 3, null);
                if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                    if (msg != null) {
                        JSONObject jsonObj2 = new JSONObject((String) msg);
                        String md52 = jsonObj2.optString("md5");
                        withMd5Response2.setMd5(md52);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                task.resolve(withMd5Response2);
            }
            return true;
        }
        if (!TextUtils.equals(Navigation.MSG_BUILD_MAP, requestTitle)) {
            return false;
        }
        LogUtils.d("response_mapping parseBuildMapResult from build_map code: " + responseCode);
        if (MapUtils.INSTANCE.isBuildMappCode(responseCode)) {
            if (LogConfig.enableTcpAll()) {
                LogUtils.d(MapService.TAG, "response_stop_mapping: 异步 responseCode: " + responseCode);
            }
            if (MapUtils.INSTANCE.isSaveMappSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        } else if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
            task.resolve(true);
        } else {
            task.reject(new CodeException(responseCode));
        }
        return true;
    }

    public final void parseStopBuildMap(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            switch (task.getOperatorType()) {
                case 1:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 2:
                    if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
            }
        }
    }

    public final void parsePointReachable(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                Pointer pointer = (Pointer) JsonDecoder.INSTANCE.decode(msg, Pointer.class);
                if (pointer == null) {
                    task.reject(new CodeException(1003));
                    return;
                } else {
                    task.resolve(pointer);
                    return;
                }
            }
            task.reject(new CodeException(responseCode));
        }
    }

    public final void parseGetMapInfo(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (!MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.reject(new CodeException(responseCode));
                return;
            }
            if (msg == null || !(msg instanceof String)) {
                int i = 1003;
                task.reject(new CodeException(i));
                return;
            }
            JSONObject jsonObject = new JSONObject((String) msg);
            String base64 = jsonObject.optString("base64");
            JSONObject infoObj = jsonObject.optJSONObject("info");
            jsonObject.optString("map_name");
            int onwerId = jsonObject.optInt(MapJsonKey.MAPINFO.KEY_OWNER_ID);
            if (infoObj == null || TextUtils.isEmpty(base64)) {
                int i2 = 1003;
                task.reject(new CodeException(i2));
                return;
            }
            int width = infoObj.optInt("width");
            int height = infoObj.optInt("height");
            double resolution = infoObj.optDouble("resolution");
            JSONArray originArr = infoObj.optJSONArray("origin");
            Intrinsics.checkNotNullExpressionValue(originArr, "infoObj.optJSONArray(\"origin\")");
            if (originArr == null || originArr.length() < 3) {
                task.reject(new CodeException(1003));
                return;
            }
            float ox = (float) originArr.optDouble(0);
            float oy = (float) originArr.optDouble(1);
            float oz = (float) originArr.optDouble(2);
            MapUtils.Companion companion = MapUtils.INSTANCE;
            Intrinsics.checkNotNull(base64);
            String base64Md5 = companion.md5(base64);
            MapInfo mapInfo = new MapInfo(null, 0.0f, 0.0f, 0.0f, null, null, null, null, 0, FrameMetricsAggregator.EVERY_DURATION, null);
            mapInfo.setWidth(width);
            mapInfo.setHeight(height);
            mapInfo.setResolution((float) resolution);
            mapInfo.setOrigin(new MapOrigin(ox, oy, oz));
            mapInfo.setBase64(base64);
            mapInfo.setBase64Md5(base64Md5);
            mapInfo.setOnwerId(onwerId);
            if (LogConfig.enableTcpAll()) {
                LogUtils.d("parseGetMapInfo mapInfo md5：" + mapInfo.getBase64Md5() + "; mapInfo: " + mapInfo);
            }
            task.resolve(mapInfo);
        }
    }

    public final void parseNotifyRealState(MapService service, int responseCode, String msg) {
        Location currLocation;
        Intrinsics.checkNotNullParameter(service, "service");
        MapRealTimeState realTimeState = (MapRealTimeState) JsonDecoder.INSTANCE.decode((Object) msg, MapRealTimeState.class);
        Location location = null;
        synchronized (Location.class) {
            currLocation = service.getCurrLocation();
            Unit unit = Unit.INSTANCE;
        }
        boolean isLocationChanged = false;
        if (realTimeState != null && MapUtils.INSTANCE.isDiffLocation(currLocation, realTimeState.getPoseX(), realTimeState.getPoseY(), realTimeState.getPoseTheta())) {
            synchronized (Location.class) {
                if (currLocation == null) {
                    location = new Location(new Point(realTimeState.getPoseX(), realTimeState.getPoseY()), 0.0f, realTimeState.getPoseTheta());
                } else {
                    location = currLocation;
                    Point point = location.getPoint();
                    if (point == null) {
                        location.setPoint(new Point(realTimeState.getPoseX(), realTimeState.getPoseY()));
                    } else {
                        point.setX(realTimeState.getPoseX());
                        point.setY(realTimeState.getPoseY());
                    }
                    location.setRotation(realTimeState.getPoseTheta());
                }
                Unit unit2 = Unit.INSTANCE;
            }
            isLocationChanged = true;
        }
        if (isLocationChanged) {
            service.doSetLocationInfo(location);
        }
        service.onGetLocation(location);
        switch (responseCode) {
            case 2004:
                service.getReLocating().set(false);
                service.getNavigating().set(false);
                return;
            case 2005:
                service.getReLocating().set(true);
                ProgressiveAsyncTask<Object, CodeException, MapProgress> reLocationTask = service.getReLocationTask();
                if (reLocationTask != null && isLocationChanged) {
                    reLocationTask.report(new MapProgress(MapProgress.PROGRESS_LOCATION_CHANGED));
                    reLocationTask.callAlways(responseCode, null, null);
                    return;
                }
                return;
            case MapConst.REAL_IDLE /* 2006 */:
                service.getReLocating().set(false);
                service.getNavigating().set(false);
                return;
            case MapConst.REAL_NAVGATING /* 2007 */:
                service.getNavigating().set(true);
                ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationTask = service.getNavigationTask();
                if (navigationTask != null && isLocationChanged) {
                    navigationTask.report(new MapProgress(MapProgress.PROGRESS_LOCATION_CHANGED));
                    navigationTask.callAlways(responseCode, null, null);
                    return;
                }
                return;
            case MapConst.REAL_CHASSIS_MOVING /* 2008 */:
            default:
                return;
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
                service.getReLocating().set(false);
                service.getNavigating().set(false);
                return;
            case MapConst.REAL_ERROR /* 2010 */:
                service.getReLocating().set(false);
                service.getNavigating().set(false);
                return;
        }
    }

    public final void parseNotifyMapInfo(MapService service, int responseCode, String msg) {
        Pose pose;
        Intrinsics.checkNotNullParameter(service, "service");
        if (TextUtils.isEmpty(msg)) {
            LogUtils.d("parseNotifyMapInfo msg is emtpy：");
            return;
        }
        MapInfoNotify mapInfoNotify = (MapInfoNotify) new Gson().fromJson(msg, MapInfoNotify.class);
        if ((mapInfoNotify != null ? mapInfoNotify.getMapMetaData() : null) == null || TextUtils.isEmpty(mapInfoNotify.getBase64())) {
            LogUtils.d("parseNotifyMapInfo mapMetaData or base64 is emtpy");
            return;
        }
        MapUtils.Companion companion = MapUtils.INSTANCE;
        String base64 = mapInfoNotify.getBase64();
        Intrinsics.checkNotNull(base64);
        mapInfoNotify.setBase64Md5(companion.md5(base64));
        MapMetaData mapMetaData = mapInfoNotify.getMapMetaData();
        Intrinsics.checkNotNull(mapMetaData);
        Origin origin = mapMetaData.getOrigin();
        if (origin == null || (pose = origin.getPose()) == null) {
            return;
        }
        MapInfo mapInfo = new MapInfo(null, 0.0f, 0.0f, 0.0f, null, null, null, null, 0, FrameMetricsAggregator.EVERY_DURATION, null);
        mapInfo.setWidth(mapMetaData.getWidth());
        mapInfo.setHeight(mapMetaData.getHeight());
        mapInfo.setResolution(mapMetaData.getResolution());
        mapInfo.setOrigin(new MapOrigin(pose.getX(), pose.getY(), pose.getTheta()));
        mapInfo.setBase64(mapInfoNotify.getBase64());
        mapInfo.setBase64Md5(mapInfoNotify.getBase64Md5());
        if (LogConfig.enableTcpAll()) {
            LogUtils.d("parseNotifyMapInfo mapInfo md5：" + mapInfo.getBase64Md5() + "; mapInfo: " + mapInfo);
        }
        service.doSetMapInfo(mapInfo);
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$notifyDoSetMapInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: MapResponseParser.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$notifyDoSetMapInfo$2", f = "MapResponseParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapInfo $mapInfo;
        final /* synthetic */ MapService $service;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapService mapService, MapInfo mapInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$service = mapService;
            this.$mapInfo = mapInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$service, this.$mapInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$service.doSetMapInfo(this.$mapInfo);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object notifyDoSetMapInfo(MapService service, MapInfo mapInfo, Continuation<? super Unit> continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(service, mapInfo, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void parseNotifyMapInfoInner(MapService service, int responseCode, String msg) {
        Pose pose;
        Intrinsics.checkNotNullParameter(service, "service");
        MapInfoNotify mapInfoNotify = (MapInfoNotify) new Gson().fromJson(msg, MapInfoNotify.class);
        if (mapInfoNotify == null || mapInfoNotify.getMapMetaData() == null || mapInfoNotify.getData() == null) {
            return;
        }
        byte[] data = mapInfoNotify.getData();
        Intrinsics.checkNotNull(data);
        if (data.length < 1) {
            return;
        }
        MapMetaData mapMetaData = mapInfoNotify.getMapMetaData();
        Intrinsics.checkNotNull(mapMetaData);
        Origin origin = mapMetaData.getOrigin();
        if (origin == null || (pose = origin.getPose()) == null) {
            return;
        }
        MapInfo mapInfo = new MapInfo(null, 0.0f, 0.0f, 0.0f, null, null, null, null, 0, FrameMetricsAggregator.EVERY_DURATION, null);
        mapInfo.setWidth(mapMetaData.getWidth());
        mapInfo.setHeight(mapMetaData.getHeight());
        mapInfo.setResolution(mapMetaData.getResolution());
        mapInfo.setOrigin(new MapOrigin(pose.getX(), pose.getY(), pose.getTheta()));
        mapInfo.setImgData(mapInfoNotify.getData());
        synchronized (MapInfo.class) {
            if (MapUtils.INSTANCE.isDiffMapInfo(service.getMapInfo(), mapInfo)) {
                if (LogConfig.enableTcpAll()) {
                    LogUtils.d("parseNotifyMapInfo mapInfo isDiff");
                }
                service.doSetMapInfo(mapInfo);
            } else if (LogConfig.enableTcpAll()) {
                LogUtils.d("parseNotifyMapInfo mapInfo is same");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void parseGetQrCode(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            List markers = null;
            boolean isSuccess = MapUtils.INSTANCE.isResponseSuccess(responseCode);
            if (isSuccess) {
                JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
                ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
                Type type = new TypeToken<List<QrcodePoint>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$parseGetQrCode$lambda-15$$inlined$genericType$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…tableList<QrcodePoint>>()");
                markers = (List) companion.decode(msg, type);
                if (markers == null) {
                    List markers2 = new ArrayList(0);
                    markers = markers2;
                }
            }
            switch (task.getOperatorType()) {
                case 0:
                    if (isSuccess) {
                        task.resolve(markers);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 1:
                    if (isSuccess) {
                        task.resolve(markers);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 2:
                    if (isSuccess) {
                        task.resolve(markers);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 3:
                    if (isSuccess) {
                        task.resolve(markers);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
                case 4:
                    if (isSuccess) {
                        task.resolve(true);
                    } else {
                        task.reject(new CodeException(responseCode));
                    }
                    break;
            }
        }
    }

    public final void parseImportQrcode(int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        if (task != null) {
            if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
                task.resolve(true);
            } else {
                task.reject(new CodeException(responseCode));
            }
        }
    }

    public final void parseNotifyQrcode(MapService service, int responseCode, String msg) {
        Intrinsics.checkNotNullParameter(service, "service");
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        List list = null;
        boolean isSuccess = MapUtils.INSTANCE.isResponseSuccess(responseCode);
        if (isSuccess) {
            JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
            ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
            Type type = new TypeToken<List<QrcodePoint>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$parseNotifyQrcode$$inlined$genericType$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…tableList<QrcodePoint>>()");
            list = (List) companion.decode(msg, type);
            if (list == null) {
                List qrcodes = new ArrayList(0);
                list = qrcodes;
            }
        }
        if (list != null) {
            service.notifyQrcodeChanged(list);
        }
    }

    public final void parseNotifyScanToQrcode(MapService service, int responseCode, String msg) {
        Intrinsics.checkNotNullParameter(service, "service");
        LogUtils.d("parseNotifyScanToQrcode msg: " + msg);
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        Object qrcode = null;
        try {
            JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
            ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
            Type type = new TypeToken<List<QrcodePoint>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$parseNotifyScanToQrcode$$inlined$genericType$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…tableList<QrcodePoint>>()");
            List qrcodes = (List) companion.decode(msg, type);
            if (qrcodes != null) {
                qrcode = qrcodes.get(0);
            }
        } catch (Throwable e) {
            e.printStackTrace();
            LogUtils.d("parseNotifyScanToQrcode exception: " + e.getMessage());
        }
        LogUtils.d("parseNotifyScanToQrcode qrcode: " + qrcode);
        QrcodePoint it = (QrcodePoint) qrcode;
        if (it != null) {
            service.notifyScanToQrcode(it);
        }
    }

    public final boolean parseNavigationResult(MapService service, AsyncTask<?, ?> task, int responseCode, String sessionId, JSONObject contentObj) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(task, "task");
        LogUtils.d("MapService parseNavigationResult notify_navigation: contentObj: " + (contentObj != null ? contentObj.toString() : null));
        String requestTitle = task.getOriginRequestTitle();
        if (contentObj == null) {
            return false;
        }
        String result = contentObj.optString("result");
        Intrinsics.checkNotNullExpressionValue(result, "it.optString(\"result\")");
        LogUtils.d("MapService parseNavigationResult notify_navigation: result： $" + result + " responseCode： " + responseCode);
        if (responseCode == 0) {
            if (TextUtils.equals(Navigation.MSG_MAP_TO_CANCEL, requestTitle)) {
                LogUtils.d("MapService parseNavigationResult notify_navigation: is cancel nav task, but current is naving");
                service.getNavigating().set(false);
                task.reject(new CodeException(responseCode, result));
                return true;
            }
            LogUtils.d("MapService parseNavigationResult notify_navigation: is nav task, and current naving");
            ProgressiveAsyncTask targetTask = (ProgressiveAsyncTask) task;
            if (Intrinsics.areEqual(result, "start")) {
                LogUtils.d("MapService parseNavigationResult notify_navigation: start");
                targetTask.report(new MapProgress("began", responseCode));
                return false;
            }
            if (Intrinsics.areEqual(result, "finish")) {
                LogUtils.d("MapService parseNavigationResult notify_navigation: finish");
                service.getNavigating().set(false);
                targetTask.report(new MapProgress("ended", responseCode));
                targetTask.resolve(null);
                return true;
            }
            LogUtils.d("MapService parseNavigationResult notify_navigation: else");
            service.getNavigating().set(false);
            targetTask.report(new MapProgress("ended", responseCode));
            targetTask.reject(new CodeException(responseCode, result));
            return true;
        }
        if (TextUtils.equals(Navigation.MSG_MAP_TO_CANCEL, requestTitle)) {
            LogUtils.d("MapService parseNavigationResult notify_navigation: is cancel nav task and nav end by code: " + responseCode);
            service.getNavigating().set(false);
            task.resolve(Integer.valueOf(responseCode));
            return true;
        }
        LogUtils.d("MapService parseNavigationResult notify_navigation: is nav task and nav end by code: " + responseCode);
        ProgressiveAsyncTask targetTask2 = (ProgressiveAsyncTask) task;
        LogUtils.d("MapService parseNavigationResult notify_navigation: finish");
        service.getNavigating().set(false);
        targetTask2.report(new MapProgress("ended", responseCode));
        targetTask2.reject(new CodeException(responseCode, result));
        return true;
    }

    public final boolean parseRelocateResult(MapService service, int responseCode, String sessionId, String errMsg, Object msg, AsyncTask<?, ?> task) {
        Intrinsics.checkNotNullParameter(service, "service");
        String requestTitle = task != null ? task.getOriginRequestTitle() : null;
        boolean isFailCode = MapUtils.INSTANCE.isFailCode(responseCode);
        boolean z = true;
        boolean z2 = false;
        if (MapUtils.INSTANCE.isReLocateCode(responseCode) || responseCode == 0 || isFailCode) {
            if (task != null) {
                if (TextUtils.equals(Navigation.MSG_MAP_RELOCATE_CANCEL, requestTitle)) {
                    LogUtils.d("response_relocate parseRelocateResult finish from request_relocate_cancel code: " + responseCode);
                    if (MapUtils.INSTANCE.isReLocateCode(responseCode)) {
                        service.getReLocating().set(false);
                        task.resolve(0);
                    } else if (service.isLocationing() || isFailCode) {
                        service.getReLocating().set(true);
                        task.reject(new CodeException(responseCode));
                    } else {
                        service.getReLocating().set(false);
                        task.resolve(0);
                    }
                } else if (TextUtils.equals(Navigation.MSG_MAP_RELOCATE, requestTitle)) {
                    LogUtils.d("response_relocate parseRelocateResult finish from request_relocate code: " + responseCode);
                    ProgressiveAsyncTask targetTask = (ProgressiveAsyncTask) task;
                    switch (responseCode) {
                        case 0:
                        case 4000:
                            service.getReLocating().set(false);
                            targetTask.report(new MapProgress("ended"));
                            targetTask.resolve(service.getCurrLocation());
                            break;
                        case MapConst.RELOCATE_FAILD /* 4001 */:
                            service.getReLocating().set(false);
                            targetTask.report(new MapProgress("ended"));
                            targetTask.reject(new CodeException(responseCode, errMsg));
                            break;
                        case MapConst.RELOCATE_CANCEL /* 4002 */:
                            service.getReLocating().set(false);
                            targetTask.report(new MapProgress("ended"));
                            targetTask.reject(new CodeException(responseCode, errMsg));
                            break;
                        default:
                            if (isFailCode) {
                                service.getReLocating().set(false);
                                targetTask.report(new MapProgress("ended"));
                                targetTask.reject(new CodeException(responseCode, errMsg));
                            } else {
                                z = false;
                            }
                            break;
                    }
                } else {
                    z = false;
                }
                z2 = z;
            }
            boolean result = z2;
            return result;
        }
        if (!MapUtils.INSTANCE.isASyncSuccess(responseCode) || !TextUtils.equals(Navigation.MSG_MAP_RELOCATE, requestTitle)) {
            return false;
        }
        LogUtils.d("response_relocate parseRelocateResult start from request_relocate code: " + responseCode);
        if (task != null) {
            service.getReLocating().set(true);
            ((ProgressiveAsyncTask) task).report(new MapProgress("began"));
        }
        return false;
    }

    public final void parseNotifyPointsChanged(MapService service, int responseCode, String msg) {
        Intrinsics.checkNotNullParameter(service, "service");
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        LogUtils.d(MapService.TAG, "noitfyPointsChanged mapping_userpoints_notify: 异步 responseCode: " + responseCode + ", msg: " + msg);
        boolean isSuccess = MapUtils.INSTANCE.isResponseSuccess(responseCode);
        if (isSuccess) {
            JsonDecoder.Companion companion = JsonDecoder.INSTANCE;
            ReflectUtils reflectUtils = ReflectUtils.INSTANCE;
            Type type = new TypeToken<List<PointsChangedMsg>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapResponseParser$parseNotifyPointsChanged$$inlined$genericType$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "ReflectUtils.genericType…List<PointsChangedMsg>>()");
            List<PointsChangedMsg> list = (List) companion.decode(msg, type);
            List<PointsChangedMsg> list2 = list;
            if (!(list2 == null || list2.isEmpty())) {
                service.notifyPointsChanged(list);
            }
        }
    }
}
