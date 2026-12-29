/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.PlayArrowKt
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
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PlayArrowKt;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nHeroBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$HeroBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,170:1\n142#2:171\n142#2:172\n*S KotlinDebug\n*F\n+ 1 HeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$HeroBannerKt\n*L\n159#1:171\n161#1:172\n*E\n"})
public final class ComposableSingletons$HeroBannerKt {
    public static final ComposableSingletons$HeroBannerKt INSTANCE = new ComposableSingletons$HeroBannerKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-9373534 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-9373534, (boolean)false, ComposableSingletons$HeroBannerKt::lambda__9373534$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-9373534$KawaiiAnimesKMP_composeApp() {
        return lambda$-9373534;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-9373534, startOffset=5863, endOffset=6267)
    private static final Unit lambda__9373534$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-9373534, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$HeroBannerKt.lambda$-9373534.<anonymous> (HeroBanner.kt:155)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)PlayArrowKt.getPlayArrow((Icons.Filled)Icons.INSTANCE.getDefault()), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Ver Anime", null, (long)0L, null, (long)0L, null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1572870, (int)0, (int)262078);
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

