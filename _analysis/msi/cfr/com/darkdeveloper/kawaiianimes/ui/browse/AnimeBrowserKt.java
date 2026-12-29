/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.grid.GridCells
 *  androidx.compose.foundation.lazy.grid.GridCells$Fixed
 *  androidx.compose.foundation.lazy.grid.LazyGridDslKt
 *  androidx.compose.foundation.lazy.grid.LazyGridItemScope
 *  androidx.compose.foundation.lazy.grid.LazyGridScope
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.foundation.lazy.grid.LazyGridStateKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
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
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.graphics.Color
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
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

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
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeFilters;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseChoices;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowsePicker;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowsePickers;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultCardKt;
import com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbarKt;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0086\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u00f0\u0001\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162;\u0010\u0017\u001a7\u0012\u0013\u0012\u00110\u0010\u00a2\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u000b0\u0018\u00a2\u0006\u0002\b\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f22\b\u0002\u0010 \u001a,\u0012\u0004\u0012\u00020\u000e\u0012\"\u0012 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014j\u0004\u0018\u0001`#\u00a2\u0006\u0002\b\u001d\u00a2\u0006\u0002\b\"0\u00142\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00100\u0014H\u0001b\u0002\b\u001db\f\b'\u0012\b\b(\u0012\u0004\b\b()\u00a2\u0006\u0002\u0010&\u001a/\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0003b\u0002\b\u001db\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u00a2\u0006\u0002\u0010/\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00063\u00b2\u0006\n\u00104\u001a\u000205X\u008a\u008e\u0002\u00b2\u0006\n\u00106\u001a\u00020\u0001X\u008a\u008e\u0002\u00b2\u0006\n\u00107\u001a\u00020\u0001X\u008a\u008e\u0002\u00b2\u0006\n\u00108\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\f\u00109\u001a\u0004\u0018\u00010:X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001b\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2={"SEARCH", "", "SORT", "TYPE", "STATUS", "YEAR", "CLEAR", "NO_TOOLBAR", "COLLAPSE_AFTER_PX", "MAX_YEARS", "AnimeBrowser", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "loading", "", "spec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "onAnimeClick", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "header", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "collapsed", "visibleCount", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "badge", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "onExtraKey", "Landroidx/compose/ui/input/key/KeyEvent;", "(Ljava/util/List;ZLcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_:[_]]]", "EmptyMessage", "text", "", "pose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "toolbarIndex", "focusedIndex", "searchFocused", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePicker;"})
@SourceDebugExtension(value={"SMAP\nAnimeBrowser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeBrowser.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:327\n1047#2,6:333\n1047#2,6:339\n1047#2,6:345\n1047#2,6:352\n1047#2,3:358\n1050#2,3:367\n1047#2,3:370\n1050#2,3:379\n1047#2,6:382\n1047#2,6:388\n1047#2,6:394\n1047#2,6:490\n1047#2,6:499\n1047#2,6:505\n1047#2,6:514\n1047#2,6:552\n1047#2,6:558\n1047#2,6:564\n1047#2,6:570\n1047#2,6:612\n1047#2,6:626\n1047#2,6:632\n75#3:351\n75#3:496\n777#4:361\n873#4:362\n2091#4,3:363\n874#4:366\n777#4:373\n873#4:374\n2091#4,3:375\n874#4:378\n777#4:511\n873#4,2:512\n70#5:400\n68#5,8:401\n77#5:473\n70#5:576\n67#5,9:577\n77#5:621\n81#6,6:409\n88#6,6:424\n81#6,6:443\n88#6,6:458\n96#6:468\n96#6:472\n81#6,6:530\n88#6,6:545\n81#6,6:586\n88#6,6:601\n96#6:620\n96#6:624\n402#7,9:415\n411#7:430\n402#7,9:449\n411#7:464\n412#7,2:466\n412#7,2:470\n402#7,9:536\n411#7:551\n402#7,9:592\n411#7:607\n412#7,2:618\n412#7,2:622\n142#8:431\n142#8:465\n142#8:498\n154#8:608\n154#8:609\n154#8:610\n142#8:611\n87#9:432\n83#9,10:433\n94#9:469\n87#9:520\n84#9,9:521\n94#9:625\n85#10:474\n117#10,2:475\n85#10:483\n117#10,2:484\n85#10:486\n117#10,2:487\n85#10:489\n78#11:477\n111#11,2:478\n78#11:480\n111#11,2:481\n1#12:497\n*S KotlinDebug\n*F\n+ 1 AnimeBrowser.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt\n*L\n74#1:303,6\n75#1:309,6\n78#1:315,6\n79#1:321,6\n80#1:327,6\n81#1:333,6\n82#1:339,6\n83#1:345,6\n86#1:352,6\n87#1:358,3\n87#1:367,3\n88#1:370,3\n88#1:379,3\n89#1:382,6\n90#1:388,6\n99#1:394,6\n270#1:490,6\n107#1:499,6\n108#1:505,6\n213#1:514,6\n233#1:552,6\n237#1:558,6\n241#1:564,6\n242#1:570,6\n264#1:612,6\n284#1:626,6\n285#1:632,6\n84#1:351\n105#1:496\n87#1:361\n87#1:362\n87#1:363,3\n87#1:366\n88#1:373\n88#1:374\n88#1:375,3\n88#1:378\n110#1:511\n110#1:512,2\n292#1:400\n292#1:401,8\n292#1:473\n252#1:576\n252#1:577,9\n252#1:621\n292#1:409,6\n292#1:424,6\n293#1:443,6\n293#1:458,6\n293#1:468\n292#1:472\n209#1:530,6\n209#1:545,6\n252#1:586,6\n252#1:601,6\n252#1:620\n209#1:624\n292#1:415,9\n292#1:430\n293#1:449,9\n293#1:464\n293#1:466,2\n292#1:470,2\n209#1:536,9\n209#1:551\n252#1:592,9\n252#1:607\n252#1:618,2\n209#1:622,2\n295#1:431\n297#1:465\n105#1:498\n260#1:608\n261#1:609\n262#1:610\n262#1:611\n293#1:432\n293#1:433,10\n293#1:469\n209#1:520\n209#1:521,9\n209#1:625\n79#1:474\n79#1:475,2\n82#1:483\n82#1:484,2\n83#1:486\n83#1:487,2\n90#1:489\n80#1:477\n80#1:478,2\n81#1:480\n81#1:481,2\n*E\n"})
public final class AnimeBrowserKt {
    private static final int SEARCH = 0;
    private static final int SORT = 1;
    private static final int TYPE = 2;
    private static final int STATUS = 3;
    private static final int YEAR = 4;
    private static final int CLEAR = 5;
    private static final int NO_TOOLBAR = -1;
    private static final int COLLAPSE_AFTER_PX = 40;
    private static final int MAX_YEARS = 15;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_:[_]]]")
    @FunctionKeyMeta(key=456149968, startOffset=2789, endOffset=13313)
    public static final void AnimeBrowser(List<Anime> animes, boolean loading, BrowseSpec spec, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit> header, Modifier modifier, Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> badge, Function1<? super KeyEvent, Boolean> onExtraKey, Composer $composer, int $changed, int n) {
        int $dirty;
        block72: {
            int n2;
            int n3;
            block71: {
                block70: {
                    block69: {
                        int n4;
                        int n5;
                        block68: {
                            block67: {
                                block66: {
                                    int n6;
                                    int n7;
                                    block65: {
                                        block64: {
                                            Intrinsics.checkNotNullParameter(animes, (String)"animes");
                                            Intrinsics.checkNotNullParameter((Object)spec, (String)"spec");
                                            Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
                                            Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
                                            Intrinsics.checkNotNullParameter(header, (String)"header");
                                            $composer = $composer.startRestartGroup(456149968);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed(loading) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= $composer.changed((Object)spec) ? 256 : 128;
                                            }
                                            if (($changed & 0xC00) == 0) {
                                                $dirty |= $composer.changedInstance(onAnimeClick) ? 2048 : 1024;
                                            }
                                            if (($changed & 0x6000) == 0) {
                                                $dirty |= $composer.changedInstance(onBack) ? 16384 : 8192;
                                            }
                                            if (($changed & 0x30000) == 0) {
                                                $dirty |= $composer.changedInstance(header) ? 131072 : 65536;
                                            }
                                            if ((n & 0x40) == 0) break block64;
                                            n7 = $dirty;
                                            n6 = 0x180000;
                                            break block65;
                                        }
                                        if (($changed & 0x180000) != 0) break block66;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 0x100000 : 524288;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x80) == 0) break block67;
                                n5 = $dirty;
                                n4 = 0xC00000;
                                break block68;
                            }
                            if (($changed & 0xC00000) != 0) break block69;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(badge) ? 0x800000 : 0x400000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x100) == 0) break block70;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block71;
                }
                if (($changed & 0x6000000) != 0) break block72;
                n3 = $dirty;
                n2 = $composer.changedInstance(onExtraKey) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Object[] objectArray;
            Object object2;
            State $this$cache$iv2;
            Object object3;
            Object $this$any$iv;
            List $this$cache$iv3;
            List list;
            Anime anime;
            Object object4;
            List<Anime> list2;
            Iterable<Anime> value$iv;
            Composer $this$cache$iv4;
            void this_$iv;
            Object object5;
            Object object6;
            Object value$iv2;
            Iterator iterator;
            Object object7;
            Object object8;
            Object value$iv3;
            FocusRequester focusRequester;
            Object object9;
            Function1 function1;
            Function1 value$iv4;
            Object it$iv;
            Composer $this$cache$iv5;
            if ((n & 0x40) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x80) != 0) {
                Object object10;
                $this$cache$iv5 = $composer;
                it$iv = $this$cache$iv5.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv4 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv4);
                    object10 = value$iv4;
                } else {
                    object10 = it$iv;
                }
                badge = function1 = (Function1)object10;
            }
            if ((n & 0x100) != 0) {
                Object object11;
                $this$cache$iv5 = $composer;
                it$iv = $this$cache$iv5.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv4 = AnimeBrowser.2.1.INSTANCE;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv4);
                    object11 = value$iv4;
                } else {
                    object11 = it$iv;
                }
                onExtraKey = function1 = (Function1)object11;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)456149968, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
            }
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Composer $this$cache$iv6 = $composer;
            Object it$iv2 = $this$cache$iv6.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                FocusRequester value$iv5 = new FocusRequester();
                $this$cache$iv6.updateRememberedValue((Object)value$iv5);
                object9 = value$iv5;
            } else {
                object9 = it$iv2;
            }
            FocusRequester searchFocus = focusRequester = (FocusRequester)object9;
            Composer $this$cache$iv7 = $composer;
            Object it$iv3 = $this$cache$iv7.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), null, (int)2, null);
                $this$cache$iv7.updateRememberedValue(value$iv3);
                object8 = value$iv3;
            } else {
                object8 = it$iv3;
            }
            $this$cache$iv6 = (MutableState)object8;
            MutableState filters$delegate = $this$cache$iv6;
            Composer $this$cache$iv8 = $composer;
            Object it$iv4 = $this$cache$iv8.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotIntStateKt.mutableIntStateOf((int)-1);
                $this$cache$iv8.updateRememberedValue(value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv4;
            }
            $this$cache$iv7 = (MutableIntState)object7;
            MutableIntState toolbarIndex$delegate = $this$cache$iv7;
            Composer $this$cache$iv9 = $composer;
            Iterator it$iv5 = $this$cache$iv9.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableIntState value$iv6 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv9.updateRememberedValue((Object)value$iv6);
                iterator = value$iv6;
            } else {
                iterator = it$iv5;
            }
            $this$cache$iv8 = (MutableIntState)iterator;
            MutableIntState focusedIndex$delegate = $this$cache$iv8;
            Composer $this$cache$iv10 = $composer;
            Object it$iv6 = $this$cache$iv10.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv10.updateRememberedValue(value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv6;
            }
            $this$cache$iv9 = (MutableState)object6;
            MutableState searchFocused$delegate = $this$cache$iv9;
            Composer $this$cache$iv11 = $composer;
            Object it$iv7 = $this$cache$iv11.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                MutableState value$iv7 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv11.updateRememberedValue((Object)value$iv7);
                object5 = value$iv7;
            } else {
                object5 = it$iv7;
            }
            $this$cache$iv10 = (MutableState)object5;
            MutableState picker$delegate = $this$cache$iv10;
            $this$cache$iv11 = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
            it$iv5 = $composer;
            value$iv2 = it$iv5.consume((CompositionLocal)this_$iv);
            Function0 leaveToRail = (Function0)value$iv2;
            it$iv5 = AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)filters$delegate);
            it$iv7 = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(animes)) | $composer.changed((Object)it$iv5);
            Object it$iv8 = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.Companion.getEmpty()) {
                value$iv = AnimeListLogic.apply(animes, AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)filters$delegate));
                $this$cache$iv4.updateRememberedValue(value$iv);
                list2 = value$iv;
            } else {
                list2 = it$iv8;
            }
            it$iv6 = list2;
            List results = it$iv6;
            $this$cache$iv4 = $composer;
            invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(animes);
            it$iv8 = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.Companion.getEmpty()) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                value$iv = (Iterable)AnimeType.getEntries();
                it$iv6 = CollectionsKt.listOf(null);
                void invalid$iv2 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    boolean bl;
                    AnimeType type = (AnimeType)((Object)element$iv$iv);
                    Object $this$any$iv2 = animes;
                    if (!($this$any$iv2 instanceof Collection) || !((Collection)$this$any$iv2).isEmpty()) {
                        $this$any$iv2 = $this$any$iv2.iterator();
                        while ($this$any$iv2.hasNext()) {
                            object4 = $this$any$iv2.next();
                            anime = (Anime)object4;
                            if (!(anime.getType() == type)) continue;
                            bl = true;
                            break;
                        }
                    } else {
                        bl = false;
                    }
                    if (!(bl && type != AnimeType.UNKNOWN)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List value$iv8 = CollectionsKt.plus((Collection)it$iv6, (Iterable)((List)destination$iv$iv));
                $this$cache$iv4.updateRememberedValue((Object)value$iv8);
                list = value$iv8;
            } else {
                Object element$iv$iv;
                list = element$iv$iv;
            }
            it$iv6 = list;
            List typeOptions = it$iv6;
            Composer $this$any$iv2 = $composer;
            boolean invalid$iv32 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(animes);
            Object it$iv9 = $this$cache$iv3.rememberedValue();
            if (invalid$iv32 || it$iv9 == Composer.Companion.getEmpty()) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                it$iv6 = (Iterable)AnimeStatus.getEntries();
                it$iv9 = CollectionsKt.listOf(null);
                void invalid$iv32 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    boolean bl;
                    AnimeStatus status = (AnimeStatus)((Object)element$iv$iv);
                    $this$any$iv = animes;
                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                        object4 = $this$any$iv.iterator();
                        while (object4.hasNext()) {
                            anime = object4.next();
                            $this$any$iv = anime;
                            if (!(((Anime)$this$any$iv).getStatus() == status)) continue;
                            bl = true;
                            break;
                        }
                    } else {
                        bl = false;
                    }
                    if (!bl) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                value$iv3 = CollectionsKt.plus((Collection)it$iv9, (Iterable)((List)destination$iv$iv));
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv9;
            }
            $this$any$iv = (List)object3;
            List statusOptions = $this$any$iv;
            Composer $this$filterTo$iv$iv = $composer;
            boolean invalid$iv4 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(animes);
            Object it$iv10 = $this$cache$iv2.rememberedValue();
            if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                List value$iv9 = CollectionsKt.plus((Collection)CollectionsKt.listOf(null), (Iterable)CollectionsKt.take((Iterable)AnimeListLogic.INSTANCE.years(animes), (int)15));
                $this$cache$iv2.updateRememberedValue((Object)value$iv9);
                object2 = value$iv9;
            } else {
                object2 = it$iv10;
            }
            List yearOptions = $this$cache$iv3 = (List)object2;
            Object $this$cache$iv12 = $composer;
            Object[] it$iv11 = $this$cache$iv12.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                State value$iv10 = SnapshotStateKt.derivedStateOf(() -> AnimeBrowserKt.AnimeBrowser$lambda$22$0(gridState));
                $this$cache$iv12.updateRememberedValue((Object)value$iv10);
                objectArray = value$iv10;
            } else {
                objectArray = it$iv11;
            }
            State collapsed$delegate = $this$cache$iv2 = (State)objectArray;
            $this$cache$iv12 = CollectionsKt.createListBuilder();
            List $this$AnimeBrowser_u24lambda_u2424 = $this$cache$iv12;
            $this$cache$iv12.add(0);
            $this$AnimeBrowser_u24lambda_u2424.add(1);
            if (spec.getAdvancedFilters()) {
                Object[] objectArray2 = new Integer[3];
                it$iv11 = objectArray2;
                objectArray2[0] = 2;
                it$iv11[1] = 3;
                it$iv11[2] = 4;
                $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf((Object[])it$iv11));
            }
            if (AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)filters$delegate).isActive()) {
                $this$AnimeBrowser_u24lambda_u2424.add(5);
            }
            List controls = CollectionsKt.build((List)$this$cache$iv12);
            boolean toolbarOpen = AnimeBrowserKt.AnimeBrowser$lambda$7(toolbarIndex$delegate) != -1;
            Object object12 = controls;
            it$iv10 = $composer;
            boolean invalid$iv5 = $composer.changed(toolbarOpen) | $composer.changedInstance((Object)controls);
            it$iv9 = $this$cache$iv.rememberedValue();
            if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                object12 = it$iv9 = object12;
                Function2 value$iv11 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(toolbarOpen, (List<Integer>)controls, toolbarIndex$delegate, null){
                    private int label;
                    private /* synthetic */ boolean $toolbarOpen;
                    private /* synthetic */ List<Integer> $controls;
                    private /* synthetic */ MutableIntState $toolbarIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$toolbarOpen = var1_1;
                        this.$controls = var2_2;
                        this.$toolbarIndex$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (this.$toolbarOpen && !this.$controls.contains(Boxing.boxInt((int)AnimeBrowserKt.access$AnimeBrowser$lambda$7(this.$toolbarIndex$delegate)))) {
                            AnimeBrowserKt.access$AnimeBrowser$lambda$8(this.$toolbarIndex$delegate, 1);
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
                $this$cache$iv.updateRememberedValue((Object)value$iv11);
                object = value$iv11;
            } else {
                object = it$iv9;
            }
            Function2 function2 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)object12, (Function2)function2, (Composer)$composer, (int)0);
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)ColorKt.Color((long)4278782220L), null, (int)2, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1832335686, (boolean)true, (arg_0, arg_1, arg_2) -> AnimeBrowserKt.AnimeBrowser$lambda$26(results, gridState, typeOptions, statusOptions, yearOptions, onExtraKey, toolbarOpen, controls, leaveToRail, onAnimeClick, onBack, focusedIndex$delegate, collapsed$delegate, spec, searchFocused$delegate, picker$delegate, filters$delegate, toolbarIndex$delegate, searchFocus, header, loading, animes, badge, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3072, (int)6);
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
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeBrowserKt.AnimeBrowser$lambda$27(list, (boolean)var1_1, (BrowseSpec)var2_2, (Function1)var3_3, onBack, header, modifier, badge, onExtraKey, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=865547986, startOffset=13335, endOffset=13771)
    private static final void EmptyMessage(String text, StateMascotPose pose, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(865547986);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)text) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(((Enum)pose).ordinal()) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            void $composer2;
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)865547986, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.EmptyMessage (AnimeBrowser.kt:290)");
            }
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical compositeKeyHash$iv$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            void $composer$iv3 = $composer2;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            StateMascotKt.StateMascot-6a0pyJM(pose, null, Dp.constructor-impl((float)136.0f), (Composer)$composer2, 0x180 | 0xE & $dirty >> 3, 2);
            TextKt.Text-Nvy7gAk((String)text, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)16), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty), (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeBrowserKt.EmptyMessage$lambda$1(string2, (StateMascotPose)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$26$openPicker(BrowseChoices choices, MutableState<AnimeFilters> filters$delegate, MutableState<BrowsePicker> picker$delegate, int control) {
        BrowseChoices browseChoices;
        void var1_1;
        void var3_3;
        AnimeBrowserKt.AnimeBrowser$lambda$17(picker$delegate, new BrowsePicker(control, BrowsePickers.selectedIndex((int)var3_3, AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)var1_1), browseChoices)));
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$26$applyPick(BrowseChoices choices, MutableState<BrowsePicker> picker$delegate, MutableState<AnimeFilters> filters$delegate, MutableIntState focusedIndex$delegate, int index) {
        void var1_1;
        void var3_3;
        BrowseChoices browseChoices;
        void var2_2;
        BrowsePicker browsePicker = AnimeBrowserKt.AnimeBrowser$lambda$16(picker$delegate);
        if (browsePicker == null) {
            return;
        }
        BrowsePicker current = browsePicker;
        AnimeBrowserKt.AnimeBrowser$lambda$5(filters$delegate, BrowsePickers.apply(current.getControl(), index, AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)var2_2), browseChoices));
        AnimeBrowserKt.AnimeBrowser$lambda$11((MutableIntState)var3_3, 0);
        AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$26$handlePicker(BrowseChoices choices, MutableState<BrowsePicker> picker$delegate, MutableState<AnimeFilters> filters$delegate, MutableIntState focusedIndex$delegate, Object event) {
        BrowsePicker browsePicker = AnimeBrowserKt.AnimeBrowser$lambda$16(picker$delegate);
        if (browsePicker == null) {
            return;
        }
        BrowsePicker current = browsePicker;
        int size = BrowsePickers.options(current.getControl(), choices).size();
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17(picker$delegate, BrowsePicker.copy$default$29e4c024(current, 0, RangesKt.coerceAtLeast((int)(current.getCursor() - 1), (int)0), 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17(picker$delegate, BrowsePicker.copy$default$29e4c024(current, 0, RangesKt.coerceAtMost((int)(current.getCursor() + 1), (int)(size - 1)), 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17(picker$delegate, BrowsePicker.copy$default$29e4c024(current, 0, 0, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17(picker$delegate, BrowsePicker.copy$default$29e4c024(current, 0, size - 1, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void var3_3;
            void var2_2;
            BrowseChoices browseChoices;
            AnimeBrowserKt.AnimeBrowser$lambda$26$applyPick(browseChoices, picker$delegate, (MutableState<AnimeFilters>)var2_2, (MutableIntState)var3_3, current.getCursor());
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            void var1_1;
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$26$clearFilters(MutableState<AnimeFilters> filters$delegate, MutableIntState toolbarIndex$delegate) {
        void var1_1;
        MutableState<AnimeFilters> mutableState;
        AnimeBrowserKt.AnimeBrowser$lambda$5(filters$delegate, new AnimeFilters(null, AnimeBrowserKt.AnimeBrowser$lambda$4(mutableState).getSort(), null, null, null, 29));
        AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var1_1, -1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$26$startSearch(FocusRequester searchFocus, MutableState<AnimeFilters> filters$delegate, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, String initial) {
        FocusRequester focusRequester;
        void var3_3;
        void var2_2;
        if (((CharSequence)initial).length() > 0) {
            void var1_1;
            MutableState<AnimeFilters> mutableState = filters$delegate;
            AnimeBrowserKt.AnimeBrowser$lambda$5(mutableState, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4(mutableState), AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)var1_1).getQuery() + initial, null, null, null, null, 30));
        }
        AnimeBrowserKt.AnimeBrowser$lambda$11((MutableIntState)var2_2, 0);
        AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var3_3, 0);
        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)focusRequester, (int)0, (int)1, null);
    }

    private static /* synthetic */ void AnimeBrowser$lambda$26$startSearch$default$144f6278(FocusRequester focusRequester, MutableState mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, String string2, int n) {
        string2 = "";
        AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch(focusRequester, (MutableState<AnimeFilters>)mutableState, mutableIntState, mutableIntState2, string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean AnimeBrowser$lambda$26$handleToolbar(List<Integer> controls, Function0<Unit> leaveToRail, MutableIntState toolbarIndex$delegate, FocusRequester searchFocus, MutableState<AnimeFilters> filters$delegate, MutableIntState focusedIndex$delegate, BrowseChoices choices, MutableState<BrowsePicker> picker$delegate, Object event) {
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            int position = controls.indexOf(AnimeBrowserKt.AnimeBrowser$lambda$7(toolbarIndex$delegate));
            if (position <= 0) {
                void var1_1;
                var1_1.invoke();
            } else {
                AnimeBrowserKt.AnimeBrowser$lambda$8(toolbarIndex$delegate, ((Number)controls.get(position - 1)).intValue());
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            List<Integer> list;
            List<Integer> list2 = controls;
            AnimeBrowserKt.AnimeBrowser$lambda$8(toolbarIndex$delegate, ((Number)list2.get(RangesKt.coerceAtMost((int)(list2.indexOf(AnimeBrowserKt.AnimeBrowser$lambda$7(toolbarIndex$delegate)) + 1), (int)CollectionsKt.getLastIndex(list)))).intValue());
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$8(toolbarIndex$delegate, -1);
        } else if (!Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                switch (AnimeBrowserKt.AnimeBrowser$lambda$7(toolbarIndex$delegate)) {
                    case 0: {
                        AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch$default$144f6278(searchFocus, filters$delegate, focusedIndex$delegate, toolbarIndex$delegate, null, 16);
                        break;
                    }
                    case 5: {
                        AnimeBrowserKt.AnimeBrowser$lambda$26$clearFilters(filters$delegate, toolbarIndex$delegate);
                        break;
                    }
                    default: {
                        void position;
                        AnimeBrowserKt.AnimeBrowser$lambda$26$openPicker((BrowseChoices)position, filters$delegate, picker$delegate, AnimeBrowserKt.AnimeBrowser$lambda$7(toolbarIndex$delegate));
                        break;
                    }
                }
            } else {
                void var2_2;
                void var3_3;
                Character c = TypeToSearchKt.typedCharacter-ZmokQxo(event);
                if (c == null) {
                    return false;
                }
                char typed = c.charValue();
                AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch((FocusRequester)var3_3, filters$delegate, focusedIndex$delegate, (MutableIntState)var2_2, String.valueOf(typed));
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean AnimeBrowser$lambda$26$handleGrid(int columns, Function0<Unit> leaveToRail, List<Anime> results, Function1<? super Anime, Unit> $onAnimeClick, Function0<Unit> $onBack, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, MutableState<AnimeFilters> filters$delegate, FocusRequester searchFocus, Object event) {
        void var2_2;
        void var1_1;
        int n;
        GridMove gridMove;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (GenreGrid.isFirstColumn(AnimeBrowserKt.AnimeBrowser$lambda$10(focusedIndex$delegate), columns)) {
                leaveToRail.invoke();
                return true;
            }
            gridMove = GridMove.Left;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            gridMove = GridMove.Right;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            gridMove = GridMove.Down;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (AnimeBrowserKt.AnimeBrowser$lambda$10(focusedIndex$delegate) < columns) {
                AnimeBrowserKt.AnimeBrowser$lambda$8(toolbarIndex$delegate, 0);
            }
            gridMove = GridMove.Up;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            gridMove = GridMove.Home;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            gridMove = GridMove.End;
        } else {
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                Anime anime = (Anime)CollectionsKt.getOrNull(results, (int)AnimeBrowserKt.AnimeBrowser$lambda$10(focusedIndex$delegate));
                if (anime != null) {
                    void var3_3;
                    var3_3.invoke((Object)anime);
                }
                return true;
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                if (((CharSequence)AnimeBrowserKt.AnimeBrowser$lambda$4(filters$delegate).getQuery()).length() > 0) {
                    MutableState<AnimeFilters> mutableState = filters$delegate;
                    AnimeBrowserKt.AnimeBrowser$lambda$5(mutableState, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4(mutableState), "", null, null, null, null, 30));
                } else {
                    $onBack.invoke();
                }
                return true;
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
                if (((CharSequence)AnimeBrowserKt.AnimeBrowser$lambda$4(filters$delegate).getQuery()).length() > 0) {
                    MutableState<AnimeFilters> mutableState = filters$delegate;
                    AnimeBrowserKt.AnimeBrowser$lambda$5(mutableState, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4(mutableState), StringsKt.dropLast((String)AnimeBrowserKt.AnimeBrowser$lambda$4(filters$delegate).getQuery(), (int)1), null, null, null, null, 30));
                } else {
                    $onBack.invoke();
                }
                return true;
            }
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(event);
            if (c == null) {
                return false;
            }
            int typed = c.charValue();
            AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch(searchFocus, filters$delegate, focusedIndex$delegate, toolbarIndex$delegate, String.valueOf((char)n));
            return true;
        }
        GridMove move2 = gridMove;
        AnimeBrowserKt.AnimeBrowser$lambda$11(focusedIndex$delegate, GenreGrid.next(AnimeBrowserKt.AnimeBrowser$lambda$10(focusedIndex$delegate), (GridMove)var1_1, n, var2_2.size()));
        return true;
    }

    private static final AnimeFilters AnimeBrowser$lambda$4(MutableState<AnimeFilters> $filters$delegate) {
        State state2 = (State)$filters$delegate;
        return (AnimeFilters)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$5(MutableState<AnimeFilters> $filters$delegate, AnimeFilters animeFilters) {
        void var1_1;
        MutableState<AnimeFilters> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int AnimeBrowser$lambda$7(MutableIntState $toolbarIndex$delegate) {
        MutableIntState mutableIntState = (IntState)$toolbarIndex$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$8(MutableIntState $toolbarIndex$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final int AnimeBrowser$lambda$10(MutableIntState $focusedIndex$delegate) {
        MutableIntState mutableIntState = (IntState)$focusedIndex$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$11(MutableIntState $focusedIndex$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final boolean AnimeBrowser$lambda$13(MutableState<Boolean> $searchFocused$delegate) {
        State state2 = (State)$searchFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$14(MutableState<Boolean> $searchFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final BrowsePicker AnimeBrowser$lambda$16(MutableState<BrowsePicker> $picker$delegate) {
        State state2 = (State)$picker$delegate;
        return (BrowsePicker)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeBrowser$lambda$17(MutableState<BrowsePicker> $picker$delegate, BrowsePicker browsePicker) {
        void var1_1;
        MutableState<BrowsePicker> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean AnimeBrowser$lambda$23(State<Boolean> $collapsed$delegate) {
        State<Boolean> state2 = $collapsed$delegate;
        return (Boolean)state2.getValue();
    }

    private static final Function3 AnimeBrowser$lambda$0$0(Anime it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return null;
    }

    private static final boolean AnimeBrowser$lambda$22$0(LazyGridState $gridState) {
        LazyGridState lazyGridState;
        return $gridState.getFirstVisibleItemIndex() > 0 || lazyGridState.getFirstVisibleItemScrollOffset() > 40;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBrowser$lambda$26$5$0$0(MutableState $filters$delegate, MutableIntState $focusedIndex$delegate, String it) {
        void var1_1;
        void var2_2;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        MutableState mutableState2 = mutableState;
        AnimeBrowserKt.AnimeBrowser$lambda$5((MutableState<AnimeFilters>)mutableState2, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState2), (String)var2_2, null, null, null, null, 30));
        AnimeBrowserKt.AnimeBrowser$lambda$11((MutableIntState)var1_1, 0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBrowser$lambda$26$5$1$0(MutableState $searchFocused$delegate, MutableIntState $toolbarIndex$delegate, boolean it) {
        void var2_2;
        boolean bl = it;
        MutableState mutableState = $searchFocused$delegate;
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        if (var2_2 != false) {
            void var1_1;
            AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var1_1, 0);
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$5$2$0(MutableIntState $toolbarIndex$delegate) {
        AnimeBrowserKt.AnimeBrowser$lambda$8($toolbarIndex$delegate, -1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBrowser$lambda$26$5$3$0(MutableIntState $toolbarIndex$delegate, FocusRequester $searchFocus, BrowseChoices $choices, MutableState $filters$delegate, MutableIntState $focusedIndex$delegate, MutableState $picker$delegate, int control) {
        AnimeBrowserKt.AnimeBrowser$lambda$8($toolbarIndex$delegate, control);
        switch (control) {
            case 0: {
                void var1_1;
                AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch$default$144f6278((FocusRequester)var1_1, $filters$delegate, $focusedIndex$delegate, $toolbarIndex$delegate, null, 16);
                break;
            }
            case 5: {
                MutableIntState mutableIntState;
                AnimeBrowserKt.AnimeBrowser$lambda$26$clearFilters((MutableState<AnimeFilters>)$filters$delegate, mutableIntState);
                break;
            }
            default: {
                void var3_3;
                void var2_2;
                AnimeBrowserKt.AnimeBrowser$lambda$26$openPicker((BrowseChoices)var2_2, (MutableState<AnimeFilters>)var3_3, (MutableState<BrowsePicker>)$picker$delegate, control);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object AnimeBrowser$lambda$26$5$4$0$0$0(List $results, int it) {
        void var1_1;
        return ((Anime)$results.get((int)var1_1)).getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeBrowser$lambda$26$5$4$0$0$1$0$0(int $index, MutableIntState $toolbarIndex$delegate, MutableIntState $focusedIndex$delegate) {
        int n;
        void var2_2;
        AnimeBrowserKt.AnimeBrowser$lambda$8($toolbarIndex$delegate, -1);
        AnimeBrowserKt.AnimeBrowser$lambda$11((MutableIntState)var2_2, n);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-716427113, startOffset=12447, endOffset=13044)
    private static final Unit AnimeBrowser$lambda$26$5$4$0$0$1(List $results, boolean $toolbarOpen2, Function1 $onAnimeClick, Function1 $badge, MutableIntState $focusedIndex$delegate, MutableIntState $toolbarIndex$delegate, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$items, (String)"$this$items");
        int $dirty = $changed;
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x91) != 144, $dirty & 1)) {
            Object object;
            void var3_4;
            void var2_3;
            Object object2;
            Function0 function0;
            void $this$cache$iv;
            Object anime;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-716427113, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeBrowser.kt:265)");
            }
            Object object3 = anime = (Anime)$results.get(index);
            boolean bl = index == AnimeBrowserKt.AnimeBrowser$lambda$10($focusedIndex$delegate) && !$toolbarOpen2;
            Composer $toolbarOpen2 = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                boolean it$iv2 = bl;
                Anime anime2 = object3;
                $focusedIndex$delegate = () -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$4$0$0$1$0$0(index, $toolbarIndex$delegate, $focusedIndex$delegate);
                object3 = anime2;
                bl = it$iv2;
                MutableIntState value$iv = $focusedIndex$delegate;
                function0.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            function0 = (Function0)object2;
            ResultCardKt.ResultCard((Anime)object3, bl, (Function0<Unit>)function0, (Function1<? super Anime, Unit>)var2_3, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)var3_4.invoke(object)), $composer, Anime.$stable, 0);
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
    private static final Unit AnimeBrowser$lambda$26$5$4$0$0(List $results, boolean $toolbarOpen, Function1 $onAnimeClick, Function1 $badge, MutableIntState $focusedIndex$delegate, MutableIntState $toolbarIndex$delegate, LazyGridScope $this$LazyVerticalGrid) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        Intrinsics.checkNotNullParameter((Object)$this$LazyVerticalGrid, (String)"$this$LazyVerticalGrid");
        LazyGridScope.items$default((LazyGridScope)$this$LazyVerticalGrid, (int)$results.size(), arg_0 -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$4$0$0$0($results, arg_0), null, null, (Function4)((Function4)ComposableLambdaKt.composableLambdaInstance((int)-716427113, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$4$0$0$1(list, (boolean)var1_1, (Function1)var2_2, (Function1)var3_3, $focusedIndex$delegate, $toolbarIndex$delegate, arg_0, arg_1, arg_2, arg_3))), (int)12, null);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$8$0(MutableState $picker$delegate) {
        AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)$picker$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1832335686, startOffset=4734, endOffset=13311)
    private static final Unit AnimeBrowser$lambda$26(List $results, LazyGridState $gridState, List $typeOptions, List $statusOptions, List $yearOptions, Function1 $onExtraKey, boolean $toolbarOpen, List $controls, Function0 $leaveToRail, Function1 $onAnimeClick, Function0 $onBack, MutableIntState $focusedIndex$delegate, State $collapsed$delegate, BrowseSpec $spec, MutableState $searchFocused$delegate, MutableState $picker$delegate, MutableState $filters$delegate, MutableIntState $toolbarIndex$delegate, FocusRequester $searchFocus, Function4 $header, boolean $loading, List $animes, Function1 $badge, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            Object object;
            Object object2;
            Object value$iv;
            Composer $this$cache$iv;
            Object object3;
            void var2_4;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv;
            Object object4;
            Function1 value$iv2;
            void $this$cache$iv2;
            Object object5;
            Object object6;
            AnimeSort $this$filterTo$iv$iv;
            Object object7;
            Integer n;
            Integer n2;
            Object object8;
            Function2 value$iv3;
            Object object9;
            Object $this$cache$iv3;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1832335686, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser.<anonymous> (AnimeBrowser.kt:103)");
            }
            int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal $dirty2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            Object object10 = composer.consume((CompositionLocal)this_$iv);
            composer = (Density)object10;
            int revealMargin22 = composer.roundToPx-0680j_4(Dp.constructor-impl((float)28.0f));
            Integer n3 = $results.size();
            composer = $composer;
            boolean invalid$iv22 = $composer.changedInstance((Object)$results);
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                object9 = n3;
                n3 = object9;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<Anime>)$results, $focusedIndex$delegate, null){
                    private int label;
                    private /* synthetic */ List<Anime> $results;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$results = var1_1;
                        this.$focusedIndex$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AnimeBrowserKt.access$AnimeBrowser$lambda$11(this.$focusedIndex$delegate, RangesKt.coerceIn((int)AnimeBrowserKt.access$AnimeBrowser$lambda$10(this.$focusedIndex$delegate), (int)0, (int)RangesKt.coerceAtLeast((int)(this.$results.size() - 1), (int)0)));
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
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object8 = value$iv3;
            } else {
                object8 = it$iv;
            }
            Function2 invalid$iv22 = (Function2)object8;
            EffectsKt.LaunchedEffect((Object)n3, (Function2)invalid$iv22, (Composer)$composer, (int)0);
            Integer n4 = AnimeBrowserKt.AnimeBrowser$lambda$10($focusedIndex$delegate);
            Integer n5 = columns;
            Integer n6 = $results.size();
            Boolean bl = AnimeBrowserKt.AnimeBrowser$lambda$23((State<Boolean>)$collapsed$delegate);
            $this$cache$iv3 = $composer;
            boolean invalid$iv32 = $composer.changed((Object)$gridState) | $composer.changed(columns) | $composer.changed(revealMargin22);
            it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                Boolean bl2 = bl;
                n2 = n6;
                n = n5;
                object9 = n4;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($gridState, columns, revealMargin22, $focusedIndex$delegate, null){
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ int $revealMargin;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$gridState = var1_1;
                        this.$columns = var2_2;
                        this.$revealMargin = var3_3;
                        this.$focusedIndex$delegate = $focusedIndex$delegate;
                        super(2, $completion);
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
                                if (GridRevealKt.revealItem(this.$gridState, AnimeBrowserKt.access$AnimeBrowser$lambda$10(this.$focusedIndex$delegate), this.$columns, this.$revealMargin, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                };
                n4 = object9;
                n5 = n;
                n6 = n2;
                bl = bl2;
                value$iv3 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv;
            }
            Object invalid$iv32 = (Function2)object7;
            EffectsKt.LaunchedEffect((Object)n4, (Object)n5, (Object)n6, (Object)bl, (Function2)invalid$iv32, (Composer)$composer, (int)0);
            $this$cache$iv3 = (Iterable)AnimeSort.getEntries();
            Iterable revealMargin22 = $this$cache$iv3;
            Collection destination$iv$iv = new ArrayList();
            invalid$iv32 = $this$filterTo$iv$iv.iterator();
            while (invalid$iv32.hasNext()) {
                Object element$iv$iv = invalid$iv32.next();
                $this$filterTo$iv$iv = (AnimeSort)((Object)element$iv$iv);
                if (!($this$filterTo$iv$iv != AnimeSort.ListAdded || $spec.getDefaultSort() == AnimeSort.ListAdded)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List sorts = (List)destination$iv$iv;
            BrowseChoices choices = new BrowseChoices(sorts, $typeOptions, $statusOptions, $yearOptions);
            Object object11 = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, (Boolean)(object6 = (State)(object5 = $searchFocused$delegate)).getValue() == false, $composer, 6, 1);
            sorts = $onExtraKey;
            destination$iv$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)choices) | $composer.changed((Object)sorts) | $composer.changed($toolbarOpen) | $composer.changedInstance((Object)$controls) | $composer.changed((Object)$leaveToRail) | $composer.changed(columns) | $composer.changedInstance((Object)$results) | $composer.changed((Object)$onAnimeClick) | $composer.changed($onBack);
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                object9 = object11;
                object11 = object9;
                value$iv2 = (Function1)new Function1<KeyEvent, Boolean>((Function1<? super KeyEvent, Boolean>)$onExtraKey, $toolbarOpen, (MutableState<BrowsePicker>)$picker$delegate, choices, (MutableState<AnimeFilters>)$filters$delegate, $focusedIndex$delegate, (List<Integer>)$controls, (Function0<Unit>)$leaveToRail, $toolbarIndex$delegate, $searchFocus, columns, (List<Anime>)$results, (Function1<? super Anime, Unit>)$onAnimeClick, (Function0<Unit>)$onBack){
                    private /* synthetic */ Function1<KeyEvent, Boolean> $onExtraKey;
                    private /* synthetic */ boolean $toolbarOpen;
                    private /* synthetic */ MutableState<BrowsePicker> $picker$delegate;
                    private /* synthetic */ BrowseChoices $choices;
                    private /* synthetic */ MutableState<AnimeFilters> $filters$delegate;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    private /* synthetic */ List<Integer> $controls;
                    private /* synthetic */ Function0<Unit> $leaveToRail;
                    private /* synthetic */ MutableIntState $toolbarIndex$delegate;
                    private /* synthetic */ FocusRequester $searchFocus;
                    private /* synthetic */ int $columns;
                    private /* synthetic */ List<Anime> $results;
                    private /* synthetic */ Function1<Anime, Unit> $onAnimeClick;
                    private /* synthetic */ Function0<Unit> $onBack;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onExtraKey = var1_1;
                        this.$toolbarOpen = var2_2;
                        this.$picker$delegate = var3_3;
                        this.$choices = $choices;
                        this.$filters$delegate = $filters$delegate;
                        this.$focusedIndex$delegate = $focusedIndex$delegate;
                        this.$controls = $controls;
                        this.$leaveToRail = $leaveToRail;
                        this.$toolbarIndex$delegate = $toolbarIndex$delegate;
                        this.$searchFocus = $searchFocus;
                        this.$columns = $columns;
                        this.$results = $results;
                        this.$onAnimeClick = $onAnimeClick;
                        this.$onBack = $onBack;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (AnimeBrowserKt.access$AnimeBrowser$lambda$16(this.$picker$delegate) != null) {
                            AnimeBrowserKt.access$AnimeBrowser$lambda$26$handlePicker(this.$choices, this.$picker$delegate, this.$filters$delegate, this.$focusedIndex$delegate, event);
                            return Boolean.TRUE;
                        }
                        if (((Boolean)this.$onExtraKey.invoke((Object)KeyEvent.box-impl((Object)event))).booleanValue()) {
                            return Boolean.TRUE;
                        }
                        return this.$toolbarOpen ? AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleToolbar(this.$controls, this.$leaveToRail, this.$toolbarIndex$delegate, this.$searchFocus, this.$filters$delegate, this.$focusedIndex$delegate, this.$choices, this.$picker$delegate, event) : AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleGrid(this.$columns, this.$leaveToRail, this.$results, this.$onAnimeClick, this.$onBack, this.$focusedIndex$delegate, this.$toolbarIndex$delegate, this.$filters$delegate, this.$searchFocus, var1_1);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv2;
            }
            $this$filterTo$iv$iv = (Function1)object4;
            sorts = KeyInputModifierKt.onKeyEvent((Modifier)object11, (Function1)$this$filterTo$iv$iv);
            Composer $composer$iv2 = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            $statusOptions = modifier$iv;
            value$iv2 = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv22 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            $leaveToRail = ComposeUiNode.Companion.getConstructor();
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv22, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope $this$AnimeBrowser_u24lambda_u2426_u245 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $header.invoke((Object)AnimeBrowserKt.AnimeBrowser$lambda$23((State<Boolean>)$collapsed$delegate), (Object)$results.size(), (Object)$composer2, (Object)0);
            if (!$loading && !((Collection)$animes).isEmpty()) {
                Object object12;
                Object object13;
                Function0 function0;
                Object object14;
                Function1 function1;
                Function1 function12;
                Object object15;
                Function1 value$iv4;
                Function1 function13;
                AnimeFilters animeFilters;
                int n7;
                $composer2.startReplaceGroup(0xD6444D);
                AnimeFilters compositeKeyHash$iv$iv2 = AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)$filters$delegate);
                int localMap$iv$iv22 = $toolbarOpen ? AnimeBrowserKt.AnimeBrowser$lambda$7($toolbarIndex$delegate) : -1;
                $this$Layout_u24lambda_u240$iv$iv = AnimeListLogic.typeLabel(AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)$filters$delegate).getType());
                $onBack = AnimeListLogic.statusLabel(AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)$filters$delegate).getStatus());
                String string2 = AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)$filters$delegate).getYear();
                if (string2 == null) {
                    string2 = "Todos";
                }
                String string3 = string2;
                boolean bl3 = $spec.getAdvancedFilters();
                AnimeFilters animeFilters2 = compositeKeyHash$iv$iv2;
                int n8 = localMap$iv$iv22;
                Object object16 = $searchFocus;
                Object object17 = $this$Layout_u24lambda_u240$iv$iv;
                Object object18 = $onBack;
                String string4 = string3;
                void $this$cache$iv4 = $composer2;
                Object it$iv3 = $this$cache$iv4.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    String localMap$iv$iv22 = string4;
                    it$iv3 = object18;
                    $onBack = object17;
                    string3 = object16;
                    n7 = n8;
                    animeFilters = animeFilters2;
                    function13 = arg_0 -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$0$0($filters$delegate, $focusedIndex$delegate, arg_0);
                    animeFilters2 = animeFilters;
                    n8 = n7;
                    object16 = string3;
                    object17 = $onBack;
                    object18 = it$iv3;
                    string4 = localMap$iv$iv22;
                    value$iv4 = function13;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object15 = value$iv4;
                } else {
                    object15 = it$iv3;
                }
                Function1 function14 = function12 = (Function1)object15;
                $this$cache$iv4 = $composer2;
                it$iv3 = $this$cache$iv4.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    function13 = function14;
                    String localMap$iv$iv22 = string4;
                    it$iv3 = object18;
                    $onBack = object17;
                    string3 = object16;
                    n7 = n8;
                    animeFilters = animeFilters2;
                    function1 = arg_0 -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$1$0($searchFocused$delegate, $toolbarIndex$delegate, arg_0);
                    animeFilters2 = animeFilters;
                    n8 = n7;
                    object16 = string3;
                    object17 = $onBack;
                    object18 = it$iv3;
                    string4 = localMap$iv$iv22;
                    function14 = function13;
                    value$iv4 = function1;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object14 = value$iv4;
                } else {
                    object14 = it$iv3;
                }
                Function1 function15 = function12 = (Function1)object14;
                $this$cache$iv4 = $composer2;
                it$iv3 = $this$cache$iv4.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    function1 = function15;
                    function13 = function14;
                    String localMap$iv$iv22 = string4;
                    it$iv3 = object18;
                    $onBack = object17;
                    string3 = object16;
                    n7 = n8;
                    animeFilters = animeFilters2;
                    function0 = () -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$2$0($toolbarIndex$delegate);
                    animeFilters2 = animeFilters;
                    n8 = n7;
                    object16 = string3;
                    object17 = $onBack;
                    object18 = it$iv3;
                    string4 = localMap$iv$iv22;
                    function14 = function13;
                    function15 = function1;
                    value$iv4 = function0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object13 = value$iv4;
                } else {
                    object13 = it$iv3;
                }
                function12 = (Function0)object13;
                Function0 function02 = function12;
                $this$cache$iv4 = $composer2;
                boolean invalid$iv42 = $composer2.changedInstance((Object)choices);
                it$iv3 = $this$cache$iv4.rememberedValue();
                if (invalid$iv42 || it$iv3 == Composer.Companion.getEmpty()) {
                    function0 = function02;
                    function1 = function15;
                    function13 = function14;
                    String invalid$iv42 = string4;
                    it$iv3 = object18;
                    $onBack = object17;
                    string3 = object16;
                    n7 = n8;
                    animeFilters = animeFilters2;
                    Function1 function16 = arg_0 -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$3$0($toolbarIndex$delegate, $searchFocus, choices, $filters$delegate, $focusedIndex$delegate, $picker$delegate, arg_0);
                    animeFilters2 = animeFilters;
                    n8 = n7;
                    object16 = string3;
                    object17 = $onBack;
                    object18 = it$iv3;
                    string4 = invalid$iv42;
                    function14 = function13;
                    function15 = function1;
                    function02 = function0;
                    value$iv4 = function16;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object12 = value$iv4;
                } else {
                    object12 = it$iv3;
                }
                function12 = (Function1)object12;
                ResultsToolbarKt.ResultsToolbar(animeFilters2, n8, object16, (String)object17, (String)object18, string4, (Function1<? super String, Unit>)function14, (Function1<? super Boolean, Unit>)function15, (Function0<Unit>)function02, (Function1<? super Integer, Unit>)function12, bl3, (Composer)$composer2, 114819456, 0, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(15210238);
                $composer2.endReplaceGroup();
            }
            Modifier $this$cache$iv5 = ColumnScope.weight$default((ColumnScope)$this$AnimeBrowser_u24lambda_u2426_u245, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv4 = $composer2;
            Alignment invalid$iv42 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)invalid$iv42, (boolean)false);
            invalid$iv42 = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var78_72 = $composer$iv = $composer$iv$iv$iv2;
            BoxScope $this$AnimeBrowser_u24lambda_u2426_u245_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            if ($loading) {
                $composer.startReplaceGroup(1841938313);
                long l = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)$this$AnimeBrowser_u24lambda_u2426_u245_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (long)l, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)48, (int)60);
                $composer.endReplaceGroup();
            } else if ($animes.isEmpty()) {
                $composer.startReplaceGroup(197968884);
                AnimeBrowserKt.EmptyMessage($spec.getEmptyText(), StateMascotPose.EmptyBox, (Composer)$composer, 48);
                $composer.endReplaceGroup();
            } else if ($results.isEmpty()) {
                $composer.startReplaceGroup(197971956);
                AnimeBrowserKt.EmptyMessage($spec.getNoMatchText(), StateMascotPose.Search, (Composer)$composer, 48);
                $composer.endReplaceGroup();
            } else {
                Object object19;
                void $this$cache$iv6;
                void var1_1;
                $composer.startReplaceGroup(1842280801);
                GridCells.Fixed fixed = new GridCells.Fixed(columns);
                Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
                Arrangement.HorizontalOrVertical horizontalOrVertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)20.0f));
                Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                GridCells gridCells = (GridCells)fixed;
                Modifier modifier2 = modifier;
                void v25 = var1_1;
                PaddingValues paddingValues2 = paddingValues;
                boolean bl4 = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical2;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
                Object v30 = null;
                boolean bl5 = false;
                Object v32 = null;
                Object v33 = null;
                Function1 function1 = $badge;
                void var88_81 = $composer;
                boolean invalid$iv5 = $composer.changedInstance((Object)$results) | $composer.changed($toolbarOpen) | $composer.changed((Object)$onAnimeClick) | $composer.changed((Object)function1);
                Object it$iv4 = $this$cache$iv6.rememberedValue();
                if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                    List list;
                    Arrangement.Horizontal horizontal2 = horizontal;
                    Arrangement.Vertical vertical2 = vertical;
                    PaddingValues paddingValues3 = paddingValues2;
                    void var94_87 = v25;
                    Modifier modifier3 = modifier2;
                    GridCells gridCells2 = gridCells;
                    Function1 function17 = arg_0 -> AnimeBrowserKt.AnimeBrowser$lambda$26$5$4$0$0(list, $toolbarOpen, $onAnimeClick, $badge, $focusedIndex$delegate, $toolbarIndex$delegate, arg_0);
                    gridCells = gridCells2;
                    modifier2 = modifier3;
                    v25 = var94_87;
                    paddingValues2 = paddingValues3;
                    bl4 = false;
                    vertical = vertical2;
                    horizontal = horizontal2;
                    v30 = null;
                    bl5 = false;
                    v32 = null;
                    v33 = null;
                    Function1 value$iv5 = function17;
                    $this$cache$iv6.updateRememberedValue((Object)value$iv5);
                    object19 = value$iv5;
                } else {
                    object19 = it$iv4;
                }
                Function1 function18 = (Function1)object19;
                LazyGridDslKt.LazyVerticalGrid((GridCells)gridCells, (Modifier)modifier2, (LazyGridState)v25, (PaddingValues)paddingValues2, (boolean)bl4, (Arrangement.Vertical)vertical, (Arrangement.Horizontal)horizontal, v30, (boolean)bl5, v32, v33, (Function1)function18, (Composer)$composer, (int)1772592, (int)0, (int)1936);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            var2_4.endNode();
            BrowsePicker browsePicker = AnimeBrowserKt.AnimeBrowser$lambda$16((MutableState<BrowsePicker>)$picker$delegate);
            if (browsePicker != null) {
                BrowsePicker it = browsePicker;
                BrowseChoices browseChoices = choices;
                AnimeFilters animeFilters = AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)$filters$delegate);
                object6 = it;
                object5 = BrowsePickers.INSTANCE;
                Intrinsics.checkNotNullParameter((Object)object6, (String)"picker");
                Intrinsics.checkNotNullParameter((Object)animeFilters, (String)"filters");
                Intrinsics.checkNotNullParameter((Object)browseChoices, (String)"choices");
                object3 = new OptionPickerContent(BrowsePickers.title(((BrowsePicker)object6).getControl()), BrowsePickers.options(((BrowsePicker)object6).getControl(), browseChoices), SetsKt.setOf((Object)BrowsePickers.selectedIndex(((BrowsePicker)object6).getControl(), animeFilters, browseChoices)), ((BrowsePicker)object6).getCursor(), false);
            } else {
                object3 = null;
            }
            measurePolicy$iv = $composer;
            boolean invalid$iv6 = $composer.changedInstance((Object)choices);
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv6 || it$iv5 == Composer.Companion.getEmpty()) {
                object3 = object9 = object3;
                value$iv = (KFunction)new Function1<Integer, Unit>(choices, (MutableState<BrowsePicker>)$picker$delegate, (MutableState<AnimeFilters>)$filters$delegate, $focusedIndex$delegate){
                    private /* synthetic */ BrowseChoices $choices;
                    private /* synthetic */ MutableState<BrowsePicker> $picker$delegate;
                    private /* synthetic */ MutableState<AnimeFilters> $filters$delegate;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$choices = var1_1;
                        this.$picker$delegate = var2_2;
                        this.$filters$delegate = var3_3;
                        this.$focusedIndex$delegate = $focusedIndex$delegate;
                        super(1, Intrinsics.Kotlin.class, "applyPick", "AnimeBrowser$lambda$26$applyPick(Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;I)V", 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        AnimeBrowserKt.access$AnimeBrowser$lambda$26$applyPick(this.$choices, this.$picker$delegate, this.$filters$delegate, this.$focusedIndex$delegate, (int)var1_1);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv5;
            }
            it$iv5 = (KFunction)object2;
            Object object20 = (Function1)it$iv5;
            $this$cache$iv = $composer;
            it$iv5 = $this$cache$iv.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                void var3_5;
                n = object20;
                object9 = object3;
                n2 = () -> AnimeBrowserKt.AnimeBrowser$lambda$26$8$0($picker$delegate);
                object3 = object9;
                object20 = n;
                value$iv = n2;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = var3_5;
            } else {
                object = it$iv5;
            }
            Function0 function03 = (Function0)object;
            OptionPickerModalKt.OptionPickerModal((OptionPickerContent)object3, (Function1<? super Integer, Unit>)object20, (Function0<Unit>)function03, $composer, 384);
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
    private static final Unit AnimeBrowser$lambda$27(List $animes, boolean $loading, BrowseSpec $spec, Function1 $onAnimeClick, Function0 $onBack, Function4 $header, Modifier $modifier, Function1 $badge, Function1 $onExtraKey, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeBrowserKt.AnimeBrowser($animes, (boolean)var1_1, (BrowseSpec)var2_2, (Function1<? super Anime, Unit>)var3_3, (Function0<Unit>)$onBack, (Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit>)$header, $modifier, (Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>>)$badge, (Function1<? super KeyEvent, Boolean>)$onExtraKey, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmptyMessage$lambda$1(String $text, StateMascotPose $pose, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        AnimeBrowserKt.EmptyMessage($text, (StateMascotPose)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$AnimeBrowser$lambda$7(MutableIntState $toolbarIndex$delegate) {
        return AnimeBrowserKt.AnimeBrowser$lambda$7($toolbarIndex$delegate);
    }

    public static final /* synthetic */ void access$AnimeBrowser$lambda$8(MutableIntState $toolbarIndex$delegate, int n) {
        AnimeBrowserKt.AnimeBrowser$lambda$8($toolbarIndex$delegate, 1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeBrowser$lambda$11(MutableIntState $focusedIndex$delegate, int n) {
        void var1_1;
        AnimeBrowserKt.AnimeBrowser$lambda$11($focusedIndex$delegate, (int)var1_1);
    }

    public static final /* synthetic */ int access$AnimeBrowser$lambda$10(MutableIntState $focusedIndex$delegate) {
        return AnimeBrowserKt.AnimeBrowser$lambda$10($focusedIndex$delegate);
    }

    public static final /* synthetic */ BrowsePicker access$AnimeBrowser$lambda$16(MutableState $picker$delegate) {
        return AnimeBrowserKt.AnimeBrowser$lambda$16((MutableState<BrowsePicker>)$picker$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeBrowser$lambda$26$handlePicker(BrowseChoices choices, MutableState picker$delegate, MutableState filters$delegate, MutableIntState focusedIndex$delegate, Object event) {
        void var1_1;
        Object object = event;
        BrowseChoices browseChoices = choices;
        BrowsePicker browsePicker = AnimeBrowserKt.AnimeBrowser$lambda$16((MutableState<BrowsePicker>)var1_1);
        if (browsePicker == null) {
            return;
        }
        BrowsePicker browsePicker2 = browsePicker;
        int n = BrowsePickers.options(browsePicker2.getControl(), browseChoices).size();
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, BrowsePicker.copy$default$29e4c024(browsePicker2, 0, RangesKt.coerceAtLeast((int)(browsePicker2.getCursor() - 1), (int)0), 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, BrowsePicker.copy$default$29e4c024(browsePicker2, 0, RangesKt.coerceAtMost((int)(browsePicker2.getCursor() + 1), (int)(n - 1)), 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, BrowsePicker.copy$default$29e4c024(browsePicker2, 0, 0, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, BrowsePicker.copy$default$29e4c024(browsePicker2, 0, n - 1, 1));
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
            void var3_3;
            void var2_2;
            AnimeBrowserKt.AnimeBrowser$lambda$26$applyPick(browseChoices, (MutableState<BrowsePicker>)var1_1, (MutableState<AnimeFilters>)var2_2, (MutableIntState)var3_3, browsePicker2.getCursor());
            return;
        }
        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$17((MutableState<BrowsePicker>)var1_1, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$AnimeBrowser$lambda$26$handleToolbar(List controls, Function0 leaveToRail, MutableIntState toolbarIndex$delegate, FocusRequester searchFocus, MutableState filters$delegate, MutableIntState focusedIndex$delegate, BrowseChoices choices, MutableState picker$delegate, Object event) {
        Object object = event;
        MutableState mutableState = picker$delegate;
        BrowseChoices browseChoices = choices;
        MutableIntState mutableIntState = focusedIndex$delegate;
        MutableState mutableState2 = filters$delegate;
        List list = controls;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            int n = list.indexOf(AnimeBrowserKt.AnimeBrowser$lambda$7((MutableIntState)var2_2));
            if (n <= 0) {
                void var1_1;
                var1_1.invoke();
            } else {
                AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var2_2, ((Number)list.get(n - 1)).intValue());
            }
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            List list2 = list;
            AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var2_2, ((Number)list2.get(RangesKt.coerceAtMost((int)(list2.indexOf(AnimeBrowserKt.AnimeBrowser$lambda$7((MutableIntState)var2_2)) + 1), (int)CollectionsKt.getLastIndex((List)list)))).intValue());
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
            AnimeBrowserKt.AnimeBrowser$lambda$8((MutableIntState)var2_2, -1);
        } else if (!Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                switch (AnimeBrowserKt.AnimeBrowser$lambda$7((MutableIntState)var2_2)) {
                    case 0: {
                        AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch$default$144f6278((FocusRequester)var3_3, mutableState2, mutableIntState, (MutableIntState)var2_2, null, 16);
                        break;
                    }
                    case 5: {
                        AnimeBrowserKt.AnimeBrowser$lambda$26$clearFilters((MutableState<AnimeFilters>)mutableState2, (MutableIntState)var2_2);
                        break;
                    }
                    default: {
                        AnimeBrowserKt.AnimeBrowser$lambda$26$openPicker(browseChoices, (MutableState<AnimeFilters>)mutableState2, (MutableState<BrowsePicker>)mutableState, AnimeBrowserKt.AnimeBrowser$lambda$7((MutableIntState)var2_2));
                        break;
                    }
                }
            } else {
                Character c = TypeToSearchKt.typedCharacter-ZmokQxo(object);
                if (c == null) {
                    return false;
                }
                char c2 = c.charValue();
                AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch((FocusRequester)var3_3, (MutableState<AnimeFilters>)mutableState2, mutableIntState, (MutableIntState)var2_2, String.valueOf(c2));
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$AnimeBrowser$lambda$26$handleGrid(int columns, Function0 leaveToRail, List results, Function1 $onAnimeClick, Function0 $onBack, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, MutableState filters$delegate, FocusRequester searchFocus, Object event) {
        void var2_2;
        GridMove gridMove;
        GridMove gridMove2;
        Object object = event;
        FocusRequester focusRequester = searchFocus;
        MutableState mutableState = filters$delegate;
        MutableIntState mutableIntState = toolbarIndex$delegate;
        MutableIntState mutableIntState2 = focusedIndex$delegate;
        Function0 function0 = $onBack;
        int n = columns;
        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object);
        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (GenreGrid.isFirstColumn(AnimeBrowserKt.AnimeBrowser$lambda$10(mutableIntState2), n)) {
                gridMove2.invoke();
                return true;
            }
            gridMove = GridMove.Left;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
            gridMove = GridMove.Right;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
            gridMove = GridMove.Down;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (AnimeBrowserKt.AnimeBrowser$lambda$10(mutableIntState2) < n) {
                AnimeBrowserKt.AnimeBrowser$lambda$8(mutableIntState, 0);
            }
            gridMove = GridMove.Up;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
            gridMove = GridMove.Home;
        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
            gridMove = GridMove.End;
        } else {
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                Anime anime = (Anime)CollectionsKt.getOrNull((List)var2_2, (int)AnimeBrowserKt.AnimeBrowser$lambda$10(mutableIntState2));
                if (anime != null) {
                    void var3_3;
                    var3_3.invoke((Object)anime);
                }
                return true;
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                if (((CharSequence)AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState).getQuery()).length() > 0) {
                    MutableState mutableState2 = mutableState;
                    AnimeBrowserKt.AnimeBrowser$lambda$5((MutableState<AnimeFilters>)mutableState2, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState2), "", null, null, null, null, 30));
                } else {
                    function0.invoke();
                }
                return true;
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
                if (((CharSequence)AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState).getQuery()).length() > 0) {
                    MutableState mutableState3 = mutableState;
                    AnimeBrowserKt.AnimeBrowser$lambda$5((MutableState<AnimeFilters>)mutableState3, AnimeFilters.copy$default$64533c1a(AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState3), StringsKt.dropLast((String)AnimeBrowserKt.AnimeBrowser$lambda$4((MutableState<AnimeFilters>)mutableState).getQuery(), (int)1), null, null, null, null, 30));
                } else {
                    function0.invoke();
                }
                return true;
            }
            Character c = TypeToSearchKt.typedCharacter-ZmokQxo(object);
            if (c == null) {
                return false;
            }
            n = c.charValue();
            AnimeBrowserKt.AnimeBrowser$lambda$26$startSearch(focusRequester, (MutableState<AnimeFilters>)mutableState, mutableIntState2, mutableIntState, String.valueOf((char)n));
            return true;
        }
        gridMove2 = gridMove;
        AnimeBrowserKt.AnimeBrowser$lambda$11(mutableIntState2, GenreGrid.next(AnimeBrowserKt.AnimeBrowser$lambda$10(mutableIntState2), gridMove2, n, var2_2.size()));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeBrowser$lambda$26$applyPick(BrowseChoices choices, MutableState picker$delegate, MutableState filters$delegate, MutableIntState focusedIndex$delegate, int index) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeBrowserKt.AnimeBrowser$lambda$26$applyPick(choices, (MutableState<BrowsePicker>)var1_1, (MutableState<AnimeFilters>)var2_2, (MutableIntState)var3_3, index);
    }
}

