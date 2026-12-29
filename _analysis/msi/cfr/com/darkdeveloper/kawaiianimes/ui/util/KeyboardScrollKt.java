/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u0007b\u0002\b\r\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000e"}, d2={"verticalScrollWithKeyboard", "Landroidx/compose/ui/Modifier;", "enabled", "", "onHorizontalScroll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "direction", "", "requestFocusOnMount", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
public final class KeyboardScrollKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=410415643, startOffset=486, endOffset=988)
    public static final Modifier verticalScrollWithKeyboard(Modifier $this$verticalScrollWithKeyboard, boolean enabled, Function1<? super Integer, Unit> onHorizontalScroll, boolean requestFocusOnMount, Composer $composer, int $changed, int n) {
        void var3_3;
        void var2_2;
        void var1_1;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$verticalScrollWithKeyboard, (String)"<this>");
        if ((n & 1) != 0) {
            enabled = true;
        }
        if ((n & 2) != 0) {
            onHorizontalScroll = null;
        }
        if ((n & 4) != 0) {
            requestFocusOnMount = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)410415643, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.util.verticalScrollWithKeyboard (KeyboardScroll.kt:16)");
        }
        ScrollState scrollState = ScrollKt.rememberScrollState((int)0, (Composer)$composer, (int)0, (int)1);
        modifier = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$412f3576(ScrollKt.verticalScroll$default((Modifier)modifier, (ScrollState)scrollState, null, (boolean)var1_1, null, (boolean)false, (int)24, null), scrollState, (Function1)var2_2, (boolean)var3_3, null, 8);
        return modifier;
    }
}

