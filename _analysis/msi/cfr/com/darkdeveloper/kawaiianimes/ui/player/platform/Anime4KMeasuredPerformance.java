/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u000bH\u00c6\u0003JP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010$\u001a\u00020\u000bH\u00d6\u0081\u0004J\n\u0010%\u001a\u00020&H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "", "quality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "fps", "", "droppedFrames", "", "averageRenderTimeNs", "peakRenderTimeNs", "passCount", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)V", "getQuality", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "getFps", "()D", "getDroppedFrames", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAverageRenderTimeNs", "getPeakRenderTimeNs", "getPassCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Anime4KMeasuredPerformance {
    private final Anime4KShaderManager.Quality quality;
    private final double fps;
    private final Long droppedFrames;
    private final Long averageRenderTimeNs;
    private final Long peakRenderTimeNs;
    private final int passCount;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public Anime4KMeasuredPerformance(Anime4KShaderManager.Quality quality, double fps, Long droppedFrames, Long averageRenderTimeNs, Long peakRenderTimeNs, int passCount) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        this.quality = var1_1;
        this.fps = var2_2;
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

    /*
     * WARNING - void declaration
     */
    private static Anime4KMeasuredPerformance copy(Anime4KShaderManager.Quality quality, double fps, Long droppedFrames, Long averageRenderTimeNs, Long peakRenderTimeNs, int passCount) {
        void var3_2;
        void var1_1;
        Anime4KShaderManager.Quality quality2;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        return new Anime4KMeasuredPerformance(quality2, (double)var1_1, (Long)var3_2, averageRenderTimeNs, peakRenderTimeNs, passCount);
    }

    private static /* synthetic */ Anime4KMeasuredPerformance copy$default$1f56cf03(Anime4KMeasuredPerformance object, Anime4KShaderManager.Quality object2, double d, Long l, Long l2, Long l3, int n, int n2) {
        if ((n2 & 1) != 0) {
            object2 = object.quality;
        }
        if ((n2 & 2) != 0) {
            d = object.fps;
        }
        if ((n2 & 4) != 0) {
            l = object.droppedFrames;
        }
        if ((n2 & 8) != 0) {
            l2 = object.averageRenderTimeNs;
        }
        if ((n2 & 0x10) != 0) {
            l3 = object.peakRenderTimeNs;
        }
        if ((n2 & 0x20) != 0) {
            n = object.passCount;
        }
        Anime4KShaderManager.Quality quality = object2;
        int n3 = n;
        Long l4 = l3;
        Long l5 = l2;
        object2 = l;
        double d2 = d;
        object = quality;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        return new Anime4KMeasuredPerformance((Anime4KShaderManager.Quality)((Object)object), d2, (Long)object2, l5, l4, n3);
    }

    public final String toString() {
        return "Anime4KMeasuredPerformance(quality=" + this.quality + ", fps=" + this.fps + ", droppedFrames=" + this.droppedFrames + ", averageRenderTimeNs=" + this.averageRenderTimeNs + ", peakRenderTimeNs=" + this.peakRenderTimeNs + ", passCount=" + this.passCount + ")";
    }

    public final int hashCode() {
        int n = this.quality.hashCode();
        n = n * 31 + Double.hashCode(this.fps);
        n = n * 31 + (this.droppedFrames == null ? 0 : ((Object)this.droppedFrames).hashCode());
        n = n * 31 + (this.averageRenderTimeNs == null ? 0 : ((Object)this.averageRenderTimeNs).hashCode());
        n = n * 31 + (this.peakRenderTimeNs == null ? 0 : ((Object)this.peakRenderTimeNs).hashCode());
        n = n * 31 + Integer.hashCode(this.passCount);
        return n;
    }

    public final boolean equals(Object other) {
        Anime4KMeasuredPerformance anime4KMeasuredPerformance;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime4KMeasuredPerformance)) {
            return false;
        }
        anime4KMeasuredPerformance = anime4KMeasuredPerformance;
        if (this.quality != anime4KMeasuredPerformance.quality) {
            return false;
        }
        if (Double.compare(this.fps, anime4KMeasuredPerformance.fps) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.droppedFrames, (Object)anime4KMeasuredPerformance.droppedFrames)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.averageRenderTimeNs, (Object)anime4KMeasuredPerformance.averageRenderTimeNs)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.peakRenderTimeNs, (Object)anime4KMeasuredPerformance.peakRenderTimeNs)) {
            return false;
        }
        return this.passCount == anime4KMeasuredPerformance.passCount;
    }
}

