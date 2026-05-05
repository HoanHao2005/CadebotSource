package com.ubtechinc.delivery.common.service;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.provider.Settings;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.delivery.common.service.BindServiceWrapper$lifeObserver$2;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindServiceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J,\u00107\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u00108\u001a\u0004\u0018\u00010#2\b\u0010.\u001a\u0004\u0018\u00010/J\u0006\u00109\u001a\u00020:J\u0012\u0010;\u001a\u00020:2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0006\"\u0004\b6\u0010\b¨\u0006="}, d2 = {"Lcom/ubtechinc/delivery/common/service/BindServiceWrapper;", RobotConst.EMPTY_STR, "()V", "binded", RobotConst.EMPTY_STR, "getBinded", "()Z", "setBinded", "(Z)V", "connector", "Landroid/content/ServiceConnection;", "getConnector", "()Landroid/content/ServiceConnection;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "intent", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "setIntent", "(Landroid/content/Intent;)V", "lifeObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "getLifeObserver", "()Landroidx/lifecycle/LifecycleEventObserver;", "lifeObserver$delegate", "Lkotlin/Lazy;", "observedLifecycle", "getObservedLifecycle", "setObservedLifecycle", "owner", "Landroidx/lifecycle/LifecycleOwner;", "getOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "removeService", "Landroid/os/IBinder;", "getRemoveService", "()Landroid/os/IBinder;", "setRemoveService", "(Landroid/os/IBinder;)V", "serviceListener", "Lcom/ubtechinc/delivery/common/service/IBindServiceListener;", "getServiceListener", "()Lcom/ubtechinc/delivery/common/service/IBindServiceListener;", "setServiceListener", "(Lcom/ubtechinc/delivery/common/service/IBindServiceListener;)V", "stoped", "getStoped", "setStoped", "bindService", "lifecycleOwner", "retryAutoConnect", RobotConst.EMPTY_STR, "unBindService", "Companion", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BindServiceWrapper {
    public static final String TAG = "BindServiceWrapper";
    private boolean binded;
    private Context context;
    private Intent intent;
    private boolean observedLifecycle;
    private LifecycleOwner owner;
    private IBinder removeService;
    private IBindServiceListener serviceListener;
    private boolean stoped;
    private final ServiceConnection connector = new ServiceConnection() { // from class: com.ubtechinc.delivery.common.service.BindServiceWrapper$connector$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            LogUtils.d(BindServiceWrapper.TAG, "onServiceConnected");
            this.this$0.setRemoveService(service);
            try {
                IBindServiceListener serviceListener = this.this$0.getServiceListener();
                if (serviceListener != null) {
                    serviceListener.onServiceConnected(service);
                }
                this.this$0.setBinded(true);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            LogUtils.d(BindServiceWrapper.TAG, "onServiceDisconnected");
            this.this$0.setRemoveService(null);
            try {
                IBindServiceListener serviceListener = this.this$0.getServiceListener();
                if (serviceListener != null) {
                    serviceListener.onServiceDisConnected();
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
            this.this$0.setBinded(false);
            this.this$0.retryAutoConnect();
        }
    };

    /* JADX INFO: renamed from: lifeObserver$delegate, reason: from kotlin metadata */
    private final Lazy lifeObserver = LazyKt.lazy(new Function0<BindServiceWrapper$lifeObserver$2.AnonymousClass1>() { // from class: com.ubtechinc.delivery.common.service.BindServiceWrapper$lifeObserver$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.ubtechinc.delivery.common.service.BindServiceWrapper$lifeObserver$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final BindServiceWrapper bindServiceWrapper = this.this$0;
            return new LifecycleEventObserver() { // from class: com.ubtechinc.delivery.common.service.BindServiceWrapper$lifeObserver$2.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    BindServiceWrapper bindServiceWrapper2 = bindServiceWrapper;
                    Lifecycle.State currentState = source.getLifecycle().getCurrentState();
                    Intrinsics.checkNotNullExpressionValue(currentState, "it.lifecycle.currentState");
                    LogUtils.d("BindServiceWrapper onStateChanged currentState: " + currentState);
                    if (currentState == Lifecycle.State.DESTROYED) {
                        bindServiceWrapper2.unBindService((Activity) source);
                        return;
                    }
                    Lifecycle.State prevState = null;
                    while (prevState != currentState) {
                        prevState = currentState;
                        Lifecycle.State currentState2 = source.getLifecycle().getCurrentState();
                        Intrinsics.checkNotNullExpressionValue(currentState2, "it.lifecycle.currentState");
                        currentState = currentState2;
                    }
                }
            };
        }
    });

    public final boolean getBinded() {
        return this.binded;
    }

    public final void setBinded(boolean z) {
        this.binded = z;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final void setIntent(Intent intent) {
        this.intent = intent;
    }

    public final LifecycleOwner getOwner() {
        return this.owner;
    }

    public final void setOwner(LifecycleOwner lifecycleOwner) {
        this.owner = lifecycleOwner;
    }

    public final IBindServiceListener getServiceListener() {
        return this.serviceListener;
    }

    public final void setServiceListener(IBindServiceListener iBindServiceListener) {
        this.serviceListener = iBindServiceListener;
    }

    public final boolean getStoped() {
        return this.stoped;
    }

    public final void setStoped(boolean z) {
        this.stoped = z;
    }

    public final IBinder getRemoveService() {
        return this.removeService;
    }

    public final void setRemoveService(IBinder iBinder) {
        this.removeService = iBinder;
    }

    public final ServiceConnection getConnector() {
        return this.connector;
    }

    public final boolean getObservedLifecycle() {
        return this.observedLifecycle;
    }

    public final void setObservedLifecycle(boolean z) {
        this.observedLifecycle = z;
    }

    public final LifecycleEventObserver getLifeObserver() {
        return (LifecycleEventObserver) this.lifeObserver.getValue();
    }

    public static /* synthetic */ boolean bindService$default(BindServiceWrapper bindServiceWrapper, Context context, Intent intent, LifecycleOwner lifecycleOwner, IBindServiceListener iBindServiceListener, int i, Object obj) {
        if ((i & 4) != 0) {
            lifecycleOwner = null;
        }
        return bindServiceWrapper.bindService(context, intent, lifecycleOwner, iBindServiceListener);
    }

    public final boolean bindService(Context context, Intent intent, LifecycleOwner lifecycleOwner, IBindServiceListener serviceListener) {
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.context = context;
        this.stoped = false;
        if (!Settings.canDrawOverlays(context)) {
            Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent2.setData(Uri.parse("package:" + context + ".packageName"));
            context.startActivity(intent2);
        }
        if (!Intrinsics.areEqual(this.owner, lifecycleOwner)) {
            Object obj = this.owner;
            if (obj instanceof Activity) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                }
                unBindService((Activity) obj);
            }
            LifecycleOwner lifecycleOwner3 = this.owner;
            if (lifecycleOwner3 != null && (lifecycle2 = lifecycleOwner3.getLifecycle()) != null) {
                lifecycle2.removeObserver(getLifeObserver());
            }
            this.observedLifecycle = false;
        }
        this.intent = intent;
        this.owner = lifecycleOwner;
        this.serviceListener = serviceListener;
        boolean res = this.binded;
        if (!this.binded) {
            try {
                res = context.bindService(intent, this.connector, 1);
            } catch (Throwable e) {
                LogUtils.d("BindServiceWrapper bindService e: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            IBinder iBinder = this.removeService;
            if (iBinder != null && serviceListener != null) {
                serviceListener.onServiceConnected(iBinder);
            }
        }
        LogUtils.d("BindServiceWrapper bindService res: " + res);
        if (res) {
            if (!this.observedLifecycle && (lifecycleOwner2 = this.owner) != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle.addObserver(getLifeObserver());
            }
        } else {
            retryAutoConnect();
        }
        return res;
    }

    public final void retryAutoConnect() {
        LogUtils.d("BindServiceWrapper retryAutoConnect");
        if (this.stoped) {
            LogUtils.d("BindServiceWrapper retryAutoConnect is stoped");
        } else {
            ThreadUtils.INSTANCE.runInMainDelay(new Runnable() { // from class: com.ubtechinc.delivery.common.service.BindServiceWrapper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BindServiceWrapper.m128retryAutoConnect$lambda0(this.f$0);
                }
            }, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: retryAutoConnect$lambda-0, reason: not valid java name */
    public static final void m128retryAutoConnect$lambda0(BindServiceWrapper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.stoped) {
            LogUtils.d("BindServiceWrapper retryAutoConnect is stoped");
            return;
        }
        try {
            Context context = this$0.context;
            if (context != null && this$0.intent != null) {
                Intrinsics.checkNotNull(context);
                Intent intent = this$0.intent;
                Intrinsics.checkNotNull(intent);
                this$0.bindService(context, intent, this$0.owner, this$0.serviceListener);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void unBindService$default(BindServiceWrapper bindServiceWrapper, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        bindServiceWrapper.unBindService(context);
    }

    public final void unBindService(Context context) {
        LogUtils.d("BindServiceWrapper unBindService");
        this.stoped = true;
        Context tContext = context == null ? this.context : context;
        if (this.binded && tContext != null) {
            try {
                tContext.unbindService(this.connector);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
        this.serviceListener = null;
        this.owner = null;
        this.binded = false;
    }
}
