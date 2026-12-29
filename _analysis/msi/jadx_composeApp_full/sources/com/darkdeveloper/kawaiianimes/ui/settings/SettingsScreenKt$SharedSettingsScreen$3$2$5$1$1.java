package com.darkdeveloper.kawaiianimes.ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt$SharedSettingsScreen$3$2$5$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SettingsScreenKt$SharedSettingsScreen$3$2$5$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    SettingsScreenKt$SharedSettingsScreen$3$2$5$1$1(SettingsViewModel settingsViewModel) {
        super(1, settingsViewModel, SettingsViewModel.class, "setChristmasEffectsEnabled", "setChristmasEffectsEnabled(Z)V", 0);
    }

    private void invoke(boolean p0) {
        ((SettingsViewModel) ((CallableReference) this).receiver).setChristmasEffectsEnabled(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((SettingsViewModel) ((CallableReference) this).receiver).setChristmasEffectsEnabled(((Boolean) p1).booleanValue());
        return Unit.INSTANCE;
    }
}
