package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FranchiseTimelineSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$FranchiseTimelineSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nFranchiseTimelineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$FranchiseTimelineSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n142#2:120\n142#2:121\n142#2:122\n142#2:123\n*S KotlinDebug\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$FranchiseTimelineSectionKt\n*L\n92#1:120\n104#1:121\n105#1:122\n106#1:123\n*E\n"})
public final class ComposableSingletons$FranchiseTimelineSectionKt {
    public static final ComposableSingletons$FranchiseTimelineSectionKt INSTANCE = new ComposableSingletons$FranchiseTimelineSectionKt();

    /* JADX INFO: renamed from: lambda$-1074370261, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f5lambda$1074370261 = ComposableLambdaKt.composableLambdaInstance(-1074370261, false, (v0, v1, v2) -> {
        return lambda__1074370261$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1074370261, startOffset = 3903, endOffset = 5102)
    @Composable
    private static final Unit lambda__1074370261$lambda$0(BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimeCard, "$this$AnimeCard");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$AnimeCard) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1074370261, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$FranchiseTimelineSectionKt.lambda$-1074370261.<anonymous> (FranchiseTimelineSection.kt:87)");
            }
            Modifier modifierMatchParentSize = $this$AnimeCard.matchParentSize(Modifier.Companion);
            float f = Dp.constructor-impl(2.0f);
            long red8 = ColorKt.getRed8();
            Dimens dimens = Dimens.INSTANCE;
            BoxKt.Box(BorderKt.border-xT4_qwU(modifierMatchParentSize, f, red8, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dimens.m1839getCornerRadiusMediumD9Ej5fM())), $composer, 0);
            TextKt.Text-Nvy7gAk("ACTUAL", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-3ABfNKs($this$AnimeCard.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), ColorKt.getRed8(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4.0f))), Dp.constructor-impl(6.0f), Dp.constructor-impl(3.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 1573254, 0, 131000);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
