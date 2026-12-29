/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material3.SnackbarHostKt
 *  androidx.compose.material3.SnackbarHostState
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreenKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001ai\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0010\u00b2\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2={"LanguageSelectionScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;", "onLanguageSelected", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;"})
@SourceDebugExtension(value={"SMAP\nLanguageSelectionScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,64:1\n1047#2,6:65\n1128#2,3:76\n1131#2,3:80\n1047#2,6:83\n1047#2,6:89\n1047#2,6:95\n1047#2,6:101\n1047#2,6:139\n1047#2,6:145\n1047#2,6:151\n90#3:71\n88#3,4:72\n92#3:79\n70#4:107\n67#4,9:108\n77#4:161\n81#5,6:117\n88#5,6:132\n96#5:160\n402#6,9:123\n411#6:138\n412#6,2:158\n142#7:157\n85#8:162\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt\n*L\n64#1:65,6\n29#1:76,3\n29#1:80,3\n30#1:83,6\n31#1:89,6\n35#1:95,6\n41#1:101,6\n48#1:139,6\n49#1:145,6\n53#1:151,6\n29#1:71\n29#1:72,4\n29#1:79\n45#1:107\n45#1:108,9\n45#1:161\n45#1:117,6\n45#1:132,6\n45#1:160\n45#1:123,9\n45#1:138\n45#1:158,2\n60#1:157\n28#1:162\n*E\n"})
public final class LanguageSelectionScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1878812881, startOffset=839, endOffset=2350)
    public static final void LanguageSelectionScreen(LanguageSelectionViewModel viewModel, Function1<? super AnimeLanguage, Unit> onLanguageSelected, Function0<Unit> onBack, Function0<Unit> onNavigateToAnime, Function0<Unit> onNavigateToDownloads, Composer $composer, int $changed, int n) {
        int $dirty;
        block46: {
            int n2;
            int n3;
            block45: {
                block44: {
                    block43: {
                        int n4;
                        int n5;
                        block42: {
                            block41: {
                                Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                                Intrinsics.checkNotNullParameter(onLanguageSelected, (String)"onLanguageSelected");
                                Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                                $composer = $composer.startRestartGroup(-1878812881);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changedInstance(onLanguageSelected) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
                                }
                                if ((n & 8) == 0) break block41;
                                n5 = $dirty;
                                n4 = 3072;
                                break block42;
                            }
                            if (($changed & 0xC00) != 0) break block43;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onNavigateToAnime) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block44;
                    n3 = $dirty;
                    n2 = 24576;
                    break block45;
                }
                if (($changed & 0x6000) != 0) break block46;
                n3 = $dirty;
                n2 = $composer.changedInstance(onNavigateToDownloads) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            Object object2;
            Object object3;
            Function1 $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            Object object4;
            Object object5;
            KFunction value$iv;
            Object object6;
            Object object7;
            UserListsRepository value$iv2;
            SnackbarHostState $this$cache$iv2;
            Object object8;
            Object $this$cache$iv$iv;
            Function0 function0;
            Function0 value$iv3;
            Object it$iv;
            Composer $this$cache$iv3;
            if ((n & 8) != 0) {
                Object object9;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv3 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$0$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object9 = value$iv3;
                } else {
                    object9 = it$iv;
                }
                onNavigateToAnime = function0 = (Function0)object9;
            }
            if ((n & 0x10) != 0) {
                Object object10;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv3 = LanguageSelectionScreen_desktopKt::LanguageSelectionScreen$lambda$1$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object10 = value$iv3;
                } else {
                    object10 = it$iv;
                }
                onNavigateToDownloads = function0 = (Function0)object10;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1878812881, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionScreen (LanguageSelectionScreen.desktop.kt:26)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $composer$iv = $composer;
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            value$iv3 = $composer$iv;
            boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(UserListsRepository.class), null, null, (int)4, null);
                $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                object8 = value$iv$iv;
            } else {
                object8 = it$iv$iv;
            }
            Object value$iv$iv = object8;
            $this$cache$iv$iv = object8;
            UserListsRepository userLists = (UserListsRepository)object8;
            Object object11 = viewModel;
            UserListsRepository userListsRepository = userLists;
            scope$iv = $composer;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changedInstance((Object)userLists);
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                UserListsRepository invalid$iv2 = userListsRepository;
                it$iv2 = object11;
                userLists = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(viewModel, userLists, null){
                    private int label;
                    private /* synthetic */ LanguageSelectionViewModel $viewModel;
                    private /* synthetic */ UserListsRepository $userLists;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$viewModel = var1_1;
                        this.$userLists = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$viewModel.observeDesktopDetails(this.$userLists);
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
                object11 = it$iv2;
                userListsRepository = invalid$iv2;
                value$iv2 = userLists;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv2;
            }
            userLists = (Function2)object7;
            EffectsKt.LaunchedEffect((Object)object11, (Object)userListsRepository, (Function2)userLists, (Composer)$composer, (int)(LanguageSelectionViewModel.$stable | 0xE & $dirty));
            Composer $this$cache$iv4 = $composer;
            it$iv2 = $this$cache$iv4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new SnackbarHostState();
                $this$cache$iv4.updateRememberedValue((Object)value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv2;
            }
            SnackbarHostState snackbarHostState = $this$cache$iv2 = (SnackbarHostState)object6;
            Object object12 = LanguageSelectionScreen_desktopKt.LanguageSelectionScreen$lambda$2((State<LanguageSelectionViewModel.LanguageUiState>)state$delegate).getDownloadMessage();
            $this$cache$iv4 = $composer;
            boolean invalid$iv22 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv2 = $this$cache$iv4.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object12;
                object12 = it$iv2;
                value$iv = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((LanguageSelectionViewModel)((Object)((CallableReference)this).receiver)).dismissDownloadMessage();
                    }
                };
                $this$cache$iv4.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv2;
            }
            KFunction invalid$iv22 = (KFunction)object5;
            LanguageSelectionScreenKt.DownloadMessageHandler(object12, (Function0<Unit>)((Function0)invalid$iv22), snackbarHostState, $composer, 384);
            Object object13 = LanguageSelectionScreen_desktopKt.LanguageSelectionScreen$lambda$2((State<LanguageSelectionViewModel.LanguageUiState>)state$delegate).getSpendMessage();
            $this$cache$iv4 = $composer;
            boolean invalid$iv32 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv2 = $this$cache$iv4.rememberedValue();
            if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object13;
                object13 = it$iv2;
                value$iv = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((LanguageSelectionViewModel)((Object)((CallableReference)this).receiver)).dismissSpendMessage();
                    }
                };
                $this$cache$iv4.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv2;
            }
            KFunction invalid$iv32 = (KFunction)object4;
            LanguageSelectionScreenKt.DownloadMessageHandler(object13, (Function0<Unit>)((Function0)invalid$iv32), snackbarHostState, $composer, 384);
            invalid$iv32 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv2 = $composer;
            $this$cache$iv4 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv4, (boolean)false);
            value$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope $this$LanguageSelectionScreen_u24lambda_u247 = (BoxScope)BoxScopeInstance.INSTANCE;
            LanguageSelectionViewModel.LanguageUiState languageUiState = LanguageSelectionScreen_desktopKt.LanguageSelectionScreen$lambda$2((State<LanguageSelectionViewModel.LanguageUiState>)state$delegate);
            state$delegate = $composer2;
            boolean invalid$iv4 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | ($dirty & 0x70) == 32;
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                languageUiState = invalid$iv4 = languageUiState;
                Function1 value$iv4 = arg_0 -> LanguageSelectionScreen_desktopKt.LanguageSelectionScreen$lambda$7$0$0(viewModel, onLanguageSelected, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv3;
            }
            Object object14 = $this$cache$iv = (Function1)object3;
            $this$cache$iv = $composer2;
            invalid$iv5 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv5 || it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object14;
                LanguageSelectionViewModel.LanguageUiState invalid$iv5 = languageUiState;
                function02 = (KFunction)new Function1<AnimeLanguage, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke(AnimeLanguage p0) {
                        LanguageSelectionViewModel languageSelectionViewModel;
                        Intrinsics.checkNotNullParameter((Object)((Object)p0), (String)"p0");
                        void var2_2 = languageSelectionViewModel;
                        languageSelectionViewModel = (LanguageSelectionViewModel)((Object)((CallableReference)this).receiver);
                        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"language");
                        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)languageSelectionViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(languageSelectionViewModel, (AnimeLanguage)var2_2, null){
                            private Object L$0;
                            private Object L$1;
                            private int I$0;
                            private int I$1;
                            private int label;
                            private /* synthetic */ LanguageSelectionViewModel this$0;
                            private /* synthetic */ AnimeLanguage $language;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$language = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object $result) {
                                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        state = (LanguageSelectionViewModel.LanguageUiState)LanguageSelectionViewModel.access$get_uiState$p(this.this$0).getValue();
                                        if (!LanguageSelectionViewModel.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                                            message = LanguageSelectionViewModel.access$getSessionManager$p(this.this$0).isPremium() != false ? "No se pudo verificar Premium en este dispositivo. Actualiza Inicio e int\u00e9ntalo de nuevo." : "Solo usuarios Premium pueden descargar";
                                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageSelectionViewModel.LanguageUiState.copy$default$ab4e12(var4_7 = (LanguageSelectionViewModel.LanguageUiState)prevValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, message, false, false, 0, false, null, 0x7DFFFF)))) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        v0 = StringsKt.toIntOrNull((String)this.$language.getCode());
                                        if (v0 == null) {
                                            return Unit.INSTANCE;
                                        }
                                        langInt = v0;
                                        this.L$0 = prevValue$iv;
                                        this.I$0 = langInt;
                                        this.label = 1;
                                        v1 = LanguageSelectionViewModel.access$isEpisodeDownloaded$p(this.this$0).invoke(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), langInt, (Continuation<? super Boolean>)((Continuation)this));
                                        if (v1 == var5_2) {
                                            return var5_2;
                                        }
                                        ** GOTO lbl28
                                    }
                                    case 1: {
                                        langInt = this.I$0;
                                        state = (LanguageSelectionViewModel.LanguageUiState)this.L$0;
                                        ResultKt.throwOnFailure((Object)$this$update$iv);
                                        v1 = $this$update$iv;
lbl28:
                                        // 2 sources

                                        if (((Boolean)v1).booleanValue()) {
                                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                            do {
                                                prevValue$iv = $this$update$iv.getValue();
                                                nextValue$iv = (LanguageSelectionViewModel.LanguageUiState)prevValue$iv;
                                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageSelectionViewModel.LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Este episodio ya est\u00e1 descargado", false, false, 0, false, null, 0x7DFFFF))));
                                            return Unit.INSTANCE;
                                        }
                                        this.L$0 = prevValue$iv;
                                        this.I$0 = langInt;
                                        this.label = 2;
                                        v2 = LanguageSelectionViewModel.access$getCanDownloadMore$p(this.this$0).invoke((Continuation<? super Boolean>)((Continuation)this));
                                        if (v2 == var5_2) {
                                            return var5_2;
                                        }
                                        ** GOTO lbl47
                                    }
                                    case 2: {
                                        langInt = this.I$0;
                                        state = (LanguageSelectionViewModel.LanguageUiState)this.L$0;
                                        ResultKt.throwOnFailure((Object)$this$update$iv);
                                        v2 = $this$update$iv;
lbl47:
                                        // 2 sources

                                        if (!((Boolean)v2).booleanValue()) {
                                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p(this.this$0);
                                            do {
                                                prevValue$iv = $this$update$iv.getValue();
                                                nextValue$iv = (LanguageSelectionViewModel.LanguageUiState)prevValue$iv;
                                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageSelectionViewModel.LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "L\u00edmite de descargas alcanzado", false, false, 0, false, null, 0x7DFFFF))));
                                            return Unit.INSTANCE;
                                        }
                                        this.L$0 = prevValue$iv;
                                        this.I$0 = langInt;
                                        this.label = 3;
                                        v3 = LanguageSelectionViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(LanguageSelectionViewModel.access$getAnimeId$p(this.this$0), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), (Continuation<? super Episode>)((Continuation)this));
                                        if (v3 == var5_2) {
                                            return var5_2;
                                        }
                                        ** GOTO lbl66
                                    }
                                    case 3: {
                                        langInt = this.I$0;
                                        state = (LanguageSelectionViewModel.LanguageUiState)this.L$0;
                                        ResultKt.throwOnFailure((Object)$this$update$iv);
                                        v3 = $this$update$iv;
lbl66:
                                        // 2 sources

                                        episodeId = (episode /* !! */  = (Episode)v3) != null ? episode /* !! */ .getId() : 0;
                                        v4 = LanguageSelectionViewModel.access$getQueueDownload$p(this.this$0);
                                        v5 = LanguageSelectionViewModel.access$getAnimeId$p(this.this$0);
                                        v6 = state.getAnimeName();
                                        if (v6 == null) {
                                            v6 = "";
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)episode /* !! */ );
                                        this.I$0 = langInt;
                                        this.I$1 = episodeId;
                                        this.label = 4;
                                        v7 = v4.invoke-bMdYcbs(v5, v6, state.getAnimePoster(), LanguageSelectionViewModel.access$getEpisodeNumber$p(this.this$0), episodeId, langInt, (Continuation<? super Result<String>>)((Continuation)this));
                                        if (v7 == var5_2) {
                                            return var5_2;
                                        }
                                        ** GOTO lbl90
                                    }
                                    case 4: {
                                        (Episode)this.L$1;
                                        (LanguageSelectionViewModel.LanguageUiState)this.L$0;
                                        ResultKt.throwOnFailure((Object)episode /* !! */ );
                                        v7 = ((Result)episode /* !! */ ).unbox-impl();
lbl90:
                                        // 2 sources

                                        var2_3 = v7;
                                        episodeId = v7;
                                        episode /* !! */  = this.this$0;
                                        var2_3 = this.$language;
                                        langInt = this.this$0;
                                        v8 = Result.exceptionOrNull-impl((Object)episodeId);
                                        if (v8 == null) {
                                            (String)episodeId;
                                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p((LanguageSelectionViewModel)episode /* !! */ );
                                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = LanguageSelectionViewModel.LanguageUiState.copy$default$ab4e12((LanguageSelectionViewModel.LanguageUiState)(var5_2 = (LanguageSelectionViewModel.LanguageUiState)prevValue$iv), 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, "Descarga en cola: Ep. " + LanguageSelectionViewModel.access$getEpisodeNumber$p((LanguageSelectionViewModel)episode /* !! */ ) + " " + var2_3.getShortName(), false, false, 0, false, null, 0x7DFFFF)))) {
                                            }
                                        } else {
                                            error = v8;
                                            $this$update$iv = LanguageSelectionViewModel.access$get_uiState$p((LanguageSelectionViewModel)$this$update$iv);
                                            do {
                                                prevValue$iv = $this$update$iv.getValue();
                                                nextValue$iv = (LanguageSelectionViewModel.LanguageUiState)prevValue$iv;
                                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = LanguageSelectionViewModel.LanguageUiState.copy$default$ab4e12(nextValue$iv, 0, null, null, 0L, 0L, null, false, null, null, null, 0, null, null, false, false, false, false, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo iniciar la descarga"), false, false, 0, false, null, 0x7DFFFF))));
                                        }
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
                };
                languageUiState = invalid$iv5;
                object14 = it$iv3;
                Function0 value$iv5 = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv5);
                object2 = value$iv5;
            } else {
                object2 = it$iv3;
            }
            $this$cache$iv = (KFunction)object2;
            Function1 function1 = $this$cache$iv;
            Function0<Unit> function03 = onBack;
            Function0 function04 = onNavigateToAnime;
            Function0 function05 = onNavigateToDownloads;
            $this$cache$iv = $composer2;
            boolean invalid$iv62 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv62 || it$iv3 == Composer.Companion.getEmpty()) {
                Function0 function06 = function05;
                Function0 function07 = function04;
                Function0<Unit> function08 = function03;
                function02 = function1;
                it$iv3 = object14;
                LanguageSelectionViewModel.LanguageUiState invalid$iv62 = languageUiState;
                KFunction kFunction = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((LanguageSelectionViewModel)((Object)((CallableReference)this).receiver)).spendPointForEpisode();
                    }
                };
                languageUiState = invalid$iv62;
                object14 = it$iv3;
                function1 = function02;
                function03 = function08;
                function04 = function07;
                function05 = function06;
                KFunction value$iv6 = kFunction;
                $this$cache$iv.updateRememberedValue((Object)value$iv6);
                object = value$iv6;
            } else {
                object = it$iv3;
            }
            function0 = (KFunction)object;
            DesktopLanguageScreenKt.DesktopLanguageScreen(languageUiState, (Function1<? super AnimeLanguage, Unit>)object14, (Function1<? super AnimeLanguage, Unit>)function1, function03, (Function0<Unit>)function04, (Function0<Unit>)function05, (Function0<Unit>)function0, (Composer)$composer2, LanguageSelectionViewModel.LanguageUiState.$stable | 0x1C00 & $dirty << 3 | 0xE000 & $dirty << 3 | 0x70000 & $dirty << 3);
            SnackbarHostKt.SnackbarHost((SnackbarHostState)snackbarHostState, (Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)$this$LanguageSelectionScreen_u24lambda_u247.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter()), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)16.0f), (int)7, null), null, (Composer)$composer2, (int)6, (int)4);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            LanguageSelectionViewModel languageSelectionViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageSelectionScreen_desktopKt.LanguageSelectionScreen$lambda$8(languageSelectionViewModel, (Function1)var1_1, (Function0)var2_2, (Function0)var3_3, onNavigateToDownloads, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final LanguageSelectionViewModel.LanguageUiState LanguageSelectionScreen$lambda$2(State<LanguageSelectionViewModel.LanguageUiState> $state$delegate) {
        State<LanguageSelectionViewModel.LanguageUiState> state2 = $state$delegate;
        return (LanguageSelectionViewModel.LanguageUiState)state2.getValue();
    }

    private static final Unit LanguageSelectionScreen$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit LanguageSelectionScreen$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageSelectionScreen$lambda$7$0$0(LanguageSelectionViewModel $viewModel, Function1 $onLanguageSelected, AnimeLanguage language) {
        void var1_1;
        void var2_2;
        LanguageSelectionViewModel languageSelectionViewModel;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        languageSelectionViewModel.selectLanguage((AnimeLanguage)var2_2, (Function1<? super AnimeLanguage, Unit>)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageSelectionScreen$lambda$8(LanguageSelectionViewModel $viewModel, Function1 $onLanguageSelected, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageSelectionScreen_desktopKt.LanguageSelectionScreen($viewModel, (Function1<? super AnimeLanguage, Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onNavigateToDownloads, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

