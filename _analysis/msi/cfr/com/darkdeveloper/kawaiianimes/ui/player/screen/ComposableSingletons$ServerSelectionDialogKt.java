/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.Color
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$ServerSelectionDialogKt {
    public static final ComposableSingletons$ServerSelectionDialogKt INSTANCE = new ComposableSingletons$ServerSelectionDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$908856729 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)908856729, (boolean)false, ComposableSingletons$ServerSelectionDialogKt::lambda_908856729$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$908856729$KawaiiAnimesKMP_composeApp() {
        return lambda$908856729;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=908856729, startOffset=4182, endOffset=4241)
    private static final Unit lambda_908856729$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)908856729, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$ServerSelectionDialogKt.lambda$908856729.<anonymous> (ServerSelectionDialog.kt:100)");
            }
            TextKt.Text-Nvy7gAk((String)"Cerrar", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

