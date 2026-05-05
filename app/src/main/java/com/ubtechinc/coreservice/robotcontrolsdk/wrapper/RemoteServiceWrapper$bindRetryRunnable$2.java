package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.delivery.common.utils.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RemoteServiceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class RemoteServiceWrapper$bindRetryRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ RemoteServiceWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteServiceWrapper$bindRetryRunnable$2(RemoteServiceWrapper remoteServiceWrapper) {
        super(0);
        this.this$0 = remoteServiceWrapper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        final RemoteServiceWrapper remoteServiceWrapper = this.this$0;
        return new Runnable() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RemoteServiceWrapper$bindRetryRunnable$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RemoteServiceWrapper$bindRetryRunnable$2.m126invoke$lambda1(remoteServiceWrapper);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-1, reason: not valid java name */
    public static final void m126invoke$lambda1(RemoteServiceWrapper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.getBindLock()) {
            if (this$0.getStoped()) {
                if (LogConfig.enableTcpAll()) {
                    LogUtils.d("RemoteServiceWrapper retryAutoConnect is stoped");
                }
                return;
            }
            Unit unit = Unit.INSTANCE;
            try {
                this$0.bindService(this$0.getContext(), this$0.getOwner(), this$0.getServiceListener());
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }
}
