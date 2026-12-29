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
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$GenreResultsScreenKt {
    public static final ComposableSingletons$GenreResultsScreenKt INSTANCE = new ComposableSingletons$GenreResultsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$-1873404019 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1873404019, (boolean)false, ComposableSingletons$GenreResultsScreenKt::lambda__1873404019$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$-1873404019$KawaiiAnimesKMP_composeApp() {
        return lambda$-1873404019;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1873404019, startOffset=2758, endOffset=3018)
    private static final Unit lambda__1873404019$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1873404019, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.ComposableSingletons$GenreResultsScreenKt.lambda$-1873404019.<anonymous> (GenreResultsScreen.kt:73)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowBackKt.getArrowBack((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_back(Res.string.INSTANCE), (Composer)$composer, (int)0), null, (long)Color.Companion.getWhite-0d7_KjU(), (Composer)$composer, (int)3072, (int)4);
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

