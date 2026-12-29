/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackStateKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0006H\u00c6\u0003J\t\u00105\u001a\u00020\bH\u00c6\u0003J\t\u00106\u001a\u00020\nH\u00c6\u0003J\t\u00107\u001a\u00020\nH\u00c6\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0010\u00109\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010%Jz\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010@\u001a\u00020/H\u00d6\u0081\u0004J\n\u0010A\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010'\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0011\u0010)\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0017R\u0011\u0010*\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0017R\u0011\u0010+\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0017\u00ca\u0001\f\bC\u0012\b\bD\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006B"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "", "mediaKey", "", "title", "awaitingMedia", "", "phase", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "positionMs", "", "durationMs", "seekTargetMs", "volume", "", "quality", "muted", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;)V", "getMediaKey", "()Ljava/lang/String;", "getTitle", "getAwaitingMedia", "()Z", "getPhase", "()Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;", "getPositionMs", "()J", "getDurationMs", "getSeekTargetMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVolume", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getQuality", "getMuted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "displayedPositionMs", "getDisplayedPositionMs", "isPlaying", "isFinished", "canStartCountdown", "getCanStartCountdown", "matchesMedia", "animeId", "", "episodeNumber", "language", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/darkdeveloper/kawaiianimes/domain/cast/CastPhase;JJLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CastPlaybackState {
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
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private CastPlaybackState(String mediaKey, String title, boolean awaitingMedia, CastPhase phase, long positionMs, long durationMs, Long seekTargetMs, Float volume, String quality, Boolean muted) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)mediaKey, (String)"mediaKey");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)((Object)phase), (String)"phase");
        this.mediaKey = var1_1;
        this.title = var2_2;
        this.awaitingMedia = var3_3;
        this.phase = phase;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.seekTargetMs = seekTargetMs;
        this.volume = volume;
        this.quality = quality;
        this.muted = muted;
    }

    public /* synthetic */ CastPlaybackState(String string2, String string3, boolean bl, CastPhase castPhase, long l, long l2, Long l3, Float f, String string4, Boolean bl2, int n) {
        if ((n & 1) != 0) {
            string2 = "";
        }
        if ((n & 2) != 0) {
            string3 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            castPhase = CastPhase.IDLE;
        }
        if ((n & 0x10) != 0) {
            l = 0L;
        }
        if ((n & 0x40) != 0) {
            l3 = null;
        }
        this(string2, string3, bl, castPhase, l, 0L, l3, null, null, null);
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
        if (l != null) {
            return l;
        }
        return this.positionMs;
    }

    public final boolean isPlaying() {
        return this.phase == CastPhase.PLAYING;
    }

    public final boolean isFinished() {
        return this.phase == CastPhase.FINISHED && this.seekTargetMs == null;
    }

    public final boolean getCanStartCountdown() {
        return this.isPlaying() && this.seekTargetMs == null;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean matchesMedia(int animeId, int episodeNumber, String language) {
        void var1_2;
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        String expected = CastPlaybackStateKt.castMediaKey(animeId, (int)var2_3, (String)var3_4);
        return Intrinsics.areEqual((Object)this.mediaKey, (Object)expected) || this.awaitingMedia && Intrinsics.areEqual((Object)StringsKt.substringBeforeLast$default((String)this.mediaKey, (char)':', null, (int)2, null), (Object)StringsKt.substringBeforeLast$default((String)var1_2, (char)':', null, (int)2, null));
    }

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

    /*
     * WARNING - void declaration
     */
    private static CastPlaybackState copy(String mediaKey, String title, boolean awaitingMedia, CastPhase phase, long positionMs, long durationMs, Long seekTargetMs, Float volume, String quality, Boolean muted) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)mediaKey, (String)"mediaKey");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)((Object)phase), (String)"phase");
        return new CastPlaybackState(string2, (String)var1_1, (boolean)var2_2, (CastPhase)var3_3, positionMs, durationMs, seekTargetMs, volume, quality, muted);
    }

    public static /* synthetic */ CastPlaybackState copy$default$6550aa16(CastPlaybackState object, String string2, String string3, boolean bl, CastPhase object2, long l, long l2, Long l3, Float f, String string4, Boolean bl2, int n) {
        if ((n & 1) != 0) {
            string2 = ((CastPlaybackState)object).mediaKey;
        }
        if ((n & 2) != 0) {
            string3 = ((CastPlaybackState)object).title;
        }
        if ((n & 4) != 0) {
            bl = ((CastPlaybackState)object).awaitingMedia;
        }
        if ((n & 8) != 0) {
            object2 = ((CastPlaybackState)object).phase;
        }
        if ((n & 0x10) != 0) {
            l = ((CastPlaybackState)object).positionMs;
        }
        if ((n & 0x20) != 0) {
            l2 = ((CastPlaybackState)object).durationMs;
        }
        if ((n & 0x40) != 0) {
            l3 = ((CastPlaybackState)object).seekTargetMs;
        }
        if ((n & 0x80) != 0) {
            f = ((CastPlaybackState)object).volume;
        }
        if ((n & 0x100) != 0) {
            string4 = ((CastPlaybackState)object).quality;
        }
        if ((n & 0x200) != 0) {
            bl2 = ((CastPlaybackState)object).muted;
        }
        String string5 = string2;
        CastPhase castPhase = object2;
        Boolean bl3 = bl2;
        String string6 = string4;
        Float f2 = f;
        object2 = l3;
        long l4 = l2;
        long l5 = l;
        CastPhase castPhase2 = castPhase;
        boolean bl4 = bl;
        string2 = string3;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"mediaKey");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
        Intrinsics.checkNotNullParameter((Object)((Object)castPhase2), (String)"phase");
        return new CastPlaybackState((String)object, string2, bl4, castPhase2, l5, l4, (Long)object2, f2, string6, bl3);
    }

    public final String toString() {
        return "CastPlaybackState(mediaKey=" + this.mediaKey + ", title=" + this.title + ", awaitingMedia=" + this.awaitingMedia + ", phase=" + this.phase + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", seekTargetMs=" + this.seekTargetMs + ", volume=" + this.volume + ", quality=" + this.quality + ", muted=" + this.muted + ")";
    }

    public final int hashCode() {
        int n = this.mediaKey.hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + Boolean.hashCode(this.awaitingMedia);
        n = n * 31 + this.phase.hashCode();
        n = n * 31 + Long.hashCode(this.positionMs);
        n = n * 31 + Long.hashCode(this.durationMs);
        n = n * 31 + (this.seekTargetMs == null ? 0 : ((Object)this.seekTargetMs).hashCode());
        n = n * 31 + (this.volume == null ? 0 : ((Object)this.volume).hashCode());
        n = n * 31 + (this.quality == null ? 0 : this.quality.hashCode());
        n = n * 31 + (this.muted == null ? 0 : ((Object)this.muted).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        CastPlaybackState castPlaybackState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastPlaybackState)) {
            return false;
        }
        castPlaybackState = castPlaybackState;
        if (!Intrinsics.areEqual((Object)this.mediaKey, (Object)castPlaybackState.mediaKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)castPlaybackState.title)) {
            return false;
        }
        if (this.awaitingMedia != castPlaybackState.awaitingMedia) {
            return false;
        }
        if (this.phase != castPlaybackState.phase) {
            return false;
        }
        if (this.positionMs != castPlaybackState.positionMs) {
            return false;
        }
        if (this.durationMs != castPlaybackState.durationMs) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.seekTargetMs, (Object)castPlaybackState.seekTargetMs)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.volume, (Object)castPlaybackState.volume)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.quality, (Object)castPlaybackState.quality)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.muted, (Object)castPlaybackState.muted);
    }

    public CastPlaybackState() {
        this(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
    }
}

