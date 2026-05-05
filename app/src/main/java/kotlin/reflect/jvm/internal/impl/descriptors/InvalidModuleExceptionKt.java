package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class InvalidModuleExceptionKt {
    private static final ModuleCapability<InvalidModuleNotifier> INVALID_MODULE_NOTIFIER_CAPABILITY = new ModuleCapability<>("InvalidModuleNotifier");

    public static final void moduleInvalidated(ModuleDescriptor $this$moduleInvalidated) {
        Intrinsics.checkNotNullParameter($this$moduleInvalidated, "<this>");
        InvalidModuleNotifier capability = (InvalidModuleNotifier) $this$moduleInvalidated.getCapability(INVALID_MODULE_NOTIFIER_CAPABILITY);
        if (capability != null) {
            capability.notifyModuleInvalidated($this$moduleInvalidated);
            return;
        }
        throw new InvalidModuleException(Intrinsics.stringPlus("Accessing invalid module descriptor ", $this$moduleInvalidated));
    }
}
