package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastUiKt$rememberDesktopCastUi$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopCastUiKt$rememberDesktopCastUi$7$1(DesktopCastManager desktopCastManager) {
        super(0, desktopCastManager, DesktopCastManager.class, "startDiscovery", "startDiscovery()V", 0);
    }

    private void invoke() {
        ((DesktopCastManager) ((CallableReference) this).receiver).startDiscovery();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1493invoke() {
        ((DesktopCastManager) ((CallableReference) this).receiver).startDiscovery();
        return Unit.INSTANCE;
    }
}
