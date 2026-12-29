package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import java.awt.Window;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.JWindow;
import javax.swing.SwingUtilities;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$24$1$job$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {1178}, nl = {1179}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$24$1$job$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$24$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ AtomicBoolean $overlayClosingRef;
    private /* synthetic */ Ref.BooleanRef $ownerIsActive;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ Window $mainWindow;
    private /* synthetic */ boolean $isWindows;
    private /* synthetic */ State<Boolean> $currentIsFullscreen;
    private /* synthetic */ JWindow $controlsWindow;
    private /* synthetic */ State<PlayerUiState> $currentUiState;
    private /* synthetic */ State<DesktopPlayerDialog> $currentDialog;
    private /* synthetic */ State<Boolean> $currentHasPlaybackStarted;
    private /* synthetic */ AtomicReference<JWindow> $loadingWindowRef;
    private /* synthetic */ State<DesktopCastUi> $currentCastUi$delegate;
    private /* synthetic */ State<Boolean> $currentControlsVisible;
    private /* synthetic */ State<Boolean> $currentBufferingVisible;
    private /* synthetic */ State<DesktopSeekFeedback> $currentSeekFeedback;
    private /* synthetic */ State<Boolean> $currentShowLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PlayerScreen_desktopKt$PlayerScreen$24$1$job$1(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State<Boolean> state, JWindow $controlsWindow, State<PlayerUiState> state2, State<? extends DesktopPlayerDialog> state3, State<Boolean> state4, AtomicReference<JWindow> atomicReference, State<DesktopCastUi> state5, State<Boolean> state6, State<Boolean> state7, State<DesktopSeekFeedback> state8, State<Boolean> state9, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$24$1$job$1> continuation) {
        super(2, continuation);
        this.$overlayClosingRef = $overlayClosingRef;
        this.$ownerIsActive = $ownerIsActive;
        this.$platformPlayer = $platformPlayer;
        this.$mainWindow = $mainWindow;
        this.$isWindows = $isWindows;
        this.$currentIsFullscreen = state;
        this.$controlsWindow = $controlsWindow;
        this.$currentUiState = state2;
        this.$currentDialog = state3;
        this.$currentHasPlaybackStarted = state4;
        this.$loadingWindowRef = atomicReference;
        this.$currentCastUi$delegate = state5;
        this.$currentControlsVisible = state6;
        this.$currentBufferingVisible = state7;
        this.$currentSeekFeedback = state8;
        this.$currentShowLoading = state9;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> playerScreen_desktopKt$PlayerScreen$24$1$job$1 = new PlayerScreen_desktopKt$PlayerScreen$24$1$job$1(this.$overlayClosingRef, this.$ownerIsActive, this.$platformPlayer, this.$mainWindow, this.$isWindows, this.$currentIsFullscreen, this.$controlsWindow, this.$currentUiState, this.$currentDialog, this.$currentHasPlaybackStarted, this.$loadingWindowRef, this.$currentCastUi$delegate, this.$currentControlsVisible, this.$currentBufferingVisible, this.$currentSeekFeedback, this.$currentShowLoading, continuation);
        playerScreen_desktopKt$PlayerScreen$24$1$job$1.L$0 = value;
        return playerScreen_desktopKt$PlayerScreen$24$1$job$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                AtomicBoolean atomicBoolean = this.$overlayClosingRef;
                Ref.BooleanRef booleanRef = this.$ownerIsActive;
                PlatformPlayer platformPlayer = this.$platformPlayer;
                Window window = this.$mainWindow;
                boolean z = this.$isWindows;
                State<Boolean> state = this.$currentIsFullscreen;
                JWindow jWindow = this.$controlsWindow;
                State<PlayerUiState> state2 = this.$currentUiState;
                State<DesktopPlayerDialog> state3 = this.$currentDialog;
                State<Boolean> state4 = this.$currentHasPlaybackStarted;
                AtomicReference<JWindow> atomicReference = this.$loadingWindowRef;
                State<DesktopCastUi> state5 = this.$currentCastUi$delegate;
                State<Boolean> state6 = this.$currentControlsVisible;
                State<Boolean> state7 = this.$currentBufferingVisible;
                State<DesktopSeekFeedback> state8 = this.$currentSeekFeedback;
                State<Boolean> state9 = this.$currentShowLoading;
                SwingUtilities.invokeLater(() -> {
                    invokeSuspend$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
                });
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (CoroutineScopeKt.isActive($this$launch)) {
            this.L$0 = $this$launch;
            this.label = 1;
            if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AtomicBoolean atomicBoolean2 = this.$overlayClosingRef;
            Ref.BooleanRef booleanRef2 = this.$ownerIsActive;
            PlatformPlayer platformPlayer2 = this.$platformPlayer;
            Window window2 = this.$mainWindow;
            boolean z2 = this.$isWindows;
            State<Boolean> state10 = this.$currentIsFullscreen;
            JWindow jWindow2 = this.$controlsWindow;
            State<PlayerUiState> state11 = this.$currentUiState;
            State<DesktopPlayerDialog> state12 = this.$currentDialog;
            State<Boolean> state13 = this.$currentHasPlaybackStarted;
            AtomicReference<JWindow> atomicReference2 = this.$loadingWindowRef;
            State<DesktopCastUi> state14 = this.$currentCastUi$delegate;
            State<Boolean> state15 = this.$currentControlsVisible;
            State<Boolean> state16 = this.$currentBufferingVisible;
            State<DesktopSeekFeedback> state17 = this.$currentSeekFeedback;
            State<Boolean> state18 = this.$currentShowLoading;
            SwingUtilities.invokeLater(() -> {
                invokeSuspend$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
            });
        }
        return Unit.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(AtomicBoolean $overlayClosingRef, Ref.BooleanRef $ownerIsActive, PlatformPlayer $platformPlayer, Window $mainWindow, boolean $isWindows, State $currentIsFullscreen, JWindow $controlsWindow, State $currentUiState, State $currentDialog, State $currentHasPlaybackStarted, AtomicReference $loadingWindowRef, State $currentCastUi$delegate, State $currentControlsVisible, State $currentBufferingVisible, State $currentSeekFeedback, State $currentShowLoading) {
        PlayerScreen_desktopKt.PlayerScreen$lambda$94$0$syncOverlayBounds($overlayClosingRef, $ownerIsActive, $platformPlayer, $mainWindow, $isWindows, $currentIsFullscreen, $controlsWindow, $currentUiState, $currentDialog, $currentHasPlaybackStarted, $loadingWindowRef, $currentCastUi$delegate, $currentControlsVisible, $currentBufferingVisible, $currentSeekFeedback, $currentShowLoading);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
