/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.points.DesktopPointsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\f"}, d2={"KawaiiPointsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "onBack", "Lkotlin/Function0;", "onWatchAd", "(Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class PlatformKawaiiPointsScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=388768575, startOffset=113, endOffset=265)
    public static final void KawaiiPointsScreen(PointsViewModel viewModel, Function0<Unit> onBack, Function0<Unit> onWatchAd2, Composer $composer, int $changed, int n) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(388768575);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if ((n & 4) != 0) {
                onWatchAd2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)388768575, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.points.KawaiiPointsScreen (PlatformKawaiiPointsScreen.desktop.kt:9)");
            }
            DesktopPointsScreenKt.DesktopPointsScreen(viewModel, onBack, $composer, PointsViewModel.$stable | 0xE & $dirty | 0x70 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            PointsViewModel pointsViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformKawaiiPointsScreen_desktopKt.KawaiiPointsScreen$lambda$0(pointsViewModel, (Function0)var1_1, (Function0)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KawaiiPointsScreen$lambda$0(PointsViewModel $viewModel, Function0 $onBack, Function0 $onWatchAd, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformKawaiiPointsScreen_desktopKt.KawaiiPointsScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }
}

