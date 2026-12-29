package com.darkdeveloper.kawaiianimes.ui.player.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KVoPassSummary.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KVoPassSummary;", "", "passCount", "", "averageRenderTimeNs", "", "peakRenderTimeNs", "<init>", "(ILjava/lang/Long;Ljava/lang/Long;)V", "getPassCount", "()I", "getAverageRenderTimeNs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPeakRenderTimeNs", "component1", "component2", "component3", "copy", "(ILjava/lang/Long;Ljava/lang/Long;)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KVoPassSummary;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
final /* data */ class Anime4KVoPassSummary {
    private final int passCount;
    private final Long averageRenderTimeNs;
    private final Long peakRenderTimeNs;

    private int component1() {
        return this.passCount;
    }

    private Long component2() {
        return this.averageRenderTimeNs;
    }

    private Long component3() {
        return this.peakRenderTimeNs;
    }

    private static Anime4KVoPassSummary copy(int passCount, Long averageRenderTimeNs, Long peakRenderTimeNs) {
        return new Anime4KVoPassSummary(passCount, averageRenderTimeNs, peakRenderTimeNs);
    }

    public final String toString() {
        return "Anime4KVoPassSummary(passCount=" + this.passCount + ", averageRenderTimeNs=" + this.averageRenderTimeNs + ", peakRenderTimeNs=" + this.peakRenderTimeNs + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.passCount) * 31) + (this.averageRenderTimeNs == null ? 0 : this.averageRenderTimeNs.hashCode())) * 31) + (this.peakRenderTimeNs == null ? 0 : this.peakRenderTimeNs.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime4KVoPassSummary)) {
            return false;
        }
        Anime4KVoPassSummary anime4KVoPassSummary = (Anime4KVoPassSummary) other;
        return this.passCount == anime4KVoPassSummary.passCount && Intrinsics.areEqual(this.averageRenderTimeNs, anime4KVoPassSummary.averageRenderTimeNs) && Intrinsics.areEqual(this.peakRenderTimeNs, anime4KVoPassSummary.peakRenderTimeNs);
    }

    public Anime4KVoPassSummary(int passCount, Long averageRenderTimeNs, Long peakRenderTimeNs) {
        this.passCount = passCount;
        this.averageRenderTimeNs = averageRenderTimeNs;
        this.peakRenderTimeNs = peakRenderTimeNs;
    }

    public final int getPassCount() {
        return this.passCount;
    }

    public final Long getAverageRenderTimeNs() {
        return this.averageRenderTimeNs;
    }

    public final Long getPeakRenderTimeNs() {
        return this.peakRenderTimeNs;
    }

    private static /* synthetic */ Anime4KVoPassSummary copy$default$1f3ea8bd(Anime4KVoPassSummary anime4KVoPassSummary, int i, Long l, Long l2, int i2) {
        if ((i2 & 1) != 0) {
            i = anime4KVoPassSummary.passCount;
        }
        if ((i2 & 2) != 0) {
            l = anime4KVoPassSummary.averageRenderTimeNs;
        }
        if ((i2 & 4) != 0) {
            l2 = anime4KVoPassSummary.peakRenderTimeNs;
        }
        return new Anime4KVoPassSummary(i, l, l2);
    }
}
