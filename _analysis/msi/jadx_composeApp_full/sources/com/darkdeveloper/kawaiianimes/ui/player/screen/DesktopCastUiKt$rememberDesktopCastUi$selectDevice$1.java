package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackStateKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCastUi.kt", l = {131}, nl = {132}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1", v = 2)
final class DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ PlayerViewModel $viewModel;
    private /* synthetic */ String $url;
    private /* synthetic */ PlayerUiState $source;
    private /* synthetic */ PlatformPlayer $platformPlayer;
    private /* synthetic */ DesktopCastManager $castManager;
    private /* synthetic */ CastDevice $device;
    private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
    private /* synthetic */ State<PlaybackState> $currentPlayback$delegate;
    private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1(PlayerViewModel $viewModel, String $url, PlayerUiState $source, PlatformPlayer $platformPlayer, DesktopCastManager $castManager, CastDevice $device, State<PlayerUiState> state, State<PlaybackState> state2, MutableState<Boolean> mutableState, Continuation<? super DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1> continuation) {
        super(2, continuation);
        this.$viewModel = $viewModel;
        this.$url = $url;
        this.$source = $source;
        this.$platformPlayer = $platformPlayer;
        this.$castManager = $castManager;
        this.$device = $device;
        this.$currentUiState$delegate = state;
        this.$currentPlayback$delegate = state2;
        this.$resumeLocalIfCastFails$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1(this.$viewModel, this.$url, this.$source, this.$platformPlayer, this.$castManager, this.$device, this.$currentUiState$delegate, this.$currentPlayback$delegate, this.$resumeLocalIfCastFails$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objCastStartPositionMs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objCastStartPositionMs = this.$viewModel.castStartPositionMs((Continuation) this);
                if (objCastStartPositionMs == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCastStartPositionMs = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l = (Long) objCastStartPositionMs;
        if (l == null) {
            return Unit.INSTANCE;
        }
        long start = l.longValue();
        PlayerUiState current = DesktopCastUiKt.rememberDesktopCastUi$lambda$10(this.$currentUiState$delegate);
        if (Intrinsics.areEqual(current.getStreamUrl(), this.$url) && current.getAnimeId() == this.$source.getAnimeId() && current.getEpisodeNumber() == this.$source.getEpisodeNumber() && Intrinsics.areEqual(current.getSelectedLanguage(), this.$source.getSelectedLanguage())) {
            DesktopCastUiKt.rememberDesktopCastUi$lambda$9(this.$resumeLocalIfCastFails$delegate, DesktopCastUiKt.access$rememberDesktopCastUi$lambda$11(this.$currentPlayback$delegate).isPlaying());
            this.$platformPlayer.pause();
            this.$castManager.connectToDevice(this.$device);
            this.$castManager.castMedia(this.$url, this.$source.getStreamHeaders(), this.$source.getAnimeName() + " · Episodio " + this.$source.getEpisodeNumber(), this.$source.getAnimePoster(), start, CastPlaybackStateKt.castMediaKey(this.$source.getAnimeId(), this.$source.getEpisodeNumber(), this.$source.getSelectedLanguage()));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
