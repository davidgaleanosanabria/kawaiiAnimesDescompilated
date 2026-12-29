package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastPlaybackState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00109\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010%Jz\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010@\u001a\u00020/HÖ\u0081\u0004J\n\u0010A\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010'\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010\u0017R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010\u0017R\u0011\u0010+\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010\u0017Ê\u0001\f\bC\u0012\b\bD\u0012\u0004\b\u0003\u0010\u0002¨\u0006B"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "", "mediaKey", "", "title", "awaitingMedia", "", "phase", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "positionMs", "", "durationMs", "seekTargetMs", "volume", "", "quality", "muted", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;)V", "getMediaKey", "()Ljava/lang/String;", "getTitle", "getAwaitingMedia", "()Z", "getPhase", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "getPositionMs", "()J", "getDurationMs", "getSeekTargetMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVolume", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getQuality", "getMuted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "displayedPositionMs", "getDisplayedPositionMs", "isPlaying", "isFinished", "canStartCountdown", "getCanStartCountdown", "matchesMedia", "animeId", "", "episodeNumber", "language", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CastPlaybackState {
    private final String mediaKey;
    private final String title;
    private final boolean awaitingMedia;
    private final CastPhase phase;
    private final long positionMs;
    private final long durationMs;
    private final Long seekTargetMs;
    private final Float volume;
    private final String quality;
    private final Boolean muted;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.mediaKey;
    }

    private String component2() {
        return this.title;
    }

    private boolean component3() {
        return this.awaitingMedia;
    }

    private CastPhase component4() {
        return this.phase;
    }

    private long component5() {
        return this.positionMs;
    }

    private long component6() {
        return this.durationMs;
    }

    private Long component7() {
        return this.seekTargetMs;
    }

    private Float component8() {
        return this.volume;
    }

    private String component9() {
        return this.quality;
    }

    private Boolean component10() {
        return this.muted;
    }

    private static CastPlaybackState copy(String mediaKey, String title, boolean awaitingMedia, CastPhase phase, long positionMs, long durationMs, Long seekTargetMs, Float volume, String quality, Boolean muted) {
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new CastPlaybackState(mediaKey, title, awaitingMedia, phase, positionMs, durationMs, seekTargetMs, volume, quality, muted);
    }

    public final String toString() {
        String str = this.mediaKey;
        String str2 = this.title;
        boolean z = this.awaitingMedia;
        CastPhase castPhase = this.phase;
        long j = this.positionMs;
        long j2 = this.durationMs;
        Long l = this.seekTargetMs;
        Float f = this.volume;
        String str3 = this.quality;
        Boolean bool = this.muted;
        return "CastPlaybackState(mediaKey=" + str + ", title=" + str2 + ", awaitingMedia=" + z + ", phase=" + castPhase + ", positionMs=" + j + ", durationMs=" + str + ", seekTargetMs=" + j2 + ", volume=" + str + ", quality=" + l + ", muted=" + f + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((this.mediaKey.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.awaitingMedia)) * 31) + this.phase.hashCode()) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + (this.seekTargetMs == null ? 0 : this.seekTargetMs.hashCode())) * 31) + (this.volume == null ? 0 : this.volume.hashCode())) * 31) + (this.quality == null ? 0 : this.quality.hashCode())) * 31) + (this.muted == null ? 0 : this.muted.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastPlaybackState)) {
            return false;
        }
        CastPlaybackState castPlaybackState = (CastPlaybackState) other;
        return Intrinsics.areEqual(this.mediaKey, castPlaybackState.mediaKey) && Intrinsics.areEqual(this.title, castPlaybackState.title) && this.awaitingMedia == castPlaybackState.awaitingMedia && this.phase == castPlaybackState.phase && this.positionMs == castPlaybackState.positionMs && this.durationMs == castPlaybackState.durationMs && Intrinsics.areEqual(this.seekTargetMs, castPlaybackState.seekTargetMs) && Intrinsics.areEqual(this.volume, castPlaybackState.volume) && Intrinsics.areEqual(this.quality, castPlaybackState.quality) && Intrinsics.areEqual(this.muted, castPlaybackState.muted);
    }

    public CastPlaybackState() {
        this(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
    }

    private CastPlaybackState(String mediaKey, String title, boolean awaitingMedia, CastPhase phase, long positionMs, long durationMs, Long seekTargetMs, Float volume, String quality, Boolean muted) {
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.mediaKey = mediaKey;
        this.title = title;
        this.awaitingMedia = awaitingMedia;
        this.phase = phase;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.seekTargetMs = seekTargetMs;
        this.volume = volume;
        this.quality = quality;
        this.muted = muted;
    }

    public /* synthetic */ CastPlaybackState(String str, String str2, boolean z, CastPhase castPhase, long j, long j2, Long l, Float f, String str3, Boolean bool, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? CastPhase.IDLE : castPhase, (i & 16) != 0 ? 0L : j, 0L, (i & 64) != 0 ? null : l, null, null, null);
    }

    public final String getMediaKey() {
        return this.mediaKey;
    }

    private String getTitle() {
        return this.title;
    }

    public final boolean getAwaitingMedia() {
        return this.awaitingMedia;
    }

    public final CastPhase getPhase() {
        return this.phase;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final Long getSeekTargetMs() {
        return this.seekTargetMs;
    }

    public final Float getVolume() {
        return this.volume;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final Boolean getMuted() {
        return this.muted;
    }

    public final long getDisplayedPositionMs() {
        Long l = this.seekTargetMs;
        return l != null ? l.longValue() : this.positionMs;
    }

    public final boolean isPlaying() {
        return this.phase == CastPhase.PLAYING;
    }

    public final boolean isFinished() {
        return this.phase == CastPhase.FINISHED && this.seekTargetMs == null;
    }

    public final boolean getCanStartCountdown() {
        return isPlaying() && this.seekTargetMs == null;
    }

    public final boolean matchesMedia(int animeId, int episodeNumber, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        String expected = CastPlaybackStateKt.castMediaKey(animeId, episodeNumber, language);
        if (Intrinsics.areEqual(this.mediaKey, expected)) {
            return true;
        }
        return this.awaitingMedia && Intrinsics.areEqual(StringsKt.substringBeforeLast$default(this.mediaKey, ':', (String) null, 2, (Object) null), StringsKt.substringBeforeLast$default(expected, ':', (String) null, 2, (Object) null));
    }

    public static /* synthetic */ CastPlaybackState copy$default$6550aa16(CastPlaybackState castPlaybackState, String str, String str2, boolean z, CastPhase castPhase, long j, long j2, Long l, Float f, String str3, Boolean bool, int i) {
        if ((i & 1) != 0) {
            str = castPlaybackState.mediaKey;
        }
        if ((i & 2) != 0) {
            str2 = castPlaybackState.title;
        }
        if ((i & 4) != 0) {
            z = castPlaybackState.awaitingMedia;
        }
        if ((i & 8) != 0) {
            castPhase = castPlaybackState.phase;
        }
        if ((i & 16) != 0) {
            j = castPlaybackState.positionMs;
        }
        if ((i & 32) != 0) {
            j2 = castPlaybackState.durationMs;
        }
        if ((i & 64) != 0) {
            l = castPlaybackState.seekTargetMs;
        }
        if ((i & 128) != 0) {
            f = castPlaybackState.volume;
        }
        if ((i & 256) != 0) {
            str3 = castPlaybackState.quality;
        }
        if ((i & 512) != 0) {
            bool = castPlaybackState.muted;
        }
        String str4 = str;
        String str5 = str2;
        CastPhase castPhase2 = castPhase;
        Intrinsics.checkNotNullParameter(str4, "mediaKey");
        Intrinsics.checkNotNullParameter(str5, "title");
        Intrinsics.checkNotNullParameter(castPhase2, "phase");
        return new CastPlaybackState(str4, str5, z, castPhase2, j, j2, l, f, str3, bool);
    }
}
