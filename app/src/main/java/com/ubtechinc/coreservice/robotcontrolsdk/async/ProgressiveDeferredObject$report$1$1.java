package com.ubtechinc.coreservice.robotcontrolsdk.async;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtrobot.async.ProgressCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProgressiveDeferredObject.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004\"\u0004\b\u0002\u0010\u0005*\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "P", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveDeferredObject$report$1$1", f = "ProgressiveDeferredObject.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
final class ProgressiveDeferredObject$report$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProgressCallback<? super P> $callback;
    final /* synthetic */ P $progress;
    int label;
    final /* synthetic */ ProgressiveDeferredObject<D, F, P> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProgressiveDeferredObject$report$1$1(ProgressiveDeferredObject<D, F, P> progressiveDeferredObject, ProgressCallback<? super P> progressCallback, P p, Continuation<? super ProgressiveDeferredObject$report$1$1> continuation) {
        super(2, continuation);
        this.this$0 = progressiveDeferredObject;
        this.$callback = progressCallback;
        this.$progress = p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProgressiveDeferredObject$report$1$1(this.this$0, this.$callback, this.$progress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProgressiveDeferredObject$report$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveDeferredObject$report$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProgressiveDeferredObject.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0004\"\u0004\b\u0002\u0010\u0005*\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "D", "F", RobotConst.EMPTY_STR, "P", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveDeferredObject$report$1$1$1", f = "ProgressiveDeferredObject.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProgressCallback<? super P> $callback;
        final /* synthetic */ P $progress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProgressCallback<? super P> progressCallback, P p, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = progressCallback;
            this.$progress = p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$progress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProgressCallback<? super P> progressCallback = this.$callback;
                    if (progressCallback != 0) {
                        progressCallback.onProgress(this.$progress);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(this.this$0.getResponseOn(), new AnonymousClass1(this.$callback, this.$progress, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
