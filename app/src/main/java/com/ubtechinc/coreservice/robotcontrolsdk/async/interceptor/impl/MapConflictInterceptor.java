package com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestLocationMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptorCallback;
import com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.InterceptorParams;
import com.ubtechinc.coreservice.robotcontrolsdk.conflict.EnableTaskUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.conflict.MapConflictFixer;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.BaseRobotControl;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.db.DBConst;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapConflictInterceptor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u001d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001eJ\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020 0\u0018J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0\u0018J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0\u0018J\b\u0010'\u001a\u00020(H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\u0010\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0006J\"\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u000101J\u0018\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u000101J\u0010\u00104\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u000101J\"\u00105\u001a\u00020(2\u000e\u00106\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00182\b\u00100\u001a\u0004\u0018\u000101H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00067"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/impl/MapConflictInterceptor;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptor;", "params", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;)V", "TAG", RobotConst.EMPTY_STR, "getTAG", "()Ljava/lang/String;", "canceled", RobotConst.EMPTY_STR, "getCanceled", "()Z", "setCanceled", "(Z)V", "fixer", "Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/MapConflictFixer;", "getFixer", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/MapConflictFixer;", "fixer$delegate", "Lkotlin/Lazy;", "getParams", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/InterceptorParams;", DBConst.COLUMN.TASK, "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "getTask", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "setTask", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;)V", "buildRelocateTaskWhenConflict", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "buildStopBuildMapTaskWhenConflict", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/WithMd5Response;", "buildStopNavTaskWhenConflict", RobotConst.EMPTY_STR, "buildStopReLocateTaskWhenConflict", "cancel", RobotConst.EMPTY_STR, "interceptorParams", "isCanceled", "isRequestConflict", FieldConst.TITLE, "onFixFail", "code", "msg", "callback", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/interceptor/IInterceptorCallback;", "onFixFailByException", "exception", "onFixSuccess", "process", "owner", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapConflictInterceptor implements IInterceptor {
    private final String TAG;
    private volatile boolean canceled;

    /* JADX INFO: renamed from: fixer$delegate, reason: from kotlin metadata */
    private final Lazy fixer;
    private final InterceptorParams params;
    private AsyncTask<?, ?> task;

    public MapConflictInterceptor(InterceptorParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.TAG = "MapConflictInterceptor";
        this.fixer = LazyKt.lazy(new Function0<MapConflictFixer>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$fixer$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MapConflictFixer invoke() {
                return new MapConflictFixer();
            }
        });
    }

    public final InterceptorParams getParams() {
        return this.params;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final MapConflictFixer getFixer() {
        return (MapConflictFixer) this.fixer.getValue();
    }

    public final AsyncTask<?, ?> getTask() {
        return this.task;
    }

    public final void setTask(AsyncTask<?, ?> asyncTask) {
        this.task = asyncTask;
    }

    public final boolean getCanceled() {
        return this.canceled;
    }

    public final void setCanceled(boolean z) {
        this.canceled = z;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor
    public InterceptorParams interceptorParams() {
        return this.params;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor
    public void process(AsyncTask<?, ?> owner, final IInterceptorCallback callback) {
        AsyncTask<?, ?> asyncTask;
        AsyncTask<?, ?> asyncTask2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        LogUtils.d(this.TAG + " process title: " + this.params.getTitle());
        this.canceled = false;
        if (this.params.getStrategy() == 0) {
            LogUtils.d(this.TAG + " process ignore strategy");
            onFixSuccess(callback);
            return;
        }
        if (!getFixer().isRequestConflict(this.params.getTitle())) {
            LogUtils.d(this.TAG + " process no conflict");
            onFixSuccess(callback);
            return;
        }
        final int uslamStatus = MapService.INSTANCE.get().getUslamCode();
        String errMsg = null;
        if (2 == this.params.getStrategy()) {
            LogUtils.d(this.TAG + " process abort strategy and then throw exception, conflict by: " + uslamStatus + ", title: " + this.params.getTitle());
            onFixFail(uslamStatus, "task conflict", callback);
            return;
        }
        if (callback != null) {
            callback.onStart();
        }
        LogUtils.d(this.TAG + " process fix strategy conflict by: " + uslamStatus + ", title: " + this.params.getTitle());
        InterceptorParams interceptorParams = this.params;
        boolean isConflict = isRequestConflict(interceptorParams != null ? interceptorParams.getTitle() : null);
        boolean canFix = false;
        if (isConflict) {
            switch (uslamStatus) {
                case 2000:
                    errMsg = "conflict: un init map";
                    break;
                case 2001:
                    this.task = buildStopBuildMapTaskWhenConflict().done(new DoneCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda0
                        @Override // com.ubtrobot.async.DoneCallback
                        public final void onDone(Object obj) {
                            MapConflictInterceptor.m117process$lambda0(this.f$0, callback, (WithMd5Response) obj);
                        }
                    }).fail(new FailCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda1
                        @Override // com.ubtrobot.async.FailCallback
                        public final void onFail(Object obj) {
                            MapConflictInterceptor.m118process$lambda1(this.f$0, callback, uslamStatus, (CodeException) obj);
                        }
                    });
                    canFix = true;
                    break;
                case 2002:
                    errMsg = "conflict: un set map";
                    break;
                case 2003:
                    errMsg = "conflict: setting map";
                    break;
                case 2004:
                case MapConst.REAL_LOCATE_LOST /* 2009 */:
                    errMsg = "conflict: lost locate";
                    canFix = false;
                    break;
                case 2005:
                    this.task = buildStopReLocateTaskWhenConflict().done(new DoneCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda2
                        @Override // com.ubtrobot.async.DoneCallback
                        public final void onDone(Object obj) {
                            MapConflictInterceptor.m119process$lambda2(this.f$0, callback, (Integer) obj);
                        }
                    }).fail(new FailCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda3
                        @Override // com.ubtrobot.async.FailCallback
                        public final void onFail(Object obj) {
                            MapConflictInterceptor.m120process$lambda3(this.f$0, callback, uslamStatus, (CodeException) obj);
                        }
                    });
                    canFix = true;
                    break;
                case MapConst.REAL_IDLE /* 2006 */:
                    canFix = true;
                    break;
                case MapConst.REAL_NAVGATING /* 2007 */:
                    this.task = buildStopNavTaskWhenConflict().done(new DoneCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda4
                        @Override // com.ubtrobot.async.DoneCallback
                        public final void onDone(Object obj) {
                            MapConflictInterceptor.m121process$lambda4(this.f$0, callback, (Integer) obj);
                        }
                    }).fail(new FailCallback() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.impl.MapConflictInterceptor$$ExternalSyntheticLambda5
                        @Override // com.ubtrobot.async.FailCallback
                        public final void onFail(Object obj) {
                            MapConflictInterceptor.m122process$lambda5(this.f$0, callback, uslamStatus, (CodeException) obj);
                        }
                    });
                    canFix = true;
                    break;
                case MapConst.REAL_CHASSIS_MOVING /* 2008 */:
                    errMsg = "conflict: chassis moving";
                    break;
                case MapConst.REAL_ERROR /* 2010 */:
                    errMsg = "conflict: unknow error";
                    break;
            }
            if (canFix) {
                if (this.task == null) {
                    onFixSuccess(callback);
                    return;
                }
                if (this.params.getTimeout() != -2 && (asyncTask2 = this.task) != null) {
                    asyncTask2.timeout(this.params.getTimeout());
                }
                if (!this.canceled && (asyncTask = this.task) != null) {
                    asyncTask.start();
                    return;
                }
                return;
            }
            onFixFail(uslamStatus, errMsg, callback);
            return;
        }
        onFixSuccess(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-0, reason: not valid java name */
    public static final void m117process$lambda0(MapConflictInterceptor this$0, IInterceptorCallback $callback, WithMd5Response result) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stopBuildMap success result: " + result);
        this$0.onFixSuccess($callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-1, reason: not valid java name */
    public static final void m118process$lambda1(MapConflictInterceptor this$0, IInterceptorCallback $callback, int $conflictBy, CodeException e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stopBuildMap fail e: " + e);
        if (MapUtils.INSTANCE.isCancelBuildMap(e.getCode()) || !MapService.INSTANCE.get().isBuildingMap()) {
            this$0.onFixSuccess($callback);
            return;
        }
        e.setExtraCode($conflictBy);
        e.setExtraMsg("conflict: building map");
        Intrinsics.checkNotNullExpressionValue(e, "e");
        this$0.onFixFailByException(e, $callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-2, reason: not valid java name */
    public static final void m119process$lambda2(MapConflictInterceptor this$0, IInterceptorCallback $callback, Integer result) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stop relocate success result: " + result);
        this$0.onFixSuccess($callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-3, reason: not valid java name */
    public static final void m120process$lambda3(MapConflictInterceptor this$0, IInterceptorCallback $callback, int $conflictBy, CodeException e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stop relocate fail e: " + e);
        if (!MapService.INSTANCE.get().isLocationing()) {
            this$0.onFixSuccess($callback);
            return;
        }
        e.setExtraCode($conflictBy);
        e.setExtraMsg("conflict: relocating");
        Intrinsics.checkNotNullExpressionValue(e, "e");
        this$0.onFixFailByException(e, $callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-4, reason: not valid java name */
    public static final void m121process$lambda4(MapConflictInterceptor this$0, IInterceptorCallback $callback, Integer result) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stop navigation success result: " + result);
        this$0.onFixSuccess($callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: process$lambda-5, reason: not valid java name */
    public static final void m122process$lambda5(MapConflictInterceptor this$0, IInterceptorCallback $callback, int $conflictBy, CodeException e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtils.d(this$0.TAG + " stop navigation fail e: " + e);
        if (!MapService.INSTANCE.get().isNavigating()) {
            this$0.onFixSuccess($callback);
            return;
        }
        e.setExtraCode($conflictBy);
        e.setExtraMsg("conflict: navigating");
        Intrinsics.checkNotNullExpressionValue(e, "e");
        this$0.onFixFailByException(e, $callback);
    }

    public final void onFixFail(int code, String msg, IInterceptorCallback callback) {
        if (callback != null) {
            callback.onIntercptorFinish(false, code, new CodeException(code, msg), null);
        }
    }

    public final void onFixFailByException(CodeException exception, IInterceptorCallback callback) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (callback != null) {
            callback.onIntercptorFinish(false, exception.getCode(), exception, null);
        }
    }

    public final void onFixSuccess(IInterceptorCallback callback) {
        if (callback != null) {
            callback.onIntercptorFinish(true, 2, null, null);
        }
    }

    public final boolean isRequestConflict(String title) {
        if (title == null) {
            return false;
        }
        int uslamStatus = MapService.INSTANCE.get().getUslamCode();
        if (!EnableTaskUtils.INSTANCE.isUslamTitle(title)) {
            return false;
        }
        switch (uslamStatus) {
            case 2001:
                boolean conflict = !EnableTaskUtils.INSTANCE.isEnableWhenBuilding(title);
                break;
            case 2002:
                boolean conflict2 = !EnableTaskUtils.INSTANCE.isEnableWhenUnsetMap(title);
                break;
            case 2003:
                boolean conflict3 = !EnableTaskUtils.INSTANCE.isEnableWhenSettingMap(title);
                break;
            case 2004:
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
                boolean conflict4 = !EnableTaskUtils.INSTANCE.isEnableWhenLostLocate(title);
                break;
            case 2005:
                boolean conflict5 = !EnableTaskUtils.INSTANCE.isEnableWhenRelocating(title);
                break;
            case MapConst.REAL_IDLE /* 2006 */:
                boolean conflict6 = !EnableTaskUtils.INSTANCE.isEnableWhenIdle(title);
                break;
            case MapConst.REAL_NAVGATING /* 2007 */:
                boolean conflict7 = !EnableTaskUtils.INSTANCE.isEnableWhenNavigating(title);
                break;
            case MapConst.REAL_CHASSIS_MOVING /* 2008 */:
                boolean conflict8 = !EnableTaskUtils.INSTANCE.isEnableWhenChassis(title);
                break;
        }
        return false;
    }

    public final AsyncTask<Integer, CodeException> buildStopNavTaskWhenConflict() {
        LogUtils.d(this.TAG + " stopNavWhenConflict");
        return IMapService.DefaultImpls.stopNavigationTo$default(MapService.INSTANCE.get(), null, 1, null).timeout(10000L);
    }

    public final AsyncTask<Integer, CodeException> buildStopReLocateTaskWhenConflict() {
        return IMapService.DefaultImpls.stopRelocate$default(MapService.INSTANCE.get(), null, 1, null).timeout(10000L);
    }

    public final ProgressiveAsyncTask<Location, CodeException, MapProgress> buildRelocateTaskWhenConflict() {
        return (ProgressiveAsyncTask) IMapService.DefaultImpls.relocate$default(MapService.INSTANCE.get(), new RequestLocationMsg(0, 0.0f, 0.0f, 0.0f), null, 2, null).timeout(MapConst.RELOCATE_TIMEOUT);
    }

    public final AsyncTask<WithMd5Response, CodeException> buildStopBuildMapTaskWhenConflict() {
        LogUtils.d(this.TAG + " stopBuildMapWhenConflict");
        return IMapService.DefaultImpls.stopBuildMap$default(MapService.INSTANCE.get(), false, RobotConst.EMPTY_STR, null, 4, null).timeout(5000L);
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor
    public void cancel() {
        this.canceled = true;
        AsyncTask<?, ?> asyncTask = this.task;
        if (asyncTask != null) {
            asyncTask.cancel();
            ((BaseRobotControl) MapService.INSTANCE.get()).removeTask(asyncTask);
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.interceptor.IInterceptor
    public boolean isCanceled() {
        return this.canceled;
    }
}
