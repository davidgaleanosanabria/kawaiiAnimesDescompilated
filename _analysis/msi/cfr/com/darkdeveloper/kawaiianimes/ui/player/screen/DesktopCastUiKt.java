/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.SnackbarHostState
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import com.darkdeveloper.kawaiianimes.domain.cast.CastDiscoveryState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackStateKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopCastUi;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001b\u0002\b\u0012\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0013\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u0005X\u008a\u0084\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u0007X\u008a\u0084\u0002\u00b2\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002"}, d2={"rememberDesktopCastUi", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "showPicker", "", "onDismissPicker", "Lkotlin/Function0;", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/material3/SnackbarHostState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUi;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "remote", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "castError", "", "connected", "discovery", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDiscoveryState;", "lastDevice", "resumeLocalIfCastFails", "currentUiState", "currentPlayback", "currentState"})
@SourceDebugExtension(value={"SMAP\nDesktopCastUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopCastUi.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,197:1\n90#2:198\n88#2,4:199\n92#2:206\n1128#3,3:203\n1131#3,3:207\n1047#3,3:217\n1050#3,3:221\n1047#3,6:225\n1047#3,6:231\n1047#3,6:237\n1047#3,6:243\n1047#3,6:249\n1047#3,6:255\n1047#3,6:261\n1047#3,6:267\n1047#3,6:273\n1047#3,6:279\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n1047#3,6:303\n1047#3,6:309\n1047#3,6:315\n1047#3,6:321\n1047#3,6:327\n1047#3,6:333\n1047#3,6:339\n869#4:210\n866#4,6:211\n867#5:220\n1#6:224\n85#7:345\n85#7:346\n85#7:347\n85#7:348\n85#7:349\n85#7:350\n85#7:351\n117#7,2:352\n85#7:354\n85#7:355\n85#7:356\n237#8,5:357\n*S KotlinDebug\n*F\n+ 1 DesktopCastUi.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopCastUiKt\n*L\n64#1:198\n64#1:199,4\n64#1:206\n64#1:203,3\n64#1:207,3\n65#1:217,3\n65#1:221,3\n79#1:225,6\n84#1:231,6\n89#1:237,6\n91#1:243,6\n95#1:249,6\n109#1:255,6\n166#1:261,6\n167#1:267,6\n168#1:273,6\n169#1:279,6\n170#1:285,6\n171#1:291,6\n172#1:297,6\n173#1:303,6\n174#1:309,6\n179#1:315,6\n183#1:321,6\n187#1:327,6\n188#1:333,6\n189#1:339,6\n65#1:210\n65#1:211,6\n65#1:220\n66#1:345\n67#1:346\n68#1:347\n69#1:348\n70#1:349\n71#1:350\n79#1:351\n79#1:352,2\n80#1:354\n81#1:355\n82#1:356\n86#1:357,5\n*E\n"})
public final class DesktopCastUiKt {
    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @FunctionKeyMeta(key=-272886146, startOffset=2381, endOffset=8708)
    public static final DesktopCastUi rememberDesktopCastUi(PlayerViewModel viewModel, PlayerUiState uiState, PlaybackState playbackState, PlatformPlayer platformPlayer, SnackbarHostState snackbarHostState, boolean showPicker, Function0<Unit> onDismissPicker, Composer $composer, int $changed) {
        block51: {
            block50: {
                Intrinsics.checkNotNullParameter((Object)viewModel, (String)"viewModel");
                Intrinsics.checkNotNullParameter((Object)uiState, (String)"uiState");
                Intrinsics.checkNotNullParameter((Object)playbackState, (String)"playbackState");
                Intrinsics.checkNotNullParameter((Object)platformPlayer, (String)"platformPlayer");
                Intrinsics.checkNotNullParameter((Object)snackbarHostState, (String)"snackbarHostState");
                Intrinsics.checkNotNullParameter(onDismissPicker, (String)"onDismissPicker");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-272886146, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.rememberDesktopCastUi (DesktopCastUi.kt:62)");
                }
                $composer$iv = $composer;
                scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                var15_57 = $composer$iv;
                invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
                it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(DesktopCastManager.class), null, null, (int)4, null);
                    $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                    v0 = value$iv$iv;
                } else {
                    v0 = it$iv$iv;
                }
                var22_68 = v0;
                var23_69 = v0;
                castManager = (DesktopCastManager)v0;
                composer$iv = $composer$iv = $composer;
                $this$cache$iv$iv = $composer$iv;
                it$iv$iv = $this$cache$iv$iv.rememberedValue();
                if (it$iv$iv == Composer.Companion.getEmpty()) {
                    value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
                    $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                    v1 = value$iv$iv;
                } else {
                    v1 = it$iv$iv;
                }
                var23_69 = (CoroutineScope)v1;
                var24_73 = var23_69;
                scope = var23_69;
                remote$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getPlayback(), null, null, null, (Composer)$composer, (int)0, (int)7);
                devices$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getAvailableDevices(), null, null, null, (Composer)$composer, (int)0, (int)7);
                castError$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getError(), null, null, null, (Composer)$composer, (int)0, (int)7);
                connected$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getConnectedDevice(), null, null, null, (Composer)$composer, (int)0, (int)7);
                discovery$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getDiscovery(), null, null, null, (Composer)$composer, (int)0, (int)7);
                lastDevice$delegate = FlowExtKt.collectAsStateWithLifecycle(castManager.getLastDevice(), null, null, null, (Composer)$composer, (int)0, (int)7);
                mediaKey = CastPlaybackStateKt.castMediaKey(uiState.getAnimeId(), uiState.getEpisodeNumber(), uiState.getSelectedLanguage());
                var82_79 = var81_78 = remote$delegate;
                remote$delegate = (CastPlaybackState)var81_78.getValue();
                var19_80 /* !! */  = remote$delegate;
                state = remote$delegate.matchesMedia(uiState.getAnimeId(), uiState.getEpisodeNumber(), uiState.getSelectedLanguage()) != false ? remote$delegate : null;
                v2 = state;
                if (state == null) ** GOTO lbl-1000
                var19_80 /* !! */  = v2.getPhase();
                v2 = var19_80 /* !! */ ;
                if (var19_80 /* !! */  != null) {
                    v3 = v2.getOwnsPlayback();
                } else lbl-1000:
                // 2 sources

                {
                    v3 = false;
                }
                isCasting = v3;
                v4 = state;
                castIsPlaying = v4 != null ? v4.isPlaying() : false;
                v5 = state;
                castPositionMs = v5 != null ? (var23_70 = v5.getPositionMs()) : 0L;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v6 = value$iv;
                } else {
                    v6 = value$iv;
                }
                var24_73 = v6;
                resumeLocalIfCastFails$delegate = var24_73;
                currentUiState$delegate = SnapshotStateKt.rememberUpdatedState((Object)uiState, (Composer)$composer, (int)(PlayerUiState.$stable | 14 & $changed >> 3));
                currentPlayback$delegate = SnapshotStateKt.rememberUpdatedState((Object)playbackState, (Composer)$composer, (int)(PlaybackState.$stable | 14 & $changed >> 6));
                currentState$delegate = SnapshotStateKt.rememberUpdatedState((Object)state, (Composer)$composer, (int)CastPlaybackState.$stable);
                v7 = castManager;
                v8 = showPicker;
                value$iv = $composer;
                invalid$iv = (($changed & 458752 ^ 196608) > 131072 && $composer.changed(showPicker) != false || ($changed & 196608) == 131072) | $composer.changedInstance((Object)castManager);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v8;
                    invalid$iv = v7;
                    showPicker = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberDesktopCastUi$lambda$13$0(boolean com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.DisposableEffectScope ), (Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;)((boolean)showPicker, (DesktopCastManager)castManager);
                    v7 = invalid$iv;
                    v8 = it$iv;
                    value$iv = showPicker;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv);
                    v9 = value$iv;
                } else {
                    v9 = it$iv;
                }
                value$iv /* !! */  = (Function2)v9;
                EffectsKt.DisposableEffect((Object)v7, (Object)v8, (Function1)value$iv /* !! */ , (Composer)$composer, (int)(DesktopCastManager.$stable | 112 & $changed >> 12));
                v10 = viewModel;
                v11 = castManager;
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | $composer.changedInstance((Object)castManager);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v11;
                    invalid$iv = v10;
                    value$iv /* !! */  = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, castManager, null){
                        private int label;
                        private /* synthetic */ PlayerViewModel $viewModel;
                        private /* synthetic */ DesktopCastManager $castManager;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$viewModel = var1_1;
                            this.$castManager = var2_2;
                            super(2, (Continuation)var3_3);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.$viewModel.bindCastPlayback(this.$castManager.getPlayback());
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v10 = invalid$iv;
                    v11 = it$iv;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v12 = value$iv /* !! */ ;
                } else {
                    v12 = it$iv;
                }
                value$iv /* !! */  = (Function2)v12;
                EffectsKt.LaunchedEffect((Object)v10, (Object)v11, (Function2)value$iv /* !! */ , (Composer)$composer, (int)(PlayerViewModel.$stable | 14 & $changed | DesktopCastManager.$stable << 3));
                v13 = isCasting;
                v14 = castIsPlaying;
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = $composer.changed(isCasting) | $composer.changed(castIsPlaying);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v14;
                    invalid$iv = v13;
                    value$iv /* !! */  = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(isCasting, castIsPlaying, (MutableState<Boolean>)resumeLocalIfCastFails$delegate, null){
                        private int label;
                        private /* synthetic */ boolean $isCasting;
                        private /* synthetic */ boolean $castIsPlaying;
                        private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$isCasting = var1_1;
                            this.$castIsPlaying = var2_2;
                            this.$resumeLocalIfCastFails$delegate = var3_3;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (this.$isCasting && this.$castIsPlaying) {
                                DesktopCastUiKt.access$rememberDesktopCastUi$lambda$9(this.$resumeLocalIfCastFails$delegate, true);
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v13 = invalid$iv;
                    v14 = it$iv;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v15 = value$iv /* !! */ ;
                } else {
                    v15 = it$iv;
                }
                value$iv /* !! */  = (Function2)v15;
                EffectsKt.LaunchedEffect((Object)v13, (Object)v14, (Function2)value$iv /* !! */ , (Composer)$composer, (int)0);
                v16 = DesktopCastUiKt.rememberDesktopCastUi$lambda$2((State<String>)castError$delegate);
                v17 = isCasting;
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = $composer.changed((Object)castError$delegate) | $composer.changed(isCasting) | $composer.changed((Object)currentUiState$delegate) | $composer.changed(castPositionMs) | (($changed & 7168 ^ 3072) > 2048 && $composer.changedInstance((Object)platformPlayer) != false || ($changed & 3072) == 2048) | (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | (($changed & 57344 ^ 24576) > 16384 && $composer.changed((Object)snackbarHostState) != false || ($changed & 24576) == 16384);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v17;
                    invalid$iv = v16;
                    value$iv /* !! */  = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<String>)castError$delegate, isCasting, castPositionMs, platformPlayer, viewModel, snackbarHostState, (MutableState<Boolean>)resumeLocalIfCastFails$delegate, (State<PlayerUiState>)currentUiState$delegate, null){
                        private Object L$0;
                        private int label;
                        private /* synthetic */ State<String> $castError$delegate;
                        private /* synthetic */ boolean $isCasting;
                        private /* synthetic */ long $castPositionMs;
                        private /* synthetic */ PlatformPlayer $platformPlayer;
                        private /* synthetic */ PlayerViewModel $viewModel;
                        private /* synthetic */ SnackbarHostState $snackbarHostState;
                        private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;
                        private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$castError$delegate = var1_1;
                            this.$isCasting = var2_2;
                            this.$castPositionMs = var3_3;
                            this.$platformPlayer = $platformPlayer;
                            this.$viewModel = $viewModel;
                            this.$snackbarHostState = $snackbarHostState;
                            this.$resumeLocalIfCastFails$delegate = $resumeLocalIfCastFails$delegate;
                            this.$currentUiState$delegate = $currentUiState$delegate;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void message;
                                    void var1_1;
                                    ResultKt.throwOnFailure((Object)$result);
                                    String string2 = DesktopCastUiKt.access$rememberDesktopCastUi$lambda$2(this.$castError$delegate);
                                    if (string2 == null) break;
                                    $result = string2;
                                    boolean bl = this.$isCasting;
                                    long l = this.$castPositionMs;
                                    PlatformPlayer platformPlayer = this.$platformPlayer;
                                    PlayerViewModel playerViewModel = this.$viewModel;
                                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                                    MutableState<Boolean> mutableState = this.$resumeLocalIfCastFails$delegate;
                                    State<PlayerUiState> state2 = this.$currentUiState$delegate;
                                    if (DesktopCastUiKt.access$rememberDesktopCastUi$lambda$8(mutableState) && !bl && DesktopCastUiKt.access$rememberDesktopCastUi$lambda$10(state2).getError() == null && !DesktopCastUiKt.access$rememberDesktopCastUi$lambda$10(state2).getAdInProgress()) {
                                        if (l > 0L) {
                                            platformPlayer.seekTo(l);
                                        }
                                        playerViewModel.play();
                                    }
                                    if (!bl) {
                                        DesktopCastUiKt.access$rememberDesktopCastUi$lambda$9(mutableState, false);
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                    this.label = 1;
                                    if (SnackbarHostState.showSnackbar$default((SnackbarHostState)snackbarHostState, (String)message, null, (boolean)false, null, (Continuation)this, (int)14, null) != object) break;
                                    return object;
                                }
                                case 1: {
                                    void var1_1;
                                    String cfr_ignored_0 = (String)this.L$0;
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    break;
                                }
                            }
                            return Unit.INSTANCE;
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v16 = invalid$iv;
                    v17 = it$iv;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v18 = value$iv /* !! */ ;
                } else {
                    v18 = it$iv;
                }
                value$iv /* !! */  = (Function2)v18;
                EffectsKt.LaunchedEffect((Object)v16, (Object)v17, (Function2)value$iv /* !! */ , (Composer)$composer, (int)0);
                v19 = new Object[7];
                value$iv /* !! */  = v19;
                v20 = state;
                v19[0] = v20 != null ? Boolean.valueOf(v20.getAwaitingMedia()) : null;
                value$iv /* !! */ [1] = mediaKey;
                value$iv /* !! */ [2] = uiState.getStreamUrl();
                value$iv /* !! */ [3] = Boolean.valueOf(uiState.isLoading());
                value$iv /* !! */ [4] = Boolean.valueOf(uiState.isAdPending());
                value$iv /* !! */ [5] = Boolean.valueOf(uiState.getAdInProgress());
                value$iv /* !! */ [6] = uiState.getError();
                v21 = value$iv /* !! */ ;
                $this$cache$iv /* !! */  = $composer;
                invalid$iv = $composer.changedInstance(state) | (($changed & 112 ^ 48) > 32 && $composer.changedInstance((Object)uiState) != false || ($changed & 48) == 32) | $composer.changedInstance((Object)castManager) | (($changed & 7168 ^ 3072) > 2048 && $composer.changedInstance((Object)platformPlayer) != false || ($changed & 3072) == 2048) | (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | $composer.changed((Object)mediaKey);
                it$iv = $this$cache$iv /* !! */ .rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv = v21;
                    it$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((CastPlaybackState)state, uiState, castManager, platformPlayer, viewModel, mediaKey, null){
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
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$state = var1_1;
                            this.$uiState = var2_2;
                            this.$castManager = var3_3;
                            this.$platformPlayer = $platformPlayer;
                            this.$viewModel = $viewModel;
                            this.$mediaKey = $mediaKey;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = this.$state;
                                    if (!(v0 != null ? v0.getAwaitingMedia() : false) || this.$uiState.isLoading() || this.$uiState.isAdPending() || this.$uiState.getAdInProgress()) {
                                        return Unit.INSTANCE;
                                    }
                                    if (this.$uiState.getError() != null) {
                                        this.$castManager.stop();
                                        return Unit.INSTANCE;
                                    }
                                    v1 = this.$uiState.getStreamUrl();
                                    if (v1 == null) break;
                                    $result = v1;
                                    var2_3 = this.$platformPlayer;
                                    var3_4 = this.$viewModel;
                                    var4_5 = this.$castManager;
                                    var5_6 = this.$uiState;
                                    var6_7 = this.$mediaKey;
                                    url = $result;
                                    var2_3.pause();
                                    this.L$0$5f790d9c = var4_5;
                                    this.L$1$5f790d9c = var5_6;
                                    this.L$2 = var6_7;
                                    this.L$3 = url;
                                    this.label = 1;
                                    v2 = var3_4.castStartPositionMs((Continuation<? super Long>)this);
                                    if (v2 == var8_2) {
                                        return var8_2;
                                    }
                                    ** GOTO lbl37
                                }
                                case 1: {
                                    url = (String)this.L$3;
                                    var6_7 = (String)this.L$2;
                                    var5_6 = this.L$1$5f790d9c;
                                    var4_5 = this.L$0$5f790d9c;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = var1_1;
lbl37:
                                    // 2 sources

                                    v3 = (Long)v2;
                                    if (v3 == null) {
                                        break;
                                    }
                                    start = v3;
                                    var4_5.castMedia((String)url, var5_6.getStreamHeaders(), var5_6.getAnimeName() + " \u00b7 Episodio " + var5_6.getEpisodeNumber(), var5_6.getAnimePoster(), start, var6_7);
                                    break;
                                }
                            }
                            return Unit.INSTANCE;
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var2_2;
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    };
                    v21 = invalid$iv;
                    value$iv /* !! */  = it$iv;
                    $this$cache$iv /* !! */ .updateRememberedValue((Object)value$iv /* !! */ );
                    v22 = value$iv /* !! */ ;
                } else {
                    v22 = it$iv;
                }
                var5_21 = (Function2)v22;
                EffectsKt.LaunchedEffect((Object[])v21, (Function2)var5_21, (Composer)$composer, (int)0);
                v23 = uiState.getStreamUrl() != null && uiState.isOfflineMode() == false && uiState.isLoading() == false && uiState.isAdPending() == false && uiState.getAdInProgress() == false && uiState.getError() == null && var2_16.getDurationMs() > 0L;
                v24 = isCasting;
                v25 = state;
                var82_79 = var81_78 = connected$delegate;
                $this$cache$iv /* !! */  = (CastDevice)var81_78.getValue();
                v26 = $this$cache$iv /* !! */ ;
                if ($this$cache$iv /* !! */  == null) break block50;
                invalid$iv = v26.getName();
                v26 = invalid$iv;
                if (invalid$iv != null) break block51;
            }
            v26 = "TV";
        }
        var82_79 = var81_78 = devices$delegate;
        v27 = (List)var81_78.getValue();
        var82_79 = var81_78 = lastDevice$delegate;
        v28 = (CastDevice)var81_78.getValue();
        var82_79 = var81_78 = discovery$delegate;
        v29 = (CastDiscoveryState)var81_78.getValue();
        v30 = DesktopCastUiKt.rememberDesktopCastUi$lambda$2((State<String>)castError$delegate);
        invalid$iv = $composer;
        invalid$iv = $composer.changed((Object)currentUiState$delegate) | (($changed & 0x380000 ^ 0x180000) > 0x100000 && $composer.changed(onDismissPicker) != false || ($changed & 0x180000) == 0x100000) | $composer.changedInstance((Object)castManager) | $composer.changedInstance((Object)scope) | (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | $composer.changed((Object)currentPlayback$delegate) | (($changed & 7168 ^ 3072) > 2048 && $composer.changedInstance((Object)platformPlayer) != false || ($changed & 3072) == 2048);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_43 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_22 = v23;
            var6_37 = (KFunction)new Function1<CastDevice, Unit>(onDismissPicker, castManager, scope, (State<PlayerUiState>)currentUiState$delegate, viewModel, platformPlayer, (State<PlaybackState>)currentPlayback$delegate, (MutableState<Boolean>)resumeLocalIfCastFails$delegate){
                private /* synthetic */ Function0<Unit> $onDismissPicker;
                private /* synthetic */ DesktopCastManager $castManager;
                private /* synthetic */ CoroutineScope $scope;
                private /* synthetic */ State<PlayerUiState> $currentUiState$delegate;
                private /* synthetic */ PlayerViewModel $viewModel;
                private /* synthetic */ PlatformPlayer $platformPlayer;
                private /* synthetic */ State<PlaybackState> $currentPlayback$delegate;
                private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$onDismissPicker = var1_1;
                    this.$castManager = var2_2;
                    this.$scope = var3_3;
                    this.$currentUiState$delegate = $currentUiState$delegate;
                    this.$viewModel = $viewModel;
                    this.$platformPlayer = $platformPlayer;
                    this.$currentPlayback$delegate = $currentPlayback$delegate;
                    this.$resumeLocalIfCastFails$delegate = $resumeLocalIfCastFails$delegate;
                    super(1, Intrinsics.Kotlin.class, "selectDevice", "rememberDesktopCastUi$selectDevice(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;)V", 0);
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(CastDevice p0) {
                    void var1_1;
                    Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                    DesktopCastUiKt.access$rememberDesktopCastUi$selectDevice(this.$onDismissPicker, this.$castManager, this.$scope, this.$currentUiState$delegate, this.$viewModel, this.$platformPlayer, this.$currentPlayback$delegate, this.$resumeLocalIfCastFails$delegate, (CastDevice)var1_1);
                }
            };
            v23 = var5_22;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_43;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            value$iv /* !! */  = var6_37;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v31 = value$iv /* !! */ ;
        } else {
            v31 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v31;
        v32 = (Function1)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_44 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_23 = v23;
            var10_74 = (KFunction)new Function0<Unit>(castManager){
                {
                    void var1_1;
                }

                private void invoke() {
                    ((DesktopCastManager)((CallableReference)this).receiver).startDiscovery();
                }
            };
            v23 = var5_23;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_44;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            value$iv /* !! */  = var10_74;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v33 = value$iv /* !! */ ;
        } else {
            v33 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v33;
        v34 = (Function0)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_45 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_24 = v23;
            var15_57 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, rememberDesktopCastUi$lambda$20$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((DesktopCastManager)castManager, (MutableState)resumeLocalIfCastFails$delegate);
            v23 = var5_24;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_45;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            value$iv /* !! */  = var15_57;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v35 = value$iv /* !! */ ;
        } else {
            v35 = value$iv /* !! */ ;
        }
        v36 = invalid$iv = (Function0)v35;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_46 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_25 = v23;
            var16_59 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, rememberDesktopCastUi$lambda$21$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((DesktopCastManager)castManager, (MutableState)resumeLocalIfCastFails$delegate);
            v23 = var5_25;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_46;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            value$iv /* !! */  = var16_59;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v37 = value$iv /* !! */ ;
        } else {
            v37 = value$iv /* !! */ ;
        }
        v38 = invalid$iv = (Function0)v37;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | $composer.changedInstance((Object)castManager) | (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | (($changed & 7168 ^ 3072) > 2048 && $composer.changedInstance((Object)platformPlayer) != false || ($changed & 3072) == 2048);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_47 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_26 = v23;
            var3_17 = (KFunction)new Function0<Unit>(castManager, viewModel, (PlatformPlayer)var3_17, (State<CastPlaybackState>)currentState$delegate, (MutableState<Boolean>)resumeLocalIfCastFails$delegate){
                private /* synthetic */ DesktopCastManager $castManager;
                private /* synthetic */ PlayerViewModel $viewModel;
                private /* synthetic */ PlatformPlayer $platformPlayer;
                private /* synthetic */ State<CastPlaybackState> $currentState$delegate;
                private /* synthetic */ MutableState<Boolean> $resumeLocalIfCastFails$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$castManager = var1_1;
                    this.$viewModel = var2_2;
                    this.$platformPlayer = var3_3;
                    this.$currentState$delegate = $currentState$delegate;
                    this.$resumeLocalIfCastFails$delegate = $resumeLocalIfCastFails$delegate;
                    super(0, Intrinsics.Kotlin.class, "stopCasting", "rememberDesktopCastUi$stopCasting(Lcom/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
                }

                private void invoke() {
                    DesktopCastUiKt.access$rememberDesktopCastUi$stopCasting(this.$castManager, this.$viewModel, this.$platformPlayer, this.$currentState$delegate, this.$resumeLocalIfCastFails$delegate);
                }
            };
            v23 = var5_26;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_47;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            value$iv /* !! */  = var3_17;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v39 = value$iv /* !! */ ;
        } else {
            v39 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v39;
        v40 = (Function0)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_48 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_27 = v23;
            var17_77 = (KFunction)new Function1<Long, Unit>(castManager){
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(long p0) {
                    void var1_1;
                    ((DesktopCastManager)((CallableReference)this).receiver).seekTo((long)var1_1);
                }
            };
            v23 = var5_27;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_48;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            value$iv /* !! */  = var17_77;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v41 = value$iv /* !! */ ;
        } else {
            v41 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v41;
        v42 = (Function1)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_49 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_28 = v23;
            var18_60 = (KFunction)new Function1<Float, Unit>(castManager){
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(float p0) {
                    void var1_1;
                    ((DesktopCastManager)((CallableReference)this).receiver).setVolume((float)var1_1);
                }
            };
            v23 = var5_28;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_49;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            value$iv /* !! */  = var18_60;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v43 = value$iv /* !! */ ;
        } else {
            v43 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v43;
        v44 = (Function1)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_50 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_29 = v23;
            var19_82 = (KFunction)new Function1<Boolean, Unit>(castManager){
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                private void invoke(boolean p0) {
                    void var1_1;
                    ((DesktopCastManager)((CallableReference)this).receiver).setMuted((boolean)var1_1);
                }
            };
            v23 = var5_29;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_50;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            value$iv /* !! */  = var19_82;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v45 = value$iv /* !! */ ;
        } else {
            v45 = value$iv /* !! */ ;
        }
        invalid$iv = (KFunction)v45;
        v46 = (Function1)invalid$iv;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var19_83 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_51 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_30 = v23;
            var20_89 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, rememberDesktopCastUi$lambda$26$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((DesktopCastManager)castManager, (State)currentState$delegate, (MutableState)resumeLocalIfCastFails$delegate);
            v23 = var5_30;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_51;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_83;
            value$iv /* !! */  = var20_89;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v47 = value$iv /* !! */ ;
        } else {
            v47 = value$iv /* !! */ ;
        }
        v48 = invalid$iv = (Function0)v47;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var20_89 = v48;
            var19_84 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_52 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_31 = v23;
            var21_63 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberDesktopCastUi$lambda$27$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State long ), (Ljava/lang/Long;)Lkotlin/Unit;)((DesktopCastManager)castManager, (State)currentState$delegate);
            v23 = var5_31;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_52;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_84;
            v48 = var20_89;
            value$iv /* !! */  = var21_63;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v49 = value$iv /* !! */ ;
        } else {
            v49 = value$iv /* !! */ ;
        }
        v50 = invalid$iv = v49;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var21_64 = v50;
            var20_89 = v48;
            var19_85 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_53 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_32 = v23;
            var22_68 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberDesktopCastUi$lambda$28$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((DesktopCastManager)castManager, (State)currentState$delegate);
            v23 = var5_32;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_53;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_85;
            v48 = var20_89;
            v50 = var21_64;
            value$iv /* !! */  = var22_68;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v51 = value$iv /* !! */ ;
        } else {
            v51 = value$iv /* !! */ ;
        }
        v52 /* !! */  = invalid$iv = v51;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance((Object)castManager) | $composer.changed((Object)currentState$delegate);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var22_68 = v52 /* !! */ ;
            var21_65 = v50;
            var20_89 = v48;
            var19_86 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_54 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_33 = v23;
            var23_71 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, rememberDesktopCastUi$lambda$29$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State ), ()Lkotlin/Unit;)((DesktopCastManager)castManager, (State)currentState$delegate);
            v23 = var5_33;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_54;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_86;
            v48 = var20_89;
            v50 = var21_65;
            v52 /* !! */  = var22_68;
            value$iv /* !! */  = var23_71;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v53 = value$iv /* !! */ ;
        } else {
            v53 = value$iv /* !! */ ;
        }
        v54 = invalid$iv = (Function0)v53;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var23_71 = v54;
            var22_68 = v52 /* !! */ ;
            var21_66 = v50;
            var20_89 = v48;
            var19_87 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_55 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_34 = v23;
            var24_73 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, rememberDesktopCastUi$lambda$30$0(com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State ), ()Lkotlin/Unit;)((DesktopCastManager)castManager, (State)currentState$delegate);
            v23 = var5_34;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_55;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_87;
            v48 = var20_89;
            v50 = var21_66;
            v52 /* !! */  = var22_68;
            v54 = var23_71;
            value$iv /* !! */  = var24_73;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v55 /* !! */  = value$iv /* !! */ ;
        } else {
            v55 /* !! */  = value$iv /* !! */ ;
        }
        v56 = invalid$iv = (Function0)v55 /* !! */ ;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changed((Object)currentState$delegate) | (($changed & 14 ^ 6) > 4 && $composer.changedInstance((Object)viewModel) != false || ($changed & 6) == 4) | $composer.changedInstance((Object)castManager);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            var24_73 = v56;
            var23_71 = v54;
            var22_68 = v52 /* !! */ ;
            var21_67 = v50;
            var20_89 = v48;
            var19_88 = v46;
            var18_60 = v44;
            var17_77 = v42;
            var3_17 = v40;
            var16_59 = v38;
            var15_57 = v36;
            var10_74 = v34;
            var6_37 = v32;
            var14_76 = v30;
            var13_75 = v29;
            var12_40 = v28;
            var11_56 = v27;
            var4_18 = v26;
            var2_16 = v25;
            it$iv = v24;
            var5_35 = v23;
            var0 = (Function3)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, rememberDesktopCastUi$lambda$31$0(com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager androidx.compose.runtime.State int int java.lang.String ), (Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lkotlin/Unit;)((PlayerViewModel)var0, (DesktopCastManager)castManager, (State)currentState$delegate);
            v23 = var5_35;
            v24 = it$iv;
            v25 = var2_16;
            v26 = var4_18;
            v27 = var11_56;
            v28 = var12_40;
            v29 = var13_75;
            v30 = var14_76;
            v32 = var6_37;
            v34 = var10_74;
            v36 = var15_57;
            v38 = var16_59;
            v40 = var3_17;
            v42 = var17_77;
            v44 = var18_60;
            v46 = var19_88;
            v48 = var20_89;
            v50 = var21_67;
            v52 /* !! */  = var22_68;
            v54 = var23_71;
            v56 = var24_73;
            value$iv /* !! */  = var0;
            $this$cache$iv.updateRememberedValue((Object)value$iv /* !! */ );
            v57 = var1_1;
        } else {
            v57 = var1_1;
        }
        var26_118 = (Function3)v57;
        var0 = var26_118;
        var1_1 = v56;
        var2_16 = v54;
        var3_17 = v52 /* !! */ ;
        var4_18 = v50;
        var64_133 = v48;
        var65_134 = v46;
        var66_135 = v44;
        var67_136 = v42;
        var68_137 = v40;
        var69_138 = v38;
        var70_139 = v36;
        var71_140 = v34;
        var72_141 = v32;
        var73_142 = v30;
        var74_143 = v29;
        var75_144 = v28;
        var76_145 = v27;
        var77_146 = v26;
        var78_147 = v25;
        var79_148 = v24;
        var80_149 = v23;
        var5_36 = new DesktopCastUi(var80_149, var79_148, (CastPlaybackState)var78_147, (String)var77_146, var76_145, var75_144, var74_143, var73_142, (Function1<? super CastDevice, Unit>)var72_141, (Function0<Unit>)var71_140, (Function0<Unit>)var70_139, (Function0<Unit>)var69_138, (Function0<Unit>)var68_137, (Function1<? super Long, Unit>)var67_136, (Function1<? super Float, Unit>)var66_135, (Function1<? super Boolean, Unit>)var65_134, (Function0<Unit>)var64_133, (Function1<? super Long, Unit>)var4_18, (Function1<? super Integer, Unit>)var3_17, (Function0<Unit>)var2_16, (Function0<Unit>)var1_1, (Function3<? super Integer, ? super Integer, ? super String, Unit>)var0);
        return var5_36;
    }

    private static final CastPlaybackState rememberDesktopCastUi$lambda$0(State<CastPlaybackState> $remote$delegate) {
        State<CastPlaybackState> state2 = $remote$delegate;
        return (CastPlaybackState)state2.getValue();
    }

    private static final List<CastDevice> rememberDesktopCastUi$lambda$1(State<? extends List<CastDevice>> $devices$delegate) {
        State<? extends List<CastDevice>> state2 = $devices$delegate;
        return (List)state2.getValue();
    }

    private static final String rememberDesktopCastUi$lambda$2(State<String> $castError$delegate) {
        State<String> state2 = $castError$delegate;
        return (String)state2.getValue();
    }

    private static final CastDevice rememberDesktopCastUi$lambda$3(State<CastDevice> $connected$delegate) {
        State<CastDevice> state2 = $connected$delegate;
        return (CastDevice)state2.getValue();
    }

    private static final CastDiscoveryState rememberDesktopCastUi$lambda$4(State<CastDiscoveryState> $discovery$delegate) {
        State<CastDiscoveryState> state2 = $discovery$delegate;
        return (CastDiscoveryState)state2.getValue();
    }

    private static final CastDevice rememberDesktopCastUi$lambda$5(State<CastDevice> $lastDevice$delegate) {
        State<CastDevice> state2 = $lastDevice$delegate;
        return (CastDevice)state2.getValue();
    }

    private static final boolean rememberDesktopCastUi$lambda$8(MutableState<Boolean> $resumeLocalIfCastFails$delegate) {
        State state2 = (State)$resumeLocalIfCastFails$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberDesktopCastUi$lambda$9(MutableState<Boolean> $resumeLocalIfCastFails$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final PlayerUiState rememberDesktopCastUi$lambda$10(State<PlayerUiState> $currentUiState$delegate) {
        State<PlayerUiState> state2 = $currentUiState$delegate;
        return (PlayerUiState)state2.getValue();
    }

    private static final PlaybackState rememberDesktopCastUi$lambda$11(State<PlaybackState> $currentPlayback$delegate) {
        State<PlaybackState> state2 = $currentPlayback$delegate;
        return (PlaybackState)state2.getValue();
    }

    private static final CastPlaybackState rememberDesktopCastUi$lambda$12(State<CastPlaybackState> $currentState$delegate) {
        State<CastPlaybackState> state2 = $currentState$delegate;
        return (CastPlaybackState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberDesktopCastUi$selectDevice(Function0<Unit> $onDismissPicker, DesktopCastManager castManager, CoroutineScope scope, State<PlayerUiState> currentUiState$delegate, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<PlaybackState> currentPlayback$delegate, MutableState<Boolean> resumeLocalIfCastFails$delegate, CastDevice device) {
        void var3_3;
        void var1_1;
        Object object;
        void var2_2;
        PlayerUiState source = DesktopCastUiKt.rememberDesktopCastUi$lambda$10(currentUiState$delegate);
        $onDismissPicker.invoke();
        castManager.stopDiscovery();
        String string2 = source.getStreamUrl();
        if (string2 == null) {
            return;
        }
        Object url = string2;
        BuildersKt.launch$default((CoroutineScope)var2_2, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($viewModel, object, source, $platformPlayer, (DesktopCastManager)var1_1, device, (State<PlayerUiState>)var3_3, currentPlayback$delegate, resumeLocalIfCastFails$delegate, null){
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
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$viewModel = var1_1;
                this.$url = var2_2;
                this.$source = var3_3;
                this.$platformPlayer = $platformPlayer;
                this.$castManager = $castManager;
                this.$device = $device;
                this.$currentUiState$delegate = $currentUiState$delegate;
                this.$currentPlayback$delegate = $currentPlayback$delegate;
                this.$resumeLocalIfCastFails$delegate = $resumeLocalIfCastFails$delegate;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = this.$viewModel.castStartPositionMs((Continuation<? super Long>)((Continuation)this));
                        if (v0 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        v1 = (Long)v0;
                        if (v1 == null) {
                            return Unit.INSTANCE;
                        }
                        start = v1;
                        current = DesktopCastUiKt.access$rememberDesktopCastUi$lambda$10(this.$currentUiState$delegate);
                        if (!Intrinsics.areEqual((Object)current.getStreamUrl(), (Object)this.$url) || current.getAnimeId() != this.$source.getAnimeId() || current.getEpisodeNumber() != this.$source.getEpisodeNumber() || !Intrinsics.areEqual((Object)var1_1.getSelectedLanguage(), (Object)this.$source.getSelectedLanguage())) {
                            return Unit.INSTANCE;
                        }
                        DesktopCastUiKt.access$rememberDesktopCastUi$lambda$9(this.$resumeLocalIfCastFails$delegate, DesktopCastUiKt.access$rememberDesktopCastUi$lambda$11(this.$currentPlayback$delegate).isPlaying());
                        this.$platformPlayer.pause();
                        this.$castManager.connectToDevice(this.$device);
                        this.$castManager.castMedia(this.$url, this.$source.getStreamHeaders(), this.$source.getAnimeName() + " \u00b7 Episodio " + this.$source.getEpisodeNumber(), this.$source.getAnimePoster(), (long)var2_3, CastPlaybackStateKt.castMediaKey(this.$source.getAnimeId(), this.$source.getEpisodeNumber(), this.$source.getSelectedLanguage()));
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberDesktopCastUi$stopCasting(DesktopCastManager castManager, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State<CastPlaybackState> currentState$delegate, MutableState<Boolean> resumeLocalIfCastFails$delegate) {
        void var3_3;
        void var2_2;
        DesktopCastManager desktopCastManager;
        CastPlaybackState castPlaybackState = DesktopCastUiKt.rememberDesktopCastUi$lambda$12(currentState$delegate);
        if (castPlaybackState == null) {
            return;
        }
        CastPlaybackState remoteState = castPlaybackState;
        boolean resume = DesktopCastUiKt.rememberDesktopCastUi$lambda$8(resumeLocalIfCastFails$delegate) || remoteState.isPlaying();
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9(resumeLocalIfCastFails$delegate, false);
        desktopCastManager.disconnect();
        $viewModel.updateCastState(CastPlaybackState.copy$default$6550aa16(remoteState, null, null, false, CastPhase.STOPPED, 0L, 0L, null, null, null, null, 1015));
        var2_2.seekTo(var3_3.getPositionMs());
        if (resume) {
            void var1_1;
            var1_1.play();
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult rememberDesktopCastUi$lambda$13$0(boolean $showPicker, DesktopCastManager $castManager, DisposableEffectScope $this$DisposableEffect) {
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        if ($showPicker) {
            $castManager.startDiscovery();
        }
        return new DisposableEffectResult(bl, (DesktopCastManager)var1_1){
            private /* synthetic */ boolean $showPicker$inlined;
            private /* synthetic */ DesktopCastManager $castManager$inlined;
            {
                this.$showPicker$inlined = bl;
                this.$castManager$inlined = desktopCastManager;
            }

            public final void dispose() {
                if (this.$showPicker$inlined) {
                    this.$castManager$inlined.stopDiscovery();
                }
            }
        };
    }

    private static final Unit rememberDesktopCastUi$lambda$20$0(DesktopCastManager $castManager, MutableState $resumeLocalIfCastFails$delegate) {
        DesktopCastManager desktopCastManager;
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9((MutableState<Boolean>)$resumeLocalIfCastFails$delegate, true);
        desktopCastManager.play();
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$21$0(DesktopCastManager $castManager, MutableState $resumeLocalIfCastFails$delegate) {
        DesktopCastManager desktopCastManager;
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9((MutableState<Boolean>)$resumeLocalIfCastFails$delegate, false);
        desktopCastManager.pause();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberDesktopCastUi$lambda$26$0(DesktopCastManager $castManager, State $currentState$delegate, MutableState $resumeLocalIfCastFails$delegate) {
        void var1_2;
        void var2_3;
        CastPlaybackState castPlaybackState = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)$currentState$delegate);
        boolean playing = castPlaybackState != null ? castPlaybackState.isPlaying() : false;
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9((MutableState<Boolean>)var2_3, !playing);
        if (var1_2 != false) {
            $castManager.pause();
        } else {
            DesktopCastManager desktopCastManager;
            desktopCastManager.play();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberDesktopCastUi$lambda$27$0(DesktopCastManager $castManager, State $currentState$delegate, long delta) {
        CastPlaybackState remoteState = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)$currentState$delegate);
        if (remoteState != null) {
            void var2_2;
            void var1_1;
            DesktopCastManager desktopCastManager;
            desktopCastManager.seekTo(var1_1.getDisplayedPositionMs() + var2_2);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberDesktopCastUi$lambda$28$0(DesktopCastManager $castManager, State $currentState$delegate, int percent) {
        CastPlaybackState castPlaybackState = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)$currentState$delegate);
        Float volume = castPlaybackState != null ? castPlaybackState.getVolume() : null;
        if (volume != null) {
            void var2_2;
            void var1_1;
            DesktopCastManager desktopCastManager;
            desktopCastManager.setVolume(RangesKt.coerceIn((float)(var1_1.floatValue() + (float)var2_2 / 100.0f), (float)0.0f, (float)1.0f));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberDesktopCastUi$lambda$29$0(DesktopCastManager $castManager, State $currentState$delegate) {
        void var1_1;
        CastPlaybackState castPlaybackState = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)var1_1);
        $castManager.setMuted(!(castPlaybackState != null ? Intrinsics.areEqual((Object)castPlaybackState.getMuted(), (Object)Boolean.TRUE) : false));
        return Unit.INSTANCE;
    }

    private static final Unit rememberDesktopCastUi$lambda$30$0(DesktopCastManager $castManager, State $currentState$delegate) {
        Object object = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)$currentState$delegate);
        boolean bl = object != null && (object = ((CastPlaybackState)object).getPhase()) != null ? ((CastPhase)((Object)object)).getOwnsPlayback() : false;
        if (bl) {
            DesktopCastManager desktopCastManager;
            desktopCastManager.disconnect();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberDesktopCastUi$lambda$31$0(PlayerViewModel $viewModel, DesktopCastManager $castManager, State $currentState$delegate, int animeId, int number, String language) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Object object = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)var2_2);
        boolean bl = object != null && (object = ((CastPlaybackState)object).getPhase()) != null ? ((CastPhase)((Object)object)).getOwnsPlayback() : false;
        if (bl) {
            void var3_3;
            void var1_1;
            PlayerViewModel playerViewModel;
            playerViewModel.saveProgress();
            var1_1.prepareEpisodeChange(CastPlaybackStateKt.castMediaKey((int)var3_3, number, language));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$rememberDesktopCastUi$lambda$9(MutableState $resumeLocalIfCastFails$delegate, boolean bl) {
        void var1_1;
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9((MutableState<Boolean>)$resumeLocalIfCastFails$delegate, (boolean)var1_1);
    }

    public static final /* synthetic */ String access$rememberDesktopCastUi$lambda$2(State $castError$delegate) {
        return DesktopCastUiKt.rememberDesktopCastUi$lambda$2((State<String>)$castError$delegate);
    }

    public static final /* synthetic */ boolean access$rememberDesktopCastUi$lambda$8(MutableState $resumeLocalIfCastFails$delegate) {
        return DesktopCastUiKt.rememberDesktopCastUi$lambda$8((MutableState<Boolean>)$resumeLocalIfCastFails$delegate);
    }

    public static final /* synthetic */ PlayerUiState access$rememberDesktopCastUi$lambda$10(State $currentUiState$delegate) {
        return DesktopCastUiKt.rememberDesktopCastUi$lambda$10((State<PlayerUiState>)$currentUiState$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$rememberDesktopCastUi$selectDevice(Function0 $onDismissPicker, DesktopCastManager castManager, CoroutineScope scope, State currentUiState$delegate, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State currentPlayback$delegate, MutableState resumeLocalIfCastFails$delegate, CastDevice device) {
        void var2_2;
        void var1_1;
        void var3_3;
        CastDevice castDevice = device;
        MutableState mutableState = resumeLocalIfCastFails$delegate;
        State state2 = currentPlayback$delegate;
        PlatformPlayer platformPlayer = $platformPlayer;
        PlayerViewModel playerViewModel = $viewModel;
        Object object = $onDismissPicker;
        PlayerUiState playerUiState = DesktopCastUiKt.rememberDesktopCastUi$lambda$10((State<PlayerUiState>)var3_3);
        object.invoke();
        var1_1.stopDiscovery();
        String string2 = playerUiState.getStreamUrl();
        if (string2 == null) {
            return;
        }
        object = string2;
        BuildersKt.launch$default((CoroutineScope)var2_2, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$rememberDesktopCastUi$stopCasting(DesktopCastManager castManager, PlayerViewModel $viewModel, PlatformPlayer $platformPlayer, State currentState$delegate, MutableState resumeLocalIfCastFails$delegate) {
        void var2_2;
        void var1_1;
        CastPlaybackState castPlaybackState;
        MutableState mutableState = resumeLocalIfCastFails$delegate;
        DesktopCastManager desktopCastManager = castManager;
        CastPlaybackState castPlaybackState2 = DesktopCastUiKt.rememberDesktopCastUi$lambda$12((State<CastPlaybackState>)castPlaybackState);
        if (castPlaybackState2 == null) {
            return;
        }
        castPlaybackState = castPlaybackState2;
        boolean bl = DesktopCastUiKt.rememberDesktopCastUi$lambda$8((MutableState<Boolean>)mutableState) || castPlaybackState.isPlaying();
        DesktopCastUiKt.rememberDesktopCastUi$lambda$9((MutableState<Boolean>)mutableState, false);
        desktopCastManager.disconnect();
        var1_1.updateCastState(CastPlaybackState.copy$default$6550aa16(castPlaybackState, null, null, false, CastPhase.STOPPED, 0L, 0L, null, null, null, null, 1015));
        var2_2.seekTo(castPlaybackState.getPositionMs());
        if (bl) {
            var1_1.play();
        }
    }

    public static final /* synthetic */ PlaybackState access$rememberDesktopCastUi$lambda$11(State $currentPlayback$delegate) {
        State state2 = $currentPlayback$delegate;
        State state3 = state2;
        state3 = state2;
        return (PlaybackState)state2.getValue();
    }
}

