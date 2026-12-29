/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.DpKt
 *  androidx.compose.ui.unit.DpSize
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptiveLayoutInfo;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.AppFormFactor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2={"TABLET_MIN_SIDE_DP", "", "LARGE_DEVICE_MIN_DP", "PHONE_NAVIGATION_LABELS_MIN_WIDTH_DP", "LocalAdaptiveWindowSize", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/DpSize;", "getLocalAdaptiveWindowSize", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "calculateAdaptiveLayoutInfo", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "widthDp", "heightDp", "platform", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptivePlatform;", "isTabletop", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/DimensKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,458:1\n154#2:459\n*S KotlinDebug\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/DimensKt\n*L\n78#1:459\n*E\n"})
public final class DimensKt {
    private static final float TABLET_MIN_SIDE_DP = 600.0f;
    private static final float LARGE_DEVICE_MIN_DP = 900.0f;
    private static final float PHONE_NAVIGATION_LABELS_MIN_WIDTH_DP = 300.0f;
    private static final ProvidableCompositionLocal<DpSize> LocalAdaptiveWindowSize = CompositionLocalKt.compositionLocalOf$default(null, DimensKt::LocalAdaptiveWindowSize$lambda$0, (int)1, null);

    public static final ProvidableCompositionLocal<DpSize> getLocalAdaptiveWindowSize() {
        return LocalAdaptiveWindowSize;
    }

    /*
     * WARNING - void declaration
     */
    public static final AdaptiveLayoutInfo calculateAdaptiveLayoutInfo(float widthDp, float heightDp, AdaptivePlatform platform, boolean isTabletop) {
        void var3_3;
        void var2_2;
        void var1_1;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter((Object)((Object)platform), (String)"platform");
        float safeWidth = RangesKt.coerceAtLeast((float)widthDp, (float)0.0f);
        float safeHeight = RangesKt.coerceAtLeast((float)heightDp, (float)0.0f);
        int widthLevel = safeWidth >= 840.0f ? 2 : (safeWidth >= 600.0f ? 1 : 0);
        float shortestSide = Math.min(safeWidth, safeHeight);
        int deviceLevel = f2 >= 900.0f ? 2 : (shortestSide >= 600.0f ? 1 : 0);
        AppFormFactor formFactor = switch (WhenMappings.$EnumSwitchMapping$0[platform.ordinal()]) {
            case 1 -> AppFormFactor.TELEVISION;
            case 2 -> AppFormFactor.DESKTOP;
            case 3 -> {
                if (deviceLevel > 0) {
                    yield AppFormFactor.TABLET;
                }
                yield AppFormFactor.PHONE;
            }
            default -> throw new NoWhenBranchMatchedException();
        };
        float f3 = f;
        f = f3;
        f = var1_1;
        return new AdaptiveLayoutInfo(DpKt.DpSize-YgX7TsA((float)Dp.constructor-impl((float)(f3 + 0.0f)), (float)Dp.constructor-impl((float)(f + 0.0f))), widthLevel, deviceLevel, (AppFormFactor)var2_2, (boolean)var3_3, 0);
    }

    private static /* synthetic */ AdaptiveLayoutInfo calculateAdaptiveLayoutInfo$default$af43431(float f, float f2, AdaptivePlatform adaptivePlatform, boolean bl, int n) {
        if ((n & 8) != 0) {
            bl = false;
        }
        return DimensKt.calculateAdaptiveLayoutInfo(f, f2, adaptivePlatform, bl);
    }

    private static final DpSize LocalAdaptiveWindowSize$lambda$0() {
        return null;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AdaptivePlatform.values().length];
            try {
                nArray[AdaptivePlatform.TELEVISION.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AdaptivePlatform.DESKTOP.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AdaptivePlatform.MOBILE.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

