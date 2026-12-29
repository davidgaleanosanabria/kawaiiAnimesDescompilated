/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "", "overloaded", "", "nextQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "frameBudgetNs", "", "allowedDroppedFrames", "<init>", "(ZLcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;JJ)V", "getOverloaded", "()Z", "getNextQuality", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "getFrameBudgetNs", "()J", "getAllowedDroppedFrames", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Anime4KPerformanceEvaluation {
    private final boolean overloaded;
    private final Anime4KShaderManager.Quality nextQuality;
    private final long frameBudgetNs;
    private final long allowedDroppedFrames;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public Anime4KPerformanceEvaluation(boolean overloaded, Anime4KShaderManager.Quality nextQuality, long frameBudgetNs, long allowedDroppedFrames) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.overloaded = var1_1;
        this.nextQuality = var2_2;
        this.frameBudgetNs = var3_3;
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

    /*
     * WARNING - void declaration
     */
    public final Anime4KPerformanceEvaluation copy(boolean overloaded, Anime4KShaderManager.Quality nextQuality, long frameBudgetNs, long allowedDroppedFrames) {
        void var3_3;
        void var2_2;
        void var1_1;
        return new Anime4KPerformanceEvaluation((boolean)var1_1, (Anime4KShaderManager.Quality)var2_2, (long)var3_3, allowedDroppedFrames);
    }

    public static /* synthetic */ Anime4KPerformanceEvaluation copy$default(Anime4KPerformanceEvaluation anime4KPerformanceEvaluation, boolean bl, Anime4KShaderManager.Quality quality, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = anime4KPerformanceEvaluation.overloaded;
        }
        if ((n & 2) != 0) {
            quality = anime4KPerformanceEvaluation.nextQuality;
        }
        if ((n & 4) != 0) {
            l = anime4KPerformanceEvaluation.frameBudgetNs;
        }
        if ((n & 8) != 0) {
            l2 = anime4KPerformanceEvaluation.allowedDroppedFrames;
        }
        return anime4KPerformanceEvaluation.copy(bl, quality, l, l2);
    }

    public final String toString() {
        return "Anime4KPerformanceEvaluation(overloaded=" + this.overloaded + ", nextQuality=" + this.nextQuality + ", frameBudgetNs=" + this.frameBudgetNs + ", allowedDroppedFrames=" + this.allowedDroppedFrames + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.overloaded);
        n = n * 31 + (this.nextQuality == null ? 0 : this.nextQuality.hashCode());
        n = n * 31 + Long.hashCode(this.frameBudgetNs);
        n = n * 31 + Long.hashCode(this.allowedDroppedFrames);
        return n;
    }

    public final boolean equals(Object other) {
        Anime4KPerformanceEvaluation anime4KPerformanceEvaluation;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime4KPerformanceEvaluation)) {
            return false;
        }
        anime4KPerformanceEvaluation = anime4KPerformanceEvaluation;
        if (this.overloaded != anime4KPerformanceEvaluation.overloaded) {
            return false;
        }
        if (this.nextQuality != anime4KPerformanceEvaluation.nextQuality) {
            return false;
        }
        if (this.frameBudgetNs != anime4KPerformanceEvaluation.frameBudgetNs) {
            return false;
        }
        return this.allowedDroppedFrames == anime4KPerformanceEvaluation.allowedDroppedFrames;
    }
}

