package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$21$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {886}, nl = {887}, i = {0}, s = {"L$0"}, n = {"$this$LaunchedEffect"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$21$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$21$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ State<PlaybackState> $latestPlaybackState$delegate;
    private /* synthetic */ MutableState<PlaybackState> $overlayPlaybackState$delegate;
    private /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$21$1(State<PlaybackState> state, MutableState<PlaybackState> mutableState, MutableState<Boolean> mutableState2, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$21$1> continuation) {
        super(2, continuation);
        this.$latestPlaybackState$delegate = state;
        this.$overlayPlaybackState$delegate = mutableState;
        this.$controlsVisible$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> playerScreen_desktopKt$PlayerScreen$21$1 = new PlayerScreen_desktopKt$PlayerScreen$21$1(this.$latestPlaybackState$delegate, this.$overlayPlaybackState$delegate, this.$controlsVisible$delegate, continuation);
        playerScreen_desktopKt$PlayerScreen$21$1.L$0 = value;
        return playerScreen_desktopKt$PlayerScreen$21$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.$overlayPlaybackState$delegate.setValue(PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                this.$overlayPlaybackState$delegate.setValue(PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (PlayerScreen_desktopKt.PlayerScreen$lambda$45(this.$controlsVisible$delegate) && CoroutineScopeKt.isActive($this$LaunchedEffect)) {
            this.L$0 = $this$LaunchedEffect;
            this.label = 1;
            if (DelayKt.delay(250L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.$overlayPlaybackState$delegate.setValue(PlayerScreen_desktopKt.access$PlayerScreen$lambda$87(this.$latestPlaybackState$delegate));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
