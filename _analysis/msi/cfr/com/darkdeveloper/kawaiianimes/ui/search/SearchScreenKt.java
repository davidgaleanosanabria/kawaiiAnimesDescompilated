/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Adaptive
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.foundation.shape.CornerBasedShape
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.FilterListKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ModalBottomSheetKt
 *  androidx.compose.material3.OutlinedTextFieldDefaults
 *  androidx.compose.material3.OutlinedTextFieldKt
 *  androidx.compose.material3.SheetDefaultsKt
 *  androidx.compose.material3.SheetState
 *  androidx.compose.material3.SheetValue
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextFieldColors
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FilterListKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SheetDefaultsKt;
import androidx.compose.material3.SheetState;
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
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchUiState;
import com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt;
import com.darkdeveloper.kawaiianimes.ui.search.components.SearchHistoryGridKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0007\u001a\u00a1\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0011\u001a\u00a9\u0001\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0018\u001a\u008b\u0001\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\"\u001ao\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001c2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010&\u001aI\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010*\u001aI\u0010+\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010%\u001a\u00020\u001cH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010*\u001a\u001f\u0010,\u001a\u00020\u0001H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010-\u00a8\u0006.\u00b2\u0006\n\u0010/\u001a\u00020\u001cX\u008a\u008e\u0002\u00b2\u0006\n\u00100\u001a\u00020\u001cX\u008a\u008e\u0002\u00b2\u0006\n\u0010/\u001a\u00020\u001cX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001a\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2={"DesktopSearchLayout", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "onQueryChange", "Lkotlin/Function1;", "", "onClearQuery", "Lkotlin/Function0;", "onFiltersChange", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "onClearFilters", "onAnimeClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClearHistory", "onRemoveFromHistory", "", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "MobileSearchLayout", "initialQuery", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SearchInputBar", "query", "showFilterButton", "", "modifier", "Landroidx/compose/ui/Modifier;", "hasActiveFilters", "onFilterClick", "onFocusChanged", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "SearchContent", "hasActiveSearch", "requestKeyboardFocus", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "AnimeResultsGrid", "animes", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;I)V", "PopularAnimeSection", "EmptySearchMessage", "(Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "showFilters", "searchFieldFocused"})
@SourceDebugExtension(value={"SMAP\nSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,473:1\n1047#2,6:474\n1047#2,6:480\n1047#2,6:551\n1047#2,6:557\n1047#2,6:571\n1047#2,6:577\n1047#2,6:616\n1047#2,6:622\n1047#2,6:628\n1047#2,6:638\n1047#2,6:644\n1047#2,6:650\n1047#2,6:656\n1047#2,6:734\n1047#2,6:773\n99#3:486\n96#3,9:487\n106#3:570\n99#3:797\n95#3,10:798\n106#3:833\n81#4,6:496\n88#4,6:511\n81#4,6:528\n88#4,6:543\n96#4:565\n96#4:569\n81#4,6:593\n88#4,6:608\n96#4:636\n81#4,6:671\n88#4,6:686\n81#4,6:703\n88#4,6:718\n96#4:727\n96#4:731\n81#4,6:750\n88#4,6:765\n96#4:781\n81#4,6:808\n88#4,6:823\n96#4:832\n402#5,9:502\n411#5:517\n402#5,9:534\n411#5:549\n412#5,2:563\n412#5,2:567\n402#5,9:599\n411#5:614\n412#5,2:634\n402#5,9:677\n411#5:692\n402#5,9:709\n411#5,3:724\n412#5,2:729\n402#5,9:756\n411#5:771\n412#5,2:779\n402#5,9:814\n411#5,3:829\n87#6:518\n84#6,9:519\n94#6:566\n87#6:583\n84#6,9:584\n94#6:637\n87#6:693\n84#6,9:694\n94#6:728\n87#6:740\n84#6,9:741\n94#6:782\n142#7:550\n142#7:615\n142#7:733\n142#7:772\n142#7:795\n142#7:796\n70#8:662\n68#8,8:663\n77#8:732\n85#9:783\n117#9,2:784\n85#9:786\n117#9,2:787\n85#9:789\n117#9,2:790\n85#9:792\n117#9,2:793\n706#10,18:834\n706#10,18:852\n*S KotlinDebug\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchScreenKt\n*L\n99#1:474,6\n101#1:480,6\n122#1:551,6\n123#1:557,6\n179#1:571,6\n181#1:577,6\n187#1:616,6\n191#1:622,6\n197#1:628,6\n221#1:638,6\n250#1:644,6\n251#1:650,6\n312#1:656,6\n407#1:734,6\n454#1:773,6\n103#1:486\n103#1:487,9\n103#1:570\n270#1:797\n270#1:798,10\n270#1:833\n103#1:496,6\n103#1:511,6\n110#1:528,6\n110#1:543,6\n110#1:565\n103#1:569\n183#1:593,6\n183#1:608,6\n183#1:636\n330#1:671,6\n330#1:686,6\n356#1:703,6\n356#1:718,6\n356#1:727\n330#1:731\n434#1:750,6\n434#1:765,6\n434#1:781\n270#1:808,6\n270#1:823,6\n270#1:832\n103#1:502,9\n103#1:517\n110#1:534,9\n110#1:549\n110#1:563,2\n103#1:567,2\n183#1:599,9\n183#1:614\n183#1:634,2\n330#1:677,9\n330#1:692\n356#1:709,9\n356#1:724,3\n330#1:729,2\n434#1:756,9\n434#1:771\n434#1:779,2\n270#1:814,9\n270#1:829,3\n110#1:518\n110#1:519,9\n110#1:566\n183#1:583\n183#1:584,9\n183#1:637\n356#1:693\n356#1:694,9\n356#1:728\n434#1:740\n434#1:741,9\n434#1:782\n124#1:550\n198#1:615\n404#1:733\n439#1:772\n149#1:795\n152#1:796\n330#1:662\n330#1:663,8\n330#1:732\n99#1:783\n99#1:784,2\n101#1:786\n101#1:787,2\n179#1:789\n179#1:790,2\n181#1:792\n181#1:793,2\n408#1:834,18\n455#1:852,18\n*E\n"})
public final class SearchScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-600127009, startOffset=4093, endOffset=6745)
    private static void DesktopSearchLayout(SearchUiState state2, Function1<? super String, Unit> onQueryChange, Function0<Unit> onClearQuery, Function1<? super FilterOptions, Unit> onFiltersChange, Function0<Unit> onClearFilters, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onClearHistory, Function1<? super Integer, Unit> onRemoveFromHistory, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onQueryChange, (String)"onQueryChange");
        Intrinsics.checkNotNullParameter(onClearQuery, (String)"onClearQuery");
        Intrinsics.checkNotNullParameter(onFiltersChange, (String)"onFiltersChange");
        Intrinsics.checkNotNullParameter(onClearFilters, (String)"onClearFilters");
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onClearHistory, (String)"onClearHistory");
        Intrinsics.checkNotNullParameter(onRemoveFromHistory, (String)"onRemoveFromHistory");
        $composer = $composer.startRestartGroup(-600127009);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClearQuery) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onFiltersChange) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClearFilters) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onClearHistory) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 0x800000 : 0x400000;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Function1 function1;
            Function0 function0;
            Function0 function02;
            String string2;
            Function1<? super String, Unit> function12;
            Modifier modifier;
            void $composer2;
            void measurePolicy$iv$iv22;
            void modifier$iv$iv;
            void $composer3;
            void measurePolicy$iv$iv;
            void modifier$iv$iv2;
            Object object;
            MutableState mutableState;
            Object object2;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-600127009, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout (SearchScreen.kt:97)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            MutableState showFilters$delegate = mutableState = (MutableState)object2;
            String query = state2.getActiveFilters().getQuery();
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            it$iv2 = (MutableState)object;
            MutableState searchFieldFocused$delegate = it$iv2;
            it$iv2 = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null));
            Composer $composer$iv = $composer;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)0);
            horizontalArrangement$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$DesktopSearchLayout_u24lambda_u246 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)$this$DesktopSearchLayout_u24lambda_u246, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
            void $composer$iv3 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)0);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0<Unit> function04 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv22, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean measurePolicy$iv$iv22 = state2.getActiveFilters().getHasActiveFilters();
            Modifier compositeKeyHash$iv$iv32 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)16.0f));
            String string3 = query;
            Function1<? super String, Unit> function13 = onQueryChange;
            Function0<Unit> function05 = onClearQuery;
            boolean bl = true;
            Modifier modifier2 = compositeKeyHash$iv$iv32;
            boolean bl2 = measurePolicy$iv$iv22;
            Function0 $this$cache$iv3 = $composer2;
            Object it$iv32 = $this$cache$iv3.rememberedValue();
            if (it$iv32 == Composer.Companion.getEmpty()) {
                boolean it$iv32 = bl2;
                modifier = modifier2;
                function04 = function05;
                function12 = function13;
                string2 = string3;
                function02 = () -> SearchScreenKt.DesktopSearchLayout$lambda$6$0$0$0(showFilters$delegate);
                string3 = string2;
                function13 = function12;
                function05 = function04;
                bl = true;
                modifier2 = modifier;
                bl2 = it$iv32;
                value$iv = function02;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function0 = value$iv;
            } else {
                function0 = value$iv;
            }
            Function0 function06 = $this$cache$iv3 = (Function0)function0;
            $this$cache$iv3 = $composer2;
            it$iv32 = $this$cache$iv3.rememberedValue();
            if (it$iv32 == Composer.Companion.getEmpty()) {
                function02 = function06;
                boolean it$iv4 = bl2;
                modifier = modifier2;
                function04 = function05;
                function12 = function13;
                string2 = string3;
                Function1 function14 = arg_0 -> SearchScreenKt.DesktopSearchLayout$lambda$6$0$1$0(searchFieldFocused$delegate, arg_0);
                string3 = string2;
                function13 = function12;
                function05 = function04;
                bl = true;
                modifier2 = modifier;
                bl2 = it$iv4;
                function06 = function02;
                Function1 value$iv = function14;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                void var20_26;
                function1 = var20_26;
            }
            Function1 function15 = function1;
            SearchScreenKt.SearchInputBar(string3, function13, function05, bl, modifier2, bl2, (Function0<Unit>)function06, (Function1<? super Boolean, Unit>)function15, (Composer)$composer2, 0xD86C00 | 0x70 & $dirty | 0x380 & $dirty, 0);
            SearchFilterPanelKt.ActiveFiltersBar(state2.getActiveFilters(), onFiltersChange, onClearFilters, null, (Composer)$composer2, FilterOptions.$stable | 0x70 & $dirty >> 6 | 0x380 & $dirty >> 6, 8);
            mutableState = searchFieldFocused$delegate;
            mutableState = (State)mutableState;
            SearchScreenKt.SearchContent(state2, !StringsKt.isBlank((CharSequence)query) || state2.getHasActiveFilters(), onAnimeClick, onClearHistory, onRemoveFromHistory, (Boolean)mutableState.getValue() == false, (Composer)$composer2, SearchUiState.$stable | 0xE & $dirty | 0x380 & $dirty >> 9 | 0x1C00 & $dirty >> 9 | 0xE000 & $dirty >> 9, 0);
            $composer$iv$iv$iv2.endNode();
            AnimatedVisibilityKt.AnimatedVisibility((RowScope)$this$DesktopSearchLayout_u24lambda_u246, (boolean)SearchScreenKt.DesktopSearchLayout$lambda$1((MutableState<Boolean>)showFilters$delegate), null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1601283549, (boolean)true, (arg_0, arg_1, arg_2) -> SearchScreenKt.DesktopSearchLayout$lambda$6$1(state2, onFiltersChange, onClearFilters, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)1572870, (int)30);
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
            SearchUiState searchUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.DesktopSearchLayout$lambda$7(searchUiState, (Function1)var1_1, (Function0)var2_2, (Function1)var3_3, onClearFilters, onAnimeClick, onClearHistory, onRemoveFromHistory, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1556045758, startOffset=6874, endOffset=9170)
    private static void MobileSearchLayout(SearchUiState state2, String initialQuery, Function1<? super String, Unit> onQueryChange, Function0<Unit> onClearQuery, Function1<? super FilterOptions, Unit> onFiltersChange, Function0<Unit> onClearFilters, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onClearHistory, Function1<? super Integer, Unit> onRemoveFromHistory, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter((Object)initialQuery, (String)"initialQuery");
        Intrinsics.checkNotNullParameter(onQueryChange, (String)"onQueryChange");
        Intrinsics.checkNotNullParameter(onClearQuery, (String)"onClearQuery");
        Intrinsics.checkNotNullParameter(onFiltersChange, (String)"onFiltersChange");
        Intrinsics.checkNotNullParameter(onClearFilters, (String)"onClearFilters");
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onClearHistory, (String)"onClearHistory");
        Intrinsics.checkNotNullParameter(onRemoveFromHistory, (String)"onRemoveFromHistory");
        $composer = $composer.startRestartGroup(1556045758);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)initialQuery) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onQueryChange) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClearQuery) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onFiltersChange) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClearFilters) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(onClearHistory) ? 0x800000 : 0x400000;
        }
        if (($changed & 0x6000000) == 0) {
            $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 0x4000000 : 0x2000000;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            Object object;
            Object object2;
            Function0 function0;
            Object object3;
            void $composer2;
            String measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object4;
            MutableState value$iv;
            MutableState mutableState;
            Object object5;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1556045758, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout (SearchScreen.kt:177)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv;
            }
            MutableState showFilters$delegate = mutableState = (MutableState)object5;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)initialQuery, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv2;
            }
            MutableState query$delegate = value$iv = (MutableState)object4;
            value$iv = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv = SearchScreenKt.MobileSearchLayout$lambda$4((MutableState<String>)query$delegate);
            boolean bl = state2.getActiveFilters().getHasActiveFilters();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)12.0f));
            String string2 = measurePolicy$iv$iv;
            measurePolicy$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x380) == 256;
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                string2 = invalid$iv = string2;
                Function1 value$iv3 = arg_0 -> SearchScreenKt.MobileSearchLayout$lambda$6$0$0(onQueryChange, query$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv3;
            }
            $this$cache$iv2 = (Function1)object3;
            Object object6 = $this$cache$iv2;
            $this$cache$iv2 = $composer2;
            invalid$iv2 = ($dirty & 0x1C00) == 2048;
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object6;
                String invalid$iv2 = string2;
                function0 = () -> SearchScreenKt.MobileSearchLayout$lambda$6$1$0(onClearQuery, query$delegate);
                string2 = invalid$iv2;
                object6 = it$iv3;
                Function0 value$iv4 = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object2 = value$iv4;
            } else {
                object2 = it$iv3;
            }
            $this$cache$iv2 = (Function0)object2;
            Function0 function03 = $this$cache$iv2;
            boolean bl2 = true;
            Modifier modifier2 = modifier;
            boolean bl3 = bl;
            $this$cache$iv2 = $composer2;
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                bl = bl3;
                modifier = modifier2;
                function0 = function03;
                it$iv3 = object6;
                String value$iv4 = string2;
                Function0 function04 = () -> SearchScreenKt.MobileSearchLayout$lambda$6$2$0(showFilters$delegate);
                string2 = value$iv4;
                object6 = it$iv3;
                function03 = function0;
                bl2 = true;
                modifier2 = modifier;
                bl3 = bl;
                value$iv4 = function04;
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object = value$iv4;
            } else {
                object = it$iv3;
            }
            $this$cache$iv2 = (Function0)object;
            SearchScreenKt.SearchInputBar(string2, (Function1<? super String, Unit>)object6, (Function0<Unit>)function03, bl2, modifier2, bl3, (Function0<Unit>)$this$cache$iv2, null, (Composer)$composer2, 1600512, 128);
            SearchFilterPanelKt.ActiveFiltersBar(state2.getActiveFilters(), onFiltersChange, onClearFilters, null, (Composer)$composer2, FilterOptions.$stable | 0x70 & $dirty >> 9 | 0x380 & $dirty >> 9, 8);
            SearchScreenKt.SearchContent(state2, !StringsKt.isBlank((CharSequence)SearchScreenKt.MobileSearchLayout$lambda$4((MutableState<String>)query$delegate)) || state2.getHasActiveFilters(), onAnimeClick, onClearHistory, onRemoveFromHistory, false, (Composer)$composer2, SearchUiState.$stable | 0xE & $dirty | 0x380 & $dirty >> 12 | 0x1C00 & $dirty >> 12 | 0xE000 & $dirty >> 12, 32);
            $composer$iv$iv$iv.endNode();
            MutableState mutableState2 = showFilters$delegate;
            mutableState2 = (State)mutableState2;
            if (((Boolean)mutableState2.getValue()).booleanValue()) {
                Object object7;
                $composer.startReplaceGroup(578911404);
                $this$cache$iv2 = $composer;
                it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    value$iv = () -> SearchScreenKt.MobileSearchLayout$lambda$7$0(showFilters$delegate);
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object7 = value$iv;
                } else {
                    object7 = it$iv2;
                }
                Function0 function05 = (Function0)object7;
                ModalBottomSheetKt.ModalBottomSheet-YbuCTN8((Function0)function05, null, (SheetState)SheetDefaultsKt.rememberBottomSheetState((SheetValue)SheetValue.Hidden, (Set)CollectionsKt.toSet((Iterable)((Iterable)SheetValue.getEntries())), null, (Composer)$composer, (int)6, (int)4), (float)0.0f, (boolean)false, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), (long)0L, (float)0.0f, (long)0L, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1002238747, (boolean)true, (arg_0, arg_1, arg_2) -> SearchScreenKt.MobileSearchLayout$lambda$8(state2, onFiltersChange, onClearFilters, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)6, (int)3072, (int)8122);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(579426500);
                $composer.endReplaceGroup();
            }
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
            SearchUiState searchUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.MobileSearchLayout$lambda$9(searchUiState, (String)var1_1, (Function1)var2_2, (Function0)var3_3, onFiltersChange, onClearFilters, onAnimeClick, onClearHistory, onRemoveFromHistory, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1285171749, startOffset=9311, endOffset=12095)
    private static final void SearchInputBar(String query, Function1<? super String, Unit> onQueryChange, Function0<Unit> onClearQuery, boolean showFilterButton, Modifier modifier, boolean hasActiveFilters, Function0<Unit> onFilterClick, Function1<? super Boolean, Unit> onFocusChanged, Composer $composer, int $changed, int n) {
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
                                block40: {
                                    int n6;
                                    int n7;
                                    block39: {
                                        block38: {
                                            block37: {
                                                int n8;
                                                int n9;
                                                block36: {
                                                    block35: {
                                                        $composer = $composer.startRestartGroup(-1285171749);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= $composer.changed((Object)query) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
                                                        }
                                                        if (($changed & 0x180) == 0) {
                                                            $dirty |= $composer.changedInstance(onClearQuery) ? 256 : 128;
                                                        }
                                                        if (($changed & 0xC00) == 0) {
                                                            $dirty |= $composer.changed(showFilterButton) ? 2048 : 1024;
                                                        }
                                                        if ((n & 0x10) == 0) break block35;
                                                        n9 = $dirty;
                                                        n8 = 24576;
                                                        break block36;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block37;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)modifier) ? 16384 : 8192;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x20) == 0) break block38;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block39;
                                        }
                                        if (($changed & 0x30000) != 0) break block40;
                                        n7 = $dirty;
                                        n6 = $composer.changed(hasActiveFilters) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block41;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block42;
                            }
                            if (($changed & 0x180000) != 0) break block43;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onFilterClick) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block44;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block45;
                }
                if (($changed & 0xC00000) != 0) break block46;
                n3 = $dirty;
                n2 = $composer.changedInstance(onFocusChanged) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            CornerBasedShape cornerBasedShape;
            Function0 value$iv;
            Object it$iv;
            Composer $this$cache$iv2;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x20) != 0) {
                hasActiveFilters = false;
            }
            if ((n & 0x40) != 0) {
                Object object2;
                $this$cache$iv2 = $composer;
                it$iv = $this$cache$iv2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SearchScreenKt::SearchInputBar$lambda$0$0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                onFilterClick = value$iv = (Function0)object2;
            }
            if ((n & 0x80) != 0) {
                Object object3;
                $this$cache$iv2 = $composer;
                it$iv = $this$cache$iv2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SearchScreenKt::SearchInputBar$lambda$1$0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                cornerBasedShape = (Function1)object3;
                onFocusChanged = cornerBasedShape;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1285171749, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar (SearchScreen.kt:251)");
            }
            cornerBasedShape = MaterialTheme.INSTANCE.getShapes($composer, 6).getExtraLarge();
            TextFieldColors textFieldColors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, 0L, null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOutlineVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 0, 0, 0, 0, 3072, 2147477455, 4095);
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            it$iv = $composer;
            boolean invalid$iv = ($dirty & 0x1C00000) == 0x800000;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                Function1 value$iv2 = arg_0 -> SearchScreenKt.SearchInputBar$lambda$2$0(onFocusChanged, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            function1 = FocusChangedModifierKt.onFocusChanged((Modifier)modifier2, (Function1)function1);
            OutlinedTextFieldKt.OutlinedTextField((String)query, onQueryChange, (Modifier)function1, (boolean)false, (boolean)false, null, null, ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$-753292012$KawaiiAnimesKMP_composeApp(), ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$1270207539$KawaiiAnimesKMP_composeApp(), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1001260206, (boolean)true, (arg_0, arg_1) -> SearchScreenKt.SearchInputBar$lambda$3(query, showFilterButton, onFilterClick, onClearQuery, hasActiveFilters, arg_0, arg_1), (Composer)$composer, (int)54)), null, null, null, (boolean)false, null, null, null, (boolean)true, (int)0, (int)0, null, (Shape)((Shape)cornerBasedShape), (TextFieldColors)textFieldColors, (Composer)$composer, (int)(0x36C00000 | 0xE & $dirty | 0x70 & $dirty), (int)0xC00000, (int)0, (int)1965176);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.SearchInputBar$lambda$4(string2, (Function1)var1_1, (Function0)var2_2, (boolean)var3_3, modifier, hasActiveFilters, onFilterClick, onFocusChanged, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1551486262, startOffset=12257, endOffset=14351)
    private static final void SearchContent(SearchUiState state2, boolean hasActiveSearch, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onClearHistory, Function1<? super Integer, Unit> onRemoveFromHistory, boolean requestKeyboardFocus, Composer $composer, int $changed, int n) {
        int $dirty;
        block33: {
            int n2;
            int n3;
            block32: {
                block31: {
                    $composer = $composer.startRestartGroup(1551486262);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(hasActiveSearch) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onAnimeClick) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onClearHistory) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block31;
                    n3 = $dirty;
                    n2 = 196608;
                    break block32;
                }
                if (($changed & 0x30000) != 0) break block33;
                n3 = $dirty;
                n2 = $composer.changed(requestKeyboardFocus) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Modifier measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 0x20) != 0) {
                requestKeyboardFocus = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1551486262, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchContent (SearchScreen.kt:328)");
            }
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment alignment = Alignment.Companion.getTopCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (state2.getLoading()) {
                $composer.startReplaceGroup(754943837);
                UiStateContentKt.LoadingStateContent(null, null, (Composer)$composer, 0, 3);
                $composer.endReplaceGroup();
            } else if (hasActiveSearch) {
                $composer.startReplaceGroup(755095892);
                if (state2.getResults().isEmpty()) {
                    $composer.startReplaceGroup(755132720);
                    SearchScreenKt.EmptySearchMessage((Composer)$composer, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(755240569);
                    SearchScreenKt.AnimeResultsGrid(state2.getResults(), onAnimeClick, requestKeyboardFocus, (Composer)$composer, 0x70 & $dirty >> 3 | 0x380 & $dirty >> 9);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            } else {
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                $composer.startReplaceGroup(755599487);
                measurePolicy$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                void $composer$iv3 = $composer;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)0);
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                ColumnScope $this$SearchContent_u24lambda_u240_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                if (!((Collection)state2.getSearchHistory()).isEmpty()) {
                    $composer.startReplaceGroup(1793967408);
                    SearchHistoryGridKt.SearchHistoryGrid(state2.getSearchHistory(), onAnimeClick, onClearHistory, onRemoveFromHistory, requestKeyboardFocus, ColumnScope.weight$default((ColumnScope)$this$SearchContent_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer, 0x70 & $dirty >> 3 | 0x380 & $dirty >> 3 | 0x1C00 & $dirty >> 3 | 0xE000 & $dirty >> 3, 0);
                    $composer.endReplaceGroup();
                } else if (!((Collection)state2.getPopular()).isEmpty()) {
                    $composer.startReplaceGroup(1794469794);
                    SearchScreenKt.PopularAnimeSection(state2.getPopular(), onAnimeClick, requestKeyboardFocus, (Composer)$composer, 0x70 & $dirty >> 3 | 0x380 & $dirty >> 9);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1794784041);
                    $composer.endReplaceGroup();
                }
                $composer$iv$iv$iv2.endNode();
                $composer.endReplaceGroup();
            }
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
            SearchUiState searchUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.SearchContent$lambda$1(searchUiState, (boolean)var1_1, (Function1)var2_2, (Function0)var3_3, onRemoveFromHistory, requestKeyboardFocus, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-326039317, startOffset=14416, endOffset=15529)
    private static final void AnimeResultsGrid(List<Anime> animes, Function1<? super Anime, Unit> onAnimeClick, boolean requestKeyboardFocus, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-326039317);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(requestKeyboardFocus) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-326039317, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.AnimeResultsGrid (SearchScreen.kt:388)");
            }
            float gridMin22 = Dimens.INSTANCE.gridMinSize-chRvn1I($composer, 6);
            float gridSpacing22 = Dimens.INSTANCE.gridItemSpacing-chRvn1I($composer, 6);
            float gridPadding = Dimens.INSTANCE.gridContentPadding-chRvn1I($composer, 6);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Modifier modifier = DesktopKeyboardScrollKt.desktopKeyboardScroll((Modifier)Modifier.Companion, gridState, animes.size(), requestKeyboardFocus);
            GridCells.Adaptive gridMin22 = new GridCells.Adaptive(gridMin22, null);
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)gridPadding, (float)Dp.constructor-impl((float)8.0f));
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing22);
            Arrangement.HorizontalOrVertical gridSpacing22 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing22);
            GridCells gridCells = (GridCells)gridMin22;
            Object object2 = modifier;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean bl = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)gridSpacing22;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Object v7 = null;
            boolean bl2 = false;
            Object v9 = null;
            Object v10 = null;
            gridMin22 = $composer;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x70) == 32;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                horizontalOrVertical = horizontal;
                modifier = vertical;
                PaddingValues paddingValues3 = paddingValues2;
                paddingValues = lazyGridState;
                it$iv = object2;
                GridCells invalid$iv2 = gridCells;
                Function1 function1 = arg_0 -> SearchScreenKt.AnimeResultsGrid$lambda$0$0(animes, onAnimeClick, arg_0);
                gridCells = invalid$iv2;
                object2 = it$iv;
                lazyGridState = paddingValues;
                paddingValues2 = paddingValues3;
                bl = false;
                vertical = modifier;
                horizontal = horizontalOrVertical;
                v7 = null;
                bl2 = false;
                v9 = null;
                v10 = null;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)object2, (LazyGridState)lazyGridState, (PaddingValues)paddingValues2, (boolean)bl, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v7, (boolean)bl2, v9, v10, (Function1)function1, (Composer)$composer, (int)0x30000000, (int)0, (int)1424);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.AnimeResultsGrid$lambda$1(list, (Function1)var1_1, (boolean)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1473647697, startOffset=15602, endOffset=17143)
    private static final void PopularAnimeSection(List<Anime> animes, Function1<? super Anime, Unit> onAnimeClick, boolean requestKeyboardFocus, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(1473647697);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(requestKeyboardFocus) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1473647697, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.PopularAnimeSection (SearchScreen.kt:427)");
            }
            float gridMin22 = Dimens.INSTANCE.gridMinSize-chRvn1I($composer, 6);
            float gridSpacing = Dimens.INSTANCE.gridItemSpacing-chRvn1I($composer, 6);
            float gridPadding = Dimens.INSTANCE.gridContentPadding-chRvn1I($composer, 6);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getSearch_popular_title(Res.string.INSTANCE), (Composer)$composer2, (int)0);
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)gridPadding, (float)Dp.constructor-impl((float)8.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0, (int)0, (int)131064);
            string2 = DesktopKeyboardScrollKt.desktopKeyboardScroll((Modifier)Modifier.Companion, gridState, animes.size(), requestKeyboardFocus);
            textStyle = new GridCells.Adaptive(gridMin22, null);
            PaddingValues gridMin22 = PaddingKt.PaddingValues-YgX7TsA$default((float)gridPadding, (float)0.0f, (int)2, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            modifier2 = Arrangement.INSTANCE.spacedBy-0680j_4(gridSpacing);
            GridCells gridCells = (GridCells)textStyle;
            String string3 = string2;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues = gridMin22;
            boolean bl = false;
            Object object2 = (Arrangement.Vertical)modifier2;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Object v7 = null;
            boolean bl2 = false;
            Object v9 = null;
            Object v10 = null;
            gridMin22 = $composer2;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x70) == 32;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Arrangement.Horizontal invalid$iv2 = horizontal;
                it$iv = object2;
                horizontalOrVertical = paddingValues;
                LazyGridState lazyGridState2 = lazyGridState;
                string2 = string3;
                textStyle = gridCells;
                modifier2 = arg_0 -> SearchScreenKt.PopularAnimeSection$lambda$0$0$0(animes, onAnimeClick, arg_0);
                gridCells = textStyle;
                string3 = string2;
                lazyGridState = lazyGridState2;
                paddingValues = horizontalOrVertical;
                bl = false;
                object2 = it$iv;
                horizontal = invalid$iv2;
                v7 = null;
                bl2 = false;
                v9 = null;
                v10 = null;
                Modifier value$iv = modifier2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)string3, (LazyGridState)lazyGridState, (PaddingValues)paddingValues, (boolean)bl, (Arrangement.Vertical)object2, (Arrangement.Horizontal)horizontal, v7, (boolean)bl2, v9, v10, (Function1)function1, (Composer)$composer2, (int)0x30000000, (int)0, (int)1424);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.PopularAnimeSection$lambda$1(list, (Function1)var1_1, (boolean)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1529958244, startOffset=17203, endOffset=17249)
    private static final void EmptySearchMessage(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(-1529958244)).shouldExecute($changed != 0, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1529958244, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.EmptySearchMessage (SearchScreen.kt:471)");
            }
            UiStateContentKt.EmptyStateContent(null, null, null, null, $composer, 0, 15);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.EmptySearchMessage$lambda$0((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopSearchLayout$lambda$1(MutableState<Boolean> $showFilters$delegate) {
        State state2 = (State)$showFilters$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchLayout$lambda$2(MutableState<Boolean> $showFilters$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopSearchLayout$lambda$4(MutableState<Boolean> $searchFieldFocused$delegate) {
        State state2 = (State)$searchFieldFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchLayout$lambda$5(MutableState<Boolean> $searchFieldFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean MobileSearchLayout$lambda$1(MutableState<Boolean> $showFilters$delegate) {
        State state2 = (State)$showFilters$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void MobileSearchLayout$lambda$2(MutableState<Boolean> $showFilters$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final String MobileSearchLayout$lambda$4(MutableState<String> $query$delegate) {
        State state2 = (State)$query$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void MobileSearchLayout$lambda$5(MutableState<String> $query$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Unit DesktopSearchLayout$lambda$6$0$0$0(MutableState $showFilters$delegate) {
        MutableState mutableState = $showFilters$delegate;
        boolean bl = !SearchScreenKt.DesktopSearchLayout$lambda$1((MutableState<Boolean>)mutableState);
        MutableState mutableState2 = mutableState;
        mutableState2 = mutableState;
        Boolean bl2 = bl;
        mutableState2.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchLayout$lambda$6$0$1$0(MutableState $searchFieldFocused$delegate, boolean it) {
        void var1_1;
        MutableState mutableState = $searchFieldFocused$delegate;
        Boolean bl = (boolean)var1_1;
        mutableState.setValue((Object)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1205234392, startOffset=6507, endOffset=6727)
    private static final Unit DesktopSearchLayout$lambda$6$1$0(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            SearchUiState searchUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1205234392, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:153)");
            }
            SearchFilterPanelKt.SearchFilterPanel(searchUiState.getActiveFilters(), (Function1<? super FilterOptions, Unit>)var1_1, (Function0<Unit>)var2_2, null, $composer, FilterOptions.$stable, 8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1601283549, startOffset=6254, endOffset=6737)
    private static final Unit DesktopSearchLayout$lambda$6$1(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_2;
            void var1_1;
            SearchUiState searchUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1601283549, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout.<anonymous>.<anonymous> (SearchScreen.kt:146)");
            }
            SurfaceKt.Surface-T9BRK9s((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)300.0f)), (float)0.0f, (int)1, null), null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainer-0d7_KjU(), (long)0L, (float)Dp.constructor-impl((float)2.0f), (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1205234392, (boolean)true, (arg_0, arg_1) -> SearchScreenKt.DesktopSearchLayout$lambda$6$1$0(searchUiState, (Function1)var1_1, (Function0)var2_2, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC06006, (int)106);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchLayout$lambda$7(SearchUiState $state, Function1 $onQueryChange, Function0 $onClearQuery, Function1 $onFiltersChange, Function0 $onClearFilters, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, int $$changed, Composer $composer, int $force) {
        block26: {
            void var3_3;
            void var2_2;
            void var1_1;
            int n = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
            Composer composer = $composer;
            Function1 function1 = $onRemoveFromHistory;
            Function0 function0 = $onClearHistory;
            Function1 function12 = $onAnimeClick;
            Function0 function02 = $onClearFilters;
            SearchUiState searchUiState = $state;
            Intrinsics.checkNotNullParameter((Object)searchUiState, (String)"state");
            Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onQueryChange");
            Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onClearQuery");
            Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onFiltersChange");
            Intrinsics.checkNotNullParameter((Object)function02, (String)"onClearFilters");
            Intrinsics.checkNotNullParameter((Object)function12, (String)"onAnimeClick");
            Intrinsics.checkNotNullParameter((Object)function0, (String)"onClearHistory");
            Intrinsics.checkNotNullParameter((Object)function1, (String)"onRemoveFromHistory");
            composer = composer.startRestartGroup(-600127009);
            int n2 = n;
            if ((n & 6) == 0) {
                n2 |= ((n & 8) == 0 ? composer.changed((Object)searchUiState) : composer.changedInstance((Object)searchUiState)) ? 4 : 2;
            }
            if ((n & 0x30) == 0) {
                n2 |= composer.changedInstance((Object)var1_1) ? 32 : 16;
            }
            if ((n & 0x180) == 0) {
                n2 |= composer.changedInstance((Object)var2_2) ? 256 : 128;
            }
            if ((n & 0xC00) == 0) {
                n2 |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
            }
            if ((n & 0x6000) == 0) {
                n2 |= composer.changedInstance((Object)function02) ? 16384 : 8192;
            }
            if ((n & 0x30000) == 0) {
                n2 |= composer.changedInstance((Object)function12) ? 131072 : 65536;
            }
            if ((n & 0x180000) == 0) {
                n2 |= composer.changedInstance((Object)function0) ? 0x100000 : 524288;
            }
            if ((n & 0xC00000) == 0) {
                n2 |= composer.changedInstance((Object)function1) ? 0x800000 : 0x400000;
            }
            if (composer.shouldExecute((n2 & 0x492493) != 0x492492, n2 & 1)) {
                Object object;
                Object object2;
                Function0 function03;
                Function0 function04;
                Object object3;
                void var67_34;
                void var66_33;
                Modifier modifier;
                boolean bl;
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Composer composer2;
                Object object8;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-600127009, (int)n2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchLayout (SearchScreen.kt:97)");
                }
                if ((object8 = (composer2 = composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    object7 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    composer2.updateRememberedValue(object7);
                    object6 = object7;
                } else {
                    object6 = object8;
                }
                MutableState mutableState = object5 = (MutableState)object6;
                object5 = searchUiState.getActiveFilters().getQuery();
                Object object9 = composer;
                object7 = object9.rememberedValue();
                if (object7 == Composer.Companion.getEmpty()) {
                    object8 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    object9.updateRememberedValue(object8);
                    object4 = object8;
                } else {
                    object4 = object7;
                }
                object7 = object4;
                composer2 = object4;
                object7 = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground-0d7_KjU(), null, (int)2, null));
                Composer composer3 = composer;
                object9 = Arrangement.INSTANCE.getStart();
                object8 = Alignment.Companion.getTop();
                object8 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)object9, (Alignment.Vertical)object8, (Composer)composer3, (int)0);
                object9 = object8;
                object8 = composer3;
                int n3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object8, (int)0));
                CompositionLocalMap compositionLocalMap = object8.getCurrentCompositionLocalMap();
                object7 = ComposedModifierKt.materializeModifier((Composer)object8, (Modifier)object7);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                if (!(object8.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object8.startReusableNode();
                if (object8.getInserting()) {
                    object8.createNode(function05);
                } else {
                    object8.useNode();
                }
                function05 = Updater.constructor-impl((Composer)object8);
                Updater.set-impl((Composer)function05, (Object)object9, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function05, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function05, (Object)n3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function05, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function05, (Object)object7, (Function2)ComposeUiNode.Companion.getSetModifier());
                object7 = object8;
                object9 = (RowScope)RowScopeInstance.INSTANCE;
                Modifier modifier2 = SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)object9, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
                compositionLocalMap = object7;
                function05 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                function05 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)function05, (Alignment.Horizontal)horizontal, (Composer)compositionLocalMap, (int)0);
                int n4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)compositionLocalMap, (int)0));
                CompositionLocalMap compositionLocalMap2 = compositionLocalMap.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)compositionLocalMap, (Modifier)modifier2);
                Function0 function06 = ComposeUiNode.Companion.getConstructor();
                if (!(compositionLocalMap.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                compositionLocalMap.startReusableNode();
                if (compositionLocalMap.getInserting()) {
                    compositionLocalMap.createNode(function06);
                } else {
                    compositionLocalMap.useNode();
                }
                function06 = Updater.constructor-impl((Composer)compositionLocalMap);
                Updater.set-impl((Composer)function06, (Object)function05, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function06, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function06, (Object)n4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function06, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function06, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = compositionLocalMap;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                boolean bl2 = searchUiState.getActiveFilters().getHasActiveFilters();
                Object object10 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)16.0f));
                Object object11 = object5;
                void v3 = var1_1;
                void v4 = var2_2;
                boolean bl3 = true;
                Modifier modifier3 = object10;
                boolean bl4 = bl2;
                Modifier modifier4 = modifier2;
                object10 = modifier4.rememberedValue();
                if (object10 == Composer.Companion.getEmpty()) {
                    bl = bl4;
                    modifier = modifier3;
                    var66_33 = v4;
                    var67_34 = v3;
                    object3 = object11;
                    function04 = () -> SearchScreenKt.DesktopSearchLayout$lambda$6$0$0$0(mutableState);
                    object11 = object3;
                    v3 = var67_34;
                    v4 = var66_33;
                    bl3 = true;
                    modifier3 = modifier;
                    bl4 = bl;
                    function03 = function04;
                    modifier4.updateRememberedValue((Object)function03);
                    object2 = function03;
                } else {
                    object2 = object10;
                }
                modifier4 = (Function0)object2;
                Function0 function07 = modifier4;
                modifier4 = modifier2;
                object10 = modifier4.rememberedValue();
                if (object10 == Composer.Companion.getEmpty()) {
                    function04 = function07;
                    bl = bl4;
                    modifier = modifier3;
                    var66_33 = v4;
                    var67_34 = v3;
                    object3 = object11;
                    Function1 function13 = arg_0 -> SearchScreenKt.DesktopSearchLayout$lambda$6$0$1$0((MutableState)composer2, arg_0);
                    object11 = object3;
                    v3 = var67_34;
                    v4 = var66_33;
                    bl3 = true;
                    modifier3 = modifier;
                    bl4 = bl;
                    function07 = function04;
                    function03 = function13;
                    modifier4.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = object10;
                }
                modifier4 = (Function1)object;
                SearchScreenKt.SearchInputBar((String)object11, (Function1<? super String, Unit>)v3, (Function0<Unit>)v4, bl3, modifier3, bl4, (Function0<Unit>)function07, (Function1<? super Boolean, Unit>)modifier4, (Composer)modifier2, 0xD86C00 | 0x70 & n2 | 0x380 & n2, 0);
                SearchFilterPanelKt.ActiveFiltersBar(searchUiState.getActiveFilters(), (Function1<? super FilterOptions, Unit>)var3_3, (Function0<Unit>)function02, null, (Composer)modifier2, FilterOptions.$stable | 0x70 & n2 >> 6 | 0x380 & n2 >> 6, 8);
                Composer composer4 = composer2;
                State state2 = (State)composer4;
                SearchScreenKt.SearchContent(searchUiState, !StringsKt.isBlank((CharSequence)((CharSequence)object5)) || searchUiState.getHasActiveFilters(), (Function1<? super Anime, Unit>)function12, (Function0<Unit>)function0, (Function1<? super Integer, Unit>)function1, (Boolean)state2.getValue() == false, (Composer)modifier2, SearchUiState.$stable | 0xE & n2 | 0x380 & n2 >> 9 | 0x1C00 & n2 >> 9 | 0xE000 & n2 >> 9, 0);
                compositionLocalMap.endNode();
                AnimatedVisibilityKt.AnimatedVisibility((RowScope)object9, (boolean)SearchScreenKt.DesktopSearchLayout$lambda$1((MutableState<Boolean>)mutableState), null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1601283549, (boolean)true, (arg_0, arg_1, arg_2) -> SearchScreenKt.DesktopSearchLayout$lambda$6$1(searchUiState, (Function1)var3_3, function02, arg_0, arg_1, arg_2), (Composer)object7, (int)54)), (Composer)object7, (int)1572870, (int)30);
                object8.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block26;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.DesktopSearchLayout$lambda$7(searchUiState, (Function1)var1_1, (Function0)var2_2, (Function1)var3_3, function02, function12, function0, function1, n, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit MobileSearchLayout$lambda$6$0$0(Function1 $onQueryChange, MutableState $query$delegate, String text) {
        void var2_2;
        Function1 function1;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        SearchScreenKt.MobileSearchLayout$lambda$5((MutableState<String>)var1_1, text);
        function1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$6$1$0(Function0 $onClearQuery, MutableState $query$delegate) {
        Function0 function0;
        SearchScreenKt.MobileSearchLayout$lambda$5((MutableState<String>)$query$delegate, "");
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$6$2$0(MutableState $showFilters$delegate) {
        SearchScreenKt.MobileSearchLayout$lambda$2((MutableState<Boolean>)$showFilters$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit MobileSearchLayout$lambda$7$0(MutableState $showFilters$delegate) {
        SearchScreenKt.MobileSearchLayout$lambda$2((MutableState<Boolean>)$showFilters$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1002238747, startOffset=8966, endOffset=9162)
    private static final Unit MobileSearchLayout$lambda$8(SearchUiState $state, Function1 $onFiltersChange, Function0 $onClearFilters, ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$ModalBottomSheet, (String)"$this$ModalBottomSheet");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_2;
            void var1_1;
            SearchUiState searchUiState;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1002238747, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout.<anonymous> (SearchScreen.kt:227)");
            }
            SearchFilterPanelKt.SearchFilterPanel(searchUiState.getActiveFilters(), (Function1<? super FilterOptions, Unit>)var1_1, (Function0<Unit>)var2_2, null, $composer, FilterOptions.$stable, 8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit MobileSearchLayout$lambda$9(SearchUiState $state, String $initialQuery, Function1 $onQueryChange, Function0 $onClearQuery, Function1 $onFiltersChange, Function0 $onClearFilters, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, int $$changed, Composer $composer, int $force) {
        block30: {
            void var3_3;
            void var2_2;
            void var1_1;
            int n = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
            Composer composer = $composer;
            Function1 function1 = $onRemoveFromHistory;
            Function0 function0 = $onClearHistory;
            Function1 function12 = $onAnimeClick;
            Function0 function02 = $onClearFilters;
            Function1 function13 = $onFiltersChange;
            SearchUiState searchUiState = $state;
            Intrinsics.checkNotNullParameter((Object)searchUiState, (String)"state");
            Intrinsics.checkNotNullParameter((Object)var1_1, (String)"initialQuery");
            Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onQueryChange");
            Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onClearQuery");
            Intrinsics.checkNotNullParameter((Object)function13, (String)"onFiltersChange");
            Intrinsics.checkNotNullParameter((Object)function02, (String)"onClearFilters");
            Intrinsics.checkNotNullParameter((Object)function12, (String)"onAnimeClick");
            Intrinsics.checkNotNullParameter((Object)function0, (String)"onClearHistory");
            Intrinsics.checkNotNullParameter((Object)function1, (String)"onRemoveFromHistory");
            composer = composer.startRestartGroup(1556045758);
            int n2 = n;
            if ((n & 6) == 0) {
                n2 |= ((n & 8) == 0 ? composer.changed((Object)searchUiState) : composer.changedInstance((Object)searchUiState)) ? 4 : 2;
            }
            if ((n & 0x30) == 0) {
                n2 |= composer.changed((Object)var1_1) ? 32 : 16;
            }
            if ((n & 0x180) == 0) {
                n2 |= composer.changedInstance((Object)var2_2) ? 256 : 128;
            }
            if ((n & 0xC00) == 0) {
                n2 |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
            }
            if ((n & 0x6000) == 0) {
                n2 |= composer.changedInstance((Object)function13) ? 16384 : 8192;
            }
            if ((n & 0x30000) == 0) {
                n2 |= composer.changedInstance((Object)function02) ? 131072 : 65536;
            }
            if ((n & 0x180000) == 0) {
                n2 |= composer.changedInstance((Object)function12) ? 0x100000 : 524288;
            }
            if ((n & 0xC00000) == 0) {
                n2 |= composer.changedInstance((Object)function0) ? 0x800000 : 0x400000;
            }
            if ((n & 0x6000000) == 0) {
                n2 |= composer.changedInstance((Object)function1) ? 0x4000000 : 0x2000000;
            }
            if (composer.shouldExecute((n2 & 0x2492493) != 0x2492492, n2 & 1)) {
                Object object;
                Object object2;
                Function0 function03;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                MutableState mutableState;
                Composer composer2;
                Object object7;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1556045758, (int)n2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.MobileSearchLayout (SearchScreen.kt:177)");
                }
                if ((object7 = (composer2 = composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    mutableState = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    composer2.updateRememberedValue((Object)mutableState);
                    object6 = mutableState;
                } else {
                    object6 = object7;
                }
                mutableState = object5 = (MutableState)object6;
                Object object8 = composer;
                object5 = object8.rememberedValue();
                if (object5 == Composer.Companion.getEmpty()) {
                    composer2 = SnapshotStateKt.mutableStateOf$default((Object)var1_1, null, (int)2, null);
                    object8.updateRememberedValue((Object)composer2);
                    object4 = composer2;
                } else {
                    object4 = object5;
                }
                composer2 = object4;
                object5 = object4;
                composer2 = WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
                Composer bl = composer;
                object8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                object8 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object8, (Alignment.Horizontal)horizontal, (Composer)bl, (int)0);
                horizontal = bl;
                int n3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)horizontal, (int)0));
                CompositionLocalMap compositionLocalMap = horizontal.getCurrentCompositionLocalMap();
                composer2 = ComposedModifierKt.materializeModifier((Composer)horizontal, (Modifier)composer2);
                Function0 bl3 = ComposeUiNode.Companion.getConstructor();
                if (!(horizontal.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                horizontal.startReusableNode();
                if (horizontal.getInserting()) {
                    horizontal.createNode(bl3);
                } else {
                    horizontal.useNode();
                }
                bl3 = Updater.constructor-impl((Composer)horizontal);
                Updater.set-impl((Composer)bl3, (Object)object8, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)bl3, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)bl3, (Object)n3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)bl3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)bl3, (Object)composer2, (Function2)ComposeUiNode.Companion.getSetModifier());
                composer2 = horizontal;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                object8 = SearchScreenKt.MobileSearchLayout$lambda$4((MutableState<String>)object5);
                boolean bl2 = searchUiState.getActiveFilters().getHasActiveFilters();
                compositionLocalMap = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)12.0f));
                Object object9 = object8;
                object8 = composer2;
                boolean object14 = (n2 & 0x380) == 256;
                Object object10 = object8.rememberedValue();
                if (object14 || object10 == Composer.Companion.getEmpty()) {
                    Object object15;
                    object9 = object15 = object9;
                    object15 = arg_0 -> SearchScreenKt.MobileSearchLayout$lambda$6$0$0((Function1)var2_2, (MutableState)object5, arg_0);
                    object8.updateRememberedValue(object15);
                    object3 = object15;
                } else {
                    object3 = object10;
                }
                object8 = (Function1)object3;
                Object object11 = object8;
                object8 = composer2;
                boolean bl4 = (n2 & 0x1C00) == 2048;
                object10 = object8.rememberedValue();
                if (bl4 || object10 == Composer.Companion.getEmpty()) {
                    object10 = object11;
                    Object object12 = object9;
                    function03 = () -> SearchScreenKt.MobileSearchLayout$lambda$6$1$0((Function0)var3_3, (MutableState)object5);
                    object9 = object12;
                    object11 = object10;
                    object12 = function03;
                    object8.updateRememberedValue(object12);
                    object2 = object12;
                } else {
                    object2 = object10;
                }
                object8 = (Function0)object2;
                Function0 function04 = object8;
                boolean bl5 = true;
                CompositionLocalMap compositionLocalMap2 = compositionLocalMap;
                boolean bl6 = bl2;
                object8 = composer2;
                object10 = object8.rememberedValue();
                if (object10 == Composer.Companion.getEmpty()) {
                    boolean bl7 = bl6;
                    compositionLocalMap = compositionLocalMap2;
                    function03 = function04;
                    object10 = object11;
                    Object object13 = object9;
                    Function0 function05 = () -> SearchScreenKt.MobileSearchLayout$lambda$6$2$0(mutableState);
                    object9 = object13;
                    object11 = object10;
                    function04 = function03;
                    bl5 = true;
                    compositionLocalMap2 = compositionLocalMap;
                    bl6 = bl7;
                    object13 = function05;
                    object8.updateRememberedValue(object13);
                    object = object13;
                } else {
                    object = object10;
                }
                object8 = (Function0)object;
                SearchScreenKt.SearchInputBar((String)object9, (Function1<? super String, Unit>)object11, (Function0<Unit>)function04, bl5, (Modifier)compositionLocalMap2, bl6, (Function0<Unit>)object8, null, composer2, 1600512, 128);
                SearchFilterPanelKt.ActiveFiltersBar(searchUiState.getActiveFilters(), (Function1<? super FilterOptions, Unit>)function13, (Function0<Unit>)function02, null, composer2, FilterOptions.$stable | 0x70 & n2 >> 9 | 0x380 & n2 >> 9, 8);
                SearchScreenKt.SearchContent(searchUiState, !StringsKt.isBlank((CharSequence)SearchScreenKt.MobileSearchLayout$lambda$4((MutableState<String>)object5)) || searchUiState.getHasActiveFilters(), (Function1<? super Anime, Unit>)function12, (Function0<Unit>)function0, (Function1<? super Integer, Unit>)function1, false, composer2, SearchUiState.$stable | 0xE & n2 | 0x380 & n2 >> 12 | 0x1C00 & n2 >> 12 | 0xE000 & n2 >> 12, 32);
                horizontal.endNode();
                MutableState mutableState2 = mutableState;
                mutableState2 = (State)mutableState2;
                if (((Boolean)mutableState2.getValue()).booleanValue()) {
                    Object object15;
                    composer.startReplaceGroup(578911404);
                    object8 = composer;
                    object5 = object8.rememberedValue();
                    if (object5 == Composer.Companion.getEmpty()) {
                        composer2 = () -> SearchScreenKt.MobileSearchLayout$lambda$7$0(mutableState);
                        object8.updateRememberedValue((Object)composer2);
                        object15 = composer2;
                    } else {
                        object15 = object5;
                    }
                    composer2 = (Function0)object15;
                    ModalBottomSheetKt.ModalBottomSheet-YbuCTN8((Function0)composer2, null, (SheetState)SheetDefaultsKt.rememberBottomSheetState((SheetValue)SheetValue.Hidden, (Set)CollectionsKt.toSet((Iterable)((Iterable)SheetValue.getEntries())), null, (Composer)composer, (int)6, (int)4), (float)0.0f, (boolean)false, null, (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurface-0d7_KjU(), (long)0L, (float)0.0f, (long)0L, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1002238747, (boolean)true, (arg_0, arg_1, arg_2) -> SearchScreenKt.MobileSearchLayout$lambda$8(searchUiState, function13, function02, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), (Composer)composer, (int)6, (int)3072, (int)8122);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(579426500);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block30;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchScreenKt.MobileSearchLayout$lambda$9(searchUiState, (String)var1_1, (Function1)var2_2, (Function0)var3_3, function13, function02, function12, function0, function1, n, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchInputBar$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final Unit SearchInputBar$lambda$1$0(boolean it) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchInputBar$lambda$2$0(Function1 $onFocusChanged, FocusState it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1.isFocused());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-246121834, startOffset=10444, endOffset=10819)
    private static final Unit SearchInputBar$lambda$3$0$0(Function0 $onClearQuery, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-246121834, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:276)");
            }
            IconButtonKt.IconButton((Function0)function0, null, (boolean)false, null, null, null, ComposableSingletons$SearchScreenKt.INSTANCE.getLambda$-2117570248$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1908901653, startOffset=10966, endOffset=11473)
    private static final Unit SearchInputBar$lambda$3$0$1(boolean $hasActiveFilters, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            long l;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1908901653, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous>.<anonymous>.<anonymous> (SearchScreen.kt:288)");
            }
            ImageVector imageVector = FilterListKt.getFilterList((Icons.Filled)Icons.INSTANCE.getDefault());
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_filters(Res.string.INSTANCE), (Composer)$composer, (int)0);
            if (bl) {
                $composer.startReplaceGroup(-1572571796);
                long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
                l = l2;
            } else {
                $composer.startReplaceGroup(-1572469341);
                long l3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU();
                $composer.endReplaceGroup();
                l = l3;
            }
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, null, (long)l, (Composer)$composer, (int)0, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1001260206, startOffset=10154, endOffset=11515)
    private static final Unit SearchInputBar$lambda$3(String $query, boolean $showFilterButton, Function0 $onFilterClick, Function0 $onClearQuery, boolean $hasActiveFilters, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var1_1;
            void var3_3;
            String string2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1001260206, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchInputBar.<anonymous> (SearchScreen.kt:269)");
            }
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Horizontal $changed2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$changed2, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            AnimatedVisibilityKt.AnimatedVisibility((RowScope)rowScope, (((CharSequence)string2).length() > 0 ? 1 : 0) != 0, null, (EnterTransition)EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-246121834, (boolean)true, (arg_0, arg_1, arg_2) -> SearchScreenKt.SearchInputBar$lambda$3$0$0((Function0)var3_3, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)1600518, (int)18);
            if (var1_1 != false) {
                void var2_2;
                $composer.startReplaceGroup(1193717101);
                IconButtonKt.IconButton((Function0)var2_2, null, (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1908901653, (boolean)true, (arg_0, arg_1) -> SearchScreenKt.SearchInputBar$lambda$3$0$1($hasActiveFilters, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x180000, (int)62);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1194277364);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var5_5;
            var5_5.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchInputBar$lambda$4(String $query, Function1 $onQueryChange, Function0 $onClearQuery, boolean $showFilterButton, Modifier $modifier, boolean $hasActiveFilters, Function0 $onFilterClick, Function1 $onFocusChanged, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchScreenKt.SearchInputBar($query, (Function1<? super String, Unit>)var1_1, (Function0<Unit>)var2_2, (boolean)var3_3, $modifier, $hasActiveFilters, (Function0<Unit>)$onFilterClick, (Function1<? super Boolean, Unit>)$onFocusChanged, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchContent$lambda$1(SearchUiState $state, boolean $hasActiveSearch, Function1 $onAnimeClick, Function0 $onClearHistory, Function1 $onRemoveFromHistory, boolean $requestKeyboardFocus, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchScreenKt.SearchContent($state, (boolean)var1_1, (Function1<? super Anime, Unit>)var2_2, (Function0<Unit>)var3_3, (Function1<? super Integer, Unit>)$onRemoveFromHistory, $requestKeyboardFocus, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object AnimeResultsGrid$lambda$0$0$0(int n, Anime anime) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return "search_" + var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeResultsGrid$lambda$0$0(List $animes, Function1 $onAnimeClick, LazyGridScope $this$LazyVerticalGrid) {
        void var1_1;
        List list;
        void var3_3;
        List items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Function2 key$iv = SearchScreenKt::AnimeResultsGrid$lambda$0$0$0;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>((Function2)var3_3, items$iv){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>(items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1942245546, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onAnimeClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onAnimeClick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1942245546, startOffset=33345, endOffset=33387)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1942245546, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    Anime anime = (Anime)this.$items.get(it2);
                    $composer2.startReplaceGroup(-2066535270);
                    AnimeCardKt.AnimeCard((Anime)var3_5, (Function1<? super Anime, Unit>)this.$onAnimeClick$inlined, null, 0.0f, null, (Composer)$composer2, Anime.$stable | 0xE & var1_2 >> 6, 28);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeResultsGrid$lambda$1(List $animes, Function1 $onAnimeClick, boolean $requestKeyboardFocus, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchScreenKt.AnimeResultsGrid($animes, (Function1<? super Anime, Unit>)var1_1, (boolean)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object PopularAnimeSection$lambda$0$0$0$0(int n, Anime anime) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return "popular_" + var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PopularAnimeSection$lambda$0$0$0(List $animes, Function1 $onAnimeClick, LazyGridScope $this$LazyVerticalGrid) {
        void var1_1;
        List list;
        void var3_3;
        List items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        Function2 key$iv = SearchScreenKt::PopularAnimeSection$lambda$0$0$0$0;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>((Function2)var3_3, items$iv){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, null, (Function1)new Function1<Integer, Object>(items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-1942245546, (boolean)true, (Object)new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>(list, (Function1)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ Function1 $onAnimeClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$onAnimeClick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=-1942245546, startOffset=33345, endOffset=33387)
            private void invoke(LazyGridItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-1942245546, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    Anime anime = (Anime)this.$items.get(it2);
                    $composer2.startReplaceGroup(-588205104);
                    AnimeCardKt.AnimeCard((Anime)var3_5, (Function1<? super Anime, Unit>)this.$onAnimeClick$inlined, null, 0.0f, null, (Composer)$composer2, Anime.$stable | 0xE & var1_2 >> 6, 28);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PopularAnimeSection$lambda$1(List $animes, Function1 $onAnimeClick, boolean $requestKeyboardFocus, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchScreenKt.PopularAnimeSection($animes, (Function1<? super Anime, Unit>)var1_1, (boolean)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit EmptySearchMessage$lambda$0(int $$changed, Composer $composer, int $force) {
        int n;
        SearchScreenKt.EmptySearchMessage($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }
}

