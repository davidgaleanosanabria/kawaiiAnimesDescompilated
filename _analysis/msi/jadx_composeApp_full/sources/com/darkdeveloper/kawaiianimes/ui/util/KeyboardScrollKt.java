package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyboardScroll.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/KeyboardScrollKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u0007b\u0002\b\r¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"verticalScrollWithKeyboard", "Landroidx/compose/ui/Modifier;", "enabled", "", "onHorizontalScroll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "direction", "", "requestFocusOnMount", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
public final class KeyboardScrollKt {
    @FunctionKeyMeta(key = 410415643, startOffset = 486, endOffset = 988)
    @Composable
    public static final Modifier verticalScrollWithKeyboard(Modifier $this$verticalScrollWithKeyboard, boolean enabled, Function1<? super Integer, Unit> function1, boolean requestFocusOnMount, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter($this$verticalScrollWithKeyboard, "<this>");
        if ((i & 1) != 0) {
            enabled = true;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            requestFocusOnMount = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(410415643, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.util.verticalScrollWithKeyboard (KeyboardScroll.kt:16)");
        }
        ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer, 0, 1);
        return DesktopKeyboardScrollKt.desktopKeyboardScroll$default$412f3576(ScrollKt.verticalScroll$default($this$verticalScrollWithKeyboard, scrollState, (OverscrollEffect) null, enabled, (FlingBehavior) null, false, 24, (Object) null), scrollState, function1, requestFocusOnMount, null, 8);
    }
}
