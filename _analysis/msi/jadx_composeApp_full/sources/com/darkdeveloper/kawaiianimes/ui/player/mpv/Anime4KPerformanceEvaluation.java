package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: Anime4KAdaptivePolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "", "overloaded", "", "nextQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "frameBudgetNs", "", "allowedDroppedFrames", "<init>", "(ZLcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;JJ)V", "getOverloaded", "()Z", "getNextQuality", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "getFrameBudgetNs", "()J", "getAllowedDroppedFrames", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Anime4KPerformanceEvaluation {
    private final boolean overloaded;
    private final Anime4KShaderManager.Quality nextQuality;
    private final long frameBudgetNs;
    private final long allowedDroppedFrames;

    @JvmField
    public static final int $stable = 0;

    public final boolean component1() {
        return this.overloaded;
    }

    public final Anime4KShaderManager.Quality component2() {
        return this.nextQuality;
    }

    public final long component3() {
        return this.frameBudgetNs;
    }

    public final long component4() {
        return this.allowedDroppedFrames;
    }

    public final Anime4KPerformanceEvaluation copy(boolean overloaded, Anime4KShaderManager.Quality nextQuality, long frameBudgetNs, long allowedDroppedFrames) {
        return new Anime4KPerformanceEvaluation(overloaded, nextQuality, frameBudgetNs, allowedDroppedFrames);
    }

    public static /* synthetic */ Anime4KPerformanceEvaluation copy$default(Anime4KPerformanceEvaluation anime4KPerformanceEvaluation, boolean z, Anime4KShaderManager.Quality quality, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = anime4KPerformanceEvaluation.overloaded;
        }
        if ((i & 2) != 0) {
            quality = anime4KPerformanceEvaluation.nextQuality;
        }
        if ((i & 4) != 0) {
            j = anime4KPerformanceEvaluation.frameBudgetNs;
        }
        if ((i & 8) != 0) {
            j2 = anime4KPerformanceEvaluation.allowedDroppedFrames;
        }
        return anime4KPerformanceEvaluation.copy(z, quality, j, j2);
    }

    public final String toString() {
        boolean z = this.overloaded;
        Anime4KShaderManager.Quality quality = this.nextQuality;
        long j = this.frameBudgetNs;
        long j2 = this.allowedDroppedFrames;
        return "Anime4KPerformanceEvaluation(overloaded=" + z + ", nextQuality=" + quality + ", frameBudgetNs=" + j + ", allowedDroppedFrames=" + z + ")";
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.overloaded) * 31) + (this.nextQuality == null ? 0 : this.nextQuality.hashCode())) * 31) + Long.hashCode(this.frameBudgetNs)) * 31) + Long.hashCode(this.allowedDroppedFrames);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime4KPerformanceEvaluation)) {
            return false;
        }
        Anime4KPerformanceEvaluation anime4KPerformanceEvaluation = (Anime4KPerformanceEvaluation) other;
        return this.overloaded == anime4KPerformanceEvaluation.overloaded && this.nextQuality == anime4KPerformanceEvaluation.nextQuality && this.frameBudgetNs == anime4KPerformanceEvaluation.frameBudgetNs && this.allowedDroppedFrames == anime4KPerformanceEvaluation.allowedDroppedFrames;
    }

    public Anime4KPerformanceEvaluation(boolean overloaded, Anime4KShaderManager.Quality nextQuality, long frameBudgetNs, long allowedDroppedFrames) {
        this.overloaded = overloaded;
        this.nextQuality = nextQuality;
        this.frameBudgetNs = frameBudgetNs;
        this.allowedDroppedFrames = allowedDroppedFrames;
    }

    public final boolean getOverloaded() {
        return this.overloaded;
    }

    public final Anime4KShaderManager.Quality getNextQuality() {
        return this.nextQuality;
    }

    public final long getFrameBudgetNs() {
        return this.frameBudgetNs;
    }

    public final long getAllowedDroppedFrames() {
        return this.allowedDroppedFrames;
    }
}
