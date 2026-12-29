package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$11$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$11$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ PlayerError $blockingPlaybackError;
    private /* synthetic */ MutableState<Function0<Unit>> $dismissControlMenu$delegate;
    private /* synthetic */ MutableState<DesktopPlayerDialog> $playerDialog$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$11$1(PlayerError $blockingPlaybackError, MutableState<Function0<Unit>> mutableState, MutableState<DesktopPlayerDialog> mutableState2, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$11$1> continuation) {
        super(2, continuation);
        this.$blockingPlaybackError = $blockingPlaybackError;
        this.$dismissControlMenu$delegate = mutableState;
        this.$playerDialog$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$11$1(this.$blockingPlaybackError, this.$dismissControlMenu$delegate, this.$playerDialog$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$blockingPlaybackError != null) {
            Function0 function0PlayerScreen$lambda$33 = PlayerScreen_desktopKt.PlayerScreen$lambda$33(this.$dismissControlMenu$delegate);
            if (function0PlayerScreen$lambda$33 != null) {
                function0PlayerScreen$lambda$33.invoke();
            }
            this.$playerDialog$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
