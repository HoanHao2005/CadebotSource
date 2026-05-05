package com.ubtechinc.coreservice.robotcontrolsdk.service.map;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.RobotCountNotify;
import com.ubtechinc.coreservice.robotcontrol.message.RobotMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.DockMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapDownloadInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.NoiseArea;
import com.ubtechinc.coreservice.robotcontrol.message.map.PathPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.Point;
import com.ubtechinc.coreservice.robotcontrol.message.map.Pointer;
import com.ubtechinc.coreservice.robotcontrol.message.map.PointsChangedMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestLocationMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestUpDownStopMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.UslamStatusData;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.coreservice.robotcontrol.message.map.request.AddLogicMapPointRequest;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.GetMapJsonResponse;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Pose;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.ResponseMarker;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.SaveLoginPointsResponse;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptorParams;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IRobotCountListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnLocationChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnLocationLossListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnMapInfoChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnNavigateInitListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnPointsChangedListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnQrcodeChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnScanToQrcodeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnUnsetMapListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnUslamStatusChangedListener;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.SyncListWrapper;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.MapJsonKey;
import com.ubtechinc.umap.db.DBConst;
import com.ubtechinc.umap.providers.UMapProvider;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MapService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 ß\u00022\u00020\u00012\u00020\u0002:\u0004ß\u0002à\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001d\u0010\u008d\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u008f\u0001\u001a\u00020v2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001J\u001e\u0010\u0092\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u008f\u0001\u001a\u00020v2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010[H\u0016J3\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0095\u0001\u001a\u00020v2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001J\u001d\u0010\u0099\u0001\u001a\u00030\u008e\u00012\u0013\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0013\u0010\u009b\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u000208H\u0016J\u0013\u0010\u009c\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u00020<H\u0016J\u001f\u0010\u009d\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010?\u001a\u00030\u009f\u0001H\u0016J)\u0010 \u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\u0013\u0010¤\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u00020FH\u0016J2\u0010¥\u0001\u001a\u0016\u0012\f\u0012\n\u0012\u0005\u0012\u00030§\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u0013\u0010¨\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u00020SH\u0016J\u0016\u0010©\u0001\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0016J\u0013\u0010ª\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u00020bH\u0016J\u0015\u0010«\u0001\u001a\u00030\u008e\u00012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010fH\u0016J\u0013\u0010¬\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009a\u0001\u001a\u00020}H\u0016J\u0016\u0010\u00ad\u0001\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016J\u0016\u0010®\u0001\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016J&\u0010¯\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\0Z2\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J'\u0010°\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\0Z2\b\u0010±\u0001\u001a\u00030²\u0001H\u0016J\u001d\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001J)\u0010¶\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0095\u0001\u001a\u00020v2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001J!\u0010·\u0001\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u0017\u0010¸\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J;\u0010¹\u0001\u001a\u0016\u0012\f\u0012\n\u0012\u0005\u0012\u00030§\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\u0007\u0010º\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u001f\u0010»\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010?\u001a\u00030\u009f\u0001H\u0016J \u0010¼\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\b\u0010½\u0001\u001a\u00030\u008e\u0001J\n\u0010¾\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010¿\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010À\u0001\u001a\u00030\u008e\u0001H\u0016J\"\u0010Á\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\n\u0010Â\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Ã\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Ä\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Å\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Æ\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Ç\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010È\u0001\u001a\u00030\u008e\u0001H\u0016J\u001f\u0010É\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010Ê\u0001\u001a\u00020\u0005H\u0016J,\u0010Ë\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050Í\u0001H\u0016¢\u0006\u0003\u0010Î\u0001J\u001f\u0010Ï\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010Ð\u0001\u001a\u00020\u0005H\u0016J\u001f\u0010Ñ\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J+\u0010Ò\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J2\u0010Ó\u0001\u001a\u0016\u0012\f\u0012\n\u0012\u0005\u0012\u00030§\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u0013\u0010Ô\u0001\u001a\u00030\u008e\u00012\t\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010Ö\u0001\u001a\u00030\u008e\u00012\b\u0010?\u001a\u0004\u0018\u00010@J*\u0010×\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u000b\u0010Ø\u0001\u001a\u0004\u0018\u00010@H\u0016J\u000b\u0010Ù\u0001\u001a\u0004\u0018\u00010\u000bH\u0016J\f\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u0001H\u0016J+\u0010Ü\u0001\u001a\u000f\u0012\u0005\u0012\u00030Ý\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u0015\u0010Þ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u001f\u0010ß\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009f\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J\u001e\u0010à\u0001\u001a\u0017\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009f\u00010\u0011\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J!\u0010á\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010£\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010Ê\u0001\u001a\u00020\u0005H\u0016J2\u0010â\u0001\u001a\u0017\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030£\u0001\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\t\u0010ã\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J#\u0010ä\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\"\u0010å\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J3\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\b\u0010æ\u0001\u001a\u00030\u009e\u00012\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J*\u0010ç\u0001\u001a\u000f\u0012\u0005\u0012\u00030è\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\t\u0010é\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010ê\u0001\u001a\u0017\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010Í\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J#\u0010ë\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J2\u0010ì\u0001\u001a\u0016\u0012\f\u0012\n\u0012\u0005\u0012\u00030§\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J&\u0010í\u0001\u001a\u000f\u0012\u0005\u0012\u00030î\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010ï\u0001\u001a\t\u0012\u0005\u0012\u00030î\u00010\u0011H\u0016J(\u0010ð\u0001\u001a\u0018\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030ñ\u0001\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J\u001f\u0010ò\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J\u0015\u0010ó\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J'\u0010ô\u0001\u001a\u0017\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J\"\u0010õ\u0001\u001a\u000f\u0012\u0005\u0012\u00030ö\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J*\u0010÷\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010ø\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\u0007\u0010ù\u0001\u001a\u00020\u0005H\u0016J'\u0010ú\u0001\u001a\u0017\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030ø\u0001\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J(\u0010û\u0001\u001a\u0018\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030ü\u0001\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J(\u0010ý\u0001\u001a\u0018\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030þ\u0001\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J(\u0010ÿ\u0001\u001a\u0018\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u0080\u0002\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J\"\u0010\u0081\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\n\u0010\u0082\u0002\u001a\u00030\u009e\u0001H\u0016J\u000f\u0010$\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0003\u0010\u0083\u0002J\n\u0010\u0084\u0002\u001a\u00030\u009e\u0001H\u0016J\n\u0010\u0085\u0002\u001a\u00030\u009e\u0001H\u0016J\n\u0010\u0086\u0002\u001a\u00030\u009e\u0001H\u0016J\n\u0010\u0087\u0002\u001a\u00030\u009e\u0001H\u0016JF\u0010\u0088\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u0089\u0002\u001a\u00020v2\u0007\u0010µ\u0001\u001a\u00020\u00052\u0007\u0010\u008a\u0002\u001a\u00020v2\t\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010[H\u0016J\n\u0010\u008d\u0002\u001a\u00030\u009e\u0001H\u0016J\n\u0010\u008e\u0002\u001a\u00030\u009e\u0001H\u0016J\n\u0010\u008f\u0002\u001a\u00030\u009e\u0001H\u0016J\u0016\u0010\u0090\u0002\u001a\t\u0012\u0004\u0012\u00020\u00050Í\u0001H\u0016¢\u0006\u0003\u0010\u0091\u0002J3\u0010\u0092\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\0Z2\b\u0010\u0093\u0001\u001a\u00030\u0093\u00022\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J3\u0010\u0094\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\0Z2\b\u0010\u0093\u0001\u001a\u00030\u0095\u00022\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u0018\u0010\u0096\u0002\u001a\u00030\u008e\u00012\u000e\u0010ï\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u00020\u0011J\u0019\u0010\u0098\u0002\u001a\u00030\u008e\u00012\u000f\u0010\u0099\u0002\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0013\u0010\u009a\u0002\u001a\u00030\u008e\u00012\t\b\u0002\u0010\u009b\u0002\u001a\u00020vJ\u0011\u0010\u009c\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u009d\u0002\u001a\u00020\u0012J\b\u0010\u009e\u0002\u001a\u00030\u008e\u0001J>\u0010\u009f\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010 \u0002\u001a\u00020v2\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010¡\u0002\u001a\u00030\u009e\u00012\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J7\u0010¢\u0002\u001a\u00030\u008e\u00012\t\b\u0002\u0010£\u0002\u001a\u00020v2\n\b\u0002\u0010¤\u0002\u001a\u00030¥\u00022\n\b\u0002\u0010¦\u0002\u001a\u00030¥\u00022\n\b\u0002\u0010§\u0002\u001a\u00030¥\u0002J\u0013\u0010¨\u0002\u001a\u00030\u008e\u00012\t\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000bJ\u0013\u0010©\u0002\u001a\u00030\u008e\u00012\t\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010ª\u0002\u001a\u00030\u008e\u00012\b\u0010?\u001a\u0004\u0018\u00010@JY\u0010«\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0089\u0002\u001a\u00020v2\u0007\u0010µ\u0001\u001a\u00020\u00052\u0007\u0010\u008a\u0002\u001a\u00020v2\t\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010[2\u0011\u0010¬\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0016JY\u0010\u00ad\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0089\u0002\u001a\u00020v2\u0007\u0010µ\u0001\u001a\u00020\u00052\u0007\u0010\u008a\u0002\u001a\u00020v2\t\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u00052\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010[2\u0011\u0010¬\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0016J@\u0010®\u0002\u001a\u000f\u0012\u0005\u0012\u00030ö\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010¤\u0002\u001a\u00030¥\u00022\b\u0010¦\u0002\u001a\u00030¥\u00022\b\u0010§\u0002\u001a\u00030¥\u00022\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\"\u0010¯\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J3\u0010°\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\0Z2\b\u0010±\u0002\u001a\u00030²\u00022\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\u001d\u0010³\u0002\u001a\u00030\u009e\u00012\u0013\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0013\u0010´\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u000208H\u0016J\u0013\u0010µ\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u00020<H\u0016J\u0013\u0010¶\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u00020FH\u0016J\u0013\u0010·\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u00020SH\u0016J\u0016\u0010¸\u0002\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0016J\u0013\u0010¹\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u00020bH\u0016J\u0015\u0010º\u0002\u001a\u00030\u008e\u00012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010fH\u0016J\u0013\u0010»\u0002\u001a\u00030\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u00020}H\u0016J\u0016\u0010¼\u0002\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016J\u0016\u0010½\u0002\u001a\u00030\u008e\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016J9\u0010¾\u0002\u001a\u000f\u0012\u0005\u0012\u00030¿\u0002\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010À\u0002\u001a\u00030\u009e\u00012\u000e\u0010ï\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010\u0011H\u0016J*\u0010Á\u0002\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J(\u0010Â\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\u0007\u0010Ã\u0002\u001a\u00020\u0005H\u0016J~\u0010Ä\u0002\u001a\u000f\u0012\u0005\u0012\u00030Å\u0002\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\u0010\u0010Æ\u0002\u001a\u000b\u0012\u0005\u0012\u00030ü\u0001\u0018\u00010\u00112\u0010\u0010Ç\u0002\u001a\u000b\u0012\u0005\u0012\u00030þ\u0001\u0018\u00010\u00112\u000f\u0010È\u0002\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\u0010É\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0002\u0018\u00010\u00112\u0010\u0010Ê\u0002\u001a\u000b\u0012\u0004\u0012\u00020[\u0018\u00010Í\u0001H\u0016¢\u0006\u0003\u0010Ë\u0002J1\u0010Ì\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\u0010\u0010Í\u0002\u001a\u000b\u0012\u0005\u0012\u00030ñ\u0001\u0018\u00010\u0011H\u0016J(\u0010Î\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\u0007\u0010Ã\u0002\u001a\u00020\u0005H\u0016J\u001e\u0010Ï\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0095\u0001\u001a\u00020\u0005H\u0016J:\u0010Ð\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010À\u0002\u001a\u00030\u009e\u00012\u000f\u0010È\u0002\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016J;\u0010Ñ\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010À\u0002\u001a\u00030\u009e\u00012\u0010\u0010Ò\u0002\u001a\u000b\u0012\u0005\u0012\u00030ü\u0001\u0018\u00010\u0011H\u0016J;\u0010Ó\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010À\u0002\u001a\u00030\u009e\u00012\u0010\u0010Ô\u0002\u001a\u000b\u0012\u0005\u0012\u00030þ\u0001\u0018\u00010\u0011H\u0016J;\u0010Õ\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u00052\b\u0010À\u0002\u001a\u00030\u009e\u00012\u0010\u0010É\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0002\u0018\u00010\u0011H\u0016J\"\u0010Ö\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J7\u0010×\u0002\u001a\u000f\u0012\u0005\u0012\u00030Å\u0002\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010Ø\u0002\u001a\u00030\u009e\u00012\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J8\u0010Ù\u0002\u001a\u000f\u0012\u0005\u0012\u00030Å\u0002\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0095\u0001\u001a\u00020v2\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00052\f\b\u0002\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001J\u001f\u0010Ú\u0002\u001a\u000f\u0012\u0005\u0012\u00030Å\u0002\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010¡\u0001\u001a\u00020\u0005H\u0016J!\u0010Û\u0002\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J!\u0010Ü\u0002\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\"\u0010Ý\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u009e\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J*\u0010Þ\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\u0007\u0010\u0096\u0001\u001a\u00020\u00052\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R-\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R!\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u001e\u001a\u0004\b9\u0010\u001cR!\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001e\u001a\u0004\b=\u0010\u001cR\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR!\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001e\u001a\u0004\bG\u0010\u001cR\u001b\u0010I\u001a\u00020J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u001e\u001a\u0004\bK\u0010LR\u0011\u0010N\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR!\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u001e\u001a\u0004\bT\u0010\u001cR\u001a\u0010V\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010&\"\u0004\bX\u0010(R0\u0010Y\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\\u0018\u00010ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R!\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\u001e\u001a\u0004\bc\u0010\u001cR!\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bh\u0010\u001e\u001a\u0004\bg\u0010\u001cR\u001a\u0010i\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010&\"\u0004\bk\u0010(R0\u0010l\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\\\u0018\u00010ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010^\"\u0004\bn\u0010`R\u001a\u0010o\u001a\u00020pX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001a\u0010u\u001a\u00020vX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010{\u001a\b\u0012\u0004\u0012\u00020}0|8FX\u0086\u0084\u0002¢\u0006\r\n\u0005\b\u0080\u0001\u0010\u001e\u001a\u0004\b~\u0010\u007fR%\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u00188FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u001e\u001a\u0005\b\u0083\u0001\u0010\u001cR%\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u00188FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\u001e\u001a\u0005\b\u0087\u0001\u0010\u001cR%\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010|8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u001e\u001a\u0005\b\u008b\u0001\u0010\u007f¨\u0006á\u0002"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/BaseRobotControl;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IMapService;", "()V", "buildMapSessionId", RobotConst.EMPTY_STR, "getBuildMapSessionId", "()Ljava/lang/String;", "setBuildMapSessionId", "(Ljava/lang/String;)V", "currLocation", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "getCurrLocation", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "setCurrLocation", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;)V", "currQrcodes", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "getCurrQrcodes", "()Ljava/util/List;", "setCurrQrcodes", "(Ljava/util/List;)V", "getLocationListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getGetLocationListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "getLocationListeners$delegate", "Lkotlin/Lazy;", "gsonObj", "Lcom/google/gson/Gson;", "getGsonObj", "()Lcom/google/gson/Gson;", "gsonObj$delegate", "isLocated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setLocated", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "lastLocationUpdateTime", RobotConst.EMPTY_STR, "getLastLocationUpdateTime", "()J", "setLastLocationUpdateTime", "(J)V", "lastScanToQrcode", "getLastScanToQrcode", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "setLastScanToQrcode", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;)V", "lastScanToQrcodeIdTime", "getLastScanToQrcodeIdTime", "setLastScanToQrcodeIdTime", "locationChangeListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnLocationChangeListener;", "getLocationChangeListeners", "locationChangeListeners$delegate", "locationLossListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnLocationLossListener;", "getLocationLossListeners", "locationLossListeners$delegate", "mapInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "getMapInfo", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "setMapInfo", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;)V", "mapInfoListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnMapInfoChangeListener;", "getMapInfoListeners", "mapInfoListeners$delegate", "mapLogicParser", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapLogicParser;", "getMapLogicParser", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapLogicParser;", "mapLogicParser$delegate", "mapResponseParser", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapResponseParser;", "getMapResponseParser", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapResponseParser;", "navigateInitListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnNavigateInitListener;", "getNavigateInitListeners", "navigateInitListeners$delegate", "navigating", "getNavigating", "setNavigating", "navigationTask", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "getNavigationTask", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", "setNavigationTask", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;)V", "pointsChangedListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnPointsChangedListener;", "getPointsChangedListener", "pointsChangedListener$delegate", "qrcodeChangeListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnQrcodeChangeListener;", "getQrcodeChangeListeners", "qrcodeChangeListeners$delegate", "reLocating", "getReLocating", "setReLocating", "reLocationTask", "getReLocationTask", "setReLocationTask", "robotConnState", "Ljava/util/concurrent/atomic/AtomicInteger;", "getRobotConnState", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setRobotConnState", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "robotCount", RobotConst.EMPTY_STR, "getRobotCount", "()I", "setRobotCount", "(I)V", "robotCountListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IRobotCountListener;", "getRobotCountListeners", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "robotCountListeners$delegate", "scanToQrcodeListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnScanToQrcodeListener;", "getScanToQrcodeListeners", "scanToQrcodeListeners$delegate", "unsetMapListeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnUnsetMapListener;", "getUnsetMapListeners", "unsetMapListeners$delegate", "uslamStatusListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnUslamStatusChangedListener;", "getUslamStatusListener", "uslamStatusListener$delegate", "_doOnReceiveUslamMsg", RobotConst.EMPTY_STR, "code", "newUslamStatusData", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/UslamStatusData;", "_onReceiveUslamMsg", "msg", "_setMap", "mode", "name", "extraParams", "Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;", "addGetLocationListener", "listener", "addLocationChangeListener", "addLocationLossListener", "addLogicMap", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapInfo;", "addLogicPoint", "mapId", "point", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", "addMapInfoChngeListener", "addMark", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/ResponseMarker;", "addNavigateInitListener", "addOnUslamStatueChangedListener", "addPointsChangedListener", "addQrcodeChangeListener", "addRobotCountListener", "addScanToQrcodeListener", "addUnsetmapListener", "autoDownStop", "autoGoStop", "dockMsg", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/DockMsg;", "buildConflictInterceptorParams", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;", FieldConst.TITLE, "buildMap", "cancelSetMap", "cancelStop", "changeMarkName", "newName", "chgLogicMap", "chgLogicPoint", "clearGetLocationListener", "clearLocationChangeListener", "clearLocationLossListener", "clearMapInfoChngeListener", "clearMark", "clearNavigateInitListener", "clearOnUslamStatueChangedListener", "clearPointsChangedListener", "clearQrCodeChangeListener", "clearRobotCountListener", "clearScanToQrcodeListener", "clearUnsetmapListener", "delLogicPoint", "pointId", "delLogicPoints", "pointIds", RobotConst.EMPTY_STR, "([Ljava/lang/String;)Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "deleteFtpFile", "ftpFilePath", "deleteLogicMap", "deleteMap", "deleteMark", "doSetLocationInfo", "location", "doSetMapInfo", "downloadMap", "getCurrMapInfo", "getCurrentLocationInfo", "getCurrentPos", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "getDownloadInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapDownloadInfo;", "getLocation", "getLogicMap", "getLogicMapList", "getLogicPoint", "getLogicPoints", "groupName", "getMap", "getMapIdJsonMd5", "checkInDb", "getMapJsonItems", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetMapJsonResponse;", "type", "getMapList", "getMapVersion", "getMarks", "getNearestPathPoint", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/PathPoint;", "points", "getNoise", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/NoiseArea;", "getNoiseImage", "getPushMode", "getQrcodes", "getRobotLocation", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Pointer;", "getRoute", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapRoute;", "routeId", "getRoutes", "getVirtualPath", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", "getVirtualWall", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualWallLine;", "getZones", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Zone;", "incrementalUpdateQrcodes", "isBuildingMap", "()Ljava/lang/Boolean;", "isLocationing", "isMissLocation", "isNavigating", "isNeedLocation", "isRemoveTask", "statusCode", "responseCode", FieldConst.SESSION_ID, "errMsg", "isUnInit", "isUnsetMap", "isUslamIdle", "listenerTitles", "()[Ljava/lang/String;", "navigationTo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavToMsg;", "navigationToLift", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg;", "notifyPointsChanged", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/PointsChangedMsg;", "notifyQrcodeChanged", "datas", "notifyRobotCountChanged", "count", "notifyScanToQrcode", "qrcode", "notifyUnsetMap", "notifyUploadResult", MapJsonKey.MAPINFO.KEY_FLOOR_NUM, "isDefault", "notifyUslamStatusChanged", NotificationCompat.CATEGORY_STATUS, MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "onGetLocation", "onLocationChange", "onMapInfoChange", "onReceiveSuccessMsg", DBConst.COLUMN.TASK, "onReceiveSuccessUnInTaskMsg", "pointReachable", "reBuildMap", "relocate", "reloacteMsg", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/ReLocationMsg;", "removeGetLocationListener", "removeLocationChangeListener", "removeLocationLossListener", "removeMapInfoChngeListener", "removeNavigateInitListener", "removeOnUslamStatueChangedListener", "removePointsChangedListener", "removeQrcodeChangeListener", "removeRobotCountListener", "removeScanToQrcodeListener", "removeUnsetmapListener", "saveLogicPoints", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/SaveLoginPointsResponse;", "isRealtime", "setMap", "setMapImage", "base64", "setMapJsonItems", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/WithMd5Response;", "virtualPaths", "virtualWalls", "qrcodes", "zones", "objects", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;[Ljava/lang/Object;)Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "setNoise", "noises", "setNoiseImage", "setPushMode", "setQrcodes", "setVirtualPath", "virtualPathLines", "setVirtualWall", "virtualWallLines", "setZones", "startBuildMap", "stopBuildMap", "save", "stopBuildMapInner", "stopIncrementalUpdateQrcodes", "stopNavigationTo", "stopRelocate", "updateMap", "uploadMap", "Companion", "INSTANCE", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapService extends BaseRobotControl implements IMapService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "MapService";
    private String buildMapSessionId;
    private Location currLocation;
    private List<? extends QrcodePoint> currQrcodes;

    /* JADX INFO: renamed from: getLocationListeners$delegate, reason: from kotlin metadata */
    private final Lazy getLocationListeners;

    /* JADX INFO: renamed from: gsonObj$delegate, reason: from kotlin metadata */
    private final Lazy gsonObj;
    private volatile AtomicBoolean isLocated;
    private long lastLocationUpdateTime;
    private QrcodePoint lastScanToQrcode;
    private long lastScanToQrcodeIdTime;

    /* JADX INFO: renamed from: locationChangeListeners$delegate, reason: from kotlin metadata */
    private final Lazy locationChangeListeners;

    /* JADX INFO: renamed from: locationLossListeners$delegate, reason: from kotlin metadata */
    private final Lazy locationLossListeners;
    private MapInfo mapInfo;

    /* JADX INFO: renamed from: mapInfoListeners$delegate, reason: from kotlin metadata */
    private final Lazy mapInfoListeners;

    /* JADX INFO: renamed from: mapLogicParser$delegate, reason: from kotlin metadata */
    private final Lazy mapLogicParser;
    private final MapResponseParser mapResponseParser;

    /* JADX INFO: renamed from: navigateInitListeners$delegate, reason: from kotlin metadata */
    private final Lazy navigateInitListeners;
    private AtomicBoolean navigating;
    private ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationTask;

    /* JADX INFO: renamed from: pointsChangedListener$delegate, reason: from kotlin metadata */
    private final Lazy pointsChangedListener;

    /* JADX INFO: renamed from: qrcodeChangeListeners$delegate, reason: from kotlin metadata */
    private final Lazy qrcodeChangeListeners;
    private AtomicBoolean reLocating;
    private ProgressiveAsyncTask<Object, CodeException, MapProgress> reLocationTask;
    private AtomicInteger robotConnState;
    private volatile int robotCount;

    /* JADX INFO: renamed from: robotCountListeners$delegate, reason: from kotlin metadata */
    private final Lazy robotCountListeners;

    /* JADX INFO: renamed from: scanToQrcodeListeners$delegate, reason: from kotlin metadata */
    private final Lazy scanToQrcodeListeners;

    /* JADX INFO: renamed from: unsetMapListeners$delegate, reason: from kotlin metadata */
    private final Lazy unsetMapListeners;

    /* JADX INFO: renamed from: uslamStatusListener$delegate, reason: from kotlin metadata */
    private final Lazy uslamStatusListener;

    public /* synthetic */ MapService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MapService() {
        this.locationChangeListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnLocationChangeListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$locationChangeListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnLocationChangeListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.getLocationListeners = LazyKt.lazy(new Function0<SyncListWrapper<AsyncTask<Location, CodeException>>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLocationListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<AsyncTask<Location, CodeException>> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.mapInfoListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnMapInfoChangeListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$mapInfoListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnMapInfoChangeListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.navigateInitListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnNavigateInitListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$navigateInitListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnNavigateInitListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.locationLossListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnLocationLossListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$locationLossListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnLocationLossListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.pointsChangedListener = LazyKt.lazy(new Function0<SyncListWrapper<OnPointsChangedListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$pointsChangedListener$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnPointsChangedListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.reLocating = new AtomicBoolean(false);
        this.navigating = new AtomicBoolean(false);
        this.isLocated = new AtomicBoolean(false);
        this.mapResponseParser = new MapResponseParser(this);
        this.mapLogicParser = LazyKt.lazy(new Function0<MapLogicParser>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$mapLogicParser$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MapLogicParser invoke() {
                return new MapLogicParser(this.this$0);
            }
        });
        this.buildMapSessionId = "9277e0bf-3593-4805-8687-ac5a2c633ece";
        this.gsonObj = LazyKt.lazy(new Function0<Gson>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$gsonObj$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Gson invoke() {
                return new Gson();
            }
        });
        this.robotConnState = new AtomicInteger(-1);
        this.qrcodeChangeListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnQrcodeChangeListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$qrcodeChangeListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnQrcodeChangeListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.scanToQrcodeListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnScanToQrcodeListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$scanToQrcodeListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnScanToQrcodeListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.unsetMapListeners = LazyKt.lazy(new Function0<SyncListWrapper<OnUnsetMapListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$unsetMapListeners$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SyncListWrapper<OnUnsetMapListener> invoke() {
                return new SyncListWrapper<>();
            }
        });
        this.uslamStatusListener = LazyKt.lazy(new Function0<CopyOnWriteArrayList<OnUslamStatusChangedListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$uslamStatusListener$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArrayList<OnUslamStatusChangedListener> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
        this.robotCountListeners = LazyKt.lazy(new Function0<CopyOnWriteArrayList<IRobotCountListener>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$robotCountListeners$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArrayList<IRobotCountListener> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
    }

    public final Location getCurrLocation() {
        return this.currLocation;
    }

    public final void setCurrLocation(Location location) {
        this.currLocation = location;
    }

    public final long getLastLocationUpdateTime() {
        return this.lastLocationUpdateTime;
    }

    public final void setLastLocationUpdateTime(long j) {
        this.lastLocationUpdateTime = j;
    }

    public final SyncListWrapper<OnLocationChangeListener> getLocationChangeListeners() {
        return (SyncListWrapper) this.locationChangeListeners.getValue();
    }

    public final SyncListWrapper<AsyncTask<Location, CodeException>> getGetLocationListeners() {
        return (SyncListWrapper) this.getLocationListeners.getValue();
    }

    public final SyncListWrapper<OnMapInfoChangeListener> getMapInfoListeners() {
        return (SyncListWrapper) this.mapInfoListeners.getValue();
    }

    public final SyncListWrapper<OnNavigateInitListener> getNavigateInitListeners() {
        return (SyncListWrapper) this.navigateInitListeners.getValue();
    }

    public final SyncListWrapper<OnLocationLossListener> getLocationLossListeners() {
        return (SyncListWrapper) this.locationLossListeners.getValue();
    }

    public final SyncListWrapper<OnPointsChangedListener> getPointsChangedListener() {
        return (SyncListWrapper) this.pointsChangedListener.getValue();
    }

    public final MapInfo getMapInfo() {
        return this.mapInfo;
    }

    public final void setMapInfo(MapInfo mapInfo) {
        this.mapInfo = mapInfo;
    }

    public final AtomicBoolean getReLocating() {
        return this.reLocating;
    }

    public final void setReLocating(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.reLocating = atomicBoolean;
    }

    public final AtomicBoolean getNavigating() {
        return this.navigating;
    }

    public final void setNavigating(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.navigating = atomicBoolean;
    }

    /* JADX INFO: renamed from: isLocated, reason: collision with other method in class and from getter */
    public final AtomicBoolean getIsLocated() {
        return this.isLocated;
    }

    public final void setLocated(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.isLocated = atomicBoolean;
    }

    public final MapResponseParser getMapResponseParser() {
        return this.mapResponseParser;
    }

    public final MapLogicParser getMapLogicParser() {
        return (MapLogicParser) this.mapLogicParser.getValue();
    }

    public final String getBuildMapSessionId() {
        return this.buildMapSessionId;
    }

    public final void setBuildMapSessionId(String str) {
        this.buildMapSessionId = str;
    }

    public final Gson getGsonObj() {
        return (Gson) this.gsonObj.getValue();
    }

    public final ProgressiveAsyncTask<Object, CodeException, MapProgress> getReLocationTask() {
        return this.reLocationTask;
    }

    public final void setReLocationTask(ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask) {
        this.reLocationTask = progressiveAsyncTask;
    }

    public final ProgressiveAsyncTask<Object, CodeException, MapProgress> getNavigationTask() {
        return this.navigationTask;
    }

    public final void setNavigationTask(ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask) {
        this.navigationTask = progressiveAsyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public AtomicInteger getRobotConnState() {
        return this.robotConnState;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void setRobotConnState(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.robotConnState = atomicInteger;
    }

    public final SyncListWrapper<OnQrcodeChangeListener> getQrcodeChangeListeners() {
        return (SyncListWrapper) this.qrcodeChangeListeners.getValue();
    }

    public final List<QrcodePoint> getCurrQrcodes() {
        return this.currQrcodes;
    }

    public final void setCurrQrcodes(List<? extends QrcodePoint> list) {
        this.currQrcodes = list;
    }

    public final QrcodePoint getLastScanToQrcode() {
        return this.lastScanToQrcode;
    }

    public final void setLastScanToQrcode(QrcodePoint qrcodePoint) {
        this.lastScanToQrcode = qrcodePoint;
    }

    public final long getLastScanToQrcodeIdTime() {
        return this.lastScanToQrcodeIdTime;
    }

    public final void setLastScanToQrcodeIdTime(long j) {
        this.lastScanToQrcodeIdTime = j;
    }

    public final SyncListWrapper<OnScanToQrcodeListener> getScanToQrcodeListeners() {
        return (SyncListWrapper) this.scanToQrcodeListeners.getValue();
    }

    public final SyncListWrapper<OnUnsetMapListener> getUnsetMapListeners() {
        return (SyncListWrapper) this.unsetMapListeners.getValue();
    }

    public final CopyOnWriteArrayList<OnUslamStatusChangedListener> getUslamStatusListener() {
        return (CopyOnWriteArrayList) this.uslamStatusListener.getValue();
    }

    public final int getRobotCount() {
        return this.robotCount;
    }

    public final void setRobotCount(int i) {
        this.robotCount = i;
    }

    public final CopyOnWriteArrayList<IRobotCountListener> getRobotCountListeners() {
        return (CopyOnWriteArrayList) this.robotCountListeners.getValue();
    }

    public final void doSetMapInfo(MapInfo mapInfo) {
        synchronized (MapInfo.class) {
            this.mapInfo = mapInfo;
            Unit unit = Unit.INSTANCE;
        }
        onMapInfoChange(mapInfo);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public MapInfo getCurrMapInfo() {
        MapInfo mapInfo;
        synchronized (MapInfo.class) {
            mapInfo = this.mapInfo;
        }
        return mapInfo;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public Boolean isLocated() {
        return Boolean.valueOf(this.isLocated.get());
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<VirtualWallLine>, CodeException> getVirtualWall(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<List<VirtualWallLine>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getVirtualWall$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_VIRTUAL_WALL, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setVirtualWall(final String mapId, final boolean isRealtime, final List<VirtualWallLine> virtualWallLines) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setVirtualWall$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("isRealtime", isRealtime);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(virtualWallLines));
                jsonObj.put(MapJsonKey.POINTS.LIST, jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_SET_VIRTUAL_WALL, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<VirtualPathLine>, CodeException> getVirtualPath(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<List<VirtualPathLine>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getVirtualPath$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_VIRTUAL_PATH, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setVirtualPath(final String mapId, final boolean isRealtime, final List<VirtualPathLine> virtualPathLines) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setVirtualPath$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("isRealtime", isRealtime);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(virtualPathLines));
                jsonObj.put(MapJsonKey.POINTS.LIST, jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_SET_VIRTUAL_PATH, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<NoiseArea>, CodeException> getNoise(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<List<NoiseArea>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getNoise$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_NOISE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setNoise(final String mapId, final List<NoiseArea> noises) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setNoise$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(noises));
                jsonObj.put("noises", jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_SET_NOISE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setMapImage(final String mapId, final String base64) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(base64, "base64");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setMapImage$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("base64", base64);
                RobotControlManager.INSTANCE.get().sendMsg("request_save_noise_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> getNoiseImage(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getNoiseImage$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_NOISE_IMG, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setNoiseImage(final String mapId, final String base64) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(base64, "base64");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setNoiseImage$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("base64", base64);
                RobotControlManager.INSTANCE.get().sendMsg("request_save_noise_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> deleteFtpFile(final String ftpFilePath) {
        Intrinsics.checkNotNullParameter(ftpFilePath, "ftpFilePath");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$deleteFtpFile$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("ftpurl", ftpFilePath);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_DELETE_FTP_FILE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    public final void doSetLocationInfo(Location location) {
        synchronized (Location.class) {
            this.currLocation = location;
            if (System.currentTimeMillis() - this.lastLocationUpdateTime <= 60) {
                return;
            }
            this.lastLocationUpdateTime = System.currentTimeMillis();
            onLocationChange(location);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public Location getCurrentLocationInfo() {
        Location location;
        synchronized (Location.class) {
            location = this.currLocation;
        }
        return location;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public Pose getCurrentPos() {
        Pose pose = null;
        synchronized (Location.class) {
            Location location = this.currLocation;
            if (location != null) {
                if ((location != null ? location.getPoint() : null) != null) {
                    pose = new Pose(0.0f, 0.0f, 0.0f, 7, null);
                    Location location2 = this.currLocation;
                    Intrinsics.checkNotNull(location2);
                    Point point = location2.getPoint();
                    Intrinsics.checkNotNull(point);
                    pose.setX(point.getX());
                    Location location3 = this.currLocation;
                    Intrinsics.checkNotNull(location3);
                    Point point2 = location3.getPoint();
                    Intrinsics.checkNotNull(point2);
                    pose.setY(point2.getY());
                    Location location4 = this.currLocation;
                    Intrinsics.checkNotNull(location4);
                    pose.setTheta(location4.getRotation());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return pose;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0398 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017b A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #7 {all -> 0x018c, blocks: (B:22:0x00e5, B:23:0x00f2, B:25:0x00f8, B:27:0x0100, B:28:0x0105, B:30:0x0113, B:31:0x0118, B:34:0x0127, B:36:0x012f, B:37:0x0137, B:39:0x013d, B:49:0x015b, B:51:0x017b, B:42:0x0146, B:46:0x0152), top: B:255:0x00e5 }] */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceiveSuccessUnInTaskMsg(int r22, java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26, java.lang.Object r27, com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask<?, ?> r28) {
        /*
            Method dump skipped, instruction units count: 1556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService.onReceiveSuccessUnInTaskMsg(int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.Object, com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask):void");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public boolean isRemoveTask(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg) {
        Intrinsics.checkNotNullParameter(title, "title");
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:536:0x06fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:538:0x082c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:589:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:591:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceiveSuccessMsg(int r24, java.lang.String r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.Object r29, com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask<?, ?> r30) {
        /*
            Method dump skipped, instruction units count: 4332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService.onReceiveSuccessMsg(int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.Object, com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask):void");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addLocationChangeListener(OnLocationChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLocationChangeListeners().add(listener);
        Location location = this.currLocation;
        if (location != null) {
            Intrinsics.checkNotNull(location);
            listener.onLocationChange(location);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removeLocationChangeListener(OnLocationChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getLocationChangeListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearLocationChangeListener() {
        getLocationChangeListeners().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Location, CodeException> getLocation() {
        return new AsyncTask<Location, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLocation$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                this.this$0.addGetLocationListener(this);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeGetLocationListener(this);
            }
        };
    }

    public final void addGetLocationListener(AsyncTask<Location, CodeException> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getGetLocationListeners().add(listener);
    }

    public final boolean removeGetLocationListener(AsyncTask<Location, CodeException> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getGetLocationListeners().remove(listener);
    }

    public final void clearGetLocationListener() {
        getGetLocationListeners().clear();
    }

    public final void onGetLocation(Location location) {
        if (location == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onGetLocation location: " + location);
        }
        synchronized (getGetLocationListeners()) {
            Iterator<AsyncTask<Location, CodeException>> it = getGetLocationListeners().getList().iterator();
            while (it.hasNext()) {
                AsyncTask<Location, CodeException> next = it.next();
                if (next == null) {
                    it.remove();
                }
                next.resolve(location);
                it.remove();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addMapInfoChngeListener(OnMapInfoChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMapInfoListeners().add(listener);
        MapInfo mapInfo = this.mapInfo;
        if (mapInfo != null) {
            listener.onMapInfoChanged(mapInfo);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removeMapInfoChngeListener(OnMapInfoChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getMapInfoListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearMapInfoChngeListener() {
        getMapInfoListeners().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addNavigateInitListener(OnNavigateInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getNavigateInitListeners().add(listener);
        if (getCurrUslamCode().get() != 2000) {
            listener.onNavigateInit(true);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removeNavigateInitListener(OnNavigateInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getNavigateInitListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearNavigateInitListener() {
        getNavigateInitListeners().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addLocationLossListener(OnLocationLossListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLocationLossListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removeLocationLossListener(OnLocationLossListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getLocationLossListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearLocationLossListener() {
        getLocationLossListeners().clear();
    }

    public final InterceptorParams buildConflictInterceptorParams(String title, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(title, "title");
        InterceptorParams params = new InterceptorParams(title, 0, 0L, false, 14, null);
        params.setTitle(title);
        if (extraParams != null) {
            params.setStrategy(extraParams.getConflictStategy());
            params.setTimeout(extraParams.getFixConflictTimeout());
            params.setIgnoreInterceptFail(extraParams.getIgnoreConflictFail());
        }
        return params;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<ResponseMarker>, CodeException> getMarks(String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<List<ResponseMarker>, CodeException> asyncTask = new AsyncTask<List<ResponseMarker>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMarks$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("operator", "get");
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MARKER_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MARKER_POINT, extraParams)));
        asyncTask.setOperatorType(0);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<ResponseMarker>, CodeException> addMark(final String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<List<ResponseMarker>, CodeException> asyncTask = new AsyncTask<List<ResponseMarker>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$addMark$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("operator", "add");
                jsonObj.put("name", name);
                setOriginRequestParam(name);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MARKER_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MARKER_POINT, extraParams)));
        asyncTask.setOperatorType(1);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<ResponseMarker>, CodeException> changeMarkName(final String name, final String newName, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newName, "newName");
        AsyncTask<List<ResponseMarker>, CodeException> asyncTask = new AsyncTask<List<ResponseMarker>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$changeMarkName$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("operator", "changeName");
                jsonObj.put("name", name);
                jsonObj.put("change_name", newName);
                setOriginRequestParam(newName);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MARKER_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MARKER_POINT, extraParams)));
        asyncTask.setOperatorType(2);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<ResponseMarker>, CodeException> deleteMark(final String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<List<ResponseMarker>, CodeException> asyncTask = new AsyncTask<List<ResponseMarker>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$deleteMark$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("operator", UMapProvider.PATH_DELETE);
                jsonObj.put("name", name);
                setOriginRequestParam(name);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MARKER_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MARKER_POINT, extraParams)));
        asyncTask.setOperatorType(3);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> clearMark(ExtraParams extraParams) {
        AsyncTask<Boolean, CodeException> asyncTask = new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$clearMark$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("operator", "clear");
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MARKER_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MARKER_POINT, extraParams)));
        asyncTask.setOperatorType(4);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> uploadMap(final String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$uploadMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("name", name);
                RobotControlManager.INSTANCE.get().sendMsg("request_upload_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams("request_upload_map", extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> downloadMap(final String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$downloadMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("name", name);
                RobotControlManager.INSTANCE.get().sendMsg("request_download_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams("request_download_map", extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> deleteMap(final String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<Boolean, CodeException> asyncTask = new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$deleteMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("name", name);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_DELETE_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_DELETE_MAP, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> startBuildMap(ExtraParams extraParams) {
        return buildMap(1, extraParams);
    }

    public final AsyncTask<Boolean, CodeException> buildMap(final int mode, ExtraParams extraParams) {
        doSetMapInfo(null);
        doSetLocationInfo(null);
        AsyncTask<Boolean, CodeException> asyncTask = new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$buildMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.setBuildMapSessionId(sessionId);
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("mode", mode);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_BUILD_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_BUILD_MAP, extraParams)));
        asyncTask.setOriginRequestTitle(Navigation.MSG_BUILD_MAP);
        asyncTask.setOperatorType(mode);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> reBuildMap(ExtraParams extraParams) {
        return buildMap(2, extraParams);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> updateMap(ExtraParams extraParams) {
        return buildMap(3, extraParams);
    }

    public static /* synthetic */ AsyncTask stopBuildMapInner$default(MapService mapService, int i, String str, ExtraParams extraParams, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            extraParams = null;
        }
        return mapService.stopBuildMapInner(i, str, extraParams);
    }

    public final AsyncTask<WithMd5Response, CodeException> stopBuildMapInner(final int mode, final String name, ExtraParams extraParams) {
        AsyncTask<WithMd5Response, CodeException> asyncTask = new AsyncTask<WithMd5Response, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$stopBuildMapInner$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = this.this$0.getBuildMapSessionId();
                if (sessionId == null) {
                    sessionId = RobotMsg.INSTANCE.newSessionId();
                }
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("mode", mode);
                int i = mode;
                if (i == 1 || i == 3) {
                    jsonObj.put("name", name);
                }
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_STOP_BUILD_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_STOP_BUILD_MAP, extraParams)));
        asyncTask.setOriginRequestTitle(Navigation.MSG_STOP_BUILD_MAP);
        asyncTask.setOperatorType(mode);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<WithMd5Response, CodeException> stopBuildMap(boolean save, String name, ExtraParams extraParams) {
        return stopBuildMapInner(save ? 1 : 2, name, extraParams);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Pointer, CodeException> pointReachable(final float x, final float y, final float theta, ExtraParams extraParams) {
        AsyncTask<Pointer, CodeException> asyncTask = new AsyncTask<Pointer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$pointReachable$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put(MapJsonKey.POINTS.KEY_X, Float.valueOf(x));
                jsonObj.put(MapJsonKey.POINTS.KEY_Y, Float.valueOf(y));
                jsonObj.put(MapJsonKey.POINTS.KEY_THETA, Float.valueOf(theta));
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_POINT_REACHABLE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_POINT_REACHABLE, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Pointer, CodeException> getRobotLocation(ExtraParams extraParams) {
        AsyncTask<Pointer, CodeException> asyncTask = new AsyncTask<Pointer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getRobotLocation$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_NOTIFY_STATUS, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_NOTIFY_STATUS, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<MapInfo, CodeException> getMapInfo(final String name, final boolean checkInDb, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        AsyncTask<MapInfo, CodeException> asyncTask = new AsyncTask<MapInfo, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMapInfo$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", name);
                jsonObj.put("isRecord", checkInDb);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_INFO, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_INFO, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<LogicMapInfo, CodeException> getLogicMap(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<LogicMapInfo, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLogicMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg("request_get_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<LogicMapInfo>, CodeException> getLogicMapList() {
        return (AsyncTask) new AsyncTask<List<? extends LogicMapInfo>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLogicMapList$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_MAP_LIST, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> addLogicMap(final LogicMapInfo mapInfo) {
        Intrinsics.checkNotNullParameter(mapInfo, "mapInfo");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$addLogicMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String mapFile;
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                String mapFile2 = mapInfo.getMapFile();
                if (mapFile2 == null) {
                    mapFile2 = mapInfo.getMapId();
                }
                if (!TextUtils.isEmpty(mapFile2)) {
                    mapFile = mapFile2;
                } else {
                    mapFile = mapInfo.getMapId();
                }
                jsonObj.put(MapJsonKey.MAPINFO.KEY_FLOOR_NUM, mapInfo.getFloorNum());
                jsonObj.put("map_name", mapInfo.getMapId());
                jsonObj.put(MapJsonKey.MAPINFO.KEY_FILE_NAME, mapFile);
                jsonObj.put(MapJsonKey.MAPINFO.KEY_STATUS, mapInfo.getMapStatus());
                jsonObj.put("nickname", mapInfo.getNickname());
                jsonObj.put(MapJsonKey.MAPINFO.KEY_OWNER_ID, mapInfo.getOwnerId());
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_SAVE_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> chgLogicMap(final LogicMapInfo mapInfo) {
        Intrinsics.checkNotNullParameter(mapInfo, "mapInfo");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$chgLogicMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_CHG_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : new JSONObject(this.this$0.getGsonObj().toJson(mapInfo)), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> deleteLogicMap(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$deleteLogicMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_DEL_MAP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<LogicMapPoint, CodeException> getLogicPoint(final String pointId) {
        Intrinsics.checkNotNullParameter(pointId, "pointId");
        return new AsyncTask<LogicMapPoint, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLogicPoint$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(1);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put(MapJsonKey.POINTS.LIST, new JSONArray(this.this$0.getGsonObj().toJson(new String[]{pointId})));
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_GET_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<LogicMapPoint>, CodeException> getLogicPoints(final String mapId, final String groupName) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return (AsyncTask) new AsyncTask<List<? extends LogicMapPoint>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getLogicPoints$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(0);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("page_index", 0);
                jsonObj.put("map_name", mapId);
                if (!TextUtils.isEmpty(groupName)) {
                    jsonObj.put(MapJsonKey.POINTS.KEY_GROUP_NAME, groupName);
                }
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_GET_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<SaveLoginPointsResponse, CodeException> saveLogicPoints(final String mapId, final boolean isRealtime, final List<? extends LogicMapPoint> points) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(points, "points");
        return new AsyncTask<SaveLoginPointsResponse, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$saveLogicPoints$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("isRealtime", isRealtime);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(points));
                int len = jsonArray.length();
                if (len > 0) {
                    int len2 = len < 1 ? 0 : len - 1;
                    int i = 0;
                    if (0 <= len2) {
                        while (true) {
                            Object obj = jsonArray.get(i);
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                            }
                            JSONObject item = (JSONObject) obj;
                            if (item.has("id")) {
                                item.remove("id");
                            }
                            if (item.has("flag")) {
                                item.remove("flag");
                            }
                            if (i == len2) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                jsonObj.put(MapJsonKey.POINTS.LIST, jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_SAVE_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> addLogicPoint(final String mapId, final LogicMapPoint point) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(point, "point");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$addLogicPoint$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                AddLogicMapPointRequest requestBody = new AddLogicMapPointRequest(point.getPointId(), point.getNickname(), point.getPointType(), point.getGroupName(), point.getX(), point.getY(), point.getTheta(), point.getIndex(), point.getFlags(), point.getParams(), mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_ADD_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : new JSONObject(this.this$0.getGsonObj().toJson(requestBody)), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> chgLogicPoint(final LogicMapPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$chgLogicPoint$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                LogicMapPoint requestBody = point;
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_CHG_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : new JSONObject(this.this$0.getGsonObj().toJson(requestBody)), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> delLogicPoint(final String pointId) {
        Intrinsics.checkNotNullParameter(pointId, "pointId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$delLogicPoint$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(1);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put(MapJsonKey.POINTS.LIST, new JSONArray(this.this$0.getGsonObj().toJson(new String[]{pointId})));
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_DEL_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> delLogicPoints(final String[] pointIds) {
        Intrinsics.checkNotNullParameter(pointIds, "pointIds");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$delLogicPoints$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(0);
                JSONObject jsonObj = new JSONObject();
                Gson gsonObj = this.this$0.getGsonObj();
                String[] strArr = pointIds;
                if (strArr == null) {
                    strArr = new String[0];
                }
                jsonObj.put(MapJsonKey.POINTS.LIST, new JSONArray(gsonObj.toJson(strArr)));
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_DEL_POINT, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<MapRoute>, CodeException> getRoutes(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return (AsyncTask) new AsyncTask<List<? extends MapRoute>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getRoutes$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(100);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("page_index", 0);
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_GET_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<MapRoute, CodeException> getRoute(final String mapId, final String routeId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        return new AsyncTask<MapRoute, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getRoute$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                setOperatorType(101);
                setOriginRequestParam(routeId);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("page_index", 0);
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_LOGIC_GET_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<MapDownloadInfo, CodeException> getDownloadInfo(final String mapId, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        AsyncTask<MapDownloadInfo, CodeException> asyncTask = new AsyncTask<MapDownloadInfo, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getDownloadInfo$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg("request_upload_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams("request_upload_map", extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> notifyUploadResult(final int floor, final String mapId, final boolean isDefault, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        AsyncTask<Boolean, CodeException> asyncTask = new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$notifyUploadResult$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put(MapJsonKey.MAPINFO.KEY_OWNER_ID, floor);
                jsonObj.put("map_name", mapId);
                jsonObj.put("isDefault", isDefault);
                RobotControlManager.INSTANCE.get().sendMsg("request_download_map", (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams("request_download_map", extraParams)));
        return asyncTask;
    }

    public final void onLocationChange(Location location) {
        if (location == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onLocationChange location: " + location);
        }
        synchronized (getLocationChangeListeners()) {
            Iterator<OnLocationChangeListener> it = getLocationChangeListeners().getList().iterator();
            while (it.hasNext()) {
                OnLocationChangeListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onLocationChange(location);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onMapInfoChange(MapInfo mapInfo) {
        if (mapInfo == null) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "onMapInfoChange mapInfo: " + mapInfo);
        }
        synchronized (getMapInfoListeners()) {
            Iterator<OnMapInfoChangeListener> it = getMapInfoListeners().getList().iterator();
            while (it.hasNext()) {
                OnMapInfoChangeListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onMapInfoChanged(mapInfo);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public String[] listenerTitles() {
        return new String[]{Navigation.MSG_VERSION_GET_RESPONSE, "response_get_map", Navigation.MSG_MAP_SET_RESPONSE, Navigation.MSG_MAP_LIST_GET_RESPONSE, Navigation.MSG_MAP_RELOCATE_RESPONSE, Navigation.MSG_MAP_RELOCATE_CANCEL_RESPONSE, Navigation.MSG_MAP_TO_RESPONSE, Navigation.MSG_MAP_TO_CANCEL_RESPONSE, Navigation.MSG_NOTIFY_STATUS, Navigation.MSG_MARKER_POINT_RESPONSE, "response_download_map", "response_upload_map", Navigation.MSG_DELETE_MAP_RESPONSE, Navigation.MSG_BUILD_MAP_RESPONSE, Navigation.MSG_STOP_BUILD_MAP_RESPONSE, Navigation.MSG_POINT_REACHABLE_RESPONSE, Navigation.MSG_MAP_INFO_RESPONSE, Navigation.MSG_MAP_INFO_NOTIFY, "response_get_map", Navigation.MSG_LOGIC_SAVE_MAP_RESPONSE, Navigation.MSG_LOGIC_CHG_MAP_RESPONSE, Navigation.MSG_LOGIC_MAP_LIST_RESPONSE, Navigation.MSG_LOGIC_DEL_MAP_RESPONSE, Navigation.MSG_LOGIC_SAVE_POINTS_RESPONSE, Navigation.MSG_LOGIC_ADD_POINT_RESPONSE, Navigation.MSG_LOGIC_CHG_POINT_RESPONSE, Navigation.MSG_LOGIC_DEL_POINT_RESPONSE, Navigation.MSG_LOGIC_GET_POINTS_RESPONSE, "response_upload_map", "response_download_map", Navigation.MSG_MAP_TO_LIFT_RESPONSE, Navigation.MSG_NOTIFY_NAVIGATION, Navigation.MSG_MAP_GO_STOP_RESPONSE, Navigation.MSG_MAP_GO_STOP_CANCEL_RESPONSE, Navigation.MSG_GET_VIRTUAL_WALL_RESPONSE, Navigation.MSG_SET_VIRTUAL_WALL_RESPONSE, Navigation.MSG_GET_VIRTUAL_PATH_RESPONSE, Navigation.MSG_SET_VIRTUAL_PATH_RESPONSE, Navigation.MSG_GET_NOISE_RESPONSE, Navigation.MSG_SET_NOISE_RESPONSE, "response_save_noise_map", Navigation.MSG_GET_NOISE_IMG_RESPONSE, "response_save_noise_map", Navigation.MSG_DELETE_FTP_FILE_RESPONSE, Navigation.MSG_NOTIFY_STATUS, Navigation.MSG_NOTIFY_QRCODE, Navigation.MSG_NOTIFY_SCAN_TO_QRCODE, Navigation.MSG_GET_QRCODE_RESPONSE, Navigation.MSG_IMPORT_QRCODE_RESPONSE, Navigation.MSG_GET_ZONES_RESPONSE, Navigation.MSG_SET_ZONES_RESPONSE, Navigation.MSG_GET_MAP_JSON_ITEMS_RESPONSE, Navigation.MSG_SET_MAP_JSON_ITEMS_RESPONSE, Navigation.MSG_PATH_POINTS, Navigation.MSG_PATH_POINTS_RESPONSE, Navigation.MSG_RESPONSE_PUSH_MODE, Navigation.MSG_POINTS_CHANGED_NOTIFY, Navigation.MSG_MULTI_SCHEDULE_NOTIFY, Navigation.MSG_RESPONSE_GET_MAP_MD5};
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> getMapVersion(ExtraParams extraParams) {
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMapVersion$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_VERSION_GET, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_VERSION_GET, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> getMap(ExtraParams extraParams) {
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMap$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg("request_get_map", (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams("request_get_map", extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Integer, CodeException> setMap(String name, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        return _setMap(0, name, extraParams);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Integer, CodeException> cancelSetMap(ExtraParams extraParams) {
        return _setMap(1, null, extraParams);
    }

    public final AsyncTask<Integer, CodeException> _setMap(final int mode, final String name, ExtraParams extraParams) {
        AsyncTask<Integer, CodeException> asyncTask = new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$_setMap$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("mode", mode);
                if (mode == 0) {
                    jsonObj.put("name", name);
                }
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_SET, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_SET, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String[], CodeException> getMapList(ExtraParams extraParams) {
        AsyncTask<String[], CodeException> asyncTask = new AsyncTask<String[], CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMapList$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_LIST_GET, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_LIST_GET, extraParams)));
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public ProgressiveAsyncTask<Location, CodeException, MapProgress> relocate(final RequestLocationMsg reloacteMsg, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(reloacteMsg, "reloacteMsg");
        ProgressiveAsyncTask<Location, CodeException, MapProgress> progressiveAsyncTask = (ProgressiveAsyncTask) new ProgressiveAsyncTask<Location, CodeException, MapProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$relocate$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                report(new MapProgress(MapProgress.PROGRESS_WAITING_BEGIN));
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_RELOCATE, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : reloacteMsg, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.getReLocating().set(false);
                report(new MapProgress("ended"));
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.TIMEOUT);
        progressiveAsyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_RELOCATE, extraParams)));
        progressiveAsyncTask.setOriginRequestTitle(Navigation.MSG_MAP_RELOCATE);
        return progressiveAsyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Integer, CodeException> stopRelocate(ExtraParams extraParams) {
        AsyncTask<Integer, CodeException> asyncTask = new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$stopRelocate$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_RELOCATE_CANCEL, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_RELOCATE_CANCEL, extraParams)));
        asyncTask.setOriginRequestTitle(Navigation.MSG_MAP_RELOCATE_CANCEL);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationTo(final RequestNavToMsg msg, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask = (ProgressiveAsyncTask) new ProgressiveAsyncTask<Object, CodeException, MapProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$navigationTo$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_TO, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : msg, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.getNavigating().set(false);
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.NAVIGATION_TIMEOUT);
        progressiveAsyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_TO, extraParams)));
        progressiveAsyncTask.setOriginRequestTitle(Navigation.MSG_MAP_TO);
        return progressiveAsyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Integer, CodeException> stopNavigationTo(ExtraParams extraParams) {
        AsyncTask<Integer, CodeException> asyncTask = new AsyncTask<Integer, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$stopNavigationTo$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_TO_CANCEL, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : null, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_TO_CANCEL, extraParams)));
        asyncTask.setOriginRequestTitle(Navigation.MSG_MAP_TO_CANCEL);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationToLift(final com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg msg, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask = (ProgressiveAsyncTask) new ProgressiveAsyncTask<Object, CodeException, MapProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$navigationToLift$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_TO_LIFT, (48 & 2) != 0 ? null : sessionId, (48 & 4) != 0 ? null : msg, (48 & 8) == 0 ? null : null, (48 & 16) != 0 ? 10 : 0, (48 & 32) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
                LogUtils.d("request_navigation sessionId: " + sessionId);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.getNavigating().set(false);
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.NAVIGATION_TIMEOUT);
        progressiveAsyncTask.addInterceptor(new MapConflictInterceptor(buildConflictInterceptorParams(Navigation.MSG_MAP_TO_LIFT, extraParams)));
        progressiveAsyncTask.setOriginRequestTitle(Navigation.MSG_MAP_TO_LIFT);
        return progressiveAsyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public ProgressiveAsyncTask<Object, CodeException, MapProgress> autoGoStop(final DockMsg dockMsg) {
        Intrinsics.checkNotNullParameter(dockMsg, "dockMsg");
        return (ProgressiveAsyncTask) new ProgressiveAsyncTask<Object, CodeException, MapProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$autoGoStop$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_GO_STOP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : dockMsg.toJsonObject(), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.NAVIGATION_TIMEOUT);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public ProgressiveAsyncTask<Object, CodeException, MapProgress> autoDownStop(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return (ProgressiveAsyncTask) new ProgressiveAsyncTask<Object, CodeException, MapProgress>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$autoDownStop$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_GO_STOP, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : new RequestUpDownStopMsg(RequestUpDownStopMsg.Type.INSTANCE.getDOWN(), mapId, 0, 4, null), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.NAVIGATION_TIMEOUT);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Object, CodeException> cancelStop() {
        AsyncTask task = new AsyncTask<Object, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$cancelStop$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_MAP_GO_STOP_CANCEL, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : RobotConst.EMPTY_STR, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        }.timeout(MapConst.TIMEOUT);
        return task;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addQrcodeChangeListener(OnQrcodeChangeListener listener) {
        if (listener == null) {
            return;
        }
        getQrcodeChangeListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void removeQrcodeChangeListener(OnQrcodeChangeListener listener) {
        if (listener == null) {
            return;
        }
        getQrcodeChangeListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearQrCodeChangeListener() {
        getQrcodeChangeListeners().clear();
    }

    public final void notifyQrcodeChanged(List<? extends QrcodePoint> datas) {
        synchronized (getQrcodeChangeListeners()) {
            this.currQrcodes = datas;
            if (getQrcodeChangeListeners() == null || getQrcodeChangeListeners().getList().isEmpty()) {
                return;
            }
            try {
                for (OnQrcodeChangeListener item : getQrcodeChangeListeners().getList()) {
                    if (item != null) {
                        try {
                            item.onQrCodeChange(datas);
                        } catch (Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Throwable e2) {
                e2.printStackTrace();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addScanToQrcodeListener(OnScanToQrcodeListener listener) {
        if (listener == null) {
            return;
        }
        getScanToQrcodeListeners().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void removeScanToQrcodeListener(OnScanToQrcodeListener listener) {
        if (listener == null) {
            return;
        }
        getScanToQrcodeListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearScanToQrcodeListener() {
        getScanToQrcodeListeners().clear();
    }

    public final void notifyScanToQrcode(QrcodePoint qrcode) {
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        LogUtils.d("notifyScanToQrcode qrcode 00: ");
        synchronized (getScanToQrcodeListeners()) {
            LogUtils.d("notifyScanToQrcode qrcode 111: ");
            long currTime = System.currentTimeMillis();
            if (Intrinsics.areEqual(qrcode, this.lastScanToQrcode) && currTime - this.lastScanToQrcodeIdTime <= 5000) {
                LogUtils.d("notifyScanToQrcode qrcode 22: ");
                return;
            }
            this.lastScanToQrcodeIdTime = currTime;
            this.lastScanToQrcode = qrcode;
            LogUtils.d("notifyScanToQrcode qrcode 444: ");
            if (getScanToQrcodeListeners() != null && !getScanToQrcodeListeners().getList().isEmpty()) {
                LogUtils.d("notifyScanToQrcode qrcode 55: ");
                try {
                    for (OnScanToQrcodeListener item : getScanToQrcodeListeners().getList()) {
                        if (item != null) {
                            try {
                                LogUtils.d("notifyScanToQrcode qrcode 666: ");
                                item.onScanToQrcode(qrcode);
                            } catch (Throwable e) {
                                LogUtils.d("notifyScanToQrcode qrcode 777: ");
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable e2) {
                    e2.printStackTrace();
                    LogUtils.d("notifyScanToQrcode qrcode 888: ");
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<QrcodePoint>, CodeException> getQrcodes(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<List<QrcodePoint>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getQrcodes$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_QRCODE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setQrcodes(final String mapId, final boolean isRealtime, final List<? extends QrcodePoint> qrcodes) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setQrcodes$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("isRealtime", isRealtime);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(qrcodes));
                jsonObj.put(MapJsonKey.POINTS.LIST, jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_IMPORT_QRCODE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<List<Zone>, CodeException> getZones(final String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<List<Zone>, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getZones$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_ZONES, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> setZones(final String mapId, final boolean isRealtime, final List<Zone> zones) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<Boolean, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setZones$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                jsonObj.put("isRealtime", isRealtime);
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(zones));
                jsonObj.put(MapJsonKey.POINTS.LIST, jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_SET_ZONES, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<PathPoint, CodeException> getNearestPathPoint(final List<PathPoint> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return new AsyncTask<PathPoint, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getNearestPathPoint$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                JSONArray jsonArray = new JSONArray(this.this$0.getGsonObj().toJson(points));
                jsonObj.put("points", jsonArray);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_PATH_POINTS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<Boolean, CodeException> incrementalUpdateQrcodes(ExtraParams extraParams) {
        return buildMap(4, extraParams);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<WithMd5Response, CodeException> stopIncrementalUpdateQrcodes(String mapId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return IMapService.DefaultImpls.stopBuildMap$default(this, true, mapId, null, 4, null);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> getPushMode() {
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getPushMode$task$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("type", "get");
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_REQUEST_PUSH_MODE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.setOperatorType(0);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> setPushMode(final String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        AsyncTask<String, CodeException> asyncTask = new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setPushMode$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("type", "set");
                jsonObj.put("mode", mode);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_REQUEST_PUSH_MODE, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
        asyncTask.setOperatorType(1);
        return asyncTask;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isUnInit() {
        return getCurrUslamCode().get() == 2000;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isBuildingMap() {
        return getCurrUslamCode().get() == 2001;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isUnsetMap() {
        return getCurrUslamCode().get() == 2002;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isUslamIdle() {
        return getCurrUslamCode().get() == 2006;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isLocationing() {
        return getCurrUslamCode().get() == 2005;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isNeedLocation() {
        switch (getCurrUslamCode().get()) {
            case 2004:
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
            case MapConst.NAV_POSE_LOST /* 6010 */:
                return true;
            default:
                return false;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isMissLocation() {
        switch (getCurrUslamCode().get()) {
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
            case MapConst.NAV_POSE_LOST /* 6010 */:
                return true;
            default:
                return false;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean isNavigating() {
        return getCurrUslamCode().get() == 2007;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<GetMapJsonResponse, CodeException> getMapJsonItems(final String mapId, final String type) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<GetMapJsonResponse, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMapJsonItems$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("map_name", mapId);
                String it = type;
                if (it != null) {
                    jsonObj.put("type", it);
                }
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_GET_MAP_JSON_ITEMS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<WithMd5Response, CodeException> setMapJsonItems(final String mapId, final List<VirtualPathLine> virtualPaths, final List<VirtualWallLine> virtualWalls, final List<? extends QrcodePoint> qrcodes, final List<Zone> zones, final Object[] objects) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        return new AsyncTask<WithMd5Response, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$setMapJsonItems$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_SET_MAP_JSON_ITEMS, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : MapJsonItemParser.INSTANCE.toMapJsonItemCmdContent(mapId, virtualPaths, virtualWalls, qrcodes, zones, objects), (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addUnsetmapListener(OnUnsetMapListener listener) {
        if (listener == null) {
            return;
        }
        getUnsetMapListeners().add(listener);
        if (getCurrUslamCode().get() == 2002) {
            listener.onUnsetMap();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void removeUnsetmapListener(OnUnsetMapListener listener) {
        if (listener == null) {
            return;
        }
        getUnsetMapListeners().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearUnsetmapListener() {
        getUnsetMapListeners().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl
    public void _onReceiveUslamMsg(int code, Object msg) {
        if (code == 2002 && getCurrUslamCode().get() != 2002) {
            notifyUnsetMap();
        }
        if (msg == null) {
            return;
        }
        UslamStatusData newUslamStatusData = null;
        try {
            newUslamStatusData = (UslamStatusData) JsonDecoder.INSTANCE.decode(msg, UslamStatusData.class);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        _doOnReceiveUslamMsg(code, newUslamStatusData);
    }

    public final void _doOnReceiveUslamMsg(int code, UslamStatusData newUslamStatusData) {
        if (newUslamStatusData == null) {
            return;
        }
        synchronized (getCurrUslamCodeLock()) {
            int currCode = getCurrUslamStatusData().getCode();
            getCurrUslamStatusData().getX();
            getCurrUslamStatusData().getY();
            getCurrUslamStatusData().getTheta();
            float newX = newUslamStatusData.getX();
            float newY = newUslamStatusData.getY();
            float newTheta = newUslamStatusData.getTheta();
            if (currCode != code) {
                getCurrUslamStatusData().setCode(code);
                getCurrUslamStatusData().setX(newX);
                getCurrUslamStatusData().setY(newY);
                getCurrUslamStatusData().setTheta(newTheta);
                getCurrUslamCode().set(code);
                notifyUslamStatusChanged(code, newX, newY, newTheta);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addOnUslamStatueChangedListener(OnUslamStatusChangedListener listener) {
        if (listener == null) {
            return;
        }
        try {
            if (getUslamStatusListener().contains(listener)) {
                return;
            }
            getUslamStatusListener().add(listener);
            if (RobotControlManager.INSTANCE.get().isTcpConnected()) {
                synchronized (getCurrUslamCodeLock()) {
                    UslamStatusData uslamStatusData = getCurrUslamStatusData();
                    if (uslamStatusData != null && uslamStatusData.getCode() != -9999999) {
                        listener.onStatusChanged(uslamStatusData.getCode(), uslamStatusData.getX(), uslamStatusData.getY(), uslamStatusData.getTheta());
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void removeOnUslamStatueChangedListener(OnUslamStatusChangedListener listener) {
        if (listener == null || getUslamStatusListener() == null || getUslamStatusListener().isEmpty()) {
            return;
        }
        try {
            getUslamStatusListener().remove(listener);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearOnUslamStatueChangedListener() {
        if (getUslamStatusListener() == null || getUslamStatusListener().isEmpty()) {
            return;
        }
        try {
            getUslamStatusListener().clear();
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void notifyUslamStatusChanged$default(MapService mapService, int i, float f, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = MapConst.USLAM_UN_RECEIVE;
        }
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f3 = 0.0f;
        }
        mapService.notifyUslamStatusChanged(i, f, f2, f3);
    }

    public final void notifyUslamStatusChanged(int status, float x, float y, float theta) {
        if (getUslamStatusListener() == null || getUslamStatusListener().isEmpty() || status == -9999999) {
            return;
        }
        try {
            for (OnUslamStatusChangedListener item : getUslamStatusListener()) {
                if (item != null) {
                    item.onStatusChanged(status, x, y, theta);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public final void notifyUnsetMap() {
        LogUtils.d("notifyUnsetMap 00: ");
        synchronized (getUnsetMapListeners()) {
            LogUtils.d("notifyUnsetMap 111: ");
            if (getUnsetMapListeners() != null && !getUnsetMapListeners().getList().isEmpty()) {
                LogUtils.d("notifyUnsetMap 55: ");
                try {
                    for (OnUnsetMapListener item : getUnsetMapListeners().getList()) {
                        if (item != null) {
                            try {
                                LogUtils.d("notifyUnsetMap 666: ");
                                item.onUnsetMap();
                            } catch (Throwable e) {
                                LogUtils.d("notifyUnsetMap 777: ");
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable e2) {
                    e2.printStackTrace();
                    LogUtils.d("notifyUnsetMap 888: ");
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addPointsChangedListener(OnPointsChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPointsChangedListener().add(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removePointsChangedListener(OnPointsChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getPointsChangedListener().remove(listener);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearPointsChangedListener() {
        getPointsChangedListener().clear();
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void addRobotCountListener(IRobotCountListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public boolean removeRobotCountListener(IRobotCountListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            if (getRobotCountListeners() != null && !getRobotCountListeners().isEmpty()) {
                return getRobotCountListeners().remove(listener);
            }
            return true;
        } catch (Throwable e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public void clearRobotCountListener() {
        try {
            if (getRobotCountListeners() != null && !getRobotCountListeners().isEmpty()) {
                getRobotCountListeners().clear();
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService
    public AsyncTask<String, CodeException> getMapIdJsonMd5(final String mapId) {
        return new AsyncTask<String, CodeException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService$getMapIdJsonMd5$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws JSONException {
                String sessionId = RobotMsg.INSTANCE.newSessionId();
                this.this$0.getTasks().put(sessionId, this);
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("mapName", mapId);
                RobotControlManager.INSTANCE.get().sendMsg(Navigation.MSG_REQUEST_GET_MAP_MD5, (112 & 2) != 0 ? null : sessionId, (112 & 4) != 0 ? null : jsonObj, (112 & 8) != 0 ? null : null, (112 & 16) == 0 ? null : null, (112 & 32) != 0 ? 10 : 0, (112 & 64) != 0 ? RobotConst.SEND_TIMEOUT : 0L);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onCancel() {
                super.onCancel();
                this.this$0.removeTask(this);
            }
        };
    }

    public static /* synthetic */ void notifyRobotCountChanged$default(MapService mapService, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        mapService.notifyRobotCountChanged(i);
    }

    public final void notifyRobotCountChanged(int count) {
        try {
            synchronized (RobotCountNotify.class) {
                this.robotCount = count;
                Unit unit = Unit.INSTANCE;
            }
            if (getRobotCountListeners() != null && !getRobotCountListeners().isEmpty()) {
                for (IRobotCountListener item : getRobotCountListeners()) {
                    item.onRobotCountChanged(count);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public final void notifyPointsChanged(List<PointsChangedMsg> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.isEmpty()) {
            return;
        }
        if (LogConfig.enableTcpAll()) {
            LogUtils.d(TAG, "noitfyPointsChanged mapping_userpoints_notify: " + points);
        }
        synchronized (getPointsChangedListener()) {
            Iterator<OnPointsChangedListener> it = getPointsChangedListener().getList().iterator();
            while (it.hasNext()) {
                OnPointsChangedListener item = it.next();
                if (item == null) {
                    it.remove();
                }
                item.onPointsChanged(points);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: MapService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "get", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IMapService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IMapService get() {
            return INSTANCE.INSTANCE.getInstance();
        }
    }

    /* JADX INFO: compiled from: MapService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService$INSTANCE;", RobotConst.EMPTY_STR, "()V", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "getInstance", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapService;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTANCE {
        public static final INSTANCE INSTANCE = new INSTANCE();
        private static final MapService instance = new MapService(null);

        private INSTANCE() {
        }

        public final MapService getInstance() {
            return instance;
        }
    }
}
