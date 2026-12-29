package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$8$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$8$1 extends FunctionReferenceImpl implements Function0<Unit> {
    PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$8$1(PlayerViewModel playerViewModel) {
        super(0, playerViewModel, PlayerViewModel.class, "cancelCountdown", "cancelCountdown()V", 0);
    }

    private void invoke() {
        ((PlayerViewModel) ((CallableReference) this).receiver).cancelCountdown();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1544invoke() {
        ((PlayerViewModel) ((CallableReference) this).receiver).cancelCountdown();
        return Unit.INSTANCE;
    }
}
