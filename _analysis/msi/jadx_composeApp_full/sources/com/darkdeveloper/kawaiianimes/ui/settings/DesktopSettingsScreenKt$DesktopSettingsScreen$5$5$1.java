package com.darkdeveloper.kawaiianimes.ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$5$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSettingsScreenKt$DesktopSettingsScreen$5$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopSettingsScreenKt$DesktopSettingsScreen$5$5$1(SettingsViewModel settingsViewModel) {
        super(0, settingsViewModel, SettingsViewModel.class, "dismissCacheMessage", "dismissCacheMessage()V", 0);
    }

    private void invoke() {
        ((SettingsViewModel) ((CallableReference) this).receiver).dismissCacheMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1814invoke() {
        ((SettingsViewModel) ((CallableReference) this).receiver).dismissCacheMessage();
        return Unit.INSTANCE;
    }
}
