package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotMutationPolicy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: RailFocus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/RailFocusKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\"\u001d\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LocalFocusNavigationRail", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function0;", "", "getLocalFocusNavigationRail", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "KawaiiAnimesKMP:composeApp"})
public final class RailFocusKt {
    private static final ProvidableCompositionLocal<Function0<Unit>> LocalFocusNavigationRail = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, RailFocusKt::LocalFocusNavigationRail$lambda$0, 1, (Object) null);

    public static final ProvidableCompositionLocal<Function0<Unit>> getLocalFocusNavigationRail() {
        return LocalFocusNavigationRail;
    }

    private static final Unit LocalFocusNavigationRail$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Function0 LocalFocusNavigationRail$lambda$0() {
        return RailFocusKt::LocalFocusNavigationRail$lambda$0$0;
    }
}
