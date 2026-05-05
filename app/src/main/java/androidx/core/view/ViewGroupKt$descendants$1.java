package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: ViewGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", RobotConst.EMPTY_STR, "Lkotlin/sequences/SequenceScope;", "Landroid/view/View;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", i = {0, 0, 0, 1, 1}, l = {97, 99}, m = "invokeSuspend", n = {"$this$sequence", "$this$forEach$iv", "child", "$this$sequence", "$this$forEach$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
final class ViewGroupKt$descendants$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ViewGroup $this_descendants;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewGroupKt$descendants$1(ViewGroup viewGroup, Continuation<? super ViewGroupKt$descendants$1> continuation) {
        super(2, continuation);
        this.$this_descendants = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(this.$this_descendants, continuation);
        viewGroupKt$descendants$1.L$0 = obj;
        return viewGroupKt$descendants$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super View> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ViewGroupKt$descendants$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        if (r6 >= r5) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a1 -> B:21:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a9 -> B:23:0x00ae). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 0
            switch(r1) {
                case 0: goto L48;
                case 1: goto L2b;
                case 2: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L13:
            r1 = r11
            r4 = r2
            r5 = r3
            r5 = 0
            r3 = 0
            int r6 = r1.I$1
            int r7 = r1.I$0
            java.lang.Object r8 = r1.L$1
            r2 = r8
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            java.lang.Object r8 = r1.L$0
            r4 = r8
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto La3
        L2b:
            r1 = r11
            r4 = r2
            r5 = r3
            r6 = r2
            r5 = 0
            r3 = 0
            int r7 = r1.I$1
            int r8 = r1.I$0
            java.lang.Object r9 = r1.L$2
            r6 = r9
            android.view.View r6 = (android.view.View) r6
            java.lang.Object r9 = r1.L$1
            r2 = r9
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            java.lang.Object r9 = r1.L$0
            r4 = r9
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto L81
        L48:
            kotlin.ResultKt.throwOnFailure(r12)
            r1 = r11
            java.lang.Object r2 = r1.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            android.view.ViewGroup r3 = r1.$this_descendants
            r4 = 0
            int r5 = r3.getChildCount()
            if (r5 <= 0) goto Lb0
            r6 = 0
        L5a:
            r7 = r6
            r8 = 1
            int r6 = r6 + r8
            android.view.View r9 = r3.getChildAt(r7)
            java.lang.String r10 = "getChildAt(index)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            r10 = 0
            r1.L$0 = r2
            r1.L$1 = r3
            r1.L$2 = r9
            r1.I$0 = r6
            r1.I$1 = r5
            r1.label = r8
            java.lang.Object r7 = r2.yield(r9, r1)
            if (r7 != r0) goto L7a
            return r0
        L7a:
            r7 = r5
            r8 = r6
            r6 = r9
            r5 = r4
            r4 = r2
            r2 = r3
            r3 = r10
        L81:
            boolean r9 = r6 instanceof android.view.ViewGroup
            if (r9 == 0) goto La9
            r9 = r6
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            kotlin.sequences.Sequence r9 = androidx.core.view.ViewGroupKt.getDescendants(r9)
            r1.L$0 = r4
            r1.L$1 = r2
            r10 = 0
            r1.L$2 = r10
            r1.I$0 = r8
            r1.I$1 = r7
            r10 = 2
            r1.label = r10
            java.lang.Object r6 = r4.yieldAll(r9, r1)
            if (r6 != r0) goto La1
            return r0
        La1:
            r6 = r7
            r7 = r8
        La3:
            r3 = r2
            r2 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            goto Lae
        La9:
            r3 = r2
            r2 = r4
            r4 = r5
            r5 = r7
            r6 = r8
        Lae:
            if (r6 < r5) goto L5a
        Lb0:
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
