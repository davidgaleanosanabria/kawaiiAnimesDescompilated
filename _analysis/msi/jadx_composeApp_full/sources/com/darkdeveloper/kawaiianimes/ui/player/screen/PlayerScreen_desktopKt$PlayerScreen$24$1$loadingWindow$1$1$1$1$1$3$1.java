package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$3$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$3$1(PlayerViewModel playerViewModel) {
        super(1, playerViewModel, PlayerViewModel.class, "seekTo", "seekTo(J)V", 0);
    }

    private void invoke(long p0) {
        ((PlayerViewModel) ((CallableReference) this).receiver).seekTo(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((PlayerViewModel) ((CallableReference) this).receiver).seekTo(((Number) p1).longValue());
        return Unit.INSTANCE;
    }
}
