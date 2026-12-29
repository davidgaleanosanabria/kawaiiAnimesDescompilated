package com.darkdeveloper.kawaiianimes.domain.model;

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

/* JADX INFO: compiled from: Player.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/WatchProgress.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\fHÖ\u0081\u0004J)\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001b\u0002\b6¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!Ê\u0001\u0002\b:Ê\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002¨\u00069"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "", "episodeId", "", "animeId", "episodeNumber", "positionMs", "", "durationMs", "completed", "", "updatedAt", "", "<init>", "(IIIJJZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIJJZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEpisodeId", "()I", "getAnimeId", "getEpisodeNumber", "getPositionMs", "()J", "getDurationMs", "getCompleted", "()Z", "getUpdatedAt", "()Ljava/lang/String;", "progressPercent", "", "getProgressPercent", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class WatchProgress {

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
    public static final int $stable = 0;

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

    private static WatchProgress copy(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new WatchProgress(episodeId, animeId, episodeNumber, positionMs, durationMs, completed, updatedAt);
    }

    public final String toString() {
        int i = this.episodeId;
        int i2 = this.animeId;
        int i3 = this.episodeNumber;
        long j = this.positionMs;
        long j2 = this.durationMs;
        boolean z = this.completed;
        String str = this.updatedAt;
        return "WatchProgress(episodeId=" + i + ", animeId=" + i2 + ", episodeNumber=" + i3 + ", positionMs=" + j + ", durationMs=" + i + ", completed=" + j2 + ", updatedAt=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.episodeId) * 31) + Integer.hashCode(this.animeId)) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProgress)) {
            return false;
        }
        WatchProgress watchProgress = (WatchProgress) other;
        return this.episodeId == watchProgress.episodeId && this.animeId == watchProgress.animeId && this.episodeNumber == watchProgress.episodeNumber && this.positionMs == watchProgress.positionMs && this.durationMs == watchProgress.durationMs && this.completed == watchProgress.completed && Intrinsics.areEqual(this.updatedAt, watchProgress.updatedAt);
    }

    /* JADX INFO: compiled from: Player.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/WatchProgress$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WatchProgress> serializer() {
            return WatchProgress$$serializer.INSTANCE;
        }
    }

    public WatchProgress(int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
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
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(WatchProgress self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.episodeId);
        output.encodeIntElement(serialDesc, 1, self.animeId);
        output.encodeIntElement(serialDesc, 2, self.episodeNumber);
        output.encodeLongElement(serialDesc, 3, self.positionMs);
        output.encodeLongElement(serialDesc, 4, self.durationMs);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 5) || self.completed;
        if (z) {
            output.encodeBooleanElement(serialDesc, 5, self.completed);
        }
        output.encodeStringElement(serialDesc, 6, self.updatedAt);
    }

    public /* synthetic */ WatchProgress(int seen0, int episodeId, int animeId, int episodeNumber, long positionMs, long durationMs, boolean completed, String updatedAt) {
        if (95 != (95 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 95, WatchProgress$$serializer.INSTANCE.getDescriptor());
        }
        this.episodeId = episodeId;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        if ((seen0 & 32) == 0) {
            this.completed = false;
        } else {
            this.completed = completed;
        }
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ WatchProgress(int i, int i2, int i3, long j, long j2, boolean z, String str, int i4) {
        this(i, i2, i3, j, j2, (i4 & 32) != 0 ? false : z, str);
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

    public final float getProgressPercent() {
        if (this.durationMs > 0) {
            return this.positionMs / this.durationMs;
        }
        return 0.0f;
    }

    public static /* synthetic */ WatchProgress copy$default$39deb297(WatchProgress watchProgress, int i, int i2, int i3, long j, long j2, boolean z, String str, int i4) {
        if ((i4 & 1) != 0) {
            i = watchProgress.episodeId;
        }
        if ((i4 & 2) != 0) {
            i2 = watchProgress.animeId;
        }
        if ((i4 & 4) != 0) {
            i3 = watchProgress.episodeNumber;
        }
        if ((i4 & 8) != 0) {
            j = watchProgress.positionMs;
        }
        if ((i4 & 16) != 0) {
            j2 = watchProgress.durationMs;
        }
        if ((i4 & 32) != 0) {
            z = watchProgress.completed;
        }
        if ((i4 & 64) != 0) {
            str = watchProgress.updatedAt;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "updatedAt");
        return new WatchProgress(i, i2, i3, j, j2, z, str2);
    }
}
