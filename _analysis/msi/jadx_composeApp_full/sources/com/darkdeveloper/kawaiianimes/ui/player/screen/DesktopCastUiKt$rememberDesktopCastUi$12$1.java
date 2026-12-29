package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$12$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastUiKt$rememberDesktopCastUi$12$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    DesktopCastUiKt$rememberDesktopCastUi$12$1(DesktopCastManager desktopCastManager) {
        super(1, desktopCastManager, DesktopCastManager.class, "setVolume", "setVolume(F)V", 0);
    }

    private void invoke(float p0) {
        ((DesktopCastManager) ((CallableReference) this).receiver).setVolume(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((DesktopCastManager) ((CallableReference) this).receiver).setVolume(((Number) p1).floatValue());
        return Unit.INSTANCE;
    }
}
