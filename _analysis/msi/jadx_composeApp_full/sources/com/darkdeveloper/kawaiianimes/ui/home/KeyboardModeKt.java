package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotMutationPolicy;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyboardMode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/KeyboardModeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LocalKeyboardMode", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalKeyboardMode", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "KawaiiAnimesKMP:composeApp"})
public final class KeyboardModeKt {
    private static final ProvidableCompositionLocal<Boolean> LocalKeyboardMode = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, KeyboardModeKt::LocalKeyboardMode$lambda$0, 1, (Object) null);

    public static final ProvidableCompositionLocal<Boolean> getLocalKeyboardMode() {
        return LocalKeyboardMode;
    }

    private static final boolean LocalKeyboardMode$lambda$0() {
        return false;
    }
}
