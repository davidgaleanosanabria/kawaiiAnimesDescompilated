package com.darkdeveloper.kawaiianimes.ui.explore;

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

/* JADX INFO: compiled from: ExploreScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreScreenKt$CategoryChips$1$1$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class ExploreScreenKt$CategoryChips$1$1$1$2 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ ExploreCategory $category;

    ExploreScreenKt$CategoryChips$1$1$1$2(ExploreCategory $category) {
        this.$category = $category;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 663833228, startOffset = 12721, endOffset = 12768)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        String displayName;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(663833228, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.CategoryChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:281)");
        }
        ExploreCategory exploreCategory = this.$category;
        if (exploreCategory != null) {
            displayName = exploreCategory.getDisplayName();
            if (displayName == null) {
                displayName = "Calendario";
            }
        } else {
            displayName = "Calendario";
        }
        TextKt.Text-Nvy7gAk(displayName, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        String displayName;
        Composer composer = (Composer) p1;
        int iIntValue = ((Number) p2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(663833228, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.explore.CategoryChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExploreScreen.kt:281)");
            }
            ExploreCategory exploreCategory = this.$category;
            if (exploreCategory != null) {
                displayName = exploreCategory.getDisplayName();
                if (displayName == null) {
                    displayName = "Calendario";
                }
            } else {
                displayName = "Calendario";
            }
            TextKt.Text-Nvy7gAk(displayName, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
