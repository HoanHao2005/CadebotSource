package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface;
import com.ubtechinc.coreservice.robotcontrol.IRobotMsgListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.MsgUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$lifeObserver$2;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$remoteListener$2;
import com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$robotControlServiceConnection$2;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RemoteServiceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 e2\u00020\u0001:\u0001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J!\u0010I\u001a\u00020J2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020M0L2\u0006\u0010N\u001a\u00020O¢\u0006\u0002\u0010PJ\u0016\u0010I\u001a\u00020J2\u0006\u0010Q\u001a\u00020M2\u0006\u0010N\u001a\u00020OJ\u001e\u0010R\u001a\u00020J2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010OJ\u0006\u0010S\u001a\u00020JJ$\u0010T\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010U\u001a\u0004\u0018\u00010%2\b\u0010:\u001a\u0004\u0018\u00010;J\u0006\u0010V\u001a\u00020JJ\u0006\u0010W\u001a\u00020JJ\u0006\u0010X\u001a\u00020\u0011J\u0006\u0010Y\u001a\u00020\u0011J\u000e\u0010Z\u001a\u00020J2\u0006\u0010N\u001a\u00020OJ\u0006\u0010[\u001a\u00020JJ]\u0010\\\u001a\u00020J2\u0006\u0010Q\u001a\u00020M2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010O2\u0010\b\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010L2\b\b\u0002\u0010`\u001a\u00020a2\b\b\u0002\u0010b\u001a\u00020A¢\u0006\u0002\u0010cJF\u0010\\\u001a\u00020J2\u0006\u0010Q\u001a\u00020M2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010O2\b\b\u0002\u0010`\u001a\u00020a2\b\b\u0002\u0010b\u001a\u00020AJ\u0012\u0010d\u001a\u00020J2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010*\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b,\u0010-R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u00105\u001a\u0002068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\n\u001a\u0004\b7\u00108R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010\u0015¨\u0006f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper;", RobotConst.EMPTY_STR, "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bindLock", "Ljava/lang/Object;", "getBindLock", "()Ljava/lang/Object;", "bindLock$delegate", "Lkotlin/Lazy;", "bindRetryRunnable", "Ljava/lang/Runnable;", "getBindRetryRunnable", "()Ljava/lang/Runnable;", "bindRetryRunnable$delegate", "binded", RobotConst.EMPTY_STR, "getBinded", "()Z", "setBinded", "(Z)V", "binding", "getBinding", "setBinding", "getContext", "()Landroid/content/Context;", "lifeObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "getLifeObserver", "()Landroidx/lifecycle/LifecycleEventObserver;", "lifeObserver$delegate", "listeners", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerMap;", "getListeners", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerMap;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "getOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "remoteListener", "Lcom/ubtechinc/coreservice/robotcontrol/IRobotMsgListener$Stub;", "getRemoteListener", "()Lcom/ubtechinc/coreservice/robotcontrol/IRobotMsgListener$Stub;", "remoteListener$delegate", "robotControlService", "Lcom/ubtechinc/coreservice/robotcontrol/IRobotControlInterface;", "getRobotControlService", "()Lcom/ubtechinc/coreservice/robotcontrol/IRobotControlInterface;", "setRobotControlService", "(Lcom/ubtechinc/coreservice/robotcontrol/IRobotControlInterface;)V", "robotControlServiceConnection", "Landroid/content/ServiceConnection;", "getRobotControlServiceConnection", "()Landroid/content/ServiceConnection;", "robotControlServiceConnection$delegate", "serviceListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotServiceStateListener;", "getServiceListener", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotServiceStateListener;", "setServiceListener", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotServiceStateListener;)V", "startBindTime", RobotConst.EMPTY_STR, "getStartBindTime", "()J", "setStartBindTime", "(J)V", "stoped", "getStoped", "setStoped", "addListener", RobotConst.EMPTY_STR, "titles", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "([Ljava/lang/String;Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;)V", FieldConst.TITLE, "addListenerInner", "autoListenerAfterConnected", "bindService", "lifecycleOwner", "clearListener", "initRemoteListener", "isBindedAndAutoBind", "isBindedService", "removeListener", "retryAutoConnect", "sendMsg", FieldConst.SESSION_ID, "msg", "listenTitles", FieldConst.PRIORITY, RobotConst.EMPTY_STR, FieldConst.WAIT_TIME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;[Ljava/lang/String;IJ)V", "unBindService", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RemoteServiceWrapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "RemoteServiceWrapper";

    /* JADX INFO: renamed from: bindLock$delegate, reason: from kotlin metadata */
    private final Lazy bindLock;

    /* JADX INFO: renamed from: bindRetryRunnable$delegate, reason: from kotlin metadata */
    private final Lazy bindRetryRunnable;
    private volatile boolean binded;
    private volatile boolean binding;
    private final Context context;

    /* JADX INFO: renamed from: lifeObserver$delegate, reason: from kotlin metadata */
    private final Lazy lifeObserver;
    private final RobotListenerMap listeners;
    private LifecycleOwner owner;

    /* JADX INFO: renamed from: remoteListener$delegate, reason: from kotlin metadata */
    private final Lazy remoteListener;
    private IRobotControlInterface robotControlService;

    /* JADX INFO: renamed from: robotControlServiceConnection$delegate, reason: from kotlin metadata */
    private final Lazy robotControlServiceConnection;
    private RobotServiceStateListener serviceListener;
    private long startBindTime;
    private volatile boolean stoped;

    public RemoteServiceWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.bindLock = LazyKt.lazy(new Function0<Object>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$bindLock$2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new Object();
            }
        });
        this.bindRetryRunnable = LazyKt.lazy(new RemoteServiceWrapper$bindRetryRunnable$2(this));
        this.remoteListener = LazyKt.lazy(new Function0<RemoteServiceWrapper$remoteListener$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$remoteListener$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$remoteListener$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final RemoteServiceWrapper remoteServiceWrapper = this.this$0;
                return new IRobotMsgListener.Stub() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$remoteListener$2.1
                    @Override // com.ubtechinc.coreservice.robotcontrol.IRobotMsgListener
                    public void onReceiveRobotMsg(Bundle data) {
                        if (LogConfig.enableTcpAll()) {
                            LogUtils.d("RemoteServiceWrapper onReceiveRobotMsg data: " + data);
                        }
                        if (data != null) {
                            data.setClassLoader(IRoboMsg.class.getClassLoader());
                        }
                        if (data != null) {
                            RemoteServiceWrapper remoteServiceWrapper2 = remoteServiceWrapper;
                            int statusCode = data.getInt("statusCode");
                            String title = data.getString(FieldConst.TITLE);
                            if (!TextUtils.isEmpty(title)) {
                                int responseCode = data.getInt("responseCode");
                                String sessionId = data.getString(FieldConst.SESSION_ID);
                                String errMsg = data.getString("errMsg");
                                String message = data.getString("message");
                                if (LogConfig.enableTcpAll()) {
                                    LogUtils.d("RemoteServiceWrapper onReceiveRobotMsg message: " + message + " statusCode： " + statusCode + ", title: " + title + ", responseCode: " + responseCode + ", sessionId: " + sessionId + ", errMsg: " + errMsg);
                                }
                                RobotListenerMap listeners = remoteServiceWrapper2.getListeners();
                                Intrinsics.checkNotNull(title);
                                RobotListenerMap.notify$default(listeners, statusCode, title, responseCode, sessionId, errMsg, message, null, 64, null);
                            }
                        }
                    }
                };
            }
        });
        this.listeners = new RobotListenerMap();
        this.lifeObserver = LazyKt.lazy(new Function0<RemoteServiceWrapper$lifeObserver$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$lifeObserver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$lifeObserver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final RemoteServiceWrapper remoteServiceWrapper = this.this$0;
                return new LifecycleEventObserver() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$lifeObserver$2.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        LifecycleOwner owner = remoteServiceWrapper.getOwner();
                        if (owner != 0) {
                            RemoteServiceWrapper remoteServiceWrapper2 = remoteServiceWrapper;
                            Lifecycle.State currentState = owner.getLifecycle().getCurrentState();
                            Intrinsics.checkNotNullExpressionValue(currentState, "it.lifecycle.currentState");
                            if (LogConfig.enableTcpAll()) {
                                LogUtils.d("RemoteServiceWrapper onStateChanged currentState: " + currentState);
                            }
                            if (currentState == Lifecycle.State.DESTROYED) {
                                remoteServiceWrapper2.unBindService((Activity) owner);
                                return;
                            }
                            Lifecycle.State prevState = null;
                            while (prevState != currentState) {
                                prevState = currentState;
                                Lifecycle.State currentState2 = owner.getLifecycle().getCurrentState();
                                Intrinsics.checkNotNullExpressionValue(currentState2, "it.lifecycle.currentState");
                                currentState = currentState2;
                            }
                        }
                    }
                };
            }
        });
        this.robotControlServiceConnection = LazyKt.lazy(new Function0<RemoteServiceWrapper$robotControlServiceConnection$2.AnonymousClass1>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$robotControlServiceConnection$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$robotControlServiceConnection$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final RemoteServiceWrapper remoteServiceWrapper = this.this$0;
                return new ServiceConnection() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$robotControlServiceConnection$2.1
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName name, IBinder service) {
                        if (service != null) {
                            try {
                                RemoteServiceWrapper remoteServiceWrapper2 = remoteServiceWrapper;
                                remoteServiceWrapper2.setRobotControlService(IRobotControlInterface.Stub.asInterface(service));
                                synchronized (remoteServiceWrapper2.getBindLock()) {
                                    remoteServiceWrapper2.setBinded(true);
                                    remoteServiceWrapper2.setBinding(false);
                                    remoteServiceWrapper2.setStoped(false);
                                    Unit unit = Unit.INSTANCE;
                                }
                                ThreadUtils.INSTANCE.removeRunnable(remoteServiceWrapper2.getBindRetryRunnable());
                                RobotServiceStateListener serviceListener = remoteServiceWrapper2.getServiceListener();
                                if (serviceListener != null) {
                                    serviceListener.onConnected();
                                }
                                remoteServiceWrapper2.autoListenerAfterConnected();
                                LogUtils.d("RemoteServiceWrapper onServiceConnected ");
                            } catch (Throwable e) {
                                LogUtils.d("RemoteServiceWrapper onServiceConnected e: " + e.getMessage());
                                e.printStackTrace();
                            }
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName name) {
                        LogUtils.d("RemoteServiceWrapper onServiceDisconnected ");
                        remoteServiceWrapper.setRobotControlService(null);
                        Object bindLock = remoteServiceWrapper.getBindLock();
                        RemoteServiceWrapper remoteServiceWrapper2 = remoteServiceWrapper;
                        synchronized (bindLock) {
                            remoteServiceWrapper2.setBinded(false);
                            remoteServiceWrapper2.setBinding(false);
                            Unit unit = Unit.INSTANCE;
                        }
                        RobotServiceStateListener serviceListener = remoteServiceWrapper.getServiceListener();
                        if (serviceListener != null) {
                            serviceListener.onDisconnected();
                        }
                        remoteServiceWrapper.getListeners().onServiceDisconnectd();
                        remoteServiceWrapper.retryAutoConnect();
                    }
                };
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getBinded() {
        return this.binded;
    }

    public final void setBinded(boolean z) {
        this.binded = z;
    }

    public final boolean getBinding() {
        return this.binding;
    }

    public final void setBinding(boolean z) {
        this.binding = z;
    }

    public final Object getBindLock() {
        return this.bindLock.getValue();
    }

    public final long getStartBindTime() {
        return this.startBindTime;
    }

    public final void setStartBindTime(long j) {
        this.startBindTime = j;
    }

    public final IRobotControlInterface getRobotControlService() {
        return this.robotControlService;
    }

    public final void setRobotControlService(IRobotControlInterface iRobotControlInterface) {
        this.robotControlService = iRobotControlInterface;
    }

    public final LifecycleOwner getOwner() {
        return this.owner;
    }

    public final void setOwner(LifecycleOwner lifecycleOwner) {
        this.owner = lifecycleOwner;
    }

    public final RobotServiceStateListener getServiceListener() {
        return this.serviceListener;
    }

    public final void setServiceListener(RobotServiceStateListener robotServiceStateListener) {
        this.serviceListener = robotServiceStateListener;
    }

    public final boolean getStoped() {
        return this.stoped;
    }

    public final void setStoped(boolean z) {
        this.stoped = z;
    }

    public final Runnable getBindRetryRunnable() {
        return (Runnable) this.bindRetryRunnable.getValue();
    }

    public final IRobotMsgListener.Stub getRemoteListener() {
        return (IRobotMsgListener.Stub) this.remoteListener.getValue();
    }

    public final RobotListenerMap getListeners() {
        return this.listeners;
    }

    public final LifecycleEventObserver getLifeObserver() {
        return (LifecycleEventObserver) this.lifeObserver.getValue();
    }

    public final ServiceConnection getRobotControlServiceConnection() {
        return (ServiceConnection) this.robotControlServiceConnection.getValue();
    }

    public final void initRemoteListener() {
        getRemoteListener();
    }

    public static /* synthetic */ boolean bindService$default(RemoteServiceWrapper remoteServiceWrapper, Context context, LifecycleOwner lifecycleOwner, RobotServiceStateListener robotServiceStateListener, int i, Object obj) {
        if ((i & 2) != 0) {
            lifecycleOwner = null;
        }
        return remoteServiceWrapper.bindService(context, lifecycleOwner, robotServiceStateListener);
    }

    public final boolean bindService(Context context, LifecycleOwner lifecycleOwner, RobotServiceStateListener serviceListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        ThreadUtils.INSTANCE.removeRunnable(getBindRetryRunnable());
        synchronized (getBindLock()) {
            if (this.binded) {
                LogUtils.d("RemoteServiceWrapper bindService is binded");
                return true;
            }
            long currTime = System.currentTimeMillis();
            if (this.binding) {
                LogUtils.d("RemoteServiceWrapper bindService is binding");
                long j = this.startBindTime;
                if (j > 0 && currTime - j >= 15000) {
                    LogUtils.d("RemoteServiceWrapper bindService is binding bind >= 15000ms and force rebind");
                } else {
                    LogUtils.d("RemoteServiceWrapper bindService is binding bind < 15000ms and retryAutoConnect");
                    retryAutoConnect();
                    return false;
                }
            }
            this.binding = true;
            this.stoped = false;
            this.startBindTime = currTime;
            Intrinsics.areEqual(this.owner, lifecycleOwner);
            this.serviceListener = serviceListener;
            Intent intent = new Intent("com.ubtechinc.coreservice.robotcontrol.service");
            intent.setClassName("com.ubtechinc.coreservice", "com.ubtechinc.coreservice.robotcontrol.service.RobotControlService");
            boolean res = this.binded;
            if (!this.binded) {
                try {
                    res = this.context.bindService(intent, getRobotControlServiceConnection(), 1);
                    LogUtils.d("RemoteServiceWrapper request bind tcp service " + res);
                } catch (Throwable e) {
                    LogUtils.d("RemoteServiceWrapper bindService e: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            if (LogConfig.enableTcpAll()) {
                LogUtils.d("RemoteServiceWrapper bindService res: " + res);
            }
            if (res) {
                retryAutoConnect();
            } else {
                retryAutoConnect();
            }
            Unit unit = Unit.INSTANCE;
            return res;
        }
    }

    public static /* synthetic */ void unBindService$default(RemoteServiceWrapper remoteServiceWrapper, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        remoteServiceWrapper.unBindService(context);
    }

    public final void unBindService(Context context) {
        Context tContext = this.context;
        LogUtils.d("RemoteServiceWrapper request unBindService binded: " + this.binded);
        synchronized (getBindLock()) {
            if (this.binded) {
                try {
                    IRobotControlInterface iRobotControlInterface = this.robotControlService;
                    if (iRobotControlInterface != null) {
                        iRobotControlInterface.removeListener(null, null);
                    }
                } catch (RemoteException e) {
                } catch (Throwable th) {
                }
                try {
                    tContext.unbindService(getRobotControlServiceConnection());
                } catch (Throwable e2) {
                    e2.printStackTrace();
                }
                LogUtils.d("RemoteServiceWrapper request unBindService called unbinder interface");
                Unit unit = Unit.INSTANCE;
            } else {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.robotControlService = null;
        this.owner = null;
        synchronized (getBindLock()) {
            this.stoped = true;
            this.binded = false;
            this.binding = false;
            Unit unit3 = Unit.INSTANCE;
        }
    }

    public final void retryAutoConnect() {
        if (LogConfig.enableTcpAll()) {
            LogUtils.d("RemoteServiceWrapper retryAutoConnect");
        }
        synchronized (getBindLock()) {
            if (this.stoped) {
                if (LogConfig.enableTcpAll()) {
                    LogUtils.d("RemoteServiceWrapper retryAutoConnect is stoped");
                }
            } else {
                Unit unit = Unit.INSTANCE;
                ThreadUtils.INSTANCE.removeRunnable(getBindRetryRunnable());
                ThreadUtils.INSTANCE.runInMainDelay(getBindRetryRunnable(), 5000L);
            }
        }
    }

    public final boolean isBindedAndAutoBind() {
        boolean z;
        synchronized (getBindLock()) {
            z = this.binded;
        }
        return z;
    }

    public final void sendMsg(String title, String sessionId, Object msg, RobotMsgListener listener, int priority, long waitTime) {
        Intrinsics.checkNotNullParameter(title, "title");
        String responseTitle = "response_" + StringsKt.replace$default(title, "request_", RobotConst.EMPTY_STR, false, 4, (Object) null);
        if (!isBindedAndAutoBind()) {
            LogUtils.d("RemoteServiceWrapper sendMsg isBindedAndAutoBind");
            this.listeners.notifyFail(5, responseTitle, sessionId, "un connect service", listener);
            return;
        }
        Bundle data = new Bundle();
        data.putString(FieldConst.TITLE, title);
        data.putString(FieldConst.SESSION_ID, sessionId);
        MsgUtils.INSTANCE.appendContent(data, msg);
        data.putInt(FieldConst.PRIORITY, priority);
        data.putLong(FieldConst.WAIT_TIME, waitTime);
        LogUtils.d("RemoteServiceWrapper sendMsg res: " + data);
        try {
            IRobotControlInterface iRobotControlInterface = this.robotControlService;
            if (iRobotControlInterface != null) {
                iRobotControlInterface.sendMsg(data, getRemoteListener());
            }
        } catch (DeadObjectException e) {
            e.printStackTrace();
            LogUtils.d("RemoteServiceWrapper sendMsg DeadObjectException: " + e.getMessage());
            unBindService$default(this, null, 1, null);
            synchronized (getBindLock()) {
                this.stoped = false;
                Unit unit = Unit.INSTANCE;
                LogUtils.d("RemoteServiceWrapper sendMsg after DeadObjectException do request bindService");
                bindService(this.context, null, null);
            }
        } catch (Throwable e2) {
            LogUtils.d("RemoteServiceWrapper sendMsg Throwable: " + e2.getMessage());
            e2.printStackTrace();
        }
        addListenerInner(responseTitle, listener);
    }

    public final void sendMsg(String title, String sessionId, Object msg, RobotMsgListener listener, String[] listenTitles, int priority, long waitTime) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (!isBindedAndAutoBind()) {
            LogUtils.d("RemoteServiceWrapper sendMsg isBindedAndAutoBind");
            if (listenTitles != null) {
                if (!(listenTitles.length == 0)) {
                    Iterator it = ArrayIteratorKt.iterator(listenTitles);
                    while (it.hasNext()) {
                        String item = (String) it.next();
                        this.listeners.notifyFail(5, item, sessionId, "un connect service", listener);
                    }
                    return;
                }
            }
            String responseTitle = "response_" + StringsKt.replace$default(title, "request_", RobotConst.EMPTY_STR, false, 4, (Object) null);
            this.listeners.notifyFail(5, responseTitle, sessionId, "un connect service", listener);
            return;
        }
        Bundle data = new Bundle();
        data.putString(FieldConst.TITLE, title);
        data.putString(FieldConst.SESSION_ID, sessionId);
        MsgUtils.INSTANCE.appendContent(data, msg);
        data.putInt(FieldConst.PRIORITY, priority);
        data.putLong(FieldConst.WAIT_TIME, waitTime);
        if (LogConfig.enableTcpAll()) {
            LogUtils.d("RemoteServiceWrapper sendMsg res: " + data);
        }
        try {
            IRobotControlInterface iRobotControlInterface = this.robotControlService;
            if (iRobotControlInterface != null) {
                iRobotControlInterface.sendMsg(data, getRemoteListener());
            }
        } catch (DeadObjectException e) {
            e.printStackTrace();
            LogUtils.d("RemoteServiceWrapper sendMsg DeadObjectException: " + e.getMessage());
            unBindService$default(this, null, 1, null);
            synchronized (getBindLock()) {
                this.stoped = false;
                Unit unit = Unit.INSTANCE;
                LogUtils.d("RemoteServiceWrapper sendMsg after DeadObjectException do request bindService");
                bindService(this.context, null, null);
            }
        } catch (Throwable e2) {
            LogUtils.d("RemoteServiceWrapper sendMsg Throwable: " + e2.getMessage());
            e2.printStackTrace();
        }
        if (listenTitles != null) {
            if (!(listenTitles.length == 0)) {
                Iterator it2 = ArrayIteratorKt.iterator(listenTitles);
                while (it2.hasNext()) {
                    String item2 = (String) it2.next();
                    addListenerInner(item2, listener);
                }
                return;
            }
        }
        String responseTitle2 = "response_" + StringsKt.replace$default(title, "request_", RobotConst.EMPTY_STR, false, 4, (Object) null);
        addListenerInner(responseTitle2, listener);
    }

    public final boolean isBindedService() {
        return this.binded;
    }

    public final void autoListenerAfterConnected() {
        for (String title : this.listeners.getMap().keySet()) {
            try {
                IRobotControlInterface iRobotControlInterface = this.robotControlService;
                if (iRobotControlInterface != null) {
                    iRobotControlInterface.addListener(title, getRemoteListener());
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    public final void addListener(String title, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LogConfig.enableTcpRw()) {
            LogUtils.d("RemoteServiceWrapper addListener title: " + title + ", listener: " + listener);
        }
        try {
            IRobotControlInterface iRobotControlInterface = this.robotControlService;
            if (iRobotControlInterface != null) {
                iRobotControlInterface.addListener(title, getRemoteListener());
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        if (LogConfig.enableTcpRw()) {
            LogUtils.d("RemoteServiceWrapper addListener 1111 title: " + title + ", listener: " + listener);
        }
        addListenerInner(title, listener);
    }

    public final void addListener(String[] titles, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (String item : titles) {
            try {
                IRobotControlInterface iRobotControlInterface = this.robotControlService;
                if (iRobotControlInterface != null) {
                    iRobotControlInterface.addListener(item, getRemoteListener());
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
            addListenerInner(item, listener);
        }
    }

    public final void removeListener(RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public static /* synthetic */ void addListenerInner$default(RemoteServiceWrapper remoteServiceWrapper, String str, RobotMsgListener robotMsgListener, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            robotMsgListener = null;
        }
        remoteServiceWrapper.addListenerInner(str, robotMsgListener);
    }

    public final void addListenerInner(String title, RobotMsgListener listener) {
        if (LogConfig.enableTcpRw()) {
            LogUtils.d("RemoteServiceWrapper addListenerInner title: " + title + ", listener: " + listener);
        }
        if (listener == null || title == null) {
            return;
        }
        if (LogConfig.enableTcpRw()) {
            LogUtils.d("RemoteServiceWrapper addListenerInner 2222 title: " + title + ", listener: " + listener);
        }
        this.listeners.add(title, listener);
    }

    public final void clearListener() {
        this.listeners.clearListener();
    }

    /* JADX INFO: compiled from: RemoteServiceWrapper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "newInstance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RemoteServiceWrapper;", "context", "Landroid/content/Context;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RemoteServiceWrapper newInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new RemoteServiceWrapper(context);
        }
    }
}
