package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeTable {
    private final List<ProtoBuf.Type> types;

    public TypeTable(ProtoBuf.TypeTable typeTable) {
        List<ProtoBuf.Type> list;
        TypeTable $this$types_u24lambda_u2d1;
        ProtoBuf.Type typeBuild;
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        TypeTable $this$types_u24lambda_u2d12 = this;
        List<ProtoBuf.Type> typeList = typeTable.getTypeList();
        if (typeTable.hasFirstNullable()) {
            int firstNullable = typeTable.getFirstNullable();
            Iterable typeList2 = typeTable.getTypeList();
            Intrinsics.checkNotNullExpressionValue(typeList2, "typeTable.typeList");
            Iterable $this$mapIndexed$iv = typeList2;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ProtoBuf.Type type = (ProtoBuf.Type) item$iv$iv;
                if (index$iv$iv >= firstNullable) {
                    $this$types_u24lambda_u2d1 = $this$types_u24lambda_u2d12;
                    typeBuild = type.toBuilder().setNullable(true).build();
                } else {
                    $this$types_u24lambda_u2d1 = $this$types_u24lambda_u2d12;
                    typeBuild = type;
                }
                destination$iv$iv.add(typeBuild);
                index$iv$iv = index$iv$iv2;
                $this$types_u24lambda_u2d12 = $this$types_u24lambda_u2d1;
            }
            list = (List) destination$iv$iv;
        } else {
            list = typeList;
        }
        Intrinsics.checkNotNullExpressionValue(list, "run {\n        val origin… else originalTypes\n    }");
        this.types = list;
    }

    public final ProtoBuf.Type get(int index) {
        return this.types.get(index);
    }
}
