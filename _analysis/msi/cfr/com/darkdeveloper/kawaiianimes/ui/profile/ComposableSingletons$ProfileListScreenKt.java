/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.automirrored.filled.ArrowBackKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$ProfileListScreenKt {
    public static final ComposableSingletons$ProfileListScreenKt INSTANCE = new ComposableSingletons$ProfileListScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$-1899039724 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1899039724, (boolean)false, ComposableSingletons$ProfileListScreenKt::lambda__1899039724$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$-1899039724$KawaiiAnimesKMP_composeApp() {
        return lambda$-1899039724;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1899039724, startOffset=4009, endOffset=4108)
    private static final Unit lambda__1899039724$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1899039724, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileListScreenKt.lambda$-1899039724.<anonymous> (ProfileListScreen.kt:107)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowBackKt.getArrowBack((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)"Volver", null, (long)0L, (Composer)$composer, (int)48, (int)12);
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

