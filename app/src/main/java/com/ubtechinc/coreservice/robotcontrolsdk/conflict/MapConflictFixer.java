package com.ubtechinc.coreservice.robotcontrolsdk.conflict;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestLocationMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.WithMd5Response;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapConflictFixer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\u001a\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0011J\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u000eJ\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u000eJ\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u000eJ\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/MapConflictFixer;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/IMapConflictFixer;", "()V", "TAG", RobotConst.EMPTY_STR, "getTAG", "()Ljava/lang/String;", "mapService", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IMapService;", "getMapService", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IMapService;", "mapService$delegate", "Lkotlin/Lazy;", "buildFixConflictTask", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", FieldConst.TITLE, "buildRelocateTaskWhenConflict", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/ProgressiveAsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "buildStopBuildMapTaskWhenConflict", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/WithMd5Response;", "buildStopNavTaskWhenConflict", RobotConst.EMPTY_STR, "buildStopReLocateTaskWhenConflict", "fixConflict", "isRequestConflict", RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapConflictFixer implements IMapConflictFixer {

    /* JADX INFO: renamed from: mapService$delegate, reason: from kotlin metadata */
    private final Lazy mapService = LazyKt.lazy(new Function0<IMapService>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.conflict.MapConflictFixer$mapService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IMapService invoke() {
            return MapService.INSTANCE.get();
        }
    });
    private final String TAG = "MapConflictFixer";

    public final IMapService getMapService() {
        return (IMapService) this.mapService.getValue();
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.conflict.IMapConflictFixer
    public boolean isRequestConflict(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        int uslamStatus = getMapService().getUslamCode();
        if (!EnableTaskUtils.INSTANCE.isUslamTitle(title)) {
            return false;
        }
        switch (uslamStatus) {
            case 2000:
                return true;
            case 2001:
                boolean conflict = !EnableTaskUtils.INSTANCE.isEnableWhenBuilding(title);
                return conflict;
            case 2002:
                boolean conflict2 = !EnableTaskUtils.INSTANCE.isEnableWhenUnsetMap(title);
                return conflict2;
            case 2003:
                boolean conflict3 = !EnableTaskUtils.INSTANCE.isEnableWhenSettingMap(title);
                return conflict3;
            case 2004:
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
                boolean conflict4 = !EnableTaskUtils.INSTANCE.isEnableWhenLostLocate(title);
                return conflict4;
            case 2005:
                boolean conflict5 = !EnableTaskUtils.INSTANCE.isEnableWhenRelocating(title);
                return conflict5;
            case MapConst.REAL_IDLE /* 2006 */:
                boolean conflict6 = !EnableTaskUtils.INSTANCE.isEnableWhenIdle(title);
                return conflict6;
            case MapConst.REAL_NAVGATING /* 2007 */:
                boolean conflict7 = !EnableTaskUtils.INSTANCE.isEnableWhenNavigating(title);
                return conflict7;
            case MapConst.REAL_CHASSIS_MOVING /* 2008 */:
                boolean conflict8 = !EnableTaskUtils.INSTANCE.isEnableWhenChassis(title);
                return conflict8;
            case MapConst.REAL_ERROR /* 2010 */:
                return true;
            default:
                return false;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.conflict.IMapConflictFixer
    public AsyncTask<?, ?> buildFixConflictTask(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getMapService().getUslamCode();
        boolean isConflict = isRequestConflict(title);
        if (!isConflict) {
            return null;
        }
        int uslamStatus = getMapService().getUslamCode();
        switch (uslamStatus) {
            case 2004:
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
                AsyncTask task = buildRelocateTaskWhenConflict();
                break;
        }
        return null;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.conflict.IMapConflictFixer
    public int fixConflict(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getMapService().getUslamCode();
        boolean isConflict = isRequestConflict(title);
        if (!isConflict) {
            return 2;
        }
        int uslamStatus = getMapService().getUslamCode();
        switch (uslamStatus) {
            case 2000:
                return 3;
            case 2001:
                buildStopBuildMapTaskWhenConflict();
                return 2;
            case 2002:
                return 3;
            case 2003:
                return 3;
            case 2004:
            case MapConst.REAL_LOCATE_LOST /* 2009 */:
                buildRelocateTaskWhenConflict();
                return 2;
            case 2005:
                buildStopReLocateTaskWhenConflict();
                return 1;
            case MapConst.REAL_IDLE /* 2006 */:
                return 2;
            case MapConst.REAL_NAVGATING /* 2007 */:
                buildStopNavTaskWhenConflict();
                return 1;
            case MapConst.REAL_CHASSIS_MOVING /* 2008 */:
                return 3;
            case MapConst.REAL_ERROR /* 2010 */:
                return 3;
            default:
                return 2;
        }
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
}
