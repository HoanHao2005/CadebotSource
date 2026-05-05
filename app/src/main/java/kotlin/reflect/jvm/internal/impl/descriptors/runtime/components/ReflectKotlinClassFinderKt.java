package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRuntimeFqName(ClassId $this$toRuntimeFqName) {
        String strAsString = $this$toRuntimeFqName.getRelativeClassName().asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "relativeClassName.asString()");
        String className = StringsKt.replace$default(strAsString, '.', Typography.dollar, false, 4, (Object) null);
        return $this$toRuntimeFqName.getPackageFqName().isRoot() ? className : $this$toRuntimeFqName.getPackageFqName() + '.' + className;
    }
}
