package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformSettingsScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/PlatformSettingsScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"SettingsScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "showMobilePlayerGestures", "", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class PlatformSettingsScreen_desktopKt {
    private static final Unit SettingsScreen$lambda$0(Function0 $onBack, SettingsViewModel $viewModel, boolean $showMobilePlayerGestures, int $$changed, int $$default, Composer $composer, int $force) {
        SettingsScreen($onBack, $viewModel, $showMobilePlayerGestures, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -272673169, startOffset = 115, endOffset = 276)
    @Composable
    public static final void SettingsScreen(Function0<Unit> function0, SettingsViewModel viewModel, boolean showMobilePlayerGestures, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-272673169);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if ((i & 4) != 0) {
                showMobilePlayerGestures = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-272673169, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsScreen (PlatformSettingsScreen.desktop.kt:9)");
            }
            DesktopSettingsScreenKt.DesktopSettingsScreen(function0, viewModel, $composer2, (14 & $dirty) | (SettingsViewModel.$stable << 3) | (112 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z = showMobilePlayerGestures;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SettingsScreen$lambda$0(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
