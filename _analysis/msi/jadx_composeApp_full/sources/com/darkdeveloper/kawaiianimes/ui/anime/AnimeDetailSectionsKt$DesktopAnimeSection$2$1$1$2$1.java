package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimeDetailSections.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nAnimeDetailSections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,237:1\n1047#2,6:238\n142#3:244\n*S KotlinDebug\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1\n*L\n206#1:238,6\n210#1:244\n*E\n"})
final class AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ Anime $anime;
    private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
    private /* synthetic */ int $index;
    private /* synthetic */ Function1<Anime, Unit> $onClick;

    /* JADX WARN: Multi-variable type inference failed */
    AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1(Anime $anime, Function1<? super Integer, Unit> function1, int $index, Function1<? super Anime, Unit> function2) {
        this.$anime = $anime;
        this.$onFocusIndex = function1;
        this.$index = $index;
        this.$onClick = function2;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1548792009, startOffset = 8425, endOffset = 8746)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1548792009, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopAnimeSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeDetailSections.kt:203)");
        }
        Anime anime = this.$anime;
        boolean invalid$iv = $composer.changed(this.$onFocusIndex) | $composer.changed(this.$index) | $composer.changed(this.$onClick);
        Function1<Integer, Unit> function1 = this.$onFocusIndex;
        int i = this.$index;
        Function1<Anime, Unit> function2 = this.$onClick;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (Function1) new AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1(function1, i, function2);
            anime = anime;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(150.0f));
        int i2 = Anime.$stable;
        AnimeCardKt.AnimeCard(anime, (Function1) obj, modifier, 0.0f, null, $composer, 384, 24);
        if (ComposerKt.isTraceInProgress()) {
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
                ComposerKt.traceEventStart(1548792009, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopAnimeSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeDetailSections.kt:203)");
            }
            Anime anime = this.$anime;
            boolean zChanged = composer.changed(this.$onFocusIndex) | composer.changed(this.$index) | composer.changed(this.$onClick);
            Function1<Integer, Unit> function1 = this.$onFocusIndex;
            int i = this.$index;
            Function1<Anime, Unit> function2 = this.$onClick;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1 animeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1 = new AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1(function1, i, function2);
                anime = anime;
                composer.updateRememberedValue(animeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1);
                obj = animeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1$1$1;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(150.0f));
            int i2 = Anime.$stable;
            AnimeCardKt.AnimeCard(anime, (Function1) obj, modifier, 0.0f, null, composer, 384, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
