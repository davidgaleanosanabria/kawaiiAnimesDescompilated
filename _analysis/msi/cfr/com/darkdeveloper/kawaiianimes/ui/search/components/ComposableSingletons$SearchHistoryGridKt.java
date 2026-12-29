/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CloseKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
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
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nSearchHistoryGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchHistoryGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,154:1\n142#2:155\n*S KotlinDebug\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchHistoryGridKt\n*L\n146#1:155\n*E\n"})
public final class ComposableSingletons$SearchHistoryGridKt {
    public static final ComposableSingletons$SearchHistoryGridKt INSTANCE = new ComposableSingletons$SearchHistoryGridKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-1604718760 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1604718760, (boolean)false, ComposableSingletons$SearchHistoryGridKt::lambda__1604718760$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1096340596 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1096340596, (boolean)false, ComposableSingletons$SearchHistoryGridKt::lambda_1096340596$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1604718760$KawaiiAnimesKMP_composeApp() {
        return lambda$-1604718760;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1096340596$KawaiiAnimesKMP_composeApp() {
        return lambda$1096340596;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1604718760, startOffset=4135, endOffset=4182)
    private static final Unit lambda__1604718760$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1604718760, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchHistoryGridKt.lambda$-1604718760.<anonymous> (SearchHistoryGrid.kt:104)");
            }
            TextKt.Text-Nvy7gAk((String)"Limpiar", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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
    @FunctionKeyMeta(key=1096340596, startOffset=5617, endOffset=5967)
    private static final Unit lambda_1096340596$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1096340596, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchHistoryGridKt.lambda$1096340596.<anonymous> (SearchHistoryGrid.kt:141)");
            }
            ImageVector imageVector = CloseKt.getClose((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_remove_history(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f));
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
}

