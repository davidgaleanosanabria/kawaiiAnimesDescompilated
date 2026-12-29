package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: PlayerViewModel.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000¨\u0006\u0007"}, d2 = {"stopForDesktopNavigation", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "onLeave", "Lkotlin/Function0;", "KawaiiAnimesKMP:composeApp"})
public final class PlayerViewModel_desktopKt {
    private static final Unit stopForDesktopNavigation$lambda$0() {
        return Unit.INSTANCE;
    }

    public static final void stopForDesktopNavigation(PlayerViewModel $this$stopForDesktopNavigation, PlatformPlayer platformPlayer, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter($this$stopForDesktopNavigation, "<this>");
        Intrinsics.checkNotNullParameter(platformPlayer, "platformPlayer");
        Intrinsics.checkNotNullParameter(function0, "onLeave");
        platformPlayer.pause();
        $this$stopForDesktopNavigation.saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp();
        function0.invoke();
        JobKt.cancelChildren$default(ViewModelKt.getViewModelScope($this$stopForDesktopNavigation).getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        platformPlayer.stop();
    }
}
