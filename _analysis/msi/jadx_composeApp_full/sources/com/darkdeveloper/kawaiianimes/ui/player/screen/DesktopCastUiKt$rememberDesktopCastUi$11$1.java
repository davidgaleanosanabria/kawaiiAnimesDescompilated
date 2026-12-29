package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$11$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastUiKt$rememberDesktopCastUi$11$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    DesktopCastUiKt$rememberDesktopCastUi$11$1(DesktopCastManager desktopCastManager) {
        super(1, desktopCastManager, DesktopCastManager.class, "seekTo", "seekTo(J)V", 0);
    }

    private void invoke(long p0) {
        ((DesktopCastManager) ((CallableReference) this).receiver).seekTo(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((DesktopCastManager) ((CallableReference) this).receiver).seekTo(((Number) p1).longValue());
        return Unit.INSTANCE;
    }
}
