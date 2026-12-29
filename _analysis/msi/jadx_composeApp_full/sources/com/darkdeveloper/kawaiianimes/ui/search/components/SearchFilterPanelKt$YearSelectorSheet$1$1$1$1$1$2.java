package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$2 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ String $year;

    SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$2(String $year) {
        this.$year = $year;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -67195564, startOffset = 14166, endOffset = 14381)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-67195564, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.YearSelectorSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:335)");
        }
        String str = this.$year;
        if (str == null) {
            str = "Todos";
        }
        TextKt.Text-Nvy7gAk(str, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 48, 0, 262140);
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
                ComposerKt.traceEventStart(-67195564, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.YearSelectorSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:335)");
            }
            String str = this.$year;
            if (str == null) {
                str = "Todos";
            }
            TextKt.Text-Nvy7gAk(str, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 48, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
