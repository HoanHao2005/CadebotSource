package com.ubtechinc.coreservice.headerpowersdk;

import android.os.Handler;
import android.os.Looper;
import com.ubtechinc.coreservice.headerpower.IObjectInBoxStatusListener;
import com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderPowerController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/ubtechinc/coreservice/headerpowersdk/HeaderPowerController$objectInBoxStatusListener$1", "Lcom/ubtechinc/coreservice/headerpower/IObjectInBoxStatusListener$Stub;", "onObjectInBoxStatusChange", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerController$objectInBoxStatusListener$1 extends IObjectInBoxStatusListener.Stub {
    final /* synthetic */ HeaderPowerController this$0;

    HeaderPowerController$objectInBoxStatusListener$1(HeaderPowerController $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.ubtechinc.coreservice.headerpower.IObjectInBoxStatusListener
    public void onObjectInBoxStatusChange(Map<Object, Object> data) {
        final BoxObjectStatusEntity entity = this.this$0.getObjectInBoxStatusEntity(data);
        Handler handler = new Handler(Looper.getMainLooper());
        final HeaderPowerController headerPowerController = this.this$0;
        handler.post(new Runnable() { // from class: com.ubtechinc.coreservice.headerpowersdk.HeaderPowerController$objectInBoxStatusListener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HeaderPowerController$objectInBoxStatusListener$1.m112onObjectInBoxStatusChange$lambda1(headerPowerController, entity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onObjectInBoxStatusChange$lambda-1, reason: not valid java name */
    public static final void m112onObjectInBoxStatusChange$lambda1(HeaderPowerController this$0, BoxObjectStatusEntity entity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entity, "$entity");
        Iterable iterable = this$0.objectInBoxListenerList;
        if (iterable == null) {
            return;
        }
        Iterable $this$forEach$iv = iterable;
        for (Object element$iv : $this$forEach$iv) {
            ObjectInBoxStatusListener it = (ObjectInBoxStatusListener) element$iv;
            it.onStatusChange(entity);
        }
    }
}
