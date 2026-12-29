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

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003JO\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u00107\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010:\u001a\u00020\fHÖ\u0081\u0004J)\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001b\u0002\bC¢\u0006\u0002\bBR*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001c¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R*\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001f¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R*\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\"R*\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\"R*\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(*¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010)R*\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004r\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(.¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010-Ê\u0001\u0002\bGÊ\u0001\f\bH\u0012\b\bI\u0012\u0004\b\u0003\u0010\u0002¨\u0006F"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "", "episodeId", "", "animeId", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "updatedAt", "", "<init>", "(IIIJJZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIJJZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId$annotations", "()V", "getEpisodeId", "()I", "Lkotlinx/serialization/SerialName;", "value", "eid", "getAnimeId$annotations", "getAnimeId", "aid", "getEpisodeNumber$annotations", "getEpisodeNumber", "en", "getPositionMs$annotations", "getPositionMs", "()J", "pos", "getDurationMs$annotations", "getDurationMs", "dur", "getCompleted$annotations", "getCompleted", "()Z", "cp", "getUpdatedAt$annotations", "getUpdatedAt", "()Ljava/lang/String;", "ua", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class WatchProgressDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int episodeId;
    private final int animeId;
    private final int episodeNumber;
    private final long positionMs;
    private final long durationMs;
    private final boolean completed;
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

    private static /* synthetic */ void getCompleted$annotations() {
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private int component1() {
        return this.episodeId;
    }

    private int component2() {
        return this.animeId;
    }

    private int component3() {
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
        return this.updatedAt;
    }

    private static WatchProgressDto copy(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new WatchProgressDto(episodeId, animeId, episodeNumber, positionMs, durationMs, completed, updatedAt);
    }

    public final String toString() {
        int i = this.episodeId;
        int i2 = this.animeId;
        int i3 = this.episodeNumber;
        long j = this.positionMs;
        long j2 = this.durationMs;
        boolean z = this.completed;
        String str = this.updatedAt;
        return "WatchProgressDto(episodeId=" + i + ", animeId=" + i2 + ", episodeNumber=" + i3 + ", positionMs=" + j + ", durationMs=" + i + ", completed=" + j2 + ", updatedAt=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.episodeId) * 31) + Integer.hashCode(this.animeId)) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProgressDto)) {
            return false;
        }
        WatchProgressDto watchProgressDto = (WatchProgressDto) other;
        return this.episodeId == watchProgressDto.episodeId && this.animeId == watchProgressDto.animeId && this.episodeNumber == watchProgressDto.episodeNumber && this.positionMs == watchProgressDto.positionMs && this.durationMs == watchProgressDto.durationMs && this.completed == watchProgressDto.completed && Intrinsics.areEqual(this.updatedAt, watchProgressDto.updatedAt);
    }

    /* JADX INFO: compiled from: SyncDtos.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WatchProgressDto> serializer() {
            return WatchProgressDto$$serializer.INSTANCE;
        }
    }

    public WatchProgressDto(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.completed = completed;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(WatchProgressDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.episodeId);
        output.encodeIntElement(serialDesc, 1, self.animeId);
        output.encodeIntElement(serialDesc, 2, self.episodeNumber);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 3) || self.positionMs != 0;
        if (z) {
            output.encodeLongElement(serialDesc, 3, self.positionMs);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 4) || self.durationMs != 0;
        if (z2) {
            output.encodeLongElement(serialDesc, 4, self.durationMs);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 5) || self.completed;
        if (z3) {
            output.encodeBooleanElement(serialDesc, 5, self.completed);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.updatedAt, "");
        if (z4) {
            output.encodeStringElement(serialDesc, 6, self.updatedAt);
        }
    }

    public /* synthetic */ WatchProgressDto(int seen0, int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        if (7 != (7 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, WatchProgressDto$$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        if ((seen0 & 8) == 0) {
            this.positionMs = 0L;
        } else {
            this.positionMs = positionMs;
        }
        if ((seen0 & 16) == 0) {
            this.durationMs = 0L;
        } else {
            this.durationMs = durationMs;
        }
        if ((seen0 & 32) == 0) {
            this.completed = false;
        } else {
            this.completed = completed;
        }
        if ((seen0 & 64) == 0) {
            this.updatedAt = "";
        } else {
            this.updatedAt = updatedAt;
        }
    }

    private /* synthetic */ WatchProgressDto(int i, int i2, int i3, long j, long j2, boolean z, String str, int i4) {
        this(i, i2, i3, (i4 & 8) != 0 ? 0L : j, (i4 & 16) != 0 ? 0L : j2, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? "" : str);
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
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

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ WatchProgressDto copy$default$376ea0e9(WatchProgressDto watchProgressDto, int i, int i2, int i3, long j, long j2, boolean z, String str, int i4) {
        if ((i4 & 1) != 0) {
            i = watchProgressDto.episodeId;
        }
        if ((i4 & 2) != 0) {
            i2 = watchProgressDto.animeId;
        }
        if ((i4 & 4) != 0) {
            i3 = watchProgressDto.episodeNumber;
        }
        if ((i4 & 8) != 0) {
            j = watchProgressDto.positionMs;
        }
        if ((i4 & 16) != 0) {
            j2 = watchProgressDto.durationMs;
        }
        if ((i4 & 32) != 0) {
            z = watchProgressDto.completed;
        }
        if ((i4 & 64) != 0) {
            str = watchProgressDto.updatedAt;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "updatedAt");
        return new WatchProgressDto(i, i2, i3, j, j2, z, str2);
    }
}
