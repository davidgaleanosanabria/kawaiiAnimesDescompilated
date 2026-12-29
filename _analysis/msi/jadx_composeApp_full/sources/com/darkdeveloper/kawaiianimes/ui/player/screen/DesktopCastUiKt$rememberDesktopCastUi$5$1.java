package com.darkdeveloper.kawaiianimes.ui.player.screen;

import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCastUi.kt", l = {117}, nl = {118}, i = {0}, s = {"L$3"}, n = {"url"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUiKt$rememberDesktopCastUi$5$1", v = 2)
final class DesktopCastUiKt$rememberDesktopCastUi$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private DesktopCastManager L$0$5f790d9c;
    private PlayerUiState L$1$5f790d9c;
    private Object L$2;
    private Object L$3;
    private int label;
    private /* synthetic */ CastPlaybackState $state;
    private /* synthetic */ PlayerUiState $uiState;
    private /* synthetic */ DesktopCastManager $castManager;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ String $mediaKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastUiKt$rememberDesktopCastUi$5$1(CastPlaybackState $state, PlayerUiState $uiState, DesktopCastManager $castManager, PlatformPlayer $platformPlayer, PlayerViewModel $viewModel, String $mediaKey, Continuation<? super DesktopCastUiKt$rememberDesktopCastUi$5$1> continuation) {
        super(2, continuation);
        this.$state = $state;
        this.$uiState = $uiState;
        this.$castManager = $castManager;
        this.$platformPlayer = $platformPlayer;
        this.$viewModel = $viewModel;
        this.$mediaKey = $mediaKey;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCastUiKt$rememberDesktopCastUi$5$1(this.$state, this.$uiState, this.$castManager, this.$platformPlayer, this.$viewModel, this.$mediaKey, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0101  */
    public final Object invokeSuspend(Object $result) {
        String url;
        String str;
        PlayerUiState playerUiState;
        DesktopCastManager desktopCastManager;
        Object objCastStartPositionMs;
        Long l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CastPlaybackState castPlaybackState = this.$state;
                boolean z = castPlaybackState != null && castPlaybackState.getAwaitingMedia();
                if (!z || this.$uiState.isLoading() || this.$uiState.isAdPending() || this.$uiState.getAdInProgress()) {
                    return Unit.INSTANCE;
                }
                if (this.$uiState.getError() != null) {
                    this.$castManager.stop();
                    return Unit.INSTANCE;
                }
                String streamUrl = this.$uiState.getStreamUrl();
                if (streamUrl != null) {
                    PlatformPlayer platformPlayer = this.$platformPlayer;
                    PlayerViewModel playerViewModel = this.$viewModel;
                    desktopCastManager = this.$castManager;
                    playerUiState = this.$uiState;
                    str = this.$mediaKey;
                    url = streamUrl;
                    platformPlayer.pause();
                    this.L$0$5f790d9c = desktopCastManager;
                    this.L$1$5f790d9c = playerUiState;
                    this.L$2 = str;
                    this.L$3 = url;
                    this.label = 1;
                    objCastStartPositionMs = playerViewModel.castStartPositionMs(this);
                    if (objCastStartPositionMs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    l = (Long) objCastStartPositionMs;
                    if (l != null) {
                        long start = l.longValue();
                        desktopCastManager.castMedia(url, playerUiState.getStreamHeaders(), playerUiState.getAnimeName() + " · Episodio " + playerUiState.getEpisodeNumber(), playerUiState.getAnimePoster(), start, str);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                url = (String) this.L$3;
                str = (String) this.L$2;
                playerUiState = this.L$1$5f790d9c;
                desktopCastManager = this.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objCastStartPositionMs = $result;
                l = (Long) objCastStartPositionMs;
                if (l != null) {
                    long start2 = l.longValue();
                    desktopCastManager.castMedia(url, playerUiState.getStreamHeaders(), playerUiState.getAnimeName() + " · Episodio " + playerUiState.getEpisodeNumber(), playerUiState.getAnimePoster(), start2, str);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
