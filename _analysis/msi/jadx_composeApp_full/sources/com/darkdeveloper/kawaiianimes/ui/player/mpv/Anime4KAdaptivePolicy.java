package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Anime4KAdaptivePolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bJ7\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy;", "", "<init>", "()V", "GPU_BUDGET_FRACTION", "", "ALLOWED_DROP_FRACTION", "nextLowerQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "quality", "evaluate", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "framesPerSecond", "sampleDurationSeconds", "droppedFrames", "", "averageRenderTimeNs", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;DDLjava/lang/Long;Ljava/lang/Long;)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KPerformanceEvaluation;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnime4KAdaptivePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime4KAdaptivePolicy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class Anime4KAdaptivePolicy {
    public static final Anime4KAdaptivePolicy INSTANCE = new Anime4KAdaptivePolicy();
    private static final double GPU_BUDGET_FRACTION = 0.8d;
    private static final double ALLOWED_DROP_FRACTION = 0.01d;

    @JvmField
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Anime4KAdaptivePolicy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KAdaptivePolicy$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Anime4KShaderManager.Quality.values().length];
            try {
                iArr[Anime4KShaderManager.Quality.HIGH_QUALITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Anime4KShaderManager.Quality.BALANCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Anime4KShaderManager.Quality.FAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Anime4KShaderManager.Quality.PERFORMANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Anime4KShaderManager.Quality.OFF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Anime4KAdaptivePolicy() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Anime4KShaderManager.Quality nextLowerQuality(Anime4KShaderManager.Quality quality) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(quality, "quality");
        switch (WhenMappings.$EnumSwitchMapping$0[quality.ordinal()]) {
            case 1:
                return Anime4KShaderManager.Quality.BALANCED;
            case 2:
                return Anime4KShaderManager.Quality.FAST;
            case 3:
                return Anime4KShaderManager.Quality.PERFORMANCE;
            case 4:
                return Anime4KShaderManager.Quality.OFF;
            case 5:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Anime4KPerformanceEvaluation evaluate(Anime4KShaderManager.Quality quality, double framesPerSecond, double sampleDurationSeconds, Long droppedFrames, Long averageRenderTimeNs) throws NoWhenBranchMatchedException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(quality, "quality");
        Double dValueOf = Double.valueOf(framesPerSecond);
        double it = dValueOf.doubleValue();
        Double d = ((Math.abs(it) > Double.MAX_VALUE ? 1 : (Math.abs(it) == Double.MAX_VALUE ? 0 : -1)) <= 0) && (it > 0.0d ? 1 : (it == 0.0d ? 0 : -1)) > 0 ? dValueOf : null;
        double safeFps = d != null ? d.doubleValue() : 24.0d;
        Double dValueOf2 = Double.valueOf(sampleDurationSeconds);
        double it2 = dValueOf2.doubleValue();
        Double d2 = ((Math.abs(it2) > Double.MAX_VALUE ? 1 : (Math.abs(it2) == Double.MAX_VALUE ? 0 : -1)) <= 0) && (it2 > 0.0d ? 1 : (it2 == 0.0d ? 0 : -1)) > 0 ? dValueOf2 : null;
        double safeDuration = d2 != null ? d2.doubleValue() : 5.0d;
        long frameBudgetNs = (long) (1.0E9d / safeFps);
        long allowedDrops = RangesKt.coerceAtLeast((long) Math.ceil(safeFps * safeDuration * ALLOWED_DROP_FRACTION), 2L);
        if (droppedFrames != null) {
            z = (droppedFrames.longValue() > allowedDrops ? 1 : (droppedFrames.longValue() == allowedDrops ? 0 : -1)) >= 0;
        } else {
            z = false;
        }
        boolean excessiveDrops = z;
        if (averageRenderTimeNs != null) {
            z2 = (averageRenderTimeNs.longValue() > ((long) (((double) frameBudgetNs) * GPU_BUDGET_FRACTION)) ? 1 : (averageRenderTimeNs.longValue() == ((long) (((double) frameBudgetNs) * GPU_BUDGET_FRACTION)) ? 0 : -1)) >= 0;
        } else {
            z2 = false;
        }
        boolean excessiveGpuTime = z2;
        boolean z3 = quality != Anime4KShaderManager.Quality.OFF && (excessiveDrops || excessiveGpuTime);
        boolean overloaded = z3;
        return new Anime4KPerformanceEvaluation(z3, overloaded ? nextLowerQuality(quality) : null, frameBudgetNs, allowedDrops);
    }
}
