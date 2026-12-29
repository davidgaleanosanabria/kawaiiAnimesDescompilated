package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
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

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {406}, nl = {408}, i = {0}, s = {"L$1"}, n = {"warning"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$5$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private PlatformPlayer L$0$5f790d9c;
    private Object L$1;
    private int label;
    private /* synthetic */ State<String> $playbackWarning$delegate;
    private /* synthetic */ SnackbarHostState $snackbarHostState;
    private /* synthetic */ PlatformPlayer $platformPlayer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerScreen_desktopKt$PlayerScreen$5$1(State<String> state, SnackbarHostState $snackbarHostState, PlatformPlayer $platformPlayer, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$5$1> continuation) {
        super(2, continuation);
        this.$playbackWarning$delegate = state;
        this.$snackbarHostState = $snackbarHostState;
        this.$platformPlayer = $platformPlayer;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$5$1(this.$playbackWarning$delegate, this.$snackbarHostState, this.$platformPlayer, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        PlatformPlayer platformPlayer;
        Object objShowSnackbar$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String strPlayerScreen$lambda$3 = PlayerScreen_desktopKt.PlayerScreen$lambda$3(this.$playbackWarning$delegate);
                    if (strPlayerScreen$lambda$3 != null) {
                        SnackbarHostState snackbarHostState = this.$snackbarHostState;
                        platformPlayer = this.$platformPlayer;
                        this.L$0$5f790d9c = platformPlayer;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(strPlayerScreen$lambda$3);
                        this.label = 1;
                        objShowSnackbar$default = SnackbarHostState.showSnackbar$default(snackbarHostState, strPlayerScreen$lambda$3, (String) null, false, (SnackbarDuration) null, this, 14, (Object) null);
                        if (objShowSnackbar$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        platformPlayer.clearWarning$KawaiiAnimesKMP_composeApp();
                    }
                    return Unit.INSTANCE;
                case 1:
                    platformPlayer = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objShowSnackbar$default = $result;
                    platformPlayer.clearWarning$KawaiiAnimesKMP_composeApp();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            platformPlayer.clearWarning$KawaiiAnimesKMP_composeApp();
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
