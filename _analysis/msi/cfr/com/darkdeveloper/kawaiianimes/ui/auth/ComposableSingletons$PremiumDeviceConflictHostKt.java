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
package com.darkdeveloper.kawaiianimes.ui.auth;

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
public final class ComposableSingletons$PremiumDeviceConflictHostKt {
    public static final ComposableSingletons$PremiumDeviceConflictHostKt INSTANCE = new ComposableSingletons$PremiumDeviceConflictHostKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-2132875646 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-2132875646, (boolean)false, ComposableSingletons$PremiumDeviceConflictHostKt::lambda__2132875646$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-2132875646$KawaiiAnimesKMP_composeApp() {
        return lambda$-2132875646;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2132875646, startOffset=4913, endOffset=4950)
    private static final Unit lambda__2132875646$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$OutlinedButton, (String)"$this$OutlinedButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-2132875646, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PremiumDeviceConflictHostKt.lambda$-2132875646.<anonymous> (PremiumDeviceConflictHost.kt:108)");
            }
            TextKt.Text-Nvy7gAk((String)"Cerrar las dem\u00e1s sesiones", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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

