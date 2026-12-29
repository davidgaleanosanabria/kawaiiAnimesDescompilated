/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$DesktopRailKt {
    public static final ComposableSingletons$DesktopRailKt INSTANCE = new ComposableSingletons$DesktopRailKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1900807275 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1900807275, (boolean)false, ComposableSingletons$DesktopRailKt::lambda_1900807275$lambda$0);

    public static Function3<ColumnScope, Composer, Integer, Unit> getLambda$1900807275$KawaiiAnimesKMP_composeApp() {
        return lambda$1900807275;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1900807275, startOffset=3015, endOffset=3017)
    private static final Unit lambda_1900807275$lambda$0(ColumnScope columnScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)columnScope, (String)"<this>");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1900807275, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$DesktopRailKt.lambda$1900807275.<anonymous> (DesktopRail.kt:66)");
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

