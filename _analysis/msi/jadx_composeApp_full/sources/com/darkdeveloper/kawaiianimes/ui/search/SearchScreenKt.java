package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FilterListKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SheetDefaultsKt;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt;
import com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGridKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: SearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0007\u001a¡\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001a©\u0001\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0018\u001a\u008b\u0001\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\"\u001ao\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001c2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010&\u001aI\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010*\u001aI\u0010+\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010*\u001a\u001f\u0010,\u001a\u00020\u0001H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010-¨\u0006.²\u0006\n\u0010/\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"DesktopSearchLayout", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "onQueryChange", "Lkotlin/Function1;", "", "onClearQuery", "Lkotlin/Function0;", "onFiltersChange", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "onClearFilters", "onAnimeClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClearHistory", "onRemoveFromHistory", "", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "MobileSearchLayout", "initialQuery", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SearchInputBar", "query", "showFilterButton", "", "modifier", "Landroidx/compose/ui/Modifier;", "hasActiveFilters", "onFilterClick", "onFocusChanged", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "SearchContent", "hasActiveSearch", "requestKeyboardFocus", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "AnimeResultsGrid", "animes", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;I)V", "PopularAnimeSection", "EmptySearchMessage", "(Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "showFilters", "searchFieldFocused"})
@SourceDebugExtension({"SMAP\nSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,473:1\n1047#2,6:474\n1047#2,6:480\n1047#2,6:551\n1047#2,6:557\n1047#2,6:571\n1047#2,6:577\n1047#2,6:616\n1047#2,6:622\n1047#2,6:628\n1047#2,6:638\n1047#2,6:644\n1047#2,6:650\n1047#2,6:656\n1047#2,6:734\n1047#2,6:773\n99#3:486\n96#3,9:487\n106#3:570\n99#3:797\n95#3,10:798\n106#3:833\n81#4,6:496\n88#4,6:511\n81#4,6:528\n88#4,6:543\n96#4:565\n96#4:569\n81#4,6:593\n88#4,6:608\n96#4:636\n81#4,6:671\n88#4,6:686\n81#4,6:703\n88#4,6:718\n96#4:727\n96#4:731\n81#4,6:750\n88#4,6:765\n96#4:781\n81#4,6:808\n88#4,6:823\n96#4:832\n402#5,9:502\n411#5:517\n402#5,9:534\n411#5:549\n412#5,2:563\n412#5,2:567\n402#5,9:599\n411#5:614\n412#5,2:634\n402#5,9:677\n411#5:692\n402#5,9:709\n411#5,3:724\n412#5,2:729\n402#5,9:756\n411#5:771\n412#5,2:779\n402#5,9:814\n411#5,3:829\n87#6:518\n84#6,9:519\n94#6:566\n87#6:583\n84#6,9:584\n94#6:637\n87#6:693\n84#6,9:694\n94#6:728\n87#6:740\n84#6,9:741\n94#6:782\n142#7:550\n142#7:615\n142#7:733\n142#7:772\n142#7:795\n142#7:796\n70#8:662\n68#8,8:663\n77#8:732\n85#9:783\n117#9,2:784\n85#9:786\n117#9,2:787\n85#9:789\n117#9,2:790\n85#9:792\n117#9,2:793\n706#10,18:834\n706#10,18:852\n*S KotlinDebug\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreenKt\n*L\n99#1:474,6\n101#1:480,6\n122#1:551,6\n123#1:557,6\n179#1:571,6\n181#1:577,6\n187#1:616,6\n191#1:622,6\n197#1:628,6\n221#1:638,6\n250#1:644,6\n251#1:650,6\n312#1:656,6\n407#1:734,6\n454#1:773,6\n103#1:486\n103#1:487,9\n103#1:570\n270#1:797\n270#1:798,10\n270#1:833\n103#1:496,6\n103#1:511,6\n110#1:528,6\n110#1:543,6\n110#1:565\n103#1:569\n183#1:593,6\n183#1:608,6\n183#1:636\n330#1:671,6\n330#1:686,6\n356#1:703,6\n356#1:718,6\n356#1:727\n330#1:731\n434#1:750,6\n434#1:765,6\n434#1:781\n270#1:808,6\n270#1:823,6\n270#1:832\n103#1:502,9\n103#1:517\n110#1:534,9\n110#1:549\n110#1:563,2\n103#1:567,2\n183#1:599,9\n183#1:614\n183#1:634,2\n330#1:677,9\n330#1:692\n356#1:709,9\n356#1:724,3\n330#1:729,2\n434#1:756,9\n434#1:771\n434#1:779,2\n270#1:814,9\n270#1:829,3\n110#1:518\n110#1:519,9\n110#1:566\n183#1:583\n183#1:584,9\n183#1:637\n356#1:693\n356#1:694,9\n356#1:728\n434#1:740\n434#1:741,9\n434#1:782\n124#1:550\n198#1:615\n404#1:733\n439#1:772\n149#1:795\n152#1:796\n330#1:662\n330#1:663,8\n330#1:732\n99#1:783\n99#1:784,2\n101#1:786\n101#1:787,2\n179#1:789\n179#1:790,2\n181#1:792\n181#1:793,2\n408#1:834,18\n455#1:852,18\n*E\n"})
public final class SearchScreenKt {
    private static final Unit SearchInputBar$lambda$4(String $query, Function1 $onQueryChange, Function0 $onClearQuery, boolean $showFilterButton, Modifier $modifier, boolean $hasActiveFilters, Function0 $onFilterClick, Function1 $onFocusChanged, int $$changed, int $$default, Composer $composer, int $force) {
        SearchInputBar($query, $onQueryChange, $onClearQuery, $showFilterButton, $modifier, $hasActiveFilters, $onFilterClick, $onFocusChanged, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SearchContent$lambda$1(SearchUiState $state, boolean $hasActiveSearch, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, int $$changed, int $$default, Composer $composer, int $force) {
        SearchContent($state, $hasActiveSearch, $onAnimeClick, $onClearHistory, $onRemoveFromHistory, $requestKeyboardFocus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeResultsGrid$lambda$1(List $animes, Function1 $onAnimeClick, boolean $requestKeyboardFocus, int $$changed, Composer $composer, int $force) {
        AnimeResultsGrid($animes, $onAnimeClick, $requestKeyboardFocus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PopularAnimeSection$lambda$1(List $animes, Function1 $onAnimeClick, boolean $requestKeyboardFocus, int $$changed, Composer $composer, int $force) {
        PopularAnimeSection($animes, $onAnimeClick, $requestKeyboardFocus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EmptySearchMessage$lambda$0(int $$changed, Composer $composer, int $force) {
        EmptySearchMessage($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -600127009, startOffset = 4093, endOffset = 6745)
    @Composable
    private static void DesktopSearchLayout(SearchUiState state, Function1<? super String, Unit> function1, Function0<Unit> function0, Function1<? super FilterOptions, Unit> function2, Function0<Unit> function3, Function1<? super Anime, Unit> function4, Function0<Unit> function5, Function1<? super Integer, Unit> function6, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onQueryChange");
        Intrinsics.checkNotNullParameter(function0, "onClearQuery");
        Intrinsics.checkNotNullParameter(function2, "onFiltersChange");
        Intrinsics.checkNotNullParameter(function3, "onClearFilters");
        Intrinsics.checkNotNullParameter(function4, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function5, "onClearHistory");
        Intrinsics.checkNotNullParameter(function6, "onRemoveFromHistory");
        Composer $composer2 = $composer.startRestartGroup(-600127009);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function6) ? 8388608 : 4194304;
        }
        if ($composer2.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-600127009, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout (SearchScreen.kt:97)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState showFilters$delegate = (MutableState) obj;
            String query = state.getActiveFilters().getQuery();
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            State state2 = (MutableState) obj2;
            Modifier modifier$iv = WindowInsetsPadding_skikoKt.statusBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$DesktopSearchLayout_u24lambda_u246 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DesktopSearchLayout_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            boolean hasActiveFilters = state.getActiveFilters().getHasActiveFilters();
            String str = query;
            Function1<? super String, Unit> function7 = function1;
            Function0<Unit> function8 = function0;
            boolean z = true;
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
            boolean z2 = hasActiveFilters;
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv3 = () -> {
                    return DesktopSearchLayout$lambda$6$0$0$0(r0);
                };
                str = str;
                function7 = function7;
                function8 = function8;
                z = true;
                modifier = modifier;
                z2 = z2;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = objRememberedValue;
            }
            Function0 function9 = (Function0) obj3;
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                String str2 = str;
                Object value$iv4 = (v1) -> {
                    return DesktopSearchLayout$lambda$6$0$1$0(r0, v1);
                };
                str = str2;
                function7 = function7;
                function8 = function8;
                z = true;
                modifier = modifier;
                z2 = z2;
                function9 = function9;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = objRememberedValue2;
            }
            SearchInputBar(str, function7, function8, z, modifier, z2, function9, (Function1) obj4, $composer2, 14183424 | (112 & $dirty) | (896 & $dirty), 0);
            SearchFilterPanelKt.ActiveFiltersBar(state.getActiveFilters(), function2, function3, null, $composer2, FilterOptions.$stable | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 8);
            SearchContent(state, (!StringsKt.isBlank(query)) || state.getHasActiveFilters(), function4, function5, function6, !((Boolean) state2.getValue()).booleanValue(), $composer2, SearchUiState.$stable | (14 & $dirty) | (896 & ($dirty >> 9)) | (7168 & ($dirty >> 9)) | (57344 & ($dirty >> 9)), 0);
            $composer2.endNode();
            AnimatedVisibilityKt.AnimatedVisibility($this$DesktopSearchLayout_u24lambda_u246, DesktopSearchLayout$lambda$1(showFilters$delegate), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1601283549, true, (v3, v4, v5) -> {
                return DesktopSearchLayout$lambda$6$1(r8, r9, r10, v3, v4, v5);
            }, $composer2, 54), $composer2, 1572870, 30);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopSearchLayout$lambda$7(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final boolean DesktopSearchLayout$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DesktopSearchLayout$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void DesktopSearchLayout$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1601283549, startOffset = 6254, endOffset = 6737)
    @Composable
    private static final Unit DesktopSearchLayout$lambda$6$1(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1601283549, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout.<anonymous>.<anonymous> (SearchScreen.kt:146)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(300.0f)), 0.0f, 1, (Object) null), (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainer-0d7_KjU(), 0L, Dp.constructor-impl(2.0f), 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1205234392, true, (v3, v4) -> {
                return DesktopSearchLayout$lambda$6$1$0(r9, r10, r11, v3, v4);
            }, $composer, 54), $composer, 12607494, 106);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1205234392, startOffset = 6507, endOffset = 6727)
    @Composable
    private static final Unit DesktopSearchLayout$lambda$6$1$0(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1205234392, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:153)");
            }
            SearchFilterPanelKt.SearchFilterPanel($state.getActiveFilters(), $onFiltersChange, $onClearFilters, null, $composer, FilterOptions.$stable, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1556045758, startOffset = 6874, endOffset = 9170)
    @Composable
    private static void MobileSearchLayout(SearchUiState state, String initialQuery, Function1<? super String, Unit> function1, Function0<Unit> function0, Function1<? super FilterOptions, Unit> function2, Function0<Unit> function3, Function1<? super Anime, Unit> function4, Function0<Unit> function5, Function1<? super Integer, Unit> function6, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(initialQuery, "initialQuery");
        Intrinsics.checkNotNullParameter(function1, "onQueryChange");
        Intrinsics.checkNotNullParameter(function0, "onClearQuery");
        Intrinsics.checkNotNullParameter(function2, "onFiltersChange");
        Intrinsics.checkNotNullParameter(function3, "onClearFilters");
        Intrinsics.checkNotNullParameter(function4, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function5, "onClearHistory");
        Intrinsics.checkNotNullParameter(function6, "onRemoveFromHistory");
        Composer $composer2 = $composer.startRestartGroup(1556045758);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(initialQuery) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function6) ? 67108864 : 33554432;
        }
        if ($composer2.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1556045758, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout (SearchScreen.kt:177)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            State state2 = (MutableState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(initialQuery, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState query$delegate = (MutableState) obj2;
            Modifier modifier$iv = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            String strMobileSearchLayout$lambda$4 = MobileSearchLayout$lambda$4(query$delegate);
            boolean hasActiveFilters = state.getActiveFilters().getHasActiveFilters();
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(12.0f));
            String str = strMobileSearchLayout$lambda$4;
            boolean invalid$iv = ($dirty & 896) == 256;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v2) -> {
                    return MobileSearchLayout$lambda$6$0$0(r0, r1, v2);
                };
                str = str;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function7 = (Function1) obj3;
            boolean invalid$iv2 = ($dirty & 7168) == 2048;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                String str2 = str;
                Object value$iv4 = () -> {
                    return MobileSearchLayout$lambda$6$1$0(r0, r1);
                };
                str = str2;
                function7 = function7;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function0 function8 = (Function0) obj4;
            boolean z = true;
            Modifier modifier2 = modifier;
            boolean z2 = hasActiveFilters;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                String str3 = str;
                Object value$iv5 = () -> {
                    return MobileSearchLayout$lambda$6$2$0(r0);
                };
                str = str3;
                function7 = function7;
                function8 = function8;
                z = true;
                modifier2 = modifier2;
                z2 = z2;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            SearchInputBar(str, function7, function8, z, modifier2, z2, (Function0) obj5, null, $composer2, 1600512, 128);
            SearchFilterPanelKt.ActiveFiltersBar(state.getActiveFilters(), function2, function3, null, $composer2, FilterOptions.$stable | (112 & ($dirty >> 9)) | (896 & ($dirty >> 9)), 8);
            SearchContent(state, (!StringsKt.isBlank(MobileSearchLayout$lambda$4(query$delegate))) || state.getHasActiveFilters(), function4, function5, function6, false, $composer2, SearchUiState.$stable | (14 & $dirty) | (896 & ($dirty >> 12)) | (7168 & ($dirty >> 12)) | (57344 & ($dirty >> 12)), 32);
            $composer2.endNode();
            if (((Boolean) state2.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(578911404);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = () -> {
                        return MobileSearchLayout$lambda$7$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv6;
                }
                ModalBottomSheetKt.ModalBottomSheet-YbuCTN8((Function0) obj6, (Modifier) null, SheetDefaultsKt.rememberBottomSheetState(SheetValue.Hidden, CollectionsKt.toSet(SheetValue.getEntries()), (Function1) null, $composer2, 6, 4), 0.0f, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-1002238747, true, (v3, v4, v5) -> {
                    return MobileSearchLayout$lambda$8(r15, r16, r17, v3, v4, v5);
                }, $composer2, 54), $composer2, 6, 3072, 8122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(579426500);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return MobileSearchLayout$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final void MobileSearchLayout$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String MobileSearchLayout$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Unit MobileSearchLayout$lambda$6$0$0(Function1 $onQueryChange, MutableState $query$delegate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        $query$delegate.setValue(text);
        $onQueryChange.invoke(text);
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$6$1$0(Function0 $onClearQuery, MutableState $query$delegate) {
        $query$delegate.setValue("");
        $onClearQuery.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$6$2$0(MutableState $showFilters$delegate) {
        MobileSearchLayout$lambda$2($showFilters$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$7$0(MutableState $showFilters$delegate) {
        MobileSearchLayout$lambda$2($showFilters$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1002238747, startOffset = 8966, endOffset = 9162)
    @Composable
    private static final Unit MobileSearchLayout$lambda$8(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1002238747, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout.<anonymous> (SearchScreen.kt:227)");
            }
            SearchFilterPanelKt.SearchFilterPanel($state.getActiveFilters(), $onFiltersChange, $onClearFilters, null, $composer, FilterOptions.$stable, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchInputBar$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit SearchInputBar$lambda$1$0(boolean it) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x02be  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:112:0x0354  */
    /* JADX WARN: Code duplicated, block: B:115:0x0366  */
    /* JADX WARN: Code duplicated, block: B:118:0x0382 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x016d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x0190  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0209  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1285171749, startOffset = 9311, endOffset = 12095)
    @Composable
    private static final void SearchInputBar(String query, Function1<? super String, Unit> function1, Function0<Unit> function0, boolean showFilterButton, Modifier modifier, boolean hasActiveFilters, Function0<Unit> function2, Function1<? super Boolean, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifierFillMaxWidth$default;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        Object it$iv;
        Object obj2;
        Object it$iv2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-1285171749);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(showFilterButton) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(hasActiveFilters)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function2)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i8 = $dirty;
                            if ($composer2.changedInstance(function3)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 16) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 32) != 0) {
                                hasActiveFilters = false;
                            }
                            if ((i & 64) != 0) {
                                it$iv2 = $composer2.rememberedValue();
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv = SearchScreenKt::SearchInputBar$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv);
                                    obj3 = value$iv;
                                } else {
                                    obj3 = it$iv2;
                                }
                                function2 = (Function0) obj3;
                            }
                            if ((i & 128) != 0) {
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = (v0) -> {
                                        return SearchInputBar$lambda$1$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv2);
                                    obj2 = value$iv2;
                                } else {
                                    obj2 = it$iv;
                                }
                                function3 = (Function1) obj2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                            }
                            Shape extraLarge = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                            TextFieldColors textFieldColors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                            modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                            if (($dirty & 29360128) == 8388608) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = z2;
                            Object it$iv3 = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                                Function1<? super Boolean, Unit> function4 = function3;
                                Object value$iv3 = (v1) -> {
                                    return SearchInputBar$lambda$2$0(r0, v1);
                                };
                                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                                $composer2.updateRememberedValue(value$iv3);
                                obj = value$iv3;
                            } else {
                                obj = it$iv3;
                            }
                            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                            ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt = ComposableSingletons$SearchScreenKt.INSTANCE;
                            Function2<Composer, Integer, Unit> function5 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                            ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt2 = ComposableSingletons$SearchScreenKt.INSTANCE;
                            Function0<Unit> function6 = function2;
                            boolean z3 = hasActiveFilters;
                            OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged, false, false, (TextStyle) null, (Function2) null, function5, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                                return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge, textFieldColors, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier2 = modifier;
                            boolean z4 = hasActiveFilters;
                            Function0<Unit> function7 = function2;
                            Function1<? super Boolean, Unit> function8 = function3;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = User32.WS_CAPTION;
                    $dirty = i8 | i9;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 16) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 32) != 0) {
                            hasActiveFilters = false;
                        }
                        if ((i & 64) != 0) {
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = SearchScreenKt::SearchInputBar$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv4);
                                obj3 = value$iv4;
                            } else {
                                obj3 = it$iv2;
                            }
                            function2 = (Function0) obj3;
                        }
                        if ((i & 128) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv5 = (v0) -> {
                                    return SearchInputBar$lambda$1$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv5);
                                obj2 = value$iv5;
                            } else {
                                obj2 = it$iv;
                            }
                            function3 = (Function1) obj2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                        }
                        Shape extraLarge2 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                        TextFieldColors textFieldColors2 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                        modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        if (($dirty & 29360128) == 8388608) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv4 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Function1<? super Boolean, Unit> function9 = function3;
                            Object value$iv6 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv6);
                            obj = value$iv6;
                        } else {
                            Function1<? super Boolean, Unit> function10 = function3;
                            Object value$iv7 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv7);
                            obj = value$iv7;
                        }
                        Modifier modifierOnFocusChanged2 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt3 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function2<Composer, Integer, Unit> function11 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt4 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function0<Unit> function12 = function2;
                        boolean z5 = hasActiveFilters;
                        OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged2, false, false, (TextStyle) null, (Function2) null, function11, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                            return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                        }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge2, textFieldColors2, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier3 = modifier;
                        boolean z6 = hasActiveFilters;
                        Function0<Unit> function13 = function2;
                        Function1<? super Boolean, Unit> function14 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 1572864;
                $dirty = i6 | i7;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 16) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 32) != 0) {
                            hasActiveFilters = false;
                        }
                        if ((i & 64) != 0) {
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv8 = SearchScreenKt::SearchInputBar$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv8);
                                obj3 = value$iv8;
                            } else {
                                obj3 = it$iv2;
                            }
                            function2 = (Function0) obj3;
                        }
                        if ((i & 128) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv9 = (v0) -> {
                                    return SearchInputBar$lambda$1$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv9);
                                obj2 = value$iv9;
                            } else {
                                obj2 = it$iv;
                            }
                            function3 = (Function1) obj2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                        }
                        Shape extraLarge3 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                        TextFieldColors textFieldColors3 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                        modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        if (($dirty & 29360128) == 8388608) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv5 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Function1<? super Boolean, Unit> function15 = function3;
                            Object value$iv10 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv10);
                            obj = value$iv10;
                        } else {
                            Function1<? super Boolean, Unit> function16 = function3;
                            Object value$iv11 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv11);
                            obj = value$iv11;
                        }
                        Modifier modifierOnFocusChanged3 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt5 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function2<Composer, Integer, Unit> function17 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt6 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function0<Unit> function18 = function2;
                        boolean z7 = hasActiveFilters;
                        OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged3, false, false, (TextStyle) null, (Function2) null, function17, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                            return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                        }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge3, textFieldColors3, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier4 = modifier;
                        boolean z8 = hasActiveFilters;
                        Function0<Unit> function19 = function2;
                        Function1<? super Boolean, Unit> function110 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv12 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv12);
                            obj3 = value$iv12;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv13 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv13);
                            obj2 = value$iv13;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge4 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors4 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function111 = function3;
                        Object value$iv14 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv14);
                        obj = value$iv14;
                    } else {
                        Function1<? super Boolean, Unit> function112 = function3;
                        Object value$iv15 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv15);
                        obj = value$iv15;
                    }
                    Modifier modifierOnFocusChanged4 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt7 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function113 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt8 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function114 = function2;
                    boolean z9 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged4, false, false, (TextStyle) null, (Function2) null, function113, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge4, textFieldColors4, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    boolean z10 = hasActiveFilters;
                    Function0<Unit> function115 = function2;
                    Function1<? super Boolean, Unit> function116 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 16) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 32) != 0) {
                            hasActiveFilters = false;
                        }
                        if ((i & 64) != 0) {
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv16 = SearchScreenKt::SearchInputBar$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv16);
                                obj3 = value$iv16;
                            } else {
                                obj3 = it$iv2;
                            }
                            function2 = (Function0) obj3;
                        }
                        if ((i & 128) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv17 = (v0) -> {
                                    return SearchInputBar$lambda$1$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv17);
                                obj2 = value$iv17;
                            } else {
                                obj2 = it$iv;
                            }
                            function3 = (Function1) obj2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                        }
                        Shape extraLarge5 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                        TextFieldColors textFieldColors5 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                        modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        if (($dirty & 29360128) == 8388608) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Function1<? super Boolean, Unit> function117 = function3;
                            Object value$iv18 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv18);
                            obj = value$iv18;
                        } else {
                            Function1<? super Boolean, Unit> function118 = function3;
                            Object value$iv19 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv19);
                            obj = value$iv19;
                        }
                        Modifier modifierOnFocusChanged5 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt9 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function2<Composer, Integer, Unit> function119 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt10 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function0<Unit> function1110 = function2;
                        boolean z11 = hasActiveFilters;
                        OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged5, false, false, (TextStyle) null, (Function2) null, function119, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                            return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                        }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge5, textFieldColors5, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier6 = modifier;
                        boolean z12 = hasActiveFilters;
                        Function0<Unit> function1111 = function2;
                        Function1<? super Boolean, Unit> function1112 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv110 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv110);
                            obj3 = value$iv110;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv111);
                            obj2 = value$iv111;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge6 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors6 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv8 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function1113 = function3;
                        Object value$iv112 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv112);
                        obj = value$iv112;
                    } else {
                        Function1<? super Boolean, Unit> function1114 = function3;
                        Object value$iv113 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv113);
                        obj = value$iv113;
                    }
                    Modifier modifierOnFocusChanged6 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt11 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function1115 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt12 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function1116 = function2;
                    boolean z13 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged6, false, false, (TextStyle) null, (Function2) null, function1115, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge6, textFieldColors6, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier7 = modifier;
                    boolean z14 = hasActiveFilters;
                    Function0<Unit> function1117 = function2;
                    Function1<? super Boolean, Unit> function1118 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 1572864;
            $dirty = i6 | i7;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv114 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv114);
                            obj3 = value$iv114;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv115 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv115);
                            obj2 = value$iv115;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge7 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors7 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function1119 = function3;
                        Object value$iv116 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv116);
                        obj = value$iv116;
                    } else {
                        Function1<? super Boolean, Unit> function11110 = function3;
                        Object value$iv117 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv117);
                        obj = value$iv117;
                    }
                    Modifier modifierOnFocusChanged7 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt13 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function11111 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt14 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function11112 = function2;
                    boolean z15 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged7, false, false, (TextStyle) null, (Function2) null, function11111, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge7, textFieldColors7, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier8 = modifier;
                    boolean z16 = hasActiveFilters;
                    Function0<Unit> function11113 = function2;
                    Function1<? super Boolean, Unit> function11114 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    hasActiveFilters = false;
                }
                if ((i & 64) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv118 = SearchScreenKt::SearchInputBar$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv118);
                        obj3 = value$iv118;
                    } else {
                        obj3 = it$iv2;
                    }
                    function2 = (Function0) obj3;
                }
                if ((i & 128) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv119 = (v0) -> {
                            return SearchInputBar$lambda$1$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv119);
                        obj2 = value$iv119;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                }
                Shape extraLarge8 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                TextFieldColors textFieldColors8 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                if (($dirty & 29360128) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Function1<? super Boolean, Unit> function11115 = function3;
                    Object value$iv1110 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv1110);
                    obj = value$iv1110;
                } else {
                    Function1<? super Boolean, Unit> function11116 = function3;
                    Object value$iv1111 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv1111);
                    obj = value$iv1111;
                }
                Modifier modifierOnFocusChanged8 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt15 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function11117 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt16 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function0<Unit> function11118 = function2;
                boolean z17 = hasActiveFilters;
                OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged8, false, false, (TextStyle) null, (Function2) null, function11117, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                    return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge8, textFieldColors8, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                boolean z18 = hasActiveFilters;
                Function0<Unit> function11119 = function2;
                Function1<? super Boolean, Unit> function111110 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(hasActiveFilters)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 16) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 32) != 0) {
                            hasActiveFilters = false;
                        }
                        if ((i & 64) != 0) {
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv1112 = SearchScreenKt::SearchInputBar$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv1112);
                                obj3 = value$iv1112;
                            } else {
                                obj3 = it$iv2;
                            }
                            function2 = (Function0) obj3;
                        }
                        if ((i & 128) != 0) {
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv1113 = (v0) -> {
                                    return SearchInputBar$lambda$1$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv1113);
                                obj2 = value$iv1113;
                            } else {
                                obj2 = it$iv;
                            }
                            function3 = (Function1) obj2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                        }
                        Shape extraLarge9 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                        TextFieldColors textFieldColors9 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                        modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        if (($dirty & 29360128) == 8388608) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        Object it$iv11 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Function1<? super Boolean, Unit> function111111 = function3;
                            Object value$iv1114 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv1114);
                            obj = value$iv1114;
                        } else {
                            Function1<? super Boolean, Unit> function111112 = function3;
                            Object value$iv1115 = (v1) -> {
                                return SearchInputBar$lambda$2$0(r0, v1);
                            };
                            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                            $composer2.updateRememberedValue(value$iv1115);
                            obj = value$iv1115;
                        }
                        Modifier modifierOnFocusChanged9 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt17 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function2<Composer, Integer, Unit> function111113 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                        ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt18 = ComposableSingletons$SearchScreenKt.INSTANCE;
                        Function0<Unit> function111114 = function2;
                        boolean z19 = hasActiveFilters;
                        OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged9, false, false, (TextStyle) null, (Function2) null, function111113, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                            return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                        }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge9, textFieldColors9, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier10 = modifier;
                        boolean z110 = hasActiveFilters;
                        Function0<Unit> function111115 = function2;
                        Function1<? super Boolean, Unit> function111116 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = User32.WS_CAPTION;
                $dirty = i8 | i9;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv1116 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1116);
                            obj3 = value$iv1116;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1117 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1117);
                            obj2 = value$iv1117;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge10 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors10 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv12 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function111117 = function3;
                        Object value$iv1118 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv1118);
                        obj = value$iv1118;
                    } else {
                        Function1<? super Boolean, Unit> function111118 = function3;
                        Object value$iv1119 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv1119);
                        obj = value$iv1119;
                    }
                    Modifier modifierOnFocusChanged10 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt19 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function111119 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt110 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function1111110 = function2;
                    boolean z111 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged10, false, false, (TextStyle) null, (Function2) null, function111119, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge10, textFieldColors10, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11 = modifier;
                    boolean z112 = hasActiveFilters;
                    Function0<Unit> function1111111 = function2;
                    Function1<? super Boolean, Unit> function1111112 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 1572864;
            $dirty = i6 | i7;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv11110 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11110);
                            obj3 = value$iv11110;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11111 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111);
                            obj2 = value$iv11111;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge11 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors11 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function1111113 = function3;
                        Object value$iv11112 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv11112);
                        obj = value$iv11112;
                    } else {
                        Function1<? super Boolean, Unit> function1111114 = function3;
                        Object value$iv11113 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv11113);
                        obj = value$iv11113;
                    }
                    Modifier modifierOnFocusChanged11 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt111 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function1111115 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt112 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function1111116 = function2;
                    boolean z113 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged11, false, false, (TextStyle) null, (Function2) null, function1111115, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge11, textFieldColors11, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier12 = modifier;
                    boolean z114 = hasActiveFilters;
                    Function0<Unit> function1111117 = function2;
                    Function1<? super Boolean, Unit> function1111118 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    hasActiveFilters = false;
                }
                if ((i & 64) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11114 = SearchScreenKt::SearchInputBar$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11114);
                        obj3 = value$iv11114;
                    } else {
                        obj3 = it$iv2;
                    }
                    function2 = (Function0) obj3;
                }
                if ((i & 128) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11115 = (v0) -> {
                            return SearchInputBar$lambda$1$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv11115);
                        obj2 = value$iv11115;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                }
                Shape extraLarge12 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                TextFieldColors textFieldColors12 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                if (($dirty & 29360128) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv14 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Function1<? super Boolean, Unit> function1111119 = function3;
                    Object value$iv11116 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv11116);
                    obj = value$iv11116;
                } else {
                    Function1<? super Boolean, Unit> function11111110 = function3;
                    Object value$iv11117 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv11117);
                    obj = value$iv11117;
                }
                Modifier modifierOnFocusChanged12 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt113 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function11111111 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt114 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function0<Unit> function11111112 = function2;
                boolean z115 = hasActiveFilters;
                OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged12, false, false, (TextStyle) null, (Function2) null, function11111111, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                    return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge12, textFieldColors12, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier13 = modifier;
                boolean z116 = hasActiveFilters;
                Function0<Unit> function11111113 = function2;
                Function1<? super Boolean, Unit> function11111114 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        hasActiveFilters = false;
                    }
                    if ((i & 64) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv11118 = SearchScreenKt::SearchInputBar$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11118);
                            obj3 = value$iv11118;
                        } else {
                            obj3 = it$iv2;
                        }
                        function2 = (Function0) obj3;
                    }
                    if ((i & 128) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11119 = (v0) -> {
                                return SearchInputBar$lambda$1$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11119);
                            obj2 = value$iv11119;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                    }
                    Shape extraLarge13 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                    TextFieldColors textFieldColors13 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                    modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    if (($dirty & 29360128) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv15 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Function1<? super Boolean, Unit> function11111115 = function3;
                        Object value$iv111110 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv111110);
                        obj = value$iv111110;
                    } else {
                        Function1<? super Boolean, Unit> function11111116 = function3;
                        Object value$iv111111 = (v1) -> {
                            return SearchInputBar$lambda$2$0(r0, v1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        $composer2.updateRememberedValue(value$iv111111);
                        obj = value$iv111111;
                    }
                    Modifier modifierOnFocusChanged13 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt115 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function11111117 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                    ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt116 = ComposableSingletons$SearchScreenKt.INSTANCE;
                    Function0<Unit> function11111118 = function2;
                    boolean z117 = hasActiveFilters;
                    OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged13, false, false, (TextStyle) null, (Function2) null, function11111117, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                        return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                    }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge13, textFieldColors13, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier14 = modifier;
                    boolean z118 = hasActiveFilters;
                    Function0<Unit> function11111119 = function2;
                    Function1<? super Boolean, Unit> function111111110 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = User32.WS_CAPTION;
            $dirty = i8 | i9;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    hasActiveFilters = false;
                }
                if ((i & 64) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv111112 = SearchScreenKt::SearchInputBar$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111112);
                        obj3 = value$iv111112;
                    } else {
                        obj3 = it$iv2;
                    }
                    function2 = (Function0) obj3;
                }
                if ((i & 128) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111113 = (v0) -> {
                            return SearchInputBar$lambda$1$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111113);
                        obj2 = value$iv111113;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                }
                Shape extraLarge14 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                TextFieldColors textFieldColors14 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                if (($dirty & 29360128) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Function1<? super Boolean, Unit> function111111111 = function3;
                    Object value$iv111114 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv111114);
                    obj = value$iv111114;
                } else {
                    Function1<? super Boolean, Unit> function111111112 = function3;
                    Object value$iv111115 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv111115);
                    obj = value$iv111115;
                }
                Modifier modifierOnFocusChanged14 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt117 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function111111113 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt118 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function0<Unit> function111111114 = function2;
                boolean z119 = hasActiveFilters;
                OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged14, false, false, (TextStyle) null, (Function2) null, function111111113, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                    return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge14, textFieldColors14, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier15 = modifier;
                boolean z1110 = hasActiveFilters;
                Function0<Unit> function111111115 = function2;
                Function1<? super Boolean, Unit> function111111116 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i6 = $dirty;
        i7 = 1572864;
        $dirty = i6 | i7;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i8 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    hasActiveFilters = false;
                }
                if ((i & 64) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv111116 = SearchScreenKt::SearchInputBar$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111116);
                        obj3 = value$iv111116;
                    } else {
                        obj3 = it$iv2;
                    }
                    function2 = (Function0) obj3;
                }
                if ((i & 128) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111117 = (v0) -> {
                            return SearchInputBar$lambda$1$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111117);
                        obj2 = value$iv111117;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
                }
                Shape extraLarge15 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
                TextFieldColors textFieldColors15 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                if (($dirty & 29360128) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Function1<? super Boolean, Unit> function111111117 = function3;
                    Object value$iv111118 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv111118);
                    obj = value$iv111118;
                } else {
                    Function1<? super Boolean, Unit> function111111118 = function3;
                    Object value$iv111119 = (v1) -> {
                        return SearchInputBar$lambda$2$0(r0, v1);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv111119);
                    obj = value$iv111119;
                }
                Modifier modifierOnFocusChanged15 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt119 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function111111119 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
                ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt1110 = ComposableSingletons$SearchScreenKt.INSTANCE;
                Function0<Unit> function1111111110 = function2;
                boolean z1111 = hasActiveFilters;
                OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged15, false, false, (TextStyle) null, (Function2) null, function111111119, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                    return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
                }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge15, textFieldColors15, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier16 = modifier;
                boolean z1112 = hasActiveFilters;
                Function0<Unit> function1111111111 = function2;
                Function1<? super Boolean, Unit> function1111111112 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i8 = $dirty;
        i9 = User32.WS_CAPTION;
        $dirty = i8 | i9;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 32) != 0) {
                hasActiveFilters = false;
            }
            if ((i & 64) != 0) {
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1111110 = SearchScreenKt::SearchInputBar$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv1111110);
                    obj3 = value$iv1111110;
                } else {
                    obj3 = it$iv2;
                }
                function2 = (Function0) obj3;
            }
            if ((i & 128) != 0) {
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111111 = (v0) -> {
                        return SearchInputBar$lambda$1$0(v0);
                    };
                    $composer2.updateRememberedValue(value$iv1111111);
                    obj2 = value$iv1111111;
                } else {
                    obj2 = it$iv;
                }
                function3 = (Function1) obj2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1285171749, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
            }
            Shape extraLarge16 = MaterialTheme.INSTANCE.getShapes($composer2, 6).getExtraLarge();
            TextFieldColors textFieldColors16 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 0, 0, 0, 3072, 2147477455, 4095);
            modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            if (($dirty & 29360128) == 8388608) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2;
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv) {
                Function1<? super Boolean, Unit> function1111111113 = function3;
                Object value$iv1111112 = (v1) -> {
                    return SearchInputBar$lambda$2$0(r0, v1);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                $composer2.updateRememberedValue(value$iv1111112);
                obj = value$iv1111112;
            } else {
                Function1<? super Boolean, Unit> function1111111114 = function3;
                Object value$iv1111113 = (v1) -> {
                    return SearchInputBar$lambda$2$0(r0, v1);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                $composer2.updateRememberedValue(value$iv1111113);
                obj = value$iv1111113;
            }
            Modifier modifierOnFocusChanged16 = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) obj);
            ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt1111 = ComposableSingletons$SearchScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function1111111115 = ComposableSingletons$SearchScreenKt.f102lambda$753292012;
            ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt1112 = ComposableSingletons$SearchScreenKt.INSTANCE;
            Function0<Unit> function1111111116 = function2;
            boolean z1113 = hasActiveFilters;
            OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierOnFocusChanged16, false, false, (TextStyle) null, (Function2) null, function1111111115, ComposableSingletons$SearchScreenKt.lambda$1270207539, ComposableLambdaKt.rememberComposableLambda(-1001260206, true, (v5, v6) -> {
                return SearchInputBar$lambda$3(r11, r12, r13, r14, r15, v5, v6);
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, extraLarge16, textFieldColors16, $composer2, 918552576 | (14 & $dirty) | (112 & $dirty), User32.WS_CAPTION, 0, 1965176);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier17 = modifier;
            boolean z1114 = hasActiveFilters;
            Function0<Unit> function1111111117 = function2;
            Function1<? super Boolean, Unit> function1111111118 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return SearchInputBar$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1001260206, startOffset = 10154, endOffset = 11515)
    @Composable
    private static final Unit SearchInputBar$lambda$3(String $query, boolean $showFilterButton, Function0 $onFilterClick, Function0 $onClearQuery, boolean $hasActiveFilters, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1001260206, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous> (SearchScreen.kt:269)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            AnimatedVisibilityKt.AnimatedVisibility(RowScopeInstance.INSTANCE, $query.length() > 0, (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-246121834, true, (v1, v2, v3) -> {
                return SearchInputBar$lambda$3$0$0(r8, v1, v2, v3);
            }, $composer, 54), $composer, 1600518, 18);
            if (!$showFilterButton) {
                $composer.startReplaceGroup(1194277364);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1193717101);
                IconButtonKt.IconButton($onFilterClick, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1908901653, true, (v1, v2) -> {
                    return SearchInputBar$lambda$3$0$1(r8, v1, v2);
                }, $composer, 54), $composer, 1572864, 62);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -246121834, startOffset = 10444, endOffset = 10819)
    @Composable
    private static final Unit SearchInputBar$lambda$3$0$0(Function0 $onClearQuery, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246121834, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:276)");
            }
            ComposableSingletons$SearchScreenKt composableSingletons$SearchScreenKt = ComposableSingletons$SearchScreenKt.INSTANCE;
            IconButtonKt.IconButton($onClearQuery, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$SearchScreenKt.f103lambda$2117570248, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1908901653, startOffset = 10966, endOffset = 11473)
    @Composable
    private static final Unit SearchInputBar$lambda$3$0$1(boolean $hasActiveFilters, Composer $composer, int $changed) {
        long j;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1908901653, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:288)");
            }
            ImageVector filterList = FilterListKt.getFilterList(Icons.INSTANCE.getDefault());
            String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_filters(Res.string.INSTANCE), $composer, 0);
            if ($hasActiveFilters) {
                $composer.startReplaceGroup(-1572571796);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(-1572469341);
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU();
                $composer.endReplaceGroup();
                j = j3;
            }
            IconKt.Icon-ww6aTOc(filterList, strStringResource, (Modifier) null, j, $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchInputBar$lambda$2$0(Function1 $onFocusChanged, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onFocusChanged.invoke(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x046d  */
    /* JADX WARN: Code duplicated, block: B:106:0x047f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0497 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:58:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x0213  */
    /* JADX WARN: Code duplicated, block: B:72:0x022f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0233  */
    /* JADX WARN: Code duplicated, block: B:76:0x0248  */
    /* JADX WARN: Code duplicated, block: B:77:0x0261  */
    /* JADX WARN: Code duplicated, block: B:79:0x0298  */
    /* JADX WARN: Code duplicated, block: B:81:0x030f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0323  */
    /* JADX WARN: Code duplicated, block: B:85:0x032f  */
    /* JADX WARN: Code duplicated, block: B:88:0x039d  */
    /* JADX WARN: Code duplicated, block: B:89:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:92:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x0407  */
    /* JADX WARN: Code duplicated, block: B:95:0x040b  */
    /* JADX WARN: Code duplicated, block: B:97:0x040f  */
    /* JADX WARN: Code duplicated, block: B:98:0x043f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1551486262, startOffset = 12257, endOffset = 14351)
    @Composable
    private static final void SearchContent(SearchUiState state, boolean hasActiveSearch, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Function1<? super Integer, Unit> function2, boolean requestKeyboardFocus, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        ColumnScope $this$SearchContent_u24lambda_u240_u240;
        boolean z2;
        boolean z3;
        Composer $composer2 = $composer.startRestartGroup(1551486262);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hasActiveSearch) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(requestKeyboardFocus) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    requestKeyboardFocus = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1551486262, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchContent (SearchScreen.kt:328)");
                }
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getTopCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                if (state.getLoading()) {
                    if (hasActiveSearch) {
                        $composer2.startReplaceGroup(755599487);
                        Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv2);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        $this$SearchContent_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
                        if (state.getSearchHistory().isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            if (state.getPopular().isEmpty()) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                $composer2.startReplaceGroup(1794784041);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1794469794);
                                PopularAnimeSection(state.getPopular(), function1, requestKeyboardFocus, $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 9)));
                                $composer2.endReplaceGroup();
                            }
                        } else {
                            $composer2.startReplaceGroup(1793967408);
                            SearchHistoryGridKt.SearchHistoryGrid(state.getSearchHistory(), function1, function0, function2, requestKeyboardFocus, ColumnScope.weight$default($this$SearchContent_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 3)) | (7168 & ($dirty >> 3)) | (57344 & ($dirty >> 3)), 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(755095892);
                        if (state.getResults().isEmpty()) {
                            $composer2.startReplaceGroup(755240569);
                            AnimeResultsGrid(state.getResults(), function1, requestKeyboardFocus, $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 9)));
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(755132720);
                            EmptySearchMessage($composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endReplaceGroup();
                    }
                } else {
                    $composer2.startReplaceGroup(754943837);
                    UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z4 = requestKeyboardFocus;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SearchContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                requestKeyboardFocus = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551486262, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchContent (SearchScreen.kt:328)");
            }
            Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            if (state.getLoading()) {
                if (hasActiveSearch) {
                    $composer2.startReplaceGroup(755599487);
                    Modifier modifier$iv4 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    $this$SearchContent_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
                    if (state.getSearchHistory().isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (state.getPopular().isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            $composer2.startReplaceGroup(1794784041);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1794469794);
                            PopularAnimeSection(state.getPopular(), function1, requestKeyboardFocus, $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 9)));
                            $composer2.endReplaceGroup();
                        }
                    } else {
                        $composer2.startReplaceGroup(1793967408);
                        SearchHistoryGridKt.SearchHistoryGrid(state.getSearchHistory(), function1, function0, function2, requestKeyboardFocus, ColumnScope.weight$default($this$SearchContent_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 3)) | (7168 & ($dirty >> 3)) | (57344 & ($dirty >> 3)), 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(755095892);
                    if (state.getResults().isEmpty()) {
                        $composer2.startReplaceGroup(755240569);
                        AnimeResultsGrid(state.getResults(), function1, requestKeyboardFocus, $composer2, (112 & ($dirty >> 3)) | (896 & ($dirty >> 9)));
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(755132720);
                        EmptySearchMessage($composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer2.startReplaceGroup(754943837);
                UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z5 = requestKeyboardFocus;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return SearchContent$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -326039317, startOffset = 14416, endOffset = 15529)
    @Composable
    private static final void AnimeResultsGrid(List<Anime> list, Function1<? super Anime, Unit> function1, boolean requestKeyboardFocus, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-326039317);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(requestKeyboardFocus) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-326039317, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.AnimeResultsGrid (SearchScreen.kt:388)");
            }
            float gridMin = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
            float gridSpacing = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
            float gridPadding = Dimens.INSTANCE.m1849gridContentPaddingchRvn1I($composer2, 6);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState, list.size(), requestKeyboardFocus);
            GridCells adaptive = new GridCells.Adaptive(gridMin, (DefaultConstructorMarker) null);
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(gridPadding, Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            GridCells gridCells = adaptive;
            Modifier modifier = modifierDesktopKeyboardScroll;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean z = false;
            Arrangement.Vertical vertical2 = vertical;
            Arrangement.Horizontal horizontal2 = horizontal;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return AnimeResultsGrid$lambda$0$0(r0, r1, v2);
                };
                gridCells = gridCells;
                modifier = modifier;
                lazyGridState = lazyGridState;
                paddingValues2 = paddingValues2;
                z = false;
                vertical2 = vertical2;
                horizontal2 = horizontal2;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifier, lazyGridState, paddingValues2, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805306368, 0, 1424);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AnimeResultsGrid$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit AnimeResultsGrid$lambda$0$0(final List $animes, final Function1 $onAnimeClick, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function2 key$iv = (v0, v1) -> {
            return AnimeResultsGrid$lambda$0$0$0(v0, v1);
        };
        $this$LazyVerticalGrid.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$AnimeResultsGrid$lambda$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $animes.get(iIntValue));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$AnimeResultsGrid$lambda$0$0$$inlined$itemsIndexed$default$3
            private Object invoke(int index) {
                $animes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $animes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$AnimeResultsGrid$lambda$0$0$$inlined$itemsIndexed$default$4
            @FunctionKeyMeta(key = -1942245546, startOffset = 33345, endOffset = 33387)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1942245546, $dirty, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                }
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(-2066535270);
                AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, $composer, Anime.$stable | (14 & (((14 & $dirty) | (112 & $dirty)) >> 6)), 28);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1942245546, i, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    Object obj = $animes.get(iIntValue);
                    composer.startReplaceGroup(-2066535270);
                    AnimeCardKt.AnimeCard((Anime) obj, $onAnimeClick, null, 0.0f, null, composer, Anime.$stable | (14 & (((14 & i) | (112 & i)) >> 6)), 28);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object AnimeResultsGrid$lambda$0$0$0(int i, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return "search_" + anime.getId();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1473647697, startOffset = 15602, endOffset = 17143)
    @Composable
    private static final void PopularAnimeSection(List<Anime> list, Function1<? super Anime, Unit> function1, boolean requestKeyboardFocus, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(1473647697);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(requestKeyboardFocus) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1473647697, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.PopularAnimeSection (SearchScreen.kt:427)");
            }
            float gridMin = Dimens.INSTANCE.m1847gridMinSizechRvn1I($composer2, 6);
            float gridSpacing = Dimens.INSTANCE.m1848gridItemSpacingchRvn1I($composer2, 6);
            float gridPadding = Dimens.INSTANCE.m1849gridContentPaddingchRvn1I($composer2, 6);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getSearch_popular_title(Res.string.INSTANCE), $composer2, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, gridPadding, Dp.constructor-impl(8.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 0, 0, 131064);
            Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState, list.size(), requestKeyboardFocus);
            GridCells adaptive = new GridCells.Adaptive(gridMin, (DefaultConstructorMarker) null);
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(gridPadding, 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            GridCells gridCells = adaptive;
            Modifier modifier = modifierDesktopKeyboardScroll;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean z = false;
            Arrangement.Vertical vertical2 = vertical;
            Arrangement.Horizontal horizontal2 = horizontal;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return PopularAnimeSection$lambda$0$0$0(r0, r1, v2);
                };
                gridCells = gridCells;
                modifier = modifier;
                lazyGridState = lazyGridState;
                paddingValues2 = paddingValues2;
                z = false;
                vertical2 = vertical2;
                horizontal2 = horizontal2;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifier, lazyGridState, paddingValues2, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 805306368, 0, 1424);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return PopularAnimeSection$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit PopularAnimeSection$lambda$0$0$0(final List $animes, final Function1 $onAnimeClick, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function2 key$iv = (v0, v1) -> {
            return PopularAnimeSection$lambda$0$0$0$0(v0, v1);
        };
        $this$LazyVerticalGrid.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$PopularAnimeSection$lambda$0$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $animes.get(iIntValue));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$PopularAnimeSection$lambda$0$0$0$$inlined$itemsIndexed$default$3
            private Object invoke(int index) {
                $animes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $animes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.SearchScreenKt$PopularAnimeSection$lambda$0$0$0$$inlined$itemsIndexed$default$4
            @FunctionKeyMeta(key = -1942245546, startOffset = 33345, endOffset = 33387)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1942245546, $dirty, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                }
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(-588205104);
                AnimeCardKt.AnimeCard(anime, $onAnimeClick, null, 0.0f, null, $composer, Anime.$stable | (14 & (((14 & $dirty) | (112 & $dirty)) >> 6)), 28);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1942245546, i, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    Object obj = $animes.get(iIntValue);
                    composer.startReplaceGroup(-588205104);
                    AnimeCardKt.AnimeCard((Anime) obj, $onAnimeClick, null, 0.0f, null, composer, Anime.$stable | (14 & (((14 & i) | (112 & i)) >> 6)), 28);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object PopularAnimeSection$lambda$0$0$0$0(int i, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return "popular_" + anime.getId();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1529958244, startOffset = 17203, endOffset = 17249)
    @Composable
    private static final void EmptySearchMessage(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1529958244);
        if ($composer2.shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1529958244, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.EmptySearchMessage (SearchScreen.kt:471)");
            }
            UiStateContentKt.EmptyStateContent(null, null, null, null, $composer2, 0, 15);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return EmptySearchMessage$lambda$0(r1, v1, v2);
            });
        }
    }

    private static final Unit DesktopSearchLayout$lambda$6$0$0$0(MutableState $showFilters$delegate) {
        $showFilters$delegate.setValue(Boolean.valueOf(!DesktopSearchLayout$lambda$1($showFilters$delegate)));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchLayout$lambda$6$0$1$0(MutableState $searchFieldFocused$delegate, boolean it) {
        $searchFieldFocused$delegate.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchLayout$lambda$7(SearchUiState $state, Function1 $onQueryChange, Function0 $onClearQuery, Function1 $onFiltersChange, Function0 $onClearFilters, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, int $$changed, Composer $composer, int $force) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($state, "state");
        Intrinsics.checkNotNullParameter($onQueryChange, "onQueryChange");
        Intrinsics.checkNotNullParameter($onClearQuery, "onClearQuery");
        Intrinsics.checkNotNullParameter($onFiltersChange, "onFiltersChange");
        Intrinsics.checkNotNullParameter($onClearFilters, "onClearFilters");
        Intrinsics.checkNotNullParameter($onAnimeClick, "onAnimeClick");
        Intrinsics.checkNotNullParameter($onClearHistory, "onClearHistory");
        Intrinsics.checkNotNullParameter($onRemoveFromHistory, "onRemoveFromHistory");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-600127009);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($state) : composerStartRestartGroup.changedInstance($state) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changedInstance($onQueryChange) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearQuery) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i |= composerStartRestartGroup.changedInstance($onFiltersChange) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearFilters) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i |= composerStartRestartGroup.changedInstance($onAnimeClick) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearHistory) ? 1048576 : 524288;
        }
        if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
            i |= composerStartRestartGroup.changedInstance($onRemoveFromHistory) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((i & 4793491) != 4793490, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-600127009, i, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout (SearchScreen.kt:97)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                obj = mutableStateMutableStateOf$default;
            } else {
                obj = objRememberedValue;
            }
            MutableState mutableState = (MutableState) obj;
            String query = $state.getActiveFilters().getQuery();
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj2 = mutableStateMutableStateOf$default2;
            } else {
                obj2 = objRememberedValue2;
            }
            State state = (MutableState) obj2;
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_skikoKt.statusBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            boolean hasActiveFilters = $state.getActiveFilters().getHasActiveFilters();
            String str = query;
            Function1 function1 = $onQueryChange;
            Function0 function0 = $onClearQuery;
            boolean z = true;
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
            boolean z2 = hasActiveFilters;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Function0 function2 = () -> {
                    return DesktopSearchLayout$lambda$6$0$0$0(r0);
                };
                str = str;
                function1 = function1;
                function0 = function0;
                z = true;
                modifier = modifier;
                z2 = z2;
                composerStartRestartGroup.updateRememberedValue(function2);
                obj3 = function2;
            } else {
                obj3 = objRememberedValue3;
            }
            Function0 function3 = (Function0) obj3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                String str2 = str;
                Function1 function4 = (v1) -> {
                    return DesktopSearchLayout$lambda$6$0$1$0(r0, v1);
                };
                str = str2;
                function1 = function1;
                function0 = function0;
                z = true;
                modifier = modifier;
                z2 = z2;
                function3 = function3;
                composerStartRestartGroup.updateRememberedValue(function4);
                obj4 = function4;
            } else {
                obj4 = objRememberedValue4;
            }
            SearchInputBar(str, function1, function0, z, modifier, z2, function3, (Function1) obj4, composerStartRestartGroup, 14183424 | (112 & i) | (896 & i), 0);
            SearchFilterPanelKt.ActiveFiltersBar($state.getActiveFilters(), $onFiltersChange, $onClearFilters, null, composerStartRestartGroup, FilterOptions.$stable | (112 & (i >> 6)) | (896 & (i >> 6)), 8);
            SearchContent($state, (!StringsKt.isBlank(query)) || $state.getHasActiveFilters(), $onAnimeClick, $onClearHistory, $onRemoveFromHistory, !((Boolean) state.getValue()).booleanValue(), composerStartRestartGroup, SearchUiState.$stable | (14 & i) | (896 & (i >> 9)) | (7168 & (i >> 9)) | (57344 & (i >> 9)), 0);
            composerStartRestartGroup.endNode();
            AnimatedVisibilityKt.AnimatedVisibility(rowScope, DesktopSearchLayout$lambda$1(mutableState), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1601283549, true, (v3, v4, v5) -> {
                return DesktopSearchLayout$lambda$6$1(r8, r9, r10, v3, v4, v5);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopSearchLayout$lambda$7(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$9(SearchUiState $state, String $initialQuery, Function1 $onQueryChange, Function0 $onClearQuery, Function1 $onFiltersChange, Function0 $onClearFilters, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, int $$changed, Composer $composer, int $force) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($state, "state");
        Intrinsics.checkNotNullParameter($initialQuery, "initialQuery");
        Intrinsics.checkNotNullParameter($onQueryChange, "onQueryChange");
        Intrinsics.checkNotNullParameter($onClearQuery, "onClearQuery");
        Intrinsics.checkNotNullParameter($onFiltersChange, "onFiltersChange");
        Intrinsics.checkNotNullParameter($onClearFilters, "onClearFilters");
        Intrinsics.checkNotNullParameter($onAnimeClick, "onAnimeClick");
        Intrinsics.checkNotNullParameter($onClearHistory, "onClearHistory");
        Intrinsics.checkNotNullParameter($onRemoveFromHistory, "onRemoveFromHistory");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1556045758);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($state) : composerStartRestartGroup.changedInstance($state) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changed($initialQuery) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i |= composerStartRestartGroup.changedInstance($onQueryChange) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearQuery) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i |= composerStartRestartGroup.changedInstance($onFiltersChange) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearFilters) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i |= composerStartRestartGroup.changedInstance($onAnimeClick) ? 1048576 : 524288;
        }
        if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
            i |= composerStartRestartGroup.changedInstance($onClearHistory) ? 8388608 : 4194304;
        }
        if ((iUpdateChangedFlags & 100663296) == 0) {
            i |= composerStartRestartGroup.changedInstance($onRemoveFromHistory) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((i & 38347923) != 38347922, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1556045758, i, -1, "com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout (SearchScreen.kt:177)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                obj = mutableStateMutableStateOf$default;
            } else {
                obj = objRememberedValue;
            }
            State state = (MutableState) obj;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default($initialQuery, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj2 = mutableStateMutableStateOf$default2;
            } else {
                obj2 = objRememberedValue2;
            }
            MutableState mutableState = (MutableState) obj2;
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_skikoKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            String strMobileSearchLayout$lambda$4 = MobileSearchLayout$lambda$4(mutableState);
            boolean hasActiveFilters = $state.getActiveFilters().getHasActiveFilters();
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(12.0f));
            String str = strMobileSearchLayout$lambda$4;
            boolean z = (i & 896) == 256;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Function1 function1 = (v2) -> {
                    return MobileSearchLayout$lambda$6$0$0(r0, r1, v2);
                };
                str = str;
                composerStartRestartGroup.updateRememberedValue(function1);
                obj3 = function1;
            } else {
                obj3 = objRememberedValue3;
            }
            Function1 function2 = (Function1) obj3;
            boolean z2 = (i & 7168) == 2048;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                String str2 = str;
                Function0 function0 = () -> {
                    return MobileSearchLayout$lambda$6$1$0(r0, r1);
                };
                str = str2;
                function2 = function2;
                composerStartRestartGroup.updateRememberedValue(function0);
                obj4 = function0;
            } else {
                obj4 = objRememberedValue4;
            }
            Function0 function3 = (Function0) obj4;
            boolean z3 = true;
            Modifier modifier2 = modifier;
            boolean z4 = hasActiveFilters;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                String str3 = str;
                Function0 function4 = () -> {
                    return MobileSearchLayout$lambda$6$2$0(r0);
                };
                str = str3;
                function2 = function2;
                function3 = function3;
                z3 = true;
                modifier2 = modifier2;
                z4 = z4;
                composerStartRestartGroup.updateRememberedValue(function4);
                obj5 = function4;
            } else {
                obj5 = objRememberedValue5;
            }
            SearchInputBar(str, function2, function3, z3, modifier2, z4, (Function0) obj5, null, composerStartRestartGroup, 1600512, 128);
            SearchFilterPanelKt.ActiveFiltersBar($state.getActiveFilters(), $onFiltersChange, $onClearFilters, null, composerStartRestartGroup, FilterOptions.$stable | (112 & (i >> 9)) | (896 & (i >> 9)), 8);
            SearchContent($state, (!StringsKt.isBlank(MobileSearchLayout$lambda$4(mutableState))) || $state.getHasActiveFilters(), $onAnimeClick, $onClearHistory, $onRemoveFromHistory, false, composerStartRestartGroup, SearchUiState.$stable | (14 & i) | (896 & (i >> 12)) | (7168 & (i >> 12)) | (57344 & (i >> 12)), 32);
            composerStartRestartGroup.endNode();
            if (((Boolean) state.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(578911404);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Function0 function5 = () -> {
                        return MobileSearchLayout$lambda$7$0(r0);
                    };
                    composerStartRestartGroup.updateRememberedValue(function5);
                    obj6 = function5;
                } else {
                    obj6 = objRememberedValue6;
                }
                ModalBottomSheetKt.ModalBottomSheet-YbuCTN8((Function0) obj6, (Modifier) null, SheetDefaultsKt.rememberBottomSheetState(SheetValue.Hidden, CollectionsKt.toSet(SheetValue.getEntries()), (Function1) null, composerStartRestartGroup, 6, 4), 0.0f, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU(), 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-1002238747, true, (v3, v4, v5) -> {
                    return MobileSearchLayout$lambda$8(r15, r16, r17, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8122);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(579426500);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return MobileSearchLayout$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
        return Unit.INSTANCE;
    }
}
