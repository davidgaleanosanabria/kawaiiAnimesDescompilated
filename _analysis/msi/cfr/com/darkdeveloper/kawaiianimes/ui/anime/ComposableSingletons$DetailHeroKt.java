/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$DetailHeroKt {
    public static final ComposableSingletons$DetailHeroKt INSTANCE = new ComposableSingletons$DetailHeroKt();
    private static Function2<Composer, Integer, Unit> lambda$-1048793764 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1048793764, (boolean)false, ComposableSingletons$DetailHeroKt::lambda__1048793764$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-472970559 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-472970559, (boolean)false, ComposableSingletons$DetailHeroKt::lambda__472970559$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$-1048793764$KawaiiAnimesKMP_composeApp() {
        return lambda$-1048793764;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-472970559$KawaiiAnimesKMP_composeApp() {
        return lambda$-472970559;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1048793764, startOffset=3880, endOffset=3882)
    private static final Unit lambda__1048793764$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1048793764, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.ComposableSingletons$DetailHeroKt.lambda$-1048793764.<anonymous> (DetailHero.kt:87)");
            }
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
    @FunctionKeyMeta(key=-472970559, startOffset=3922, endOffset=3924)
    private static final Unit lambda__472970559$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-472970559, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.ComposableSingletons$DetailHeroKt.lambda$-472970559.<anonymous> (DetailHero.kt:88)");
            }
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

