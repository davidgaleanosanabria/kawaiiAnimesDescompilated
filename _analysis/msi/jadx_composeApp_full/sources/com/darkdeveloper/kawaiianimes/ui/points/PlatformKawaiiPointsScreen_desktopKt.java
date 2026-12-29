package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformKawaiiPointsScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PlatformKawaiiPointsScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007¨\u0006\f"}, d2 = {"KawaiiPointsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "onBack", "Lkotlin/Function0;", "onWatchAd", "(Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class PlatformKawaiiPointsScreen_desktopKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit KawaiiPointsScreen$lambda$0(PointsViewModel $viewModel, Function0 $onBack, Function0 $onWatchAd, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        KawaiiPointsScreen($viewModel, $onBack, $onWatchAd, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 388768575, startOffset = 113, endOffset = 265)
    @Composable
    public static final void KawaiiPointsScreen(PointsViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(388768575);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(388768575, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.KawaiiPointsScreen (PlatformKawaiiPointsScreen.desktop.kt:9)");
            }
            DesktopPointsScreenKt.DesktopPointsScreen(viewModel, function0, $composer2, PointsViewModel.$stable | (14 & $dirty) | (112 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function2 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return KawaiiPointsScreen$lambda$0(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
