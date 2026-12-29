package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: LockLandscapeOrientation.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/LockLandscapeOrientation_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"LockLandscapeOrientation", "", "isPlayerActive", "", "(ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
public final class LockLandscapeOrientation_desktopKt {
    private static final Unit LockLandscapeOrientation$lambda$0(boolean $isPlayerActive, int $$changed, Composer $composer, int $force) {
        LockLandscapeOrientation($isPlayerActive, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -517807375, startOffset = 198, endOffset = 308)
    @Composable
    public static final void LockLandscapeOrientation(boolean isPlayerActive, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-517807375);
        if ($composer2.shouldExecute(($changed & 1) != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-517807375, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.LockLandscapeOrientation (LockLandscapeOrientation.desktop.kt:8)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return LockLandscapeOrientation$lambda$0(r1, r2, v2, v3);
            });
        }
    }
}
