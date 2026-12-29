package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopFranchiseSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nDesktopFranchiseSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,113:1\n1047#2,6:114\n*S KotlinDebug\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1\n*L\n78#1:114,6\n*E\n"})
final class DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ Anime $anime;
    private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
    private /* synthetic */ int $index;
    private /* synthetic */ Function1<Anime, Unit> $onClick;
    private /* synthetic */ boolean $isCurrent;
    private /* synthetic */ long $accent;

    /* JADX WARN: Multi-variable type inference failed */
    DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1(Anime $anime, Function1<? super Integer, Unit> function1, int $index, Function1<? super Anime, Unit> function2, boolean $isCurrent, long $accent) {
        this.$anime = $anime;
        this.$onFocusIndex = function1;
        this.$index = $index;
        this.$onClick = function2;
        this.$isCurrent = $isCurrent;
        this.$accent = $accent;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 231412630, startOffset = 3391, endOffset = 4942)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(231412630, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:75)");
        }
        Anime anime = this.$anime;
        boolean invalid$iv = $composer.changed(this.$onFocusIndex) | $composer.changed(this.$index) | $composer.changed(this.$onClick);
        Function1<Integer, Unit> function1 = this.$onFocusIndex;
        int i = this.$index;
        Function1<Anime, Unit> function2 = this.$onClick;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (Function1) new DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1(function1, i, function2);
            anime = anime;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, DesktopFranchiseSectionKt.CARD_WIDTH);
        Function3 function3RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1476534700, true, new AnonymousClass2(this.$isCurrent, this.$accent, this.$index), $composer, 54);
        int i2 = Anime.$stable;
        AnimeCardKt.AnimeCard(anime, (Function1) obj, modifier, 0.0f, function3RememberComposableLambda, $composer, 24960, 8);
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopFranchiseSection.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    @SourceDebugExtension({"SMAP\nDesktopFranchiseSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,113:1\n142#2:114\n142#2:115\n142#2:116\n*S KotlinDebug\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$2\n*L\n88#1:114\n98#1:115\n100#1:116\n*E\n"})
    static final class AnonymousClass2 implements Function3<BoxScope, Composer, Integer, Unit> {
        private /* synthetic */ boolean $isCurrent;
        private /* synthetic */ long $accent;
        private /* synthetic */ int $index;

        AnonymousClass2(boolean $isCurrent, long $accent, int $index) {
            this.$isCurrent = $isCurrent;
            this.$accent = $accent;
            this.$index = $index;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @FunctionKeyMeta(key = -1476534700, startOffset = 3748, endOffset = 4893)
        @Composable
        private void invoke(BoxScope $this$AnimeCard, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$AnimeCard, "$this$AnimeCard");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed($this$AnimeCard) ? 4 : 2;
            }
            if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1476534700, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:83)");
            }
            if (this.$isCurrent) {
                $composer.startReplaceGroup(1609856803);
                BoxKt.Box(BorderKt.border-xT4_qwU($this$AnimeCard.matchParentSize(Modifier.Companion), Dp.constructor-impl(2.0f), this.$accent, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1610174894);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(this.$isCurrent ? "ACTUAL" : String.valueOf(this.$index + 1), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-3ABfNKs($this$AnimeCard.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), this.$isCurrent ? this.$accent : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(8.0f), Dp.constructor-impl(3.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
            }
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            BoxScope boxScope = (BoxScope) p1;
            Composer composer = (Composer) p2;
            int iIntValue = ((Number) p3).intValue();
            Intrinsics.checkNotNullParameter(boxScope, "$this$AnimeCard");
            int i = iIntValue;
            if ((iIntValue & 6) == 0) {
                i |= composer.changed(boxScope) ? 4 : 2;
            }
            if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1476534700, i, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:83)");
                }
                if (this.$isCurrent) {
                    composer.startReplaceGroup(1609856803);
                    BoxKt.Box(BorderKt.border-xT4_qwU(boxScope.matchParentSize(Modifier.Companion), Dp.constructor-impl(2.0f), this.$accent, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1610174894);
                    composer.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(this.$isCurrent ? "ACTUAL" : String.valueOf(this.$index + 1), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6.0f)), this.$isCurrent ? this.$accent : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(8.0f), Dp.constructor-impl(3.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 1597824, 0, 262056);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        Object obj;
        Composer composer = (Composer) p1;
        int iIntValue = ((Number) p2).intValue();
        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(231412630, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:75)");
            }
            Anime anime = this.$anime;
            boolean zChanged = composer.changed(this.$onFocusIndex) | composer.changed(this.$index) | composer.changed(this.$onClick);
            Function1<Integer, Unit> function1 = this.$onFocusIndex;
            int i = this.$index;
            Function1<Anime, Unit> function2 = this.$onClick;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1 desktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1 = new DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1(function1, i, function2);
                anime = anime;
                composer.updateRememberedValue(desktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1);
                obj = desktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1$1$1;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, DesktopFranchiseSectionKt.CARD_WIDTH);
            Function3 function3RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1476534700, true, new AnonymousClass2(this.$isCurrent, this.$accent, this.$index), composer, 54);
            int i2 = Anime.$stable;
            AnimeCardKt.AnimeCard(anime, (Function1) obj, modifier, 0.0f, function3RememberComposableLambda, composer, 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
