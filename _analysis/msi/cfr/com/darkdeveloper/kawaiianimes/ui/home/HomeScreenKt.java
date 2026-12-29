/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.gestures.ScrollExtensionsKt
 *  androidx.compose.foundation.gestures.ScrollableState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListItemInfo
 *  androidx.compose.foundation.lazy.LazyListLayoutInfo
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.StarKt
 *  androidx.compose.material.icons.rounded.TvKt
 *  androidx.compose.material.icons.rounded.VisibilityKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.pulltorefresh.PullToRefreshKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.snapshots.SnapshotStateMap
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.input.pointer.PointerIcon
 *  androidx.compose.ui.input.pointer.PointerIconKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material.icons.rounded.VisibilityKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeIconKt;
import com.darkdeveloper.kawaiianimes.ui.components.EpisodeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBannerKt;
import com.darkdeveloper.kawaiianimes.ui.home.DesktopKeepWatchingCardKt;
import com.darkdeveloper.kawaiianimes.ui.home.HeroSelectionStoreKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeFocusMemory;
import com.darkdeveloper.kawaiianimes.ui.home.HomeFocusMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeLayoutSupportKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeUiState;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import com.darkdeveloper.kawaiianimes.ui.home.KeyboardModeKt;
import com.darkdeveloper.kawaiianimes.ui.home.SectionFocus;
import com.darkdeveloper.kawaiianimes.ui.home.SectionKeys;
import com.darkdeveloper.kawaiianimes.ui.home.component.HomeSkeletonKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u00bd\u0001\u0010\u0000\u001a\u00020\u00012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00032#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u00032#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011H\u0007b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0012\u001a\u001a\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0080@\u00a2\u0006\u0002\u0010 \"\u0016\u0010\u0017\u001a\u00020\u0018X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a\"\u000e\u0010!\u001a\u00020\u001fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u001fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u0016\u0010#\u001a\u00020\u0018X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b$\u0010\u001a\"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)\"\u0016\u0010*\u001a\u00020\u0018X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b+\u0010\u001a\"\u000e\u0010,\u001a\u00020-X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0016\u0010.\u001a\u00020\u0018X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b/\u0010\u001a\"\u000e\u00100\u001a\u00020-X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u00061\u00b2\u0006\n\u00102\u001a\u000203X\u008a\u0084\u0002\u00b2\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002\u00b2\u0006\n\u00106\u001a\u000207X\u008a\u0084\u0002\u00b2\u0006\f\u00108\u001a\u0004\u0018\u000109X\u008a\u008e\u0002\u00b2\u0006\n\u0010:\u001a\u000205X\u008a\u008e\u0002\u00b2\u0006\n\u0010;\u001a\u00020\nX\u008a\u008e\u0002\u00b2\u0006\u0018\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010=X\u008a\u008e\u0002"}, d2={"HomeScreen", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onEpisodeClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "onKeepWatchingClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "onSeeAllClick", "", "Lkotlin/ParameterName;", "name", "category", "onGenreClick", "genreSlug", "onDebugClick", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HOVER_HEADROOM", "Landroidx/compose/ui/unit/Dp;", "getHOVER_HEADROOM", "()F", "F", "ensureItemVisible", "Landroidx/compose/foundation/lazy/LazyListState;", "index", "", "(Landroidx/compose/foundation/lazy/LazyListState;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "HERO_ITEMS", "HEADER_ITEMS", "RING_BLEED", "getRING_BLEED", "NAVIGATION_KEYS", "", "Landroidx/compose/ui/input/key/Key;", "getNAVIGATION_KEYS", "()Ljava/util/Set;", "SECTION_GAP", "getSECTION_GAP", "KEEP_WATCHING_WIDTH_FACTOR", "", "HERO_PLACEHOLDER_HEIGHT", "getHERO_PLACEHOLDER_HEIGHT", "MOUSE_MOVE_THRESHOLD_PX", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeUiState;", "isRefreshing", "", "syncState", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "sectionKeys", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "keyboardMode", "activeSectionId", "scrollRequest", "Lkotlin/Pair;"})
@SourceDebugExtension(value={"SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 12 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 15 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 16 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,476:1\n1047#2,6:477\n1047#2,6:483\n1047#2,6:489\n1047#2,6:495\n1047#2,6:501\n1047#2,3:518\n1050#2,3:529\n1047#2,6:532\n1047#2,6:538\n1047#2,6:544\n1047#2,6:550\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:610\n1047#2,6:616\n1047#2,6:622\n1047#2,6:628\n1047#2,6:634\n1047#2,6:640\n1047#2,6:646\n1047#2,6:746\n1047#2,6:752\n1047#2,6:758\n1047#2,6:769\n1047#2,6:775\n1047#2,6:782\n1047#2,6:788\n1047#2,6:794\n1047#2,6:800\n1047#2,6:807\n1047#2,6:813\n1047#2,6:819\n1047#2,6:825\n1047#2,6:831\n1047#2,6:837\n1047#2,6:843\n1047#2,6:849\n1047#2,6:855\n1047#2,6:861\n1047#2,6:868\n1047#2,6:874\n1047#2,6:880\n1047#2,6:886\n1047#2,6:924\n75#3:507\n54#4:508\n48#4,9:509\n1855#5,8:521\n1745#5:574\n1820#5,3:575\n1745#5:578\n1820#5,3:579\n1745#5:582\n1820#5,3:583\n1745#5:586\n1820#5,3:587\n1745#5:590\n1820#5,3:591\n1745#5:594\n1820#5,3:595\n1745#5:598\n1820#5,3:599\n1745#5:602\n1820#5,3:603\n1745#5:606\n1820#5,3:607\n296#5,2:652\n55#6:654\n85#7:655\n85#8:656\n85#8:657\n85#8:658\n85#8:659\n117#8,2:660\n85#8:662\n117#8,2:663\n85#8:665\n117#8,2:666\n85#8:668\n117#8,2:669\n237#9,5:671\n87#10:676\n83#10,10:677\n94#10:712\n87#10:713\n83#10,10:714\n94#10:768\n81#11,6:687\n88#11,6:702\n96#11:711\n81#11,6:724\n88#11,6:739\n96#11:767\n81#11,6:902\n88#11,6:917\n96#11:932\n402#12,9:693\n411#12,3:708\n402#12,9:730\n411#12:745\n412#12,2:765\n402#12,9:908\n411#12:923\n412#12,2:930\n142#13:764\n142#13:867\n142#13:934\n142#13:935\n142#13:936\n142#13:937\n82#14:781\n1#15:806\n70#16:892\n67#16,9:893\n77#16:933\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt\n*L\n19#1:477,6\n20#1:483,6\n21#1:489,6\n22#1:495,6\n23#1:501,6\n79#1:518,3\n79#1:529,3\n83#1:532,6\n86#1:538,6\n87#1:544,6\n88#1:550,6\n89#1:556,6\n90#1:562,6\n126#1:568,6\n141#1:610,6\n142#1:616,6\n147#1:622,6\n150#1:628,6\n151#1:634,6\n157#1:640,6\n163#1:646,6\n233#1:746,6\n235#1:752,6\n236#1:758,6\n253#1:769,6\n254#1:775,6\n248#1:782,6\n266#1:788,6\n282#1:794,6\n284#1:800,6\n301#1:807,6\n317#1:813,6\n319#1:819,6\n342#1:825,6\n344#1:831,6\n368#1:837,6\n384#1:843,6\n386#1:849,6\n409#1:855,6\n411#1:861,6\n185#1:868,6\n192#1:874,6\n193#1:880,6\n205#1:886,6\n176#1:924,6\n68#1:507\n69#1:508\n69#1:509,9\n80#1:521,8\n131#1:574\n131#1:575,3\n132#1:578\n132#1:579,3\n133#1:582\n133#1:583,3\n134#1:586\n134#1:587,3\n135#1:590\n135#1:591,3\n136#1:594\n136#1:595,3\n137#1:598\n137#1:599,3\n138#1:602\n138#1:603,3\n139#1:606\n139#1:607,3\n443#1:652,2\n453#1:654\n453#1:655\n70#1:656\n71#1:657\n72#1:658\n86#1:659\n86#1:660,2\n88#1:662\n88#1:663,2\n89#1:665\n89#1:666,2\n90#1:668\n90#1:669,2\n158#1:671,5\n207#1:676\n207#1:677,10\n207#1:712\n228#1:713\n228#1:714,10\n228#1:768\n207#1:687,6\n207#1:702,6\n207#1:711\n228#1:724,6\n228#1:739,6\n228#1:767\n172#1:902,6\n172#1:917,6\n172#1:932\n207#1:693,9\n207#1:708,3\n228#1:730,9\n228#1:745\n228#1:765,2\n172#1:908,9\n172#1:923\n172#1:930,2\n238#1:764\n182#1:867\n439#1:934\n465#1:935\n469#1:936\n473#1:937\n255#1:781\n172#1:892\n172#1:893,9\n172#1:933\n*E\n"})
public final class HomeScreenKt {
    private static final float HOVER_HEADROOM = Dp.constructor-impl((float)12.0f);
    private static int HERO_ITEMS = 5;
    private static int HEADER_ITEMS = 1;
    private static final float RING_BLEED = Dp.constructor-impl((float)10.0f);
    private static final Set<Key> NAVIGATION_KEYS;
    private static final float SECTION_GAP;
    private static float KEEP_WATCHING_WIDTH_FACTOR = 0.8f;
    private static final float HERO_PLACEHOLDER_HEIGHT;
    private static float MOUSE_MOVE_THRESHOLD_PX = 2.0f;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1208079220, startOffset=2978, endOffset=20073)
    public static final void HomeScreen(Function1<? super Anime, Unit> onAnimeClick, Function1<? super EpisodeWithAnime, Unit> onEpisodeClick, Function1<? super KeepWatchingItem, Unit> onKeepWatchingClick, Function1<? super String, Unit> onSeeAllClick, Function1<? super String, Unit> onGenreClick, Function0<Unit> onDebugClick, Composer $composer, int $changed, int n) {
        ScopeUpdateScope scopeUpdateScope;
        int $dirty2;
        block106: {
            int n2;
            int n3;
            block105: {
                block104: {
                    block103: {
                        int n4;
                        int n5;
                        block102: {
                            block101: {
                                block100: {
                                    int n6;
                                    int n7;
                                    block99: {
                                        block98: {
                                            block97: {
                                                int n8;
                                                int n9;
                                                block96: {
                                                    block95: {
                                                        block94: {
                                                            int n10;
                                                            int n11;
                                                            block93: {
                                                                block92: {
                                                                    $composer = $composer.startRestartGroup(-1208079220);
                                                                    $dirty2 = $changed;
                                                                    if ((n & 1) == 0) break block92;
                                                                    n11 = $dirty2;
                                                                    n10 = 6;
                                                                    break block93;
                                                                }
                                                                if (($changed & 6) != 0) break block94;
                                                                n11 = $dirty2;
                                                                n10 = $composer.changedInstance(onAnimeClick) ? 4 : 2;
                                                            }
                                                            $dirty2 = n11 | n10;
                                                        }
                                                        if ((n & 2) == 0) break block95;
                                                        n9 = $dirty2;
                                                        n8 = 48;
                                                        break block96;
                                                    }
                                                    if (($changed & 0x30) != 0) break block97;
                                                    n9 = $dirty2;
                                                    n8 = $composer.changedInstance(onEpisodeClick) ? 32 : 16;
                                                }
                                                $dirty2 = n9 | n8;
                                            }
                                            if ((n & 4) == 0) break block98;
                                            n7 = $dirty2;
                                            n6 = 384;
                                            break block99;
                                        }
                                        if (($changed & 0x180) != 0) break block100;
                                        n7 = $dirty2;
                                        n6 = $composer.changedInstance(onKeepWatchingClick) ? 256 : 128;
                                    }
                                    $dirty2 = n7 | n6;
                                }
                                if ((n & 8) == 0) break block101;
                                n5 = $dirty2;
                                n4 = 3072;
                                break block102;
                            }
                            if (($changed & 0xC00) != 0) break block103;
                            n5 = $dirty2;
                            n4 = $composer.changedInstance(onSeeAllClick) ? 2048 : 1024;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block104;
                    n3 = $dirty2;
                    n2 = 196608;
                    break block105;
                }
                if (($changed & 0x30000) != 0) break block106;
                n3 = $dirty2;
                n2 = $composer.changedInstance(onDebugClick) ? 131072 : 65536;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x10493) != 66706, $dirty2 & 1)) {
            Object object;
            Object object2;
            Object object3;
            MutableState mutableState;
            Object object4;
            Object object5;
            Object object6;
            Set set;
            Object value$iv;
            Object it;
            Collection<Object> collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Object object7;
            Object value$iv2;
            Object object8;
            Pair<Integer, Integer> pair;
            Pair[] $this$cache$iv;
            Object object9;
            Object object10;
            MutableState value$iv3;
            Object object11;
            Object object12;
            Object object13;
            MutableState mutableState2;
            MutableState value$iv4;
            MutableState $this$cache$iv2;
            List list;
            Object object14;
            Composer $this$cache$iv3;
            void this_$iv;
            Function1 value$iv5;
            Object it$iv;
            Composer $this$cache$iv4;
            if ((n & 1) != 0) {
                Object object15;
                $this$cache$iv4 = $composer;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv5 = HomeScreenKt::HomeScreen$lambda$0$0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                    object15 = value$iv5;
                } else {
                    object15 = it$iv;
                }
                it$iv = (Function1)object15;
                onAnimeClick = it$iv;
            }
            if ((n & 2) != 0) {
                Object object16;
                $this$cache$iv4 = $composer;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv5 = HomeScreenKt::HomeScreen$lambda$1$0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                    object16 = value$iv5;
                } else {
                    object16 = it$iv;
                }
                it$iv = (Function1)object16;
                onEpisodeClick = it$iv;
            }
            if ((n & 4) != 0) {
                Object object17;
                $this$cache$iv4 = $composer;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv5 = HomeScreenKt::HomeScreen$lambda$2$0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                    object17 = value$iv5;
                } else {
                    object17 = it$iv;
                }
                it$iv = (Function1)object17;
                onKeepWatchingClick = it$iv;
            }
            if ((n & 8) != 0) {
                Object object18;
                $this$cache$iv4 = $composer;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv5 = HomeScreenKt::HomeScreen$lambda$3$0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                    object18 = value$iv5;
                } else {
                    object18 = it$iv;
                }
                it$iv = (Function1)object18;
                onSeeAllClick = it$iv;
            }
            if ((n & 0x10) != 0) {
                Object object19;
                $this$cache$iv4 = $composer;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv5 = HomeScreenKt::HomeScreen$lambda$4$0;
                    $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                    object19 = value$iv5;
                } else {
                    object19 = it$iv;
                }
                it$iv = (Function1)object19;
                onGenreClick = it$iv;
            }
            if ((n & 0x20) != 0) {
                onDebugClick = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1208079220, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen (HomeScreen.kt:66)");
            }
            $this$cache$iv4 = (CompositionLocal)RailFocusKt.getLocalFocusNavigationRail();
            Composer $dirty2 = $composer;
            Object object20 = $dirty2.consume((CompositionLocal)this_$iv);
            Function0 onFocusRail = (Function0)object20;
            Composer $composer$iv = $composer;
            ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
            CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
            Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
            Object object21 = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(HomeViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), null, (CreationExtras)extras$iv, null, (Scope)scope$iv, null);
            HomeViewModel viewModel = (HomeViewModel)((Object)object21);
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getHomeState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State isRefreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.isRefreshing(), null, null, null, (Composer)$composer, (int)0, (int)7);
            FlowExtKt.collectAsStateWithLifecycle(viewModel.getSyncState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            float horizontalPadding = Dimens.INSTANCE.contentPadding-chRvn1I($composer, 6);
            float animeItemWidth = Dimens.INSTANCE.animeItemWidth-chRvn1I($composer, 6);
            float episodeItemWidth = Dimens.INSTANCE.episodeItemWidth-chRvn1I($composer, 6);
            HomeFocusMemory memory = HomeFocusMemoryKt.getDefaultHomeFocusMemory();
            Pair<Integer, Integer> listState = LazyListStateKt.rememberLazyListState((int)memory.getScrollIndex(), (int)memory.getScrollOffset(), (Composer)$composer, (int)0, (int)0);
            object21 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getPopulars();
            List<Anime> list2 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getMostViewed();
            List list3 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getAnimesRecent();
            Composer composer = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getNewForYou();
            Composer composer2 = $composer;
            boolean invalid$iv = $composer.changed(object21) | $composer.changed(list2) | $composer.changed(list3) | $composer.changed(composer);
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Iterable $this$distinctBy$iv = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getPopulars(), (Iterable)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getMostViewed()), (Iterable)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getAnimesRecent()), (Iterable)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getNewForYou());
                HashSet<Integer> set$iv = new HashSet<Integer>();
                ArrayList list$iv = new ArrayList();
                for (Object e$iv : $this$distinctBy$iv) {
                    Anime anime = (Anime)e$iv;
                    Integer key$iv = anime.getId();
                    if (!set$iv.add(key$iv)) continue;
                    list$iv.add(e$iv);
                }
                List value$iv6 = list$iv;
                $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                object14 = value$iv6;
            } else {
                object14 = it$iv2;
            }
            List heroPool = list = (List)object14;
            boolean heroReady = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).isLoaded() && !((Collection)heroPool).isEmpty();
            composer = $composer;
            boolean invalid$iv2 = $composer.changed(heroReady);
            MutableState it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                value$iv4 = heroReady ? HeroSelectionStoreKt.getDefaultHeroSelection().resolve(heroPool, 5) : CollectionsKt.emptyList();
                $this$cache$iv2.updateRememberedValue(value$iv4);
                mutableState2 = value$iv4;
            } else {
                mutableState2 = it$iv3;
            }
            List heroAnimes = list3 = (List)mutableState2;
            Composer $this$cache$iv5 = $composer;
            Object it$iv4 = $this$cache$iv5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv4);
                object13 = value$iv4;
            } else {
                object13 = it$iv4;
            }
            MutableState sectionKeys$delegate = $this$cache$iv2 = (MutableState)object13;
            $this$cache$iv3 = $composer;
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                SnapshotStateMap value$iv7 = SnapshotStateKt.mutableStateMapOf();
                $this$cache$iv3.updateRememberedValue((Object)value$iv7);
                object12 = value$iv7;
            } else {
                object12 = it$iv2;
            }
            $this$cache$iv5 = (SnapshotStateMap)object12;
            SnapshotStateMap focusedIndexes = $this$cache$iv5;
            Composer $this$cache$iv6 = $composer;
            Object it$iv5 = $this$cache$iv6.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState value$iv8 = SnapshotStateKt.mutableStateOf$default((Object)memory.getKeyboardMode(), null, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv8);
                object11 = value$iv8;
            } else {
                object11 = it$iv5;
            }
            $this$cache$iv3 = (MutableState)object11;
            MutableState keyboardMode$delegate = $this$cache$iv3;
            Composer $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)memory.getSectionId(), null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv3);
                object10 = value$iv3;
            } else {
                object10 = it$iv6;
            }
            $this$cache$iv6 = (MutableState)object10;
            MutableState activeSectionId$delegate = $this$cache$iv6;
            Composer $this$cache$iv8 = $composer;
            Object it$iv7 = $this$cache$iv8.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue((Object)value$iv3);
                object9 = value$iv3;
            } else {
                object9 = it$iv7;
            }
            $this$cache$iv7 = (MutableState)object9;
            MutableState scrollRequest$delegate = $this$cache$iv7;
            boolean reserveHeroSpace = heroAnimes.isEmpty() && !HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).isLoaded();
            it$iv5 = CollectionsKt.createListBuilder();
            List $this$HomeScreen_u24lambda_u2423 = it$iv5;
            if (!((Collection)heroAnimes).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("hero");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getKeepWatching()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("keep");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getEpisodesRecent()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("episodes");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getAnimesRecent()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("recent");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getBecauseYouWatched()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("because");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getLatinos()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("latinos");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getCastellanos()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("castellanos");
            }
            if (!((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getNewForYou()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("new");
            }
            if (HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getShowMostViewed() && !((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getMostViewed()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("mostViewed");
            }
            if (HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getShowPopulars() && !((Collection)HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getPopulars()).isEmpty()) {
                $this$HomeScreen_u24lambda_u2423.add("populars");
            }
            List sectionOrder = CollectionsKt.build((List)it$iv5);
            int heroSlot = sectionOrder.indexOf("hero");
            int keepSlot = sectionOrder.indexOf("keep");
            int episodesSlot = sectionOrder.indexOf("episodes");
            int recentSlot = sectionOrder.indexOf("recent");
            int becauseSlot = sectionOrder.indexOf("because");
            int latinosSlot = sectionOrder.indexOf("latinos");
            int castellanosSlot = sectionOrder.indexOf("castellanos");
            int newSlot = sectionOrder.indexOf("new");
            int mostViewedSlot = sectionOrder.indexOf("mostViewed");
            int popularsSlot = sectionOrder.indexOf("populars");
            int sectionCount = sectionOrder.size();
            int currentSection = RangesKt.coerceAtLeast((int)sectionOrder.indexOf(HomeScreenKt.HomeScreen$lambda$18((MutableState<String>)activeSectionId$delegate)), (int)0);
            Pair[] pairArray = HomeScreenKt.HomeScreen$lambda$18((MutableState<String>)activeSectionId$delegate);
            Boolean bl = HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)keyboardMode$delegate);
            Composer composer3 = $composer;
            boolean invalid$iv222 = $composer.changedInstance((Object)memory);
            Object it$iv8 = $this$cache$iv.rememberedValue();
            if (invalid$iv222 || it$iv8 == Composer.Companion.getEmpty()) {
                Boolean bl2 = bl;
                pair = pairArray;
                object8 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(memory, (MutableState<String>)activeSectionId$delegate, (MutableState<Boolean>)keyboardMode$delegate, null){
                    private int label;
                    private /* synthetic */ HomeFocusMemory $memory;
                    private /* synthetic */ MutableState<String> $activeSectionId$delegate;
                    private /* synthetic */ MutableState<Boolean> $keyboardMode$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$memory = var1_1;
                        this.$activeSectionId$delegate = var2_2;
                        this.$keyboardMode$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$memory.setSectionId(HomeScreenKt.access$HomeScreen$lambda$18(this.$activeSectionId$delegate));
                        this.$memory.setKeyboardMode(HomeScreenKt.access$HomeScreen$lambda$15(this.$keyboardMode$delegate));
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
                pairArray = pair;
                bl = bl2;
                value$iv2 = object8;
                $this$cache$iv.updateRememberedValue(value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv8;
            }
            Function2 function2 = (Function2)object7;
            EffectsKt.LaunchedEffect((Object)pairArray, (Object)bl, (Function2)function2, (Composer)$composer, (int)0);
            $this$cache$iv = new Pair[9];
            Iterable invalid$iv222 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getKeepWatching();
            object8 = "keep";
            pair = $this$cache$iv;
            it$iv8 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (KeepWatchingItem)item$iv$iv;
                collection = destination$iv$iv;
                it = ((KeepWatchingItem)it).getProgress().getAnimeId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[0] = TuplesKt.to((Object)object8, (Object)collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getEpisodesRecent();
            object8 = "episodes";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (EpisodeWithAnime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((EpisodeWithAnime)it).getEpisode().getAnimeId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[1] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getAnimesRecent();
            object8 = "recent";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (Anime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((Anime)it).getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[2] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getBecauseYouWatched();
            object8 = "because";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (Anime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((Anime)it).getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[3] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getLatinos();
            object8 = "latinos";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (AnimeWithCount)item$iv$iv;
                collection = destination$iv$iv;
                it = ((AnimeWithCount)it).getAnime().getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[4] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getCastellanos();
            object8 = "castellanos";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (AnimeWithCount)item$iv$iv;
                collection = destination$iv$iv;
                it = ((AnimeWithCount)it).getAnime().getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[5] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getNewForYou();
            object8 = "new";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (Anime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((Anime)it).getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[6] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getMostViewed();
            object8 = "mostViewed";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (Anime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((Anime)it).getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[7] = TuplesKt.to((Object)object8, collection);
            it = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)state$delegate).getPopulars();
            object8 = "populars";
            pair = $this$cache$iv;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                item$iv$iv = (Anime)item$iv$iv;
                collection = destination$iv$iv;
                it = ((Anime)it).getId();
                collection.add(it);
            }
            collection = (List)destination$iv$iv;
            pair[8] = TuplesKt.to((Object)object8, collection);
            Map idsBySection = MapsKt.mapOf((Pair[])$this$cache$iv);
            Composer $this$cache$iv9 = $composer;
            Object it$iv9 = $this$cache$iv9.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv = new LinkedHashSet();
                $this$cache$iv9.updateRememberedValue(value$iv);
                set = value$iv;
            } else {
                set = value$iv;
            }
            value$iv = set;
            Set restored = value$iv;
            Object object22 = idsBySection;
            $this$cache$iv9 = $composer;
            boolean invalid$iv3 = $composer.changedInstance((Object)idsBySection) | $composer.changedInstance((Object)restored) | $composer.changedInstance((Object)memory);
            it$iv9 = $this$cache$iv9.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                pair = object22;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Map<String, ? extends List<Integer>>)idsBySection, (Set<String>)restored, (SnapshotStateMap<String, Integer>)focusedIndexes, memory, null){
                    private int label;
                    private /* synthetic */ Map<String, List<Integer>> $idsBySection;
                    private /* synthetic */ Set<String> $restored;
                    private /* synthetic */ SnapshotStateMap<String, Integer> $focusedIndexes;
                    private /* synthetic */ HomeFocusMemory $memory;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$idsBySection = var1_1;
                        this.$restored = var2_2;
                        this.$focusedIndexes = var3_3;
                        this.$memory = $memory;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Iterator<Map.Entry<K, V>> iterator;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        $result = this.$idsBySection;
                        Set<String> set = this.$restored;
                        SnapshotStateMap<String, Integer> snapshotStateMap = this.$focusedIndexes;
                        HomeFocusMemory homeFocusMemory = this.$memory;
                        for (Map.Entry<K, V> entry : iterator.entrySet()) {
                            Map.Entry<K, V> entry2 = entry;
                            entry2 = entry;
                            String id = (String)entry.getKey();
                            List ids = (List)entry2.getValue();
                            if (!(!((Collection)ids).isEmpty()) || !set.add(id)) continue;
                            ((Map)snapshotStateMap).put(id, Boxing.boxInt((int)homeFocusMemory.resolve(id, ids)));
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
                object22 = pair;
                value$iv = value$iv2;
                $this$cache$iv9.updateRememberedValue(value$iv);
                object6 = value$iv;
            } else {
                object6 = value$iv;
            }
            value$iv = (Function2)object6;
            EffectsKt.LaunchedEffect((Object)object22, (Function2)value$iv, (Composer)$composer, (int)0);
            Object object23 = focusedIndexes.toMap();
            $this$cache$iv9 = $composer;
            invalid$iv3 = $composer.changedInstance((Object)memory) | $composer.changedInstance((Object)idsBySection);
            it$iv9 = $this$cache$iv9.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                pair = object23;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((SnapshotStateMap<String, Integer>)focusedIndexes, memory, (Map<String, ? extends List<Integer>>)idsBySection, null){
                    private int label;
                    private /* synthetic */ SnapshotStateMap<String, Integer> $focusedIndexes;
                    private /* synthetic */ HomeFocusMemory $memory;
                    private /* synthetic */ Map<String, List<Integer>> $idsBySection;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusedIndexes = var1_1;
                        this.$memory = var2_2;
                        this.$idsBySection = var3_3;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Iterator<Map.Entry<K, V>> iterator;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        $result = (Map)this.$focusedIndexes;
                        HomeFocusMemory homeFocusMemory = this.$memory;
                        Map<String, List<Integer>> map2 = this.$idsBySection;
                        for (Map.Entry<K, V> entry : iterator.entrySet()) {
                            Map.Entry<K, V> entry2 = entry;
                            entry2 = entry;
                            String id = (String)entry.getKey();
                            int index = ((Number)entry2.getValue()).intValue();
                            List<Integer> list = map2.get(id);
                            homeFocusMemory.setIndex(id, index, list != null ? (Integer)CollectionsKt.getOrNull(list, (int)index) : null);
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
                object23 = pair;
                value$iv = value$iv2;
                $this$cache$iv9.updateRememberedValue(value$iv);
                object5 = value$iv;
            } else {
                object5 = value$iv;
            }
            value$iv = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)object23, (Function2)value$iv, (Composer)$composer, (int)0);
            Composer $this$cache$iv10 = $composer;
            Object it$iv10 = $this$cache$iv10.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv10.updateRememberedValue(value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv10;
            }
            MutableState scrollRestored = mutableState = (MutableState)object4;
            Object object24 = sectionOrder;
            Object object25 = HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)keyboardMode$delegate);
            $this$cache$iv10 = $composer;
            boolean invalid$iv4 = $composer.changedInstance((Object)sectionOrder);
            it$iv10 = $this$cache$iv10.rememberedValue();
            if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                it$iv10 = object25;
                pair = object24;
                object8 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Boolean>)scrollRestored, (List<String>)sectionOrder, (MutableState<String>)activeSectionId$delegate, (MutableState<Boolean>)keyboardMode$delegate, (MutableState<Pair<Integer, Integer>>)scrollRequest$delegate, null){
                    private int label;
                    private /* synthetic */ MutableState<Boolean> $scrollRestored;
                    private /* synthetic */ List<String> $sectionOrder;
                    private /* synthetic */ MutableState<String> $activeSectionId$delegate;
                    private /* synthetic */ MutableState<Boolean> $keyboardMode$delegate;
                    private /* synthetic */ MutableState<Pair<Integer, Integer>> $scrollRequest$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$scrollRestored = var1_1;
                        this.$sectionOrder = var2_2;
                        this.$activeSectionId$delegate = var3_3;
                        this.$keyboardMode$delegate = $keyboardMode$delegate;
                        this.$scrollRequest$delegate = $scrollRequest$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        if (((Boolean)this.$scrollRestored.getValue()).booleanValue() || this.$sectionOrder.size() < 2) {
                            return Unit.INSTANCE;
                        }
                        this.$scrollRestored.setValue((Object)Boxing.boxBoolean((boolean)true));
                        int slot = this.$sectionOrder.indexOf(HomeScreenKt.access$HomeScreen$lambda$18(this.$activeSectionId$delegate));
                        if (HomeScreenKt.access$HomeScreen$lambda$15(this.$keyboardMode$delegate) && slot > 0) {
                            void var1_2;
                            HomeScreenKt.access$HomeScreen$lambda$22(this.$scrollRequest$delegate, TuplesKt.to((Object)Boxing.boxInt((int)var1_2), (Object)Boxing.boxInt((int)1)));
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
                object24 = pair;
                object25 = it$iv10;
                Object value$iv9 = object8;
                $this$cache$iv10.updateRememberedValue(value$iv9);
                object3 = value$iv9;
            } else {
                object3 = it$iv10;
            }
            mutableState = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)object24, (Object)object25, (Function2)mutableState, (Composer)$composer, (int)0);
            Pair<Integer, Integer> pair2 = listState;
            $this$cache$iv10 = $composer;
            invalid$iv = $composer.changedInstance((Object)memory) | $composer.changed((Object)listState);
            it$iv10 = $this$cache$iv10.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                pair = pair2;
                it$iv10 = arg_0 -> HomeScreenKt.HomeScreen$lambda$42$0(memory, (LazyListState)listState, arg_0);
                pair2 = pair;
                Object value$iv10 = it$iv10;
                $this$cache$iv10.updateRememberedValue(value$iv10);
                object2 = value$iv10;
            } else {
                object2 = it$iv10;
            }
            mutableState = (Function1)object2;
            EffectsKt.DisposableEffect((Object)pair2, (Function1)mutableState, (Composer)$composer, (int)0);
            Pair<Integer, Integer> pair3 = HomeScreenKt.HomeScreen$lambda$21((MutableState<Pair<Integer, Integer>>)scrollRequest$delegate);
            $this$cache$iv10 = $composer;
            invalid$iv = $composer.changed((Object)listState) | $composer.changed(heroSlot);
            it$iv10 = $this$cache$iv10.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                pair = pair3;
                it$iv10 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(listState, heroSlot, (MutableState<Pair<Integer, Integer>>)scrollRequest$delegate, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ int $heroSlot;
                    private /* synthetic */ MutableState<Pair<Integer, Integer>> $scrollRequest$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$listState = var1_1;
                        this.$heroSlot = var2_2;
                        this.$scrollRequest$delegate = var3_3;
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
                                void var1_2;
                                ResultKt.throwOnFailure((Object)$result);
                                Pair pair = HomeScreenKt.access$HomeScreen$lambda$21(this.$scrollRequest$delegate);
                                if (pair == null) {
                                    return Unit.INSTANCE;
                                }
                                int slot = ((Number)pair.component1()).intValue();
                                int n = slot == this.$heroSlot ? 0 : slot + 1;
                                this.I$0 = var1_2;
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)n, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                pair3 = pair;
                Object value$iv11 = it$iv10;
                $this$cache$iv10.updateRememberedValue(value$iv11);
                object = value$iv11;
            } else {
                object = it$iv10;
            }
            mutableState = (Function2)object;
            EffectsKt.LaunchedEffect(pair3, (Function2)mutableState, (Composer)$composer, (int)0);
            long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU();
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SurfaceKt.Surface-T9BRK9s((Modifier)modifier, null, (long)l, (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-534499801, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44(viewModel, isRefreshing$delegate, keyboardMode$delegate, horizontalPadding, listState, onFocusRail, currentSection, sectionCount, sectionOrder, onAnimeClick, onKeepWatchingClick, onEpisodeClick, onSeeAllClick, onDebugClick, state$delegate, reserveHeroSpace, heroSlot, heroAnimes, keepSlot, episodeItemWidth, episodesSlot, recentSlot, animeItemWidth, becauseSlot, latinosSlot, castellanosSlot, newSlot, mostViewedSlot, popularsSlot, sectionKeys$delegate, focusedIndexes, activeSectionId$delegate, scrollRequest$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC00006, (int)122);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            Function1<? super Anime, Unit> function1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$45(function1, (Function1)var1_1, (Function1)var2_2, (Function1)var3_3, onGenreClick, onDebugClick, $changed, n, arg_0, arg_1));
            return;
        }
    }

    public static final float getHOVER_HEADROOM() {
        return HOVER_HEADROOM;
    }

    /*
     * Unable to fully structure code
     */
    public static final Object ensureItemVisible(LazyListState $this$ensureItemVisible, int index, Continuation<? super Unit> $completion) {
        block15: {
            block16: {
                block14: {
                    if (!($completion instanceof ensureItemVisible.1)) ** GOTO lbl-1000
                    var7_3 = $completion;
                    if ((var7_3.label & -2147483648) != 0) {
                        var7_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl($completion){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int I$0;
                            int I$1;
                            int I$2;
                            /* synthetic */ Object result;
                            int label;
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                this.result = var1_1;
                                this.label |= Integer.MIN_VALUE;
                                return HomeScreenKt.ensureItemVisible(null, 0, (Continuation<? super Unit>)((Continuation)this));
                            }
                        };
                    }
                    $result = $continuation.result;
                    var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            info = $this$ensureItemVisible.getLayoutInfo();
                            var4_5 = info.getVisibleItemsInfo();
                            for (T element$iv : var4_5) {
                                var9_10 = (LazyListItemInfo)element$iv;
                                if (!(var9_10.getIndex() == index)) continue;
                                v0 = element$iv;
                                ** GOTO lbl20
                            }
                            v0 = null;
lbl20:
                            // 2 sources

                            item = v0;
                            start = info.getViewportStartOffset() + info.getBeforeContentPadding();
                            end = info.getViewportEndOffset() - info.getAfterContentPadding();
                            if (item == null || item.getOffset() + item.getSize() <= end) break;
                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureItemVisible);
                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)info);
                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)item);
                            $continuation.I$0 = index;
                            $continuation.I$1 = start;
                            $continuation.I$2 = end;
                            $continuation.label = 1;
                            if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState)((ScrollableState)$this$ensureItemVisible), (float)(item.getOffset() + item.getSize() - end), null, (Continuation)$continuation, (int)2, null) == var12_4) {
                                return var12_4;
                            }
                            ** GOTO lbl48
                        }
                        case 1: {
                            $continuation.I$2;
                            $continuation.I$1;
                            $continuation.I$0;
                            (LazyListItemInfo)$continuation.L$2;
                            (LazyListLayoutInfo)$continuation.L$1;
                            (LazyListState)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)info);
lbl48:
                            // 2 sources

                            return Unit.INSTANCE;
                        }
                    }
                    if (item == null || item.getOffset() >= start) break block14;
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureItemVisible);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)info);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)item);
                    $continuation.I$0 = index;
                    $continuation.I$1 = start;
                    $continuation.I$2 = end;
                    $continuation.label = 2;
                    if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState)((ScrollableState)$this$ensureItemVisible), (float)(item.getOffset() - start), null, (Continuation)$continuation, (int)2, null) == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl74
                    {
                        case 2: {
                            $continuation.I$2;
                            $continuation.I$1;
                            $continuation.I$0;
                            (LazyListItemInfo)$continuation.L$2;
                            (LazyListLayoutInfo)$continuation.L$1;
                            (LazyListState)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)info);
lbl74:
                            // 2 sources

                            return Unit.INSTANCE;
                        }
                    }
                }
                if (item != null) break block15;
                last = (LazyListItemInfo)CollectionsKt.lastOrNull((List)info.getVisibleItemsInfo());
                if (last == null || index <= last.getIndex()) break block16;
                var10_13 = var8_9 = info.getViewportSize-YbymL2g();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureItemVisible);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)info);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)item);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)last);
                $continuation.I$0 = index;
                $continuation.I$1 = start;
                $continuation.I$2 = end;
                $continuation.label = 3;
                if ($this$ensureItemVisible.animateScrollToItem(index, -((int)(var8_9 >> 32) - last.getSize() - info.getAfterContentPadding()), (Continuation)$continuation) == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl107
                {
                    case 3: {
                        $continuation.I$2;
                        $continuation.I$1;
                        $continuation.I$0;
                        (LazyListItemInfo)$continuation.L$3;
                        (LazyListItemInfo)$continuation.L$2;
                        (LazyListLayoutInfo)$continuation.L$1;
                        (LazyListState)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)info);
lbl107:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
            }
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var0);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_11);
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)last);
            $continuation.I$0 = var1_1;
            $continuation.I$1 = start;
            $continuation.I$2 = end;
            $continuation.label = 4;
            if (LazyListState.animateScrollToItem$default((LazyListState)$this$ensureItemVisible, (int)index, (int)0, (Continuation)$continuation, (int)2, null) == var12_4) {
                return var12_4;
            }
            ** GOTO lbl136
            {
                case 4: {
                    $continuation.I$2;
                    $continuation.I$1;
                    $continuation.I$0;
                    (LazyListItemInfo)$continuation.L$3;
                    (LazyListItemInfo)$continuation.L$2;
                    (LazyListLayoutInfo)$continuation.L$1;
                    (LazyListState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)var2_2);
lbl136:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final float getRING_BLEED() {
        return RING_BLEED;
    }

    public static final Set<Key> getNAVIGATION_KEYS() {
        return NAVIGATION_KEYS;
    }

    public static final float getSECTION_GAP() {
        return SECTION_GAP;
    }

    public static final float getHERO_PLACEHOLDER_HEIGHT() {
        return HERO_PLACEHOLDER_HEIGHT;
    }

    private static final HomeUiState HomeScreen$lambda$5(State<HomeUiState> $state$delegate) {
        State<HomeUiState> state2 = $state$delegate;
        return (HomeUiState)state2.getValue();
    }

    private static final boolean HomeScreen$lambda$6(State<Boolean> $isRefreshing$delegate) {
        State<Boolean> state2 = $isRefreshing$delegate;
        return (Boolean)state2.getValue();
    }

    private static final SyncState HomeScreen$lambda$7(State<? extends SyncState> $syncState$delegate) {
        State<? extends SyncState> state2 = $syncState$delegate;
        return (SyncState)state2.getValue();
    }

    private static final SectionKeys HomeScreen$lambda$11(MutableState<SectionKeys> $sectionKeys$delegate) {
        State state2 = (State)$sectionKeys$delegate;
        return (SectionKeys)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeScreen$lambda$12(MutableState<SectionKeys> $sectionKeys$delegate, SectionKeys sectionKeys) {
        void var1_1;
        MutableState<SectionKeys> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean HomeScreen$lambda$15(MutableState<Boolean> $keyboardMode$delegate) {
        State state2 = (State)$keyboardMode$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeScreen$lambda$16(MutableState<Boolean> $keyboardMode$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final String HomeScreen$lambda$18(MutableState<String> $activeSectionId$delegate) {
        State state2 = (State)$activeSectionId$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeScreen$lambda$19(MutableState<String> $activeSectionId$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Pair<Integer, Integer> HomeScreen$lambda$21(MutableState<Pair<Integer, Integer>> $scrollRequest$delegate) {
        State state2 = (State)$scrollRequest$delegate;
        return (Pair)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void HomeScreen$lambda$22(MutableState<Pair<Integer, Integer>> $scrollRequest$delegate, Pair<Integer, Integer> pair) {
        void var1_1;
        MutableState<Pair<Integer, Integer>> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final SectionFocus HomeScreen$focusFor(int currentSection, SnapshotStateMap<String, Integer> focusedIndexes, List<String> sectionOrder, MutableState<Pair<Integer, Integer>> scrollRequest$delegate, MutableState<Boolean> keyboardMode$delegate, MutableState<String> activeSectionId$delegate, MutableState<SectionKeys> sectionKeys$delegate, int slot) {
        void var1_1;
        void var2_2;
        void var3_3;
        int n;
        Integer n2 = (Integer)((Map)focusedIndexes).get(CollectionsKt.getOrNull(sectionOrder, (int)slot));
        return new SectionFocus(slot, n == slot, HomeScreenKt.HomeScreen$lambda$21((MutableState<Pair<Integer, Integer>>)var3_3), n2 != null ? n2 : 0, HomeScreenKt.HomeScreen$lambda$15(keyboardMode$delegate), (Function0<Unit>)((Function0)() -> HomeScreenKt.HomeScreen$focusFor$lambda$24(sectionOrder, slot, keyboardMode$delegate, activeSectionId$delegate)), (Function1<? super Integer, Unit>)((Function1)arg_0 -> HomeScreenKt.HomeScreen$focusFor$lambda$25((List)var2_2, slot, (SnapshotStateMap)var1_1, arg_0)), (Function1<? super SectionKeys, Unit>)((Function1)arg_0 -> HomeScreenKt.HomeScreen$focusFor$lambda$26(sectionKeys$delegate, arg_0)));
    }

    private static final Unit HomeScreen$lambda$0$0(Anime it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$1$0(EpisodeWithAnime it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$2$0(KeepWatchingItem it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$3$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$4$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult HomeScreen$lambda$42$0(HomeFocusMemory $memory, LazyListState $listState, DisposableEffectScope $this$DisposableEffect) {
        void var1_1;
        HomeFocusMemory homeFocusMemory;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(homeFocusMemory, (LazyListState)var1_1){
            private /* synthetic */ HomeFocusMemory $memory$inlined;
            private /* synthetic */ LazyListState $listState$inlined;
            {
                this.$memory$inlined = homeFocusMemory;
                this.$listState$inlined = lazyListState;
            }

            public final void dispose() {
                this.$memory$inlined.setScrollIndex(this.$listState$inlined.getFirstVisibleItemIndex());
                this.$memory$inlined.setScrollOffset(this.$listState$inlined.getFirstVisibleItemScrollOffset());
            }
        };
    }

    private static final Unit HomeScreen$lambda$44$0$0$0(HomeViewModel $viewModel) {
        $viewModel.refresh();
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$0$0(MutableState $keyboardMode$delegate) {
        HomeScreenKt.HomeScreen$lambda$16((MutableState<Boolean>)$keyboardMode$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$1$0(MutableState $keyboardMode$delegate) {
        HomeScreenKt.HomeScreen$lambda$16((MutableState<Boolean>)$keyboardMode$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean HomeScreen$lambda$44$0$1$0$2$0(int $currentSection, int $sectionCount, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $activeSectionId$delegate, MutableState $scrollRequest$delegate, int direction) {
        void var1_1;
        int next = $currentSection + direction;
        boolean bl = next >= 0 ? next < var1_1 : false;
        if (bl) {
            int n;
            void var3_3;
            void var2_2;
            ((Map)var2_2).put($sectionOrder.get(next), 0);
            HomeScreenKt.HomeScreen$lambda$19((MutableState<String>)$activeSectionId$delegate, (String)var3_3.get(next));
            Pair<Integer, Integer> pair = HomeScreenKt.HomeScreen$lambda$21((MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate);
            HomeScreenKt.HomeScreen$lambda$22((MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (Pair<Integer, Integer>)TuplesKt.to((Object)n, (Object)((pair != null ? ((Number)pair.getSecond()).intValue() : 0) + 1)));
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1038939102, startOffset=10205, endOffset=10576)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$0(Function0 $onDebugClick, State $state$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            void $composer2;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1038939102, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:206)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if ($onDebugClick != null) {
                Function0 function02;
                $composer2.startReplaceGroup(1875081928);
                ButtonKt.TextButton((Function0)function02, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$-1172466864$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000000, (int)510);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1875283738);
                $composer2.endReplaceGroup();
            }
            if (!HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)var1_1).isLoaded()) {
                $composer2.startReplaceGroup(337589046);
                HomeSkeletonKt.HomeSkeleton(null, (Composer)$composer2, 0, 1);
                $composer2.endReplaceGroup();
            } else {
                void var2_2;
                $composer2.startReplaceGroup(1875339290);
                var2_2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$1$0$0$0(int it) {
        int n;
        HeroSelectionStoreKt.getDefaultHeroSelection().setLastIndex(n);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$1$0$1$0(MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate) {
        if (!HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)$keyboardMode$delegate)) {
            void var1_1;
            HomeScreenKt.HomeScreen$lambda$19((MutableState<String>)var1_1, "hero");
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$1$0$2$0(MutableState $sectionKeys$delegate, Function1 move2, Function0 enter) {
        void var2_2;
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)move2, (String)"move");
        Intrinsics.checkNotNullParameter((Object)enter, (String)"enter");
        HomeScreenKt.HomeScreen$lambda$12((MutableState<SectionKeys>)mutableState, new SectionKeys((Function1)var1_1, (Function0)var2_2, null, 4));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1837230772, startOffset=10922, endOffset=11672)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$1(List $heroAnimes, Function1 $onAnimeClick, int $currentSection, int $heroSlot, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void v9;
            List list;
            Function1 function1;
            void var3_7;
            boolean bl;
            Function1 function12;
            Function1 value$iv;
            Function1 function13;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1837230772, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:227)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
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
            List list2 = $heroAnimes;
            Function1 function14 = $onAnimeClick;
            Object v2 = null;
            int n = HeroSelectionStoreKt.getDefaultHeroSelection().getLastIndex();
            List $this$cache$iv = $composer2;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                int it$iv2 = n;
                var8_14 = function14;
                List list3 = list2;
                function13 = HomeScreenKt::HomeScreen$lambda$44$0$1$0$3$0$1$0$0$0;
                list2 = list3;
                function14 = var8_14;
                v2 = null;
                n = it$iv2;
                value$iv = function13;
                $this$cache$iv.updateRememberedValue(value$iv);
                function12 = value$iv;
            } else {
                function12 = value$iv;
            }
            $this$cache$iv = function12;
            Object object = $this$cache$iv;
            boolean bl2 = bl == var3_7;
            $this$cache$iv = $composer2;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                bl = bl2;
                function13 = object;
                int it$iv3 = n;
                var8_14 = function14;
                List list4 = list2;
                Function0 function02 = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$1$0$1$0($keyboardMode$delegate, $activeSectionId$delegate);
                list2 = list4;
                function14 = var8_14;
                v2 = null;
                n = it$iv3;
                object = function13;
                bl2 = bl;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue(value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            $this$cache$iv = (Function0)function1;
            Object object2 = $this$cache$iv;
            $this$cache$iv = $composer2;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                void var1_5;
                Function0 function03 = object2;
                bl = bl2;
                function13 = object;
                int it$iv4 = n;
                var8_14 = function14;
                List list5 = list2;
                Function2 function2 = (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$1$0$2$0($sectionKeys$delegate, arg_0, arg_1);
                list2 = list5;
                function14 = var8_14;
                v2 = null;
                n = it$iv4;
                object = function13;
                bl2 = bl;
                object2 = function03;
                Function2 value$iv2 = function2;
                list.updateRememberedValue(value$iv2);
                v9 = var1_5;
            } else {
                void var1_1;
                v9 = var1_1;
            }
            list = (Function2)v9;
            DesktopHeroBannerKt.DesktopHeroBanner(list2, (Function1<? super Anime, Unit>)function14, v2, n, (Function1<? super Integer, Unit>)object, bl2, (Function0<Unit>)object2, (Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit>)list, (Composer)$composer2, 14180352, 4);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (Composer)$composer2, (int)6);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var8_14.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2$0$0(Function1 $onKeepWatchingClick, KeepWatchingItem it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2$1$0$0$0(Function1 $onKeepWatchingClick, KeepWatchingItem it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2$1$0$1$0(HomeViewModel $viewModel, KeepWatchingItem it) {
        HomeViewModel homeViewModel;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        int n = var1_1.getProgress().getAnimeId();
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)homeViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(homeViewModel, n, null){
            private int label;
            private /* synthetic */ HomeViewModel this$0;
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
                        if (HomeViewModel.access$getDeleteAnimeProgress$p(this.this$0).invoke-gIAlu-s(this.$animeId, (Continuation<? super Result<Unit>>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        ((Result)var1_1).unbox-impl();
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
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-906342664, startOffset=12085, endOffset=12487)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2$1$0(KeepWatchingItem $item, Function1 $onKeepWatchingClick, HomeViewModel $viewModel, float $episodeItemWidth, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var3_7;
            void v3;
            Function1 function1;
            void $this$cache$iv;
            Function1 value$iv2;
            Object object;
            void $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-906342664, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:250)");
            }
            Object object2 = $item;
            $item = $onKeepWatchingClick;
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$item);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object2 = it$iv = object2;
                Function1 value$iv2 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2$1$0$0$0($onKeepWatchingClick, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            Object object3 = value$iv2 = (Function1)object;
            value$iv2 = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$viewModel);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Function1 function12;
                it$iv2 = object3;
                Object object4 = object2;
                function12 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2$1$0$1$0((HomeViewModel)function12, arg_0);
                object2 = object4;
                object3 = it$iv2;
                Function1 value$iv3 = function12;
                function1.updateRememberedValue((Object)value$iv3);
                v3 = var1_5;
            } else {
                v3 = var1_5;
            }
            function1 = (Function1)v3;
            void var0_4 = var3_7;
            DesktopKeepWatchingCardKt.DesktopKeepWatchingCard((KeepWatchingItem)object2, (Function1<? super KeepWatchingItem, Unit>)object3, (Function1<? super KeepWatchingItem, Unit>)function1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(var0_4 * 0.8f + 0.0f))), $composer, KeepWatchingItem.$stable, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1562008246, startOffset=12010, endOffset=12505)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2$1(Function1 $onKeepWatchingClick, HomeViewModel $viewModel, float $episodeItemWidth, KeepWatchingItem item, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var2_2;
            void var1_1;
            Function1 function1;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1562008246, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:249)");
            }
            HomeCarouselSectionKt.DesktopHoverCard(focused, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-906342664, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2$1$0((KeepWatchingItem)var3_3, function1, (HomeViewModel)var1_1, (float)var2_2, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=803799019, startOffset=11746, endOffset=12519)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$2(int $keepSlot2, Function1 $onKeepWatchingClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, HomeViewModel $viewModel, float $episodeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_5;
            void v5;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)803799019, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:243)");
            }
            String string2 = "Seguir Viendo";
            List<KeepWatchingItem> list = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getKeepWatching();
            Modifier modifier = null;
            Function0<Unit> function0 = null;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, $keepSlot2);
            Function1 $keepSlot2 = $onKeepWatchingClick;
            $state$delegate = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$keepSlot2);
            List<KeepWatchingItem> it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var0_3;
                void var2_6;
                SectionFocus sectionFocus2 = sectionFocus;
                it$iv = list;
                String invalid$iv2 = string2;
                Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2$0$0($onKeepWatchingClick, arg_0);
                string2 = invalid$iv2;
                list = it$iv;
                modifier = null;
                function0 = null;
                sectionFocus = sectionFocus2;
                Function1 value$iv = function1;
                var2_6.updateRememberedValue((Object)value$iv);
                v5 = var0_3;
            } else {
                void var3_8;
                v5 = var3_8;
            }
            Function1 function1 = (Function1)v5;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, list, modifier, function0, sectionFocus, function1, (Function4)ComposableLambdaKt.rememberComposableLambda((int)1562008246, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2$1((Function1)var1_5, $viewModel, $episodeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 12);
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
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$3$0$0(Function1 $onEpisodeClick, EpisodeWithAnime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1016290657, startOffset=12934, endOffset=13194)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$3$1$0(EpisodeWithAnime $episode, Function1 $onEpisodeClick, float $episodeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            EpisodeWithAnime episodeWithAnime;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1016290657, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:268)");
            }
            EpisodeCardKt.EpisodeCard(episodeWithAnime, (Function1<? super EpisodeWithAnime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), $composer, EpisodeWithAnime.$stable, 0);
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
    @FunctionKeyMeta(key=1452060253, startOffset=12856, endOffset=13212)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$3$1(Function1 $onEpisodeClick, float $episodeItemWidth, EpisodeWithAnime episode, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1452060253, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:267)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1016290657, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$3$1$0((EpisodeWithAnime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-850138486, startOffset=12585, endOffset=13226)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$3(int $episodesSlot2, Function1 $onEpisodeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $episodeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_5;
            void v5;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-850138486, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:261)");
            }
            String string2 = "Episodios Recientes";
            List<EpisodeWithAnime> list = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getEpisodesRecent();
            Modifier modifier = null;
            Function0<Unit> function0 = null;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, $episodesSlot2);
            Function1 $episodesSlot2 = $onEpisodeClick;
            $state$delegate = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$episodesSlot2);
            List<EpisodeWithAnime> it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var0_3;
                void var2_6;
                SectionFocus sectionFocus2 = sectionFocus;
                it$iv = list;
                String invalid$iv2 = string2;
                Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$3$0$0($onEpisodeClick, arg_0);
                string2 = invalid$iv2;
                list = it$iv;
                modifier = null;
                function0 = null;
                sectionFocus = sectionFocus2;
                Function1 value$iv = function1;
                var2_6.updateRememberedValue((Object)value$iv);
                v5 = var0_3;
            } else {
                void var3_8;
                v5 = var3_8;
            }
            Function1 function1 = (Function1)v5;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, list, modifier, function0, sectionFocus, function1, (Function4)ComposableLambdaKt.rememberComposableLambda((int)1452060253, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$3$1((Function1)var1_5, $episodeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 12);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$4$0$0(Function1 $onSeeAllClick) {
        $onSeeAllClick.invoke((Object)"recent");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$4$1$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1698655941, startOffset=13687, endOffset=13937)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$4$2$0(Anime $anime, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1698655941, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:286)");
            }
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, null, $composer, Anime.$stable, 24);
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
    @FunctionKeyMeta(key=-1208922681, startOffset=13611, endOffset=13955)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$4$2(Function1 $onAnimeClick, float $animeItemWidth, Anime anime, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1208922681, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:285)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1698655941, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$4$2$0((Anime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1790891305, startOffset=13288, endOffset=13969)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$4(Function1 $onSeeAllClick, int $recentSlot, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            Object object;
            Function1 function1;
            void var3_8;
            void var1_1;
            Function1 function12;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1790891305, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:278)");
            }
            String string2 = "Animes Recientes";
            Function1 function13 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getAnimesRecent();
            Modifier modifier = null;
            $state$delegate = $onSeeAllClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = function13;
                String invalid$iv2 = string2;
                $onSeeAllClick = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$4$0$0($onSeeAllClick);
                string2 = invalid$iv2;
                function13 = it$iv;
                modifier = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = it$iv;
            }
            value$iv = (Function0)function12;
            Function0 function0 = value$iv;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, (int)var1_1);
            Function1 invalid$iv2 = $onAnimeClick;
            $this$cache$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)invalid$iv2);
            it$iv = $this$cache$iv.rememberedValue();
            if (var3_8 != false || it$iv == Composer.Companion.getEmpty()) {
                SectionFocus sectionFocus2 = sectionFocus;
                value$iv = function0;
                it$iv = function13;
                String string3 = string2;
                Function1 function14 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$4$1$0($onAnimeClick, arg_0);
                string2 = string3;
                function13 = it$iv;
                modifier = null;
                function0 = value$iv;
                sectionFocus = sectionFocus2;
                value$iv = function14;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = object;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, function13, modifier, (Function0<Unit>)function0, sectionFocus, object, (Function4)ComposableLambdaKt.rememberComposableLambda((int)-1208922681, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$4$2((Function1)var2_3, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 4);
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
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$5$1$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=44718436, startOffset=14429, endOffset=14679)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$5$2$0(Anime $anime, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)44718436, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:303)");
            }
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, null, $composer, Anime.$stable, 24);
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
    @FunctionKeyMeta(key=1432107110, startOffset=14353, endOffset=14697)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$5$2(Function1 $onAnimeClick, float $animeItemWidth, Anime anime, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1432107110, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:302)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)44718436, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$5$2$0((Anime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=136953800, startOffset=14037, endOffset=14711)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$5(int $becauseSlot2, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_5;
            void v7;
            void $this$cache$iv;
            void var3_7;
            Object object;
            Object object2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)136953800, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:296)");
            }
            String string2 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getBecauseYouWatchedTitle();
            if (string2 != null) {
                $this$item = string2;
                object2 = "Porque viste " + string2;
            } else {
                object2 = object = null;
            }
            if (object2 == null) {
                object = "";
            }
            List<Anime> list = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getBecauseYouWatched();
            Modifier modifier = null;
            Function0<Unit> function0 = null;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor((int)var3_7, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, $becauseSlot2);
            Function1 $becauseSlot2 = $onAnimeClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$becauseSlot2);
            List<Anime> it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var0_3;
                SectionFocus sectionFocus2 = sectionFocus;
                it$iv = list;
                Object invalid$iv2 = object;
                Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$5$1$0($onAnimeClick, arg_0);
                object = invalid$iv2;
                list = it$iv;
                modifier = null;
                function0 = null;
                sectionFocus = sectionFocus2;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                v7 = var0_3;
            } else {
                void var2_6;
                v7 = var2_6;
            }
            Function1 function1 = (Function1)v7;
            HomeCarouselSectionKt.DesktopCarouselSection((String)object, list, modifier, function0, sectionFocus, function1, (Function4)ComposableLambdaKt.rememberComposableLambda((int)1432107110, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$5$2((Function1)var1_5, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 0x180000, 12);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6$0$0(Function1 $onSeeAllClick) {
        $onSeeAllClick.invoke((Object)"latinos");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6$1$0(Function1 $onAnimeClick, AnimeWithCount it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1.getAnime());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-499284224, startOffset=15419, endOffset=15746)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6$2$0$0(AnimeWithCount $item, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            AnimeWithCount animeWithCount;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-499284224, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:326)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(TvKt.getTv((Icons.Rounded)Icons.Rounded.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU(), animeWithCount.getEpisodeCount() + " Cap", null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=1644950270, startOffset=15168, endOffset=15795)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6$2$0(AnimeWithCount $item, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            AnimeWithCount animeWithCount;
            void var2_2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1644950270, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:321)");
            }
            AnimeCardKt.AnimeCard($item.getAnime(), (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-499284224, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6$2$0$0(animeWithCount, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24576, 8);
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
    @FunctionKeyMeta(key=1754781244, startOffset=15093, endOffset=15813)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6$2(Function1 $onAnimeClick, float $animeItemWidth, AnimeWithCount item, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1754781244, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:320)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1644950270, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6$2$0((AnimeWithCount)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1516983705, startOffset=14769, endOffset=15827)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$6(Function1 $onSeeAllClick, int $latinosSlot, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            Object object;
            Function1 function1;
            void var3_8;
            void var1_1;
            Function1 function12;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1516983705, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:313)");
            }
            String string2 = "Animes Latinos";
            Function1 function13 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getLatinos();
            Modifier modifier = null;
            $state$delegate = $onSeeAllClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = function13;
                String invalid$iv2 = string2;
                $onSeeAllClick = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6$0$0($onSeeAllClick);
                string2 = invalid$iv2;
                function13 = it$iv;
                modifier = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = it$iv;
            }
            value$iv = (Function0)function12;
            Function0 function0 = value$iv;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, (int)var1_1);
            Function1 invalid$iv2 = $onAnimeClick;
            $this$cache$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)invalid$iv2);
            it$iv = $this$cache$iv.rememberedValue();
            if (var3_8 != false || it$iv == Composer.Companion.getEmpty()) {
                SectionFocus sectionFocus2 = sectionFocus;
                value$iv = function0;
                it$iv = function13;
                String string3 = string2;
                Function1 function14 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6$1$0($onAnimeClick, arg_0);
                string2 = string3;
                function13 = it$iv;
                modifier = null;
                function0 = value$iv;
                sectionFocus = sectionFocus2;
                value$iv = function14;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = object;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, function13, modifier, (Function0<Unit>)function0, sectionFocus, object, (Function4)ComposableLambdaKt.rememberComposableLambda((int)1754781244, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6$2((Function1)var2_3, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7$0$0(Function1 $onSeeAllClick) {
        $onSeeAllClick.invoke((Object)"castellanos");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7$1$0(Function1 $onAnimeClick, AnimeWithCount it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1.getAnime());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2141745567, startOffset=16558, endOffset=16885)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7$2$0$0(AnimeWithCount $item, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            AnimeWithCount animeWithCount;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)2141745567, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:351)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(TvKt.getTv((Icons.Rounded)Icons.Rounded.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU(), animeWithCount.getEpisodeCount() + " Cap", null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=-8987235, startOffset=16307, endOffset=16934)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7$2$0(AnimeWithCount $item, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            AnimeWithCount animeWithCount;
            void var2_2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-8987235, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:346)");
            }
            AnimeCardKt.AnimeCard($item.getAnime(), (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)2141745567, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7$2$0$0(animeWithCount, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24576, 8);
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
    @FunctionKeyMeta(key=100843739, startOffset=16232, endOffset=16952)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7$2(Function1 $onAnimeClick, float $animeItemWidth, AnimeWithCount item, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)100843739, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:345)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-8987235, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7$2$0((AnimeWithCount)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1124046086, startOffset=15893, endOffset=16966)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$7(Function1 $onSeeAllClick, int $castellanosSlot, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            Object object;
            Function1 function1;
            void var3_8;
            void var1_1;
            Function1 function12;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1124046086, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:338)");
            }
            String string2 = "Animes Castellano";
            Function1 function13 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getCastellanos();
            Modifier modifier = null;
            $state$delegate = $onSeeAllClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = function13;
                String invalid$iv2 = string2;
                $onSeeAllClick = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7$0$0($onSeeAllClick);
                string2 = invalid$iv2;
                function13 = it$iv;
                modifier = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = it$iv;
            }
            value$iv = (Function0)function12;
            Function0 function0 = value$iv;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, (int)var1_1);
            Function1 invalid$iv2 = $onAnimeClick;
            $this$cache$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)invalid$iv2);
            it$iv = $this$cache$iv.rememberedValue();
            if (var3_8 != false || it$iv == Composer.Companion.getEmpty()) {
                SectionFocus sectionFocus2 = sectionFocus;
                value$iv = function0;
                it$iv = function13;
                String string3 = string2;
                Function1 function14 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7$1$0($onAnimeClick, arg_0);
                string2 = string3;
                function13 = it$iv;
                modifier = null;
                function0 = value$iv;
                sectionFocus = sectionFocus2;
                value$iv = function14;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = object;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, function13, modifier, (Function0<Unit>)function0, sectionFocus, object, (Function4)ComposableLambdaKt.rememberComposableLambda((int)100843739, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7$2((Function1)var2_3, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 4);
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
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$8$0$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-622126783, startOffset=17352, endOffset=17602)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$8$1$0(Anime $anime, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            void var1_1;
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-622126783, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:370)");
            }
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, null, $composer, Anime.$stable, 24);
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
    @FunctionKeyMeta(key=765261891, startOffset=17276, endOffset=17620)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$8$1(Function1 $onAnimeClick, float $animeItemWidth, Anime anime, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)765261891, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:369)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-622126783, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$8$1$0((Anime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-529891419, startOffset=17022, endOffset=17634)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$8(int $newSlot2, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_5;
            void v5;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-529891419, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:363)");
            }
            String string2 = "Nuevos para ti";
            List<Anime> list = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getNewForYou();
            Modifier modifier = null;
            Function0<Unit> function0 = null;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, $newSlot2);
            Function1 $newSlot2 = $onAnimeClick;
            $state$delegate = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$newSlot2);
            List<Anime> it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var0_3;
                void var2_6;
                SectionFocus sectionFocus2 = sectionFocus;
                it$iv = list;
                String invalid$iv2 = string2;
                Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$8$0$0($onAnimeClick, arg_0);
                string2 = invalid$iv2;
                list = it$iv;
                modifier = null;
                function0 = null;
                sectionFocus = sectionFocus2;
                Function1 value$iv = function1;
                var2_6.updateRememberedValue((Object)value$iv);
                v5 = var0_3;
            } else {
                void var3_8;
                v5 = var3_8;
            }
            Function1 function1 = (Function1)v5;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, list, modifier, function0, sectionFocus, function1, (Function4)ComposableLambdaKt.rememberComposableLambda((int)765261891, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$8$1((Function1)var1_5, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 12);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9$0$0(Function1 $onSeeAllClick) {
        $onSeeAllClick.invoke((Object)"most_viewed");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9$1$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=398951838, startOffset=18351, endOffset=18689)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9$2$0$0(Anime $anime, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)398951838, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:393)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(VisibilityKt.getVisibility((Icons.Rounded)Icons.Rounded.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), FormatUtilsKt.compactDecimalFormat(anime.getViews()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=2018903008, startOffset=18105, endOffset=18738)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9$2$0(Anime $anime, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Anime anime;
            void var2_2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2018903008, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:388)");
            }
            AnimeCardKt.AnimeCard($anime, (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)398951838, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9$2$0$0(anime, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24576, 8);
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
    @FunctionKeyMeta(key=-888675614, startOffset=18029, endOffset=18756)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9$2(Function1 $onAnimeClick, float $animeItemWidth, Anime anime, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-888675614, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:387)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)2018903008, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9$2$0((Anime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2111138372, startOffset=17698, endOffset=18770)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$9(Function1 $onSeeAllClick, int $mostViewedSlot, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            Object object;
            Function1 function1;
            void var3_8;
            void var1_1;
            Function1 function12;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2111138372, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:380)");
            }
            String string2 = "Animes M\u00e1s Vistos";
            Function1 function13 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getMostViewed();
            Modifier modifier = null;
            $state$delegate = $onSeeAllClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = function13;
                String invalid$iv2 = string2;
                $onSeeAllClick = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9$0$0($onSeeAllClick);
                string2 = invalid$iv2;
                function13 = it$iv;
                modifier = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = it$iv;
            }
            value$iv = (Function0)function12;
            Function0 function0 = value$iv;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, (int)var1_1);
            Function1 invalid$iv2 = $onAnimeClick;
            $this$cache$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)invalid$iv2);
            it$iv = $this$cache$iv.rememberedValue();
            if (var3_8 != false || it$iv == Composer.Companion.getEmpty()) {
                SectionFocus sectionFocus2 = sectionFocus;
                value$iv = function0;
                it$iv = function13;
                String string3 = string2;
                Function1 function14 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9$1$0($onAnimeClick, arg_0);
                string2 = string3;
                function13 = it$iv;
                modifier = null;
                function0 = value$iv;
                sectionFocus = sectionFocus2;
                value$iv = function14;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = object;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, function13, modifier, (Function0<Unit>)function0, sectionFocus, object, (Function4)ComposableLambdaKt.rememberComposableLambda((int)-888675614, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9$2((Function1)var2_3, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10$0$0(Function1 $onSeeAllClick) {
        $onSeeAllClick.invoke((Object)"populars");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10$1$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=26570054, startOffset=19479, endOffset=19810)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10$2$0$0(Anime $anime, BoxScope $this$AnimeCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)26570054, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:418)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(StarKt.getStar((Icons.Rounded)Icons.Rounded.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU(), String.valueOf(anime.getVoteAverage()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=-1294551228, startOffset=19233, endOffset=19859)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10$2$0(Anime $anime, Function1 $onAnimeClick, float $animeItemWidth, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Anime anime;
            void var2_2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1294551228, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:413)");
            }
            AnimeCardKt.AnimeCard($anime, (Function1<? super Anime, Unit>)var1_1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)var2_2), 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)26570054, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10$2$0$0(anime, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24576, 8);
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
    @FunctionKeyMeta(key=-1235175294, startOffset=19157, endOffset=19877)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10$2(Function1 $onAnimeClick, float $animeItemWidth, Anime anime, boolean focused, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            Function1 function1;
            void var2_2;
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1235175294, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:412)");
            }
            HomeCarouselSectionKt.DesktopHoverCard((boolean)var3_3, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1294551228, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10$2$0((Anime)var2_2, function1, (float)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x30 | 0xE & $dirty >> 3, 0);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1564745056, startOffset=18830, endOffset=19891)
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0$10(Function1 $onSeeAllClick, int $popularsSlot, Function1 $onAnimeClick, State $state$delegate, int $currentSection, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, float $animeItemWidth, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_3;
            Object object;
            Function1 function1;
            void var3_8;
            void var1_1;
            Function1 function12;
            Function1 value$iv;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1564745056, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:405)");
            }
            String string2 = "Animes M\u00e1s Populares";
            Function1 function13 = HomeScreenKt.HomeScreen$lambda$5((State<HomeUiState>)$state$delegate).getPopulars();
            Modifier modifier = null;
            $state$delegate = $onSeeAllClick;
            $this$item = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$state$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = function13;
                String invalid$iv2 = string2;
                $onSeeAllClick = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10$0$0($onSeeAllClick);
                string2 = invalid$iv2;
                function13 = it$iv;
                modifier = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = it$iv;
            }
            value$iv = (Function0)function12;
            Function0 function0 = value$iv;
            SectionFocus sectionFocus = HomeScreenKt.HomeScreen$focusFor($currentSection, (SnapshotStateMap<String, Integer>)$focusedIndexes, $sectionOrder, (MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (MutableState<Boolean>)$keyboardMode$delegate, (MutableState<String>)$activeSectionId$delegate, (MutableState<SectionKeys>)$sectionKeys$delegate, (int)var1_1);
            Function1 invalid$iv2 = $onAnimeClick;
            $this$cache$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)invalid$iv2);
            it$iv = $this$cache$iv.rememberedValue();
            if (var3_8 != false || it$iv == Composer.Companion.getEmpty()) {
                SectionFocus sectionFocus2 = sectionFocus;
                value$iv = function0;
                it$iv = function13;
                String string3 = string2;
                Function1 function14 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10$1$0($onAnimeClick, arg_0);
                string2 = string3;
                function13 = it$iv;
                modifier = null;
                function0 = value$iv;
                sectionFocus = sectionFocus2;
                value$iv = function14;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = object;
            HomeCarouselSectionKt.DesktopCarouselSection(string2, function13, modifier, (Function0<Unit>)function0, sectionFocus, object, (Function4)ComposableLambdaKt.rememberComposableLambda((int)-1235175294, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10$2((Function1)var2_3, $animeItemWidth, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54), $composer, 1572870, 4);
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
    private static final Unit HomeScreen$lambda$44$0$1$0$3$0(boolean $reserveHeroSpace, int $heroSlot, int $keepSlot, int $episodesSlot, int $recentSlot, int $becauseSlot, int $latinosSlot, int $castellanosSlot, int $newSlot, int $mostViewedSlot, int $popularsSlot, Function0 $onDebugClick, State $state$delegate, List $heroAnimes, Function1 $onAnimeClick, int $currentSection, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate, MutableState $sectionKeys$delegate, Function1 $onKeepWatchingClick, SnapshotStateMap $focusedIndexes, List $sectionOrder, MutableState $scrollRequest$delegate, HomeViewModel $viewModel, float $episodeItemWidth, Function1 $onEpisodeClick, Function1 $onSeeAllClick, float $animeItemWidth, LazyListScope $this$LazyColumn) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"header", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1038939102, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$0($onDebugClick, $state$delegate, arg_0, arg_1, arg_2))), (int)2, null);
        if (bl) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"heroPlaceholder", null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$524399971$KawaiiAnimesKMP_composeApp(), (int)2, null);
        }
        if ($heroSlot >= 0) {
            void var1_1;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"hero", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1837230772, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$1($heroAnimes, $onAnimeClick, $currentSection, (int)var1_1, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($keepSlot >= 0) {
            void var2_2;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"keepWatching", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)803799019, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$2((int)var2_2, $onKeepWatchingClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $viewModel, $episodeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($episodesSlot >= 0) {
            void var3_3;
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"episodesRecent", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-850138486, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$3((int)var3_3, $onEpisodeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $episodeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($recentSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"animesRecent", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1790891305, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$4($onSeeAllClick, $recentSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($becauseSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"becauseYouWatched", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)136953800, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$5($becauseSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($latinosSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"latinos", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1516983705, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$6($onSeeAllClick, $latinosSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($castellanosSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"castellanos", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1124046086, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$7($onSeeAllClick, $castellanosSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($newSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"newForYou", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-529891419, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$8($newSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($mostViewedSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"mostViewed", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)2111138372, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$9($onSeeAllClick, $mostViewedSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        if ($popularsSlot >= 0) {
            LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"populars", null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1564745056, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0$10($onSeeAllClick, $popularsSlot, $onAnimeClick, $state$delegate, $currentSection, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $animeItemWidth, arg_0, arg_1, arg_2))), (int)2, null);
        }
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, (Object)"footer", null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$-1286364921$KawaiiAnimesKMP_composeApp(), (int)2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-279847739, startOffset=8935, endOffset=19991)
    private static final Unit HomeScreen$lambda$44$0$1$0(float $horizontalPadding2, LazyListState $listState, Function0 $onFocusRail, int $currentSection, int $sectionCount, List $sectionOrder, Function1 $onAnimeClick, Function1 $onKeepWatchingClick, Function1 $onEpisodeClick, Function1 $onSeeAllClick, Function0 $onDebugClick, State $state$delegate, boolean $reserveHeroSpace, int $heroSlot, List $heroAnimes, int $keepSlot, HomeViewModel $viewModel, float $episodeItemWidth, int $episodesSlot, int $recentSlot, float $animeItemWidth, int $becauseSlot, int $latinosSlot, int $castellanosSlot, int $newSlot, int $mostViewedSlot, int $popularsSlot, MutableState $keyboardMode$delegate, State $isRefreshing$delegate, MutableState $sectionKeys$delegate, SnapshotStateMap $focusedIndexes, MutableState $activeSectionId$delegate, MutableState $scrollRequest$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void v23;
            void $this$cache$iv;
            Object object;
            CoroutineScope coroutineScope;
            Object object2;
            Function0 function0;
            Function1 function1;
            Function0 function02;
            Function0 function03;
            Function0 function04;
            SectionKeys sectionKeys;
            Function0 function05;
            Function0 function06;
            Function0 value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-279847739, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:179)");
            }
            PaddingValues $horizontalPadding2 = PaddingKt.PaddingValues-YgX7TsA((float)$horizontalPadding2, (float)Dp.constructor-impl((float)10.0f));
            Object object3 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object3;
                object3 = it$iv;
                value$iv = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$0$0($keyboardMode$delegate);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function06 = value$iv;
            } else {
                function06 = value$iv;
            }
            value$iv = function06;
            Object object4 = HomeLayoutSupportKt.detectMouseUse(object3, (Function0<Unit>)value$iv).then(HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)$keyboardMode$delegate) ? PointerIconKt.pointerHoverIcon((Modifier)((Modifier)Modifier.Companion), (PointerIcon)HomeLayoutSupportKt.getBlankCursor(), (boolean)true) : (Modifier)Modifier.Companion);
            LazyListState lazyListState = $listState;
            Boolean bl = HomeScreenKt.HomeScreen$lambda$6((State<Boolean>)$isRefreshing$delegate);
            Object object5 = $sectionKeys$delegate;
            value$iv = (State)object5;
            SectionKeys sectionKeys2 = (SectionKeys)value$iv.getValue();
            Function0 function07 = $onFocusRail;
            $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function05 = function07;
                sectionKeys = sectionKeys2;
                object5 = bl;
                $onFocusRail = lazyListState;
                it$iv = object4;
                function04 = () -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$1$0($keyboardMode$delegate);
                object4 = it$iv;
                lazyListState = $onFocusRail;
                bl = object5;
                sectionKeys2 = sectionKeys;
                function07 = function05;
                value$iv = function04;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function03 = value$iv;
            } else {
                function03 = value$iv;
            }
            Function0 function08 = value$iv = function03;
            $this$cache$iv2 = $composer;
            boolean invalid$iv2 = $composer.changed($currentSection) | $composer.changed($sectionCount) | $composer.changedInstance((Object)$sectionOrder);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                function04 = function08;
                function05 = function07;
                sectionKeys = sectionKeys2;
                object5 = bl;
                LazyListState invalid$iv2 = lazyListState;
                it$iv = object4;
                Function1 function12 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$2$0($currentSection, $sectionCount, $focusedIndexes, $sectionOrder, $activeSectionId$delegate, $scrollRequest$delegate, arg_0);
                object4 = it$iv;
                lazyListState = invalid$iv2;
                bl = object5;
                sectionKeys2 = sectionKeys;
                function07 = function05;
                function08 = function04;
                value$iv = function12;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function02 = value$iv;
            } else {
                function02 = function1;
            }
            function1 = (Function1)function02;
            int n = 196608;
            function04 = $composer;
            function05 = function1;
            sectionKeys = function08;
            Function0 function09 = function07;
            SectionKeys sectionKeys3 = sectionKeys2;
            Boolean invalid$iv2 = bl;
            function1 = lazyListState;
            object5 = object4;
            Intrinsics.checkNotNullParameter((Object)object4, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)function1, (String)"listState");
            Intrinsics.checkNotNullParameter((Object)function09, (String)"onLeaveToRail");
            Intrinsics.checkNotNullParameter((Object)sectionKeys, (String)"onKeyUse");
            Intrinsics.checkNotNullParameter((Object)function05, (String)"onVerticalStep");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)650156962, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.homeKeyboardNavigation (HomeKeyboard.kt:30)");
            }
            Function0 function010 = function0 = function04;
            Function0 function011 = function0;
            Object object6 = function011.rememberedValue();
            if (object6 == Composer.Companion.getEmpty()) {
                CoroutineScope coroutineScope2 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)function010);
                function011.updateRememberedValue((Object)coroutineScope2);
                object2 = coroutineScope2;
            } else {
                object2 = object6;
            }
            CoroutineScope coroutineScope3 = coroutineScope = (CoroutineScope)object2;
            CoroutineScope coroutineScope4 = coroutineScope;
            State state2 = SnapshotStateKt.rememberUpdatedState((Object)sectionKeys3, (Composer)function04, (int)(SectionKeys.$stable | 0xE & n >> 9));
            function0 = SnapshotStateKt.rememberUpdatedState((Object)function09, (Composer)function04, (int)(0xE & n >> 12));
            State state3 = SnapshotStateKt.rememberUpdatedState((Object)sectionKeys, (Composer)function04, (int)(0xE & n >> 15));
            State state4 = SnapshotStateKt.rememberUpdatedState((Object)function05, (Composer)function04, (int)(0xE & n >> 18));
            function011 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Function0 function012 = function04;
            Object object7 = function012.consume((CompositionLocal)function011);
            function012 = (Density)object7;
            float f = function012.toPx-0680j_4(Dp.constructor-impl((float)72.0f));
            Object object8 = object5;
            Function0 function013 = function04;
            boolean bl2 = function04.changed((Object)state3) | function04.changed((Object)state2) | function04.changed((Object)function0) | function04.changed((Object)state4) | function04.changedInstance((Object)coroutineScope4) | ((n & 0x70 ^ 0x30) > 32 && function04.changed((Object)function1) || (n & 0x30) == 32) | function04.changed(f);
            Object object9 = function013.rememberedValue();
            if (bl2 || object9 == Composer.Companion.getEmpty()) {
                Object object10;
                object8 = object10 = object8;
                coroutineScope3 = (Function1)new Function1<KeyEvent, Boolean>((State<? extends Function0<Unit>>)state3, (State<SectionKeys>)state2, (State<? extends Function1<? super Integer, Boolean>>)state4, coroutineScope4, (LazyListState)function1, f, (State<? extends Function0<Unit>>)function0){
                    private /* synthetic */ State<Function0<Unit>> $keyUse;
                    private /* synthetic */ State<SectionKeys> $sectionKeysState;
                    private /* synthetic */ State<Function1<Integer, Boolean>> $vertical;
                    private /* synthetic */ CoroutineScope $scope;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ float $linePx;
                    private /* synthetic */ State<Function0<Unit>> $leaveToRail;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$keyUse = var1_1;
                        this.$sectionKeysState = var2_2;
                        this.$vertical = var3_3;
                        this.$scope = $scope;
                        this.$listState = $listState;
                        this.$linePx = $linePx;
                        this.$leaveToRail = $leaveToRail;
                    }

                    /*
                     * Enabled aggressive block sorting
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        SectionKeys sectionKeys;
                        long l;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (HomeScreenKt.getNAVIGATION_KEYS().contains(Key.box-impl((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event)))) {
                            ((Function0)this.$keyUse.getValue()).invoke();
                        }
                        if (Key.equals-impl0((long)(l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)sectionKeys)), (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            SectionKeys sectionKeys2 = (SectionKeys)this.$sectionKeysState.getValue();
                            if (sectionKeys2 != null) {
                                sectionKeys = sectionKeys2;
                                State<Function0<Unit>> state2 = this.$leaveToRail;
                                SectionKeys keys = sectionKeys;
                                if (((Boolean)keys.getAtStart().invoke()).booleanValue()) {
                                    ((Function0)state2.getValue()).invoke();
                                } else {
                                    keys.getMove().invoke((Object)-1);
                                }
                                bl = true;
                                return bl;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                            SectionKeys sectionKeys3 = (SectionKeys)this.$sectionKeysState.getValue();
                            if (sectionKeys3 != null) {
                                SectionKeys sectionKeys4 = sectionKeys3;
                                sectionKeys3.getMove().invoke((Object)1);
                                bl = true;
                                return bl;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            SectionKeys sectionKeys5 = (SectionKeys)this.$sectionKeysState.getValue();
                            if (sectionKeys5 != null) {
                                SectionKeys sectionKeys6 = sectionKeys5;
                                sectionKeys5.getEnter().invoke();
                                bl = true;
                                return bl;
                            }
                        } else {
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                                if (!((Boolean)((Function1)this.$vertical.getValue()).invoke((Object)-1)).booleanValue() && !HomeKeyboardKt.scrollBy(this.$scope, this.$listState, -this.$linePx)) {
                                    bl = false;
                                    return bl;
                                }
                                bl = true;
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                                if (!((Boolean)((Function1)this.$vertical.getValue()).invoke((Object)1)).booleanValue() && !HomeKeyboardKt.scrollBy(this.$scope, this.$listState, this.$linePx)) {
                                    bl = false;
                                    return bl;
                                }
                                bl = true;
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                                long l2;
                                long l3 = l2 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                                bl = HomeKeyboardKt.scrollBy(this.$scope, this.$listState, (float)(-((int)l2)) * 0.85f);
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ())) {
                                long l4;
                                long l5 = l4 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                                bl = HomeKeyboardKt.scrollBy(this.$scope, this.$listState, (float)((int)l4) * 0.85f);
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                                BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listState, null){
                                    private int label;
                                    private /* synthetic */ LazyListState $listState;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$listState = var1_1;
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
                                                if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)0, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                                bl = true;
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                                BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listState, null){
                                    private int label;
                                    private /* synthetic */ LazyListState $listState;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$listState = var1_1;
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
                                                if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)RangesKt.coerceAtLeast((int)(this.$listState.getLayoutInfo().getTotalItemsCount() - 1), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                                bl = true;
                                return bl;
                            }
                        }
                        bl = false;
                        return bl;
                    }
                };
                function013.updateRememberedValue((Object)coroutineScope3);
                object = coroutineScope3;
            } else {
                object = object9;
            }
            function012 = (Function1)object;
            function011 = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent((Modifier)object8, (Function1)function012), invalid$iv2, false, (Composer)function04, 0x70 & n >> 3, 2);
            Modifier modifier = function011;
            Object object11 = $listState;
            PaddingValues paddingValues = $horizontalPadding2;
            boolean bl3 = false;
            Object v17 = null;
            Object v18 = null;
            Object v19 = null;
            boolean bl4 = false;
            Object v21 = null;
            Object v22 = null;
            function1 = $onAnimeClick;
            function09 = $onKeepWatchingClick;
            invalid$iv2 = $onEpisodeClick;
            $horizontalPadding2 = $onSeeAllClick;
            $listState = $composer;
            boolean invalid$iv32 = $composer.changed((Object)$onDebugClick) | $composer.changed((Object)$state$delegate) | $composer.changed($reserveHeroSpace) | $composer.changed($heroSlot) | $composer.changedInstance((Object)$heroAnimes) | $composer.changed((Object)function1) | $composer.changed($currentSection) | $composer.changed($keepSlot) | $composer.changedInstance((Object)$sectionOrder) | $composer.changed((Object)function09) | $composer.changedInstance((Object)$viewModel) | $composer.changed($episodeItemWidth) | $composer.changed($episodesSlot) | $composer.changed((Object)invalid$iv2) | $composer.changed($recentSlot) | $composer.changed((Object)$horizontalPadding2) | $composer.changed($animeItemWidth) | $composer.changed($becauseSlot) | $composer.changed($latinosSlot) | $composer.changed($castellanosSlot) | $composer.changed($newSlot) | $composer.changed($mostViewedSlot) | $composer.changed($popularsSlot);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                void var0_3;
                void value$iv2;
                void var1_4;
                void var3_9;
                object5 = paddingValues;
                it$iv2 = object11;
                function1 = modifier;
                Function1 invalid$iv32 = arg_0 -> HomeScreenKt.HomeScreen$lambda$44$0$1$0$3$0($reserveHeroSpace, $heroSlot, $keepSlot, $episodesSlot, $recentSlot, $becauseSlot, $latinosSlot, $castellanosSlot, $newSlot, $mostViewedSlot, $popularsSlot, $onDebugClick, $state$delegate, $heroAnimes, $onAnimeClick, (int)var3_9, $keyboardMode$delegate, $activeSectionId$delegate, $sectionKeys$delegate, $onKeepWatchingClick, $focusedIndexes, $sectionOrder, $scrollRequest$delegate, $viewModel, $episodeItemWidth, $onEpisodeClick, $onSeeAllClick, $animeItemWidth, arg_0);
                modifier = function1;
                object11 = it$iv2;
                paddingValues = object5;
                bl3 = false;
                v17 = null;
                v18 = null;
                v19 = null;
                bl4 = false;
                v21 = null;
                v22 = null;
                var1_4.updateRememberedValue((Object)value$iv2);
                v23 = var0_3;
            } else {
                void var2_8;
                v23 = var2_8;
            }
            function1 = (Function1)v23;
            LazyDslKt.LazyColumn((Modifier)modifier, (LazyListState)object11, (PaddingValues)paddingValues, (boolean)bl3, v17, v18, v19, (boolean)bl4, v21, v22, (Function1)function1, (Composer)$composer, (int)0, (int)0, (int)1016);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1422555141, startOffset=8859, endOffset=20001)
    private static final Unit HomeScreen$lambda$44$0$1(MutableState $keyboardMode$delegate, float $horizontalPadding, LazyListState $listState, Function0 $onFocusRail, int $currentSection, int $sectionCount, List $sectionOrder, Function1 $onAnimeClick, Function1 $onKeepWatchingClick, Function1 $onEpisodeClick, Function1 $onSeeAllClick, Function0 $onDebugClick, State $state$delegate, boolean $reserveHeroSpace, int $heroSlot, List $heroAnimes, int $keepSlot, HomeViewModel $viewModel, float $episodeItemWidth, int $episodesSlot, int $recentSlot, float $animeItemWidth, int $becauseSlot, int $latinosSlot, int $castellanosSlot, int $newSlot, int $mostViewedSlot, int $popularsSlot, State $isRefreshing$delegate, MutableState $sectionKeys$delegate, SnapshotStateMap $focusedIndexes, MutableState $activeSectionId$delegate, MutableState $scrollRequest$delegate, BoxScope $this$PullToRefreshBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PullToRefreshBox, (String)"$this$PullToRefreshBox");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            MutableState mutableState;
            void var3_3;
            void var2_2;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1422555141, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:178)");
            }
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue)KeyboardModeKt.getLocalKeyboardMode().provides((Object)HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)$keyboardMode$delegate)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-279847739, (boolean)true, (arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$44$0$1$0((float)var1_1, (LazyListState)var2_2, (Function0)var3_3, $currentSection, $sectionCount, $sectionOrder, $onAnimeClick, $onKeepWatchingClick, $onEpisodeClick, $onSeeAllClick, $onDebugClick, $state$delegate, $reserveHeroSpace, $heroSlot, $heroAnimes, $keepSlot, $viewModel, $episodeItemWidth, $episodesSlot, $recentSlot, $animeItemWidth, $becauseSlot, $latinosSlot, $castellanosSlot, $newSlot, $mostViewedSlot, $popularsSlot, mutableState, $isRefreshing$delegate, $sectionKeys$delegate, $focusedIndexes, $activeSectionId$delegate, $scrollRequest$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30 | ProvidedValue.$stable));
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-534499801, startOffset=8576, endOffset=20071)
    private static final Unit HomeScreen$lambda$44(HomeViewModel $viewModel, State $isRefreshing$delegate, MutableState $keyboardMode$delegate, float $horizontalPadding, LazyListState $listState, Function0 $onFocusRail, int $currentSection, int $sectionCount, List $sectionOrder, Function1 $onAnimeClick, Function1 $onKeepWatchingClick, Function1 $onEpisodeClick, Function1 $onSeeAllClick, Function0 $onDebugClick, State $state$delegate, boolean $reserveHeroSpace, int $heroSlot, List $heroAnimes, int $keepSlot, float $episodeItemWidth, int $episodesSlot, int $recentSlot, float $animeItemWidth, int $becauseSlot, int $latinosSlot, int $castellanosSlot, int $newSlot, int $mostViewedSlot, int $popularsSlot, MutableState $sectionKeys$delegate, SnapshotStateMap $focusedIndexes, MutableState $activeSectionId$delegate, MutableState $scrollRequest$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var1_1;
            HomeViewModel homeViewModel;
            void var3_3;
            void var2_2;
            Object object;
            void $this$cache$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-534499801, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.HomeScreen.<anonymous> (HomeScreen.kt:171)");
            }
            Modifier $changed2 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            $composer = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer, (boolean)false);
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
            ChristmasDecorKt.ChristmasBethlehemSky(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), 0.0f, $composer, 6, 2);
            boolean bl = HomeScreenKt.HomeScreen$lambda$6((State<Boolean>)$isRefreshing$delegate);
            materialized$iv$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> HomeScreenKt.HomeScreen$lambda$44$0$0$0($viewModel);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function0 function02 = (Function0)object;
            PullToRefreshKt.PullToRefreshBox-gMrHQkA((boolean)bl, (Function0)function02, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$1830637032$KawaiiAnimesKMP_composeApp(), (boolean)false, (float)0.0f, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1422555141, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$44$0$1((MutableState)var2_2, (float)var3_3, $listState, $onFocusRail, $currentSection, $sectionCount, $sectionOrder, $onAnimeClick, $onKeepWatchingClick, $onEpisodeClick, $onSeeAllClick, $onDebugClick, $state$delegate, $reserveHeroSpace, $heroSlot, $heroAnimes, $keepSlot, homeViewModel, $episodeItemWidth, $episodesSlot, $recentSlot, $animeItemWidth, $becauseSlot, $latinosSlot, $castellanosSlot, $newSlot, $mostViewedSlot, $popularsSlot, (State)var1_1, $sectionKeys$delegate, $focusedIndexes, $activeSectionId$delegate, $scrollRequest$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x6030000, (int)220);
            ChristmasSnowKt.ChristmasHomeSnow(SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, $composer, 6, 2);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var33_33;
            var33_33.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$lambda$45(Function1 $onAnimeClick, Function1 $onEpisodeClick, Function1 $onKeepWatchingClick, Function1 $onSeeAllClick, Function1 $onGenreClick, Function0 $onDebugClick, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        HomeScreenKt.HomeScreen((Function1<? super Anime, Unit>)$onAnimeClick, (Function1<? super EpisodeWithAnime, Unit>)var1_1, (Function1<? super KeepWatchingItem, Unit>)var2_2, (Function1<? super String, Unit>)var3_3, (Function1<? super String, Unit>)$onGenreClick, (Function0<Unit>)$onDebugClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$focusFor$lambda$24(List $sectionOrder, int $slot, MutableState $keyboardMode$delegate, MutableState $activeSectionId$delegate) {
        block1: {
            void var1_1;
            if (HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)$keyboardMode$delegate)) break block1;
            String string2 = (String)CollectionsKt.getOrNull((List)$sectionOrder, (int)var1_1);
            if (string2 != null) {
                String string3;
                void var3_3;
                String it = string2;
                HomeScreenKt.HomeScreen$lambda$19((MutableState<String>)var3_3, string3);
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$focusFor$lambda$25(List $sectionOrder, int $slot, SnapshotStateMap $focusedIndexes, int index) {
        block0: {
            void var3_3;
            String string2;
            void var2_2;
            void var1_1;
            String string3 = (String)CollectionsKt.getOrNull((List)$sectionOrder, (int)var1_1);
            if (string3 == null) break block0;
            String it = string3;
            ((Map)var2_2).put(string2, (int)var3_3);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeScreen$focusFor$lambda$26(MutableState $sectionKeys$delegate, SectionKeys it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        HomeScreenKt.HomeScreen$lambda$12((MutableState<SectionKeys>)mutableState, (SectionKeys)var1_1);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$HomeScreen$lambda$18(MutableState $activeSectionId$delegate) {
        return HomeScreenKt.HomeScreen$lambda$18((MutableState<String>)$activeSectionId$delegate);
    }

    public static final /* synthetic */ boolean access$HomeScreen$lambda$15(MutableState $keyboardMode$delegate) {
        return HomeScreenKt.HomeScreen$lambda$15((MutableState<Boolean>)$keyboardMode$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$HomeScreen$lambda$22(MutableState $scrollRequest$delegate, Pair pair) {
        void var1_1;
        HomeScreenKt.HomeScreen$lambda$22((MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate, (Pair<Integer, Integer>)var1_1);
    }

    public static final /* synthetic */ Pair access$HomeScreen$lambda$21(MutableState $scrollRequest$delegate) {
        return HomeScreenKt.HomeScreen$lambda$21((MutableState<Pair<Integer, Integer>>)$scrollRequest$delegate);
    }

    static {
        Object[] objectArray = new Key[6];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Key.box-impl((long)Key.Companion.getDirectionLeft-EK5gGoQ());
        objectArray2[1] = Key.box-impl((long)Key.Companion.getDirectionRight-EK5gGoQ());
        objectArray2[2] = Key.box-impl((long)Key.Companion.getDirectionUp-EK5gGoQ());
        objectArray2[3] = Key.box-impl((long)Key.Companion.getDirectionDown-EK5gGoQ());
        objectArray2[4] = Key.box-impl((long)Key.Companion.getEnter-EK5gGoQ());
        objectArray2[5] = Key.box-impl((long)Key.Companion.getNumPadEnter-EK5gGoQ());
        NAVIGATION_KEYS = SetsKt.setOf((Object[])objectArray2);
        SECTION_GAP = Dp.constructor-impl((float)40.0f);
        HERO_PLACEHOLDER_HEIGHT = Dp.constructor-impl((float)500.0f);
    }
}

