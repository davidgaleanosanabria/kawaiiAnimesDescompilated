/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemInfo
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.IntOffset
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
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
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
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
import androidx.compose.ui.unit.IntOffset;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt;
import com.darkdeveloper.kawaiianimes.ui.search.FieldKeys;
import com.darkdeveloper.kawaiianimes.ui.search.FilterCursor;
import com.darkdeveloper.kawaiianimes.ui.search.FilterKind;
import com.darkdeveloper.kawaiianimes.ui.search.FilterOption;
import com.darkdeveloper.kawaiianimes.ui.search.PickerState;
import com.darkdeveloper.kawaiianimes.ui.search.SavedSearch;
import com.darkdeveloper.kawaiianimes.ui.search.SearchActions;
import com.darkdeveloper.kawaiianimes.ui.search.SearchContent;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilterPickerKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilterRowKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilters;
import com.darkdeveloper.kawaiianimes.ui.search.SearchHeroKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchItem;
import com.darkdeveloper.kawaiianimes.ui.search.SearchItems;
import com.darkdeveloper.kawaiianimes.ui.search.SearchMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchMove;
import com.darkdeveloper.kawaiianimes.ui.search.SearchNav;
import com.darkdeveloper.kawaiianimes.ui.search.SearchResultsSectionKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchSection;
import com.darkdeveloper.kawaiianimes.ui.search.SearchUiState;
import com.darkdeveloper.kawaiianimes.ui.search.SearchZone;
import com.darkdeveloper.kawaiianimes.ui.search.SectionKind;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\n\u001a\u00ad\u0001\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00050\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#2\b\b\u0002\u0010$\u001a\u00020%H\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010&\u001a(\u0010'\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u001bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006)\u00b2\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002\u00b2\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002\u00b2\u0006\n\u0010*\u001a\u00020\u0001X\u008a\u008e\u0002\u00b2\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002\u00b2\u0006\n\u0010-\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2={"FOCUS_RETRIES", "", "FOCUS_RETRY_MS", "", "DesktopSearchScreen", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ResultsPane", "content", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;", "searching", "", "loading", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "columns", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "focusedKey", "", "onFocus", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;", "onClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onRemoveFromHistory", "onClearHistory", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;ZZLcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;ILandroidx/compose/foundation/lazy/grid/LazyGridState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "heroHint", "query", "KawaiiAnimesKMP:composeApp", "filterIndex", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "restoring"})
@SourceDebugExtension(value={"SMAP\nDesktopSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,338:1\n1047#2,6:339\n1047#2,6:345\n1047#2,6:351\n1047#2,6:357\n1047#2,6:363\n1047#2,6:369\n1047#2,6:375\n1047#2,6:381\n1047#2,6:389\n1047#2,6:395\n1047#2,6:401\n1047#2,6:407\n1047#2,6:413\n1047#2,6:482\n1047#2,6:488\n1047#2,6:494\n1047#2,6:532\n1047#2,6:538\n1047#2,6:544\n1047#2,6:550\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:574\n1047#2,6:580\n1047#2,6:586\n1047#2,6:596\n75#3:387\n75#3:388\n75#3:480\n70#4:419\n67#4,9:420\n77#4:454\n81#5,6:429\n88#5,6:444\n96#5:453\n81#5,6:510\n88#5,6:525\n96#5:594\n402#6,9:435\n411#6,3:450\n402#6,9:516\n411#6:531\n412#6,2:592\n1#7:455\n85#8:456\n117#8,2:457\n85#8:459\n117#8,2:460\n85#8:465\n117#8,2:466\n85#8:468\n117#8,2:469\n78#9:462\n111#9,2:463\n363#10,7:471\n296#10,2:478\n142#11:481\n87#12:500\n84#12,9:501\n94#12:595\n*S KotlinDebug\n*F\n+ 1 DesktopSearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt\n*L\n55#1:339,6\n57#1:345,6\n58#1:351,6\n59#1:357,6\n60#1:363,6\n61#1:369,6\n65#1:375,6\n69#1:381,6\n74#1:389,6\n75#1:395,6\n78#1:401,6\n79#1:407,6\n109#1:413,6\n161#1:482,6\n168#1:488,6\n226#1:494,6\n245#1:532,6\n246#1:538,6\n247#1:544,6\n249#1:550,6\n250#1:556,6\n255#1:562,6\n260#1:568,6\n273#1:574,6\n277#1:580,6\n278#1:586,6\n288#1:596,6\n70#1:387\n71#1:388\n158#1:480\n308#1:419\n308#1:420,9\n308#1:454\n308#1:429,6\n308#1:444,6\n308#1:453\n222#1:510,6\n222#1:525,6\n222#1:594\n308#1:435,9\n308#1:450,3\n222#1:516,9\n222#1:531\n222#1:592,2\n57#1:456\n57#1:457,2\n58#1:459\n58#1:460,2\n60#1:465\n60#1:466,2\n61#1:468\n61#1:469,2\n59#1:462\n59#1:463,2\n105#1:471,7\n277#1:478,2\n158#1:481\n222#1:500\n222#1:501,9\n222#1:595\n*E\n"})
public final class DesktopSearchScreenKt {
    private static final int FOCUS_RETRIES = 12;
    private static final long FOCUS_RETRY_MS = 40L;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1662241086, startOffset=2272, endOffset=12743)
    public static final void DesktopSearchScreen(SearchUiState state2, SearchActions actions2, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter((Object)actions2, (String)"actions");
        $composer = $composer.startRestartGroup(1662241086);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)actions2) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Function2 $this$cache$iv2;
            void this_$iv;
            void this_$iv2;
            FocusRequester focusRequester;
            Object value$iv;
            SearchContent searchContent;
            Object object6;
            Composer $this$cache$iv3;
            List<SearchedAnime> list;
            MutableState value$iv2;
            List<Anime> list2;
            Object object7;
            Object value$iv3;
            Object object8;
            MutableState mutableState;
            Object object9;
            SavedSearch savedSearch;
            Object object10;
            Composer $this$cache$iv4;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1662241086, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreen (DesktopSearchScreen.kt:53)");
            }
            if ((it$iv = ($this$cache$iv4 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                SavedSearch value$iv4 = SearchMemoryKt.getDefaultSearchMemory().get();
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object10 = value$iv4;
            } else {
                object10 = it$iv;
            }
            SavedSearch saved = savedSearch = (SavedSearch)object10;
            String query = state2.getActiveFilters().getQuery();
            Composer $this$cache$iv5 = $composer;
            Object it$iv2 = $this$cache$iv5.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object object11 = saved;
                if (object11 == null || (object11 = object11.getZone()) == null) {
                    object11 = SearchZone.Field;
                }
                MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)object11, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                object9 = value$iv5;
            } else {
                object9 = it$iv2;
            }
            MutableState zone$delegate = mutableState = (MutableState)object9;
            Composer $this$cache$iv6 = $composer;
            Object it$iv3 = $this$cache$iv6.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                SavedSearch savedSearch2 = saved;
                MutableState value$iv6 = SnapshotStateKt.mutableStateOf$default((Object)(savedSearch2 != null ? savedSearch2.getFocusKey() : null), null, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv6);
                object8 = value$iv6;
            } else {
                object8 = it$iv3;
            }
            $this$cache$iv5 = (MutableState)object8;
            MutableState focusedKey$delegate = $this$cache$iv5;
            Composer $this$cache$iv7 = $composer;
            Object it$iv4 = $this$cache$iv7.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                SavedSearch savedSearch3 = saved;
                value$iv3 = SnapshotIntStateKt.mutableIntStateOf((int)(savedSearch3 != null ? savedSearch3.getFilterIndex() : 0));
                $this$cache$iv7.updateRememberedValue(value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv4;
            }
            $this$cache$iv6 = (MutableIntState)object7;
            MutableIntState filterIndex$delegate = $this$cache$iv6;
            Composer $this$cache$iv8 = $composer;
            List<Anime> it$iv5 = $this$cache$iv8.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue(value$iv3);
                list2 = value$iv3;
            } else {
                list2 = it$iv5;
            }
            $this$cache$iv7 = (MutableState)list2;
            MutableState picker$delegate = $this$cache$iv7;
            Composer $this$cache$iv9 = $composer;
            List<SearchedAnime> it$iv6 = $this$cache$iv9.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                SavedSearch savedSearch4 = saved;
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)((savedSearch4 != null ? savedSearch4.getFocusKey() : null) != null ? 1 : 0), null, (int)2, null);
                $this$cache$iv9.updateRememberedValue((Object)value$iv2);
                list = value$iv2;
            } else {
                list = it$iv6;
            }
            $this$cache$iv8 = (MutableState)list;
            MutableState restoring$delegate = $this$cache$iv8;
            FilterOptions filters = state2.getActiveFilters();
            boolean searching = !StringsKt.isBlank((CharSequence)query) || filters.getHasActiveFilters();
            it$iv5 = state2.getResults();
            it$iv6 = state2.getSearchHistory();
            value$iv3 = state2.getPopular();
            value$iv2 = $composer;
            boolean invalid$iv = $composer.changed(it$iv5) | $composer.changed(it$iv6) | $composer.changed(value$iv3) | $composer.changed(searching);
            Object it$iv7 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                value$iv3 = SearchItems.INSTANCE.from(state2.getResults(), state2.getSearchHistory(), state2.getPopular(), searching);
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv7;
            }
            SearchContent content = searchContent = (SearchContent)object6;
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Composer $this$cache$iv10 = $composer;
            Object it$iv8 = $this$cache$iv10.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv = new FocusRequester();
                $this$cache$iv10.updateRememberedValue(value$iv);
                focusRequester = value$iv;
            } else {
                focusRequester = value$iv;
            }
            value$iv3 = focusRequester;
            FocusRequester searchFocus = value$iv3;
            $this$cache$iv10 = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            $this$cache$iv3 = $composer;
            it$iv7 = $this$cache$iv3.consume((CompositionLocal)this_$iv2);
            FocusManager focusManager = (FocusManager)it$iv7;
            $this$cache$iv3 = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
            value$iv = $composer;
            value$iv = value$iv.consume((CompositionLocal)this_$iv);
            Function0 leaveToRail = (Function0)value$iv;
            int filterCount = FilterCursor.count(filters);
            Integer n = filterCount;
            value$iv = $composer;
            boolean invalid$iv2 = $composer.changed(filterCount);
            Object it$iv9 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv9 == Composer.Companion.getEmpty()) {
                n = invalid$iv2 = n;
                Function2 value$iv7 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(filterCount, filterIndex$delegate, null){
                    private int label;
                    private /* synthetic */ int $filterCount;
                    private /* synthetic */ MutableIntState $filterIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$filterCount = var1_1;
                        this.$filterIndex$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$9(this.$filterIndex$delegate, RangesKt.coerceIn((int)DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$8(this.$filterIndex$delegate), (int)0, (int)(this.$filterCount - 1)));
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv7);
                object5 = value$iv7;
            } else {
                object5 = it$iv9;
            }
            $this$cache$iv2 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)n, (Function2)$this$cache$iv2, (Composer)$composer, (int)0);
            SearchContent searchContent2 = content;
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changedInstance((Object)content);
            it$iv9 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                searchContent2 = invalid$iv = searchContent2;
                Function2 value$iv8 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(content, (MutableState<String>)focusedKey$delegate, null){
                    private int label;
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ MutableState<String> $focusedKey$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$content = var1_1;
                        this.$focusedKey$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (!((Collection)this.$content.getItems()).isEmpty() && this.$content.indexOf(DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$5(this.$focusedKey$delegate)) < 0) {
                            DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$6(this.$focusedKey$delegate, ((SearchItem)CollectionsKt.first(this.$content.getItems())).getKey());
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv8);
                object4 = value$iv8;
            } else {
                object4 = it$iv9;
            }
            $this$cache$iv2 = (Function2)object4;
            EffectsKt.LaunchedEffect((Object)searchContent2, (Function2)$this$cache$iv2, (Composer)$composer, (int)SearchContent.$stable);
            SearchZone searchZone = DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)zone$delegate);
            Object object12 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$5((MutableState<String>)focusedKey$delegate);
            Integer n2 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(filterIndex$delegate);
            $this$cache$iv2 = $composer;
            it$iv9 = $this$cache$iv2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Integer n3 = n2;
                it$iv9 = object12;
                SearchZone value$iv8 = searchZone;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<SearchZone>)zone$delegate, (MutableState<String>)focusedKey$delegate, filterIndex$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
                    private /* synthetic */ MutableState<String> $focusedKey$delegate;
                    private /* synthetic */ MutableIntState $filterIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$zone$delegate = var1_1;
                        this.$focusedKey$delegate = var2_2;
                        this.$filterIndex$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        SearchMemoryKt.getDefaultSearchMemory().put(DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$2(this.$zone$delegate), DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$5(this.$focusedKey$delegate), DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$8(this.$filterIndex$delegate));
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
                searchZone = value$iv8;
                object12 = it$iv9;
                n2 = n3;
                value$iv8 = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv8);
                object3 = value$iv8;
            } else {
                object3 = it$iv9;
            }
            $this$cache$iv2 = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)((Object)searchZone), (Object)object12, (Object)n2, (Function2)$this$cache$iv2, (Composer)$composer, (int)0);
            SearchZone searchZone2 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)zone$delegate);
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changedInstance((Object)focusManager);
            it$iv9 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                searchZone2 = invalid$iv = searchZone2;
                Function2 value$iv9 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusManager, (MutableState<SearchZone>)zone$delegate, searchFocus, null){
                    private FocusRequester L$1$5f790d9c;
                    private int I$0;
                    private int I$1;
                    private int I$2;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ FocusManager $focusManager;
                    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
                    private /* synthetic */ FocusRequester $searchFocus;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusManager = var1_1;
                        this.$zone$delegate = var2_2;
                        this.$searchFocus = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        block9: {
                            var2_3 = (CoroutineScope)this.L$0;
                            var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$2(this.$zone$delegate) != SearchZone.Field) break;
                                    var3_5 = 12;
                                    var4_6 = this.$searchFocus;
                                    var5_7 = 0;
lbl10:
                                    // 2 sources

                                    while (var5_7 < var3_5) {
                                        it = var5_7;
                                        try {
                                            var6_8 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)var4_6, (int)0, (int)1, null)));
                                        }
                                        catch (Throwable var6_9) {
                                            var6_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var6_9));
                                        }
                                        if (Result.isSuccess-impl((Object)var6_8)) {
                                            return Unit.INSTANCE;
                                        }
                                        this.L$0 = $this$LaunchedEffect;
                                        this.L$1$5f790d9c = var4_6;
                                        this.I$0 = var3_5;
                                        this.I$1 = var5_7;
                                        this.I$2 = var1_2;
                                        this.label = 1;
                                        if (DelayKt.delay((long)40L, (Continuation)this) == var7_4) {
                                            return var7_4;
                                        }
                                        ** GOTO lbl37
                                    }
                                    break block9;
                                }
                                case 1: {
                                    var5_7 = this.I$1;
                                    var3_5 = this.I$0;
                                    var4_6 = this.L$1$5f790d9c;
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl37:
                                    // 2 sources

                                    ++var5_7;
                                    ** GOTO lbl10
                                }
                            }
                            FocusManager.clearFocus$default((FocusManager)this.$focusManager, (boolean)false, (int)1, null);
                        }
                        return Unit.INSTANCE;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        DesktopSearchScreen.4.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv9);
                object2 = value$iv9;
            } else {
                object2 = it$iv9;
            }
            $this$cache$iv2 = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)((Object)searchZone2), (Function2)$this$cache$iv2, (Composer)$composer, (int)0);
            Composer value$iv9 = $composer;
            invalid$iv = ($dirty & 0x70) == 32 | $composer.changedInstance((Object)filters);
            Object it$iv10 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                Function1 value$iv10 = arg_0 -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$23$0(actions2, filters, picker$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv10);
                object = value$iv10;
            } else {
                object = it$iv10;
            }
            Function1 pick = invalid$iv = (Function1)object;
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)ColorKt.Color((long)4278782220L), null, (int)2, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1719563628, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26(content, saved, gridState, pick, actions2, filters, leaveToRail, filterCount, query, focusedKey$delegate, restoring$delegate, zone$delegate, picker$delegate, filterIndex$delegate, searching, state2, searchFocus, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3078, (int)6);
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
            SearchUiState searchUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$27(searchUiState, (SearchActions)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1960965770, startOffset=12765, endOffset=13866)
    private static final void ResultsPane(SearchContent content, boolean searching, boolean loading, SearchZone zone, int columns, LazyGridState gridState, String focusedKey, Function1<? super SearchItem, Unit> onFocus, Function1<? super Anime, Unit> onClick, Function1<? super SearchItem, Unit> onRemoveFromHistory, Function0<Unit> onClearHistory, Modifier modifier, Composer $composer, int $changed, int $changed1, int n) {
        int $dirty1;
        int $dirty;
        block32: {
            int n2;
            int n3;
            block31: {
                block30: {
                    $composer = $composer.startRestartGroup(-1960965770);
                    $dirty = $changed;
                    $dirty1 = $changed1;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)content) : $composer.changedInstance((Object)content)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(searching) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(loading) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(((Enum)zone).ordinal()) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(columns) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed((Object)gridState) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changed((Object)focusedKey) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onFocus) ? 0x800000 : 0x400000;
                    }
                    if (($changed & 0x6000000) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 0x4000000 : 0x2000000;
                    }
                    if (($changed & 0x30000000) == 0) {
                        $dirty |= $composer.changedInstance(onRemoveFromHistory) ? 0x20000000 : 0x10000000;
                    }
                    if (($changed1 & 6) == 0) {
                        $dirty1 |= $composer.changedInstance(onClearHistory) ? 4 : 2;
                    }
                    if ((n & 0x800) == 0) break block30;
                    n3 = $dirty1;
                    n2 = 48;
                    break block31;
                }
                if (($changed1 & 0x30) != 0) break block32;
                n3 = $dirty1;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty1 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty1 & 0x13) != 18, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if ((n & 0x800) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1960965770, (int)$dirty, (int)$dirty1, (String)"com.darkdeveloper.kawaiianimes.ui.search.ResultsPane (DesktopSearchScreen.kt:306)");
            }
            Modifier modifier2 = modifier;
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            if (!((Collection)content.getItems()).isEmpty()) {
                $composer.startReplaceGroup(1244752556);
                SearchResultsSectionKt.SearchGrid(content, columns, gridState, focusedKey, zone == SearchZone.Results, onFocus, onClick, onRemoveFromHistory, onClearHistory, null, (Composer)$composer, SearchContent.$stable | 0xE & $dirty | 0x70 & $dirty >> 9 | 0x380 & $dirty >> 9 | 0x1C00 & $dirty >> 9 | 0x70000 & $dirty >> 6 | 0x380000 & $dirty >> 6 | 0x1C00000 & $dirty >> 6 | 0xE000000 & $dirty1 << 24, 512);
                $composer.endReplaceGroup();
            } else if (searching && loading) {
                $composer.startReplaceGroup(1244766545);
                SearchResultsSectionKt.SearchMessage("", true, (Composer)$composer, 54, 0);
                $composer.endReplaceGroup();
            } else if (searching) {
                $composer.startReplaceGroup(1244768454);
                SearchResultsSectionKt.SearchMessage("Ning\u00fan anime coincide con tu b\u00fasqueda", false, (Composer)$composer, 6, 2);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1244770843);
                SearchResultsSectionKt.SearchMessage("Escribe para buscar animes", false, (Composer)$composer, 6, 2);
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
            SearchContent searchContent;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopSearchScreenKt.ResultsPane$lambda$1(searchContent, (boolean)var1_1, (boolean)var2_2, (SearchZone)var3_3, columns, gridState, focusedKey, onFocus, onClick, onRemoveFromHistory, onClearHistory, modifier, $changed, $changed1, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String heroHint(boolean searching, boolean loading, SearchContent content, String query) {
        void var3_4;
        void var1_2;
        int n;
        String noun;
        void var2_3;
        if (!searching) {
            return "Escribe un nombre o combina filtros";
        }
        if (loading && content.getItems().isEmpty()) {
            return "Buscando\u2026";
        }
        if (content.getItems().isEmpty()) {
            return "Sin resultados";
        }
        int count = var2_3.getItems().size();
        String string2 = noun = count == 1 ? "resultado" : "resultados";
        if (StringsKt.isBlank((CharSequence)query)) {
            return count + " " + noun + " con tus filtros";
        }
        return n + " " + (String)var1_2 + " para \u201c" + ((Object)StringsKt.trim((CharSequence)((CharSequence)var3_4))).toString() + "\u201d";
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$26$moveInGrid(SearchContent content, int focusedIndex, int columns, MutableState<SearchZone> zone$delegate, MutableState<String> focusedKey$delegate, SearchMove move2) {
        void var1_2;
        void var2_3;
        Integer target = SearchNav.next(content, focusedIndex, move2, (int)var2_3);
        if (target == null) {
            void var3_4;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)var3_4, SearchZone.Filters);
            return;
        }
        SearchItem searchItem = (SearchItem)CollectionsKt.getOrNull(content.getItems(), (int)var1_2.intValue());
        if (searchItem != null) {
            SearchItem searchItem2;
            SearchItem it = searchItem;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$6(focusedKey$delegate, searchItem2.getKey());
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopSearchScreen$lambda$26$handleResults(SearchContent content, int focusedIndex, int columns, Function0<Unit> leaveToRail, String query, SearchActions $actions, MutableState<SearchZone> zone$delegate, MutableState<String> focusedKey$delegate, Object event) {
        SearchItem item = (SearchItem)CollectionsKt.getOrNull(content.getItems(), (int)focusedIndex);
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (SearchNav.isFirstColumn(content, focusedIndex, columns)) {
                void var3_6;
                var3_6.invoke();
            } else {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Left);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Right);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Down);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Up);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, columns, zone$delegate, focusedKey$delegate, SearchMove.Home);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            void var2_5;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(content, focusedIndex, (int)var2_5, zone$delegate, focusedKey$delegate, SearchMove.End);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            SearchItem searchItem = item;
            if (searchItem != null) {
                SearchItem p0 = searchItem;
                DesktopSearchScreenKt.DesktopSearchScreen$openAnime($actions, focusedKey$delegate, p0);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3(zone$delegate, SearchZone.Field);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            if (((CharSequence)query).length() > 0) {
                DesktopSearchScreenKt.DesktopSearchScreen$setQuery($actions, StringsKt.dropLast((String)query, (int)1));
            } else {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$3(zone$delegate, SearchZone.Field);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ())) {
            void p0;
            SearchSection searchSection = content.sectionAt((int)p0);
            if ((searchSection != null ? searchSection.getKind() : null) == SectionKind.History) {
                if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)event)) {
                    $actions.getOnClearHistory().invoke();
                } else {
                    SearchItem searchItem = item;
                    if (searchItem != null) {
                        void var1_4;
                        SearchItem p02 = searchItem;
                        DesktopSearchScreenKt.DesktopSearchScreen$removeFromHistory(content, $actions, focusedKey$delegate, (SearchItem)var1_4);
                    }
                }
            }
        } else {
            void var0_1;
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(event);
            if (c == null) {
                return false;
            }
            char typed = c.charValue();
            DesktopSearchScreenKt.DesktopSearchScreen$startField(query, $actions, zone$delegate, String.valueOf((char)var0_1));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean DesktopSearchScreen$lambda$26$handleFilters(Function0<Unit> leaveToRail, int filterCount, MutableIntState filterIndex$delegate, SearchContent content, MutableState<SearchZone> zone$delegate, SearchActions $actions, FilterOptions filters, MutableState<PickerState> picker$delegate, String query, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(filterIndex$delegate) == 0) {
                leaveToRail.invoke();
            } else {
                MutableIntState mutableIntState = filterIndex$delegate;
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$9(mutableIntState, DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(mutableIntState) - 1);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            void var1_2;
            MutableIntState mutableIntState = filterIndex$delegate;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$9(mutableIntState, RangesKt.coerceAtMost((int)(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(mutableIntState) + 1), (int)(var1_2 - true)));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$toResults((SearchContent)var3_6, zone$delegate);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3(zone$delegate, SearchZone.Field);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            MutableIntState mutableIntState = filterIndex$delegate;
            var3_6 = picker$delegate;
            filterIndex$delegate = filters;
            MutableIntState mutableIntState2 = mutableIntState;
            leaveToRail = $actions;
            if (FilterCursor.isClear(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(mutableIntState2))) {
                leaveToRail.getOnClearFilters().invoke();
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$9(mutableIntState2, 0);
            } else {
                FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(mutableIntState2));
                if (filterKind != null) {
                    leaveToRail = filterKind;
                    DesktopSearchScreenKt.DesktopSearchScreen$openPicker((FilterOptions)filterIndex$delegate, var3_6, leaveToRail);
                }
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            FilterOptions filterOptions;
            void v4 = filterOptions;
            filterOptions = filters;
            SearchActions searchActions = $actions;
            leaveToRail = v4;
            FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(leaveToRail));
            if (filterKind != null) {
                var3_6 = filterKind;
                searchActions.getOnFilters().invoke((Object)SearchFilters.clear(var3_6, filterOptions));
            }
        } else {
            void var0_1;
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(event);
            if (c == null) {
                return false;
            }
            char typed = c.charValue();
            DesktopSearchScreenKt.DesktopSearchScreen$startField(query, $actions, zone$delegate, String.valueOf((char)var0_1));
        }
        return true;
    }

    private static final SearchZone DesktopSearchScreen$lambda$2(MutableState<SearchZone> $zone$delegate) {
        State state2 = (State)$zone$delegate;
        return (SearchZone)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$3(MutableState<SearchZone> $zone$delegate, SearchZone searchZone) {
        void var1_1;
        MutableState<SearchZone> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopSearchScreen$lambda$5(MutableState<String> $focusedKey$delegate) {
        State state2 = (State)$focusedKey$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$6(MutableState<String> $focusedKey$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int DesktopSearchScreen$lambda$8(MutableIntState $filterIndex$delegate) {
        MutableIntState mutableIntState = (IntState)$filterIndex$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$9(MutableIntState $filterIndex$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final PickerState DesktopSearchScreen$lambda$11(MutableState<PickerState> $picker$delegate) {
        State state2 = (State)$picker$delegate;
        return (PickerState)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$12(MutableState<PickerState> $picker$delegate, PickerState pickerState) {
        void var1_1;
        MutableState<PickerState> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopSearchScreen$lambda$14(MutableState<Boolean> $restoring$delegate) {
        State state2 = (State)$restoring$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$lambda$15(MutableState<Boolean> $restoring$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$setQuery(SearchActions $actions, String value) {
        void var1_1;
        SearchActions searchActions;
        if (((CharSequence)value).length() == 0) {
            $actions.getOnClearQuery().invoke();
            return;
        }
        searchActions.getOnQuery().invoke((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$startField(String query, SearchActions $actions, MutableState<SearchZone> zone$delegate, String initial) {
        void var2_2;
        if (((CharSequence)initial).length() > 0) {
            void var3_3;
            String string2;
            void var1_1;
            DesktopSearchScreenKt.DesktopSearchScreen$setQuery((SearchActions)var1_1, string2 + (String)var3_3);
        }
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)var2_2, SearchZone.Field);
    }

    private static /* synthetic */ void DesktopSearchScreen$startField$default$7c40fec5(String string2, SearchActions searchActions, MutableState mutableState, String string3, int n) {
        if ((n & 8) != 0) {
            string3 = "";
        }
        DesktopSearchScreenKt.DesktopSearchScreen$startField(string2, searchActions, (MutableState<SearchZone>)mutableState, string3);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$toResults(SearchContent content, MutableState<SearchZone> zone$delegate) {
        if (!((Collection)content.getItems()).isEmpty()) {
            void var1_1;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)var1_1, SearchZone.Results);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$openPicker(FilterOptions filters, MutableState<PickerState> picker$delegate, FilterKind kind) {
        void var0_1;
        void var2_3;
        void var1_2;
        int n;
        block2: {
            Iterator iterator;
            Set<String> selected = SearchFilters.selectedIds(kind, filters);
            List<FilterOption> $this$indexOfFirst$iv = SearchFilters.options(kind);
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object e = iterator.next();
                FilterOption it = (FilterOption)e;
                if (selected.contains(it.getId())) {
                    n = index$iv;
                    break block2;
                }
                ++index$iv;
            }
            n = -1;
        }
        int cursor = RangesKt.coerceAtLeast((int)n, (int)0);
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var1_2, new PickerState((FilterKind)var2_3, (int)var0_1));
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$activateFilter(SearchActions $actions, MutableIntState filterIndex$delegate, FilterOptions filters, MutableState<PickerState> picker$delegate) {
        void var1_1;
        if (FilterCursor.isClear(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(filterIndex$delegate))) {
            $actions.getOnClearFilters().invoke();
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$9(filterIndex$delegate, 0);
            return;
        }
        FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)var1_1));
        if (filterKind != null) {
            Object object;
            void var3_3;
            void var2_2;
            Object p0 = filterKind;
            DesktopSearchScreenKt.DesktopSearchScreen$openPicker((FilterOptions)var2_2, (MutableState<PickerState>)var3_3, (FilterKind)((Object)object));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$clearFocusedFilter(MutableIntState filterIndex$delegate, SearchActions $actions, FilterOptions filters) {
        FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(filterIndex$delegate));
        if (filterKind != null) {
            void var2_2;
            Object object;
            void var1_1;
            Object it = filterKind;
            var1_1.getOnFilters().invoke((Object)SearchFilters.clear((FilterKind)((Object)object), (FilterOptions)var2_2));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$removeFromHistory(SearchContent content, SearchActions $actions, MutableState<String> focusedKey$delegate, SearchItem item) {
        void var3_3;
        void var1_1;
        SearchContent searchContent;
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$6(focusedKey$delegate, SearchItems.neighbourAfterRemoval(searchContent.getItems(), item.getKey()));
        var1_1.getOnRemoveFromHistory().invoke((Object)var3_3.getId());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$openAnime(SearchActions $actions, MutableState<String> focusedKey$delegate, SearchItem item) {
        void var2_2;
        SearchActions searchActions;
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$6(focusedKey$delegate, item.getKey());
        searchActions.getOnAnimeClick().invoke((Object)var2_2.getAnime());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopSearchScreen$handlePicker(Function1<? super Integer, Unit> pick, SearchActions $actions, FilterOptions filters, MutableState<PickerState> picker$delegate, Object event) {
        PickerState pickerState = DesktopSearchScreenKt.DesktopSearchScreen$lambda$11(picker$delegate);
        if (pickerState == null) {
            return;
        }
        PickerState current = pickerState;
        int size = SearchFilters.options(current.getKind()).size();
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12(picker$delegate, current.move(-1, size));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12(picker$delegate, current.move(1, size));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12(picker$delegate, PickerState.copy$default$58cd2275(current, null, 0, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12(picker$delegate, PickerState.copy$default$58cd2275(current, null, size - 1, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            Function1<? super Integer, Unit> function1;
            function1.invoke((Object)current.getCursor());
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var2_2;
            void var1_1;
            var1_1.getOnFilters().invoke((Object)SearchFilters.clear(current.getKind(), (FilterOptions)var2_2));
            if (!current.getKind().getMulti()) {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$12(picker$delegate, null);
                return;
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            void var3_3;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$23$0(SearchActions $actions, FilterOptions $filters, MutableState $picker$delegate, int index) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchActions searchActions;
        PickerState pickerState = DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)$picker$delegate);
        if (pickerState == null) {
            return Unit.INSTANCE;
        }
        PickerState current = pickerState;
        FilterOption filterOption = (FilterOption)CollectionsKt.getOrNull(SearchFilters.options(current.getKind()), (int)index);
        if (filterOption == null) {
            return Unit.INSTANCE;
        }
        FilterOption option = filterOption;
        searchActions.getOnFilters().invoke((Object)SearchFilters.INSTANCE.toggle(current.getKind(), (FilterOptions)var1_1, option.getId()));
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var2_2, current.getKind().getMulti() ? PickerState.copy$default$58cd2275(current, null, (int)var3_3, 1) : null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$26$5$0$0(String $query, SearchActions $actions, SearchContent $content, MutableState $zone$delegate) {
        if (((CharSequence)$query).length() > 0) {
            void var1_1;
            DesktopSearchScreenKt.DesktopSearchScreen$setQuery((SearchActions)var1_1, "");
        } else {
            void var3_3;
            void var2_2;
            DesktopSearchScreenKt.DesktopSearchScreen$toResults((SearchContent)var2_2, (MutableState<SearchZone>)var3_3);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$1$0(MutableState $zone$delegate) {
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)$zone$delegate, SearchZone.Filters);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$5$4$0(MutableState $zone$delegate, boolean it) {
        if (it) {
            MutableState mutableState;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState, SearchZone.Field);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$26$5$6$0(MutableState $zone$delegate, MutableIntState $filterIndex$delegate, FilterOptions $filters, MutableState $picker$delegate, FilterKind kind) {
        void var3_3;
        void var2_2;
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState, SearchZone.Filters);
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$9((MutableIntState)var1_1, kind.ordinal());
        DesktopSearchScreenKt.DesktopSearchScreen$openPicker((FilterOptions)var2_2, (MutableState<PickerState>)var3_3, kind);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$26$5$7$0(SearchActions $actions, MutableIntState $filterIndex$delegate) {
        void var1_1;
        $actions.getOnClearFilters().invoke();
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$9((MutableIntState)var1_1, 0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$26$5$8$0(MutableState $zone$delegate, MutableState $focusedKey$delegate, SearchItem it) {
        void var2_2;
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState, SearchZone.Results);
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$6((MutableState<String>)var1_1, var2_2.getKey());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopSearchScreen$lambda$26$5$9$0(SearchContent $content, SearchActions $actions, MutableState $focusedKey$delegate, Anime anime) {
        Object v0;
        block3: {
            Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
            $content = ((SearchContent)((Object)$content)).getItems();
            $content = $content.iterator();
            while ($content.hasNext()) {
                Object element$iv = $content.next();
                SearchItem searchItem = (SearchItem)element$iv;
                if (!(searchItem.getId() == anime.getId())) continue;
                v0 = element$iv;
                break block3;
            }
            v0 = null;
        }
        SearchItem searchItem = v0;
        if (searchItem != null) {
            SearchItem searchItem2;
            void var2_2;
            SearchItem p0 = searchItem;
            DesktopSearchScreenKt.DesktopSearchScreen$openAnime($actions, (MutableState<String>)var2_2, searchItem2);
        } else {
            void var3_3;
            void var1_1;
            var1_1.getOnAnimeClick().invoke((Object)var3_3);
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopSearchScreen$lambda$26$7$0(MutableState $picker$delegate) {
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)$picker$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1719563628, startOffset=6472, endOffset=12741)
    private static final Unit DesktopSearchScreen$lambda$26(SearchContent $content, SavedSearch $saved, LazyGridState $gridState, Function1 $pick, SearchActions $actions, FilterOptions $filters, Function0 $leaveToRail, int $filterCount, String $query, MutableState $focusedKey$delegate, MutableState $restoring$delegate, MutableState $zone$delegate, MutableState $picker$delegate, MutableIntState $filterIndex$delegate, boolean $searching, SearchUiState $state, FocusRequester $searchFocus, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            Function0 function0;
            Function0 function02;
            void var3_3;
            Set<String> set;
            Set<String> set2;
            void var1_1;
            Object object;
            Object object2;
            Object object3;
            void var2_2;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            KFunction kFunction;
            Object object9;
            Function0 function03;
            Object object10;
            Object value$iv;
            Function0 $this$cache$iv;
            void $composer2;
            Object object11;
            String string2;
            void measurePolicy$iv$iv;
            Object modifier$iv$iv2;
            Object object12;
            Object object13;
            Object object14;
            Object value$iv2;
            Composer $this$cache$iv2;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1719563628, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreen.<anonymous> (DesktopSearchScreen.kt:156)");
            }
            int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal $dirty2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            Object $changed2 = composer.consume((CompositionLocal)this_$iv);
            composer = (Density)$changed2;
            int revealMargin = composer.roundToPx-0680j_4(Dp.constructor-impl((float)28.0f));
            int focusedIndex22 = RangesKt.coerceAtLeast((int)$content.indexOf(DesktopSearchScreenKt.DesktopSearchScreen$lambda$5((MutableState<String>)$focusedKey$delegate)), (int)0);
            Object object15 = !((Collection)$content.getItems()).isEmpty();
            Integer n = columns;
            Composer composer2 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$content) | $composer.changedInstance($saved) | $composer.changed((Object)$gridState) | $composer.changed(columns);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Integer invalid$iv2 = n;
                it$iv = object15;
                $saved = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($content, $saved, $gridState, columns, (MutableState<Boolean>)$restoring$delegate, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ SavedSearch $saved;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ MutableState<Boolean> $restoring$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$content = var1_1;
                        this.$saved = var2_2;
                        this.$gridState = var3_3;
                        this.$columns = $columns;
                        this.$restoring$delegate = $restoring$delegate;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$14(this.$restoring$delegate) || !(((Collection)this.$content.getItems()).isEmpty() == false)) ** GOTO lbl18
                                v0 = this.$saved;
                                index = this.$content.indexOf(v0 != null ? v0.getFocusKey() : null);
                                if (index >= 0) {
                                    this.I$0 = var1_2;
                                    this.label = 1;
                                    if (LazyGridState.scrollToItem$default((LazyGridState)this.$gridState, (int)RangesKt.coerceAtLeast((int)(index - this.$columns), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) == var2_3) {
                                        return var2_3;
                                    }
                                }
                                ** GOTO lbl17
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl17:
                                // 2 sources

                                DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$15(this.$restoring$delegate, false);
lbl18:
                                // 2 sources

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
                };
                object15 = it$iv;
                n = invalid$iv2;
                value$iv2 = $saved;
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object14 = value$iv2;
            } else {
                object14 = value$iv2;
            }
            value$iv2 = object14;
            EffectsKt.LaunchedEffect((Object)object15, (Object)n, (Function2)value$iv2, (Composer)$composer, (int)0);
            Object object16 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$5((MutableState<String>)$focusedKey$delegate);
            Integer n2 = columns;
            Object object17 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate);
            $this$cache$iv2 = $composer;
            boolean invalid$iv32 = $composer.changedInstance((Object)$content) | $composer.changed(focusedIndex22) | $composer.changed(columns) | $composer.changed((Object)$gridState) | $composer.changed(revealMargin);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                $saved = object17;
                Integer invalid$iv32 = n2;
                it$iv = object16;
                $restoring$delegate = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($content, focusedIndex22, columns, $gridState, revealMargin, (MutableState<Boolean>)$restoring$delegate, (MutableState<SearchZone>)$zone$delegate, null){
                    private Object L$0;
                    private int label;
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $revealMargin;
                    private /* synthetic */ MutableState<Boolean> $restoring$delegate;
                    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$content = var1_1;
                        this.$focusedIndex = var2_2;
                        this.$columns = var3_3;
                        this.$gridState = $gridState;
                        this.$revealMargin = $revealMargin;
                        this.$restoring$delegate = $restoring$delegate;
                        this.$zone$delegate = $zone$delegate;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object $result) {
                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$14(this.$restoring$delegate) || DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$2(this.$zone$delegate) != SearchZone.Results || !(((Collection)this.$content.getItems()).isEmpty() == false)) ** GOTO lbl42
                                section = this.$content.sectionAt(this.$focusedIndex);
                                if (section == null || this.$focusedIndex - section.getFrom() >= this.$columns) ** GOTO lbl33
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)section);
                                this.label = 1;
                                var6_4 = (Continuation)this;
                                var5_5 = this.$revealMargin;
                                var4_6 = this.$content.gridIndex(section.getFrom()) - 1;
                                $result = this.$gridState;
                                if (var4_6 < 0) ** GOTO lbl26
                                var8_7 /* !! */  = $result.getLayoutInfo().getVisibleItemsInfo();
                                for (Iterable var8_7 : var8_7 /* !! */ ) {
                                    var9_10 = (LazyGridItemInfo)var8_7 /* !! */ ;
                                    if (!(var9_10.getIndex() == var4_6)) continue;
                                    v0 /* !! */  = var8_7 /* !! */ ;
                                    ** GOTO lbl22
                                }
                                v0 /* !! */  = null;
lbl22:
                                // 2 sources

                                var7_9 = (LazyGridItemInfo)v0 /* !! */ ;
                                var8_8 = -$result.getLayoutInfo().getBeforeContentPadding();
                                var5_5 = var7_9 == null || IntOffset.getY-impl((long)var7_9.getOffset-nOcc-ac()) - var5_5 < var8_8 ? 1 : 0;
                                if (var5_5 != 0 && (v1 /* !! */  = LazyGridState.animateScrollToItem$default((LazyGridState)$result, (int)var4_6, (int)0, (Continuation)var6_4, (int)2, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ** GOTO lbl27
lbl26:
                                // 2 sources

                                v1 /* !! */  = Unit.INSTANCE;
lbl27:
                                // 2 sources

                                if (v1 /* !! */  == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl33
                            }
                            case 1: {
                                section = (SearchSection)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
lbl33:
                                // 3 sources

                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                this.label = 2;
                                if (GridRevealKt.revealItem(this.$gridState, this.$content.gridIndex(this.$focusedIndex), this.$columns, this.$revealMargin, (Continuation<? super Unit>)((Continuation)this)) == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl42
                            }
                            case 2: {
                                (SearchSection)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl42:
                                // 3 sources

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
                };
                object16 = it$iv;
                n2 = invalid$iv32;
                object17 = $saved;
                value$iv2 = $restoring$delegate;
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object13 = value$iv2;
            } else {
                object13 = value$iv2;
            }
            value$iv2 = object13;
            EffectsKt.LaunchedEffect((Object)object16, (Object)n2, (Object)object17, (Function2)object13, (Composer)$composer, (int)0);
            Object object18 = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)$picker$delegate), DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate) != SearchZone.Field, $composer, 6, 0);
            $this$cache$iv2 = $composer;
            boolean invalid$iv4 = $composer.changed((Object)$pick) | $composer.changed((Object)$actions) | $composer.changedInstance((Object)$filters) | $composer.changed((Object)$leaveToRail) | $composer.changed($filterCount) | $composer.changedInstance((Object)$content) | $composer.changed((Object)$query) | $composer.changed(focusedIndex22) | $composer.changed(columns);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object18;
                object18 = it$iv;
                value$iv2 = (Function1)new Function1<KeyEvent, Boolean>((MutableState<PickerState>)$picker$delegate, (Function1<? super Integer, Unit>)$pick, $actions, $filters, (MutableState<SearchZone>)$zone$delegate, (Function0<Unit>)$leaveToRail, $filterCount, $filterIndex$delegate, $content, $query, focusedIndex22, columns, (MutableState<String>)$focusedKey$delegate){
                    private /* synthetic */ MutableState<PickerState> $picker$delegate;
                    private /* synthetic */ Function1<Integer, Unit> $pick;
                    private /* synthetic */ SearchActions $actions;
                    private /* synthetic */ FilterOptions $filters;
                    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
                    private /* synthetic */ Function0<Unit> $leaveToRail;
                    private /* synthetic */ int $filterCount;
                    private /* synthetic */ MutableIntState $filterIndex$delegate;
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ String $query;
                    private /* synthetic */ int $focusedIndex;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ MutableState<String> $focusedKey$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$picker$delegate = var1_1;
                        this.$pick = var2_2;
                        this.$actions = var3_3;
                        this.$filters = $filters;
                        this.$zone$delegate = $zone$delegate;
                        this.$leaveToRail = $leaveToRail;
                        this.$filterCount = $filterCount;
                        this.$filterIndex$delegate = $filterIndex$delegate;
                        this.$content = $content;
                        this.$query = $query;
                        this.$focusedIndex = $focusedIndex;
                        this.$columns = $columns;
                        this.$focusedKey$delegate = $focusedKey$delegate;
                    }

                    private Boolean invoke-ZmokQxo(Object event) {
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$11(this.$picker$delegate) != null) {
                            DesktopSearchScreenKt.access$DesktopSearchScreen$handlePicker(this.$pick, this.$actions, this.$filters, this.$picker$delegate, event);
                            return Boolean.TRUE;
                        }
                        return switch (DesktopSearchScreen.5.3.WhenMappings.$EnumSwitchMapping$0[DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$2(this.$zone$delegate).ordinal()]) {
                            case 1 -> false;
                            case 2 -> DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleFilters(this.$leaveToRail, this.$filterCount, this.$filterIndex$delegate, this.$content, this.$zone$delegate, this.$actions, this.$filters, this.$picker$delegate, this.$query, event);
                            case 3 -> {
                                void var1_1;
                                yield DesktopSearchScreenKt.access$DesktopSearchScreen$lambda$26$handleResults(this.$content, this.$focusedIndex, this.$columns, this.$leaveToRail, this.$query, this.$actions, this.$zone$delegate, this.$focusedKey$delegate, var1_1);
                            }
                            default -> throw new NoWhenBranchMatchedException();
                        };
                    }
                };
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object12 = value$iv2;
            } else {
                object12 = value$iv2;
            }
            value$iv2 = (Function1)object12;
            value$iv2 = KeyInputModifierKt.onKeyEvent((Modifier)object18, (Function1)value$iv2);
            Composer $composer$iv = $composer;
            Object verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Object horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 focusedIndex22 = ComposeUiNode.Companion.getConstructor();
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
            ColumnScope $this$DesktopSearchScreen_u24lambda_u2426_u245 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string3 = string2 = $query;
            SearchContent searchContent = $content;
            boolean bl = $state.getLoading();
            boolean bl2 = $searching;
            if (!bl2) {
                object11 = "Escribe un nombre o combina filtros";
            } else if (bl && searchContent.getItems().isEmpty()) {
                object11 = "Buscando\u2026";
            } else if (searchContent.getItems().isEmpty()) {
                object11 = "Sin resultados";
            } else {
                int n3 = searchContent.getItems().size();
                String string4 = n3 == 1 ? "resultado" : "resultados";
                object11 = StringsKt.isBlank((CharSequence)string2) ? n3 + " " + string4 + " con tus filtros" : n3 + " " + string4 + " para \u201c" + ((Object)StringsKt.trim((CharSequence)string2)).toString() + "\u201d";
            }
            boolean bl3 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate) == SearchZone.Field;
            Object object19 = $searchFocus;
            localMap$iv$iv = $composer2;
            boolean invalid$iv5 = $composer2.changed((Object)$query) | $composer2.changed((Object)$actions) | $composer2.changedInstance((Object)$content);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object19;
                boolean bl4 = bl3;
                modifier$iv$iv2 = object11;
                verticalArrangement$iv = string3;
                horizontalAlignment$iv = () -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$0$0($query, $actions, $content, $zone$delegate);
                string3 = verticalArrangement$iv;
                object11 = modifier$iv$iv2;
                bl3 = bl4;
                object19 = it$iv2;
                value$iv = horizontalAlignment$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object10 = value$iv;
            } else {
                object10 = it$iv2;
            }
            Function0 function04 = value$iv = (Function0)object10;
            $this$cache$iv = $composer2;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                horizontalAlignment$iv = function04;
                it$iv2 = object19;
                boolean bl5 = bl3;
                modifier$iv$iv2 = object11;
                verticalArrangement$iv = string3;
                function03 = () -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$1$0($zone$delegate);
                string3 = verticalArrangement$iv;
                object11 = modifier$iv$iv2;
                bl3 = bl5;
                object19 = it$iv2;
                function04 = horizontalAlignment$iv;
                value$iv = function03;
                $this$cache$iv.updateRememberedValue(value$iv);
                object9 = value$iv;
            } else {
                object9 = it$iv2;
            }
            Function0 function05 = value$iv = (Function0)object9;
            $this$cache$iv = $composer2;
            invalid$iv5 = $composer2.changedInstance((Object)$content);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv5 || it$iv2 == Composer.Companion.getEmpty()) {
                function03 = function05;
                horizontalAlignment$iv = function04;
                it$iv2 = object19;
                boolean bl6 = bl3;
                modifier$iv$iv2 = object11;
                verticalArrangement$iv = string3;
                kFunction = (KFunction)new Function0<Unit>($content, (MutableState<SearchZone>)$zone$delegate){
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$content = var1_1;
                        this.$zone$delegate = var2_2;
                        super(0, Intrinsics.Kotlin.class, "toResults", "DesktopSearchScreen$toResults(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopSearchScreenKt.access$DesktopSearchScreen$toResults(this.$content, this.$zone$delegate);
                    }
                };
                string3 = verticalArrangement$iv;
                object11 = modifier$iv$iv2;
                bl3 = bl6;
                object19 = it$iv2;
                function04 = horizontalAlignment$iv;
                function05 = function03;
                value$iv = kFunction;
                $this$cache$iv.updateRememberedValue(value$iv);
                object8 = value$iv;
            } else {
                object8 = it$iv2;
            }
            value$iv = (KFunction)object8;
            value$iv = value$iv;
            $this$cache$iv = function05;
            Function0 invalid$iv2 = function04;
            FieldKeys fieldKeys = new FieldKeys((Function0<Unit>)invalid$iv2, (Function0<Unit>)$this$cache$iv, (Function0<Unit>)value$iv);
            $this$cache$iv = $composer2;
            invalid$iv6 = $composer2.changed((Object)$actions);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv6 || it$iv2 == Composer.Companion.getEmpty()) {
                FieldKeys invalid$iv6 = fieldKeys;
                it$iv2 = object19;
                boolean bl7 = bl3;
                modifier$iv$iv2 = object11;
                verticalArrangement$iv = string3;
                value$iv = (KFunction)new Function1<String, Unit>($actions){
                    private /* synthetic */ SearchActions $actions;
                    {
                        void var1_1;
                        this.$actions = var1_1;
                        super(1, Intrinsics.Kotlin.class, "setQuery", "DesktopSearchScreen$setQuery(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Ljava/lang/String;)V", 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        DesktopSearchScreenKt.access$DesktopSearchScreen$setQuery(this.$actions, (String)var1_1);
                    }
                };
                string3 = verticalArrangement$iv;
                object11 = modifier$iv$iv2;
                bl3 = bl7;
                object19 = it$iv2;
                fieldKeys = invalid$iv6;
                $this$cache$iv.updateRememberedValue(value$iv);
                object7 = value$iv;
            } else {
                object7 = it$iv2;
            }
            value$iv = (KFunction)object7;
            Function1 function1 = (Function1)value$iv;
            $this$cache$iv = $composer2;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = function1;
                FieldKeys invalid$iv6 = fieldKeys;
                it$iv2 = object19;
                boolean bl8 = bl3;
                modifier$iv$iv2 = object11;
                verticalArrangement$iv = string3;
                horizontalAlignment$iv = arg_0 -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$4$0($zone$delegate, arg_0);
                string3 = verticalArrangement$iv;
                object11 = modifier$iv$iv2;
                bl3 = bl8;
                object19 = it$iv2;
                fieldKeys = invalid$iv6;
                function1 = value$iv;
                value$iv = horizontalAlignment$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv2;
            }
            value$iv = (Function1)object6;
            SearchHeroKt.SearchHero(string3, (String)object11, bl3, object19, fieldKeys, (Function1<? super String, Unit>)function1, (Function1<? super Boolean, Unit>)value$iv, null, (Composer)$composer2, 1575936, 128);
            value$iv = DesktopSearchScreenKt.DesktopSearchScreen$lambda$8($filterIndex$delegate);
            ((Number)value$iv).intValue();
            verticalArrangement$iv = $filters;
            Object object20 = verticalArrangement$iv;
            Object object21 = Boolean.valueOf(DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate) == SearchZone.Filters) != false ? value$iv : null;
            $this$cache$iv = $composer2;
            int invalid$iv7 = $composer2.changedInstance((Object)$filters);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier$iv$iv2 = object21;
                verticalArrangement$iv = object20;
                Function1 function12 = arg_0 -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$6$0($zone$delegate, $filterIndex$delegate, $filters, $picker$delegate, arg_0);
                object20 = verticalArrangement$iv;
                object21 = modifier$iv$iv2;
                value$iv = function12;
                $this$cache$iv.updateRememberedValue(value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv2;
            }
            value$iv = (Function1)object5;
            Function1 function13 = value$iv;
            $this$cache$iv = $composer2;
            invalid$iv7 = $composer2.changed((Object)$actions);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                Function1 function14 = function13;
                modifier$iv$iv2 = object21;
                verticalArrangement$iv = object20;
                it$iv2 = () -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$7$0($actions, $filterIndex$delegate);
                object20 = verticalArrangement$iv;
                object21 = modifier$iv$iv2;
                function13 = function14;
                value$iv = it$iv2;
                $this$cache$iv.updateRememberedValue(value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv2;
            }
            value$iv = (Function0)object4;
            SearchFilterRowKt.SearchFilterRow((FilterOptions)object20, (Integer)object21, (Function1<? super FilterKind, Unit>)function13, (Function0<Unit>)value$iv, null, (Composer)$composer2, FilterOptions.$stable, 16);
            SearchContent searchContent2 = $content;
            boolean bl9 = $searching;
            boolean bl10 = $state.getLoading();
            Object object22 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate);
            int n4 = columns;
            Object object23 = var2_2;
            String string5 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$5((MutableState<String>)$focusedKey$delegate);
            $this$cache$iv = $composer2;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                horizontalAlignment$iv = string5;
                value$iv = object23;
                invalid$iv7 = n4;
                it$iv2 = object22;
                boolean bl11 = bl10;
                boolean modifier$iv$iv2 = bl9;
                verticalArrangement$iv = searchContent2;
                function03 = arg_0 -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$8$0($zone$delegate, $focusedKey$delegate, arg_0);
                searchContent2 = verticalArrangement$iv;
                bl9 = modifier$iv$iv2;
                bl10 = bl11;
                object22 = it$iv2;
                n4 = invalid$iv7;
                object23 = value$iv;
                string5 = horizontalAlignment$iv;
                value$iv = function03;
                $this$cache$iv.updateRememberedValue(value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv2;
            }
            value$iv = (Function1)object3;
            Function1 function15 = value$iv;
            $this$cache$iv = $composer2;
            invalid$iv7 = $composer2.changedInstance((Object)$content) | $composer2.changed((Object)$actions);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                function03 = function15;
                horizontalAlignment$iv = string5;
                value$iv = object23;
                invalid$iv7 = n4;
                it$iv2 = object22;
                boolean bl12 = bl10;
                boolean modifier$iv$iv2 = bl9;
                verticalArrangement$iv = searchContent2;
                kFunction = arg_0 -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$5$9$0($content, $actions, $focusedKey$delegate, arg_0);
                searchContent2 = verticalArrangement$iv;
                bl9 = modifier$iv$iv2;
                bl10 = bl12;
                object22 = it$iv2;
                n4 = invalid$iv7;
                object23 = value$iv;
                string5 = horizontalAlignment$iv;
                function15 = function03;
                value$iv = kFunction;
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            value$iv = (Function1)object2;
            Function1 function16 = value$iv;
            $this$cache$iv = $composer2;
            invalid$iv7 = $composer2.changedInstance((Object)$content) | $composer2.changed((Object)$actions);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 != 0 || it$iv2 == Composer.Companion.getEmpty()) {
                SearchContent searchContent3;
                kFunction = function16;
                function03 = function15;
                horizontalAlignment$iv = string5;
                value$iv = object23;
                int n5 = n4;
                it$iv2 = object22;
                boolean bl13 = bl10;
                boolean modifier$iv$iv2 = bl9;
                verticalArrangement$iv = searchContent2;
                searchContent3 = (KFunction)new Function1<SearchItem, Unit>(searchContent3, $actions, (MutableState<String>)$focusedKey$delegate){
                    private /* synthetic */ SearchContent $content;
                    private /* synthetic */ SearchActions $actions;
                    private /* synthetic */ MutableState<String> $focusedKey$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$content = var1_1;
                        this.$actions = var2_2;
                        this.$focusedKey$delegate = var3_3;
                        super(1, Intrinsics.Kotlin.class, "removeFromHistory", "DesktopSearchScreen$removeFromHistory(Lcom/darkdeveloper/kawaiianimes/ui/search/SearchContent;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/search/SearchItem;)V", 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(SearchItem p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        DesktopSearchScreenKt.access$DesktopSearchScreen$removeFromHistory(this.$content, this.$actions, this.$focusedKey$delegate, (SearchItem)var1_1);
                    }
                };
                searchContent2 = verticalArrangement$iv;
                bl9 = modifier$iv$iv2;
                bl10 = bl13;
                object22 = it$iv2;
                n4 = n5;
                object23 = value$iv;
                string5 = horizontalAlignment$iv;
                function15 = function03;
                function16 = kFunction;
                value$iv = searchContent3;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            KFunction kFunction2 = (KFunction)object;
            DesktopSearchScreenKt.ResultsPane(searchContent2, bl9, bl10, object22, n4, (LazyGridState)object23, string5, (Function1<? super SearchItem, Unit>)function15, (Function1<? super Anime, Unit>)function16, (Function1<? super SearchItem, Unit>)((Function1)kFunction2), $actions.getOnClearHistory(), ColumnScope.weight$default((ColumnScope)$this$DesktopSearchScreen_u24lambda_u2426_u245, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)var1_1, 0xC00000, 0, 0);
            $composer$iv$iv$iv.endNode();
            Object object24 = DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)$picker$delegate);
            PickerState pickerState = DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)$picker$delegate);
            if (pickerState != null) {
                void it;
                horizontalAlignment$iv = pickerState;
                PickerState modifier$iv$iv2 = object24;
                set2 = SearchFilters.selectedIds(it.getKind(), $filters);
                object24 = modifier$iv$iv2;
            } else {
                set2 = set = null;
            }
            if (set2 == null) {
                set = SetsKt.emptySet();
            }
            void v43 = var3_3;
            $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                var1_1 = v43;
                Set<String> set3 = set;
                it$iv = object24;
                Function0 function06 = () -> DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$7$0($picker$delegate);
                object24 = it$iv;
                set = set3;
                v43 = var1_1;
                Function0 value$iv3 = function06;
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                function02 = value$iv3;
            } else {
                function02 = function0;
            }
            function0 = function02;
            SearchFilterPickerKt.SearchFilterPicker((PickerState)object24, set, (Function1<? super Integer, Unit>)v43, (Function0<Unit>)function0, $composer, 3072);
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
    private static final Unit DesktopSearchScreen$lambda$27(SearchUiState $state, SearchActions $actions, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen($state, (SearchActions)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResultsPane$lambda$1(SearchContent $content, boolean $searching, boolean $loading, SearchZone $zone, int $columns, LazyGridState $gridState, String $focusedKey, Function1 $onFocus, Function1 $onClick, Function1 $onRemoveFromHistory, Function0 $onClearHistory, Modifier $modifier, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopSearchScreenKt.ResultsPane($content, (boolean)var1_1, (boolean)var2_2, (SearchZone)var3_3, $columns, $gridState, $focusedKey, (Function1<? super SearchItem, Unit>)$onFocus, (Function1<? super Anime, Unit>)$onClick, (Function1<? super SearchItem, Unit>)$onRemoveFromHistory, (Function0<Unit>)$onClearHistory, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$lambda$9(MutableIntState $filterIndex$delegate, int n) {
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$9($filterIndex$delegate, (int)var1_1);
    }

    public static final /* synthetic */ int access$DesktopSearchScreen$lambda$8(MutableIntState $filterIndex$delegate) {
        return DesktopSearchScreenKt.DesktopSearchScreen$lambda$8($filterIndex$delegate);
    }

    public static final /* synthetic */ String access$DesktopSearchScreen$lambda$5(MutableState $focusedKey$delegate) {
        return DesktopSearchScreenKt.DesktopSearchScreen$lambda$5((MutableState<String>)$focusedKey$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$lambda$6(MutableState $focusedKey$delegate, String string2) {
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen$lambda$6((MutableState<String>)$focusedKey$delegate, (String)var1_1);
    }

    public static final /* synthetic */ SearchZone access$DesktopSearchScreen$lambda$2(MutableState $zone$delegate) {
        return DesktopSearchScreenKt.DesktopSearchScreen$lambda$2((MutableState<SearchZone>)$zone$delegate);
    }

    public static final /* synthetic */ boolean access$DesktopSearchScreen$lambda$14(MutableState $restoring$delegate) {
        MutableState mutableState = $restoring$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ void access$DesktopSearchScreen$lambda$15(MutableState $restoring$delegate, boolean bl) {
        boolean bl2 = false;
        MutableState mutableState = $restoring$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    public static final /* synthetic */ PickerState access$DesktopSearchScreen$lambda$11(MutableState $picker$delegate) {
        return DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)$picker$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$handlePicker(Function1 pick, SearchActions $actions, FilterOptions filters, MutableState picker$delegate, Object event) {
        void var3_3;
        Object object = event;
        Function1 function1 = pick;
        PickerState pickerState = DesktopSearchScreenKt.DesktopSearchScreen$lambda$11((MutableState<PickerState>)var3_3);
        if (pickerState == null) {
            return;
        }
        PickerState pickerState2 = pickerState;
        int n = SearchFilters.options(pickerState2.getKind()).size();
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, pickerState2.move(-1, n));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, pickerState2.move(1, n));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, PickerState.copy$default$58cd2275(pickerState2, null, 0, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, PickerState.copy$default$58cd2275(pickerState2, null, n - 1, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            function1.invoke((Object)pickerState2.getCursor());
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var2_2;
            void var1_1;
            var1_1.getOnFilters().invoke((Object)SearchFilters.clear(pickerState2.getKind(), (FilterOptions)var2_2));
            if (!pickerState2.getKind().getMulti()) {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, null);
                return;
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$12((MutableState<PickerState>)var3_3, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$DesktopSearchScreen$lambda$26$handleFilters(Function0 leaveToRail, int filterCount, MutableIntState filterIndex$delegate, SearchContent content, MutableState zone$delegate, SearchActions $actions, FilterOptions filters, MutableState picker$delegate, String query, Object event) {
        Object object = event;
        String string2 = query;
        MutableState mutableState = picker$delegate;
        FilterOptions filterOptions = filters;
        SearchActions searchActions = $actions;
        MutableState mutableState2 = zone$delegate;
        Object object2 = leaveToRail;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)var2_5) == 0) {
                object2.invoke();
            } else {
                void v0 = var2_5;
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$9((MutableIntState)v0, DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)v0) - 1);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            void var1_2;
            void v1 = var2_5;
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$9((MutableIntState)v1, RangesKt.coerceAtMost((int)(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)v1) + 1), (int)(var1_2 - true)));
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$toResults((SearchContent)var3_6, (MutableState<SearchZone>)mutableState2);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState2, SearchZone.Field);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void v2 = var2_5;
            var3_6 = mutableState;
            var2_5 = filterOptions;
            void var1_3 = v2;
            object2 = searchActions;
            if (FilterCursor.isClear(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)var1_3))) {
                object2.getOnClearFilters().invoke();
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$9((MutableIntState)var1_3, 0);
            } else {
                FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)var1_3));
                if (filterKind != null) {
                    object2 = filterKind;
                    DesktopSearchScreenKt.DesktopSearchScreen$openPicker(var2_5, (MutableState<PickerState>)var3_6, (FilterKind)((Object)object2));
                }
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            FilterOptions filterOptions2 = var2_5;
            var2_5 = filterOptions;
            SearchActions searchActions2 = searchActions;
            object2 = filterOptions2;
            FilterKind filterKind = FilterCursor.kind(DesktopSearchScreenKt.DesktopSearchScreen$lambda$8((MutableIntState)object2));
            if (filterKind != null) {
                var3_6 = filterKind;
                searchActions2.getOnFilters().invoke((Object)SearchFilters.clear((FilterKind)((Object)var3_6), var2_5));
            }
        } else {
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(object);
            if (c == null) {
                return false;
            }
            char c2 = c.charValue();
            DesktopSearchScreenKt.DesktopSearchScreen$startField(string2, searchActions, (MutableState<SearchZone>)mutableState2, String.valueOf(c2));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$DesktopSearchScreen$lambda$26$handleResults(SearchContent content, int focusedIndex, int columns, Function0 leaveToRail, String query, SearchActions $actions, MutableState zone$delegate, MutableState focusedKey$delegate, Object event) {
        void var1_2;
        Object object = event;
        MutableState mutableState = focusedKey$delegate;
        MutableState mutableState2 = zone$delegate;
        SearchActions searchActions = $actions;
        String string2 = query;
        SearchContent searchContent = content;
        SearchItem searchItem = (SearchItem)CollectionsKt.getOrNull(searchContent.getItems(), (int)var1_2);
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (SearchNav.isFirstColumn(searchContent, (int)var1_2, (int)var2_5)) {
                void var3_6;
                var3_6.invoke();
            } else {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.Left);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.Right);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.Down);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.Up);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.Home);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$26$moveInGrid(searchContent, (int)var1_2, (int)var2_5, (MutableState<SearchZone>)mutableState2, (MutableState<String>)mutableState, SearchMove.End);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
            SearchItem searchItem2 = searchItem;
            if (searchItem2 != null) {
                SearchItem searchItem3 = searchItem2;
                DesktopSearchScreenKt.DesktopSearchScreen$openAnime(searchActions, (MutableState<String>)mutableState, searchItem3);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState2, SearchZone.Field);
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            if (((CharSequence)string2).length() > 0) {
                DesktopSearchScreenKt.DesktopSearchScreen$setQuery(searchActions, StringsKt.dropLast((String)string2, (int)1));
            } else {
                DesktopSearchScreenKt.DesktopSearchScreen$lambda$3((MutableState<SearchZone>)mutableState2, SearchZone.Field);
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ())) {
            SearchSection searchSection = searchContent.sectionAt((int)var1_2);
            if ((searchSection != null ? searchSection.getKind() : null) == SectionKind.History) {
                if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)object)) {
                    searchActions.getOnClearHistory().invoke();
                } else {
                    SearchItem searchItem4 = searchItem;
                    if (searchItem4 != null) {
                        SearchItem searchItem5 = searchItem4;
                        DesktopSearchScreenKt.DesktopSearchScreen$removeFromHistory(searchContent, searchActions, (MutableState<String>)mutableState, searchItem5);
                    }
                }
            }
        } else {
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(object);
            if (c == null) {
                return false;
            }
            char c2 = c.charValue();
            DesktopSearchScreenKt.DesktopSearchScreen$startField(string2, searchActions, (MutableState<SearchZone>)mutableState2, String.valueOf(c2));
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$toResults(SearchContent content, MutableState zone$delegate) {
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen$toResults(content, (MutableState<SearchZone>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$setQuery(SearchActions $actions, String value) {
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen$setQuery($actions, (String)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopSearchScreen$removeFromHistory(SearchContent content, SearchActions $actions, MutableState focusedKey$delegate, SearchItem item) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopSearchScreenKt.DesktopSearchScreen$removeFromHistory(content, (SearchActions)var1_1, (MutableState<String>)var2_2, (SearchItem)var3_3);
    }
}

