/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CloseKt
 *  androidx.compose.material.icons.filled.SearchKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/ComposableSingletons$SearchScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,473:1\n142#2:474\n*S KotlinDebug\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/ComposableSingletons$SearchScreenKt\n*L\n281#1:474\n*E\n"})
public final class ComposableSingletons$SearchScreenKt {
    public static final ComposableSingletons$SearchScreenKt INSTANCE = new ComposableSingletons$SearchScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$-753292012 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-753292012, (boolean)false, ComposableSingletons$SearchScreenKt::lambda__753292012$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1270207539 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1270207539, (boolean)false, ComposableSingletons$SearchScreenKt::lambda_1270207539$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-2117570248 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-2117570248, (boolean)false, ComposableSingletons$SearchScreenKt::lambda__2117570248$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$-753292012$KawaiiAnimesKMP_composeApp() {
        return lambda$-753292012;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1270207539$KawaiiAnimesKMP_composeApp() {
        return lambda$1270207539;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-2117570248$KawaiiAnimesKMP_composeApp() {
        return lambda$-2117570248;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-753292012, startOffset=9713, endOffset=9900)
    private static final Unit lambda__753292012$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-753292012, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$-753292012.<anonymous> (SearchScreen.kt:256)");
            }
            TextKt.Text-Nvy7gAk((String)StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), (Composer)$composer, (int)0), null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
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
    @FunctionKeyMeta(key=1270207539, startOffset=9924, endOffset=10129)
    private static final Unit lambda_1270207539$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1270207539, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$1270207539.<anonymous> (SearchScreen.kt:262)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)SearchKt.getSearch((Icons.Filled)Icons.INSTANCE.getDefault()), null, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer, (int)48, (int)4);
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
    @FunctionKeyMeta(key=-2117570248, startOffset=10501, endOffset=10801)
    private static final Unit lambda__2117570248$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-2117570248, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$-2117570248.<anonymous> (SearchScreen.kt:277)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault()), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_clear_search(Res.string.INSTANCE), (Composer)$composer, (int)0), (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (long)0L, (Composer)$composer, (int)384, (int)8);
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

