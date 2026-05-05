package com.ubtechinc.coreservice.headerpowersdk;

import android.os.Handler;
import android.os.Looper;
import com.ubtechinc.coreservice.headerpower.IHeaderSensorStatusListener;
import com.ubtechinc.coreservice.headerpower.bean.HeaderSensorStateEntity;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderPowerController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$headerSensorStatusListener$1", "Lcom/ubtechinc/coreservice/headerpower/IHeaderSensorStatusListener$Stub;", "onSensorStatusChange", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerController$headerSensorStatusListener$1 extends IHeaderSensorStatusListener.Stub {
    final /* synthetic */ HeaderPowerController this$0;

    HeaderPowerController$headerSensorStatusListener$1(HeaderPowerController $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.ubtechinc.coreservice.headerpower.IHeaderSensorStatusListener
    public void onSensorStatusChange(Map<Object, Object> data) {
        final HeaderSensorStateEntity entity = new HeaderSensorStateEntity();
        if (data != null) {
            entity.setTouch_left(Intrinsics.areEqual(data.get(HeaderPowerConstant.INSTANCE.getTOUCH_AREA_LEFT()), (Object) 1));
            entity.setTouch_right(Intrinsics.areEqual(data.get(HeaderPowerConstant.INSTANCE.getTOUCH_AREA_RIGHT()), (Object) 1));
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final HeaderPowerController headerPowerController = this.this$0;
        handler.post(new Runnable() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$headerSensorStatusListener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HeaderPowerController$headerSensorStatusListener$1.m111onSensorStatusChange$lambda2(headerPowerController, entity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onSensorStatusChange$lambda-2, reason: not valid java name */
    public static final void m111onSensorStatusChange$lambda2(HeaderPowerController this$0, HeaderSensorStateEntity entity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entity, "$entity");
        Iterable iterable = this$0.headerSensorListenerList;
        if (iterable == null) {
            return;
        }
        Iterable $this$forEach$iv = iterable;
        for (Object element$iv : $this$forEach$iv) {
            HeaderSensorStatusListener it = (HeaderSensorStatusListener) element$iv;
            it.onStatusChange(entity);
        }
    }
}
