package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackStateKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: DesktopCastUi.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001b\u0002\b\u0012¢\u0006\u0002\u0010\u0011¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002"}, d2 = {"rememberDesktopCastUi", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "showPicker", "", "onDismissPicker", "Lkotlin/Function0;", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/material3/SnackbarHostState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "remote", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "castError", "", "connected", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "lastDevice", "resumeLocalIfCastFails", "currentUiState", "currentPlayback", "currentState"})
@SourceDebugExtension({"SMAP\nDesktopCastUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastUi.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,197:1\n90#2:198\n88#2,4:199\n92#2:206\n1128#3,3:203\n1131#3,3:207\n1047#3,3:217\n1050#3,3:221\n1047#3,6:225\n1047#3,6:231\n1047#3,6:237\n1047#3,6:243\n1047#3,6:249\n1047#3,6:255\n1047#3,6:261\n1047#3,6:267\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n1047#3,6:303\n1047#3,6:309\n1047#3,6:315\n1047#3,6:321\n1047#3,6:327\n1047#3,6:333\n1047#3,6:339\n869#4:210\n866#4,6:211\n867#5:220\n1#6:224\n85#7:345\n85#7:346\n85#7:347\n85#7:348\n85#7:349\n85#7:350\n85#7:351\n117#7,2:352\n85#7:354\n85#7:355\n85#7:356\n237#8,5:357\n*S KotlinDebug\n*F\n+ 1 DesktopCastUi.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt\n*L\n64#1:198\n64#1:199,4\n64#1:206\n64#1:203,3\n64#1:207,3\n65#1:217,3\n65#1:221,3\n79#1:225,6\n84#1:231,6\n89#1:237,6\n91#1:243,6\n95#1:249,6\n109#1:255,6\n166#1:261,6\n167#1:267,6\n168#1:273,6\n169#1:279,6\n170#1:285,6\n171#1:291,6\n172#1:297,6\n173#1:303,6\n174#1:309,6\n179#1:315,6\n183#1:321,6\n187#1:327,6\n188#1:333,6\n189#1:339,6\n65#1:210\n65#1:211,6\n65#1:220\n66#1:345\n67#1:346\n68#1:347\n69#1:348\n70#1:349\n71#1:350\n79#1:351\n79#1:352,2\n80#1:354\n81#1:355\n82#1:356\n86#1:357,5\n*E\n"})
public final class DesktopCastUiKt {
    private static final CastPlaybackState rememberDesktopCastUi$lambda$0(State<CastPlaybackState> state) {
        return (CastPlaybackState) state.getValue();
    }

    private static final List<CastDevice> rememberDesktopCastUi$lambda$1(State<? extends List<CastDevice>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberDesktopCastUi$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final CastDevice rememberDesktopCastUi$lambda$3(State<CastDevice> state) {
        return (CastDevice) state.getValue();
    }

    private static final CastDiscoveryState rememberDesktopCastUi$lambda$4(State<CastDiscoveryState> state) {
        return (CastDiscoveryState) state.getValue();
    }

    private static final CastDevice rememberDesktopCastUi$lambda$5(State<CastDevice> state) {
        return (CastDevice) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberDesktopCastUi$lambda$8(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberDesktopCastUi$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerUiState rememberDesktopCastUi$lambda$10(State<PlayerUiState> state) {
        return (PlayerUiState) state.getValue();
    }

    private static final PlaybackState rememberDesktopCastUi$lambda$11(State<PlaybackState> state) {
        return (PlaybackState) state.getValue();
    }

    private static final CastPlaybackState rememberDesktopCastUi$lambda$12(State<CastPlaybackState> state) {
        return (CastPlaybackState) state.getValue();
    }

    private static final DisposableEffectResult rememberDesktopCastUi$lambda$13$0(final boolean $showPicker, final DesktopCastManager $castManager, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        if ($showPicker) {
            $castManager.startDiscovery();
        }
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUiKt$rememberDesktopCastUi$lambda$13$0$$inlined$onDispose$1
            public final void dispose() {
                if ($showPicker) {
                    $castManager.stopDiscovery();
                }
            }
        };
    }

    private static final void rememberDesktopCastUi$selectDevice(Function0<Unit> function0, DesktopCastManager castManager, CoroutineScope scope, State<PlayerUiState> state, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<PlaybackState> state2, MutableState<Boolean> mutableState, CastDevice device) {
        PlayerUiState source = rememberDesktopCastUi$lambda$10(state);
        function0.invoke();
        castManager.stopDiscovery();
        String url = source.getStreamUrl();
        if (url == null) {
            return;
        }
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1($viewModel, url, source, $platformPlayer, castManager, device, state, state2, mutableState, null), 3, (Object) null);
    }

    private static final void rememberDesktopCastUi$stopCasting(DesktopCastManager castManager, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<CastPlaybackState> state, MutableState<Boolean> mutableState) {
        CastPlaybackState remoteState = rememberDesktopCastUi$lambda$12(state);
        if (remoteState == null) {
            return;
        }
        boolean resume = rememberDesktopCastUi$lambda$8(mutableState) || remoteState.isPlaying();
        rememberDesktopCastUi$lambda$9(mutableState, false);
        castManager.disconnect();
        $viewModel.updateCastState(CastPlaybackState.copy$default$6550aa16(remoteState, null, null, false, CastPhase.STOPPED, 0L, 0L, null, null, null, null, 1015));
        $platformPlayer.seekTo(remoteState.getPositionMs());
        if (resume) {
            $viewModel.play();
        }
    }

    private static final Unit rememberDesktopCastUi$lambda$20$0(DesktopCastManager $castManager, MutableState $resumeLocalIfCastFails$delegate) {
        rememberDesktopCastUi$lambda$9($resumeLocalIfCastFails$delegate, true);
        $castManager.play();
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$21$0(DesktopCastManager $castManager, MutableState $resumeLocalIfCastFails$delegate) {
        rememberDesktopCastUi$lambda$9($resumeLocalIfCastFails$delegate, false);
        $castManager.pause();
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$26$0(DesktopCastManager $castManager, State $currentState$delegate, MutableState $resumeLocalIfCastFails$delegate) {
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12($currentState$delegate);
        boolean z = castPlaybackStateRememberDesktopCastUi$lambda$12 != null && castPlaybackStateRememberDesktopCastUi$lambda$12.isPlaying();
        boolean playing = z;
        rememberDesktopCastUi$lambda$9($resumeLocalIfCastFails$delegate, !playing);
        if (playing) {
            $castManager.pause();
        } else {
            $castManager.play();
        }
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$27$0(DesktopCastManager $castManager, State $currentState$delegate, long delta) {
        CastPlaybackState remoteState = rememberDesktopCastUi$lambda$12($currentState$delegate);
        if (remoteState != null) {
            $castManager.seekTo(remoteState.getDisplayedPositionMs() + delta);
        }
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$28$0(DesktopCastManager $castManager, State $currentState$delegate, int percent) {
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12($currentState$delegate);
        Float volume = castPlaybackStateRememberDesktopCastUi$lambda$12 != null ? castPlaybackStateRememberDesktopCastUi$lambda$12.getVolume() : null;
        Float volume2 = volume;
        if (volume != null) {
            $castManager.setVolume(RangesKt.coerceIn(volume2.floatValue() + (percent / 100.0f), 0.0f, 1.0f));
        }
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$29$0(DesktopCastManager $castManager, State $currentState$delegate) {
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12($currentState$delegate);
        $castManager.setMuted(!(castPlaybackStateRememberDesktopCastUi$lambda$12 != null ? Intrinsics.areEqual(castPlaybackStateRememberDesktopCastUi$lambda$12.getMuted(), Boolean.TRUE) : false));
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$30$0(DesktopCastManager $castManager, State $currentState$delegate) {
        boolean z;
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12($currentState$delegate);
        if (castPlaybackStateRememberDesktopCastUi$lambda$12 != null) {
            CastPhase phase = castPlaybackStateRememberDesktopCastUi$lambda$12.getPhase();
            z = phase != null && phase.getOwnsPlayback();
        } else {
            z = false;
        }
        if (z) {
            $castManager.disconnect();
        }
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$31$0(PlayerViewModel $viewModel, DesktopCastManager $castManager, State $currentState$delegate, int animeId, int number, String language) {
        boolean z;
        Intrinsics.checkNotNullParameter(language, "language");
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12($currentState$delegate);
        if (castPlaybackStateRememberDesktopCastUi$lambda$12 != null) {
            CastPhase phase = castPlaybackStateRememberDesktopCastUi$lambda$12.getPhase();
            z = phase != null && phase.getOwnsPlayback();
        } else {
            z = false;
        }
        if (z) {
            $viewModel.saveProgress();
            $castManager.prepareEpisodeChange(CastPlaybackStateKt.castMediaKey(animeId, number, language));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x06a4  */
    @FunctionKeyMeta(key = -272886146, startOffset = 2381, endOffset = 8708)
    @Composable
    public static final DesktopCastUi rememberDesktopCastUi(PlayerViewModel viewModel, PlayerUiState uiState, PlaybackState playbackState, PlatformPlayer platformPlayer, SnackbarHostState snackbarHostState, boolean showPicker, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String name;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        Intrinsics.checkNotNullParameter(platformPlayer, "platformPlayer");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(function0, "onDismissPicker");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-272886146, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.rememberDesktopCastUi (DesktopCastUi.kt:62)");
        }
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(DesktopCastManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        DesktopCastManager castManager = (DesktopCastManager) obj;
        Object it$iv$iv2 = $composer.rememberedValue();
        if (it$iv$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv$iv2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv2);
            obj2 = value$iv$iv2;
        } else {
            obj2 = it$iv$iv2;
        }
        CoroutineScope scope = (CoroutineScope) obj2;
        State remote$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getPlayback(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State devices$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getAvailableDevices(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State castError$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getError(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State connected$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getConnectedDevice(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State discovery$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getDiscovery(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        State lastDevice$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getLastDevice(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
        String mediaKey = CastPlaybackStateKt.castMediaKey(uiState.getAnimeId(), uiState.getEpisodeNumber(), uiState.getSelectedLanguage());
        CastPlaybackState castPlaybackState = (CastPlaybackState) remote$delegate.getValue();
        CastPlaybackState castPlaybackState2 = castPlaybackState.matchesMedia(uiState.getAnimeId(), uiState.getEpisodeNumber(), uiState.getSelectedLanguage()) ? castPlaybackState : null;
        CastPlaybackState state = castPlaybackState2;
        if (castPlaybackState2 != null) {
            CastPhase phase = castPlaybackState2.getPhase();
            z = phase != null && phase.getOwnsPlayback();
        } else {
            z = false;
        }
        boolean isCasting = z;
        boolean z2 = state != null && state.isPlaying();
        boolean castIsPlaying = z2;
        long castPositionMs = state != null ? state.getPositionMs() : 0L;
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
            obj3 = value$iv;
        } else {
            obj3 = objRememberedValue;
        }
        MutableState resumeLocalIfCastFails$delegate = (MutableState) obj3;
        State currentUiState$delegate = SnapshotStateKt.rememberUpdatedState(uiState, $composer, PlayerUiState.$stable | (14 & ($changed >> 3)));
        State currentPlayback$delegate = SnapshotStateKt.rememberUpdatedState(playbackState, $composer, PlaybackState.$stable | (14 & ($changed >> 6)));
        State currentState$delegate = SnapshotStateKt.rememberUpdatedState(state, $composer, CastPlaybackState.$stable);
        DesktopCastManager desktopCastManager = castManager;
        Object it$iv = Boolean.valueOf(showPicker);
        boolean invalid$iv = (((($changed & 458752) ^ 196608) > 131072 && $composer.changed(showPicker)) || ($changed & 196608) == 131072) | $composer.changedInstance(castManager);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (v2) -> {
                return rememberDesktopCastUi$lambda$13$0(r0, r1, v2);
            };
            desktopCastManager = desktopCastManager;
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv2);
            obj4 = value$iv2;
        } else {
            obj4 = it$iv2;
        }
        EffectsKt.DisposableEffect(desktopCastManager, it$iv, (Function1) obj4, $composer, DesktopCastManager.$stable | (112 & ($changed >> 12)));
        PlayerViewModel playerViewModel = viewModel;
        Object it$iv3 = castManager;
        boolean invalid$iv2 = (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | $composer.changedInstance(castManager);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function2) new DesktopCastUiKt$rememberDesktopCastUi$2$1(viewModel, castManager, null);
            playerViewModel = playerViewModel;
            it$iv3 = it$iv3;
            $composer.updateRememberedValue(value$iv3);
            obj5 = value$iv3;
        } else {
            obj5 = it$iv4;
        }
        EffectsKt.LaunchedEffect(playerViewModel, it$iv3, (Function2) obj5, $composer, PlayerViewModel.$stable | (14 & $changed) | (DesktopCastManager.$stable << 3));
        Boolean boolValueOf = Boolean.valueOf(isCasting);
        Object it$iv5 = Boolean.valueOf(castIsPlaying);
        boolean invalid$iv3 = $composer.changed(isCasting) | $composer.changed(castIsPlaying);
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv4 = (Function2) new DesktopCastUiKt$rememberDesktopCastUi$3$1(isCasting, castIsPlaying, resumeLocalIfCastFails$delegate, null);
            boolValueOf = boolValueOf;
            it$iv5 = it$iv5;
            $composer.updateRememberedValue(value$iv4);
            obj6 = value$iv4;
        } else {
            obj6 = it$iv6;
        }
        EffectsKt.LaunchedEffect(boolValueOf, it$iv5, (Function2) obj6, $composer, 0);
        String strRememberDesktopCastUi$lambda$2 = rememberDesktopCastUi$lambda$2(castError$delegate);
        Object it$iv7 = Boolean.valueOf(isCasting);
        boolean invalid$iv4 = $composer.changed(castError$delegate) | $composer.changed(isCasting) | $composer.changed(currentUiState$delegate) | $composer.changed(castPositionMs) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changedInstance(platformPlayer)) || ($changed & 3072) == 2048) | (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | (((($changed & 57344) ^ 24576) > 16384 && $composer.changed(snackbarHostState)) || ($changed & 24576) == 16384);
        Object it$iv8 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
            Object value$iv5 = (Function2) new DesktopCastUiKt$rememberDesktopCastUi$4$1(castError$delegate, isCasting, castPositionMs, platformPlayer, viewModel, snackbarHostState, resumeLocalIfCastFails$delegate, currentUiState$delegate, null);
            strRememberDesktopCastUi$lambda$2 = strRememberDesktopCastUi$lambda$2;
            it$iv7 = it$iv7;
            $composer.updateRememberedValue(value$iv5);
            obj7 = value$iv5;
        } else {
            obj7 = it$iv8;
        }
        EffectsKt.LaunchedEffect(strRememberDesktopCastUi$lambda$2, it$iv7, (Function2) obj7, $composer, 0);
        Object[] objArr = new Object[7];
        objArr[0] = state != null ? Boolean.valueOf(state.getAwaitingMedia()) : null;
        objArr[1] = mediaKey;
        objArr[2] = uiState.getStreamUrl();
        objArr[3] = Boolean.valueOf(uiState.isLoading());
        objArr[4] = Boolean.valueOf(uiState.isAdPending());
        objArr[5] = Boolean.valueOf(uiState.getAdInProgress());
        objArr[6] = uiState.getError();
        Object[] objArr2 = objArr;
        boolean invalid$iv5 = $composer.changedInstance(state) | (((($changed & 112) ^ 48) > 32 && $composer.changedInstance(uiState)) || ($changed & 48) == 32) | $composer.changedInstance(castManager) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changedInstance(platformPlayer)) || ($changed & 3072) == 2048) | (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | $composer.changed(mediaKey);
        Object it$iv9 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
            Object it$iv10 = (Function2) new DesktopCastUiKt$rememberDesktopCastUi$5$1(state, uiState, castManager, platformPlayer, viewModel, mediaKey, null);
            objArr2 = objArr2;
            $composer.updateRememberedValue(it$iv10);
            obj8 = it$iv10;
        } else {
            obj8 = it$iv9;
        }
        EffectsKt.LaunchedEffect(objArr2, (Function2) obj8, $composer, 0);
        boolean z3 = (uiState.getStreamUrl() == null || uiState.isOfflineMode() || uiState.isLoading() || uiState.isAdPending() || uiState.getAdInProgress() || uiState.getError() != null || playbackState.getDurationMs() <= 0) ? false : true;
        boolean z4 = isCasting;
        CastPlaybackState castPlaybackState3 = state;
        CastDevice castDevice = (CastDevice) connected$delegate.getValue();
        if (castDevice != null) {
            name = castDevice.getName();
            if (name == null) {
                name = "TV";
            }
        } else {
            name = "TV";
        }
        List list = (List) devices$delegate.getValue();
        CastDevice castDevice2 = (CastDevice) lastDevice$delegate.getValue();
        CastDiscoveryState castDiscoveryState = (CastDiscoveryState) discovery$delegate.getValue();
        String strRememberDesktopCastUi$lambda$3 = rememberDesktopCastUi$lambda$2(castError$delegate);
        boolean invalid$iv6 = $composer.changed(currentUiState$delegate) | (((($changed & 3670016) ^ 1572864) > 1048576 && $composer.changed(function0)) || ($changed & 1572864) == 1048576) | $composer.changedInstance(castManager) | $composer.changedInstance(scope) | (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | $composer.changed(currentPlayback$delegate) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changedInstance(platformPlayer)) || ($changed & 3072) == 2048);
        Object it$iv11 = $composer.rememberedValue();
        if (invalid$iv6 || it$iv11 == Composer.Companion.getEmpty()) {
            boolean z5 = z3;
            Object value$iv6 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$6$1(function0, castManager, scope, currentUiState$delegate, viewModel, platformPlayer, currentPlayback$delegate, resumeLocalIfCastFails$delegate);
            z3 = z5;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            $composer.updateRememberedValue(value$iv6);
            obj9 = value$iv6;
        } else {
            obj9 = it$iv11;
        }
        Function1 function1 = (KFunction) obj9;
        boolean invalid$iv7 = $composer.changedInstance(castManager);
        Object it$iv12 = $composer.rememberedValue();
        if (invalid$iv7 || it$iv12 == Composer.Companion.getEmpty()) {
            boolean z6 = z3;
            Object value$iv7 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$7$1(castManager);
            z3 = z6;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            $composer.updateRememberedValue(value$iv7);
            obj10 = value$iv7;
        } else {
            obj10 = it$iv12;
        }
        Function0 function2 = (KFunction) obj10;
        boolean invalid$iv8 = $composer.changedInstance(castManager);
        Object it$iv13 = $composer.rememberedValue();
        if (invalid$iv8 || it$iv13 == Composer.Companion.getEmpty()) {
            boolean z7 = z3;
            Object value$iv8 = () -> {
                return rememberDesktopCastUi$lambda$20$0(r0, r1);
            };
            z3 = z7;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            $composer.updateRememberedValue(value$iv8);
            obj11 = value$iv8;
        } else {
            obj11 = it$iv13;
        }
        Function0 function3 = (Function0) obj11;
        boolean invalid$iv9 = $composer.changedInstance(castManager);
        Object it$iv14 = $composer.rememberedValue();
        if (invalid$iv9 || it$iv14 == Composer.Companion.getEmpty()) {
            boolean z8 = z3;
            Object value$iv9 = () -> {
                return rememberDesktopCastUi$lambda$21$0(r0, r1);
            };
            z3 = z8;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            $composer.updateRememberedValue(value$iv9);
            obj12 = value$iv9;
        } else {
            obj12 = it$iv14;
        }
        Function0 function4 = (Function0) obj12;
        boolean invalid$iv10 = $composer.changed(currentState$delegate) | $composer.changedInstance(castManager) | (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changedInstance(platformPlayer)) || ($changed & 3072) == 2048);
        Object it$iv15 = $composer.rememberedValue();
        if (invalid$iv10 || it$iv15 == Composer.Companion.getEmpty()) {
            boolean z9 = z3;
            Object value$iv10 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$10$1(castManager, viewModel, platformPlayer, currentState$delegate, resumeLocalIfCastFails$delegate);
            z3 = z9;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            $composer.updateRememberedValue(value$iv10);
            obj13 = value$iv10;
        } else {
            obj13 = it$iv15;
        }
        Function0 function5 = (KFunction) obj13;
        boolean invalid$iv11 = $composer.changedInstance(castManager);
        Object it$iv16 = $composer.rememberedValue();
        if (invalid$iv11 || it$iv16 == Composer.Companion.getEmpty()) {
            boolean z10 = z3;
            Object value$iv11 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$11$1(castManager);
            z3 = z10;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            $composer.updateRememberedValue(value$iv11);
            obj14 = value$iv11;
        } else {
            obj14 = it$iv16;
        }
        Function1 function6 = (KFunction) obj14;
        boolean invalid$iv12 = $composer.changedInstance(castManager);
        Object it$iv17 = $composer.rememberedValue();
        if (invalid$iv12 || it$iv17 == Composer.Companion.getEmpty()) {
            boolean z11 = z3;
            Object value$iv12 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$12$1(castManager);
            z3 = z11;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            $composer.updateRememberedValue(value$iv12);
            obj15 = value$iv12;
        } else {
            obj15 = it$iv17;
        }
        Function1 function7 = (KFunction) obj15;
        boolean invalid$iv13 = $composer.changedInstance(castManager);
        Object it$iv18 = $composer.rememberedValue();
        if (invalid$iv13 || it$iv18 == Composer.Companion.getEmpty()) {
            boolean z12 = z3;
            Object value$iv13 = (KFunction) new DesktopCastUiKt$rememberDesktopCastUi$13$1(castManager);
            z3 = z12;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            $composer.updateRememberedValue(value$iv13);
            obj16 = value$iv13;
        } else {
            obj16 = it$iv18;
        }
        Function1 function8 = (KFunction) obj16;
        boolean invalid$iv14 = $composer.changed(currentState$delegate) | $composer.changedInstance(castManager);
        Object it$iv19 = $composer.rememberedValue();
        if (invalid$iv14 || it$iv19 == Composer.Companion.getEmpty()) {
            boolean z13 = z3;
            Object value$iv14 = () -> {
                return rememberDesktopCastUi$lambda$26$0(r0, r1, r2);
            };
            z3 = z13;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            $composer.updateRememberedValue(value$iv14);
            obj17 = value$iv14;
        } else {
            obj17 = it$iv19;
        }
        Function0 function9 = (Function0) obj17;
        boolean invalid$iv15 = $composer.changed(currentState$delegate) | $composer.changedInstance(castManager);
        Object it$iv20 = $composer.rememberedValue();
        if (invalid$iv15 || it$iv20 == Composer.Companion.getEmpty()) {
            boolean z14 = z3;
            Object value$iv15 = (v2) -> {
                return rememberDesktopCastUi$lambda$27$0(r0, r1, v2);
            };
            z3 = z14;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            function9 = function9;
            $composer.updateRememberedValue(value$iv15);
            obj18 = value$iv15;
        } else {
            obj18 = it$iv20;
        }
        Function1 function10 = (Function1) obj18;
        boolean invalid$iv16 = $composer.changed(currentState$delegate) | $composer.changedInstance(castManager);
        Object it$iv21 = $composer.rememberedValue();
        if (invalid$iv16 || it$iv21 == Composer.Companion.getEmpty()) {
            boolean z15 = z3;
            Object value$iv16 = (v2) -> {
                return rememberDesktopCastUi$lambda$28$0(r0, r1, v2);
            };
            z3 = z15;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            function9 = function9;
            function10 = function10;
            $composer.updateRememberedValue(value$iv16);
            obj19 = value$iv16;
        } else {
            obj19 = it$iv21;
        }
        Function1 function11 = (Function1) obj19;
        boolean invalid$iv17 = $composer.changedInstance(castManager) | $composer.changed(currentState$delegate);
        Object it$iv22 = $composer.rememberedValue();
        if (invalid$iv17 || it$iv22 == Composer.Companion.getEmpty()) {
            boolean z16 = z3;
            Object value$iv17 = () -> {
                return rememberDesktopCastUi$lambda$29$0(r0, r1);
            };
            z3 = z16;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            function9 = function9;
            function10 = function10;
            function11 = function11;
            $composer.updateRememberedValue(value$iv17);
            obj20 = value$iv17;
        } else {
            obj20 = it$iv22;
        }
        Function0 function12 = (Function0) obj20;
        boolean invalid$iv18 = $composer.changed(currentState$delegate) | $composer.changedInstance(castManager);
        Object it$iv23 = $composer.rememberedValue();
        if (invalid$iv18 || it$iv23 == Composer.Companion.getEmpty()) {
            boolean z17 = z3;
            Object value$iv18 = () -> {
                return rememberDesktopCastUi$lambda$30$0(r0, r1);
            };
            z3 = z17;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            function9 = function9;
            function10 = function10;
            function11 = function11;
            function12 = function12;
            $composer.updateRememberedValue(value$iv18);
            obj21 = value$iv18;
        } else {
            obj21 = it$iv23;
        }
        Function0 function13 = (Function0) obj21;
        boolean invalid$iv19 = $composer.changed(currentState$delegate) | (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(viewModel)) || ($changed & 6) == 4) | $composer.changedInstance(castManager);
        Object it$iv24 = $composer.rememberedValue();
        if (invalid$iv19 || it$iv24 == Composer.Companion.getEmpty()) {
            boolean z18 = z3;
            Object value$iv19 = (v3, v4, v5) -> {
                return rememberDesktopCastUi$lambda$31$0(r0, r1, r2, v3, v4, v5);
            };
            z3 = z18;
            z4 = z4;
            castPlaybackState3 = castPlaybackState3;
            name = name;
            list = list;
            castDevice2 = castDevice2;
            castDiscoveryState = castDiscoveryState;
            strRememberDesktopCastUi$lambda$3 = strRememberDesktopCastUi$lambda$3;
            function1 = function1;
            function2 = function2;
            function3 = function3;
            function4 = function4;
            function5 = function5;
            function6 = function6;
            function7 = function7;
            function8 = function8;
            function9 = function9;
            function10 = function10;
            function11 = function11;
            function12 = function12;
            function13 = function13;
            $composer.updateRememberedValue(value$iv19);
            obj22 = value$iv19;
        } else {
            obj22 = it$iv24;
        }
        return new DesktopCastUi(z3, z4, castPlaybackState3, name, list, castDevice2, castDiscoveryState, strRememberDesktopCastUi$lambda$3, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, (Function3) obj22);
    }

    public static final /* synthetic */ void access$rememberDesktopCastUi$selectDevice(Function0 $onDismissPicker, DesktopCastManager castManager, CoroutineScope scope, State currentUiState$delegate, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State currentPlayback$delegate, MutableState resumeLocalIfCastFails$delegate, CastDevice device) {
        PlayerUiState playerUiStateRememberDesktopCastUi$lambda$10 = rememberDesktopCastUi$lambda$10(currentUiState$delegate);
        $onDismissPicker.invoke();
        castManager.stopDiscovery();
        String streamUrl = playerUiStateRememberDesktopCastUi$lambda$10.getStreamUrl();
        if (streamUrl == null) {
            return;
        }
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopCastUiKt$rememberDesktopCastUi$selectDevice$1($viewModel, streamUrl, playerUiStateRememberDesktopCastUi$lambda$10, $platformPlayer, castManager, device, currentUiState$delegate, currentPlayback$delegate, resumeLocalIfCastFails$delegate, null), 3, (Object) null);
    }

    public static final /* synthetic */ void access$rememberDesktopCastUi$stopCasting(DesktopCastManager castManager, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State currentState$delegate, MutableState resumeLocalIfCastFails$delegate) {
        CastPlaybackState castPlaybackStateRememberDesktopCastUi$lambda$12 = rememberDesktopCastUi$lambda$12(currentState$delegate);
        if (castPlaybackStateRememberDesktopCastUi$lambda$12 == null) {
            return;
        }
        boolean z = rememberDesktopCastUi$lambda$8(resumeLocalIfCastFails$delegate) || castPlaybackStateRememberDesktopCastUi$lambda$12.isPlaying();
        rememberDesktopCastUi$lambda$9(resumeLocalIfCastFails$delegate, false);
        castManager.disconnect();
        $viewModel.updateCastState(CastPlaybackState.copy$default$6550aa16(castPlaybackStateRememberDesktopCastUi$lambda$12, null, null, false, CastPhase.STOPPED, 0L, 0L, null, null, null, null, 1015));
        $platformPlayer.seekTo(castPlaybackStateRememberDesktopCastUi$lambda$12.getPositionMs());
        if (z) {
            $viewModel.play();
        }
    }

    public static final /* synthetic */ PlaybackState access$rememberDesktopCastUi$lambda$11(State $currentPlayback$delegate) {
        return (PlaybackState) $currentPlayback$delegate.getValue();
    }
}
