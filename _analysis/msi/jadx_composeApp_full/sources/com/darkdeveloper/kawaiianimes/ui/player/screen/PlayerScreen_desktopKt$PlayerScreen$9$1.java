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

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$9$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ State<PlaybackState> $playbackState$delegate;
    private /* synthetic */ MutableState<Boolean> $hasPlaybackStarted$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$9$1(State<PlaybackState> state, MutableState<Boolean> mutableState, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$9$1> continuation) {
        super(2, continuation);
        this.$playbackState$delegate = state;
        this.$hasPlaybackStarted$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$9$1(this.$playbackState$delegate, this.$hasPlaybackStarted$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (PlayerScreen_desktopKt.PlayerScreen$lambda$1(this.$playbackState$delegate).isPlaying() && !PlayerScreen_desktopKt.PlayerScreen$lambda$1(this.$playbackState$delegate).isBuffering() && PlayerScreen_desktopKt.PlayerScreen$lambda$1(this.$playbackState$delegate).getDurationMs() > 0) {
            this.$hasPlaybackStarted$delegate.setValue(Boolean.valueOf(true));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
