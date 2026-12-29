/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.material3.MaterialTheme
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
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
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
public final class ComposableSingletons$KeepWatchingCardKt {
    public static final ComposableSingletons$KeepWatchingCardKt INSTANCE = new ComposableSingletons$KeepWatchingCardKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-1722289189 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1722289189, (boolean)false, ComposableSingletons$KeepWatchingCardKt::lambda__1722289189$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$379458564 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)379458564, (boolean)false, ComposableSingletons$KeepWatchingCardKt::lambda_379458564$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1722289189$KawaiiAnimesKMP_composeApp() {
        return lambda$-1722289189;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$379458564$KawaiiAnimesKMP_composeApp() {
        return lambda$379458564;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1722289189, startOffset=7414, endOffset=7478)
    private static final Unit lambda__1722289189$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1722289189, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$KeepWatchingCardKt.lambda$-1722289189.<anonymous> (KeepWatchingCard.kt:203)");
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

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=379458564, startOffset=7531, endOffset=7726)
    private static final Unit lambda_379458564$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)379458564, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$KeepWatchingCardKt.lambda$379458564.<anonymous> (KeepWatchingCard.kt:206)");
            }
            TextKt.Text-Nvy7gAk((String)"Eliminar", null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262138);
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

