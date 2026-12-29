package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCastUi.kt", l = {102}, nl = {103}, i = {0}, s = {"L$0"}, n = {"message"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUiKt$rememberDesktopCastUi$4$1", v = 2)
final class DesktopCastUiKt$rememberDesktopCastUi$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private int label;
    private /* synthetic */ State<String> $castError$delegate;
    private /* synthetic */ boolean $isCasting;
    private /* synthetic */ long $castPositionMs;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ SnackbarHostState $snackbarHostState;
    private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;
    private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastUiKt$rememberDesktopCastUi$4$1(State<String> state, boolean $isCasting, long $castPositionMs, PlatformPlayer $platformPlayer, PlayerViewModel $viewModel, SnackbarHostState $snackbarHostState, MutableState<Boolean> mutableState, State<PlayerUiState> state2, Continuation<? super DesktopCastUiKt$rememberDesktopCastUi$4$1> continuation) {
        super(2, continuation);
        this.$castError$delegate = state;
        this.$isCasting = $isCasting;
        this.$castPositionMs = $castPositionMs;
        this.$platformPlayer = $platformPlayer;
        this.$viewModel = $viewModel;
        this.$snackbarHostState = $snackbarHostState;
        this.$resumeLocalIfCastFails$delegate = mutableState;
        this.$currentUiState$delegate = state2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCastUiKt$rememberDesktopCastUi$4$1(this.$castError$delegate, this.$isCasting, this.$castPositionMs, this.$platformPlayer, this.$viewModel, this.$snackbarHostState, this.$resumeLocalIfCastFails$delegate, this.$currentUiState$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strRememberDesktopCastUi$lambda$2 = DesktopCastUiKt.rememberDesktopCastUi$lambda$2(this.$castError$delegate);
                if (strRememberDesktopCastUi$lambda$2 != null) {
                    boolean z = this.$isCasting;
                    long j = this.$castPositionMs;
                    PlatformPlayer platformPlayer = this.$platformPlayer;
                    PlayerViewModel playerViewModel = this.$viewModel;
                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                    MutableState<Boolean> mutableState = this.$resumeLocalIfCastFails$delegate;
                    State<PlayerUiState> state = this.$currentUiState$delegate;
                    if (DesktopCastUiKt.rememberDesktopCastUi$lambda$8(mutableState) && !z && DesktopCastUiKt.rememberDesktopCastUi$lambda$10(state).getError() == null && !DesktopCastUiKt.rememberDesktopCastUi$lambda$10(state).getAdInProgress()) {
                        if (j > 0) {
                            platformPlayer.seekTo(j);
                        }
                        playerViewModel.play();
                    }
                    if (!z) {
                        DesktopCastUiKt.rememberDesktopCastUi$lambda$9(mutableState, false);
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(strRememberDesktopCastUi$lambda$2);
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, strRememberDesktopCastUi$lambda$2, (String) null, false, (SnackbarDuration) null, this, 14, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
