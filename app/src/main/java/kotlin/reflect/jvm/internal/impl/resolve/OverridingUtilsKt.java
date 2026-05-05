package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(Collection<? extends H> collection, Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        boolean z = true;
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList queue = new LinkedList(collection);
        SmartSet result = SmartSet.Companion.create();
        while (queue.isEmpty() ^ z) {
            Object nextHandle = CollectionsKt.first((List<? extends Object>) queue);
            final SmartSet conflictedHandles = SmartSet.Companion.create();
            Collection overridableGroup = OverridingUtil.extractMembersOverridableInBothWays(nextHandle, queue, descriptorByHandle, new Function1<H, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$selectMostSpecificInEachOverridableGroup$overridableGroup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke2(obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(H it) {
                    SmartSet<H> smartSet = conflictedHandles;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    smartSet.add(it);
                }
            });
            Intrinsics.checkNotNullExpressionValue(overridableGroup, "val conflictedHandles = …nflictedHandles.add(it) }");
            if (overridableGroup.size() == z && conflictedHandles.isEmpty()) {
                Object objSingle = CollectionsKt.single(overridableGroup);
                Intrinsics.checkNotNullExpressionValue(objSingle, "overridableGroup.single()");
                result.add(objSingle);
            } else {
                Object mostSpecific = OverridingUtil.selectMostSpecificMember(overridableGroup, descriptorByHandle);
                Intrinsics.checkNotNullExpressionValue(mostSpecific, "selectMostSpecificMember…roup, descriptorByHandle)");
                CallableDescriptor mostSpecificDescriptor = descriptorByHandle.invoke(mostSpecific);
                Collection $this$filterNotTo$iv = overridableGroup;
                for (Object it : $this$filterNotTo$iv) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (!OverridingUtil.isMoreSpecific(mostSpecificDescriptor, descriptorByHandle.invoke(it))) {
                        conflictedHandles.add(it);
                    }
                }
                if (!conflictedHandles.isEmpty()) {
                    result.addAll(conflictedHandles);
                }
                result.add(mostSpecific);
                z = true;
            }
        }
        return result;
    }
}
