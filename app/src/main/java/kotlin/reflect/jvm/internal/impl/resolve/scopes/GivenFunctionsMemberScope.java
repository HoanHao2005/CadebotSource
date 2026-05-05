package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes15.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    private final NotNullLazyValue allDescriptors$delegate;
    private final ClassDescriptor containingClass;

    protected abstract List<FunctionDescriptor> computeDeclaredFunctions();

    protected final ClassDescriptor getContainingClass() {
        return this.containingClass;
    }

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.allDescriptors$delegate = storageManager.createLazyValue(new Function0<List<? extends DeclarationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$allDescriptors$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends DeclarationDescriptor> invoke() {
                List<FunctionDescriptor> listComputeDeclaredFunctions = this.this$0.computeDeclaredFunctions();
                return CollectionsKt.plus((Collection) listComputeDeclaredFunctions, (Iterable) this.this$0.createFakeOverrides(listComputeDeclaredFunctions));
            }
        });
    }

    private final List<DeclarationDescriptor> getAllDescriptors() {
        return (List) StorageKt.getValue(this.allDescriptors$delegate, this, (KProperty<?>) $$delegatedProperties[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return !kindFilter.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask()) ? CollectionsKt.emptyList() : getAllDescriptors();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Iterable $this$filterIsInstanceAnd$iv = getAllDescriptors();
        Collection destination$iv$iv = new SmartList();
        for (Object element$iv$iv : $this$filterIsInstanceAnd$iv) {
            if (element$iv$iv instanceof SimpleFunctionDescriptor) {
                SimpleFunctionDescriptor it = (SimpleFunctionDescriptor) element$iv$iv;
                if (Intrinsics.areEqual(it.getName(), name)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
        }
        return destination$iv$iv;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Iterable $this$filterIsInstanceAnd$iv = getAllDescriptors();
        Collection destination$iv$iv = new SmartList();
        for (Object element$iv$iv : $this$filterIsInstanceAnd$iv) {
            if (element$iv$iv instanceof PropertyDescriptor) {
                PropertyDescriptor it = (PropertyDescriptor) element$iv$iv;
                if (Intrinsics.areEqual(it.getName(), name)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
        }
        return destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeclarationDescriptor> createFakeOverrides(List<? extends FunctionDescriptor> list) {
        Iterator it;
        Iterator it2;
        List listEmptyList;
        List allSuperDescriptors;
        ArrayList answer$iv$iv$iv;
        ArrayList answer$iv$iv$iv2;
        final ArrayList result = new ArrayList(3);
        Iterable iterableMo1461getSupertypes = this.containingClass.getTypeConstructor().mo1461getSupertypes();
        Intrinsics.checkNotNullExpressionValue(iterableMo1461getSupertypes, "containingClass.typeConstructor.supertypes");
        Iterable<KotlinType> $this$flatMap$iv = iterableMo1461getSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (KotlinType it3 : $this$flatMap$iv) {
            CollectionsKt.addAll(destination$iv$iv, ResolutionScope.DefaultImpls.getContributedDescriptors$default(it3.getMemberScope(), null, null, 3, null));
        }
        Iterable $this$filterIsInstance$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof CallableMemberDescriptor) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List list$iv$iv = (List) destination$iv$iv2;
        List $this$groupBy$iv = list$iv$iv;
        Map destination$iv$iv3 = new LinkedHashMap();
        for (Object element$iv$iv2 : $this$groupBy$iv) {
            CallableMemberDescriptor it4 = (CallableMemberDescriptor) element$iv$iv2;
            Name name = it4.getName();
            Object value$iv$iv$iv = destination$iv$iv3.get(name);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv3.put(name, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            ((List) answer$iv$iv$iv2).add(element$iv$iv2);
        }
        Iterator it5 = destination$iv$iv3.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            Name name2 = (Name) entry.getKey();
            Iterable group = (List) entry.getValue();
            Iterable $this$groupBy$iv2 = group;
            Map destination$iv$iv4 = new LinkedHashMap();
            for (Object element$iv$iv3 : $this$groupBy$iv2) {
                CallableMemberDescriptor it6 = (CallableMemberDescriptor) element$iv$iv3;
                Boolean boolValueOf = Boolean.valueOf(it6 instanceof FunctionDescriptor);
                Object value$iv$iv$iv2 = destination$iv$iv4.get(boolValueOf);
                if (value$iv$iv$iv2 == null) {
                    allSuperDescriptors = list$iv$iv;
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv4.put(boolValueOf, answer$iv$iv$iv);
                } else {
                    allSuperDescriptors = list$iv$iv;
                    answer$iv$iv$iv = value$iv$iv$iv2;
                }
                ((List) answer$iv$iv$iv).add(element$iv$iv3);
                list$iv$iv = allSuperDescriptors;
            }
            List allSuperDescriptors2 = list$iv$iv;
            Iterator it7 = destination$iv$iv4.entrySet().iterator();
            while (it7.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it7.next();
                boolean isFunction = ((Boolean) entry2.getKey()).booleanValue();
                List descriptors = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.DEFAULT;
                List list2 = descriptors;
                if (isFunction) {
                    List<? extends FunctionDescriptor> $this$filter$iv = list;
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filter$iv) {
                        Iterator it8 = it7;
                        FunctionDescriptor it9 = (FunctionDescriptor) element$iv$iv4;
                        Iterator it10 = it5;
                        if (Intrinsics.areEqual(it9.getName(), name2)) {
                            destination$iv$iv5.add(element$iv$iv4);
                        }
                        it7 = it8;
                        it5 = it10;
                    }
                    it = it7;
                    it2 = it5;
                    listEmptyList = (List) destination$iv$iv5;
                } else {
                    it = it7;
                    it2 = it5;
                    listEmptyList = CollectionsKt.emptyList();
                }
                overridingUtil.generateOverridesInFunctionGroup(name2, list2, listEmptyList, this.containingClass, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope.createFakeOverrides.4
                    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                    public void addFakeOverride(CallableMemberDescriptor fakeOverride) {
                        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                        OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, null);
                        result.add(fakeOverride);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                    protected void conflict(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                        throw new IllegalStateException(("Conflict in scope of " + this.getContainingClass() + ": " + fromSuper + " vs " + fromCurrent).toString());
                    }
                });
                it7 = it;
                it5 = it2;
            }
            list$iv$iv = allSuperDescriptors2;
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(result);
    }
}
