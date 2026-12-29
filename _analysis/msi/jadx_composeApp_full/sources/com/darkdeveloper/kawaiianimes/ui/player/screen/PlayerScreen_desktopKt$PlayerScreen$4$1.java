package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerEvent;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {376}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$4$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ SnackbarHostState $snackbarHostState;
    private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
    private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
    private /* synthetic */ MutableState<Function0<Unit>> $dismissControlMenu$delegate;
    private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;
    private /* synthetic */ AtomicBoolean $preserveDesktopSessionRef;
    private /* synthetic */ PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 $changingEpisodeRef;
    private /* synthetic */ Function0<Unit> $disposeOverlayWindows;
    private /* synthetic */ MutableState<PlayerScreen_desktopKt.PendingNav> $pendingNavigation$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$4$1(PlayerViewModel $viewModel, CoroutineScope $scope, PlatformPlayer $platformPlayer, SnackbarHostState $snackbarHostState, State<PlayerUiState> state, State<DesktopCastUi> state2, MutableState<Function0<Unit>> mutableState, MutableState<DesktopPlayerDialog> mutableState2, AtomicBoolean $preserveDesktopSessionRef, PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 $changingEpisodeRef, Function0<Unit> function0, MutableState<PlayerScreen_desktopKt.PendingNav> mutableState3, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$4$1> continuation) {
        super(2, continuation);
        this.$viewModel = $viewModel;
        this.$scope = $scope;
        this.$platformPlayer = $platformPlayer;
        this.$snackbarHostState = $snackbarHostState;
        this.$currentUiState$delegate = state;
        this.$currentCastUi$delegate = state2;
        this.$dismissControlMenu$delegate = mutableState;
        this.$playerDialog$delegate = mutableState2;
        this.$preserveDesktopSessionRef = $preserveDesktopSessionRef;
        this.$changingEpisodeRef = $changingEpisodeRef;
        this.$disposeOverlayWindows = function0;
        this.$pendingNavigation$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$4$1(this.$viewModel, this.$scope, this.$platformPlayer, this.$snackbarHostState, this.$currentUiState$delegate, this.$currentCastUi$delegate, this.$dismissControlMenu$delegate, this.$playerDialog$delegate, this.$preserveDesktopSessionRef, this.$changingEpisodeRef, this.$disposeOverlayWindows, this.$pendingNavigation$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SharedFlow<PlayerEvent> events = this.$viewModel.getEvents();
                final CoroutineScope coroutineScope = this.$scope;
                final PlayerViewModel playerViewModel = this.$viewModel;
                final PlatformPlayer platformPlayer = this.$platformPlayer;
                final SnackbarHostState snackbarHostState = this.$snackbarHostState;
                final State<PlayerUiState> state = this.$currentUiState$delegate;
                final State<DesktopCastUi> state2 = this.$currentCastUi$delegate;
                final MutableState<Function0<Unit>> mutableState = this.$dismissControlMenu$delegate;
                final MutableState<DesktopPlayerDialog> mutableState2 = this.$playerDialog$delegate;
                final AtomicBoolean atomicBoolean = this.$preserveDesktopSessionRef;
                final PlayerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 playerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1 = this.$changingEpisodeRef;
                final Function0<Unit> function0 = this.$disposeOverlayWindows;
                final MutableState<PlayerScreen_desktopKt.PendingNav> mutableState3 = this.$pendingNavigation$delegate;
                this.label = 1;
                if (events.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$4$1.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    private Object emit$a375dd0$fa9723f(PlayerEvent event) throws NoWhenBranchMatchedException {
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), PlayerEvent.ShowSnackbar.class, PlayerEvent.AutoNextEpisode.class, PlayerEvent.ShowPointsDialog.class, PlayerEvent.ProceedEpisodeChange.class).dynamicInvoker().invoke(event, 0) /* invoke-custom */) {
                            case 0:
                                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00471(snackbarHostState, event, null), 3, (Object) null);
                                break;
                            case 1:
                                Integer nextEpisodeNumber = PlayerScreen_desktopKt.PlayerScreen$lambda$2(state).getNextEpisodeNumber();
                                if (nextEpisodeNumber != null) {
                                    PlayerViewModel playerViewModel2 = playerViewModel;
                                    int p0 = nextEpisodeNumber.intValue();
                                    playerViewModel2.requestEpisodeChangeTarget(p0);
                                }
                                break;
                            case 2:
                                if (!((Boolean) playerViewModel.getCanSpendPoints().getValue()).booleanValue()) {
                                    return Unit.INSTANCE;
                                }
                                playerViewModel.cancelCountdown();
                                platformPlayer.pause();
                                if (PlayerScreen_desktopKt.PlayerScreen$lambda$21(state2).isCasting()) {
                                    PlayerScreen_desktopKt.PlayerScreen$lambda$21(state2).getOnPause().invoke();
                                }
                                Function0 function0PlayerScreen$lambda$33 = PlayerScreen_desktopKt.PlayerScreen$lambda$33(mutableState);
                                if (function0PlayerScreen$lambda$33 != null) {
                                    function0PlayerScreen$lambda$33.invoke();
                                }
                                mutableState2.setValue(new DesktopPlayerDialog.Points(((PlayerEvent.ShowPointsDialog) event).getTargetEpisode(), ((PlayerEvent.ShowPointsDialog) event).getPointsAvailable()));
                                break;
                                break;
                            case 3:
                                mutableState2.setValue(null);
                                PlayerScreen_desktopKt.access$PlayerScreen$requestEpisodeChange(atomicBoolean, playerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1, playerViewModel, platformPlayer, function0, state2, state, mutableState3, ((PlayerEvent.ProceedEpisodeChange) event).getTargetEpisode());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$4$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: PlayerScreen.desktop.kt */
                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$4$1$1$1.class */
                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                    @DebugMetadata(f = "PlayerScreen.desktop.kt", l = {380}, nl = {381}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$4$1$1$1", v = 2)
                    static final class C00471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        private int label;
                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                        private /* synthetic */ PlayerEvent $event;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00471(SnackbarHostState $snackbarHostState, PlayerEvent $event, Continuation<? super C00471> continuation) {
                            super(2, continuation);
                            this.$snackbarHostState = $snackbarHostState;
                            this.$event = $event;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                            return new C00471(this.$snackbarHostState, this.$event, continuation);
                        }

                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object $result) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    this.label = 1;
                                    if (SnackbarHostState.showSnackbar$default(this.$snackbarHostState, ((PlayerEvent.ShowSnackbar) this.$event).getMessage(), (String) null, false, (SnackbarDuration) null, (Continuation) this, 14, (Object) null) == coroutine_suspended) {
                                        return coroutine_suspended;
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

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) throws NoWhenBranchMatchedException {
                        PlayerEvent playerEvent = (PlayerEvent) value;
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), PlayerEvent.ShowSnackbar.class, PlayerEvent.AutoNextEpisode.class, PlayerEvent.ShowPointsDialog.class, PlayerEvent.ProceedEpisodeChange.class).dynamicInvoker().invoke(playerEvent, 0) /* invoke-custom */) {
                            case 0:
                                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00471(snackbarHostState, playerEvent, null), 3, (Object) null);
                                break;
                            case 1:
                                Integer nextEpisodeNumber = PlayerScreen_desktopKt.PlayerScreen$lambda$2(state).getNextEpisodeNumber();
                                if (nextEpisodeNumber != null) {
                                    playerViewModel.requestEpisodeChangeTarget(nextEpisodeNumber.intValue());
                                }
                                break;
                            case 2:
                                if (((Boolean) playerViewModel.getCanSpendPoints().getValue()).booleanValue()) {
                                    playerViewModel.cancelCountdown();
                                    platformPlayer.pause();
                                    if (PlayerScreen_desktopKt.PlayerScreen$lambda$21(state2).isCasting()) {
                                        PlayerScreen_desktopKt.PlayerScreen$lambda$21(state2).getOnPause().invoke();
                                    }
                                    Function0 function0PlayerScreen$lambda$33 = PlayerScreen_desktopKt.PlayerScreen$lambda$33(mutableState);
                                    if (function0PlayerScreen$lambda$33 != null) {
                                        function0PlayerScreen$lambda$33.invoke();
                                    }
                                    mutableState2.setValue(new DesktopPlayerDialog.Points(((PlayerEvent.ShowPointsDialog) playerEvent).getTargetEpisode(), ((PlayerEvent.ShowPointsDialog) playerEvent).getPointsAvailable()));
                                }
                                break;
                            case 3:
                                mutableState2.setValue(null);
                                PlayerScreen_desktopKt.access$PlayerScreen$requestEpisodeChange(atomicBoolean, playerScreen_desktopKt$PlayerScreen$changingEpisodeRef$1$1, playerViewModel, platformPlayer, function0, state2, state, mutableState3, ((PlayerEvent.ProceedEpisodeChange) playerEvent).getTargetEpisode());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
