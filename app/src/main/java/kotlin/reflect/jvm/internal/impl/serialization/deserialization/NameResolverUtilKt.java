package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: NameResolverUtil.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class NameResolverUtilKt {
    public static final ClassId getClassId(NameResolver $this$getClassId, int index) {
        Intrinsics.checkNotNullParameter($this$getClassId, "<this>");
        ClassId classIdFromString = ClassId.fromString($this$getClassId.getQualifiedClassName(index), $this$getClassId.isLocalClassName(index));
        Intrinsics.checkNotNullExpressionValue(classIdFromString, "fromString(getQualifiedC… isLocalClassName(index))");
        return classIdFromString;
    }

    public static final Name getName(NameResolver $this$getName, int index) {
        Intrinsics.checkNotNullParameter($this$getName, "<this>");
        Name nameGuessByFirstCharacter = Name.guessByFirstCharacter($this$getName.getString(index));
        Intrinsics.checkNotNullExpressionValue(nameGuessByFirstCharacter, "guessByFirstCharacter(getString(index))");
        return nameGuessByFirstCharacter;
    }
}
