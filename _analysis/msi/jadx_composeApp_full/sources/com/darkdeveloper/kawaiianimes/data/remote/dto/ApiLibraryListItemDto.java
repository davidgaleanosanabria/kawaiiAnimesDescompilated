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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\nHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001b\u0002\b,¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u000fÊ\u0001\u0002\b0Ê\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0002¨\u0006/"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "", "list", "", "animeId", "revision", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getList", "()Ljava/lang/String;", "getAnimeId$annotations", "()V", "getAnimeId", "Lkotlinx/serialization/SerialName;", "value", "anime_id", "getRevision", "getUpdatedAt$annotations", "getUpdatedAt", "updated_at", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiLibraryListItemDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String list;
    private final String animeId;
    private final String revision;
    private final String updatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private String component1() {
        return this.list;
    }

    private String component2() {
        return this.animeId;
    }

    private String component3() {
        return this.revision;
    }

    private String component4() {
        return this.updatedAt;
    }

    private static ApiLibraryListItemDto copy(String list, String animeId, String revision, String updatedAt) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new ApiLibraryListItemDto(list, animeId, revision, updatedAt);
    }

    public final String toString() {
        return "ApiLibraryListItemDto(list=" + this.list + ", animeId=" + this.animeId + ", revision=" + this.revision + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        return (((((this.list.hashCode() * 31) + this.animeId.hashCode()) * 31) + this.revision.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibraryListItemDto)) {
            return false;
        }
        ApiLibraryListItemDto apiLibraryListItemDto = (ApiLibraryListItemDto) other;
        return Intrinsics.areEqual(this.list, apiLibraryListItemDto.list) && Intrinsics.areEqual(this.animeId, apiLibraryListItemDto.animeId) && Intrinsics.areEqual(this.revision, apiLibraryListItemDto.revision) && Intrinsics.areEqual(this.updatedAt, apiLibraryListItemDto.updatedAt);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryListItemDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiLibraryListItemDto> serializer() {
            return ApiLibraryListItemDto$$serializer.INSTANCE;
        }
    }

    private ApiLibraryListItemDto(String list, String animeId, String revision, String updatedAt) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.list = list;
        this.animeId = animeId;
        this.revision = revision;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibraryListItemDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.list);
        output.encodeStringElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.revision);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.updatedAt, "");
        if (z) {
            output.encodeStringElement(serialDesc, 3, self.updatedAt);
        }
    }

    public /* synthetic */ ApiLibraryListItemDto(int seen0, String list, String animeId, String revision, String updatedAt) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ApiLibraryListItemDto$$serializer.INSTANCE.getDescriptor());
        }
        this.list = list;
        this.animeId = animeId;
        this.revision = revision;
        if ((seen0 & 8) == 0) {
            this.updatedAt = "";
        } else {
            this.updatedAt = updatedAt;
        }
    }

    private /* synthetic */ ApiLibraryListItemDto(String str, String str2, String str3, String str4, int i) {
        this(str, str2, str3, (i & 8) != 0 ? "" : str4);
    }

    public final String getList() {
        return this.list;
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    private String getRevision() {
        return this.revision;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ ApiLibraryListItemDto copy$default$4d672c92(ApiLibraryListItemDto apiLibraryListItemDto, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = apiLibraryListItemDto.list;
        }
        if ((i & 2) != 0) {
            str2 = apiLibraryListItemDto.animeId;
        }
        if ((i & 4) != 0) {
            str3 = apiLibraryListItemDto.revision;
        }
        if ((i & 8) != 0) {
            str4 = apiLibraryListItemDto.updatedAt;
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Intrinsics.checkNotNullParameter(str5, "list");
        Intrinsics.checkNotNullParameter(str6, "animeId");
        Intrinsics.checkNotNullParameter(str7, "revision");
        Intrinsics.checkNotNullParameter(str8, "updatedAt");
        return new ApiLibraryListItemDto(str5, str6, str7, str8);
    }
}
