/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"LocalKeyboardMode", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalKeyboardMode", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "KawaiiAnimesKMP:composeApp"})
public final class KeyboardModeKt {
    private static final ProvidableCompositionLocal<Boolean> LocalKeyboardMode = CompositionLocalKt.compositionLocalOf$default(null, KeyboardModeKt::LocalKeyboardMode$lambda$0, (int)1, null);

    public static final ProvidableCompositionLocal<Boolean> getLocalKeyboardMode() {
        return LocalKeyboardMode;
    }

    private static final boolean LocalKeyboardMode$lambda$0() {
        return false;
    }
}

