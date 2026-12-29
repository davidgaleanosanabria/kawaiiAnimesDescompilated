/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.RefreshKt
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
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.RefreshKt;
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
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nPlayerErrorOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerErrorOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,146:1\n142#2:147\n*S KotlinDebug\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerErrorOverlayKt\n*L\n132#1:147\n*E\n"})
public final class ComposableSingletons$PlayerErrorOverlayKt {
    public static final ComposableSingletons$PlayerErrorOverlayKt INSTANCE = new ComposableSingletons$PlayerErrorOverlayKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$693288160 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)693288160, (boolean)false, ComposableSingletons$PlayerErrorOverlayKt::lambda_693288160$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-1678059922 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1678059922, (boolean)false, ComposableSingletons$PlayerErrorOverlayKt::lambda__1678059922$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$693288160$KawaiiAnimesKMP_composeApp() {
        return lambda$693288160;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1678059922$KawaiiAnimesKMP_composeApp() {
        return lambda$-1678059922;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=693288160, startOffset=5140, endOffset=5398)
    private static final Unit lambda_693288160$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)693288160, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerErrorOverlayKt.lambda$693288160.<anonymous> (PlayerErrorOverlay.kt:116)");
            }
            long l = Dimens.INSTANCE.dialogButtonSize-5XXgJZs($composer, 6);
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            TextKt.Text-Nvy7gAk((String)"Volver", null, (long)l2, null, (long)l, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262122);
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
    @FunctionKeyMeta(key=-1678059922, startOffset=5490, endOffset=6010)
    private static final Unit lambda__1678059922$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1678059922, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerErrorOverlayKt.lambda$-1678059922.<anonymous> (PlayerErrorOverlay.kt:123)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)RefreshKt.getRefresh((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.dialogIconSize-chRvn1I($composer, 6)), (long)0L, (Composer)$composer, (int)48, (int)8);
            long l = Dimens.INSTANCE.dialogButtonSize-5XXgJZs($composer, 6);
            RowScope rowScope = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            TextKt.Text-Nvy7gAk((String)"Reintentar", (Modifier)rowScope, (long)0L, null, (long)l, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)54, (int)0, (int)262124);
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

