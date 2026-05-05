package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.DockMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapDownloadInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.NoiseArea;
import com.ubtechinc.coreservice.robotcontrol.message.map.PathPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.Pointer;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestLocationMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrol.message.map.Zone;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.GetMapJsonResponse;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Pose;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.ResponseMarker;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.SaveLoginPointsResponse;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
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
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IMapService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\rH&J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0014H&J.\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001cH&J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020 H&J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\"H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020$H&J\u0012\u0010%\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010&H&J\u0012\u0010'\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010(H&J$\u0010)\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0*2\u0006\u0010\u000f\u001a\u00020\u0010H&J$\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0*2\u0006\u0010.\u001a\u00020/H&J \u00100\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0016\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b0\tH&J6\u00103\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u001c\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\rH&J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\b\u00109\u001a\u00020\u0003H&J \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J\b\u0010@\u001a\u00020\u0003H&J\b\u0010A\u001a\u00020\u0003H&J\u001c\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010C\u001a\u00020\u0010H&J'\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100FH&¢\u0006\u0002\u0010GJ\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010I\u001a\u00020\u0010H&J\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J(\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J.\u0010L\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J(\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\n\u0010N\u001a\u0004\u0018\u00010OH&J\n\u0010P\u001a\u0004\u0018\u00010QH&J\n\u0010R\u001a\u0004\u0018\u00010SH&J(\u0010T\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0014\u0010V\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u000b0\tH&J\u001c\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u001c\u0010X\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0Y\u0012\u0004\u0012\u00020\u000b0\tH&J\u001e\u0010Z\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010C\u001a\u00020\u0010H&J0\u0010[\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010Y\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0010H&J\"\u0010]\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J \u0010^\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J2\u0010_\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010`\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J&\u0010a\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010c\u001a\u0004\u0018\u00010\u0010H&J(\u0010d\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010F\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\"\u0010e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J.\u0010f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\"\u0010g\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020h0YH&J$\u0010j\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020k\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u001c\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0014\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\tH&J$\u0010n\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020o\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J \u0010p\u001a\u000e\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J&\u0010r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010s\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010t\u001a\u00020\u0010H&J$\u0010u\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020s\u0018\u00010Y\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J$\u0010v\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020w\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J$\u0010x\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020y\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J$\u0010z\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020{\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J \u0010|\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\b\u0010}\u001a\u00020\nH&J\u000f\u0010~\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u007fJ\t\u0010\u0080\u0001\u001a\u00020\nH&J\t\u0010\u0081\u0001\u001a\u00020\nH&J\t\u0010\u0082\u0001\u001a\u00020\nH&J\t\u0010\u0083\u0001\u001a\u00020\nH&J\t\u0010\u0084\u0001\u001a\u00020\nH&J\t\u0010\u0085\u0001\u001a\u00020\nH&J\t\u0010\u0086\u0001\u001a\u00020\nH&J3\u0010\u0087\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0*2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J3\u0010\u008a\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0*2\b\u0010\u0088\u0001\u001a\u00030\u008b\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J=\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010\u008d\u0001\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u00102\t\b\u0002\u0010\u008e\u0001\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J?\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\u0090\u0001\u001a\u00030\u0091\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u00012\b\u0010\u0093\u0001\u001a\u00030\u0091\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J!\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J3\u0010\u0095\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010Q\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0*2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0011\u0010\u0098\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0011\u0010\u0099\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0011\u0010\u009a\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0014H&J\u0011\u0010\u009b\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u001cH&J\u0013\u0010\u009c\u0001\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u001eH&J\u0011\u0010\u009d\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020 H&J\u0013\u0010\u009e\u0001\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\"H&J\u0011\u0010\u009f\u0001\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020$H&J\u0013\u0010 \u0001\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010&H&J\u0013\u0010¡\u0001\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010(H&J5\u0010¢\u0001\u001a\u000f\u0012\u0005\u0012\u00030£\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010¤\u0001\u001a\u00020\n2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00120YH&J)\u0010¥\u0001\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J&\u0010¦\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010§\u0001\u001a\u00020\u0010H&Jy\u0010¨\u0001\u001a\u000f\u0012\u0005\u0012\u00030©\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u000f\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010Y2\u000f\u0010«\u0001\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010Y2\u000f\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010Y2\u000f\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010Y2\u000f\u0010®\u0001\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010FH&¢\u0006\u0003\u0010¯\u0001J.\u0010°\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u000f\u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010YH&J&\u0010²\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010§\u0001\u001a\u00020\u0010H&J\u001e\u0010³\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010´\u0001\u001a\u00020\u0010H&J7\u0010µ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010¤\u0001\u001a\u00020\n2\u000f\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010YH&J7\u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010¤\u0001\u001a\u00020\n2\u000f\u0010·\u0001\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010YH&J7\u0010¸\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010¤\u0001\u001a\u00020\n2\u000f\u0010·\u0001\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010YH&J7\u0010¹\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0007\u0010¤\u0001\u001a\u00020\n2\u000f\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010YH&J!\u0010º\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J7\u0010»\u0001\u001a\u000f\u0012\u0005\u0012\u00030©\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010¼\u0001\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u001e\u0010½\u0001\u001a\u000f\u0012\u0005\u0012\u00030©\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J!\u0010¾\u0001\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J!\u0010¿\u0001\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J!\u0010À\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J)\u0010Á\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0018\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&¨\u0006Â\u0001"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IMapService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateService;", "addLocationChangeListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnLocationChangeListener;", "addLocationLossListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnLocationLossListener;", "addLogicMap", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/delivery/common/exception/CodeException;", "mapInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapInfo;", "addLogicPoint", "mapId", RobotConst.EMPTY_STR, "point", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", "addMapInfoChngeListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnMapInfoChangeListener;", "addMark", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/ResponseMarker;", "name", "extraParams", "Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;", "addNavigateInitListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnNavigateInitListener;", "addOnUslamStatueChangedListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnUslamStatusChangedListener;", "addPointsChangedListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnPointsChangedListener;", "addQrcodeChangeListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnQrcodeChangeListener;", "addRobotCountListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/IRobotCountListener;", "addScanToQrcodeListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnScanToQrcodeListener;", "addUnsetmapListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnUnsetMapListener;", "autoDownStop", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "autoGoStop", "dockMsg", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/DockMsg;", "cancelSetMap", RobotConst.EMPTY_STR, "cancelStop", "changeMarkName", "newName", "chgLogicMap", "chgLogicPoint", "clearLocationChangeListener", "clearLocationLossListener", "clearMapInfoChngeListener", "clearMark", "clearNavigateInitListener", "clearOnUslamStatueChangedListener", "clearPointsChangedListener", "clearQrCodeChangeListener", "clearRobotCountListener", "clearScanToQrcodeListener", "clearUnsetmapListener", "delLogicPoint", "pointId", "delLogicPoints", "pointIds", RobotConst.EMPTY_STR, "([Ljava/lang/String;)Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "deleteFtpFile", "ftpFilePath", "deleteLogicMap", "deleteMap", "deleteMark", "downloadMap", "getCurrMapInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "getCurrentLocationInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "getCurrentPos", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "getDownloadInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapDownloadInfo;", "getLocation", "getLogicMap", "getLogicMapList", RobotConst.EMPTY_STR, "getLogicPoint", "getLogicPoints", "groupName", "getMap", "getMapIdJsonMd5", "getMapInfo", "checkInDb", "getMapJsonItems", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/GetMapJsonResponse;", "type", "getMapList", "getMapVersion", "getMarks", "getNearestPathPoint", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/PathPoint;", "points", "getNoise", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/NoiseArea;", "getNoiseImage", "getPushMode", "getQrcodes", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/QrcodePoint;", "getRobotLocation", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Pointer;", "getRoute", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapRoute;", "routeId", "getRoutes", "getVirtualPath", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualPathLine;", "getVirtualWall", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/VirtualWallLine;", "getZones", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Zone;", "incrementalUpdateQrcodes", "isBuildingMap", "isLocated", "()Ljava/lang/Boolean;", "isLocationing", "isMissLocation", "isNavigating", "isNeedLocation", "isUnInit", "isUnsetMap", "isUslamIdle", "navigationTo", "msg", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavToMsg;", "navigationToLift", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg;", "notifyUploadResult", MapJsonKey.MAPINFO.KEY_FLOOR_NUM, "isDefault", "pointReachable", MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "reBuildMap", "relocate", "reloacteMsg", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/ReLocationMsg;", "removeLocationChangeListener", "removeLocationLossListener", "removeMapInfoChngeListener", "removeNavigateInitListener", "removeOnUslamStatueChangedListener", "removePointsChangedListener", "removeQrcodeChangeListener", "removeRobotCountListener", "removeScanToQrcodeListener", "removeUnsetmapListener", "saveLogicPoints", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/SaveLoginPointsResponse;", "isRealtime", "setMap", "setMapImage", "base64", "setMapJsonItems", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/WithMd5Response;", "virtualPaths", "virtualWalls", "qrcodes", "zones", "objects", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;[Ljava/lang/Object;)Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "setNoise", "noises", "setNoiseImage", "setPushMode", "mode", "setQrcodes", "setVirtualPath", "virtualWallLines", "setVirtualWall", "setZones", "startBuildMap", "stopBuildMap", "save", "stopIncrementalUpdateQrcodes", "stopNavigationTo", "stopRelocate", "updateMap", "uploadMap", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IMapService extends IRobotStateService {
    void addLocationChangeListener(OnLocationChangeListener listener);

    void addLocationLossListener(OnLocationLossListener listener);

    AsyncTask<Boolean, CodeException> addLogicMap(LogicMapInfo mapInfo);

    AsyncTask<Boolean, CodeException> addLogicPoint(String mapId, LogicMapPoint point);

    void addMapInfoChngeListener(OnMapInfoChangeListener listener);

    AsyncTask<List<ResponseMarker>, CodeException> addMark(String name, ExtraParams extraParams);

    void addNavigateInitListener(OnNavigateInitListener listener);

    void addOnUslamStatueChangedListener(OnUslamStatusChangedListener listener);

    void addPointsChangedListener(OnPointsChangedListener listener);

    void addQrcodeChangeListener(OnQrcodeChangeListener listener);

    void addRobotCountListener(IRobotCountListener listener);

    void addScanToQrcodeListener(OnScanToQrcodeListener listener);

    void addUnsetmapListener(OnUnsetMapListener listener);

    ProgressiveAsyncTask<Object, CodeException, MapProgress> autoDownStop(String mapId);

    ProgressiveAsyncTask<Object, CodeException, MapProgress> autoGoStop(DockMsg dockMsg);

    AsyncTask<Integer, CodeException> cancelSetMap(ExtraParams extraParams);

    AsyncTask<Object, CodeException> cancelStop();

    AsyncTask<List<ResponseMarker>, CodeException> changeMarkName(String name, String newName, ExtraParams extraParams);

    AsyncTask<Boolean, CodeException> chgLogicMap(LogicMapInfo mapInfo);

    AsyncTask<Boolean, CodeException> chgLogicPoint(LogicMapPoint point);

    void clearLocationChangeListener();

    void clearLocationLossListener();

    void clearMapInfoChngeListener();

    AsyncTask<Boolean, CodeException> clearMark(ExtraParams extraParams);

    void clearNavigateInitListener();

    void clearOnUslamStatueChangedListener();

    void clearPointsChangedListener();

    void clearQrCodeChangeListener();

    void clearRobotCountListener();

    void clearScanToQrcodeListener();

    void clearUnsetmapListener();

    AsyncTask<Boolean, CodeException> delLogicPoint(String pointId);

    AsyncTask<Boolean, CodeException> delLogicPoints(String[] pointIds);

    AsyncTask<Boolean, CodeException> deleteFtpFile(String ftpFilePath);

    AsyncTask<Boolean, CodeException> deleteLogicMap(String mapId);

    AsyncTask<Boolean, CodeException> deleteMap(String name, ExtraParams extraParams);

    AsyncTask<List<ResponseMarker>, CodeException> deleteMark(String name, ExtraParams extraParams);

    AsyncTask<String, CodeException> downloadMap(String name, ExtraParams extraParams);

    MapInfo getCurrMapInfo();

    Location getCurrentLocationInfo();

    Pose getCurrentPos();

    AsyncTask<MapDownloadInfo, CodeException> getDownloadInfo(String mapId, ExtraParams extraParams);

    AsyncTask<Location, CodeException> getLocation();

    AsyncTask<LogicMapInfo, CodeException> getLogicMap(String mapId);

    AsyncTask<List<LogicMapInfo>, CodeException> getLogicMapList();

    AsyncTask<LogicMapPoint, CodeException> getLogicPoint(String pointId);

    AsyncTask<List<LogicMapPoint>, CodeException> getLogicPoints(String mapId, String groupName);

    AsyncTask<String, CodeException> getMap(ExtraParams extraParams);

    AsyncTask<String, CodeException> getMapIdJsonMd5(String mapId);

    AsyncTask<MapInfo, CodeException> getMapInfo(String name, boolean checkInDb, ExtraParams extraParams);

    AsyncTask<GetMapJsonResponse, CodeException> getMapJsonItems(String mapId, String type);

    AsyncTask<String[], CodeException> getMapList(ExtraParams extraParams);

    AsyncTask<String, CodeException> getMapVersion(ExtraParams extraParams);

    AsyncTask<List<ResponseMarker>, CodeException> getMarks(String name, ExtraParams extraParams);

    AsyncTask<PathPoint, CodeException> getNearestPathPoint(List<PathPoint> points);

    AsyncTask<List<NoiseArea>, CodeException> getNoise(String mapId);

    AsyncTask<Boolean, CodeException> getNoiseImage(String mapId);

    AsyncTask<String, CodeException> getPushMode();

    AsyncTask<List<QrcodePoint>, CodeException> getQrcodes(String mapId);

    AsyncTask<Pointer, CodeException> getRobotLocation(ExtraParams extraParams);

    AsyncTask<MapRoute, CodeException> getRoute(String mapId, String routeId);

    AsyncTask<List<MapRoute>, CodeException> getRoutes(String mapId);

    AsyncTask<List<VirtualPathLine>, CodeException> getVirtualPath(String mapId);

    AsyncTask<List<VirtualWallLine>, CodeException> getVirtualWall(String mapId);

    AsyncTask<List<Zone>, CodeException> getZones(String mapId);

    AsyncTask<Boolean, CodeException> incrementalUpdateQrcodes(ExtraParams extraParams);

    boolean isBuildingMap();

    Boolean isLocated();

    boolean isLocationing();

    boolean isMissLocation();

    boolean isNavigating();

    boolean isNeedLocation();

    boolean isUnInit();

    boolean isUnsetMap();

    boolean isUslamIdle();

    ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationTo(RequestNavToMsg msg, ExtraParams extraParams);

    ProgressiveAsyncTask<Object, CodeException, MapProgress> navigationToLift(com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg msg, ExtraParams extraParams);

    AsyncTask<Boolean, CodeException> notifyUploadResult(int floor, String mapId, boolean isDefault, ExtraParams extraParams);

    AsyncTask<Pointer, CodeException> pointReachable(float x, float y, float theta, ExtraParams extraParams);

    AsyncTask<Boolean, CodeException> reBuildMap(ExtraParams extraParams);

    ProgressiveAsyncTask<Location, CodeException, MapProgress> relocate(RequestLocationMsg reloacteMsg, ExtraParams extraParams);

    boolean removeLocationChangeListener(OnLocationChangeListener listener);

    boolean removeLocationLossListener(OnLocationLossListener listener);

    boolean removeMapInfoChngeListener(OnMapInfoChangeListener listener);

    boolean removeNavigateInitListener(OnNavigateInitListener listener);

    void removeOnUslamStatueChangedListener(OnUslamStatusChangedListener listener);

    boolean removePointsChangedListener(OnPointsChangedListener listener);

    void removeQrcodeChangeListener(OnQrcodeChangeListener listener);

    boolean removeRobotCountListener(IRobotCountListener listener);

    void removeScanToQrcodeListener(OnScanToQrcodeListener listener);

    void removeUnsetmapListener(OnUnsetMapListener listener);

    AsyncTask<SaveLoginPointsResponse, CodeException> saveLogicPoints(String mapId, boolean isRealtime, List<? extends LogicMapPoint> points);

    AsyncTask<Integer, CodeException> setMap(String name, ExtraParams extraParams);

    AsyncTask<Boolean, CodeException> setMapImage(String mapId, String base64);

    AsyncTask<WithMd5Response, CodeException> setMapJsonItems(String mapId, List<VirtualPathLine> virtualPaths, List<VirtualWallLine> virtualWalls, List<? extends QrcodePoint> qrcodes, List<Zone> zones, Object[] objects);

    AsyncTask<Boolean, CodeException> setNoise(String mapId, List<NoiseArea> noises);

    AsyncTask<Boolean, CodeException> setNoiseImage(String mapId, String base64);

    AsyncTask<String, CodeException> setPushMode(String mode);

    AsyncTask<Boolean, CodeException> setQrcodes(String mapId, boolean isRealtime, List<? extends QrcodePoint> qrcodes);

    AsyncTask<Boolean, CodeException> setVirtualPath(String mapId, boolean isRealtime, List<VirtualPathLine> virtualWallLines);

    AsyncTask<Boolean, CodeException> setVirtualWall(String mapId, boolean isRealtime, List<VirtualWallLine> virtualWallLines);

    AsyncTask<Boolean, CodeException> setZones(String mapId, boolean isRealtime, List<Zone> zones);

    AsyncTask<Boolean, CodeException> startBuildMap(ExtraParams extraParams);

    AsyncTask<WithMd5Response, CodeException> stopBuildMap(boolean save, String name, ExtraParams extraParams);

    AsyncTask<WithMd5Response, CodeException> stopIncrementalUpdateQrcodes(String mapId);

    AsyncTask<Integer, CodeException> stopNavigationTo(ExtraParams extraParams);

    AsyncTask<Integer, CodeException> stopRelocate(ExtraParams extraParams);

    AsyncTask<Boolean, CodeException> updateMap(ExtraParams extraParams);

    AsyncTask<String, CodeException> uploadMap(String name, ExtraParams extraParams);

    /* JADX INFO: compiled from: IMapService.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncTask getMapVersion$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMapVersion");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.getMapVersion(extraParams);
        }

        public static /* synthetic */ AsyncTask getMap$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMap");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.getMap(extraParams);
        }

        public static /* synthetic */ AsyncTask setMap$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMap");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.setMap(str, extraParams);
        }

        public static /* synthetic */ AsyncTask cancelSetMap$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelSetMap");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.cancelSetMap(extraParams);
        }

        public static /* synthetic */ AsyncTask getMapList$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMapList");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.getMapList(extraParams);
        }

        public static /* synthetic */ ProgressiveAsyncTask relocate$default(IMapService iMapService, RequestLocationMsg requestLocationMsg, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: relocate");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.relocate(requestLocationMsg, extraParams);
        }

        public static /* synthetic */ AsyncTask stopRelocate$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopRelocate");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.stopRelocate(extraParams);
        }

        public static /* synthetic */ ProgressiveAsyncTask navigationTo$default(IMapService iMapService, RequestNavToMsg requestNavToMsg, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigationTo");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.navigationTo(requestNavToMsg, extraParams);
        }

        public static /* synthetic */ AsyncTask stopNavigationTo$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopNavigationTo");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.stopNavigationTo(extraParams);
        }

        public static /* synthetic */ ProgressiveAsyncTask navigationToLift$default(IMapService iMapService, com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg requestNavToMsg, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigationToLift");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.navigationToLift(requestNavToMsg, extraParams);
        }

        public static /* synthetic */ AsyncTask getMarks$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMarks");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.getMarks(str, extraParams);
        }

        public static /* synthetic */ AsyncTask addMark$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addMark");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.addMark(str, extraParams);
        }

        public static /* synthetic */ AsyncTask changeMarkName$default(IMapService iMapService, String str, String str2, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeMarkName");
            }
            if ((i & 4) != 0) {
                extraParams = null;
            }
            return iMapService.changeMarkName(str, str2, extraParams);
        }

        public static /* synthetic */ AsyncTask deleteMark$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteMark");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.deleteMark(str, extraParams);
        }

        public static /* synthetic */ AsyncTask clearMark$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearMark");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.clearMark(extraParams);
        }

        public static /* synthetic */ AsyncTask uploadMap$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadMap");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.uploadMap(str, extraParams);
        }

        public static /* synthetic */ AsyncTask downloadMap$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadMap");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.downloadMap(str, extraParams);
        }

        public static /* synthetic */ AsyncTask deleteMap$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteMap");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.deleteMap(str, extraParams);
        }

        public static /* synthetic */ AsyncTask startBuildMap$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startBuildMap");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.startBuildMap(extraParams);
        }

        public static /* synthetic */ AsyncTask reBuildMap$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reBuildMap");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.reBuildMap(extraParams);
        }

        public static /* synthetic */ AsyncTask updateMap$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMap");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.updateMap(extraParams);
        }

        public static /* synthetic */ AsyncTask stopBuildMap$default(IMapService iMapService, boolean z, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopBuildMap");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                extraParams = null;
            }
            return iMapService.stopBuildMap(z, str, extraParams);
        }

        public static /* synthetic */ AsyncTask pointReachable$default(IMapService iMapService, float f, float f2, float f3, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pointReachable");
            }
            if ((i & 8) != 0) {
                extraParams = null;
            }
            return iMapService.pointReachable(f, f2, f3, extraParams);
        }

        public static /* synthetic */ AsyncTask getRobotLocation$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRobotLocation");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.getRobotLocation(extraParams);
        }

        public static /* synthetic */ AsyncTask getMapInfo$default(IMapService iMapService, String str, boolean z, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMapInfo");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                extraParams = null;
            }
            return iMapService.getMapInfo(str, z, extraParams);
        }

        public static /* synthetic */ AsyncTask getLogicPoints$default(IMapService iMapService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLogicPoints");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return iMapService.getLogicPoints(str, str2);
        }

        public static /* synthetic */ AsyncTask getDownloadInfo$default(IMapService iMapService, String str, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDownloadInfo");
            }
            if ((i & 2) != 0) {
                extraParams = null;
            }
            return iMapService.getDownloadInfo(str, extraParams);
        }

        public static /* synthetic */ AsyncTask notifyUploadResult$default(IMapService iMapService, int i, String str, boolean z, ExtraParams extraParams, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyUploadResult");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                extraParams = null;
            }
            return iMapService.notifyUploadResult(i, str, z, extraParams);
        }

        public static /* synthetic */ AsyncTask incrementalUpdateQrcodes$default(IMapService iMapService, ExtraParams extraParams, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementalUpdateQrcodes");
            }
            if ((i & 1) != 0) {
                extraParams = null;
            }
            return iMapService.incrementalUpdateQrcodes(extraParams);
        }
    }
}
