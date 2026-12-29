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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001b\u0002\b&¢\u0006\u0002\b%R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000fÊ\u0001\u0002\b*Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006)"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "", "animeId", "", "deletedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId$annotations", "()V", "getAnimeId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "anime_id", "getDeletedAt$annotations", "getDeletedAt", "deleted_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiProgressDeletionDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String animeId;
    private final String deletedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private static /* synthetic */ void getDeletedAt$annotations() {
    }

    private String component1() {
        return this.animeId;
    }

    private String component2() {
        return this.deletedAt;
    }

    private static ApiProgressDeletionDto copy(String animeId, String deletedAt) {
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(deletedAt, "deletedAt");
        return new ApiProgressDeletionDto(animeId, deletedAt);
    }

    public final String toString() {
        return "ApiProgressDeletionDto(animeId=" + this.animeId + ", deletedAt=" + this.deletedAt + ")";
    }

    public final int hashCode() {
        return (this.animeId.hashCode() * 31) + this.deletedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiProgressDeletionDto)) {
            return false;
        }
        ApiProgressDeletionDto apiProgressDeletionDto = (ApiProgressDeletionDto) other;
        return Intrinsics.areEqual(this.animeId, apiProgressDeletionDto.animeId) && Intrinsics.areEqual(this.deletedAt, apiProgressDeletionDto.deletedAt);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiProgressDeletionDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiProgressDeletionDto> serializer() {
            return ApiProgressDeletionDto$$serializer.INSTANCE;
        }
    }

    private ApiProgressDeletionDto(String animeId, String deletedAt) {
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(deletedAt, "deletedAt");
        this.animeId = animeId;
        this.deletedAt = deletedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiProgressDeletionDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.animeId);
        output.encodeStringElement(serialDesc, 1, self.deletedAt);
    }

    public /* synthetic */ ApiProgressDeletionDto(int seen0, String animeId, String deletedAt) {
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ApiProgressDeletionDto$$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = animeId;
        this.deletedAt = deletedAt;
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    public final String getDeletedAt() {
        return this.deletedAt;
    }

    private static /* synthetic */ ApiProgressDeletionDto copy$default$50ba3e30(ApiProgressDeletionDto apiProgressDeletionDto, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = apiProgressDeletionDto.animeId;
        }
        if ((i & 2) != 0) {
            str2 = apiProgressDeletionDto.deletedAt;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "animeId");
        Intrinsics.checkNotNullParameter(str4, "deletedAt");
        return new ApiProgressDeletionDto(str3, str4);
    }
}
