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
 *  androidx.compose.ui.graphics.ColorKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$SessionExpiredDialogKt {
    public static final ComposableSingletons$SessionExpiredDialogKt INSTANCE = new ComposableSingletons$SessionExpiredDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1764845275 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1764845275, (boolean)false, ComposableSingletons$SessionExpiredDialogKt::lambda_1764845275$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-420178828 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-420178828, (boolean)false, ComposableSingletons$SessionExpiredDialogKt::lambda__420178828$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1936249171 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1936249171, (boolean)false, ComposableSingletons$SessionExpiredDialogKt::lambda_1936249171$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1764845275$KawaiiAnimesKMP_composeApp() {
        return lambda$1764845275;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-420178828$KawaiiAnimesKMP_composeApp() {
        return lambda$-420178828;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1936249171$KawaiiAnimesKMP_composeApp() {
        return lambda$1936249171;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1764845275, startOffset=674, endOffset=755)
    private static final Unit lambda_1764845275$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1764845275, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$1764845275.<anonymous> (SessionExpiredDialog.kt:19)");
            }
            TextKt.Text-Nvy7gAk((String)"Iniciar sesi\u00f3n", null, (long)ColorKt.Color((long)4293212469L), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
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
    @FunctionKeyMeta(key=-420178828, startOffset=394, endOffset=447)
    private static final Unit lambda__420178828$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-420178828, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$-420178828.<anonymous> (SessionExpiredDialog.kt:12)");
            }
            TextKt.Text-Nvy7gAk((String)"Sesi\u00f3n cerrada", null, (long)ColorKt.Color((long)4293212469L), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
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
    @FunctionKeyMeta(key=1936249171, startOffset=464, endOffset=604)
    private static final Unit lambda_1936249171$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1936249171, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$1936249171.<anonymous> (SessionExpiredDialog.kt:14)");
            }
            TextKt.Text-Nvy7gAk((String)"Tu sesi\u00f3n ya no es v\u00e1lida. Inicia sesi\u00f3n nuevamente.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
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

