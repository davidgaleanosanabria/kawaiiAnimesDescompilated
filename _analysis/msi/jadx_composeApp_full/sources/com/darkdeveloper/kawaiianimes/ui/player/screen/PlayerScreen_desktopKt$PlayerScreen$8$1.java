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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$8$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {487}, nl = {488}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$8$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $controlsObscured;
    private /* synthetic */ MutableState<Boolean> $controlsVisible$delegate;
    private /* synthetic */ State<PlaybackState> $playbackState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$8$1(boolean $controlsObscured, MutableState<Boolean> mutableState, State<PlaybackState> state, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$8$1> continuation) {
        super(2, continuation);
        this.$controlsObscured = $controlsObscured;
        this.$controlsVisible$delegate = mutableState;
        this.$playbackState$delegate = state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$8$1(this.$controlsObscured, this.$controlsVisible$delegate, this.$playbackState$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (PlayerScreen_desktopKt.PlayerScreen$lambda$45(this.$controlsVisible$delegate) && PlayerScreen_desktopKt.PlayerScreen$lambda$1(this.$playbackState$delegate).isPlaying() && !this.$controlsObscured) {
                    this.label = 1;
                    if (DelayKt.delay(4000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    PlayerScreen_desktopKt.PlayerScreen$lambda$46(this.$controlsVisible$delegate, false);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                PlayerScreen_desktopKt.PlayerScreen$lambda$46(this.$controlsVisible$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
