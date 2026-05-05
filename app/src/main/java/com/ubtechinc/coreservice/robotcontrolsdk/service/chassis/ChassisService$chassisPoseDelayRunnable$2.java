package com.ubtechinc.coreservice.robotcontrolsdk.service.chassis;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ChassisService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class ChassisService$chassisPoseDelayRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ ChassisService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChassisService$chassisPoseDelayRunnable$2(ChassisService chassisService) {
        super(0);
        this.this$0 = chassisService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        final ChassisService chassisService = this.this$0;
        return new Runnable() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.chassis.ChassisService$chassisPoseDelayRunnable$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChassisService$chassisPoseDelayRunnable$2.m124invoke$lambda0(chassisService);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m124invoke$lambda0(ChassisService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.lastChassisPoseUpdateTime = System.currentTimeMillis();
        this$0.onChassisPoseChange(this$0._chassisPose);
    }
}
