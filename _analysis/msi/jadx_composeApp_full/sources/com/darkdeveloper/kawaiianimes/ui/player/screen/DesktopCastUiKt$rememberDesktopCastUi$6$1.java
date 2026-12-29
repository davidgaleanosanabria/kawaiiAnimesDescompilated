package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCastUiKt$rememberDesktopCastUi$6$1 extends FunctionReferenceImpl implements Function1<CastDevice, Unit> {
    private /* synthetic */ Function0<Unit> $onDismissPicker;
    private /* synthetic */ DesktopCastManager $castManager;
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ State<PlaybackState> $currentPlayback$delegate;
    private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastUiKt$rememberDesktopCastUi$6$1(Function0<Unit> function0, DesktopCastManager $castManager, CoroutineScope $scope, State<PlayerUiState> state, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<PlaybackState> state2, MutableState<Boolean> mutableState) {
        super(1, Intrinsics.Kotlin.class, "selectDevice", "rememberDesktopCastUi$selectDevice(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;)V", 0);
        this.$onDismissPicker = function0;
        this.$castManager = $castManager;
        this.$scope = $scope;
        this.$currentUiState$delegate = state;
        this.$viewModel = $viewModel;
        this.$platformPlayer = $platformPlayer;
        this.$currentPlayback$delegate = state2;
        this.$resumeLocalIfCastFails$delegate = mutableState;
    }

    private void invoke(CastDevice p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        DesktopCastUiKt.access$rememberDesktopCastUi$selectDevice(this.$onDismissPicker, this.$castManager, this.$scope, this.$currentUiState$delegate, this.$viewModel, this.$platformPlayer, this.$currentPlayback$delegate, this.$resumeLocalIfCastFails$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        CastDevice castDevice = (CastDevice) p1;
        Intrinsics.checkNotNullParameter(castDevice, "p0");
        DesktopCastUiKt.access$rememberDesktopCastUi$selectDevice(this.$onDismissPicker, this.$castManager, this.$scope, this.$currentUiState$delegate, this.$viewModel, this.$platformPlayer, this.$currentPlayback$delegate, this.$resumeLocalIfCastFails$delegate, castDevice);
        return Unit.INSTANCE;
    }
}
