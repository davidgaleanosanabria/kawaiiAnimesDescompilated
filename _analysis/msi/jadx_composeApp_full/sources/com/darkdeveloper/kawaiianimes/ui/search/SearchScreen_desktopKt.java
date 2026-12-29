package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel.C04551;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a=\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"SearchScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;", "(Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;"})
@SourceDebugExtension({"SMAP\nSearchScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt\n+ 2 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,31:1\n54#2:32\n48#2,9:33\n1047#3,6:42\n85#4:48\n*S KotlinDebug\n*F\n+ 1 SearchScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt\n*L\n31#1:32\n31#1:33,9\n15#1:42,6\n14#1:48\n*E\n"})
public final class SearchScreen_desktopKt {
    private static final Unit SearchScreen$lambda$2(Function1 $onAnimeClick, SearchViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        SearchScreen($onAnimeClick, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final SearchUiState SearchScreen$lambda$0(State<SearchUiState> state) {
        return (SearchUiState) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1583124723, startOffset = 314, endOffset = 1077)
    @Composable
    public static final void SearchScreen(Function1<? super Anime, Unit> function1, SearchViewModel viewModel, Composer $composer, int $changed, int i) {
        Object obj;
        int i2;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Composer $composer2 = $composer.startRestartGroup(1583124723);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            int i3 = $dirty;
            if ((i & 2) != 0) {
                i2 = 16;
            } else {
                if (($changed & 64) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel)) {
                    i2 = 32;
                } else {
                    i2 = 16;
                }
            }
            $dirty = i3 | i2;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0 && !$composer2.getDefaultsInvalid()) {
                $composer2.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty &= -113;
                }
            } else if ((i & 2) != 0) {
                ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
                if (viewModelStoreOwner$iv == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                viewModel = (SearchViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SearchViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                $dirty &= -113;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583124723, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchScreen (SearchScreen.desktop.kt:12)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSearchState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            boolean invalid$iv = (((($dirty & 112) ^ 48) > 32 && $composer2.changed(viewModel)) || ($dirty & 48) == 32) | (($dirty & 14) == 4);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                SearchViewModel searchViewModel = viewModel;
                Object value$iv = new SearchActions(new SearchScreen_desktopKt$SearchScreen$actions$1$1(viewModel), new SearchScreen_desktopKt$SearchScreen$actions$1$2(viewModel), new SearchScreen_desktopKt$SearchScreen$actions$1$3(viewModel), new SearchScreen_desktopKt$SearchScreen$actions$1$4(viewModel), (v2) -> {
                    return SearchScreen$lambda$1$0(r6, r7, v2);
                }, new SearchScreen_desktopKt$SearchScreen$actions$1$6(viewModel), new SearchScreen_desktopKt$SearchScreen$actions$1$7(viewModel));
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SearchActions actions = (SearchActions) obj;
            SearchUiState searchUiState = (SearchUiState) state$delegate.getValue();
            int i4 = SearchUiState.$stable;
            int i5 = SearchActions.$stable;
            DesktopSearchScreenKt.DesktopSearchScreen(searchUiState, actions, $composer2, i4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchViewModel searchViewModel2 = viewModel;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SearchScreen$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit SearchScreen$lambda$1$0(SearchViewModel $viewModel, Function1 $onAnimeClick, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope($viewModel), (CoroutineContext) null, (CoroutineStart) null, $viewModel.new C04551(anime.getId(), null), 3, (Object) null);
        $onAnimeClick.invoke(anime);
        return Unit.INSTANCE;
    }
}
