package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Dimens.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/DimensKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"TABLET_MIN_SIDE_DP", "", "LARGE_DEVICE_MIN_DP", "PHONE_NAVIGATION_LABELS_MIN_WIDTH_DP", "LocalAdaptiveWindowSize", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/DpSize;", "getLocalAdaptiveWindowSize", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "calculateAdaptiveLayoutInfo", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptiveLayoutInfo;", "widthDp", "heightDp", "platform", "Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptivePlatform;", "isTabletop", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/DimensKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,458:1\n154#2:459\n*S KotlinDebug\n*F\n+ 1 Dimens.kt\ncom/darkdeveloper/kawaiianimes/ui/theme/DimensKt\n*L\n78#1:459\n*E\n"})
public final class DimensKt {
    private static final float TABLET_MIN_SIDE_DP = 600.0f;
    private static final float LARGE_DEVICE_MIN_DP = 900.0f;
    private static final float PHONE_NAVIGATION_LABELS_MIN_WIDTH_DP = 300.0f;
    private static final ProvidableCompositionLocal<DpSize> LocalAdaptiveWindowSize = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, DimensKt::LocalAdaptiveWindowSize$lambda$0, 1, (Object) null);

    /* JADX INFO: compiled from: Dimens.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/theme/DimensKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptivePlatform.values().length];
            try {
                iArr[AdaptivePlatform.TELEVISION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptivePlatform.DESKTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptivePlatform.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ProvidableCompositionLocal<DpSize> getLocalAdaptiveWindowSize() {
        return LocalAdaptiveWindowSize;
    }

    private static final DpSize LocalAdaptiveWindowSize$lambda$0() {
        return null;
    }

    private static /* synthetic */ AdaptiveLayoutInfo calculateAdaptiveLayoutInfo$default$af43431(float f, float f2, AdaptivePlatform adaptivePlatform, boolean z, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        return calculateAdaptiveLayoutInfo(f, f2, adaptivePlatform, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final AdaptiveLayoutInfo calculateAdaptiveLayoutInfo(float widthDp, float heightDp, AdaptivePlatform platform, boolean isTabletop) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        AppFormFactor appFormFactor;
        Intrinsics.checkNotNullParameter(platform, "platform");
        float safeWidth = RangesKt.coerceAtLeast(widthDp, 0.0f);
        float safeHeight = RangesKt.coerceAtLeast(heightDp, 0.0f);
        if (safeWidth >= 840.0f) {
            i = 2;
        } else {
            i = safeWidth >= TABLET_MIN_SIDE_DP ? 1 : 0;
        }
        int widthLevel = i;
        float shortestSide = Math.min(safeWidth, safeHeight);
        if (shortestSide >= LARGE_DEVICE_MIN_DP) {
            i2 = 2;
        } else {
            i2 = shortestSide >= TABLET_MIN_SIDE_DP ? 1 : 0;
        }
        int deviceLevel = i2;
        switch (WhenMappings.$EnumSwitchMapping$0[platform.ordinal()]) {
            case 1:
                appFormFactor = AppFormFactor.TELEVISION;
                break;
            case 2:
                appFormFactor = AppFormFactor.DESKTOP;
                break;
            case 3:
                appFormFactor = deviceLevel <= 0 ? AppFormFactor.PHONE : AppFormFactor.TABLET;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        AppFormFactor formFactor = appFormFactor;
        return new AdaptiveLayoutInfo(DpKt.DpSize-YgX7TsA(Dp.constructor-impl(safeWidth + 0.0f), Dp.constructor-impl(safeHeight + 0.0f)), widthLevel, deviceLevel, formFactor, isTabletop, (byte) 0);
    }
}
