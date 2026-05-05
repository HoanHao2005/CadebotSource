package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;

/* JADX INFO: loaded from: classes15.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final MemberComparator INSTANCE = new MemberComparator();
    private static final DescriptorRenderer RENDERER = DescriptorRenderer.Companion.withOptions(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.MemberComparator.1
        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(DescriptorRendererOptions options) {
            options.setWithDefinedIn(false);
            options.setVerbose(true);
            options.setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
            options.setModifiers(DescriptorRendererModifier.ALL);
            return Unit.INSTANCE;
        }
    });

    private MemberComparator() {
    }

    public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {
        public static final NameAndTypeMemberComparator INSTANCE = new NameAndTypeMemberComparator();

        private NameAndTypeMemberComparator() {
        }

        private static int getDeclarationPriority(DeclarationDescriptor descriptor) {
            if (DescriptorUtils.isEnumEntry(descriptor)) {
                return 8;
            }
            if (descriptor instanceof ConstructorDescriptor) {
                return 7;
            }
            if (descriptor instanceof PropertyDescriptor) {
                if (((PropertyDescriptor) descriptor).getExtensionReceiverParameter() == null) {
                    return 6;
                }
                return 5;
            }
            if (descriptor instanceof FunctionDescriptor) {
                if (((FunctionDescriptor) descriptor).getExtensionReceiverParameter() == null) {
                    return 4;
                }
                return 3;
            }
            if (descriptor instanceof ClassDescriptor) {
                return 2;
            }
            if (descriptor instanceof TypeAliasDescriptor) {
                return 1;
            }
            return 0;
        }

        @Override // java.util.Comparator
        public int compare(DeclarationDescriptor o1, DeclarationDescriptor o2) {
            Integer compareInternal = compareInternal(o1, o2);
            if (compareInternal != null) {
                return compareInternal.intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Integer compareInternal(DeclarationDescriptor o1, DeclarationDescriptor o2) {
            int prioritiesCompareTo = getDeclarationPriority(o2) - getDeclarationPriority(o1);
            if (prioritiesCompareTo != 0) {
                return Integer.valueOf(prioritiesCompareTo);
            }
            if (DescriptorUtils.isEnumEntry(o1) && DescriptorUtils.isEnumEntry(o2)) {
                return 0;
            }
            int namesCompareTo = o1.getName().compareTo(o2.getName());
            if (namesCompareTo != 0) {
                return Integer.valueOf(namesCompareTo);
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0136, code lost:
    
        r12 = r12 + 1;
        r4 = r16;
        r2 = r17;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compare(kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r22, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r23) {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.MemberComparator.compare(kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor):int");
    }
}
