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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002=>B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003JE\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0006HÖ\u0081\u0004J)\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001b\u0002\b<¢\u0006\u0002\b;R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R*\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001f¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001eR*\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\"R*\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004r\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(Ê\u0001\u0002\b@Ê\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0002¨\u0006?"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto;", "", "episodeId", "", "animeId", "episodeNumber", "", "positionMs", "", "durationMs", "completed", "", "<init>", "(IILjava/lang/String;JJZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;JJZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId$annotations", "()V", "getEpisodeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "episode_id", "getAnimeId$annotations", "getAnimeId", "anime_id", "getEpisodeNumber$annotations", "getEpisodeNumber", "()Ljava/lang/String;", "episode_number", "getPositionMs$annotations", "getPositionMs", "()J", "position_ms", "getDurationMs$annotations", "getDurationMs", "duration_ms", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ApiRestoreProgressDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int episodeId;
    private final int animeId;
    private final String episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;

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

    private int component1() {
        return this.episodeId;
    }

    private int component2() {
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

    private static ApiRestoreProgressDto copy(int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        Intrinsics.checkNotNullParameter(episodeNumber, "episodeNumber");
        return new ApiRestoreProgressDto(episodeId, animeId, episodeNumber, positionMs, durationMs, completed);
    }

    public final String toString() {
        int i = this.episodeId;
        int i2 = this.animeId;
        String str = this.episodeNumber;
        long j = this.positionMs;
        long j2 = this.durationMs;
        boolean z = this.completed;
        return "ApiRestoreProgressDto(episodeId=" + i + ", animeId=" + i2 + ", episodeNumber=" + str + ", positionMs=" + j + ", durationMs=" + i + ", completed=" + j2 + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.episodeId) * 31) + Integer.hashCode(this.animeId)) * 31) + this.episodeNumber.hashCode()) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Boolean.hashCode(this.completed);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRestoreProgressDto)) {
            return false;
        }
        ApiRestoreProgressDto apiRestoreProgressDto = (ApiRestoreProgressDto) other;
        return this.episodeId == apiRestoreProgressDto.episodeId && this.animeId == apiRestoreProgressDto.animeId && Intrinsics.areEqual(this.episodeNumber, apiRestoreProgressDto.episodeNumber) && this.positionMs == apiRestoreProgressDto.positionMs && this.durationMs == apiRestoreProgressDto.durationMs && this.completed == apiRestoreProgressDto.completed;
    }

    /* JADX INFO: compiled from: ApiV2Dtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ApiRestoreProgressDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApiRestoreProgressDto> serializer() {
            return ApiRestoreProgressDto$$serializer.INSTANCE;
        }
    }

    public ApiRestoreProgressDto(int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        Intrinsics.checkNotNullParameter(episodeNumber, "episodeNumber");
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ApiRestoreProgressDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.episodeId);
        output.encodeIntElement(serialDesc, 1, self.animeId);
        output.encodeStringElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        output.encodeBooleanElement(serialDesc, 5, self.completed);
    }

    public /* synthetic */ ApiRestoreProgressDto(int seen0, int episodeId, int animeId, String episodeNumber, long positionMs, long durationMs, boolean completed) {
        if (63 != (63 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 63, ApiRestoreProgressDto$$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
    }

    private int getEpisodeId() {
        return this.episodeId;
    }

    private int getAnimeId() {
        return this.animeId;
    }

    private String getEpisodeNumber() {
        return this.episodeNumber;
    }

    private long getPositionMs() {
        return this.positionMs;
    }

    private long getDurationMs() {
        return this.durationMs;
    }

    private boolean getCompleted() {
        return this.completed;
    }

    private static /* synthetic */ ApiRestoreProgressDto copy$default$72dbef2c(ApiRestoreProgressDto apiRestoreProgressDto, int i, int i2, String str, long j, long j2, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            i = apiRestoreProgressDto.episodeId;
        }
        if ((i3 & 2) != 0) {
            i2 = apiRestoreProgressDto.animeId;
        }
        if ((i3 & 4) != 0) {
            str = apiRestoreProgressDto.episodeNumber;
        }
        if ((i3 & 8) != 0) {
            j = apiRestoreProgressDto.positionMs;
        }
        if ((i3 & 16) != 0) {
            j2 = apiRestoreProgressDto.durationMs;
        }
        if ((i3 & 32) != 0) {
            z = apiRestoreProgressDto.completed;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "episodeNumber");
        return new ApiRestoreProgressDto(i, i2, str2, j, j2, z);
    }
}
