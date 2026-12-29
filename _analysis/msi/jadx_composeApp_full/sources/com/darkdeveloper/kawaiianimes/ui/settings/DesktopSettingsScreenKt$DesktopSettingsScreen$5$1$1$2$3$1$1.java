package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1 implements Function0<Unit> {
    private /* synthetic */ SettingRow $row;
    private /* synthetic */ MutableState<String> $focusedId$delegate;

    DesktopSettingsScreenKt$DesktopSettingsScreen$5$1$1$2$3$1$1(SettingRow $row, MutableState<String> mutableState) {
        this.$row = $row;
        this.$focusedId$delegate = mutableState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void invoke() throws NoWhenBranchMatchedException {
        this.$focusedId$delegate.setValue(this.$row.getId());
        DesktopSettingsScreenKt.DesktopSettingsScreen$activate(this.$row);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1813invoke() throws NoWhenBranchMatchedException {
        this.$focusedId$delegate.setValue(this.$row.getId());
        DesktopSettingsScreenKt.DesktopSettingsScreen$activate(this.$row);
        return Unit.INSTANCE;
    }
}
