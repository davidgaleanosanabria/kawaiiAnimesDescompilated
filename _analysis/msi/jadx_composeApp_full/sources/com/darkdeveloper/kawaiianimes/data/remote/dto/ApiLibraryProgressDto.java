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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003JY\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u00107\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004J)\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001b\u0002\bC¢\u0006\u0002\bBR*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001d¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( ¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R*\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b($¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#R*\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b('¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010#R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R*\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010\u0017Ê\u0001\u0002\bGÊ\u0001\f\bH\u0012\b\bI\u0012\u0004\b\u0003\u0010\u0002¨\u0006F"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "", "episodeId", "", "animeId", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "revision", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId$annotations", "()V", "getEpisodeId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "episode_id", "getAnimeId$annotations", "getAnimeId", "anime_id", "getEpisodeNumber$annotations", "getEpisodeNumber", "episode_number", "getPositionMs$annotations", "getPositionMs", "()J", "position_ms", "getDurationMs$annotations", "getDurationMs", "duration_ms", "getCompleted", "()Z", "getRevision", "getUpdatedAt$annotations", "getUpdatedAt", "updated_at", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiLibraryProgressDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String episodeId;
    private final String animeId;
    private final String episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;
    private final String revision;
    private final String updatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getEpisodeId$annotations() {
    }

    private static /* synthetic */ void getAnimeId$annotations() {
    }

    private static /* synthetic */ void getEpisodeNumber$annotations() {
    }

    private static /* synthetic */ void getPositionMs$annotations() {
    }

    private static /* synthetic */ void getDurationMs$annotations() {
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private String component1() {
        return this.episodeId;
    }

    private String component2() {
        return this.animeId;
    }

    private String component3() {
        return this.episodeNumber;
    }

    private long component4() {
        return this.positionMs;
    }

    private long component5() {
        return this.durationMs;
    }

    private boolean component6() {
        return this.completed;
    }

    private String component7() {
        return this.revision;
    }

    private String component8() {
        return this.updatedAt;
    }

    private static ApiLibraryProgressDto copy(String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(episodeNumber, "episodeNumber");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new ApiLibraryProgressDto(episodeId, animeId, episodeNumber, positionMs, durationMs, completed, revision, updatedAt);
    }

    public final String toString() {
        String str = this.episodeId;
        String str2 = this.animeId;
        String str3 = this.episodeNumber;
        long j = this.positionMs;
        long j2 = this.durationMs;
        boolean z = this.completed;
        String str4 = this.revision;
        String str5 = this.updatedAt;
        return "ApiLibraryProgressDto(episodeId=" + str + ", animeId=" + str2 + ", episodeNumber=" + str3 + ", positionMs=" + j + ", durationMs=" + str + ", completed=" + j2 + ", revision=" + str + ", updatedAt=" + z + ")";
    }

    public final int hashCode() {
        return (((((((((((((this.episodeId.hashCode() * 31) + this.animeId.hashCode()) * 31) + this.episodeNumber.hashCode()) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.revision.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiLibraryProgressDto)) {
            return false;
        }
        ApiLibraryProgressDto apiLibraryProgressDto = (ApiLibraryProgressDto) other;
        return Intrinsics.areEqual(this.episodeId, apiLibraryProgressDto.episodeId) && Intrinsics.areEqual(this.animeId, apiLibraryProgressDto.animeId) && Intrinsics.areEqual(this.episodeNumber, apiLibraryProgressDto.episodeNumber) && this.positionMs == apiLibraryProgressDto.positionMs && this.durationMs == apiLibraryProgressDto.durationMs && this.completed == apiLibraryProgressDto.completed && Intrinsics.areEqual(this.revision, apiLibraryProgressDto.revision) && Intrinsics.areEqual(this.updatedAt, apiLibraryProgressDto.updatedAt);
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiLibraryProgressDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiLibraryProgressDto> serializer() {
            return ApiLibraryProgressDto$$serializer.INSTANCE;
        }
    }

    private ApiLibraryProgressDto(String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(animeId, "animeId");
        Intrinsics.checkNotNullParameter(episodeNumber, "episodeNumber");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.revision = revision;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiLibraryProgressDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.episodeId);
        output.encodeStringElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        output.encodeBooleanElement(serialDesc, 5, self.completed);
        output.encodeStringElement(serialDesc, 6, self.revision);
        output.encodeStringElement(serialDesc, 7, self.updatedAt);
    }

    public /* synthetic */ ApiLibraryProgressDto(int seen0, String episodeId, String animeId, String episodeNumber, long positionMs, long durationMs, boolean completed, String revision, String updatedAt) {
        if (255 != (255 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 255, ApiLibraryProgressDto$$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.revision = revision;
        this.updatedAt = updatedAt;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final String getAnimeId() {
        return this.animeId;
    }

    public final String getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    private String getRevision() {
        return this.revision;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ ApiLibraryProgressDto copy$default$226b4d4(ApiLibraryProgressDto apiLibraryProgressDto, String str, String str2, String str3, long j, long j2, boolean z, String str4, String str5, int i) {
        if ((i & 1) != 0) {
            str = apiLibraryProgressDto.episodeId;
        }
        if ((i & 2) != 0) {
            str2 = apiLibraryProgressDto.animeId;
        }
        if ((i & 4) != 0) {
            str3 = apiLibraryProgressDto.episodeNumber;
        }
        if ((i & 8) != 0) {
            j = apiLibraryProgressDto.positionMs;
        }
        if ((i & 16) != 0) {
            j2 = apiLibraryProgressDto.durationMs;
        }
        if ((i & 32) != 0) {
            z = apiLibraryProgressDto.completed;
        }
        if ((i & 64) != 0) {
            str4 = apiLibraryProgressDto.revision;
        }
        if ((i & 128) != 0) {
            str5 = apiLibraryProgressDto.updatedAt;
        }
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        String str9 = str4;
        String str10 = str5;
        Intrinsics.checkNotNullParameter(str6, "episodeId");
        Intrinsics.checkNotNullParameter(str7, "animeId");
        Intrinsics.checkNotNullParameter(str8, "episodeNumber");
        Intrinsics.checkNotNullParameter(str9, "revision");
        Intrinsics.checkNotNullParameter(str10, "updatedAt");
        return new ApiLibraryProgressDto(str6, str7, str8, j, j2, z, str9, str10);
    }
}
