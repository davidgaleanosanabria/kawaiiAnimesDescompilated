package com.darkdeveloper.kawaiianimes.ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt$SharedSettingsScreen$3$2$6$8$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SettingsScreenKt$SharedSettingsScreen$3$2$6$8$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SettingsScreenKt$SharedSettingsScreen$3$2$6$8$1$1$1(SettingsViewModel settingsViewModel) {
        super(0, settingsViewModel, SettingsViewModel.class, "dismissCacheMessage", "dismissCacheMessage()V", 0);
    }

    private void invoke() {
        ((SettingsViewModel) ((CallableReference) this).receiver).dismissCacheMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1824invoke() {
        ((SettingsViewModel) ((CallableReference) this).receiver).dismissCacheMessage();
        return Unit.INSTANCE;
    }
}
