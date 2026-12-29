/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KPerformanceEvaluation;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bJ7\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy;", "", "<init>", "()V", "GPU_BUDGET_FRACTION", "", "ALLOWED_DROP_FRACTION", "nextLowerQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "quality", "evaluate", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "framesPerSecond", "sampleDurationSeconds", "droppedFrames", "", "averageRenderTimeNs", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DDLjava/lang/Long;Ljava/lang/Long;)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAnime4KAdaptivePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime4KAdaptivePolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class Anime4KAdaptivePolicy {
    public static final Anime4KAdaptivePolicy INSTANCE = new Anime4KAdaptivePolicy();
    private static final double GPU_BUDGET_FRACTION = 0.8;
    private static final double ALLOWED_DROP_FRACTION = 0.01;
    @JvmField
    public static final int $stable;

    private Anime4KAdaptivePolicy() {
    }

    /*
     * WARNING - void declaration
     */
    public final Anime4KShaderManager.Quality nextLowerQuality(Anime4KShaderManager.Quality quality) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        switch (WhenMappings.$EnumSwitchMapping$0[var1_1.ordinal()]) {
            case 1: {
                return Anime4KShaderManager.Quality.BALANCED;
            }
            case 2: {
                return Anime4KShaderManager.Quality.FAST;
            }
            case 3: {
                return Anime4KShaderManager.Quality.PERFORMANCE;
            }
            case 4: {
                return Anime4KShaderManager.Quality.OFF;
            }
            case 5: {
                return null;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final Anime4KPerformanceEvaluation evaluate(Anime4KShaderManager.Quality quality, double framesPerSecond, double sampleDurationSeconds, Long droppedFrames, Long averageRenderTimeNs) {
        void var1_1;
        void var3_21;
        boolean bl;
        long l;
        long l2;
        double d;
        double d2;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        Double d3 = framesPerSecond;
        double it = ((Number)d3).doubleValue();
        Double d4 = Math.abs(d2) <= Double.MAX_VALUE && it > 0.0 ? d3 : null;
        double safeFps = d4 != null ? d4 : 24.0;
        Double d5 = sampleDurationSeconds;
        double it2 = ((Number)d5).doubleValue();
        Double d6 = Math.abs(d) <= Double.MAX_VALUE && it2 > 0.0 ? d5 : null;
        double safeDuration = d6 != null ? d6 : 5.0;
        long frameBudgetNs = (long)(1.0E9 / safeFps);
        long allowedDrops = RangesKt.coerceAtLeast((long)((long)Math.ceil(safeFps * safeDuration * 0.01)), (long)2L);
        Long l3 = droppedFrames;
        boolean excessiveDrops = l3 != null ? (l2 = ((Number)l3).longValue()) >= allowedDrops : false;
        Long l4 = averageRenderTimeNs;
        boolean excessiveGpuTime = l4 != null ? (l = ((Number)l4).longValue()) >= (long)((double)frameBudgetNs * 0.8) : false;
        boolean overloaded = quality != Anime4KShaderManager.Quality.OFF && (bl || var3_21 != false);
        Anime4KShaderManager.Quality quality2 = this.nextLowerQuality((Anime4KShaderManager.Quality)var1_1);
        boolean bl2 = overloaded;
        bl = overloaded;
        long l5 = allowedDrops;
        long l6 = frameBudgetNs;
        Anime4KShaderManager.Quality quality3 = bl ? quality2 : null;
        bl = bl2;
        return new Anime4KPerformanceEvaluation(bl, quality3, l6, l5);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Anime4KShaderManager.Quality.values().length];
            try {
                nArray[Anime4KShaderManager.Quality.HIGH_QUALITY.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Anime4KShaderManager.Quality.BALANCED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Anime4KShaderManager.Quality.FAST.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Anime4KShaderManager.Quality.PERFORMANCE.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Anime4KShaderManager.Quality.OFF.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

