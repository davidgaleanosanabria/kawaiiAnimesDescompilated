package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchResultsSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nSearchResultsSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,168:1\n142#2:169\n*S KotlinDebug\n*F\n+ 1 SearchResultsSection.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3\n*L\n120#1:169\n*E\n"})
final class SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ SearchItem $item;

    SearchResultsSectionKt$SearchGrid$1$1$1$4$1$3(SearchItem $item) {
        this.$item = $item;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 702651402, startOffset = 5235, endOffset = 5592)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(702651402, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:115)");
        }
        IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Quitar " + this.$item.getAnime().getName() + " del historial", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        Composer composer = (Composer) p1;
        int iIntValue = ((Number) p2).intValue();
        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702651402, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchResultsSection.kt:115)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Quitar " + this.$item.getAnime().getName() + " del historial", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Color.Companion.getWhite-0d7_KjU(), composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
