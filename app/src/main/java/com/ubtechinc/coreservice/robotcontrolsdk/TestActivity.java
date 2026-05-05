package com.ubtechinc.coreservice.robotcontrolsdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ubtechinc.coreservice.robotcontrol.data.Language;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import com.ubtechinc.coreservice.robotcontrol.message.WarmInfoMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin;
import com.ubtechinc.coreservice.robotcontrol.message.map.Point;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IBatteryListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.IWarmInfoListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnLocationChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnMapInfoChangeListener;
import com.ubtechinc.coreservice.robotcontrolsdk.service.diagnosis.DiagnosisService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.ImageUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: TestActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\u0006\u0010!\u001a\u00020\u001cJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\r\u001a\u00060\u000ej\u0002`\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/TestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "bitmap", "Landroid/graphics/Bitmap;", "lang", RobotConst.EMPTY_STR, "markerIndex", RobotConst.EMPTY_STR, "pointA", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Point;", "pointB", "pushMode", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getSb", "()Ljava/lang/StringBuilder;", "sb$delegate", "Lkotlin/Lazy;", "targetPoint", "tvMsg", "Landroid/widget/TextView;", "getTvMsg", "()Landroid/widget/TextView;", "setTvMsg", "(Landroid/widget/TextView;)V", "initLogic", RobotConst.EMPTY_STR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showMsg", "toMapBitmap", "base64", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestActivity extends AppCompatActivity {
    public static final String TAG = "RobotControlTest";
    private Bitmap bitmap;
    private int markerIndex;
    private Point targetPoint;
    private TextView tvMsg;
    private final Point pointB = new Point(0.38097253f, -0.33430248f);
    private final Point pointA = new Point(0.12684067f, -0.18624586f);
    private String pushMode = DebugKt.DEBUG_PROPERTY_VALUE_ON;
    private String lang = Language.VAL_ZH;

    /* JADX INFO: renamed from: sb$delegate, reason: from kotlin metadata */
    private final Lazy sb = LazyKt.lazy(new Function0<StringBuilder>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity$sb$2
        @Override // kotlin.jvm.functions.Function0
        public final StringBuilder invoke() {
            return new StringBuilder();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final StringBuilder getSb() {
        return (StringBuilder) this.sb.getValue();
    }

    public final TextView getTvMsg() {
        return this.tvMsg;
    }

    public final void setTvMsg(TextView textView) {
        this.tvMsg = textView;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rbctl_sdk_activity_test);
        initView();
        initLogic();
    }

    public final void showMsg() {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TestActivity.m113showMsg$lambda0(this.f$0);
                }
            });
            return;
        }
        TextView textView = this.tvMsg;
        if (textView == null) {
            return;
        }
        textView.setText(getSb().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showMsg$lambda-0, reason: not valid java name */
    public static final void m113showMsg$lambda0(TestActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showMsg();
    }

    public final void initView() {
        this.tvMsg = (TextView) findViewById(R.id.tv_msg);
        DiagnosisService.INSTANCE.get().addBatteryListener(new IBatteryListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity.initView.1
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.IBatteryListener
            public void onBatteryChange(BatteryNotifyMsg batterInfo) {
                Intrinsics.checkNotNullParameter(batterInfo, "batterInfo");
                TestActivity.this.getSb().append("onBatteryChange: " + batterInfo + " \n");
                TestActivity.this.showMsg();
            }
        });
        DiagnosisService.INSTANCE.get().addWarmListener(new IWarmInfoListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity.initView.2
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.IWarmInfoListener
            public void onReceiveWarmInfo(WarmInfoMsg warmInfo) {
                Intrinsics.checkNotNullParameter(warmInfo, "warmInfo");
                TestActivity.this.getSb().append("onReceiveWarmInfo: " + warmInfo + " \n");
                TestActivity.this.showMsg();
            }
        });
        MapService.INSTANCE.get().addLocationChangeListener(new OnLocationChangeListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity.initView.3
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.OnLocationChangeListener
            public void onLocationChange(Location location) {
                Intrinsics.checkNotNullParameter(location, "location");
                TestActivity.this.getSb().append("onLocationChange: " + location + " \n");
                TestActivity.this.showMsg();
            }
        });
        MapService.INSTANCE.get().addMapInfoChngeListener(new OnMapInfoChangeListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity.initView.4
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.OnMapInfoChangeListener
            public void onMapInfoChanged(MapInfo mapInfo) {
                MapOrigin origin;
                MapOrigin origin2;
                MapOrigin origin3;
                StringBuilder sb = TestActivity.this.getSb();
                Float fValueOf = null;
                Float fValueOf2 = mapInfo != null ? Float.valueOf(mapInfo.getWidth()) : null;
                Float fValueOf3 = mapInfo != null ? Float.valueOf(mapInfo.getHeight()) : null;
                Float fValueOf4 = mapInfo != null ? Float.valueOf(mapInfo.getResolution()) : null;
                Float fValueOf5 = (mapInfo == null || (origin3 = mapInfo.getOrigin()) == null) ? null : Float.valueOf(origin3.getX());
                Float fValueOf6 = (mapInfo == null || (origin2 = mapInfo.getOrigin()) == null) ? null : Float.valueOf(origin2.getY());
                if (mapInfo != null && (origin = mapInfo.getOrigin()) != null) {
                    fValueOf = Float.valueOf(origin.getTheta());
                }
                sb.append("onMapInfoChanged: width：" + fValueOf2 + ", height: " + fValueOf3 + ", resolutio: " + fValueOf4 + "， x: " + fValueOf5 + "， y: " + fValueOf6 + "， theta: " + fValueOf + " \n");
                TestActivity.this.showMsg();
            }
        });
        MapService.INSTANCE.get().addRobotStateListener(new IRobotStateListener() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.TestActivity.initView.5
            @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateListener
            public void onRobotConnected() {
                TestActivity.this.getSb().append("onRobotConnected \n");
                TestActivity.this.showMsg();
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateListener
            public void onRobotDisconnecting() {
                TestActivity.this.getSb().append("onRobotDisconnecting \n");
                TestActivity.this.showMsg();
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IRobotStateListener
            public void onRobotDisconnected() {
                TestActivity.this.getSb().append("onRobotDisconnected \n");
                TestActivity.this.showMsg();
            }
        });
    }

    public final void initLogic() {
        RobotControlManager robotControlManager = RobotControlManager.INSTANCE.get();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        robotControlManager.init(applicationContext);
        RobotControlManager.INSTANCE.get().startMapService();
        RobotControlManager.INSTANCE.get().startPropertyService();
        RobotControlManager.INSTANCE.get().startVoiceService();
        RobotControlManager.INSTANCE.get().startDiagnosisService();
    }

    public final Bitmap toMapBitmap(String base64) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        Bitmap tempBitmap = ImageUtils.decodeBitmapFromBase64(base64);
        Bitmap.Config config = tempBitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap copy = tempBitmap.copy(config, true);
        if (!Intrinsics.areEqual(tempBitmap, copy)) {
            tempBitmap.recycle();
            return copy;
        }
        return tempBitmap;
    }
}
