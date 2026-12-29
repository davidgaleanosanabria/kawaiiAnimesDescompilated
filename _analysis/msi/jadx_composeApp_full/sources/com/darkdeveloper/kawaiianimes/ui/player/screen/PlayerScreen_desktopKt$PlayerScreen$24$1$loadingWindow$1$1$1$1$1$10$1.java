package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$10$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$10$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    PlayerScreen_desktopKt$PlayerScreen$24$1$loadingWindow$1$1$1$1$1$10$1(PlayerViewModel playerViewModel) {
        super(1, playerViewModel, PlayerViewModel.class, "changeLanguage", "changeLanguage(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PlayerViewModel) ((CallableReference) this).receiver).changeLanguage(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((PlayerViewModel) ((CallableReference) this).receiver).changeLanguage(str);
        return Unit.INSTANCE;
    }
}
