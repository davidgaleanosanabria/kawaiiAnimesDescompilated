/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListDeltaDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ListItemDto$;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J)\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fH\u00d6\u0081\u0004J)\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001b\u0002\b(\u00a2\u0006\u0002\b'R0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\u00ca\u0001\u0002\b,\u00ca\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006+"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "", "added", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListItemDto;", "removed", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAdded$annotations", "()V", "getAdded", "()Ljava/util/List;", "Lkotlinx/serialization/SerialName;", "value", "a", "getRemoved$annotations", "getRemoved", "r", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ListDeltaDto {
    public static final Companion Companion = new Companion(0);
    private final List<ListItemDto> added;
    private final List<Integer> removed;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    public ListDeltaDto(List<ListItemDto> added, List<Integer> removed) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(added, (String)"added");
        Intrinsics.checkNotNullParameter(removed, (String)"removed");
        this.added = var1_1;
        this.removed = var2_2;
    }

    private /* synthetic */ ListDeltaDto(List list, List list2, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        this(list, list2);
    }

    public final List<ListItemDto> getAdded() {
        return this.added;
    }

    private static /* synthetic */ void getAdded$annotations() {
    }

    public final List<Integer> getRemoved() {
        return this.removed;
    }

    private static /* synthetic */ void getRemoved$annotations() {
    }

    private List<ListItemDto> component1() {
        return this.added;
    }

    private List<Integer> component2() {
        return this.removed;
    }

    /*
     * WARNING - void declaration
     */
    private static ListDeltaDto copy(List<ListItemDto> added, List<Integer> removed) {
        void var1_1;
        List<ListItemDto> list;
        Intrinsics.checkNotNullParameter(added, (String)"added");
        Intrinsics.checkNotNullParameter(removed, (String)"removed");
        return new ListDeltaDto(list, (List<Integer>)var1_1);
    }

    private static /* synthetic */ ListDeltaDto copy$default$2402e7be(ListDeltaDto object, List list, List list2, int n) {
        if ((n & 1) != 0) {
            list = ((ListDeltaDto)object).added;
        }
        if ((n & 2) != 0) {
            list2 = ((ListDeltaDto)object).removed;
        }
        List<ListItemDto> list3 = list;
        list = list2;
        object = list3;
        Intrinsics.checkNotNullParameter(list3, (String)"added");
        Intrinsics.checkNotNullParameter(list, (String)"removed");
        return new ListDeltaDto((List<ListItemDto>)object, list);
    }

    public final String toString() {
        return "ListDeltaDto(added=" + this.added + ", removed=" + this.removed + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.added).hashCode();
        n = n * 31 + ((Object)this.removed).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ListDeltaDto listDeltaDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListDeltaDto)) {
            return false;
        }
        listDeltaDto = listDeltaDto;
        if (!Intrinsics.areEqual(this.added, listDeltaDto.added)) {
            return false;
        }
        return Intrinsics.areEqual(this.removed, listDeltaDto.removed);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ListDeltaDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : !Intrinsics.areEqual(self.added, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.added);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual(self.removed, (Object)CollectionsKt.emptyList())) {
            ListDeltaDto listDeltaDto;
            void var2_2;
            void var1_1;
            var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)lazyArray[1].getValue(), listDeltaDto.removed);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ListDeltaDto(int seen0, List added, List removed) {
        void var3_3;
        void var1_1;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.added = (seen0 & 1) == 0 ? CollectionsKt.emptyList() : var2_2;
        if ((var1_1 & 2) == 0) {
            this.removed = CollectionsKt.emptyList();
            return;
        }
        this.removed = var3_3;
    }

    public ListDeltaDto() {
        this(null, null, 3);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[2];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ListItemDto$.serializer.INSTANCE));
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)IntSerializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ListDeltaDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ListDeltaDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

