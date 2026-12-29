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
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$CacheClearDialogKt {
    public static final ComposableSingletons$CacheClearDialogKt INSTANCE = new ComposableSingletons$CacheClearDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-646406644 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-646406644, (boolean)false, ComposableSingletons$CacheClearDialogKt::lambda__646406644$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-308119094 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-308119094, (boolean)false, ComposableSingletons$CacheClearDialogKt::lambda__308119094$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-646406644$KawaiiAnimesKMP_composeApp() {
        return lambda$-646406644;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-308119094$KawaiiAnimesKMP_composeApp() {
        return lambda$-308119094;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-646406644, startOffset=968, endOffset=987)
    private static final Unit lambda__646406644$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-646406644, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$CacheClearDialogKt.lambda$-646406644.<anonymous> (CacheClearDialog.kt:17)");
            }
            TextKt.Text-Nvy7gAk((String)"Limpiar", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-308119094, startOffset=1049, endOffset=1069)
    private static final Unit lambda__308119094$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-308119094, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$CacheClearDialogKt.lambda$-308119094.<anonymous> (CacheClearDialog.kt:18)");
            }
            TextKt.Text-Nvy7gAk((String)"Cancelar", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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

