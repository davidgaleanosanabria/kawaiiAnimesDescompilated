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
 *  androidx.compose.ui.text.font.FontWeight
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$ChristmasGiftDialogKt {
    public static final ComposableSingletons$ChristmasGiftDialogKt INSTANCE = new ComposableSingletons$ChristmasGiftDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1220484285 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1220484285, (boolean)false, ComposableSingletons$ChristmasGiftDialogKt::lambda_1220484285$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1220484285$KawaiiAnimesKMP_composeApp() {
        return lambda$1220484285;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1220484285, startOffset=8487, endOffset=8568)
    private static final Unit lambda_1220484285$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1220484285, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ComposableSingletons$ChristmasGiftDialogKt.lambda$1220484285.<anonymous> (ChristmasGiftDialog.kt:196)");
            }
            TextKt.Text-Nvy7gAk((String)"Disfrutar el regalo", null, (long)0L, null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1572870, (int)0, (int)262078);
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

