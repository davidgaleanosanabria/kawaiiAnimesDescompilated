package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: ApiV2Dtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J)\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001b\u0002\b)¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000fÊ\u0001\u0002\b-Ê\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto;", "", "operation", "", "resource", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "recordedAt", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOperation", "()Ljava/lang/String;", "getResource", "()Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeResourceDto;", "getRecordedAt$annotations", "()V", "getRecordedAt", "Lkotlinx/serialization/SerialName;", "value", "recorded_at", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiAccountChangeAttributesDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String operation;
    private final ApiAccountChangeResourceDto resource;
    private final String recordedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getRecordedAt$annotations() {
    }

    private String component1() {
        return this.operation;
    }

    private ApiAccountChangeResourceDto component2() {
        return this.resource;
    }

    private String component3() {
        return this.recordedAt;
    }

    private static ApiAccountChangeAttributesDto copy(String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(recordedAt, "recordedAt");
        return new ApiAccountChangeAttributesDto(operation, resource, recordedAt);
    }

    public final String toString() {
        return "ApiAccountChangeAttributesDto(operation=" + this.operation + ", resource=" + this.resource + ", recordedAt=" + this.recordedAt + ")";
    }

    public final int hashCode() {
        return (((this.operation.hashCode() * 31) + this.resource.hashCode()) * 31) + this.recordedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAccountChangeAttributesDto)) {
            return false;
        }
        ApiAccountChangeAttributesDto apiAccountChangeAttributesDto = (ApiAccountChangeAttributesDto) other;
        return Intrinsics.areEqual(this.operation, apiAccountChangeAttributesDto.operation) && Intrinsics.areEqual(this.resource, apiAccountChangeAttributesDto.resource) && Intrinsics.areEqual(this.recordedAt, apiAccountChangeAttributesDto.recordedAt);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiAccountChangeAttributesDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiAccountChangeAttributesDto> serializer() {
            return ApiAccountChangeAttributesDto$$serializer.INSTANCE;
        }
    }

    private ApiAccountChangeAttributesDto(String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(recordedAt, "recordedAt");
        this.operation = operation;
        this.resource = resource;
        this.recordedAt = recordedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiAccountChangeAttributesDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.operation);
        output.encodeSerializableElement(serialDesc, 1, ApiAccountChangeResourceDto$$serializer.INSTANCE, self.resource);
        output.encodeStringElement(serialDesc, 2, self.recordedAt);
    }

    public /* synthetic */ ApiAccountChangeAttributesDto(int seen0, String operation, ApiAccountChangeResourceDto resource, String recordedAt) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ApiAccountChangeAttributesDto$$serializer.INSTANCE.getDescriptor());
        }
        this.operation = operation;
        this.resource = resource;
        this.recordedAt = recordedAt;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final ApiAccountChangeResourceDto getResource() {
        return this.resource;
    }

    public final String getRecordedAt() {
        return this.recordedAt;
    }

    private static /* synthetic */ ApiAccountChangeAttributesDto copy$default$2279537a(ApiAccountChangeAttributesDto apiAccountChangeAttributesDto, String str, ApiAccountChangeResourceDto apiAccountChangeResourceDto, String str2, int i) {
        if ((i & 1) != 0) {
            str = apiAccountChangeAttributesDto.operation;
        }
        if ((i & 2) != 0) {
            apiAccountChangeResourceDto = apiAccountChangeAttributesDto.resource;
        }
        if ((i & 4) != 0) {
            str2 = apiAccountChangeAttributesDto.recordedAt;
        }
        String str3 = str;
        ApiAccountChangeResourceDto apiAccountChangeResourceDto2 = apiAccountChangeResourceDto;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "operation");
        Intrinsics.checkNotNullParameter(apiAccountChangeResourceDto2, "resource");
        Intrinsics.checkNotNullParameter(str4, "recordedAt");
        return new ApiAccountChangeAttributesDto(str3, apiAccountChangeResourceDto2, str4);
    }
}
