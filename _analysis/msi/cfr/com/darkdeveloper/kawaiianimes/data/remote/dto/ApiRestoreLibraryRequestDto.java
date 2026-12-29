/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreLibraryRequestDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreListItemDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreListItemDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreProgressDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiRestoreProgressDto$;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J)\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J)\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001b\u0002\b\"\u00a2\u0006\u0002\b!R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00ca\u0001\u0002\b&\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreLibraryRequestDto;", "", "lists", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreListItemDto;", "progress", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLists", "()Ljava/util/List;", "getProgress", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ApiRestoreLibraryRequestDto {
    public static final Companion Companion = new Companion(0);
    private final List<ApiRestoreListItemDto> lists;
    private final List<ApiRestoreProgressDto> progress;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    public ApiRestoreLibraryRequestDto(List<ApiRestoreListItemDto> lists, List<ApiRestoreProgressDto> progress) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(lists, (String)"lists");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        this.lists = var1_1;
        this.progress = var2_2;
    }

    private List<ApiRestoreListItemDto> getLists() {
        return this.lists;
    }

    private List<ApiRestoreProgressDto> getProgress() {
        return this.progress;
    }

    private List<ApiRestoreListItemDto> component1() {
        return this.lists;
    }

    private List<ApiRestoreProgressDto> component2() {
        return this.progress;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiRestoreLibraryRequestDto copy(List<ApiRestoreListItemDto> lists, List<ApiRestoreProgressDto> progress) {
        void var1_1;
        List<ApiRestoreListItemDto> list;
        Intrinsics.checkNotNullParameter(lists, (String)"lists");
        Intrinsics.checkNotNullParameter(progress, (String)"progress");
        return new ApiRestoreLibraryRequestDto(list, (List<ApiRestoreProgressDto>)var1_1);
    }

    private static /* synthetic */ ApiRestoreLibraryRequestDto copy$default$d709eec(ApiRestoreLibraryRequestDto object, List list, List list2, int n) {
        if ((n & 1) != 0) {
            list = ((ApiRestoreLibraryRequestDto)object).lists;
        }
        if ((n & 2) != 0) {
            list2 = ((ApiRestoreLibraryRequestDto)object).progress;
        }
        List<ApiRestoreListItemDto> list3 = list;
        list = list2;
        object = list3;
        Intrinsics.checkNotNullParameter(list3, (String)"lists");
        Intrinsics.checkNotNullParameter(list, (String)"progress");
        return new ApiRestoreLibraryRequestDto((List<ApiRestoreListItemDto>)object, list);
    }

    public final String toString() {
        return "ApiRestoreLibraryRequestDto(lists=" + this.lists + ", progress=" + this.progress + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.lists).hashCode();
        n = n * 31 + ((Object)this.progress).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiRestoreLibraryRequestDto apiRestoreLibraryRequestDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRestoreLibraryRequestDto)) {
            return false;
        }
        apiRestoreLibraryRequestDto = apiRestoreLibraryRequestDto;
        if (!Intrinsics.areEqual(this.lists, apiRestoreLibraryRequestDto.lists)) {
            return false;
        }
        return Intrinsics.areEqual(this.progress, apiRestoreLibraryRequestDto.progress);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiRestoreLibraryRequestDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiRestoreLibraryRequestDto apiRestoreLibraryRequestDto;
        void var2_2;
        void var1_1;
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.lists);
        var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)lazyArray[1].getValue(), apiRestoreLibraryRequestDto.progress);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiRestoreLibraryRequestDto(int seen0, List lists, List progress) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.lists = var2_2;
        this.progress = var3_3;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[2];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiRestoreListItemDto$.serializer.INSTANCE));
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiRestoreProgressDto$.serializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreLibraryRequestDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreLibraryRequestDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiRestoreLibraryRequestDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

