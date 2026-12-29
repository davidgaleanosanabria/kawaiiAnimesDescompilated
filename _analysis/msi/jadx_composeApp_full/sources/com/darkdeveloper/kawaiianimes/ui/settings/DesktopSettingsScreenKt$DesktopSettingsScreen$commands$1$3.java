package com.darkdeveloper.kawaiianimes.ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    DesktopSettingsScreenKt$DesktopSettingsScreen$commands$1$3(SettingsViewModel settingsViewModel) {
        super(1, settingsViewModel, SettingsViewModel.class, "setCountdownDuration", "setCountdownDuration(I)V", 0);
    }

    private void invoke(int p0) {
        ((SettingsViewModel) ((CallableReference) this).receiver).setCountdownDuration(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((SettingsViewModel) ((CallableReference) this).receiver).setCountdownDuration(((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
