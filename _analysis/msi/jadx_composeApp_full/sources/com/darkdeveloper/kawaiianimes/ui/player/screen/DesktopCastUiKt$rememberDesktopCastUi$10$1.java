package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$10$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastUiKt$rememberDesktopCastUi$10$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ DesktopCastManager $castManager;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ State<CastPlaybackState> $currentState$delegate;
    private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastUiKt$rememberDesktopCastUi$10$1(DesktopCastManager $castManager, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<CastPlaybackState> state, MutableState<Boolean> mutableState) {
        super(0, Intrinsics.Kotlin.class, "stopCasting", "rememberDesktopCastUi$stopCasting(Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$castManager = $castManager;
        this.$viewModel = $viewModel;
        this.$platformPlayer = $platformPlayer;
        this.$currentState$delegate = state;
        this.$resumeLocalIfCastFails$delegate = mutableState;
    }

    private void invoke() {
        DesktopCastUiKt.access$rememberDesktopCastUi$stopCasting(this.$castManager, this.$viewModel, this.$platformPlayer, this.$currentState$delegate, this.$resumeLocalIfCastFails$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1492invoke() {
        DesktopCastUiKt.access$rememberDesktopCastUi$stopCasting(this.$castManager, this.$viewModel, this.$platformPlayer, this.$currentState$delegate, this.$resumeLocalIfCastFails$delegate);
        return Unit.INSTANCE;
    }
}
