package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$9$1 extends FunctionReferenceImpl implements Function1<ResolvedServer, Unit> {
    PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$9$1(PlayerViewModel playerViewModel) {
        super(1, playerViewModel, PlayerViewModel.class, "switchToServer", "switchToServer(Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;)V", 0);
    }

    private void invoke(ResolvedServer p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PlayerViewModel) ((CallableReference) this).receiver).switchToServer(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ResolvedServer resolvedServer = (ResolvedServer) p1;
        Intrinsics.checkNotNullParameter(resolvedServer, "p0");
        ((PlayerViewModel) ((CallableReference) this).receiver).switchToServer(resolvedServer);
        return Unit.INSTANCE;
    }
}
