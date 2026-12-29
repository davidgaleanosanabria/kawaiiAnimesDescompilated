/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0006"}, d2={"LockLandscapeOrientation", "", "isPlayerActive", "", "(ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
public final class LockLandscapeOrientation_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-517807375, startOffset=198, endOffset=308)
    public static final void LockLandscapeOrientation(boolean isPlayerActive, Composer $composer, int $changed) {
        void var1_1;
        if (($composer = $composer.startRestartGroup(-517807375)).shouldExecute(($changed & 1) != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-517807375, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LockLandscapeOrientation (LockLandscapeOrientation.desktop.kt:8)");
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LockLandscapeOrientation_desktopKt.LockLandscapeOrientation$lambda$0(bl, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LockLandscapeOrientation$lambda$0(boolean $isPlayerActive, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        LockLandscapeOrientation_desktopKt.LockLandscapeOrientation($isPlayerActive, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }
}

