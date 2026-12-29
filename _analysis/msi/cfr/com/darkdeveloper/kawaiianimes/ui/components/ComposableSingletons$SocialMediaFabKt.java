/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
 *  kotlin.jvm.functions.Function2
 */
package com.darkdeveloper.kawaiianimes.ui.components;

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
import kotlin.jvm.functions.Function2;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$SocialMediaFabKt {
    public static final ComposableSingletons$SocialMediaFabKt INSTANCE = new ComposableSingletons$SocialMediaFabKt();
    private static Function2<Composer, Integer, Unit> lambda$968949007 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)968949007, (boolean)false, ComposableSingletons$SocialMediaFabKt::lambda_968949007$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$968949007$KawaiiAnimesKMP_composeApp() {
        return lambda$968949007;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=968949007, startOffset=5540, endOffset=5623)
    private static final Unit lambda_968949007$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)968949007, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$SocialMediaFabKt.lambda$968949007.<anonymous> (SocialMediaFab.kt:141)");
            }
            TextKt.Text-Nvy7gAk((String)"Redes Sociales", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

