package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class NewCapturedTypeKt {
    public static final SimpleType captureFromArguments(SimpleType type, CaptureStatus status) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        List<TypeProjection> listCaptureArguments = captureArguments(type, status);
        if (listCaptureArguments == null) {
            return null;
        }
        return replaceArguments(type, listCaptureArguments);
    }

    private static final SimpleType replaceArguments(UnwrappedType $this$replaceArguments, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.simpleType$default($this$replaceArguments.getAnnotations(), $this$replaceArguments.getConstructor(), list, $this$replaceArguments.isMarkedNullable(), (KotlinTypeRefiner) null, 16, (Object) null);
    }

    private static final List<TypeProjection> captureArguments(UnwrappedType type, CaptureStatus status) {
        List<TypeProjection> list;
        UnwrappedType unwrappedType = null;
        if (type.getArguments().size() != type.getConstructor().getParameters().size()) {
            return null;
        }
        List<TypeProjection> arguments = type.getArguments();
        List<TypeProjection> $this$all$iv = arguments;
        int i = 0;
        boolean z = true;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                TypeProjection it2 = (TypeProjection) element$iv;
                if (!(it2.getProjectionKind() == Variance.INVARIANT)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        List<TypeParameterDescriptor> parameters = type.getConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "type.constructor.parameters");
        Iterable $this$map$iv = CollectionsKt.zip(arguments, parameters);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair $dstr$projection$parameter = (Pair) item$iv$iv;
            TypeProjection projection = (TypeProjection) $dstr$projection$parameter.component1();
            TypeParameterDescriptor parameter = (TypeParameterDescriptor) $dstr$projection$parameter.component2();
            if (projection.getProjectionKind() != Variance.INVARIANT) {
                UnwrappedType lowerType = (projection.isStarProjection() || projection.getProjectionKind() != Variance.IN_VARIANCE) ? unwrappedType : projection.getType().unwrap();
                Intrinsics.checkNotNullExpressionValue(parameter, "parameter");
                projection = TypeUtilsKt.asTypeProjection(new NewCapturedType(status, lowerType, projection, parameter));
            }
            destination$iv$iv.add(projection);
            unwrappedType = null;
        }
        List capturedArguments = (List) destination$iv$iv;
        TypeSubstitutor substitutor = TypeConstructorSubstitution.Companion.create(type.getConstructor(), capturedArguments).buildSubstitutor();
        int size = arguments.size();
        while (i < size) {
            int index = i;
            i++;
            TypeProjection oldProjection = arguments.get(index);
            TypeProjection newProjection = (TypeProjection) capturedArguments.get(index);
            if (oldProjection.getProjectionKind() == Variance.INVARIANT) {
                list = arguments;
            } else {
                Iterable upperBounds = type.getConstructor().getParameters().get(index).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "type.constructor.parameters[index].upperBounds");
                Iterable $this$mapTo$iv = upperBounds;
                Collection destination$iv = (List) new ArrayList();
                for (Object item$iv : $this$mapTo$iv) {
                    KotlinType it3 = (KotlinType) item$iv;
                    destination$iv.add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker) substitutor.safeSubstitute(it3, Variance.INVARIANT).unwrap()));
                    arguments = arguments;
                }
                list = arguments;
                List capturedTypeSupertypes = (List) destination$iv;
                if (!oldProjection.isStarProjection() && oldProjection.getProjectionKind() == Variance.OUT_VARIANCE) {
                    capturedTypeSupertypes.add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker) oldProjection.getType().unwrap()));
                }
                NewCapturedType capturedType = (NewCapturedType) newProjection.getType();
                capturedType.getConstructor().initializeSupertypes(capturedTypeSupertypes);
            }
            arguments = list;
        }
        return capturedArguments;
    }
}
