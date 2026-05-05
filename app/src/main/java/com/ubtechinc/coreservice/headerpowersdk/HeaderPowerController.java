package com.ubtechinc.coreservice.headerpowersdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface;
import com.ubtechinc.coreservice.headerpower.IQueryCommandListener;
import com.ubtechinc.coreservice.headerpower.ISendCommandListener;
import com.ubtechinc.coreservice.headerpower.bean.BoxDoorEntity;
import com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity;
import com.ubtechinc.coreservice.headerpower.bean.DevicesStateEntity;
import com.ubtechinc.coreservice.headerpower.bean.StateEntity;
import com.ubtechinc.coreservice.headerpower.bean.VersionEntity;
import com.ubtechinc.coreservice.headerpower.util.LogUtils;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtrobot.async.AsyncTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HeaderPowerController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0002\r\u0012\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001lB\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\"\u0010\u001b\u001a\u00020\u001c2\u0018\u0010\u001d\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001eH\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001c\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0014\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0014\u0010,\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0014\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\b\u00100\u001a\u00020\u0017H\u0002J\u0010\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\nH\u0016J\u0010\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0010H\u0016J$\u00104\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015H\u0016JT\u00108\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u0015H\u0016J4\u0010A\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020CH\u0016J\u001c\u0010G\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00106\u001a\u00020\u0015H\u0016J4\u0010H\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\u0015H\u0016J\u001c\u0010M\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010N\u001a\u000205H\u0016J\u001c\u0010O\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010N\u001a\u000205H\u0016J\u0010\u0010P\u001a\u00020\u00172\u0006\u00102\u001a\u00020\nH\u0016J\u001c\u0010Q\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010R\u001a\u00020SH\u0016J4\u0010T\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010:\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u0015H\u0016J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010V\u001a\u00020CH\u0016J4\u0010W\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010B\u001a\u0002052\u0006\u0010D\u001a\u0002052\u0006\u0010E\u001a\u0002052\u0006\u0010F\u001a\u000205H\u0016J\u0010\u0010X\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0010H\u0016J$\u0010Y\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010Z\u001a\u0002052\u0006\u00106\u001a\u00020\u0015H\u0016J\\\u0010[\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010Z\u001a\u0002052\u0006\u0010\\\u001a\u0002052\u0006\u0010]\u001a\u0002052\u0006\u0010^\u001a\u0002052\u0006\u0010_\u001a\u0002052\u0006\u0010`\u001a\u0002052\u0006\u0010a\u001a\u0002052\u0006\u0010b\u001a\u0002052\u0006\u0010c\u001a\u000205H\u0016J$\u0010d\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010e\u001a\u0002052\u0006\u0010\\\u001a\u000205H\u0016J$\u0010f\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u000205H\u0016J,\u0010j\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010g\u001a\u00020h2\u0006\u0010k\u001a\u00020h2\u0006\u0010i\u001a\u000205H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00100\tj\b\u0012\u0004\u0012\u00020\u0010`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerController;", "Landroid/content/ServiceConnection;", "Lcom/ubtechinc/coreservice/headerpowersdk/IHeaderPowerControl;", "()V", "context", "Landroid/content/Context;", "headerPowerBinder", "Lcom/ubtechinc/coreservice/headerpower/IHeaderPowerInterface;", "headerSensorListenerList", "Ljava/util/ArrayList;", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/HeaderSensorStatusListener;", "Lkotlin/collections/ArrayList;", "headerSensorStatusListener", "com/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$headerSensorStatusListener$1", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$headerSensorStatusListener$1;", "objectInBoxListenerList", "Lcom/ubtechinc/coreservice/headerpowersdk/iinterface/ObjectInBoxStatusListener;", "objectInBoxStatusListener", "com/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$objectInBoxStatusListener$1", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$objectInBoxStatusListener$1;", "unBind", RobotConst.EMPTY_STR, "bind", RobotConst.EMPTY_STR, "getAdvertScreenSwitch", "Lcom/ubtrobot/async/AsyncTask;", "Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerThrowable;", "getObjectInBoxStatusEntity", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "data", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "onDestroy", "onServiceConnected", "p0", "Landroid/content/ComponentName;", "binder", "Landroid/os/IBinder;", "onServiceDisconnected", "queryBoxDoorState", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "queryObjectInBoxStatus", "queryPowerAndDeviceState", "Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "queryState", "Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "queryVersion", "Lcom/ubtechinc/coreservice/headerpower/bean/VersionEntity;", "reBind", "removeHeaderSensorStatusListener", "listener", "removeObjectInBoxStatusListener", "setAdvertScreenSwitch", RobotConst.EMPTY_STR, "open", "save", "setBoxDoorState", "left_top_start", "left_top_open", "right_top_start", "right_top_open", "left_bottom_start", "left_bottom_open", "right_bottom_start", "right_bottom_open", "setDetectStatus", "left_top", RobotConst.EMPTY_STR, "right_top", "left_bottom", "right_bottom", "setHeaderIRLamp", "setHeaderLighting", "first_level", "second_level", "third_level", "fourth_level", "setHeaderOff", "second", "setHeaderReset", "setHeaderSensorStatusListener", "setHeaderTime", "timeStamp", RobotConst.EMPTY_STR, "setHeaderUVLamp", "setIRLampPower", "power", "setObjectCheckThresholdValue", "setObjectInBoxStatusListener", "setPowerAndDeviceState", "deviceId", "setRGBLampEffect", "mode", "r", "g", "b", "frequency", "times", FieldConst.PRIORITY, "expend", "setRGBLampPreset", "deviceType", "upgradeInfo", "filePath", RobotConst.EMPTY_STR, "upgradeMode", "upgradeInfoHttp", "fileUrl", "Companion", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerController implements ServiceConnection, IHeaderPowerControl {
    public static final int REQUEST_SUCCESS = 0;
    public static final String TAG = "HeaderPowerController";
    private Context context;
    private IHeaderPowerInterface headerPowerBinder;
    private boolean unBind;
    private final ArrayList<ObjectInBoxStatusListener> objectInBoxListenerList = new ArrayList<>();
    private final ArrayList<HeaderSensorStatusListener> headerSensorListenerList = new ArrayList<>();
    private final HeaderPowerController$objectInBoxStatusListener$1 objectInBoxStatusListener = new HeaderPowerController$objectInBoxStatusListener$1(this);
    private final HeaderPowerController$headerSensorStatusListener$1 headerSensorStatusListener = new HeaderPowerController$headerSensorStatusListener$1(this);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName p0, IBinder binder) throws RemoteException {
        IHeaderPowerInterface iHeaderPowerInterface;
        IHeaderPowerInterface iHeaderPowerInterface2;
        this.headerPowerBinder = IHeaderPowerInterface.Stub.asInterface(binder);
        LogUtils.d(TAG, "绑定成功！");
        ArrayList<ObjectInBoxStatusListener> arrayList = this.objectInBoxListenerList;
        if (arrayList != null && arrayList.size() > 0 && (iHeaderPowerInterface2 = this.headerPowerBinder) != null) {
            iHeaderPowerInterface2.setObjectInBoxStatusListener(this.objectInBoxStatusListener);
        }
        ArrayList<HeaderSensorStatusListener> arrayList2 = this.headerSensorListenerList;
        if (arrayList2 == null || arrayList2.size() <= 0 || (iHeaderPowerInterface = this.headerPowerBinder) == null) {
            return;
        }
        iHeaderPowerInterface.setHeaderSensorStatusListener(this.headerSensorStatusListener);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName p0) {
        this.headerPowerBinder = null;
        LogUtils.d(TAG, "断开连接！");
        reBind();
    }

    public final void bind(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtils.d(TAG, "开始绑定服务");
        this.context = context;
        Intent intent = new Intent();
        intent.setAction("com.ubtechinc.coreservice.headerpower.service");
        intent.setPackage("com.ubtechinc.coreservice");
        boolean binded = context.bindService(intent, this, 1);
        if (!binded) {
            reBind();
        }
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$reBind$1, reason: invalid class name */
    /* JADX INFO: compiled from: HeaderPowerController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$reBind$1", f = "HeaderPowerController.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HeaderPowerController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1 = this;
                    break;
                    break;
                case 1:
                    anonymousClass1 = this;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Context it = HeaderPowerController.this.context;
            if (it != null) {
                HeaderPowerController.this.bind(it);
            }
            return Unit.INSTANCE;
        }
    }

    private final void reBind() {
        if (this.unBind) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BoxObjectStatusEntity getObjectInBoxStatusEntity(Map<Object, Object> data) {
        BoxObjectStatusEntity entity = new BoxObjectStatusEntity();
        if (data != null) {
            Object obj = data.get(HeaderPowerConstant.INSTANCE.getVOLTAGE_LEFT_TOP());
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setVoltage_left_top(((Integer) obj).intValue());
            Object obj2 = data.get(HeaderPowerConstant.INSTANCE.getVOLTAGE_RIGHT_TOP());
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setVoltage_right_top(((Integer) obj2).intValue());
            Object obj3 = data.get(HeaderPowerConstant.INSTANCE.getVOLTAGE_LEFT_BOTTOM());
            if (obj3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setVoltage_left_bottom(((Integer) obj3).intValue());
            Object obj4 = data.get(HeaderPowerConstant.INSTANCE.getVOLTAGE_RIGHT_BOTTOM());
            if (obj4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setVoltage_right_bottom(((Integer) obj4).intValue());
            Object obj5 = data.get(HeaderPowerConstant.INSTANCE.getLEFT_TOP_OBJECT());
            if (obj5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setObject_left_top(((Integer) obj5).intValue() == 1);
            Object obj6 = data.get(HeaderPowerConstant.INSTANCE.getRIGHT_TOP_OBJECT());
            if (obj6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setObject_right_top(((Integer) obj6).intValue() == 1);
            Object obj7 = data.get(HeaderPowerConstant.INSTANCE.getLEFT_BOTTOM_OBJECT());
            if (obj7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            entity.setObject_left_bottom(((Integer) obj7).intValue() == 1);
            Object obj8 = data.get(HeaderPowerConstant.INSTANCE.getRIGHT_BOTTOM_OBJECT());
            if (obj8 != null) {
                entity.setObject_right_bottom(((Integer) obj8).intValue() == 1);
                Object obj9 = data.get(HeaderPowerConstant.INSTANCE.getFAULT_LEFT_TOP());
                if (obj9 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                entity.setFault_left_top(((Integer) obj9).intValue());
                Object obj10 = data.get(HeaderPowerConstant.INSTANCE.getFAULT_RIGHT_TOP());
                if (obj10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                entity.setFault_right_top(((Integer) obj10).intValue());
                Object obj11 = data.get(HeaderPowerConstant.INSTANCE.getFAULT_LEFT_BOTTOM());
                if (obj11 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                entity.setFault_left_bottom(((Integer) obj11).intValue());
                Object obj12 = data.get(HeaderPowerConstant.INSTANCE.getFAULT_RIGHT_BOTTOM());
                if (obj12 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                entity.setFault_right_bottom(((Integer) obj12).intValue());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        }
        return entity;
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderTime(final long timeStamp) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderTime$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                LogUtils.d(HeaderPowerController.TAG, "设置时间");
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderTime(timeStamp, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderTime$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderReset(final int second) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderReset$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderReset(second, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderReset$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderOff(final int second) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderOff$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderOff(second, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderOff$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setBoxDoorState(final boolean left_top_start, final boolean left_top_open, final boolean right_top_start, final boolean right_top_open, final boolean left_bottom_start, final boolean left_bottom_open, final boolean right_bottom_start, final boolean right_bottom_open) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setBoxDoorState$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setBoxDoorState(left_top_start, left_top_open, right_top_start, right_top_open, left_bottom_start, left_bottom_open, right_bottom_start, right_bottom_open, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setBoxDoorState$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<BoxDoorEntity, HeaderPowerThrowable> queryBoxDoorState() {
        return new AsyncTask<BoxDoorEntity, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryBoxDoorState$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.quryBoxDoorState(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryBoxDoorState$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, ? extends Object> data) {
                            boolean z;
                            boolean z2;
                            boolean z3;
                            BoxDoorEntity boxDoorEntity = new BoxDoorEntity();
                            if (data != null) {
                                boolean z4 = false;
                                Object obj = data.get(0);
                                if (obj == null) {
                                    obj = 0;
                                }
                                boxDoorEntity.setLeft_top_status(((Integer) obj).intValue());
                                Object obj2 = data.get(1);
                                if (obj2 == null) {
                                    obj2 = 0;
                                }
                                boxDoorEntity.setRight_top_status(((Integer) obj2).intValue());
                                Object obj3 = data.get(2);
                                if (obj3 == null) {
                                    obj3 = 0;
                                }
                                boxDoorEntity.setLeft_bottom_status(((Integer) obj3).intValue());
                                Object obj4 = data.get(3);
                                if (obj4 == null) {
                                    obj4 = 0;
                                }
                                boxDoorEntity.setRight_bottom_status(((Integer) obj4).intValue());
                                Object obj5 = data.get(4);
                                if (obj5 == null) {
                                    obj5 = 0;
                                }
                                boxDoorEntity.setLeft_top_fault(((Integer) obj5).intValue());
                                Object obj6 = data.get(5);
                                if (obj6 == null) {
                                    obj6 = 0;
                                }
                                boxDoorEntity.setRight_top_fault(((Integer) obj6).intValue());
                                Object obj7 = data.get(6);
                                if (obj7 == null) {
                                    obj7 = 0;
                                }
                                boxDoorEntity.setLeft_bottom_fault(((Integer) obj7).intValue());
                                Object obj8 = data.get(7);
                                if (obj8 == null) {
                                    obj8 = 0;
                                }
                                boxDoorEntity.setRight_bottom_fault(((Integer) obj8).intValue());
                                if (boxDoorEntity.getLeft_top_status() != 1) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                boxDoorEntity.setLeft_top_open(z);
                                if (boxDoorEntity.getRight_top_status() != 1) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                boxDoorEntity.setRight_top_open(z2);
                                if (boxDoorEntity.getLeft_bottom_status() != 1) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                boxDoorEntity.setLeft_bottom_open(z3);
                                if (boxDoorEntity.getRight_bottom_status() == 1) {
                                    z4 = true;
                                }
                                boxDoorEntity.setRight_bottom_open(z4);
                            }
                            resolve(boxDoorEntity);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setObjectCheckThresholdValue(final int left_top, final int right_top, final int left_bottom, final int right_bottom) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setObjectCheckThresholdValue$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setObjectCheckThresholdValue(left_top, right_top, left_bottom, right_bottom, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setObjectCheckThresholdValue$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            reject(new HeaderPowerThrowable(msg == null ? RobotConst.EMPTY_STR : msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<DevicesStateEntity, HeaderPowerThrowable> queryPowerAndDeviceState() {
        return new AsyncTask<DevicesStateEntity, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryPowerAndDeviceState$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.queryPowerAndDeviceState(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryPowerAndDeviceState$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, ? extends Object> data) {
                            DevicesStateEntity devicesStateEntity = new DevicesStateEntity();
                            if (data != null) {
                                Object obj = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_SYSTEM_POWER()));
                                if (obj != null) {
                                    devicesStateEntity.setSystem_power(((Boolean) obj).booleanValue());
                                    Object obj2 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_PK_PANEL_POWER()));
                                    if (obj2 != null) {
                                        devicesStateEntity.setPk_panel_power(((Boolean) obj2).booleanValue());
                                        Object obj3 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_LED_UV_LAMP_POWER()));
                                        if (obj3 != null) {
                                            devicesStateEntity.setLed_uv_lamp_power(((Boolean) obj3).booleanValue());
                                            Object obj4 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_IC_POWER()));
                                            if (obj4 != null) {
                                                devicesStateEntity.setMotor_and_drive_power(((Boolean) obj4).booleanValue());
                                                Object obj5 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_NFC_POWER()));
                                                if (obj5 != null) {
                                                    devicesStateEntity.setNfc_power(((Boolean) obj5).booleanValue());
                                                    Object obj6 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_LED1_POWER()));
                                                    if (obj6 != null) {
                                                        devicesStateEntity.setLed1_power(((Boolean) obj6).booleanValue());
                                                        Object obj7 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_LED2_POWER()));
                                                        if (obj7 != null) {
                                                            devicesStateEntity.setLed2_power(((Boolean) obj7).booleanValue());
                                                            Object obj8 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_LED3_POWER()));
                                                            if (obj8 != null) {
                                                                devicesStateEntity.setLed3_power(((Boolean) obj8).booleanValue());
                                                                Object obj9 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_LED4_POWER()));
                                                                if (obj9 != null) {
                                                                    devicesStateEntity.setLed4_power(((Boolean) obj9).booleanValue());
                                                                    Object obj10 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_UVLED1_POWER()));
                                                                    if (obj10 != null) {
                                                                        devicesStateEntity.setUv_lea1_power(((Boolean) obj10).booleanValue());
                                                                        Object obj11 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_UVLED2_POWER()));
                                                                        if (obj11 != null) {
                                                                            devicesStateEntity.setUv_led2_power(((Boolean) obj11).booleanValue());
                                                                            Object obj12 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_UVLED3_POWER()));
                                                                            if (obj12 != null) {
                                                                                devicesStateEntity.setUv_led3_power(((Boolean) obj12).booleanValue());
                                                                                Object obj13 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_UVLED4_POWER()));
                                                                                if (obj13 != null) {
                                                                                    devicesStateEntity.setUv_led4_power(((Boolean) obj13).booleanValue());
                                                                                    Object obj14 = data.get(Integer.valueOf(HeaderPowerConstant.INSTANCE.getID_HEADER_IR_POWER()));
                                                                                    if (obj14 != null) {
                                                                                        devicesStateEntity.setHead_ir_power(((Boolean) obj14).booleanValue());
                                                                                    } else {
                                                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                                    }
                                                                                } else {
                                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                                }
                                                                            } else {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                            }
                                                                        } else {
                                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                        }
                                                                    } else {
                                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                    }
                                                                } else {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                }
                                                            } else {
                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                            }
                                                        } else {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                        }
                                                    } else {
                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                    }
                                                } else {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                            } else {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                            }
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            }
                            resolve(devicesStateEntity);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setPowerAndDeviceState(final int deviceId, final boolean open) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setPowerAndDeviceState$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setPowerAndDeviceState(deviceId, open, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setPowerAndDeviceState$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setRGBLampPreset(final int deviceType, final int mode) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setRGBLampPreset$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setRGBLampPreset(deviceType, mode, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setRGBLampPreset$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setRGBLampEffect(final int deviceId, final int mode, final int r, final int g, final int b, final int frequency, final int times, final int priority, final int expend) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setRGBLampEffect$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setRGBLampEffect(deviceId, mode, r, g, b, frequency, times, priority, expend, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setRGBLampEffect$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderLighting(final boolean first_level, final boolean second_level, final boolean third_level, final boolean fourth_level) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderLighting$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderLighting(first_level, second_level, third_level, fourth_level, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderLighting$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderUVLamp(final boolean left_top_open, final boolean right_top_open, final boolean left_bottom_open, final boolean right_bottom_open) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderUVLamp$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderUVLamp(left_top_open, right_top_open, left_bottom_open, right_bottom_open, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderUVLamp$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setHeaderIRLamp(final boolean open) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderIRLamp$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setHeaderIRLamp(open, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setHeaderIRLamp$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setIRLampPower(final byte power) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setIRLampPower$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setIRLampPower(power, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setIRLampPower$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<StateEntity, HeaderPowerThrowable> queryState() {
        return new AsyncTask<StateEntity, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryState$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.queryState(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryState$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, ? extends Object> data) {
                            StateEntity stateEntity = new StateEntity();
                            if (data != null) {
                                Object obj = data.get(HeaderPowerConstant.INSTANCE.getBOX_DOOR_LEFT_TOP());
                                if (obj != null) {
                                    stateEntity.setLeft_top_door(((Boolean) obj).booleanValue());
                                    Object obj2 = data.get(HeaderPowerConstant.INSTANCE.getBOX_DOOR_RIGHT_TOP());
                                    if (obj2 != null) {
                                        stateEntity.setRight_top_door(((Boolean) obj2).booleanValue());
                                        Object obj3 = data.get(HeaderPowerConstant.INSTANCE.getBOX_DOOR_LEFT_BOTTOM());
                                        if (obj3 != null) {
                                            stateEntity.setLeft_bottom_door(((Boolean) obj3).booleanValue());
                                            Object obj4 = data.get(HeaderPowerConstant.INSTANCE.getBOX_DOOR_RIGHT_BOTTOM());
                                            if (obj4 != null) {
                                                stateEntity.setRight_bottom_door(((Boolean) obj4).booleanValue());
                                                Object obj5 = data.get(HeaderPowerConstant.INSTANCE.getOBJECT_LEFT_TOP());
                                                if (obj5 != null) {
                                                    stateEntity.setLeft_top_object(((Boolean) obj5).booleanValue());
                                                    Object obj6 = data.get(HeaderPowerConstant.INSTANCE.getOBJECT_RIGHT_TOP());
                                                    if (obj6 != null) {
                                                        stateEntity.setRight_top_object(((Boolean) obj6).booleanValue());
                                                        Object obj7 = data.get(HeaderPowerConstant.INSTANCE.getOBJECT_LEFT_BOTTOM());
                                                        if (obj7 != null) {
                                                            stateEntity.setLeft_bottom_object(((Boolean) obj7).booleanValue());
                                                            Object obj8 = data.get(HeaderPowerConstant.INSTANCE.getOBJECT_RIGHT_BOTTOM());
                                                            if (obj8 != null) {
                                                                stateEntity.setRight_bottom_object(((Boolean) obj8).booleanValue());
                                                                Object obj9 = data.get(HeaderPowerConstant.INSTANCE.getWATER_BOX());
                                                                if (obj9 == null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                }
                                                                stateEntity.setWater_box(((Boolean) obj9).booleanValue());
                                                                Object obj10 = data.get(HeaderPowerConstant.INSTANCE.getFOG_BOX_1());
                                                                if (obj10 == null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                }
                                                                stateEntity.setFog_box_1(((Boolean) obj10).booleanValue());
                                                                Object obj11 = data.get(HeaderPowerConstant.INSTANCE.getFOG_BOX_2());
                                                                if (obj11 == null) {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                }
                                                                stateEntity.setFog_box_2(((Boolean) obj11).booleanValue());
                                                            } else {
                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                            }
                                                        } else {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                        }
                                                    } else {
                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                    }
                                                } else {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                }
                                            } else {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                            }
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            }
                            resolve(stateEntity);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<BoxObjectStatusEntity, HeaderPowerThrowable> queryObjectInBoxStatus() {
        return new AsyncTask<BoxObjectStatusEntity, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryObjectInBoxStatus$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    final HeaderPowerController headerPowerController = this.this$0;
                    iHeaderPowerInterface.queryObjectInBoxStatus(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryObjectInBoxStatus$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, Object> data) {
                            BoxObjectStatusEntity entity = headerPowerController.getObjectInBoxStatusEntity(data);
                            resolve(entity);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<VersionEntity, HeaderPowerThrowable> queryVersion() {
        return new AsyncTask<VersionEntity, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryVersion$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.queryVersion(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$queryVersion$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, ? extends Object> data) {
                            VersionEntity versionEntity = new VersionEntity();
                            if (data != null) {
                                Object obj = data.get(HeaderPowerConstant.INSTANCE.getHARDWARE_VERSION_NAME());
                                if (obj != null) {
                                    versionEntity.setHardwear_version((String) obj);
                                    Object obj2 = data.get(HeaderPowerConstant.INSTANCE.getBOOT_VERSION_NAME());
                                    if (obj2 != null) {
                                        versionEntity.setBoot_version((String) obj2);
                                        Object obj3 = data.get(HeaderPowerConstant.INSTANCE.getAPP_VERSION_NAME());
                                        if (obj3 != null) {
                                            versionEntity.setApp_version((String) obj3);
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                            resolve(versionEntity);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> upgradeInfo(final String filePath, final int upgradeMode) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$upgradeInfo$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.upgradeInfo(filePath, upgradeMode, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$upgradeInfo$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> upgradeInfoHttp(final String filePath, final String fileUrl, final int upgradeMode) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$upgradeInfoHttp$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.upgradeInfoHttp(filePath, fileUrl, upgradeMode, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$upgradeInfoHttp$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void setObjectInBoxStatusListener(ObjectInBoxStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.objectInBoxListenerList) {
            if (!this.objectInBoxListenerList.contains(listener)) {
                this.objectInBoxListenerList.add(listener);
            }
            IHeaderPowerInterface iHeaderPowerInterface = this.headerPowerBinder;
            if (iHeaderPowerInterface != null) {
                iHeaderPowerInterface.setObjectInBoxStatusListener(this.objectInBoxStatusListener);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void setHeaderSensorStatusListener(HeaderSensorStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.headerSensorListenerList) {
            if (!this.headerSensorListenerList.contains(listener)) {
                this.headerSensorListenerList.add(listener);
            }
            IHeaderPowerInterface iHeaderPowerInterface = this.headerPowerBinder;
            if (iHeaderPowerInterface != null) {
                iHeaderPowerInterface.setHeaderSensorStatusListener(this.headerSensorStatusListener);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void removeObjectInBoxStatusListener(ObjectInBoxStatusListener listener) {
        IHeaderPowerInterface iHeaderPowerInterface;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.objectInBoxListenerList) {
            if (this.objectInBoxListenerList.contains(listener)) {
                Iterator<ObjectInBoxStatusListener> it = this.objectInBoxListenerList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "objectInBoxListenerList.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.areEqual(listener, it.next())) {
                        this.objectInBoxListenerList.remove(listener);
                        break;
                    }
                }
            }
            ArrayList<ObjectInBoxStatusListener> arrayList = this.objectInBoxListenerList;
            if ((arrayList == null || arrayList.isEmpty()) && (iHeaderPowerInterface = this.headerPowerBinder) != null) {
                iHeaderPowerInterface.removeObjectInBoxStatusListener(this.objectInBoxStatusListener);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void removeHeaderSensorStatusListener(HeaderSensorStatusListener listener) {
        IHeaderPowerInterface iHeaderPowerInterface;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.headerSensorListenerList) {
            if (this.headerSensorListenerList.contains(listener)) {
                Iterator<HeaderSensorStatusListener> it = this.headerSensorListenerList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "headerSensorListenerList.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.areEqual(listener, it.next())) {
                        this.headerSensorListenerList.remove(listener);
                        break;
                    }
                }
            }
            ArrayList<HeaderSensorStatusListener> arrayList = this.headerSensorListenerList;
            if ((arrayList == null || arrayList.isEmpty()) && (iHeaderPowerInterface = this.headerPowerBinder) != null) {
                iHeaderPowerInterface.removeHeaderSensorStatusListener(this.headerSensorStatusListener);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public void onDestroy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IHeaderPowerInterface iHeaderPowerInterface = this.headerPowerBinder;
        if (iHeaderPowerInterface != null) {
            iHeaderPowerInterface.removeObjectInBoxStatusListener(this.objectInBoxStatusListener);
        }
        IHeaderPowerInterface iHeaderPowerInterface2 = this.headerPowerBinder;
        if (iHeaderPowerInterface2 != null) {
            iHeaderPowerInterface2.removeHeaderSensorStatusListener(this.headerSensorStatusListener);
        }
        this.unBind = true;
        context.unbindService(this);
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setDetectStatus(final byte left_top, final byte right_top, final byte left_bottom, final byte right_bottom) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setDetectStatus$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setDetectStatus(left_top, right_top, left_bottom, right_bottom, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setDetectStatus$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Integer, HeaderPowerThrowable> setAdvertScreenSwitch(final boolean open, final boolean save) {
        return new AsyncTask<Integer, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setAdvertScreenSwitch$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.setAdvertScreenStatus(open, save, new ISendCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$setAdvertScreenSwitch$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandSuc() {
                            resolve(0);
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.ISendCommandListener
                        public void onCommandFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }

    @Override // com.ubtechinc.coreservice.headerpowersdk.IHeaderPowerControl
    public AsyncTask<Boolean, HeaderPowerThrowable> getAdvertScreenSwitch() {
        return new AsyncTask<Boolean, HeaderPowerThrowable>() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$getAdvertScreenSwitch$asyncTask$1
            @Override // com.ubtrobot.async.AsyncTask
            protected void onStart() throws RemoteException {
                IHeaderPowerInterface iHeaderPowerInterface = this.this$0.headerPowerBinder;
                if (iHeaderPowerInterface != null) {
                    iHeaderPowerInterface.queryAdvertScreenStatus(new IQueryCommandListener.Stub() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$getAdvertScreenSwitch$asyncTask$1$onStart$1
                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQuerySuc(Map<Object, ? extends Object> data) {
                            boolean open = false;
                            if (data != null) {
                                Object obj = data.get(HeaderPowerConstant.INSTANCE.getKEY_DEVICE_SWITCH_STATUS());
                                if (obj == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                open = Intrinsics.areEqual((String) obj, "1");
                            }
                            resolve(Boolean.valueOf(open));
                        }

                        @Override // com.ubtechinc.coreservice.headerpower.IQueryCommandListener
                        public void onQueryFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            reject(new HeaderPowerThrowable(msg));
                        }
                    });
                }
            }
        };
    }
}
