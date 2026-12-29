package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "", "quality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "fps", "", "droppedFrames", "", "averageRenderTimeNs", "peakRenderTimeNs", "passCount", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)V", "getQuality", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "getFps", "()D", "getDroppedFrames", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAverageRenderTimeNs", "getPeakRenderTimeNs", "getPassCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Anime4KMeasuredPerformance {
    private final Anime4KShaderManager.Quality quality;
    private final double fps;
    private final Long droppedFrames;
    private final Long averageRenderTimeNs;
    private final Long peakRenderTimeNs;
    private final int passCount;

    @JvmField
    private static int $stable;

    private Anime4KShaderManager.Quality component1() {
        return this.quality;
    }

    private double component2() {
        return this.fps;
    }

    private Long component3() {
        return this.droppedFrames;
    }

    private Long component4() {
        return this.averageRenderTimeNs;
    }

    private Long component5() {
        return this.peakRenderTimeNs;
    }

    private int component6() {
        return this.passCount;
    }

    private static Anime4KMeasuredPerformance copy(Anime4KShaderManager.Quality quality, double fps, Long droppedFrames, Long averageRenderTimeNs, Long peakRenderTimeNs, int passCount) {
        Intrinsics.checkNotNullParameter(quality, "quality");
        return new Anime4KMeasuredPerformance(quality, fps, droppedFrames, averageRenderTimeNs, peakRenderTimeNs, passCount);
    }

    public final String toString() {
        Anime4KShaderManager.Quality quality = this.quality;
        double d = this.fps;
        Long l = this.droppedFrames;
        Long l2 = this.averageRenderTimeNs;
        Long l3 = this.peakRenderTimeNs;
        int i = this.passCount;
        return "Anime4KMeasuredPerformance(quality=" + quality + ", fps=" + d + ", droppedFrames=" + quality + ", averageRenderTimeNs=" + l + ", peakRenderTimeNs=" + l2 + ", passCount=" + l3 + ")";
    }

    public final int hashCode() {
        return (((((((((this.quality.hashCode() * 31) + Double.hashCode(this.fps)) * 31) + (this.droppedFrames == null ? 0 : this.droppedFrames.hashCode())) * 31) + (this.averageRenderTimeNs == null ? 0 : this.averageRenderTimeNs.hashCode())) * 31) + (this.peakRenderTimeNs == null ? 0 : this.peakRenderTimeNs.hashCode())) * 31) + Integer.hashCode(this.passCount);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime4KMeasuredPerformance)) {
            return false;
        }
        Anime4KMeasuredPerformance anime4KMeasuredPerformance = (Anime4KMeasuredPerformance) other;
        return this.quality == anime4KMeasuredPerformance.quality && Double.compare(this.fps, anime4KMeasuredPerformance.fps) == 0 && Intrinsics.areEqual(this.droppedFrames, anime4KMeasuredPerformance.droppedFrames) && Intrinsics.areEqual(this.averageRenderTimeNs, anime4KMeasuredPerformance.averageRenderTimeNs) && Intrinsics.areEqual(this.peakRenderTimeNs, anime4KMeasuredPerformance.peakRenderTimeNs) && this.passCount == anime4KMeasuredPerformance.passCount;
    }

    public Anime4KMeasuredPerformance(Anime4KShaderManager.Quality quality, double fps, Long droppedFrames, Long averageRenderTimeNs, Long peakRenderTimeNs, int passCount) {
        Intrinsics.checkNotNullParameter(quality, "quality");
        this.quality = quality;
        this.fps = fps;
        this.droppedFrames = droppedFrames;
        this.averageRenderTimeNs = averageRenderTimeNs;
        this.peakRenderTimeNs = peakRenderTimeNs;
        this.passCount = passCount;
    }

    private Anime4KShaderManager.Quality getQuality() {
        return this.quality;
    }

    public final double getFps() {
        return this.fps;
    }

    public final Long getDroppedFrames() {
        return this.droppedFrames;
    }

    public final Long getAverageRenderTimeNs() {
        return this.averageRenderTimeNs;
    }

    public final Long getPeakRenderTimeNs() {
        return this.peakRenderTimeNs;
    }

    public final int getPassCount() {
        return this.passCount;
    }

    private static /* synthetic */ Anime4KMeasuredPerformance copy$default$1f56cf03(Anime4KMeasuredPerformance anime4KMeasuredPerformance, Anime4KShaderManager.Quality quality, double d, Long l, Long l2, Long l3, int i, int i2) {
        if ((i2 & 1) != 0) {
            quality = anime4KMeasuredPerformance.quality;
        }
        if ((i2 & 2) != 0) {
            d = anime4KMeasuredPerformance.fps;
        }
        if ((i2 & 4) != 0) {
            l = anime4KMeasuredPerformance.droppedFrames;
        }
        if ((i2 & 8) != 0) {
            l2 = anime4KMeasuredPerformance.averageRenderTimeNs;
        }
        if ((i2 & 16) != 0) {
            l3 = anime4KMeasuredPerformance.peakRenderTimeNs;
        }
        if ((i2 & 32) != 0) {
            i = anime4KMeasuredPerformance.passCount;
        }
        Anime4KShaderManager.Quality quality2 = quality;
        Intrinsics.checkNotNullParameter(quality2, "quality");
        return new Anime4KMeasuredPerformance(quality2, d, l, l2, l3, i);
    }
}
