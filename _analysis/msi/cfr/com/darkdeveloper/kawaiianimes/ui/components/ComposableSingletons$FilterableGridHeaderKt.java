/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.automirrored.filled.SortKt
 *  androidx.compose.material.icons.filled.CloseKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.SortKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nFilterableGridHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$FilterableGridHeaderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,222:1\n142#2:223\n*S KotlinDebug\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$FilterableGridHeaderKt\n*L\n174#1:223\n*E\n"})
public final class ComposableSingletons$FilterableGridHeaderKt {
    public static final ComposableSingletons$FilterableGridHeaderKt INSTANCE = new ComposableSingletons$FilterableGridHeaderKt();
    private static Function2<Composer, Integer, Unit> lambda$16094275 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)16094275, (boolean)false, ComposableSingletons$FilterableGridHeaderKt::lambda_16094275$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$813167783 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)813167783, (boolean)false, ComposableSingletons$FilterableGridHeaderKt::lambda_813167783$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$16094275$KawaiiAnimesKMP_composeApp() {
        return lambda$16094275;
    }

    public static Function2<Composer, Integer, Unit> getLambda$813167783$KawaiiAnimesKMP_composeApp() {
        return lambda$813167783;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=16094275, startOffset=7282, endOffset=7622)
    private static final Unit lambda_16094275$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)16094275, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$FilterableGridHeaderKt.lambda$16094275.<anonymous> (FilterableGridHeader.kt:169)");
            }
            ImageVector imageVector = CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_clear(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getGray-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3456, (int)0);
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
    @FunctionKeyMeta(key=813167783, startOffset=8048, endOffset=8340)
    private static final Unit lambda_813167783$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)813167783, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$FilterableGridHeaderKt.lambda$813167783.<anonymous> (FilterableGridHeader.kt:190)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)SortKt.getSort((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_open_sort_menu(Res.string.INSTANCE), (Composer)$composer, (int)0), null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (Composer)$composer, (int)0, (int)4);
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

