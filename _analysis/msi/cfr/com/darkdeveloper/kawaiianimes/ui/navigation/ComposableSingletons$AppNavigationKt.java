/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SnackbarData
 *  androidx.compose.material3.SnackbarKt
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
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarKt;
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
public final class ComposableSingletons$AppNavigationKt {
    public static final ComposableSingletons$AppNavigationKt INSTANCE = new ComposableSingletons$AppNavigationKt();
    private static Function3<SnackbarData, Composer, Integer, Unit> lambda$-1457465733 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1457465733, (boolean)false, ComposableSingletons$AppNavigationKt::lambda__1457465733$lambda$0);

    public static Function3<SnackbarData, Composer, Integer, Unit> getLambda$-1457465733$KawaiiAnimesKMP_composeApp() {
        return lambda$-1457465733;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1457465733, startOffset=14427, endOffset=14716)
    private static final Unit lambda__1457465733$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        int $dirty = $changed;
        if ((var2_2 & 6) == 0) {
            $dirty |= $composer.changed((Object)data) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var3_3;
            SnackbarData snackbarData;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1457465733, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationKt.lambda$-1457465733.<anonymous> (AppNavigation.kt:277)");
            }
            SnackbarKt.Snackbar-sDKtq54((SnackbarData)snackbarData, null, (boolean)false, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), (long)0L, (long)0L, (long)0L, (Composer)$composer, (int)(0xE & var3_3), (int)462);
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

