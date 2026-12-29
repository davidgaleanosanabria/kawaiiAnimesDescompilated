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
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$ChristmasGreetingDialogKt {
    public static final ComposableSingletons$ChristmasGreetingDialogKt INSTANCE = new ComposableSingletons$ChristmasGreetingDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$298774072 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)298774072, (boolean)false, ComposableSingletons$ChristmasGreetingDialogKt::lambda_298774072$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$298774072$KawaiiAnimesKMP_composeApp() {
        return lambda$298774072;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=298774072, startOffset=8743, endOffset=8957)
    private static final Unit lambda_298774072$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)298774072, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ComposableSingletons$ChristmasGreetingDialogKt.lambda$298774072.<anonymous> (ChristmasGreetingDialog.kt:234)");
            }
            RowScope rowScope = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)"Am\u00e9n \u00b7 Cerrar", null, (long)0L, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)rowScope, (Composer)$composer, (int)1572870, (int)0, (int)131006);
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

