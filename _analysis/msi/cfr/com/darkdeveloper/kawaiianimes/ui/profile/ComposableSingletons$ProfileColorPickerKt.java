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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$ProfileColorPickerKt {
    public static final ComposableSingletons$ProfileColorPickerKt INSTANCE = new ComposableSingletons$ProfileColorPickerKt();
    private static Function2<Composer, Integer, Unit> lambda$1050652703 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1050652703, (boolean)false, ComposableSingletons$ProfileColorPickerKt::lambda_1050652703$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-800879022 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-800879022, (boolean)false, ComposableSingletons$ProfileColorPickerKt::lambda__800879022$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$1050652703$KawaiiAnimesKMP_composeApp() {
        return lambda$1050652703;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-800879022$KawaiiAnimesKMP_composeApp() {
        return lambda$-800879022;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1050652703, startOffset=7385, endOffset=7408)
    private static final Unit lambda_1050652703$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1050652703, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileColorPickerKt.lambda$1050652703.<anonymous> (ProfileColorPicker.kt:126)");
            }
            TextKt.Text-Nvy7gAk((String)"Hexadecimal", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-800879022, startOffset=10254, endOffset=10274)
    private static final Unit lambda__800879022$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-800879022, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileColorPickerKt.lambda$-800879022.<anonymous> (ProfileColorPicker.kt:163)");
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

