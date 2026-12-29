package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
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

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J)\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001b\u0002\b#¢\u0006\u0002\b\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\u0002\b'Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "", "data", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeDto;", "meta", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "<init>", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Ljava/util/List;", "getMeta", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesMetaDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiAccountChangesDto {
    private final List<ApiAccountChangeDto> data;
    private final ApiAccountChangesMetaDto meta;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(ApiAccountChangeDto$$serializer.INSTANCE);
    }), null};

    private List<ApiAccountChangeDto> component1() {
        return this.data;
    }

    private ApiAccountChangesMetaDto component2() {
        return this.meta;
    }

    private static ApiAccountChangesDto copy(List<ApiAccountChangeDto> data, ApiAccountChangesMetaDto meta) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new ApiAccountChangesDto(data, meta);
    }

    public final String toString() {
        return "ApiAccountChangesDto(data=" + this.data + ", meta=" + this.meta + ")";
    }

    public final int hashCode() {
        return (this.data.hashCode() * 31) + this.meta.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangesDto)) {
            return false;
        }
        ApiAccountChangesDto apiAccountChangesDto = (ApiAccountChangesDto) other;
        return Intrinsics.areEqual(this.data, apiAccountChangesDto.data) && Intrinsics.areEqual(this.meta, apiAccountChangesDto.meta);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangesDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiAccountChangesDto> serializer() {
            return ApiAccountChangesDto$$serializer.INSTANCE;
        }
    }

    private ApiAccountChangesDto(List<ApiAccountChangeDto> list, ApiAccountChangesMetaDto meta) {
        Intrinsics.checkNotNullParameter(list, "data");
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.data = list;
        this.meta = meta;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangesDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.data, CollectionsKt.emptyList());
        if (z) {
            output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy) lazyArr[0].getValue(), self.data);
        }
        output.encodeSerializableElement(serialDesc, 1, ApiAccountChangesMetaDto$$serializer.INSTANCE, self.meta);
    }

    public /* synthetic */ ApiAccountChangesDto(int seen0, List data, ApiAccountChangesMetaDto meta) {
        if (2 != (2 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 2, ApiAccountChangesDto$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.data = CollectionsKt.emptyList();
        } else {
            this.data = data;
        }
        this.meta = meta;
    }

    private /* synthetic */ ApiAccountChangesDto(List list, ApiAccountChangesMetaDto apiAccountChangesMetaDto, int i) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, apiAccountChangesMetaDto);
    }

    public final List<ApiAccountChangeDto> getData() {
        return this.data;
    }

    public final ApiAccountChangesMetaDto getMeta() {
        return this.meta;
    }

    private static /* synthetic */ ApiAccountChangesDto copy$default$6cc10703(ApiAccountChangesDto apiAccountChangesDto, List list, ApiAccountChangesMetaDto apiAccountChangesMetaDto, int i) {
        if ((i & 1) != 0) {
            list = apiAccountChangesDto.data;
        }
        if ((i & 2) != 0) {
            apiAccountChangesMetaDto = apiAccountChangesDto.meta;
        }
        List list2 = list;
        ApiAccountChangesMetaDto apiAccountChangesMetaDto2 = apiAccountChangesMetaDto;
        Intrinsics.checkNotNullParameter(list2, "data");
        Intrinsics.checkNotNullParameter(apiAccountChangesMetaDto2, "meta");
        return new ApiAccountChangesDto(list2, apiAccountChangesMetaDto2);
    }
}
