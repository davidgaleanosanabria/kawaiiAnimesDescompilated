package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n\u001a\u00ad\u0001\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00050\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#2\b\b\u0002\u0010$\u001a\u00020%H\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010&\u001a(\u0010'\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u001bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006)²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"FOCUS_RETRIES", "", "FOCUS_RETRY_MS", "", "DesktopSearchScreen", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ResultsPane", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "searching", "", "loading", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "columns", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "focusedKey", "", "onFocus", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "onClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onRemoveFromHistory", "onClearHistory", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ZZLcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;ILandroidx/compose/foundation/lazy/grid/LazyGridState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "heroHint", "query", "KawaiiAnimesKMP:composeApp", "filterIndex", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "restoring"})
@SourceDebugExtension({"SMAP\nDesktopSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,338:1\n1047#2,6:339\n1047#2,6:345\n1047#2,6:351\n1047#2,6:357\n1047#2,6:363\n1047#2,6:369\n1047#2,6:375\n1047#2,6:381\n1047#2,6:389\n1047#2,6:395\n1047#2,6:401\n1047#2,6:407\n1047#2,6:413\n1047#2,6:482\n1047#2,6:488\n1047#2,6:494\n1047#2,6:532\n1047#2,6:538\n1047#2,6:544\n1047#2,6:550\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:574\n1047#2,6:580\n1047#2,6:586\n1047#2,6:596\n75#3:387\n75#3:388\n75#3:480\n70#4:419\n67#4,9:420\n77#4:454\n81#5,6:429\n88#5,6:444\n96#5:453\n81#5,6:510\n88#5,6:525\n96#5:594\n402#6,9:435\n411#6,3:450\n402#6,9:516\n411#6:531\n412#6,2:592\n1#7:455\n85#8:456\n117#8,2:457\n85#8:459\n117#8,2:460\n85#8:465\n117#8,2:466\n85#8:468\n117#8,2:469\n78#9:462\n111#9,2:463\n363#10,7:471\n296#10,2:478\n142#11:481\n87#12:500\n84#12,9:501\n94#12:595\n*S KotlinDebug\n*F\n+ 1 DesktopSearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt\n*L\n55#1:339,6\n57#1:345,6\n58#1:351,6\n59#1:357,6\n60#1:363,6\n61#1:369,6\n65#1:375,6\n69#1:381,6\n74#1:389,6\n75#1:395,6\n78#1:401,6\n79#1:407,6\n109#1:413,6\n161#1:482,6\n168#1:488,6\n226#1:494,6\n245#1:532,6\n246#1:538,6\n247#1:544,6\n249#1:550,6\n250#1:556,6\n255#1:562,6\n260#1:568,6\n273#1:574,6\n277#1:580,6\n278#1:586,6\n288#1:596,6\n70#1:387\n71#1:388\n158#1:480\n308#1:419\n308#1:420,9\n308#1:454\n308#1:429,6\n308#1:444,6\n308#1:453\n222#1:510,6\n222#1:525,6\n222#1:594\n308#1:435,9\n308#1:450,3\n222#1:516,9\n222#1:531\n222#1:592,2\n57#1:456\n57#1:457,2\n58#1:459\n58#1:460,2\n60#1:465\n60#1:466,2\n61#1:468\n61#1:469,2\n59#1:462\n59#1:463,2\n105#1:471,7\n277#1:478,2\n158#1:481\n222#1:500\n222#1:501,9\n222#1:595\n*E\n"})
public final class DesktopSearchScreenKt {
    private static final int FOCUS_RETRIES = 12;
    private static final long FOCUS_RETRY_MS = 40;

    private static final Unit DesktopSearchScreen$lambda$27(SearchUiState $state, SearchActions $actions, int $$changed, Composer $composer, int $force) {
        DesktopSearchScreen($state, $actions, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ResultsPane$lambda$1(SearchContent $content, boolean $searching, boolean $loading, SearchZone $zone, int $columns, LazyGridState $gridState, String $focusedKey, Function1 $onFocus, Function1 $onClick, Function1 $onRemoveFromHistory, Function0 $onClearHistory, Modifier $modifier, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        ResultsPane($content, $searching, $loading, $zone, $columns, $gridState, $focusedKey, $onFocus, $onClick, $onRemoveFromHistory, $onClearHistory, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1662241086, startOffset = 2272, endOffset = 12743)
    @Composable
    public static final void DesktopSearchScreen(SearchUiState state, SearchActions actions, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        SearchZone zone;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer $composer2 = $composer.startRestartGroup(1662241086);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(actions) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1662241086, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreen (DesktopSearchScreen.kt:53)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SearchMemoryKt.getDefaultSearchMemory().get();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SavedSearch saved = (SavedSearch) obj;
            String query = state.getActiveFilters().getQuery();
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                if (saved != null) {
                    zone = saved.getZone();
                    if (zone == null) {
                        zone = SearchZone.Field;
                    }
                } else {
                    zone = SearchZone.Field;
                }
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(zone, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState zone$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(saved != null ? saved.getFocusKey() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState focusedKey$delegate = (MutableState) obj3;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotIntStateKt.mutableIntStateOf(saved != null ? saved.getFilterIndex() : 0);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            MutableIntState filterIndex$delegate = (MutableIntState) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            MutableState picker$delegate = (MutableState) obj5;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((saved != null ? saved.getFocusKey() : null) != null), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            MutableState restoring$delegate = (MutableState) obj6;
            FilterOptions filters = state.getActiveFilters();
            boolean searching = (!StringsKt.isBlank(query)) || filters.getHasActiveFilters();
            boolean invalid$iv = $composer2.changed(state.getResults()) | $composer2.changed(state.getSearchHistory()) | $composer2.changed(state.getPopular()) | $composer2.changed(searching);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SearchItems.INSTANCE.from(state.getResults(), state.getSearchHistory(), state.getPopular(), searching);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            SearchContent content = (SearchContent) obj7;
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv8 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = objRememberedValue;
            }
            FocusRequester searchFocus = (FocusRequester) obj8;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            CompositionLocal this_$iv2 = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail = (Function0) $composer2.consume(this_$iv2);
            FilterCursor filterCursor = FilterCursor.INSTANCE;
            int filterCount = FilterCursor.count(filters);
            Integer numValueOf = Integer.valueOf(filterCount);
            boolean invalid$iv2 = $composer2.changed(filterCount);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$1$1(filterCount, filterIndex$delegate, null);
                numValueOf = numValueOf;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2) obj9, $composer2, 0);
            SearchContent searchContent = content;
            boolean invalid$iv3 = $composer2.changedInstance(content);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$2$1(content, focusedKey$delegate, null);
                searchContent = searchContent;
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv9;
            }
            EffectsKt.LaunchedEffect(searchContent, (Function2) obj10, $composer2, SearchContent.$stable);
            SearchZone searchZoneDesktopSearchScreen$lambda$2 = DesktopSearchScreen$lambda$2(zone$delegate);
            Object it$iv10 = DesktopSearchScreen$lambda$5(focusedKey$delegate);
            Integer numValueOf2 = Integer.valueOf(DesktopSearchScreen$lambda$8(filterIndex$delegate));
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$3$1(zone$delegate, focusedKey$delegate, filterIndex$delegate, null);
                searchZoneDesktopSearchScreen$lambda$2 = searchZoneDesktopSearchScreen$lambda$2;
                it$iv10 = it$iv10;
                numValueOf2 = numValueOf2;
                $composer2.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv11;
            }
            EffectsKt.LaunchedEffect(searchZoneDesktopSearchScreen$lambda$2, it$iv10, numValueOf2, (Function2) obj11, $composer2, 0);
            SearchZone searchZoneDesktopSearchScreen$lambda$3 = DesktopSearchScreen$lambda$2(zone$delegate);
            boolean invalid$iv4 = $composer2.changedInstance(focusManager);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$4$1(focusManager, zone$delegate, searchFocus, null);
                searchZoneDesktopSearchScreen$lambda$3 = searchZoneDesktopSearchScreen$lambda$3;
                $composer2.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv12;
            }
            EffectsKt.LaunchedEffect(searchZoneDesktopSearchScreen$lambda$3, (Function2) obj12, $composer2, 0);
            boolean invalid$iv5 = (($dirty & 112) == 32) | $composer2.changedInstance(filters);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = (v3) -> {
                    return DesktopSearchScreen$lambda$23$0(r0, r1, r2, v3);
                };
                $composer2.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv13;
            }
            Function1 pick = (Function1) obj13;
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1719563628, true, (v17, v18, v19) -> {
                return DesktopSearchScreen$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, v17, v18, v19);
            }, $composer2, 54), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopSearchScreen$lambda$27(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchZone DesktopSearchScreen$lambda$2(MutableState<SearchZone> mutableState) {
        return (SearchZone) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DesktopSearchScreen$lambda$5(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopSearchScreen$lambda$8(MutableIntState $filterIndex$delegate) {
        return ((IntState) $filterIndex$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PickerState DesktopSearchScreen$lambda$11(MutableState<PickerState> mutableState) {
        return (PickerState) ((State) mutableState).getValue();
    }

    private static final void DesktopSearchScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopSearchScreen$setQuery(SearchActions $actions, String value) {
        if (value.length() == 0) {
            $actions.getOnClearQuery().invoke();
        } else {
            $actions.getOnQuery().invoke(value);
        }
    }

    private static /* synthetic */ void DesktopSearchScreen$startField$default$7c40fec5(String str, SearchActions searchActions, MutableState mutableState, String str2, int i) {
        if ((i & 8) != 0) {
            str2 = "";
        }
        DesktopSearchScreen$startField(str, searchActions, mutableState, str2);
    }

    private static final void DesktopSearchScreen$startField(String query, SearchActions $actions, MutableState<SearchZone> mutableState, String initial) {
        if (initial.length() > 0) {
            DesktopSearchScreen$setQuery($actions, query + initial);
        }
        mutableState.setValue(SearchZone.Field);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopSearchScreen$toResults(SearchContent content, MutableState<SearchZone> mutableState) {
        if (!(!content.getItems().isEmpty())) {
            return;
        }
        mutableState.setValue(SearchZone.Results);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DesktopSearchScreen$openPicker(FilterOptions filters, MutableState<PickerState> mutableState, FilterKind kind) throws NoWhenBranchMatchedException {
        int i;
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        Set<String> setSelectedIds = SearchFilters.selectedIds(kind, filters);
        SearchFilters searchFilters2 = SearchFilters.INSTANCE;
        int index$iv = 0;
        for (FilterOption it : SearchFilters.options(kind)) {
            if (setSelectedIds.contains(it.getId())) {
                i = index$iv;
                int cursor = RangesKt.coerceAtLeast(i, 0);
                mutableState.setValue(new PickerState(kind, cursor));
            }
            index$iv++;
        }
        i = -1;
        int cursor2 = RangesKt.coerceAtLeast(i, 0);
        mutableState.setValue(new PickerState(kind, cursor2));
    }

    private static final Unit DesktopSearchScreen$lambda$23$0(SearchActions $actions, FilterOptions $filters, MutableState $picker$delegate, int index) {
        PickerState current = DesktopSearchScreen$lambda$11($picker$delegate);
        if (current == null) {
            return Unit.INSTANCE;
        }
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        FilterOption option = (FilterOption) CollectionsKt.getOrNull(SearchFilters.options(current.getKind()), index);
        if (option == null) {
            return Unit.INSTANCE;
        }
        $actions.getOnFilters().invoke(SearchFilters.INSTANCE.toggle(current.getKind(), $filters, option.getId()));
        $picker$delegate.setValue(current.getKind().getMulti() ? PickerState.copy$default$58cd2275(current, null, index, 1) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DesktopSearchScreen$activateFilter(SearchActions $actions, MutableIntState filterIndex$delegate, FilterOptions filters, MutableState<PickerState> mutableState) throws NoWhenBranchMatchedException {
        FilterCursor filterCursor = FilterCursor.INSTANCE;
        if (FilterCursor.isClear(DesktopSearchScreen$lambda$8(filterIndex$delegate))) {
            $actions.getOnClearFilters().invoke();
            filterIndex$delegate.setIntValue(0);
            return;
        }
        FilterCursor filterCursor2 = FilterCursor.INSTANCE;
        FilterKind p0 = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
        if (p0 != null) {
            DesktopSearchScreen$openPicker(filters, mutableState, p0);
        }
    }

    private static final void DesktopSearchScreen$clearFocusedFilter(MutableIntState filterIndex$delegate, SearchActions $actions, FilterOptions filters) {
        FilterCursor filterCursor = FilterCursor.INSTANCE;
        FilterKind it = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
        if (it != null) {
            Function1<FilterOptions, Unit> onFilters = $actions.getOnFilters();
            SearchFilters searchFilters = SearchFilters.INSTANCE;
            onFilters.invoke(SearchFilters.clear(it, filters));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopSearchScreen$removeFromHistory(SearchContent content, SearchActions $actions, MutableState<String> mutableState, SearchItem item) {
        SearchItems searchItems = SearchItems.INSTANCE;
        mutableState.setValue(SearchItems.neighbourAfterRemoval(content.getItems(), item.getKey()));
        $actions.getOnRemoveFromHistory().invoke(Integer.valueOf(item.getId()));
    }

    private static final void DesktopSearchScreen$openAnime(SearchActions $actions, MutableState<String> mutableState, SearchItem item) {
        mutableState.setValue(item.getKey());
        $actions.getOnAnimeClick().invoke(item.getAnime());
    }

    private static final void DesktopSearchScreen$handlePicker(Function1<? super Integer, Unit> function1, SearchActions $actions, FilterOptions filters, MutableState<PickerState> mutableState, Object event) {
        PickerState current = DesktopSearchScreen$lambda$11(mutableState);
        if (current == null) {
            return;
        }
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        int size = SearchFilters.options(current.getKind()).size();
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                    if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
                            function1.invoke(Integer.valueOf(current.getCursor()));
                            return;
                        }
                        if (Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                            Function1<FilterOptions, Unit> onFilters = $actions.getOnFilters();
                            SearchFilters searchFilters2 = SearchFilters.INSTANCE;
                            onFilters.invoke(SearchFilters.clear(current.getKind(), filters));
                            if (current.getKind().getMulti()) {
                                return;
                            }
                            mutableState.setValue(null);
                            return;
                        }
                        if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                            return;
                        }
                        mutableState.setValue(null);
                        return;
                    }
                    mutableState.setValue(PickerState.copy$default$58cd2275(current, null, size - 1, 1));
                    return;
                }
                mutableState.setValue(PickerState.copy$default$58cd2275(current, null, 0, 1));
                return;
            }
            mutableState.setValue(current.move(1, size));
            return;
        }
        mutableState.setValue(current.move(-1, size));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1719563628, startOffset = 6472, endOffset = 12741)
    @Composable
    private static final Unit DesktopSearchScreen$lambda$26(final SearchContent $content, SavedSearch $saved, LazyGridState $gridState, final Function1 $pick, final SearchActions $actions, final FilterOptions $filters, final Function0 $leaveToRail, final int $filterCount, final String $query, final MutableState $focusedKey$delegate, MutableState $restoring$delegate, final MutableState $zone$delegate, final MutableState $picker$delegate, final MutableIntState $filterIndex$delegate, boolean $searching, SearchUiState $state, FocusRequester $searchFocus, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Set<String> setEmptySet;
        Object obj14;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1719563628, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreen.<anonymous> (DesktopSearchScreen.kt:156)");
            }
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            final int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            int revealMargin = ((Density) $composer.consume(this_$iv)).roundToPx-0680j_4(Dp.constructor-impl(28.0f));
            final int focusedIndex = RangesKt.coerceAtLeast($content.indexOf(DesktopSearchScreen$lambda$5($focusedKey$delegate)), 0);
            Object it$iv = Boolean.valueOf(!$content.getItems().isEmpty());
            Integer numValueOf = Integer.valueOf(columns);
            boolean invalid$iv = $composer.changedInstance($content) | $composer.changedInstance($saved) | $composer.changed($gridState) | $composer.changed(columns);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$5$1$1($content, $saved, $gridState, columns, $restoring$delegate, null);
                it$iv = it$iv;
                numValueOf = numValueOf;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv2;
            }
            EffectsKt.LaunchedEffect(it$iv, numValueOf, (Function2) obj, $composer, 0);
            Object it$iv3 = DesktopSearchScreen$lambda$5($focusedKey$delegate);
            Integer numValueOf2 = Integer.valueOf(columns);
            SearchZone searchZoneDesktopSearchScreen$lambda$2 = DesktopSearchScreen$lambda$2($zone$delegate);
            boolean invalid$iv2 = $composer.changedInstance($content) | $composer.changed(focusedIndex) | $composer.changed(columns) | $composer.changed($gridState) | $composer.changed(revealMargin);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new DesktopSearchScreenKt$DesktopSearchScreen$5$2$1($content, focusedIndex, columns, $gridState, revealMargin, $restoring$delegate, $zone$delegate, null);
                it$iv3 = it$iv3;
                numValueOf2 = numValueOf2;
                searchZoneDesktopSearchScreen$lambda$2 = searchZoneDesktopSearchScreen$lambda$2;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv4;
            }
            EffectsKt.LaunchedEffect(it$iv3, numValueOf2, searchZoneDesktopSearchScreen$lambda$2, (Function2) obj2, $composer, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            PickerState pickerStateDesktopSearchScreen$lambda$11 = DesktopSearchScreen$lambda$11($picker$delegate);
            boolean z = DesktopSearchScreen$lambda$2($zone$delegate) != SearchZone.Field;
            int i = PickerState.$stable;
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(modifierFillMaxSize$default, pickerStateDesktopSearchScreen$lambda$11, z, $composer, 6, 0);
            boolean invalid$iv3 = $composer.changed($pick) | $composer.changed($actions) | $composer.changedInstance($filters) | $composer.changed($leaveToRail) | $composer.changed($filterCount) | $composer.changedInstance($content) | $composer.changed($query) | $composer.changed(focusedIndex) | $composer.changed(columns);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt$DesktopSearchScreen$5$3$1

                    /* JADX INFO: compiled from: DesktopSearchScreen.kt */
                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$5$3$1$WhenMappings.class */
                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[SearchZone.values().length];
                            try {
                                iArr[SearchZone.Field.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[SearchZone.Filters.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[SearchZone.Results.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1745invokeZmokQxo(Object event) throws NoWhenBranchMatchedException {
                        boolean zAccess$DesktopSearchScreen$lambda$26$handleResults;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (DesktopSearchScreenKt.DesktopSearchScreen$lambda$11($picker$delegate) == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[DesktopSearchScreenKt.DesktopSearchScreen$lambda$2($zone$delegate).ordinal()]) {
                                case 1:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = false;
                                    break;
                                case 2:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleFilters($leaveToRail, $filterCount, $filterIndex$delegate, $content, $zone$delegate, $actions, $filters, $picker$delegate, $query, event);
                                    break;
                                case 3:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleResults($content, focusedIndex, columns, $leaveToRail, $query, $actions, $zone$delegate, $focusedKey$delegate, event);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            return Boolean.valueOf(zAccess$DesktopSearchScreen$lambda$26$handleResults);
                        }
                        DesktopSearchScreenKt.access$DesktopSearchScreen$handlePicker($pick, $actions, $filters, $picker$delegate, event);
                        return Boolean.TRUE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) throws NoWhenBranchMatchedException {
                        boolean zAccess$DesktopSearchScreen$lambda$26$handleResults;
                        Object obj15 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj15, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj15), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            zAccess$DesktopSearchScreen$lambda$26$handleResults = false;
                        } else if (DesktopSearchScreenKt.DesktopSearchScreen$lambda$11($picker$delegate) == null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[DesktopSearchScreenKt.DesktopSearchScreen$lambda$2($zone$delegate).ordinal()]) {
                                case 1:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = false;
                                    break;
                                case 2:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleFilters($leaveToRail, $filterCount, $filterIndex$delegate, $content, $zone$delegate, $actions, $filters, $picker$delegate, $query, obj15);
                                    break;
                                case 3:
                                    zAccess$DesktopSearchScreen$lambda$26$handleResults = DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleResults($content, focusedIndex, columns, $leaveToRail, $query, $actions, $zone$delegate, $focusedKey$delegate, obj15);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            DesktopSearchScreenKt.access$DesktopSearchScreen$handlePicker($pick, $actions, $filters, $picker$delegate, obj15);
                            zAccess$DesktopSearchScreen$lambda$26$handleResults = true;
                        }
                        return Boolean.valueOf(zAccess$DesktopSearchScreen$lambda$26$handleResults);
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv5;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (Function1) obj3);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope $this$DesktopSearchScreen_u24lambda_u2426_u245 = ColumnScopeInstance.INSTANCE;
            String str2 = $query;
            boolean loading = $state.getLoading();
            if (!$searching) {
                str = "Escribe un nombre o combina filtros";
            } else if (loading && $content.getItems().isEmpty()) {
                str = "Buscando…";
            } else if ($content.getItems().isEmpty()) {
                str = "Sin resultados";
            } else {
                int size = $content.getItems().size();
                String str3 = size == 1 ? "resultado" : "resultados";
                str = StringsKt.isBlank($query) ? size + " " + str3 + " con tus filtros" : size + " " + str3 + " para “" + StringsKt.trim($query).toString() + "”";
            }
            boolean z2 = DesktopSearchScreen$lambda$2($zone$delegate) == SearchZone.Field;
            FocusRequester focusRequester = $searchFocus;
            boolean invalid$iv4 = $composer.changed($query) | $composer.changed($actions) | $composer.changedInstance($content);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv4 = () -> {
                    return DesktopSearchScreen$lambda$26$5$0$0(r0, r1, r2, r3);
                };
                str2 = str2;
                str = str;
                z2 = z2;
                focusRequester = focusRequester;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv6;
            }
            Function0 function0 = (Function0) obj4;
            Object it$iv7 = $composer.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                String str4 = str2;
                Object value$iv5 = () -> {
                    return DesktopSearchScreen$lambda$26$5$1$0(r0);
                };
                str2 = str4;
                str = str;
                z2 = z2;
                focusRequester = focusRequester;
                function0 = function0;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv7;
            }
            Function0 function1 = (Function0) obj5;
            boolean invalid$iv5 = $composer.changedInstance($content);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                String str5 = str2;
                Object value$iv6 = (KFunction) new DesktopSearchScreenKt$DesktopSearchScreen$5$4$3$1($content, $zone$delegate);
                str2 = str5;
                str = str;
                z2 = z2;
                focusRequester = focusRequester;
                function0 = function0;
                function1 = function1;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv8;
            }
            FieldKeys fieldKeys = new FieldKeys(function0, function1, (KFunction) obj6);
            boolean invalid$iv6 = $composer.changed($actions);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                String str6 = str2;
                Object value$iv7 = (KFunction) new DesktopSearchScreenKt$DesktopSearchScreen$5$4$4$1($actions);
                str2 = str6;
                str = str;
                z2 = z2;
                focusRequester = focusRequester;
                fieldKeys = fieldKeys;
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv9;
            }
            Function1 function2 = (KFunction) obj7;
            Object it$iv10 = $composer.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                String str7 = str2;
                Object value$iv8 = (v1) -> {
                    return DesktopSearchScreen$lambda$26$5$4$0(r0, v1);
                };
                str2 = str7;
                str = str;
                z2 = z2;
                focusRequester = focusRequester;
                fieldKeys = fieldKeys;
                function2 = function2;
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv10;
            }
            int i2 = FieldKeys.$stable;
            SearchHeroKt.SearchHero(str2, str, z2, focusRequester, fieldKeys, function2, (Function1) obj8, null, $composer, 1575936, 128);
            Integer numValueOf3 = Integer.valueOf(DesktopSearchScreen$lambda$8($filterIndex$delegate));
            numValueOf3.intValue();
            FilterOptions filterOptions = $filters;
            Integer num = Boolean.valueOf(DesktopSearchScreen$lambda$2($zone$delegate) == SearchZone.Filters).booleanValue() ? numValueOf3 : null;
            boolean invalid$iv7 = $composer.changedInstance($filters);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (v4) -> {
                    return DesktopSearchScreen$lambda$26$5$6$0(r0, r1, r2, r3, v4);
                };
                filterOptions = filterOptions;
                num = num;
                $composer.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv11;
            }
            Function1 function3 = (Function1) obj9;
            boolean invalid$iv8 = $composer.changed($actions);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv12 == Composer.Companion.getEmpty()) {
                FilterOptions filterOptions2 = filterOptions;
                Object it$iv13 = () -> {
                    return DesktopSearchScreen$lambda$26$5$7$0(r0, r1);
                };
                filterOptions = filterOptions2;
                num = num;
                function3 = function3;
                $composer.updateRememberedValue(it$iv13);
                obj10 = it$iv13;
            } else {
                obj10 = it$iv12;
            }
            SearchFilterRowKt.SearchFilterRow(filterOptions, num, function3, (Function0) obj10, null, $composer, FilterOptions.$stable, 16);
            SearchContent searchContent = $content;
            boolean z3 = $searching;
            boolean loading2 = $state.getLoading();
            SearchZone searchZoneDesktopSearchScreen$lambda$3 = DesktopSearchScreen$lambda$2($zone$delegate);
            int i3 = columns;
            LazyGridState lazyGridState = $gridState;
            String strDesktopSearchScreen$lambda$5 = DesktopSearchScreen$lambda$5($focusedKey$delegate);
            Object it$iv14 = $composer.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (v2) -> {
                    return DesktopSearchScreen$lambda$26$5$8$0(r0, r1, v2);
                };
                searchContent = searchContent;
                z3 = z3;
                loading2 = loading2;
                searchZoneDesktopSearchScreen$lambda$3 = searchZoneDesktopSearchScreen$lambda$3;
                i3 = i3;
                lazyGridState = lazyGridState;
                strDesktopSearchScreen$lambda$5 = strDesktopSearchScreen$lambda$5;
                $composer.updateRememberedValue(value$iv10);
                obj11 = value$iv10;
            } else {
                obj11 = it$iv14;
            }
            Function1 function4 = (Function1) obj11;
            boolean invalid$iv9 = $composer.changedInstance($content) | $composer.changed($actions);
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv15 == Composer.Companion.getEmpty()) {
                SearchContent searchContent2 = searchContent;
                Object value$iv11 = (v3) -> {
                    return DesktopSearchScreen$lambda$26$5$9$0(r0, r1, r2, v3);
                };
                searchContent = searchContent2;
                z3 = z3;
                loading2 = loading2;
                searchZoneDesktopSearchScreen$lambda$3 = searchZoneDesktopSearchScreen$lambda$3;
                i3 = i3;
                lazyGridState = lazyGridState;
                strDesktopSearchScreen$lambda$5 = strDesktopSearchScreen$lambda$5;
                function4 = function4;
                $composer.updateRememberedValue(value$iv11);
                obj12 = value$iv11;
            } else {
                obj12 = it$iv15;
            }
            Function1 function5 = (Function1) obj12;
            boolean invalid$iv10 = $composer.changedInstance($content) | $composer.changed($actions);
            Object it$iv16 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv16 == Composer.Companion.getEmpty()) {
                SearchContent searchContent3 = searchContent;
                Object value$iv12 = (KFunction) new DesktopSearchScreenKt$DesktopSearchScreen$5$4$11$1($content, $actions, $focusedKey$delegate);
                searchContent = searchContent3;
                z3 = z3;
                loading2 = loading2;
                searchZoneDesktopSearchScreen$lambda$3 = searchZoneDesktopSearchScreen$lambda$3;
                i3 = i3;
                lazyGridState = lazyGridState;
                strDesktopSearchScreen$lambda$5 = strDesktopSearchScreen$lambda$5;
                function4 = function4;
                function5 = function5;
                $composer.updateRememberedValue(value$iv12);
                obj13 = value$iv12;
            } else {
                obj13 = it$iv16;
            }
            Function0<Unit> onClearHistory = $actions.getOnClearHistory();
            Modifier modifierWeight$default = ColumnScope.weight$default($this$DesktopSearchScreen_u24lambda_u2426_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
            int i4 = SearchContent.$stable;
            ResultsPane(searchContent, z3, loading2, searchZoneDesktopSearchScreen$lambda$3, i3, lazyGridState, strDesktopSearchScreen$lambda$5, function4, function5, (KFunction) obj13, onClearHistory, modifierWeight$default, $composer, User32.WS_CAPTION, 0, 0);
            $composer.endNode();
            PickerState pickerStateDesktopSearchScreen$lambda$12 = DesktopSearchScreen$lambda$11($picker$delegate);
            PickerState it = DesktopSearchScreen$lambda$11($picker$delegate);
            if (it != null) {
                SearchFilters searchFilters = SearchFilters.INSTANCE;
                pickerStateDesktopSearchScreen$lambda$12 = pickerStateDesktopSearchScreen$lambda$12;
                setEmptySet = SearchFilters.selectedIds(it.getKind(), $filters);
            } else {
                setEmptySet = null;
            }
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            Function1 function6 = $pick;
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                PickerState pickerState = pickerStateDesktopSearchScreen$lambda$12;
                Object value$iv13 = () -> {
                    return DesktopSearchScreen$lambda$26$7$0(r0);
                };
                pickerStateDesktopSearchScreen$lambda$12 = pickerState;
                setEmptySet = setEmptySet;
                function6 = function6;
                $composer.updateRememberedValue(value$iv13);
                obj14 = value$iv13;
            } else {
                obj14 = objRememberedValue;
            }
            int i5 = PickerState.$stable;
            SearchFilterPickerKt.SearchFilterPicker(pickerStateDesktopSearchScreen$lambda$12, setEmptySet, function6, (Function0) obj14, $composer, 3072);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DesktopSearchScreen$lambda$26$moveInGrid(SearchContent content, int focusedIndex, int columns, MutableState<SearchZone> mutableState, MutableState<String> mutableState2, SearchMove move) throws NoWhenBranchMatchedException {
        SearchNav searchNav = SearchNav.INSTANCE;
        Integer target = SearchNav.next(content, focusedIndex, move, columns);
        if (target != null) {
            SearchItem it = (SearchItem) CollectionsKt.getOrNull(content.getItems(), target.intValue());
            if (it == null) {
                return;
            }
            mutableState2.setValue(it.getKey());
            return;
        }
        mutableState.setValue(SearchZone.Filters);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean DesktopSearchScreen$lambda$26$handleResults(SearchContent content, int focusedIndex, int columns, Function0<Unit> function0, String query, SearchActions $actions, MutableState<SearchZone> mutableState, MutableState<String> mutableState2, Object event) throws NoWhenBranchMatchedException {
        SearchItem item = (SearchItem) CollectionsKt.getOrNull(content.getItems(), focusedIndex);
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            SearchNav searchNav = SearchNav.INSTANCE;
            if (SearchNav.isFirstColumn(content, focusedIndex, columns)) {
                function0.invoke();
                return true;
            }
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.Left);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (!Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                if (item != null) {
                                    DesktopSearchScreen$openAnime($actions, mutableState2, item);
                                    return true;
                                }
                                return true;
                            }
                            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                if (Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                                    if (query.length() > 0) {
                                        DesktopSearchScreen$setQuery($actions, StringsKt.dropLast(query, 1));
                                        return true;
                                    }
                                    mutableState.setValue(SearchZone.Field);
                                    return true;
                                }
                                if (!Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ())) {
                                    Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
                                    if (chM943typedCharacterZmokQxo == null) {
                                        return false;
                                    }
                                    char typed = chM943typedCharacterZmokQxo.charValue();
                                    DesktopSearchScreen$startField(query, $actions, mutableState, String.valueOf(typed));
                                    return true;
                                }
                                SearchSection searchSectionSectionAt = content.sectionAt(focusedIndex);
                                if ((searchSectionSectionAt != null ? searchSectionSectionAt.getKind() : null) == SectionKind.History) {
                                    if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event)) {
                                        $actions.getOnClearHistory().invoke();
                                        return true;
                                    }
                                    if (item != null) {
                                        DesktopSearchScreen$removeFromHistory(content, $actions, mutableState2, item);
                                        return true;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            mutableState.setValue(SearchZone.Field);
                            return true;
                        }
                        DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.End);
                        return true;
                    }
                    DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.Home);
                    return true;
                }
                DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.Up);
                return true;
            }
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.Down);
            return true;
        }
        DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, mutableState, mutableState2, SearchMove.Right);
        return true;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$0$0(String $query, SearchActions $actions, SearchContent $content, MutableState $zone$delegate) {
        if ($query.length() > 0) {
            DesktopSearchScreen$setQuery($actions, "");
        } else {
            DesktopSearchScreen$toResults($content, $zone$delegate);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$1$0(MutableState $zone$delegate) {
        $zone$delegate.setValue(SearchZone.Filters);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$4$0(MutableState $zone$delegate, boolean it) {
        if (it) {
            $zone$delegate.setValue(SearchZone.Field);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopSearchScreen$lambda$26$5$6$0(MutableState $zone$delegate, MutableIntState $filterIndex$delegate, FilterOptions $filters, MutableState $picker$delegate, FilterKind kind) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kind, "kind");
        $zone$delegate.setValue(SearchZone.Filters);
        $filterIndex$delegate.setIntValue(kind.ordinal());
        DesktopSearchScreen$openPicker($filters, $picker$delegate, kind);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$7$0(SearchActions $actions, MutableIntState $filterIndex$delegate) {
        $actions.getOnClearFilters().invoke();
        $filterIndex$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$8$0(MutableState $zone$delegate, MutableState $focusedKey$delegate, SearchItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $zone$delegate.setValue(SearchZone.Results);
        $focusedKey$delegate.setValue(it.getKey());
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$9$0(SearchContent $content, SearchActions $actions, MutableState $focusedKey$delegate, Anime anime) {
        Object obj;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Iterator<T> it = $content.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (((SearchItem) element$iv).getId() == anime.getId()) {
                obj = element$iv;
                break;
            }
        }
        SearchItem p0 = (SearchItem) obj;
        if (p0 != null) {
            DesktopSearchScreen$openAnime($actions, $focusedKey$delegate, p0);
        } else {
            $actions.getOnAnimeClick().invoke(anime);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$7$0(MutableState $picker$delegate) {
        $picker$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:108:0x025d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0271  */
    /* JADX WARN: Code duplicated, block: B:112:0x027d  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:121:0x030d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0373  */
    /* JADX WARN: Code duplicated, block: B:128:0x0399  */
    /* JADX WARN: Code duplicated, block: B:130:0x039d  */
    /* JADX WARN: Code duplicated, block: B:131:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:135:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:138:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x041e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d3  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1960965770, startOffset = 12765, endOffset = 13866)
    @Composable
    private static final void ResultsPane(SearchContent content, boolean searching, boolean loading, SearchZone zone, int columns, LazyGridState gridState, String focusedKey, Function1<? super SearchItem, Unit> function1, Function1<? super Anime, Unit> function2, Function1<? super SearchItem, Unit> function3, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int $changed1, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        boolean z2;
        boolean z3;
        Composer $composer2 = $composer.startRestartGroup(-1960965770);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(content) : $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(searching) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(loading) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(zone.ordinal()) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(columns) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(gridState) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(focusedKey) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2048) == 0) {
            if (($changed1 & 48) == 0) {
                i2 = $dirty1;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 306783379) == 306783378 || ($dirty1 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2048) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1960965770, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.search.ResultsPane (DesktopSearchScreen.kt:306)");
                }
                Modifier modifier$iv = modifier;
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                if (content.getItems().isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (searching || !loading) {
                        if (!searching) {
                            $composer2.startReplaceGroup(1244770843);
                            SearchResultsSectionKt.SearchMessage("Escribe para buscar animes", false, $composer2, 6, 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1244768454);
                            SearchResultsSectionKt.SearchMessage("Ningún anime coincide con tu búsqueda", false, $composer2, 6, 2);
                            $composer2.endReplaceGroup();
                        }
                    } else {
                        $composer2.startReplaceGroup(1244766545);
                        SearchResultsSectionKt.SearchMessage("", true, $composer2, 54, 0);
                        $composer2.endReplaceGroup();
                    }
                } else {
                    $composer2.startReplaceGroup(1244752556);
                    if (zone == SearchZone.Results) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    SearchResultsSectionKt.SearchGrid(content, columns, gridState, focusedKey, z3, function1, function2, function3, function0, null, $composer2, SearchContent.$stable | (14 & $dirty) | (112 & ($dirty >> 9)) | (896 & ($dirty >> 9)) | (7168 & ($dirty >> 9)) | (458752 & ($dirty >> 6)) | (3670016 & ($dirty >> 6)) | (29360128 & ($dirty >> 6)) | (234881024 & ($dirty1 << 24)), 512);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v15, v16) -> {
                    return ResultsPane$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v15, v16);
                });
            }
        }
        i2 = $dirty1;
        i3 = 48;
        $dirty1 = i2 | i3;
        if (($dirty & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2048) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1960965770, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.search.ResultsPane (DesktopSearchScreen.kt:306)");
            }
            Modifier modifier$iv2 = modifier;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            if (content.getItems().isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (searching) {
                    if (!searching) {
                        $composer2.startReplaceGroup(1244770843);
                        SearchResultsSectionKt.SearchMessage("Escribe para buscar animes", false, $composer2, 6, 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1244768454);
                        SearchResultsSectionKt.SearchMessage("Ningún anime coincide con tu búsqueda", false, $composer2, 6, 2);
                        $composer2.endReplaceGroup();
                    }
                } else if (!searching) {
                    $composer2.startReplaceGroup(1244770843);
                    SearchResultsSectionKt.SearchMessage("Escribe para buscar animes", false, $composer2, 6, 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1244768454);
                    SearchResultsSectionKt.SearchMessage("Ningún anime coincide con tu búsqueda", false, $composer2, 6, 2);
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer2.startReplaceGroup(1244752556);
                if (zone == SearchZone.Results) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                SearchResultsSectionKt.SearchGrid(content, columns, gridState, focusedKey, z3, function1, function2, function3, function0, null, $composer2, SearchContent.$stable | (14 & $dirty) | (112 & ($dirty >> 9)) | (896 & ($dirty >> 9)) | (7168 & ($dirty >> 9)) | (458752 & ($dirty >> 6)) | (3670016 & ($dirty >> 6)) | (29360128 & ($dirty >> 6)) | (234881024 & ($dirty1 << 24)), 512);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v15, v16) -> {
                return ResultsPane$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v15, v16);
            });
        }
    }

    private static final String heroHint(boolean searching, boolean loading, SearchContent content, String query) {
        if (!searching) {
            return "Escribe un nombre o combina filtros";
        }
        if (loading && content.getItems().isEmpty()) {
            return "Buscando…";
        }
        if (content.getItems().isEmpty()) {
            return "Sin resultados";
        }
        int count = content.getItems().size();
        String noun = count == 1 ? "resultado" : "resultados";
        return StringsKt.isBlank(query) ? count + " " + noun + " con tus filtros" : count + " " + noun + " para “" + StringsKt.trim(query).toString() + "”";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean DesktopSearchScreen$lambda$26$handleFilters(Function0<Unit> function0, int filterCount, MutableIntState filterIndex$delegate, SearchContent content, MutableState<SearchZone> mutableState, SearchActions $actions, FilterOptions filters, MutableState<PickerState> mutableState2, String query, Object event) throws NoWhenBranchMatchedException {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopSearchScreen$lambda$8(filterIndex$delegate) == 0) {
                function0.invoke();
                return true;
            }
            filterIndex$delegate.setIntValue(DesktopSearchScreen$lambda$8(filterIndex$delegate) - 1);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            filterIndex$delegate.setIntValue(RangesKt.coerceAtMost(DesktopSearchScreen$lambda$8(filterIndex$delegate) + 1, filterCount - 1));
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreen$toResults(content, mutableState);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            mutableState.setValue(SearchZone.Field);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            FilterCursor filterCursor = FilterCursor.INSTANCE;
            if (FilterCursor.isClear(DesktopSearchScreen$lambda$8(filterIndex$delegate))) {
                $actions.getOnClearFilters().invoke();
                filterIndex$delegate.setIntValue(0);
                return true;
            }
            FilterCursor filterCursor2 = FilterCursor.INSTANCE;
            FilterKind filterKindKind = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
            if (filterKindKind == null) {
                return true;
            }
            DesktopSearchScreen$openPicker(filters, mutableState2, filterKindKind);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
            Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
            if (chM943typedCharacterZmokQxo == null) {
                return false;
            }
            char typed = chM943typedCharacterZmokQxo.charValue();
            DesktopSearchScreen$startField(query, $actions, mutableState, String.valueOf(typed));
            return true;
        }
        FilterCursor filterCursor3 = FilterCursor.INSTANCE;
        FilterKind filterKindKind2 = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
        if (filterKindKind2 == null) {
            return true;
        }
        Function1<FilterOptions, Unit> onFilters = $actions.getOnFilters();
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        onFilters.invoke(SearchFilters.clear(filterKindKind2, filters));
        return true;
    }

    public static final /* synthetic */ void access$DesktopSearchScreen$handlePicker(Function1 pick, SearchActions $actions, FilterOptions filters, MutableState picker$delegate, Object event) {
        PickerState pickerStateDesktopSearchScreen$lambda$11 = DesktopSearchScreen$lambda$11(picker$delegate);
        if (pickerStateDesktopSearchScreen$lambda$11 == null) {
            return;
        }
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        int size = SearchFilters.options(pickerStateDesktopSearchScreen$lambda$11.getKind()).size();
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            picker$delegate.setValue(pickerStateDesktopSearchScreen$lambda$11.move(-1, size));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            picker$delegate.setValue(pickerStateDesktopSearchScreen$lambda$11.move(1, size));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            picker$delegate.setValue(PickerState.copy$default$58cd2275(pickerStateDesktopSearchScreen$lambda$11, null, 0, 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
            picker$delegate.setValue(PickerState.copy$default$58cd2275(pickerStateDesktopSearchScreen$lambda$11, null, size - 1, 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            pick.invoke(Integer.valueOf(pickerStateDesktopSearchScreen$lambda$11.getCursor()));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
            Function1<FilterOptions, Unit> onFilters = $actions.getOnFilters();
            SearchFilters searchFilters2 = SearchFilters.INSTANCE;
            onFilters.invoke(SearchFilters.clear(pickerStateDesktopSearchScreen$lambda$11.getKind(), filters));
            if (pickerStateDesktopSearchScreen$lambda$11.getKind().getMulti()) {
                return;
            }
            picker$delegate.setValue(null);
            return;
        }
        if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            return;
        }
        picker$delegate.setValue(null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$DesktopSearchScreen$lambda$26$handleFilters(Function0 leaveToRail, int filterCount, MutableIntState filterIndex$delegate, SearchContent content, MutableState zone$delegate, SearchActions $actions, FilterOptions filters, MutableState picker$delegate, String query, Object event) throws NoWhenBranchMatchedException {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopSearchScreen$lambda$8(filterIndex$delegate) == 0) {
                leaveToRail.invoke();
                return true;
            }
            filterIndex$delegate.setIntValue(DesktopSearchScreen$lambda$8(filterIndex$delegate) - 1);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            filterIndex$delegate.setIntValue(RangesKt.coerceAtMost(DesktopSearchScreen$lambda$8(filterIndex$delegate) + 1, filterCount - 1));
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreen$toResults(content, zone$delegate);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            zone$delegate.setValue(SearchZone.Field);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            FilterCursor filterCursor = FilterCursor.INSTANCE;
            if (FilterCursor.isClear(DesktopSearchScreen$lambda$8(filterIndex$delegate))) {
                $actions.getOnClearFilters().invoke();
                filterIndex$delegate.setIntValue(0);
                return true;
            }
            FilterCursor filterCursor2 = FilterCursor.INSTANCE;
            FilterKind filterKindKind = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
            if (filterKindKind == null) {
                return true;
            }
            DesktopSearchScreen$openPicker(filters, picker$delegate, filterKindKind);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
            Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
            if (chM943typedCharacterZmokQxo == null) {
                return false;
            }
            DesktopSearchScreen$startField(query, $actions, zone$delegate, String.valueOf(chM943typedCharacterZmokQxo.charValue()));
            return true;
        }
        FilterCursor filterCursor3 = FilterCursor.INSTANCE;
        FilterKind filterKindKind2 = FilterCursor.kind(DesktopSearchScreen$lambda$8(filterIndex$delegate));
        if (filterKindKind2 == null) {
            return true;
        }
        Function1<FilterOptions, Unit> onFilters = $actions.getOnFilters();
        SearchFilters searchFilters = SearchFilters.INSTANCE;
        onFilters.invoke(SearchFilters.clear(filterKindKind2, filters));
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$DesktopSearchScreen$lambda$26$handleResults(SearchContent content, int focusedIndex, int columns, Function0 leaveToRail, String query, SearchActions $actions, MutableState zone$delegate, MutableState focusedKey$delegate, Object event) throws NoWhenBranchMatchedException {
        SearchItem searchItem = (SearchItem) CollectionsKt.getOrNull(content.getItems(), focusedIndex);
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            SearchNav searchNav = SearchNav.INSTANCE;
            if (SearchNav.isFirstColumn(content, focusedIndex, columns)) {
                leaveToRail.invoke();
                return true;
            }
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Left);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Right);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Down);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Up);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Home);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.End);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
            if (searchItem == null) {
                return true;
            }
            DesktopSearchScreen$openAnime($actions, focusedKey$delegate, searchItem);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            zone$delegate.setValue(SearchZone.Field);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
            if (query.length() > 0) {
                DesktopSearchScreen$setQuery($actions, StringsKt.dropLast(query, 1));
                return true;
            }
            zone$delegate.setValue(SearchZone.Field);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ())) {
            Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
            if (chM943typedCharacterZmokQxo == null) {
                return false;
            }
            DesktopSearchScreen$startField(query, $actions, zone$delegate, String.valueOf(chM943typedCharacterZmokQxo.charValue()));
            return true;
        }
        SearchSection searchSectionSectionAt = content.sectionAt(focusedIndex);
        if ((searchSectionSectionAt != null ? searchSectionSectionAt.getKind() : null) != SectionKind.History) {
            return true;
        }
        if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event)) {
            $actions.getOnClearHistory().invoke();
            return true;
        }
        if (searchItem == null) {
            return true;
        }
        DesktopSearchScreen$removeFromHistory(content, $actions, focusedKey$delegate, searchItem);
        return true;
    }
}
