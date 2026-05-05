package kotlin.reflect.full;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: KTypes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¨\u0006\u0007"}, d2 = {"isSubtypeOf", RobotConst.EMPTY_STR, "Lkotlin/reflect/KType;", MapProgress.PROGRESS_OTHER, "isSupertypeOf", "withNullability", "nullable", "kotlin-reflection"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class KTypes {
    public static final KType withNullability(KType $this$withNullability, boolean nullable) {
        Intrinsics.checkNotNullParameter($this$withNullability, "<this>");
        return ((KTypeImpl) $this$withNullability).makeNullableAsSpecified$kotlin_reflection(nullable);
    }

    public static final boolean isSubtypeOf(KType $this$isSubtypeOf, KType other) {
        Intrinsics.checkNotNullParameter($this$isSubtypeOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return TypeUtilsKt.isSubtypeOf(((KTypeImpl) $this$isSubtypeOf).getType(), ((KTypeImpl) other).getType());
    }

    public static final boolean isSupertypeOf(KType $this$isSupertypeOf, KType other) {
        Intrinsics.checkNotNullParameter($this$isSupertypeOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return isSubtypeOf(other, $this$isSupertypeOf);
    }
}
