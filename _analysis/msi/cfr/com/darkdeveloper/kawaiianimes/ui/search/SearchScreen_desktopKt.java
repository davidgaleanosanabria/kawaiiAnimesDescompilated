/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchActions;
import com.darkdeveloper.kawaiianimes.ui.search.SearchUiState;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a=\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\f\u00b2\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2={"SearchScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;", "(Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;"})
@SourceDebugExtension(value={"SMAP\nSearchScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,31:1\n54#2:32\n48#2,9:33\n1047#3,6:42\n85#4:48\n*S KotlinDebug\n*F\n+ 1 SearchScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt\n*L\n31#1:32\n31#1:33,9\n15#1:42,6\n14#1:48\n*E\n"})
public final class SearchScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1583124723, startOffset=314, endOffset=1077)
    public static final void SearchScreen(Function1<? super Anime, Unit> onAnimeClick, SearchViewModel viewModel, Composer $composer, int $changed, int n) {
        void var2_2;
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        $composer = $composer.startRestartGroup(1583124723);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (n & 2) == 0 && (($changed & 0x40) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            SearchActions searchActions;
            Object object;
            void $this$cache$iv;
            CreationExtras extras$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 2) != 0) {
                    Composer $composer$iv = $composer;
                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
                    extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
                    viewModelStoreOwner$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(SearchViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
                    viewModel = (SearchViewModel)viewModelStoreOwner$iv;
                    $dirty &= 0xFFFFFF8F;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 2) != 0) {
                    $dirty &= 0xFFFFFF8F;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1583124723, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchScreen (SearchScreen.desktop.kt:12)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSearchState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            extras$iv = $composer;
            boolean invalid$iv = (($dirty & 0x70 ^ 0x30) > 32 && $composer.changed((Object)viewModel) || ($dirty & 0x30) == 32) | ($dirty & 0xE) == 4;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                SearchActions value$iv = new SearchActions((Function1<? super String, Unit>)((Function1)new Function1<String, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((SearchViewModel)((Object)((CallableReference)this).receiver)).onQueryChange((String)var1_1);
                    }
                }), (Function0<Unit>)((Function0)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((SearchViewModel)((Object)((CallableReference)this).receiver)).clearQuery();
                    }
                }), (Function1<? super FilterOptions, Unit>)((Function1)new Function1<FilterOptions, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(FilterOptions p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((SearchViewModel)((Object)((CallableReference)this).receiver)).updateFilters((FilterOptions)var1_1);
                    }
                }), (Function0<Unit>)((Function0)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        SearchViewModel searchViewModel = (SearchViewModel)((Object)((CallableReference)this).receiver);
                        searchViewModel.updateFilters(new FilterOptions(null, null, null, null, null, null, 63));
                    }
                }), (Function1<? super Anime, Unit>)((Function1)arg_0 -> SearchScreen_desktopKt.SearchScreen$lambda$1$0(viewModel, onAnimeClick, arg_0)), (Function0<Unit>)((Function0)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        SearchViewModel searchViewModel = (SearchViewModel)((Object)((CallableReference)this).receiver);
                        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)searchViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(searchViewModel, null){
                            private int label;
                            private /* synthetic */ SearchViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        if (SearchViewModel.access$getClearHistory$p(this.this$0).invoke((Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)var1_1);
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
                }), (Function1<? super Integer, Unit>)((Function1)new Function1<Integer, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        void var2_3 = var1_1;
                        SearchViewModel searchViewModel = (SearchViewModel)((Object)((CallableReference)this).receiver);
                        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)searchViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(searchViewModel, (int)var2_3, null){
                            private int label;
                            private /* synthetic */ SearchViewModel this$0;
                            private /* synthetic */ int $animeId;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$animeId = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        if (SearchViewModel.access$getRemoveFromHistory$p(this.this$0).invoke(this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)var1_1);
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
                }));
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            SearchActions actions2 = searchActions = (SearchActions)object;
            State state2 = state$delegate;
            searchActions = state2;
            searchActions = state2;
            DesktopSearchScreenKt.DesktopSearchScreen((SearchUiState)state2.getValue(), actions2, $composer, SearchUiState.$stable);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            Function1<? super Anime, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreen_desktopKt.SearchScreen$lambda$2(function1, (SearchViewModel)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final SearchUiState SearchScreen$lambda$0(State<SearchUiState> $state$delegate) {
        State<SearchUiState> state2 = $state$delegate;
        return (SearchUiState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchScreen$lambda$1$0(SearchViewModel $viewModel, Function1 $onAnimeClick, Anime anime) {
        void var2_2;
        void var1_1;
        SearchViewModel searchViewModel;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int n = anime.getId();
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)searchViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(searchViewModel, n, null){
            private int label;
            private /* synthetic */ SearchViewModel this$0;
            private /* synthetic */ int $animeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SearchViewModel.access$getAddToHistory$p(this.this$0).invoke(this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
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
        var1_1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchScreen$lambda$2(Function1 $onAnimeClick, SearchViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchScreen_desktopKt.SearchScreen((Function1<? super Anime, Unit>)$onAnimeClick, (SearchViewModel)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }
}

