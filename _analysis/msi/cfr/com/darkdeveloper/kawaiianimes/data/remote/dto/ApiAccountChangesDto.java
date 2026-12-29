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
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangeDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesDto$;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesMetaDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ApiAccountChangesMetaDto$;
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
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J)\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001b\u0002\b#\u00a2\u0006\u0002\b\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\u0002\b'\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "", "data", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeDto;", "meta", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "<init>", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Ljava/util/List;", "getMeta", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ApiAccountChangesDto {
    public static final Companion Companion = new Companion(0);
    private final List<ApiAccountChangeDto> data;
    private final ApiAccountChangesMetaDto meta;
    @JvmField
    private static int $stable;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private ApiAccountChangesDto(List<ApiAccountChangeDto> data, ApiAccountChangesMetaDto meta) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)meta, (String)"meta");
        this.data = var1_1;
        this.meta = var2_2;
    }

    private /* synthetic */ ApiAccountChangesDto(List list, ApiAccountChangesMetaDto apiAccountChangesMetaDto, int n) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(list, apiAccountChangesMetaDto);
    }

    public final List<ApiAccountChangeDto> getData() {
        return this.data;
    }

    public final ApiAccountChangesMetaDto getMeta() {
        return this.meta;
    }

    private List<ApiAccountChangeDto> component1() {
        return this.data;
    }

    private ApiAccountChangesMetaDto component2() {
        return this.meta;
    }

    /*
     * WARNING - void declaration
     */
    private static ApiAccountChangesDto copy(List<ApiAccountChangeDto> data, ApiAccountChangesMetaDto meta) {
        void var1_1;
        List<ApiAccountChangeDto> list;
        Intrinsics.checkNotNullParameter(data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)meta, (String)"meta");
        return new ApiAccountChangesDto(list, (ApiAccountChangesMetaDto)var1_1);
    }

    private static /* synthetic */ ApiAccountChangesDto copy$default$6cc10703(ApiAccountChangesDto object, List object2, ApiAccountChangesMetaDto apiAccountChangesMetaDto, int n) {
        if ((n & 1) != 0) {
            object2 = ((ApiAccountChangesDto)object).data;
        }
        if ((n & 2) != 0) {
            apiAccountChangesMetaDto = ((ApiAccountChangesDto)object).meta;
        }
        List<ApiAccountChangeDto> list = object2;
        object2 = apiAccountChangesMetaDto;
        object = list;
        Intrinsics.checkNotNullParameter(list, (String)"data");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"meta");
        return new ApiAccountChangesDto((List<ApiAccountChangeDto>)object, (ApiAccountChangesMetaDto)object2);
    }

    public final String toString() {
        return "ApiAccountChangesDto(data=" + this.data + ", meta=" + this.meta + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.data).hashCode();
        n = n * 31 + this.meta.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ApiAccountChangesDto apiAccountChangesDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangesDto)) {
            return false;
        }
        apiAccountChangesDto = apiAccountChangesDto;
        if (!Intrinsics.areEqual(this.data, apiAccountChangesDto.data)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.meta, (Object)apiAccountChangesDto.meta);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangesDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ApiAccountChangesDto apiAccountChangesDto;
        void var2_2;
        void var1_1;
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : !Intrinsics.areEqual(self.data, (Object)CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.data);
        }
        var1_1.encodeSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)ApiAccountChangesMetaDto$.serializer.INSTANCE, (Object)apiAccountChangesDto.meta);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ApiAccountChangesDto(int seen0, List data, ApiAccountChangesMetaDto meta) {
        void var3_3;
        void var2_2;
        void var1_1;
        if (2 != (2 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)2, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.data = (var1_1 & 1) == 0 ? CollectionsKt.emptyList() : var2_2;
        this.meta = var3_3;
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[2];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)ApiAccountChangeDto$.serializer.INSTANCE));
        lazyArray2[1] = null;
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<ApiAccountChangesDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

