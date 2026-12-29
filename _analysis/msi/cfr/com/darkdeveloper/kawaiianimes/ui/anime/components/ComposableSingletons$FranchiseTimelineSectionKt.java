/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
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
@SourceDebugExtension(value={"SMAP\nFranchiseTimelineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$FranchiseTimelineSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n142#2:120\n142#2:121\n142#2:122\n142#2:123\n*S KotlinDebug\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$FranchiseTimelineSectionKt\n*L\n92#1:120\n104#1:121\n105#1:122\n106#1:123\n*E\n"})
public final class ComposableSingletons$FranchiseTimelineSectionKt {
    public static final ComposableSingletons$FranchiseTimelineSectionKt INSTANCE = new ComposableSingletons$FranchiseTimelineSectionKt();
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$-1074370261 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1074370261, (boolean)false, ComposableSingletons$FranchiseTimelineSectionKt::lambda__1074370261$lambda$0);

    public static Function3<BoxScope, Composer, Integer, Unit> getLambda$-1074370261$KawaiiAnimesKMP_composeApp() {
        return lambda$-1074370261;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1074370261, startOffset=3903, endOffset=5102)
    private static final Unit lambda__1074370261$lambda$0(BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        int $dirty = $changed;
        if ((var2_2 & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$AnimeCard) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            BoxScope boxScope;
            if (ComposerKt.isTraceInProgress()) {
                void var3_4;
                ComposerKt.traceEventStart((int)-1074370261, (int)var3_4, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$FranchiseTimelineSectionKt.lambda$-1074370261.<anonymous> (FranchiseTimelineSection.kt:87)");
            }
            BoxKt.Box((Modifier)BorderKt.border-xT4_qwU((Modifier)$this$AnimeCard.matchParentSize((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f), (long)ColorKt.getRed8(), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (Composer)$composer, (int)0);
            long l = Color.Companion.getWhite-0d7_KjU();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            boxScope = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)PaddingKt.padding-3ABfNKs((Modifier)boxScope.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)6.0f)), (long)ColorKt.getRed8(), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)4.0f)))), (float)Dp.constructor-impl((float)6.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)"ACTUAL", (Modifier)boxScope, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)1573254, (int)0, (int)131000);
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

