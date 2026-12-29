/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.ColumnScope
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

import androidx.compose.foundation.layout.ColumnScope;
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

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$DesktopRecoveryScreenKt {
    public static final ComposableSingletons$DesktopRecoveryScreenKt INSTANCE = new ComposableSingletons$DesktopRecoveryScreenKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1450749457 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1450749457, (boolean)false, ComposableSingletons$DesktopRecoveryScreenKt::lambda_1450749457$lambda$0);

    public static Function3<ColumnScope, Composer, Integer, Unit> getLambda$1450749457$KawaiiAnimesKMP_composeApp() {
        return lambda$1450749457;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1450749457, startOffset=4540, endOffset=4542)
    private static final Unit lambda_1450749457$lambda$0(ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AuthShell, (String)"$this$AuthShell");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1450749457, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$DesktopRecoveryScreenKt.lambda$1450749457.<anonymous> (DesktopRecoveryScreen.kt:105)");
            }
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

