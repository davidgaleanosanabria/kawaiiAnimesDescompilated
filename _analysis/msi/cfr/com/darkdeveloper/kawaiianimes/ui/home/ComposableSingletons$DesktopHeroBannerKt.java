/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBannerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nDesktopHeroBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$DesktopHeroBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,326:1\n142#2:327\n142#2:328\n*S KotlinDebug\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$DesktopHeroBannerKt\n*L\n236#1:327\n237#1:328\n*E\n"})
public final class ComposableSingletons$DesktopHeroBannerKt {
    public static final ComposableSingletons$DesktopHeroBannerKt INSTANCE = new ComposableSingletons$DesktopHeroBannerKt();
    private static Function3<Anime, Composer, Integer, Unit> lambda$2113791494 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)2113791494, (boolean)false, ComposableSingletons$DesktopHeroBannerKt::lambda_2113791494$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1101259956 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1101259956, (boolean)false, ComposableSingletons$DesktopHeroBannerKt::lambda_1101259956$lambda$0);

    public static Function3<Anime, Composer, Integer, Unit> getLambda$2113791494$KawaiiAnimesKMP_composeApp() {
        return lambda$2113791494;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1101259956$KawaiiAnimesKMP_composeApp() {
        return lambda$1101259956;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2113791494, startOffset=5493, endOffset=5542)
    private static final Unit lambda_2113791494$lambda$0(Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            void var2_2;
            $dirty |= ((var2_2 & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var3_3;
            Anime anime2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2113791494, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$DesktopHeroBannerKt.lambda$2113791494.<anonymous> (DesktopHeroBanner.kt:126)");
            }
            DesktopHeroBannerKt.access$HeroImage(anime2, $composer, Anime.$stable | 0xE & var3_3);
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
    @FunctionKeyMeta(key=1101259956, startOffset=9515, endOffset=9746)
    private static final Unit lambda_1101259956$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1101259956, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$DesktopHeroBannerKt.lambda$1101259956.<anonymous> (DesktopHeroBanner.kt:235)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            RowScope rowScope = FontWeight.Companion.getBold();
            long l = TextUnitKt.getSp((int)16);
            TextKt.Text-Nvy7gAk((String)"Ver ahora", null, (long)0L, null, (long)l, null, (FontWeight)rowScope, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597446, (int)0, (int)262062);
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

