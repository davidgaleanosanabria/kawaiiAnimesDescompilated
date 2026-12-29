/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.JobKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000\u00a8\u0006\u0007"}, d2={"stopForDesktopNavigation", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "onLeave", "Lkotlin/Function0;", "KawaiiAnimesKMP:composeApp"})
public final class PlayerViewModel_desktopKt {
    /*
     * WARNING - void declaration
     */
    public static final void stopForDesktopNavigation(PlayerViewModel $this$stopForDesktopNavigation, PlatformPlayer platformPlayer, Function0<Unit> onLeave) {
        void var1_1;
        PlayerViewModel playerViewModel;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)$this$stopForDesktopNavigation), (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)platformPlayer, (String)"platformPlayer");
        Intrinsics.checkNotNullParameter(onLeave, (String)"onLeave");
        platformPlayer.pause();
        $this$stopForDesktopNavigation.saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp();
        var2_2.invoke();
        JobKt.cancelChildren$default((CoroutineContext)ViewModelKt.getViewModelScope((ViewModel)playerViewModel).getCoroutineContext(), null, (int)1, null);
        var1_1.stop();
    }

    public static /* synthetic */ void stopForDesktopNavigation$default$4dda8007(PlayerViewModel playerViewModel, PlatformPlayer platformPlayer, Function0 function0, int n) {
        function0 = PlayerViewModel_desktopKt::stopForDesktopNavigation$lambda$0;
        PlayerViewModel_desktopKt.stopForDesktopNavigation(playerViewModel, platformPlayer, (Function0<Unit>)function0);
    }

    private static final Unit stopForDesktopNavigation$lambda$0() {
        return Unit.INSTANCE;
    }
}

