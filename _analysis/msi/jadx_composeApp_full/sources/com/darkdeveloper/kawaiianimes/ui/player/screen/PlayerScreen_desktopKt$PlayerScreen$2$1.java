package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerScreen_desktopKt$PlayerScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerScreen.desktop.kt", l = {353}, nl = {354}, i = {0}, s = {"L$0"}, n = {"nav"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerScreen_desktopKt$PlayerScreen$2$1", v = 2)
final class PlayerScreen_desktopKt$PlayerScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private PlayerScreen_desktopKt.PendingNav L$0$5f790d9c;
    private int label;
    private /* synthetic */ Function3<Integer, Integer, String, Unit> $onNavigateToEpisode;
    private /* synthetic */ MutableState<PlayerScreen_desktopKt.PendingNav> $pendingNavigation$delegate;
    private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PlayerScreen_desktopKt$PlayerScreen$2$1(Function3<? super Integer, ? super Integer, ? super String, Unit> function3, MutableState<PlayerScreen_desktopKt.PendingNav> mutableState, State<PlayerUiState> state, Continuation<? super PlayerScreen_desktopKt$PlayerScreen$2$1> continuation) {
        super(2, continuation);
        this.$onNavigateToEpisode = function3;
        this.$pendingNavigation$delegate = mutableState;
        this.$currentUiState$delegate = state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerScreen_desktopKt$PlayerScreen$2$1(this.$onNavigateToEpisode, this.$pendingNavigation$delegate, this.$currentUiState$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        PlayerScreen_desktopKt.PendingNav nav;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PlayerScreen_desktopKt.PendingNav pendingNavPlayerScreen$lambda$23 = PlayerScreen_desktopKt.PlayerScreen$lambda$23(this.$pendingNavigation$delegate);
                if (pendingNavPlayerScreen$lambda$23 == null) {
                    return Unit.INSTANCE;
                }
                nav = pendingNavPlayerScreen$lambda$23;
                this.L$0$5f790d9c = nav;
                this.label = 1;
                if (DelayKt.delay(100L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                nav = this.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$onNavigateToEpisode.invoke(Boxing.boxInt(PlayerScreen_desktopKt.PlayerScreen$lambda$2(this.$currentUiState$delegate).getAnimeId()), Boxing.boxInt(nav.getTargetEpisode()), nav.getLanguage());
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
