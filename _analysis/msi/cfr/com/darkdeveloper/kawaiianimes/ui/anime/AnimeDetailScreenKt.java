/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.ViewModelStore
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.compose.FlowExtKt
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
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
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.parameter.ParametersHolderKt
 *  org.koin.core.scope.Scope
 *  org.koin.viewmodel.CreationExtrasExtKt
 *  org.koin.viewmodel.GetViewModelKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveDownloadsByAnimeUseCase;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreenKt$AnimeDetailScreen$lambda$3$;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailSectionsKt;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailUiState;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt;
import com.darkdeveloper.kawaiianimes.ui.anime.DetailHeroKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModalKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailFocusMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailMove;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailNavigation;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadChoice;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadPlan;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadRangeText;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserLogic;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeOrder;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionActions;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionData;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.JumpBuffer;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.SavedDetail;
import com.darkdeveloper.kawaiianimes.ui.browse.TypeToSearchKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastParser;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.ToastKind;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.AnimeDownloadStatus;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNavigationPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.EpisodesKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import java.lang.invoke.LambdaMetafactory;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000L\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012\u00b2\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002\u00b2\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2={"HERO_CONTROLS_GUEST", "", "DOWNLOAD_TOAST_MS", "", "HERO_CONTROLS_MEMBER", "TOOLBAR_BASIC", "TOOLBAR_PREMIUM", "AnimeDetailScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "episodesState", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "downloadStatus", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "downloadSource", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "episodeColumns"})
@SourceDebugExtension(value={"SMAP\nAnimeDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 5 Inject.kt\norg/koin/compose/InjectKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 13 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 14 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,470:1\n75#2:471\n1047#3,6:472\n1128#3,3:493\n1131#3,3:497\n1047#3,3:500\n1050#3,3:508\n1047#3,6:511\n1047#3,6:517\n1047#3,6:523\n1047#3,6:529\n1047#3,6:535\n1047#3,6:541\n1047#3,6:547\n1047#3,6:553\n1047#3,6:559\n1047#3,6:565\n1047#3,3:571\n1050#3,3:588\n1047#3,3:591\n1050#3,3:595\n1047#3,6:598\n1047#3,6:608\n1047#3,6:614\n1047#3,6:620\n1047#3,6:626\n1047#3,3:632\n1050#3,3:639\n1047#3,3:642\n1050#3,3:651\n1047#3,6:654\n1047#3,6:660\n1047#3,6:666\n1047#3,6:672\n1047#3,6:678\n1047#3,6:748\n1047#3,6:754\n1047#3,6:760\n1047#3,6:800\n1047#3,6:806\n1047#3,6:812\n1047#3,6:818\n1047#3,6:824\n1047#3,6:830\n1047#3,6:836\n1047#3,6:842\n1047#3,6:848\n1047#3,6:854\n1047#3,6:869\n1047#3,6:875\n1047#3,6:881\n1047#3,6:887\n1047#3,6:893\n1047#3,6:899\n1047#3,6:936\n1047#3,6:942\n1047#3,6:948\n1047#3,6:954\n1047#3,6:993\n1047#3,6:999\n1047#3,6:1005\n1047#3,6:1011\n1047#3,6:1017\n1047#3,6:1023\n54#4:478\n48#4,9:479\n90#5:488\n88#5,4:489\n92#5:496\n49#6:503\n51#6:507\n45#7:504\n49#7:506\n105#8:505\n2753#9,14:574\n1745#9:604\n1820#9,3:605\n1745#9:635\n1820#9,3:636\n777#9:645\n873#9:646\n2091#9,3:647\n874#9:650\n777#9:921\n873#9,2:922\n1945#9,3:924\n777#9:927\n873#9,2:928\n2199#9,2:930\n1745#9:932\n1820#9,3:933\n1#10:594\n70#11:684\n67#11,9:685\n77#11:908\n81#12,6:694\n88#12,6:709\n81#12,6:726\n88#12,6:741\n81#12,6:777\n88#12,6:792\n96#12:862\n96#12:867\n96#12:907\n81#12,6:971\n88#12,6:986\n96#12:1031\n402#13,9:700\n411#13:715\n402#13,9:732\n411#13:747\n402#13,9:783\n411#13:798\n412#13,2:860\n412#13,2:865\n412#13,2:905\n402#13,9:977\n411#13:992\n412#13,2:1029\n87#14:716\n84#14,9:717\n87#14:767\n84#14,9:768\n94#14:863\n94#14:868\n87#14:962\n85#14,8:963\n94#14:1032\n142#15:766\n142#15:799\n142#15:864\n142#15:960\n142#15:961\n85#16:909\n85#16:910\n85#16:911\n85#16:912\n117#16,2:913\n85#16:915\n117#16,2:916\n78#17:918\n111#17,2:919\n*S KotlinDebug\n*F\n+ 1 AnimeDetailScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt\n*L\n115#1:471\n119#1:472,6\n124#1:493,3\n124#1:497,3\n125#1:500,3\n125#1:508,3\n129#1:511,6\n130#1:517,6\n133#1:523,6\n134#1:529,6\n135#1:535,6\n136#1:541,6\n137#1:547,6\n139#1:553,6\n140#1:559,6\n141#1:565,6\n142#1:571,3\n142#1:588,3\n143#1:591,3\n143#1:595,3\n144#1:598,6\n153#1:608,6\n154#1:614,6\n157#1:620,6\n161#1:626,6\n174#1:632,3\n174#1:639,3\n175#1:642,3\n175#1:651,3\n194#1:654,6\n202#1:660,6\n205#1:666,6\n213#1:672,6\n331#1:678,6\n349#1:748,6\n350#1:754,6\n351#1:760,6\n395#1:800,6\n396#1:806,6\n397#1:812,6\n398#1:818,6\n399#1:824,6\n400#1:830,6\n401#1:836,6\n402#1:842,6\n403#1:848,6\n405#1:854,6\n450#1:869,6\n456#1:875,6\n457#1:881,6\n458#1:887,6\n463#1:893,6\n466#1:899,6\n360#1:936,6\n361#1:942,6\n362#1:948,6\n363#1:954,6\n421#1:993,6\n422#1:999,6\n430#1:1005,6\n431#1:1011,6\n438#1:1017,6\n439#1:1023,6\n117#1:478\n117#1:479,9\n124#1:488\n124#1:489,4\n124#1:496\n126#1:503\n126#1:507\n126#1:504\n126#1:506\n126#1:505\n142#1:574,14\n150#1:604\n150#1:605,3\n174#1:635\n174#1:636,3\n176#1:645\n176#1:646\n176#1:647,3\n176#1:650\n189#1:921\n189#1:922,2\n190#1:924,3\n191#1:927\n191#1:928,2\n191#1:930,2\n277#1:932\n277#1:933,3\n327#1:684\n327#1:685,9\n327#1:908\n327#1:694,6\n327#1:709,6\n339#1:726,6\n339#1:741,6\n369#1:777,6\n369#1:792,6\n369#1:862\n339#1:867\n327#1:907\n410#1:971,6\n410#1:986,6\n410#1:1031\n327#1:700,9\n327#1:715\n339#1:732,9\n339#1:747\n369#1:783,9\n369#1:798\n369#1:860,2\n339#1:865,2\n327#1:905,2\n410#1:977,9\n410#1:992\n410#1:1029,2\n339#1:716\n339#1:717,9\n369#1:767\n369#1:768,9\n369#1:863\n339#1:868\n410#1:962\n410#1:963,8\n410#1:1032\n372#1:766\n375#1:799\n444#1:864\n413#1:960\n414#1:961\n116#1:909\n121#1:910\n125#1:911\n135#1:912\n135#1:913,2\n136#1:915\n136#1:916,2\n137#1:918\n137#1:919,2\n*E\n"})
public final class AnimeDetailScreenKt {
    private static final int HERO_CONTROLS_GUEST = 2;
    private static final long DOWNLOAD_TOAST_MS = 5200L;
    private static final int HERO_CONTROLS_MEMBER = 6;
    private static final int TOOLBAR_BASIC = 1;
    private static final int TOOLBAR_PREMIUM = 2;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-572288475, startOffset=6181, endOffset=23844)
    public static final void AnimeDetailScreen(AnimeDetailViewModel viewModel, AnimeDetailKey route, Composer $composer, int $changed) {
        void var2_2;
        ScopeUpdateScope scopeUpdateScope;
        block133: {
            block127: {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                KFunction kFunction;
                Object object5;
                KFunction kFunction2;
                Object object6;
                Object object7;
                Object object8;
                void modifier$iv$iv;
                void $composer2;
                Composer $composer$iv$iv$iv;
                List downloadChoices;
                Object $this$cache$iv;
                MutableState downloadSource$delegate;
                State episodesState$delegate;
                EpisodesViewModel episodesViewModel;
                State state$delegate;
                AppNavigator navigator;
                int $dirty;
                block129: {
                    block130: {
                        Object object9;
                        Object object10;
                        Object object11;
                        KFunction kFunction3;
                        Object object12;
                        Function0 function0;
                        Object object13;
                        KFunction kFunction4;
                        Object object14;
                        KFunction kFunction5;
                        Object object15;
                        Function0 function02;
                        Object object16;
                        Function1 function1;
                        Object object17;
                        KFunction kFunction6;
                        Function1 function12;
                        Object object18;
                        Function1 value$iv;
                        Function1 function13;
                        boolean bl;
                        EpisodeSectionData episodeSectionData;
                        EpisodeBrowserState episodeBrowserState;
                        List list;
                        List list2;
                        EpisodeSelection episodeSelection;
                        Integer n;
                        Integer n2;
                        void $this$cache$iv2;
                        Object object19;
                        void $composer3;
                        void $composer$iv;
                        void measurePolicy$iv$iv;
                        void modifier$iv$iv2;
                        void modifier$iv;
                        Object object20;
                        Object object21;
                        KFunction kFunction7;
                        Function0 function03;
                        Object object22;
                        Function0 value$iv2;
                        Function0 function04;
                        Anime anime;
                        Object object23;
                        void $this$cache$iv3;
                        void $composer4;
                        int n3;
                        Object object24;
                        Anime anime2;
                        ColumnScope $this$AnimeDetailScreen_u24lambda_u2453_u240;
                        void $composer$iv$iv$iv2;
                        DetailZone.Hero heroZone;
                        Anime anime3;
                        List franchise;
                        Episode firstEpisode;
                        EpisodeResumeAction resume;
                        List page;
                        List ordered;
                        MutableIntState episodeColumns$delegate;
                        MutableState zone$delegate;
                        EpisodeSelection selection;
                        EpisodeBrowserState browser;
                        State downloadStatus$delegate;
                        boolean bodyReady;
                        block132: {
                            block131: {
                                void $composer$iv2;
                                void measurePolicy$iv$iv2;
                                Object layout;
                                ScrollState verticalScrollState;
                                block128: {
                                    Composer $composer$iv3;
                                    void measurePolicy$iv$iv3;
                                    Composer factory$iv$iv$iv;
                                    void modifier$iv$iv3;
                                    void modifier$iv2;
                                    Object object25;
                                    List<DownloadChoice> list3;
                                    void $this$cache$iv4;
                                    Object object26;
                                    Object object27;
                                    Object object28;
                                    Object object29;
                                    Collection destination$iv$iv;
                                    void $this$cache$iv5;
                                    List list4;
                                    Iterable value$iv3;
                                    Object $this$cache$iv6;
                                    Object object30;
                                    Object object31;
                                    Object object32;
                                    Object object33;
                                    Function2 value$iv4;
                                    Object object34;
                                    Object object35;
                                    Object $this$cache$iv7;
                                    List list5;
                                    Object $this$map$iv;
                                    Iterator iterator;
                                    void $this$cache$iv8;
                                    Object object36;
                                    Iterable<Anime> $this$cache$iv9;
                                    Episode episode;
                                    Episode value$iv5;
                                    Iterator iterator$iv;
                                    Object object37;
                                    Object value$iv6;
                                    List<Episode> list6;
                                    Object $this$cache$iv10;
                                    List<Episode> list7;
                                    List value$iv7;
                                    void $this$cache$iv11;
                                    Object object38;
                                    Object object39;
                                    Object $this$cache$iv12;
                                    Object object40;
                                    MutableState value$iv8;
                                    MutableState $this$cache$iv13;
                                    Object object41;
                                    MutableState $this$cache$iv622;
                                    Object object42;
                                    EpisodeSelection $this$cache$iv522;
                                    Object object43;
                                    Object value$iv9;
                                    JumpBuffer $this$cache$iv422;
                                    Object object44;
                                    EpisodeBrowserState $this$cache$iv322;
                                    Object object45;
                                    Flow value$iv10;
                                    SavedDetail $this$cache$iv222;
                                    Object object46;
                                    void $this$cache$iv$iv;
                                    void parameters$iv;
                                    void key$iv;
                                    Object object47;
                                    void $this$cache$iv14;
                                    void this_$iv;
                                    Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                                    Intrinsics.checkNotNullParameter((Object)route, (String)"route");
                                    $composer = $composer.startRestartGroup(-572288475);
                                    $dirty = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
                                    }
                                    if (($changed & 0x30) == 0) {
                                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)route) : $composer.changedInstance((Object)route)) ? 32 : 16;
                                    }
                                    if (!$composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) break block127;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart((int)-572288475, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen (AnimeDetailScreen.kt:113)");
                                    }
                                    CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
                                    Composer composer = $composer;
                                    Object object48 = composer.consume((CompositionLocal)this_$iv);
                                    navigator = (AppNavigator)object48;
                                    state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
                                    object48 = "desktop_episodes_" + route.getAnimeId();
                                    Composer composer2 = $composer;
                                    boolean invalid$iv22 = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)route);
                                    Object it$iv = $this$cache$iv14.rememberedValue();
                                    if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                                        Function0 value$iv11 = () -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$1$0(route);
                                        $this$cache$iv14.updateRememberedValue((Object)value$iv11);
                                        object47 = value$iv11;
                                    } else {
                                        object47 = it$iv;
                                    }
                                    Function0 function05 = (Function0)object47;
                                    Composer $composer$iv4 = $composer;
                                    ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer$iv4, LocalViewModelStoreOwner.$stable);
                                    if (viewModelStoreOwner == null) {
                                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                                    }
                                    ViewModelStoreOwner viewModelStoreOwner$iv = viewModelStoreOwner;
                                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras((ViewModelStoreOwner)viewModelStoreOwner);
                                    Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv4, (int)0);
                                    extras$iv = GetViewModelKt.resolveViewModel((KClass)Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), (ViewModelStore)viewModelStoreOwner$iv.getViewModelStore(), (String)key$iv, (CreationExtras)extras$iv, null, (Scope)scope$iv, (Function0)parameters$iv);
                                    episodesViewModel = (EpisodesViewModel)extras$iv;
                                    episodesState$delegate = FlowExtKt.collectAsStateWithLifecycle(episodesViewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
                                    verticalScrollState = ScrollKt.rememberScrollState((int)0, (Composer)$composer, (int)0, (int)1);
                                    bodyReady = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getAnime() != null;
                                    $composer$iv4 = $composer;
                                    Scope scope$iv22 = KoinApplicationKt.currentKoinScope((Composer)$composer$iv4, (int)0);
                                    extras$iv = $composer$iv4;
                                    boolean invalid$iv$iv = $composer$iv4.changed(null) | $composer$iv4.changed((Object)scope$iv22);
                                    Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
                                    if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv$iv = Scope.get$default((Scope)scope$iv22, (KClass)Reflection.getOrCreateKotlinClass(ObserveDownloadsByAnimeUseCase.class), null, null, (int)4, null);
                                        $this$cache$iv$iv.updateRememberedValue(value$iv$iv);
                                        object46 = value$iv$iv;
                                    } else {
                                        object46 = it$iv$iv;
                                    }
                                    Object object49 = object46;
                                    Object object50 = object46;
                                    ObserveDownloadsByAnimeUseCase observeDownloads = (ObserveDownloadsByAnimeUseCase)object46;
                                    int scope$iv22 = route.getAnimeId();
                                    Composer invalid$iv22 = $composer;
                                    boolean invalid$iv32 = $composer.changed(scope$iv22);
                                    Object it$iv2 = $this$cache$iv222.rememberedValue();
                                    if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                                        Flow<List<DownloadedEpisode>> flow;
                                        Flow<List<DownloadedEpisode>> $this$unsafeTransform$iv$iv = flow = observeDownloads.invoke(route.getAnimeId());
                                        value$iv10 = FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<AnimeDownloadStatus>($this$unsafeTransform$iv$iv, route){
                                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                            private /* synthetic */ AnimeDetailKey $route$inlined;
                                            {
                                                this.$this_unsafeTransform$inlined = flow;
                                                this.$route$inlined = animeDetailKey;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                                if (!($completion instanceof AnimeDetailScreen$lambda$3$$inlined$map$1$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        private /* synthetic */ AnimeDetailScreen$lambda$3$$inlined$map$1 this$0;
                                                        Object L$0;
                                                        Object L$1;
                                                        Object L$2;
                                                        {
                                                            void var2_2;
                                                            void var1_1;
                                                            this.this$0 = var1_1;
                                                            super((Continuation)var2_2);
                                                        }

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        public final Object invokeSuspend(Object $result) {
                                                            void var1_1;
                                                            this.result = var1_1;
                                                            this.label |= Integer.MIN_VALUE;
                                                            return this.this$0.collect(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.$route$inlined){
                                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                                            private /* synthetic */ AnimeDetailKey $route$inlined;
                                                            {
                                                                void var1_1;
                                                                this.$this_unsafeFlow = var1_1;
                                                                this.$route$inlined = animeDetailKey;
                                                            }

                                                            /*
                                                             * Unable to fully structure code
                                                             * Could not resolve type clashes
                                                             */
                                                            public final Object emit(Object value, Continuation $completion) {
                                                                if (!($completion instanceof AnimeDetailScreen$lambda$3$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                                var3_3 = $completion;
                                                                if ((var3_3.label & -2147483648) != 0) {
                                                                    var3_3.label -= -2147483648;
                                                                } else lbl-1000:
                                                                // 2 sources

                                                                {
                                                                    $continuation = new ContinuationImpl(this, $completion){
                                                                        Object L$0;
                                                                        /* synthetic */ Object result;
                                                                        int label;
                                                                        Object L$1;
                                                                        Object L$2;
                                                                        Object L$3;
                                                                        private Object L$4;
                                                                        private int I$0;
                                                                        private /* synthetic */ AnimeDetailScreen$lambda$3$$inlined$map$1$2 this$0;
                                                                        {
                                                                            void var2_2;
                                                                            void var1_1;
                                                                            this.this$0 = var1_1;
                                                                            super((Continuation)var2_2);
                                                                        }

                                                                        /*
                                                                         * WARNING - void declaration
                                                                         */
                                                                        public final Object invokeSuspend(Object $result) {
                                                                            void var1_1;
                                                                            this.result = var1_1;
                                                                            this.label |= Integer.MIN_VALUE;
                                                                            return this.this$0.emit(null, (Continuation)this);
                                                                        }
                                                                    };
                                                                }
                                                                $result /* !! */  = $continuation.result;
                                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                switch ($continuation.label) {
                                                                    case 0: {
                                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                                        $result /* !! */  = $continuation;
                                                                        var5_5 = value;
                                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                                        (Continuation)$continuation;
                                                                        it = (List)value;
                                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                                        $continuation.label = 1;
                                                                        if (var7_7.emit((Object)AnimeDownloadStatus.Companion.from(this.$route$inlined.getAnimeId(), it), (Continuation)$continuation) == var4_4) {
                                                                            return var4_4;
                                                                        }
                                                                        ** GOTO lbl37
                                                                    }
                                                                    case 1: {
                                                                        (FlowCollector)$continuation.L$3;
                                                                        $continuation.L$2;
                                                                        $continuation.L$1;
                                                                        var3_3.L$0;
                                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl37:
                                                                        // 2 sources

                                                                        return Unit.INSTANCE;
                                                                    }
                                                                }
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                        }, (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl29
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$2;
                                                        $continuation.L$1;
                                                        (FlowCollector)var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }));
                                        $this$cache$iv222.updateRememberedValue(value$iv10);
                                        object45 = value$iv10;
                                    } else {
                                        object45 = it$iv2;
                                    }
                                    $composer$iv4 = (Flow)object45;
                                    downloadStatus$delegate = FlowExtKt.collectAsStateWithLifecycle((Flow)$composer$iv4, (Object)new AnimeDownloadStatus(route.getAnimeId(), 0, 0, null), null, null, null, (Composer)$composer, (int)0, (int)14);
                                    int $composer$iv22 = route.getAnimeId();
                                    Composer invalid$iv32 = $composer;
                                    boolean invalid$iv42 = $composer.changed($composer$iv22);
                                    Object it$iv3 = $this$cache$iv322.rememberedValue();
                                    if (invalid$iv42 || it$iv3 == Composer.Companion.getEmpty()) {
                                        SavedDetail value$iv12 = DetailFocusMemoryKt.getDefaultDetailFocusMemory().get(route.getAnimeId());
                                        $this$cache$iv322.updateRememberedValue(value$iv12);
                                        object44 = value$iv12;
                                    } else {
                                        object44 = it$iv3;
                                    }
                                    SavedDetail saved = $this$cache$iv222 = (SavedDetail)object44;
                                    int $this$cache$iv222 = route.getAnimeId();
                                    Composer invalid$iv42 = $composer;
                                    boolean invalid$iv52 = $composer.changed($this$cache$iv222);
                                    Object it$iv4 = $this$cache$iv422.rememberedValue();
                                    if (invalid$iv52 || it$iv4 == Composer.Companion.getEmpty()) {
                                        Object object51 = saved;
                                        if (object51 == null || (object51 = object51.getOrder()) == null) {
                                            object51 = EpisodeOrder.Newest;
                                        }
                                        SavedDetail savedDetail = saved;
                                        int n4 = savedDetail != null ? savedDetail.getRange() : 0;
                                        SavedDetail savedDetail2 = saved;
                                        String string2 = savedDetail2 != null ? savedDetail2.getQuery() : null;
                                        if (string2 == null) {
                                            string2 = "";
                                        }
                                        value$iv9 = new EpisodeBrowserState((EpisodeOrder)((Object)object51), n4, string2);
                                        $this$cache$iv422.updateRememberedValue(value$iv9);
                                        object43 = value$iv9;
                                    } else {
                                        object43 = it$iv4;
                                    }
                                    browser = $this$cache$iv322 = (EpisodeBrowserState)object43;
                                    int $this$cache$iv322 = route.getAnimeId();
                                    Composer invalid$iv52 = $composer;
                                    boolean invalid$iv62 = $composer.changed($this$cache$iv322);
                                    Object it$iv5 = $this$cache$iv522.rememberedValue();
                                    if (invalid$iv62 || it$iv5 == Composer.Companion.getEmpty()) {
                                        value$iv9 = new JumpBuffer(0L, 1);
                                        $this$cache$iv522.updateRememberedValue(value$iv9);
                                        object42 = value$iv9;
                                    } else {
                                        object42 = it$iv5;
                                    }
                                    JumpBuffer jump = $this$cache$iv422 = (JumpBuffer)object42;
                                    int $this$cache$iv422 = route.getAnimeId();
                                    Composer invalid$iv62 = $composer;
                                    boolean invalid$iv72 = $composer.changed($this$cache$iv422);
                                    Object it$iv6 = $this$cache$iv622.rememberedValue();
                                    if (invalid$iv72 || it$iv6 == Composer.Companion.getEmpty()) {
                                        EpisodeSelection value$iv13 = new EpisodeSelection();
                                        $this$cache$iv622.updateRememberedValue((Object)value$iv13);
                                        object41 = value$iv13;
                                    } else {
                                        object41 = it$iv6;
                                    }
                                    selection = $this$cache$iv522 = (EpisodeSelection)object41;
                                    int $this$cache$iv522 = route.getAnimeId();
                                    Composer invalid$iv72 = $composer;
                                    boolean invalid$iv82 = $composer.changed($this$cache$iv522);
                                    List<Episode> it$iv7 = $this$cache$iv13.rememberedValue();
                                    if (invalid$iv82 || it$iv7 == Composer.Companion.getEmpty()) {
                                        value$iv8 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                                        $this$cache$iv13.updateRememberedValue((Object)value$iv8);
                                        object40 = value$iv8;
                                    } else {
                                        object40 = it$iv7;
                                    }
                                    downloadSource$delegate = $this$cache$iv622 = (MutableState)object40;
                                    int $this$cache$iv622 = route.getAnimeId();
                                    Composer invalid$iv82 = $composer;
                                    boolean invalid$iv1022 = $composer.changed($this$cache$iv622);
                                    Object it$iv8 = $this$cache$iv12.rememberedValue();
                                    if (invalid$iv1022 || it$iv8 == Composer.Companion.getEmpty()) {
                                        SavedDetail savedDetail = saved;
                                        MutableState value$iv14 = SnapshotStateKt.mutableStateOf$default((Object)(savedDetail != null ? savedDetail.getZone() : null), null, (int)2, null);
                                        $this$cache$iv12.updateRememberedValue((Object)value$iv14);
                                        object39 = value$iv14;
                                    } else {
                                        object39 = it$iv8;
                                    }
                                    zone$delegate = $this$cache$iv13 = (MutableState)object39;
                                    $this$cache$iv12 = $composer;
                                    it$iv8 = $this$cache$iv12.rememberedValue();
                                    if (it$iv8 == Composer.Companion.getEmpty()) {
                                        value$iv10 = SnapshotIntStateKt.mutableIntStateOf((int)6);
                                        $this$cache$iv12.updateRememberedValue((Object)value$iv10);
                                        object38 = value$iv10;
                                    } else {
                                        object38 = it$iv8;
                                    }
                                    $this$cache$iv13 = (MutableIntState)object38;
                                    episodeColumns$delegate = $this$cache$iv13;
                                    $this$cache$iv12 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                    String invalid$iv1022 = browser.getQuery();
                                    it$iv7 = browser.getOrder();
                                    value$iv8 = $composer;
                                    boolean invalid$iv92 = $composer.changed($this$cache$iv12) | $composer.changed((Object)invalid$iv1022) | $composer.changed(((Enum)((Object)it$iv7)).ordinal());
                                    List<Episode> it$iv9 = $this$cache$iv11.rememberedValue();
                                    if (invalid$iv92 || it$iv9 == Composer.Companion.getEmpty()) {
                                        value$iv7 = browser.ordered(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes());
                                        $this$cache$iv11.updateRememberedValue(value$iv7);
                                        list7 = value$iv7;
                                    } else {
                                        list7 = it$iv9;
                                    }
                                    it$iv8 = list7;
                                    ordered = it$iv8;
                                    int invalid$iv1022 = browser.getRange();
                                    it$iv8 = $composer;
                                    boolean invalid$iv112 = $composer.changed((Object)ordered) | $composer.changed(invalid$iv1022);
                                    List<Episode> it$iv10 = $this$cache$iv10.rememberedValue();
                                    if (invalid$iv112 || it$iv10 == Composer.Companion.getEmpty()) {
                                        List<Episode> value$iv15 = browser.page(ordered);
                                        $this$cache$iv10.updateRememberedValue(value$iv15);
                                        list6 = value$iv15;
                                    } else {
                                        list6 = it$iv10;
                                    }
                                    it$iv7 = list6;
                                    page = it$iv7;
                                    it$iv7 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                    $this$cache$iv10 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getLastProgress();
                                    Composer invalid$iv92 = $composer;
                                    boolean invalid$iv = $composer.changed(it$iv7) | $composer.changed($this$cache$iv10);
                                    Object it$iv11 = $this$cache$iv.rememberedValue();
                                    if (invalid$iv || it$iv11 == Composer.Companion.getEmpty()) {
                                        value$iv6 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getLastProgress());
                                        $this$cache$iv.updateRememberedValue(value$iv6);
                                        object37 = value$iv6;
                                    } else {
                                        object37 = it$iv11;
                                    }
                                    List<Anime> invalid$iv112 = (EpisodeResumeAction)object37;
                                    resume = invalid$iv112;
                                    $this$cache$iv10 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                    $this$cache$iv = $composer;
                                    invalid$iv = $composer.changed($this$cache$iv10);
                                    it$iv11 = $this$cache$iv.rememberedValue();
                                    if (invalid$iv || it$iv11 == Composer.Companion.getEmpty()) {
                                        Object v20;
                                        value$iv6 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                        iterator$iv = value$iv6.iterator();
                                        if (!iterator$iv.hasNext()) {
                                            v20 = null;
                                        } else {
                                            Object minElem$iv = iterator$iv.next();
                                            if (!iterator$iv.hasNext()) {
                                                v20 = minElem$iv;
                                            } else {
                                                value$iv7 = (Episode)minElem$iv;
                                                int minValue$iv = ((Episode)((Object)value$iv7)).getNumber();
                                                do {
                                                    Object e$iv;
                                                    int v$iv;
                                                    if (minValue$iv <= (v$iv = (invalid$iv = (Episode)(e$iv = iterator$iv.next())).getNumber())) continue;
                                                    minElem$iv = e$iv;
                                                    minValue$iv = v$iv;
                                                } while (iterator$iv.hasNext());
                                                v20 = minElem$iv;
                                            }
                                        }
                                        value$iv5 = v20;
                                        $this$cache$iv.updateRememberedValue((Object)value$iv5);
                                        episode = value$iv5;
                                    } else {
                                        episode = value$iv5;
                                    }
                                    invalid$iv112 = episode;
                                    firstEpisode = invalid$iv112;
                                    invalid$iv112 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getFranchiseTimeline();
                                    Composer v$iv = $composer;
                                    boolean invalid$iv122 = $composer.changed(invalid$iv112);
                                    Object it$iv12 = $this$cache$iv9.rememberedValue();
                                    if (invalid$iv122 || it$iv12 == Composer.Companion.getEmpty()) {
                                        List list8 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getFranchiseTimeline();
                                        iterator$iv = list8;
                                        List list9 = list8.size() > 1 ? list8 : null;
                                        if (list9 == null) {
                                            list9 = CollectionsKt.emptyList();
                                        }
                                        value$iv7 = list9;
                                        $this$cache$iv9.updateRememberedValue(value$iv7);
                                        object36 = value$iv7;
                                    } else {
                                        object36 = it$iv12;
                                    }
                                    $this$cache$iv = (List)object36;
                                    franchise = $this$cache$iv;
                                    $this$cache$iv = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getRelated();
                                    $this$cache$iv9 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getRecommendations();
                                    value$iv5 = $composer;
                                    boolean invalid$iv132 = $composer.changed((Object)franchise) | $composer.changed($this$cache$iv) | $composer.changed($this$cache$iv9);
                                    Object it$iv13 = $this$cache$iv8.rememberedValue();
                                    if (invalid$iv132 || it$iv13 == Composer.Companion.getEmpty()) {
                                        Object[] objectArray = new List[3];
                                        Object[] invalid$iv132 = objectArray;
                                        objectArray[0] = franchise;
                                        invalid$iv132[1] = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getRelated();
                                        invalid$iv132[2] = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getRecommendations();
                                        value$iv7 = CollectionsKt.listOf((Object[])invalid$iv132);
                                        $this$cache$iv8.updateRememberedValue((Object)value$iv7);
                                        iterator = value$iv7;
                                    } else {
                                        iterator = it$iv13;
                                    }
                                    List sections = invalid$iv122 = (List)((Object)iterator);
                                    int n5 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).isLoggedIn() ? 6 : 2;
                                    int n6 = !bodyReady || AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes().isEmpty() ? 0 : (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).isPremium() ? 2 : 1) + (AnimeDetailScreenKt.AnimeDetailScreen$lambda$4((State<AnimeDownloadStatus>)downloadStatus$delegate).getVisible() ? 1 : 0);
                                    int n7 = bodyReady ? page.size() : 0;
                                    int n8 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$16(episodeColumns$delegate);
                                    if (bodyReady) {
                                        Collection<Integer> collection;
                                        void $this$mapTo$iv$iv;
                                        $this$cache$iv9 = sections;
                                        int n9 = n8;
                                        int n10 = n7;
                                        int n11 = n6;
                                        int n12 = n5;
                                        $this$cache$iv8 = $this$map$iv;
                                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (Object item$iv$iv : $this$mapTo$iv$iv) {
                                            void it;
                                            iterator$iv = (List)item$iv$iv;
                                            collection = destination$iv$iv2;
                                            Integer n13 = it.size();
                                            collection.add(n13);
                                        }
                                        collection = (List)destination$iv$iv2;
                                        n5 = n12;
                                        n6 = n11;
                                        n7 = n10;
                                        n8 = n9;
                                        list5 = collection;
                                    } else {
                                        list5 = CollectionsKt.emptyList();
                                    }
                                    List list10 = list5;
                                    int n14 = n8;
                                    int n15 = n7;
                                    int n16 = n6;
                                    int n17 = n5;
                                    layout = new DetailLayout(n17, n16, n15, n14, list10);
                                    Integer n18 = route.getAnimeId();
                                    List invalid$iv122 = $composer;
                                    boolean invalid$iv14 = $composer.changedInstance((Object)saved) | $composer.changed((Object)verticalScrollState);
                                    Object it$iv14 = $this$cache$iv7.rememberedValue();
                                    if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                                        object35 = n18;
                                        object34 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(saved, verticalScrollState, null){
                                            private int label;
                                            private /* synthetic */ SavedDetail $saved;
                                            private /* synthetic */ ScrollState $verticalScrollState;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$saved = var1_1;
                                                this.$verticalScrollState = var2_2;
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
                                                        SavedDetail savedDetail = this.$saved;
                                                        if ((savedDetail != null ? savedDetail.getZone() : null) != null) return Unit.INSTANCE;
                                                        this.label = 1;
                                                        if (this.$verticalScrollState.scrollTo(0, (Continuation)this) != object) return Unit.INSTANCE;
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
                                        n18 = object35;
                                        value$iv4 = object34;
                                        $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                                        object33 = value$iv4;
                                    } else {
                                        object33 = it$iv14;
                                    }
                                    $this$map$iv = (Function2)object33;
                                    EffectsKt.LaunchedEffect((Object)n18, (Function2)$this$map$iv, (Composer)$composer, (int)0);
                                    Object object52 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)zone$delegate);
                                    EpisodeOrder episodeOrder = browser.getOrder();
                                    Integer n19 = browser.getRange();
                                    String string3 = browser.getQuery();
                                    $this$cache$iv7 = $composer;
                                    invalid$iv14 = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)route)) | $composer.changed((Object)zone$delegate) | $composer.changedInstance((Object)browser);
                                    it$iv14 = $this$cache$iv7.rememberedValue();
                                    if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                                        String string4 = string3;
                                        Integer n20 = n19;
                                        object34 = episodeOrder;
                                        object35 = object52;
                                        Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(route, browser, (MutableState<DetailZone>)zone$delegate, null){
                                            private int label;
                                            private /* synthetic */ AnimeDetailKey $route;
                                            private /* synthetic */ EpisodeBrowserState $browser;
                                            private /* synthetic */ MutableState<DetailZone> $zone$delegate;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$route = var1_1;
                                                this.$browser = var2_2;
                                                this.$zone$delegate = var3_3;
                                                super(2, $completion);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                void var1_1;
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)var1_1);
                                                DetailFocusMemoryKt.getDefaultDetailFocusMemory().put(this.$route.getAnimeId(), new SavedDetail(AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$13(this.$zone$delegate), this.$browser.getOrder(), this.$browser.getRange(), this.$browser.getQuery()));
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
                                        object52 = object35;
                                        episodeOrder = object34;
                                        n19 = n20;
                                        string3 = string4;
                                        value$iv4 = function2;
                                        $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                                        object32 = value$iv4;
                                    } else {
                                        object32 = it$iv14;
                                    }
                                    $this$map$iv = (Function2)object32;
                                    EffectsKt.LaunchedEffect((Object)object52, (Object)((Object)episodeOrder), (Object)n19, (Object)string3, (Function2)$this$map$iv, (Composer)$composer, (int)0);
                                    Object object53 = layout;
                                    $this$cache$iv7 = $composer;
                                    invalid$iv14 = $composer.changed((Object)zone$delegate) | $composer.changedInstance(layout) | $composer.changed(bodyReady);
                                    it$iv14 = $this$cache$iv7.rememberedValue();
                                    if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                                        object35 = object53;
                                        object34 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((DetailLayout)layout, bodyReady, (MutableState<DetailZone>)zone$delegate, null){
                                            private int label;
                                            private /* synthetic */ DetailLayout $layout;
                                            private /* synthetic */ boolean $bodyReady;
                                            private /* synthetic */ MutableState<DetailZone> $zone$delegate;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$layout = var1_1;
                                                this.$bodyReady = var2_2;
                                                this.$zone$delegate = var3_3;
                                                super(2, $completion);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)$result);
                                                DetailZone clamped = DetailFocusMemoryKt.clamp(DetailNavigation.INSTANCE, AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$13(this.$zone$delegate), this.$layout);
                                                if (!Intrinsics.areEqual((Object)clamped, (Object)AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$13(this.$zone$delegate)) && this.$bodyReady) {
                                                    void var1_1;
                                                    AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$14(this.$zone$delegate, (DetailZone)var1_1);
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
                                        object53 = object35;
                                        value$iv4 = object34;
                                        $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                                        object31 = value$iv4;
                                    } else {
                                        object31 = it$iv14;
                                    }
                                    $this$map$iv = (Function2)object31;
                                    EffectsKt.LaunchedEffect((Object)object53, (Function2)$this$map$iv, (Composer)$composer, (int)DetailLayout.$stable);
                                    Object object54 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)zone$delegate) instanceof DetailZone.Hero;
                                    $this$cache$iv7 = $composer;
                                    invalid$iv14 = $composer.changed((Object)zone$delegate) | $composer.changed((Object)verticalScrollState);
                                    it$iv14 = $this$cache$iv7.rememberedValue();
                                    if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                                        object35 = object54;
                                        object34 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(verticalScrollState, (MutableState<DetailZone>)zone$delegate, null){
                                            private int label;
                                            private /* synthetic */ ScrollState $verticalScrollState;
                                            private /* synthetic */ MutableState<DetailZone> $zone$delegate;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$verticalScrollState = var1_1;
                                                this.$zone$delegate = var2_2;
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
                                                        if (!(AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$13(this.$zone$delegate) instanceof DetailZone.Hero)) return Unit.INSTANCE;
                                                        this.label = 1;
                                                        if (ScrollState.animateScrollTo$default((ScrollState)this.$verticalScrollState, (int)0, null, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                                        object54 = object35;
                                        value$iv4 = object34;
                                        $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                                        object30 = value$iv4;
                                    } else {
                                        object30 = it$iv14;
                                    }
                                    $this$map$iv = (Function2)object30;
                                    EffectsKt.LaunchedEffect((Object)object54, (Function2)$this$map$iv, (Composer)$composer, (int)0);
                                    $this$cache$iv7 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                    Composer destination$iv$iv2 = $composer;
                                    boolean invalid$iv15 = $composer.changed($this$cache$iv7);
                                    Object it$iv15 = $this$cache$iv6.rememberedValue();
                                    if (invalid$iv15 || it$iv15 == Composer.Companion.getEmpty()) {
                                        Iterator $this$mapTo$iv$iv;
                                        Iterable $this$map$iv2 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                        $this$map$iv = $this$map$iv2;
                                        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                        while ($this$mapTo$iv$iv.hasNext()) {
                                            Object item$iv$iv = $this$mapTo$iv$iv.next();
                                            it$iv15 = (Episode)item$iv$iv;
                                            it$iv13 = destination$iv$iv3;
                                            it$iv13.add(it.getNumber());
                                        }
                                        value$iv3 = (List)destination$iv$iv3;
                                        $this$cache$iv6.updateRememberedValue((Object)value$iv3);
                                        list4 = value$iv3;
                                    } else {
                                        list4 = it;
                                    }
                                    Object invalid$iv133 = list4;
                                    List allNumbers = invalid$iv133;
                                    invalid$iv133 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getEpisodeLanguages();
                                    Composer $this$map$iv2 = $composer;
                                    boolean invalid$iv162 = $composer.changed(invalid$iv133);
                                    Object it$iv16 = $this$cache$iv5.rememberedValue();
                                    if (invalid$iv162 || it$iv16 == Composer.Companion.getEmpty()) {
                                        void $this$filterTo$iv$iv;
                                        Iterable invalid$iv162 = (Iterable)AnimeLanguage.getEntries();
                                        value$iv3 = invalid$iv162;
                                        destination$iv$iv = new ArrayList();
                                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                            boolean bl2;
                                            AnimeLanguage language = (AnimeLanguage)((Object)element$iv$iv);
                                            Object $this$any$iv = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getEpisodeLanguages().values();
                                            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                                                $this$any$iv = $this$any$iv.iterator();
                                                while ($this$any$iv.hasNext()) {
                                                    $this$cache$iv6 = $this$any$iv.next();
                                                    if (!($this$cache$iv6 = (List)$this$cache$iv6).contains((Object)language)) continue;
                                                    bl2 = true;
                                                    break;
                                                }
                                            } else {
                                                bl2 = false;
                                            }
                                            if (!bl2) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        List value$iv16 = (List)destination$iv$iv;
                                        $this$cache$iv5.updateRememberedValue((Object)value$iv16);
                                        object29 = value$iv16;
                                    } else {
                                        object29 = it$iv16;
                                    }
                                    $this$cache$iv6 = (List)object29;
                                    List downloadLanguages = $this$cache$iv6;
                                    Object object55 = allNumbers;
                                    $this$cache$iv6 = $composer;
                                    invalid$iv = $composer.changedInstance((Object)selection) | $composer.changedInstance((Object)allNumbers);
                                    it$iv15 = $this$cache$iv6.rememberedValue();
                                    if (invalid$iv || it$iv15 == Composer.Companion.getEmpty()) {
                                        object35 = object55;
                                        object34 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(selection, (List<Integer>)allNumbers, null){
                                            private int label;
                                            private /* synthetic */ EpisodeSelection $selection;
                                            private /* synthetic */ List<Integer> $allNumbers;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$selection = var1_1;
                                                this.$allNumbers = var2_2;
                                                super(2, (Continuation)var3_3);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                void var1_1;
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)var1_1);
                                                this.$selection.prune((Collection<Integer>)this.$allNumbers);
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
                                        object55 = object35;
                                        Object value$iv17 = object34;
                                        $this$cache$iv6.updateRememberedValue(value$iv17);
                                        object28 = value$iv17;
                                    } else {
                                        object28 = it$iv15;
                                    }
                                    destination$iv$iv = (Function2)object28;
                                    EffectsKt.LaunchedEffect((Object)object55, (Function2)destination$iv$iv, (Composer)$composer, (int)0);
                                    Object object56 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getShowBulkDownload();
                                    $this$cache$iv6 = $composer;
                                    invalid$iv = $composer.changed((Object)episodesState$delegate) | $composer.changed((Object)downloadSource$delegate);
                                    it$iv15 = $this$cache$iv6.rememberedValue();
                                    if (invalid$iv || it$iv15 == Composer.Companion.getEmpty()) {
                                        object35 = object56;
                                        object34 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate, (MutableState<DownloadSource>)downloadSource$delegate, null){
                                            private int label;
                                            private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
                                            private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$episodesState$delegate = var1_1;
                                                this.$downloadSource$delegate = var2_2;
                                                super(2, (Continuation)var3_3);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                void var1_1;
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)var1_1);
                                                if (!AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getShowBulkDownload()) {
                                                    AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$11(this.$downloadSource$delegate, null);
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
                                        object56 = object35;
                                        Object value$iv18 = object34;
                                        $this$cache$iv6.updateRememberedValue(value$iv18);
                                        object27 = value$iv18;
                                    } else {
                                        object27 = it$iv15;
                                    }
                                    destination$iv$iv = (Function2)object27;
                                    EffectsKt.LaunchedEffect((Object)object56, (Function2)destination$iv$iv, (Composer)$composer, (int)0);
                                    Object object57 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getShowBulkDownload();
                                    DownloadSource downloadSource = AnimeDetailScreenKt.AnimeDetailScreen$lambda$10((MutableState<DownloadSource>)downloadSource$delegate);
                                    $this$cache$iv6 = $composer;
                                    invalid$iv = $composer.changed((Object)downloadSource$delegate) | $composer.changed((Object)episodesState$delegate) | $composer.changed((Object)state$delegate) | $composer.changedInstance((Object)episodesViewModel);
                                    it$iv15 = $this$cache$iv6.rememberedValue();
                                    if (invalid$iv || it$iv15 == Composer.Companion.getEmpty()) {
                                        object34 = downloadSource;
                                        object35 = object57;
                                        Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(episodesViewModel, (MutableState<DownloadSource>)downloadSource$delegate, (State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate, (State<AnimeDetailUiState>)state$delegate, null){
                                            private int label;
                                            private /* synthetic */ EpisodesViewModel $episodesViewModel;
                                            private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
                                            private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
                                            private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$episodesViewModel = var1_1;
                                                this.$downloadSource$delegate = var2_2;
                                                this.$episodesState$delegate = var3_3;
                                                this.$state$delegate = $state$delegate;
                                                super(2, $completion);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                ResultKt.throwOnFailure((Object)$result);
                                                DownloadSource source = AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$10(this.$downloadSource$delegate);
                                                AnimeLanguage language = AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getSelectedDownloadLanguage();
                                                if (AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getShowBulkDownload() && source != null && language != null && !AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$2(this.$episodesState$delegate).isCustomDownloadRange()) {
                                                    void var1_1;
                                                    void var2_2;
                                                    List<Integer> numbers = DownloadPlan.numbersFor(source, (AnimeLanguage)var2_2, AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$0(this.$state$delegate).getEpisodes(), AnimeDetailScreenKt.access$AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getEpisodeLanguages());
                                                    this.$episodesViewModel.updateCustomDownloadRange(DownloadRangeText.INSTANCE.from((Collection)var1_1));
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
                                        object57 = object35;
                                        downloadSource = object34;
                                        Function2 value$iv19 = function2;
                                        $this$cache$iv6.updateRememberedValue((Object)value$iv19);
                                        object26 = value$iv19;
                                    } else {
                                        object26 = it$iv15;
                                    }
                                    destination$iv$iv = (Function2)object26;
                                    EffectsKt.LaunchedEffect((Object)object57, (Object)downloadSource, (Function2)destination$iv$iv, (Composer)$composer, (int)0);
                                    $this$cache$iv6 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$10((MutableState<DownloadSource>)downloadSource$delegate);
                                    Composer value$iv19 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes();
                                    Map<Integer, List<AnimeLanguage>> language = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getEpisodeLanguages();
                                    it$iv16 = $composer;
                                    boolean invalid$iv1422 = $composer.changed($this$cache$iv6) | $composer.changed(value$iv19) | $composer.changed(language);
                                    List<DownloadChoice> it$iv22 = $this$cache$iv4.rememberedValue();
                                    if (invalid$iv1422 || it$iv22 == Composer.Companion.getEmpty()) {
                                        List<DownloadChoice> value$iv20 = DownloadPlan.choices(AnimeDetailScreenKt.AnimeDetailScreen$lambda$10((MutableState<DownloadSource>)downloadSource$delegate), AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getEpisodeLanguages());
                                        $this$cache$iv4.updateRememberedValue(value$iv20);
                                        list3 = value$iv20;
                                    } else {
                                        list3 = it$iv22;
                                    }
                                    it$iv15 = list3;
                                    downloadChoices = it$iv15;
                                    Object object58 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
                                    value$iv19 = $composer;
                                    boolean invalid$iv17 = $composer.changed((Object)episodesState$delegate) | $composer.changedInstance((Object)episodesViewModel) | $composer.changedInstance((Object)downloadLanguages) | $composer.changedInstance((Object)navigator) | $composer.changed((Object)zone$delegate) | $composer.changedInstance(layout) | $composer.changedInstance((Object)page) | $composer.changedInstance((Object)selection) | $composer.changedInstance((Object)browser) | $composer.changedInstance((Object)jump) | $composer.changedInstance((Object)allNumbers) | $composer.changed((Object)state$delegate) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changed((Object)downloadSource$delegate) | $composer.changedInstance((Object)resume) | $composer.changedInstance((Object)ordered);
                                    it$iv16 = $this$cache$iv72.rememberedValue();
                                    if (invalid$iv17 || it$iv16 == Composer.Companion.getEmpty()) {
                                        object35 = object58;
                                        object34 = (KFunction)new Function1<KeyEvent, Boolean>(episodesViewModel, (List<? extends AnimeLanguage>)downloadLanguages, (DetailLayout)layout, (List<Episode>)page, selection, browser, jump, navigator, (List<Integer>)allNumbers, resume, (List<Episode>)ordered, (State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate, (MutableState<DownloadSource>)downloadSource$delegate, (State<AnimeDetailUiState>)state$delegate, (MutableState<DetailZone>)zone$delegate, viewModel, (List<? extends List<Anime>>)sections, firstEpisode){
                                            private /* synthetic */ EpisodesViewModel $episodesViewModel;
                                            private /* synthetic */ List<AnimeLanguage> $downloadLanguages;
                                            private /* synthetic */ DetailLayout $layout;
                                            private /* synthetic */ List<Episode> $page;
                                            private /* synthetic */ EpisodeSelection $selection;
                                            private /* synthetic */ EpisodeBrowserState $browser;
                                            private /* synthetic */ JumpBuffer $jump;
                                            private /* synthetic */ AppNavigator $navigator;
                                            private /* synthetic */ List<Integer> $allNumbers;
                                            private /* synthetic */ EpisodeResumeAction $resume;
                                            private /* synthetic */ List<Episode> $ordered;
                                            private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
                                            private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
                                            private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
                                            private /* synthetic */ MutableState<DetailZone> $zone$delegate;
                                            private /* synthetic */ AnimeDetailViewModel $viewModel;
                                            private /* synthetic */ List<List<Anime>> $sections;
                                            private /* synthetic */ Episode $firstEpisode;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$episodesViewModel = var1_1;
                                                this.$downloadLanguages = var2_2;
                                                this.$layout = var3_3;
                                                this.$page = $page;
                                                this.$selection = $selection;
                                                this.$browser = $browser;
                                                this.$jump = $jump;
                                                this.$navigator = $navigator;
                                                this.$allNumbers = $allNumbers;
                                                this.$resume = $resume;
                                                this.$ordered = $ordered;
                                                this.$episodesState$delegate = $episodesState$delegate;
                                                this.$downloadSource$delegate = $downloadSource$delegate;
                                                this.$state$delegate = $state$delegate;
                                                this.$zone$delegate = $zone$delegate;
                                                this.$viewModel = $viewModel;
                                                this.$sections = $sections;
                                                this.$firstEpisode = $firstEpisode;
                                                super(1, Intrinsics.Kotlin.class, "handleKey", "AnimeDetailScreen$handleKey(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;Ljava/util/List;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/Object;)Z", 0);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            private Boolean invoke-ZmokQxo(Object p0) {
                                                void var1_1;
                                                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                                return AnimeDetailScreenKt.access$AnimeDetailScreen$handleKey(this.$episodesViewModel, this.$downloadLanguages, this.$layout, this.$page, this.$selection, this.$browser, this.$jump, this.$navigator, this.$allNumbers, this.$resume, this.$ordered, this.$episodesState$delegate, this.$downloadSource$delegate, this.$state$delegate, this.$zone$delegate, this.$viewModel, this.$sections, this.$firstEpisode, var1_1);
                                            }
                                        };
                                        object58 = object35;
                                        Object value$iv21 = object34;
                                        $this$cache$iv72.updateRememberedValue(value$iv21);
                                        object25 = value$iv21;
                                    } else {
                                        object25 = it$iv16;
                                    }
                                    KFunction invalid$iv1422 = (KFunction)object25;
                                    invalid$iv1422 = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent((Modifier)object58, (Function1)((Function1)invalid$iv1422)), null, false, $composer, 0, 3);
                                    Composer $composer$iv5 = $composer;
                                    Alignment $this$cache$iv72 = Alignment.Companion.getTopStart();
                                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv72, (boolean)false);
                                    void value$iv21 = modifier$iv2;
                                    allNumbers = measurePolicy$iv;
                                    Composer $composer$iv$iv = $composer$iv5;
                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                    CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
                                    jump = ComposeUiNode.Companion.getConstructor();
                                    $composer$iv$iv$iv = $composer$iv$iv;
                                    if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer$iv$iv$iv.startReusableNode();
                                    if ($composer$iv$iv$iv.getInserting()) {
                                        $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                                    } else {
                                        $composer$iv$iv$iv.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                    factory$iv$iv$iv = $composer$iv3 = $composer$iv$iv$iv;
                                    BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                                    anime3 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getAnime();
                                    if (!AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).isLoading()) break block128;
                                    $composer2.startReplaceGroup(957717462);
                                    UiStateContentKt.LoadingStateContent(null, null, (Composer)$composer2, 0, 3);
                                    $composer2.endReplaceGroup();
                                    break block129;
                                }
                                if (anime3 == null) break block130;
                                $composer2.startReplaceGroup(957963664);
                                layout = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)zone$delegate);
                                heroZone = layout instanceof DetailZone.Hero ? (DetailZone.Hero)layout : null;
                                layout = ScrollKt.verticalScroll$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (ScrollState)verticalScrollState, (boolean)false, null, (boolean)false, (int)14, null);
                                void $composer$iv6 = $composer2;
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv6, (int)0);
                                void $composer$iv$iv = $composer$iv6;
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                                Function0 function06 = ComposeUiNode.Companion.getConstructor();
                                $composer$iv$iv$iv2 = $composer$iv$iv;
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
                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                void var69_137 = $composer$iv2 = $composer$iv$iv$iv2;
                                $this$AnimeDetailScreen_u24lambda_u2453_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                anime2 = anime3;
                                object24 = resume;
                                if (object24 == null) break block131;
                                String string5 = ((EpisodeResumeAction)object24).getLabel();
                                object24 = string5;
                                if (string5 != null) break block132;
                            }
                            object24 = "Ver ahora";
                        }
                        Object object59 = object24;
                        DetailZone.Hero hero = heroZone;
                        int n21 = hero != null ? (n3 = hero.getControl()) : -1;
                        Anime anime4 = anime2;
                        Object object60 = object59;
                        void var75_151 = $composer4;
                        boolean invalid$iv = $composer4.changedInstance((Object)navigator);
                        Object it$iv = $this$cache$iv3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            object23 = object60;
                            anime = anime4;
                            function04 = () -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$0$0(navigator);
                            anime4 = anime;
                            object60 = object23;
                            value$iv2 = function04;
                            $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                            object22 = value$iv2;
                        } else {
                            object22 = it$iv;
                        }
                        Function0 function07 = function03 = (Function0)object22;
                        $this$cache$iv3 = $composer4;
                        invalid$iv = $composer4.changedInstance((Object)resume) | $composer4.changedInstance((Object)firstEpisode) | $composer4.changed((Object)state$delegate) | $composer4.changedInstance((Object)navigator);
                        it$iv = $this$cache$iv3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            function04 = function07;
                            object23 = object60;
                            anime = anime4;
                            kFunction7 = (KFunction)new Function0<Unit>(resume, firstEpisode, (State<AnimeDetailUiState>)state$delegate, navigator){
                                private /* synthetic */ EpisodeResumeAction $resume;
                                private /* synthetic */ Episode $firstEpisode;
                                private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
                                private /* synthetic */ AppNavigator $navigator;
                                {
                                    void var3_3;
                                    void var2_2;
                                    void var1_1;
                                    this.$resume = var1_1;
                                    this.$firstEpisode = var2_2;
                                    this.$state$delegate = var3_3;
                                    this.$navigator = $navigator;
                                    super(0, Intrinsics.Kotlin.class, "playPrimary", "AnimeDetailScreen$playPrimary(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;)V", 0);
                                }

                                private void invoke() {
                                    AnimeDetailScreenKt.access$AnimeDetailScreen$playPrimary(this.$resume, this.$firstEpisode, this.$state$delegate, this.$navigator);
                                }
                            };
                            anime4 = anime;
                            object60 = object23;
                            function07 = function04;
                            value$iv2 = kFunction7;
                            $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                            object21 = value$iv2;
                        } else {
                            object21 = it$iv;
                        }
                        function03 = (KFunction)object21;
                        Function0 function08 = function03;
                        $this$cache$iv3 = $composer4;
                        invalid$iv = $composer4.changedInstance((Object)navigator);
                        it$iv = $this$cache$iv3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            kFunction7 = function08;
                            function04 = function07;
                            object23 = object60;
                            anime = anime4;
                            Function1 function14 = arg_0 -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$2$0(navigator, arg_0);
                            anime4 = anime;
                            object60 = object23;
                            function07 = function04;
                            function08 = kFunction7;
                            value$iv2 = function14;
                            $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                            object20 = value$iv2;
                        } else {
                            object20 = it$iv;
                        }
                        function03 = (Function1)object20;
                        DetailHeroKt.DetailHero(anime4, (String)object60, (Function0<Unit>)function07, (Function0<Unit>)function08, (Function1<? super String, Unit>)function03, null, n21, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1986431546, (boolean)true, (arg_0, arg_1) -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$3(anime3, state$delegate, arg_0, arg_1), (Composer)$composer4, (int)54)), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-640677339, (boolean)true, (arg_0, arg_1) -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$4(heroZone, viewModel, state$delegate, arg_0, arg_1), (Composer)$composer4, (int)54)), (Composer)$composer4, 0x6C00000, 32);
                        anime2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                        float f = Dp.constructor-impl((float)48.0f);
                        float $this$dp$iv = Dp.constructor-impl((float)48.0f);
                        float $this$dp$iv2 = Dp.constructor-impl((float)8.0f);
                        anime2 = PaddingKt.padding-qDBjuR0$default((Modifier)anime2, (float)f, (float)$this$dp$iv2, (float)$this$dp$iv, (float)0.0f, (int)8, null);
                        void $composer$iv7 = $composer4;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv7, (int)0);
                        it$iv = modifier$iv;
                        MeasurePolicy measurePolicy = measurePolicy$iv;
                        void $composer$iv$iv = $composer$iv7;
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                        CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
                        Function0 function09 = ComposeUiNode.Companion.getConstructor();
                        void $composer$iv$iv$iv3 = $composer$iv$iv;
                        if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv$iv$iv3.startReusableNode();
                        if ($composer$iv$iv$iv3.getInserting()) {
                            void factory$iv$iv$iv;
                            $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                        } else {
                            $composer$iv$iv$iv3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                        void var94_170 = $composer$iv = $composer$iv$iv$iv3;
                        ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        AnimeDetailSectionsKt.Synopsis(anime3.getOverview(), (Composer)$composer3, 0);
                        SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (Composer)$composer3, (int)6);
                        boolean bl3 = bodyReady;
                        EpisodeSectionData episodeSectionData2 = new EpisodeSectionData(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodes(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getEpisodeLanguages(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getViewedEpisodeIds(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getLastProgress(), (object19 = resume) != null && (object19 = ((EpisodeResumeAction)object19).getEpisode()) != null ? Integer.valueOf(((Episode)object19).getId()) : null, anime3.getStatus() == AnimeStatus.AIRING, AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).isPremium(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$4((State<AnimeDownloadStatus>)downloadStatus$delegate));
                        EpisodeBrowserState episodeBrowserState2 = browser;
                        List list11 = ordered;
                        List list12 = page;
                        EpisodeSelection episodeSelection2 = selection;
                        DetailZone detailZone = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)zone$delegate);
                        DetailZone.Toolbar toolbar = detailZone instanceof DetailZone.Toolbar ? (DetailZone.Toolbar)detailZone : null;
                        Integer n22 = toolbar != null ? Integer.valueOf(toolbar.getControl()) : null;
                        detailZone = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)zone$delegate);
                        DetailZone.Episodes episodes = detailZone instanceof DetailZone.Episodes ? (DetailZone.Episodes)detailZone : null;
                        Integer n23 = episodes != null ? Integer.valueOf(episodes.getIndex()) : null;
                        detailZone = $composer3;
                        boolean invalid$iv18 = $composer3.changed((Object)state$delegate) | $composer3.changedInstance((Object)navigator);
                        Object it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            function13 = arg_0 -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$5$0$0(state$delegate, navigator, arg_0);
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            value$iv = function13;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object18 = value$iv;
                        } else {
                            object18 = it$iv17;
                        }
                        Function1 function15 = function12 = (Function1)object18;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            kFunction6 = (KFunction)new Function1<Integer, Unit>(viewModel){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(int p0) {
                                    void var1_1;
                                    ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).toggleViewed((int)var1_1);
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            value$iv = kFunction6;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object17 = value$iv;
                        } else {
                            object17 = it$iv17;
                        }
                        function12 = (KFunction)object17;
                        Function1 function16 = function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changed((Object)zone$delegate);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            function1 = arg_0 -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$5$2$0(zone$delegate, arg_0);
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            value$iv = function1;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object16 = value$iv;
                        } else {
                            object16 = it$iv17;
                        }
                        Function1 function17 = function12 = (Function1)object16;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changed((Object)downloadSource$delegate) | $composer3.changedInstance((Object)episodesViewModel);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            function02 = () -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$5$3$0(episodesViewModel, downloadSource$delegate);
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            value$iv = function02;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object15 = value$iv;
                        } else {
                            object15 = it$iv17;
                        }
                        function12 = (Function0)object15;
                        Function0 function010 = function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changedInstance((Object)selection);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            function02 = function010;
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            kFunction5 = (KFunction)new Function1<Integer, Unit>(selection){
                                {
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private void invoke(int p0) {
                                    void var1_1;
                                    ((EpisodeSelection)((CallableReference)this).receiver).toggle((int)var1_1);
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            function010 = function02;
                            value$iv = kFunction5;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object14 = value$iv;
                        } else {
                            object14 = it$iv17;
                        }
                        function12 = (KFunction)object14;
                        Function1 function18 = function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer.changed((Object)state$delegate) | $composer.changedInstance((Object)selection) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            kFunction5 = function18;
                            function02 = function010;
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            kFunction4 = (KFunction)new Function0<Unit>((State<AnimeDetailUiState>)state$delegate, selection, viewModel){
                                private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
                                private /* synthetic */ EpisodeSelection $selection;
                                private /* synthetic */ AnimeDetailViewModel $viewModel;
                                {
                                    void var3_3;
                                    void var2_2;
                                    void var1_1;
                                    this.$state$delegate = var1_1;
                                    this.$selection = var2_2;
                                    this.$viewModel = var3_3;
                                    super(0, Intrinsics.Kotlin.class, "markSelectedViewed", "AnimeDetailScreen$markSelectedViewed(Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;)V", 0);
                                }

                                private void invoke() {
                                    AnimeDetailScreenKt.access$AnimeDetailScreen$markSelectedViewed(this.$state$delegate, this.$selection, this.$viewModel);
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            function010 = function02;
                            function18 = kFunction5;
                            value$iv = kFunction4;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object13 = value$iv;
                        } else {
                            object13 = it$iv17;
                        }
                        function12 = (KFunction)object13;
                        Function0 function011 = (Function0)function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changedInstance((Object)selection) | $composer3.changed((Object)downloadSource$delegate) | $composer3.changedInstance((Object)episodesViewModel);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            kFunction4 = function011;
                            kFunction5 = function18;
                            function02 = function010;
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            function0 = (KFunction)new Function0<Unit>(selection, episodesViewModel, (MutableState<DownloadSource>)downloadSource$delegate){
                                private /* synthetic */ EpisodeSelection $selection;
                                private /* synthetic */ EpisodesViewModel $episodesViewModel;
                                private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
                                {
                                    void var3_3;
                                    void var2_2;
                                    void var1_1;
                                    this.$selection = var1_1;
                                    this.$episodesViewModel = var2_2;
                                    this.$downloadSource$delegate = var3_3;
                                    super(0, Intrinsics.Kotlin.class, "downloadSelectionOrAll", "AnimeDetailScreen$downloadSelectionOrAll(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Landroidx/compose/runtime/MutableState;)V", 0);
                                }

                                private void invoke() {
                                    AnimeDetailScreenKt.access$AnimeDetailScreen$downloadSelectionOrAll(this.$selection, this.$episodesViewModel, this.$downloadSource$delegate);
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            function010 = function02;
                            function18 = kFunction5;
                            function011 = kFunction4;
                            value$iv = function0;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object12 = value$iv;
                        } else {
                            object12 = it$iv17;
                        }
                        function12 = (KFunction)object12;
                        Function0 function012 = (Function0)function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changedInstance((Object)selection);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            function0 = function012;
                            kFunction4 = function011;
                            kFunction5 = function18;
                            function02 = function010;
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            kFunction3 = (KFunction)new Function0<Unit>(selection){
                                {
                                    void var1_1;
                                }

                                private void invoke() {
                                    ((EpisodeSelection)((CallableReference)this).receiver).clear();
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            function010 = function02;
                            function18 = kFunction5;
                            function011 = kFunction4;
                            function012 = function0;
                            value$iv = kFunction3;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object11 = value$iv;
                        } else {
                            object11 = it$iv17;
                        }
                        function12 = (KFunction)object11;
                        Function0 function013 = (Function0)function12;
                        $this$cache$iv2 = $composer3;
                        invalid$iv18 = $composer3.changedInstance((Object)episodesViewModel) | $composer3.changedInstance((Object)navigator);
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv18 || it$iv17 == Composer.Companion.getEmpty()) {
                            kFunction3 = function013;
                            function0 = function012;
                            kFunction4 = function011;
                            kFunction5 = function18;
                            function02 = function010;
                            function1 = function17;
                            kFunction6 = function16;
                            function13 = function15;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            KFunction kFunction8 = (KFunction)new Function0<Unit>(episodesViewModel, navigator){
                                private /* synthetic */ EpisodesViewModel $episodesViewModel;
                                private /* synthetic */ AppNavigator $navigator;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.$episodesViewModel = var1_1;
                                    this.$navigator = var2_2;
                                    super(0, Intrinsics.Kotlin.class, "openDownloads", "AnimeDetailScreen$openDownloads(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;)V", 0);
                                }

                                private void invoke() {
                                    AnimeDetailScreenKt.access$AnimeDetailScreen$openDownloads(this.$episodesViewModel, this.$navigator);
                                }
                            };
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            function15 = function13;
                            function16 = kFunction6;
                            function17 = function1;
                            function010 = function02;
                            function18 = kFunction5;
                            function011 = kFunction4;
                            function012 = function0;
                            function013 = kFunction3;
                            value$iv = kFunction8;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object10 = value$iv;
                        } else {
                            object10 = it$iv17;
                        }
                        function12 = (KFunction)object10;
                        Function0 function014 = (Function0)function12;
                        Function0 function015 = function013;
                        Function0 function016 = function012;
                        Function0 function017 = function011;
                        Function1 function19 = function18;
                        Function0 function018 = function010;
                        Function1 function110 = function17;
                        Function1 function111 = function16;
                        Function1 function112 = function15;
                        EpisodeSectionActions episodeSectionActions = new EpisodeSectionActions((Function1<? super Episode, Unit>)function112, (Function1<? super Integer, Unit>)function111, (Function1<? super Integer, Unit>)function110, (Function0<Unit>)function018, (Function1<? super Integer, Unit>)function19, (Function0<Unit>)function017, (Function0<Unit>)function016, (Function0<Unit>)function015, (Function0<Unit>)function014);
                        $this$cache$iv2 = $composer3;
                        it$iv17 = $this$cache$iv2.rememberedValue();
                        if (it$iv17 == Composer.Companion.getEmpty()) {
                            EpisodeSectionActions episodeSectionActions2 = episodeSectionActions;
                            n2 = n23;
                            n = n22;
                            episodeSelection = episodeSelection2;
                            list2 = list12;
                            list = list11;
                            episodeBrowserState = episodeBrowserState2;
                            episodeSectionData = episodeSectionData2;
                            bl = bl3;
                            Function1 function113 = arg_0 -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$5$9$0(episodeColumns$delegate, arg_0);
                            bl3 = bl;
                            episodeSectionData2 = episodeSectionData;
                            episodeBrowserState2 = episodeBrowserState;
                            list11 = list;
                            list12 = list2;
                            episodeSelection2 = episodeSelection;
                            n22 = n;
                            n23 = n2;
                            episodeSectionActions = episodeSectionActions2;
                            value$iv = function113;
                            $this$cache$iv2.updateRememberedValue((Object)value$iv);
                            object9 = value$iv;
                        } else {
                            object9 = it$iv17;
                        }
                        function12 = (Function1)object9;
                        AnimeDetailSectionsKt.EpisodesBlock(bl3, episodeSectionData2, episodeBrowserState2, list11, list12, episodeSelection2, n22, n23, episodeSectionActions, (Function1<? super Integer, Unit>)function12, (Composer)$composer3, 0x30000000 | EpisodeSectionData.$stable << 3 | EpisodeSelection.$stable << 15);
                        $composer$iv$iv$iv3.endNode();
                        AnimatedVisibilityKt.AnimatedVisibility((ColumnScope)$this$AnimeDetailScreen_u24lambda_u2453_u240, (boolean)bodyReady, null, (EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)280, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-2028281651, (boolean)true, (arg_0, arg_1, arg_2) -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$53$0$6(franchise, anime3, zone$delegate, navigator, state$delegate, arg_0, arg_1, arg_2), (Composer)$composer4, (int)54)), (Composer)$composer4, (int)1575942, (int)26);
                        SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f)), (Composer)$composer4, (int)6);
                        $composer$iv$iv$iv2.endNode();
                        $composer2.endReplaceGroup();
                        break block129;
                    }
                    $composer2.startReplaceGroup(963486531);
                    $composer2.endReplaceGroup();
                }
                String string6 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state$delegate).getToastMessage();
                modifier$iv$iv = $composer2;
                boolean invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    object8 = string6;
                    object7 = (KFunction)new Function0<Unit>(viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).clearToastMessage();
                        }
                    };
                    string6 = object8;
                    KFunction value$iv = object7;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object6 = value$iv;
                } else {
                    object6 = it$iv;
                }
                KFunction kFunction9 = (KFunction)object6;
                DesktopToastKt.DesktopToast(string6, (Function0<Unit>)((Function0)kFunction9), null, 0L, null, null, (Composer)$composer2, 0, 60);
                Object object61 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate);
                List list = downloadChoices;
                $this$cache$iv = $composer2;
                invalid$iv = $composer2.changed((Object)downloadSource$delegate) | $composer2.changedInstance((Object)episodesViewModel) | $composer2.changed((Object)state$delegate) | $composer2.changed((Object)episodesState$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    object7 = list;
                    object8 = object61;
                    kFunction2 = (KFunction)new Function1<AnimeLanguage, Unit>(episodesViewModel, (MutableState<DownloadSource>)downloadSource$delegate, (State<AnimeDetailUiState>)state$delegate, (State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate){
                        private /* synthetic */ EpisodesViewModel $episodesViewModel;
                        private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
                        private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
                        private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$episodesViewModel = var1_1;
                            this.$downloadSource$delegate = var2_2;
                            this.$state$delegate = var3_3;
                            this.$episodesState$delegate = $episodesState$delegate;
                            super(1, Intrinsics.Kotlin.class, "chooseDownloadLanguage", "AnimeDetailScreen$chooseDownloadLanguage(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;)V", 0);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private void invoke(AnimeLanguage p0) {
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)((Object)p0), (String)"p0");
                            AnimeDetailScreenKt.access$AnimeDetailScreen$chooseDownloadLanguage(this.$episodesViewModel, this.$downloadSource$delegate, this.$state$delegate, this.$episodesState$delegate, (AnimeLanguage)var1_1);
                        }
                    };
                    object61 = object8;
                    list = object7;
                    KFunction value$iv = kFunction2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object5 = value$iv;
                } else {
                    object5 = it$iv;
                }
                kFunction9 = (KFunction)object5;
                Function1 function1 = (Function1)kFunction9;
                $this$cache$iv = $composer2;
                invalid$iv = $composer2.changedInstance((Object)episodesViewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    kFunction2 = function1;
                    object7 = list;
                    object8 = object61;
                    kFunction = (KFunction)new Function0<Unit>(episodesViewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((EpisodesViewModel)((Object)((CallableReference)this).receiver)).queueSelectedRange();
                        }
                    };
                    object61 = object8;
                    list = object7;
                    function1 = kFunction2;
                    KFunction value$iv = kFunction;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv;
                }
                kFunction9 = (KFunction)object4;
                Function0 function0 = (Function0)kFunction9;
                $this$cache$iv = $composer2;
                invalid$iv = $composer2.changedInstance((Object)episodesViewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    kFunction = function0;
                    kFunction2 = function1;
                    object7 = list;
                    object8 = object61;
                    KFunction kFunction10 = (KFunction)new Function0<Unit>(episodesViewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((EpisodesViewModel)((Object)((CallableReference)this).receiver)).closeBulkDownload();
                        }
                    };
                    object61 = object8;
                    list = object7;
                    function1 = kFunction2;
                    function0 = kFunction;
                    KFunction value$iv = kFunction10;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                kFunction9 = (KFunction)object3;
                DesktopDownloadModalKt.DesktopDownloadModal((EpisodesViewModel.EpisodesUiState)object61, list, (Function1<? super AnimeLanguage, Unit>)function1, (Function0<Unit>)function0, (Function0<Unit>)((Function0)kFunction9), (Composer)$composer2, EpisodesViewModel.EpisodesUiState.$stable);
                Object object62 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)episodesState$delegate).getDownloadMessage();
                $this$cache$iv = $composer2;
                invalid$iv = $composer2.changedInstance((Object)episodesViewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    object8 = object62;
                    object7 = (KFunction)new Function0<Unit>(episodesViewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((EpisodesViewModel)((Object)((CallableReference)this).receiver)).dismissDownloadMessage();
                        }
                    };
                    object62 = object8;
                    Object value$iv = object7;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                kFunction9 = (KFunction)object2;
                Function0 function019 = (Function0)kFunction9;
                Object v106 = null;
                long l = 5200L;
                String string7 = "Ver descargas";
                $this$cache$iv = $composer2;
                invalid$iv = $composer2.changedInstance((Object)episodesViewModel) | $composer2.changedInstance((Object)navigator);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    String string8 = string7;
                    object7 = function019;
                    object8 = object62;
                    KFunction kFunction11 = (KFunction)new Function0<Unit>(episodesViewModel, navigator){
                        private /* synthetic */ EpisodesViewModel $episodesViewModel;
                        private /* synthetic */ AppNavigator $navigator;
                        {
                            void var2_2;
                            void var1_1;
                            this.$episodesViewModel = var1_1;
                            this.$navigator = var2_2;
                            super(0, Intrinsics.Kotlin.class, "openDownloads", "AnimeDetailScreen$openDownloads(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;)V", 0);
                        }

                        private void invoke() {
                            AnimeDetailScreenKt.access$AnimeDetailScreen$openDownloads(this.$episodesViewModel, this.$navigator);
                        }
                    };
                    object62 = object8;
                    function019 = object7;
                    v106 = null;
                    l = 5200L;
                    string7 = string8;
                    KFunction value$iv = kFunction11;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                kFunction9 = (KFunction)object;
                DesktopToastKt.DesktopToast((String)object62, (Function0<Unit>)function019, v106, l, string7, (Function0<Unit>)((Function0)kFunction9), (Composer)$composer2, 27648, 4);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block133;
            }
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = var2_2.endRestartGroup()) != null) {
            void var3_3;
            void var1_1;
            AnimeDetailViewModel animeDetailViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailScreenKt.AnimeDetailScreen$lambda$54(animeDetailViewModel, (AnimeDetailKey)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final AnimeDetailUiState AnimeDetailScreen$lambda$0(State<AnimeDetailUiState> $state$delegate) {
        State<AnimeDetailUiState> state2 = $state$delegate;
        return (AnimeDetailUiState)state2.getValue();
    }

    private static final EpisodesViewModel.EpisodesUiState AnimeDetailScreen$lambda$2(State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate) {
        State<EpisodesViewModel.EpisodesUiState> state2 = $episodesState$delegate;
        return (EpisodesViewModel.EpisodesUiState)state2.getValue();
    }

    private static final AnimeDownloadStatus AnimeDetailScreen$lambda$4(State<AnimeDownloadStatus> $downloadStatus$delegate) {
        State<AnimeDownloadStatus> state2 = $downloadStatus$delegate;
        return (AnimeDownloadStatus)state2.getValue();
    }

    private static final DownloadSource AnimeDetailScreen$lambda$10(MutableState<DownloadSource> $downloadSource$delegate) {
        State state2 = (State)$downloadSource$delegate;
        return (DownloadSource)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$lambda$11(MutableState<DownloadSource> $downloadSource$delegate, DownloadSource downloadSource) {
        void var1_1;
        MutableState<DownloadSource> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final DetailZone AnimeDetailScreen$lambda$13(MutableState<DetailZone> $zone$delegate) {
        State state2 = (State)$zone$delegate;
        return (DetailZone)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$lambda$14(MutableState<DetailZone> $zone$delegate, DetailZone detailZone) {
        void var1_1;
        MutableState<DetailZone> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int AnimeDetailScreen$lambda$16(MutableIntState $episodeColumns$delegate) {
        MutableIntState mutableIntState = (IntState)$episodeColumns$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$lambda$17(MutableIntState $episodeColumns$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$openDownloads(EpisodesViewModel episodesViewModel, AppNavigator navigator) {
        void var1_1;
        episodesViewModel.dismissDownloadMessage();
        var1_1.navigateTo(DownloadsKey.INSTANCE);
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$openEpisode(State<AnimeDetailUiState> state$delegate, AppNavigator navigator, int number) {
        Anime anime = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(state$delegate).getAnime();
        if (anime != null) {
            void var2_2;
            Anime anime2;
            void var1_1;
            Anime it = anime;
            var1_1.navigateTo(new LanguageSelectionKey(anime2.getId(), (int)var2_2));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$startDownload(EpisodesViewModel episodesViewModel, MutableState<DownloadSource> downloadSource$delegate, DownloadSource source) {
        EpisodesViewModel episodesViewModel2;
        void var2_2;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$11(downloadSource$delegate, (DownloadSource)var2_2);
        episodesViewModel2.openBulkDownload();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$downloadSelectionOrAll(EpisodeSelection selection, EpisodesViewModel episodesViewModel, MutableState<DownloadSource> downloadSource$delegate) {
        EpisodeSelection episodeSelection;
        void var2_2;
        void var1_1;
        if (selection.isEmpty()) {
            AnimeDetailScreenKt.AnimeDetailScreen$startDownload(episodesViewModel, downloadSource$delegate, DownloadSource.All.INSTANCE);
            return;
        }
        AnimeDetailScreenKt.AnimeDetailScreen$startDownload((EpisodesViewModel)var1_1, (MutableState<DownloadSource>)var2_2, new DownloadSource.Selected(episodeSelection.getNumbers()));
    }

    /*
     * Unable to fully structure code
     */
    private static final void AnimeDetailScreen$markSelectedViewed(State<AnimeDetailUiState> state$delegate, EpisodeSelection selection, AnimeDetailViewModel $viewModel) {
        var3_3 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(state$delegate).getEpisodes();
        destination$iv$iv = new ArrayList<E>();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            element$iv$iv = $this$filterTo$iv$iv.next();
            it = (Episode)element$iv$iv;
            if (!selection.contains(it.getNumber())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        targets = (List)destination$iv$iv;
        if (!(((Collection)targets).isEmpty() == false)) ** GOTO lbl-1000
        $this$all$iv = targets;
        if (!((Collection)$this$all$iv).isEmpty()) {
            $this$all$iv = $this$all$iv.iterator();
            while ($this$all$iv.hasNext()) {
                var5_9 = $this$all$iv.next();
                it = (Episode)var5_9;
                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(state$delegate).getViewedEpisodeIds().contains(it.getId())) continue;
                v0 = false;
                break;
            }
        } else {
            v0 = true;
        }
        if (v0) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        allViewed = v1;
        $this$all$iv = targets;
        destination$iv$iv = new ArrayList<E>();
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (Episode)element$iv$iv;
            if (!(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(state$delegate).getViewedEpisodeIds().contains(var1_1.getId()) == allViewed)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        var4_6 = (List)destination$iv$iv;
        var4_6 = var4_6.iterator();
        while (var4_6.hasNext()) {
            var5_9 = var4_6.next();
            it = (Episode)var5_9;
            $viewModel.toggleViewed(var3_5.getId());
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$chooseDownloadLanguage(EpisodesViewModel episodesViewModel, MutableState<DownloadSource> downloadSource$delegate, State<AnimeDetailUiState> state$delegate, State<EpisodesViewModel.EpisodesUiState> episodesState$delegate, AnimeLanguage language) {
        void var1_1;
        EpisodesViewModel episodesViewModel2;
        void var3_3;
        void var2_2;
        DownloadSource downloadSource = AnimeDetailScreenKt.AnimeDetailScreen$lambda$10(downloadSource$delegate);
        if (downloadSource == null) {
            return;
        }
        DownloadSource source = downloadSource;
        episodesViewModel.selectDownloadLanguage(language);
        List<Integer> numbers = DownloadPlan.numbersFor(source, language, AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)var2_2).getEpisodes(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)var3_3).getEpisodeLanguages());
        episodesViewModel2.updateCustomDownloadRange(DownloadRangeText.INSTANCE.from((Collection)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$playPrimary(EpisodeResumeAction resume, Episode firstEpisode, State<AnimeDetailUiState> state$delegate, AppNavigator navigator) {
        Object object = resume;
        if (object == null || (object = ((EpisodeResumeAction)object).getEpisode()) == null) {
            void var1_1;
            object = var1_1;
        }
        if (object != null) {
            Object object2;
            void var3_3;
            void var2_2;
            Object it = object;
            AnimeDetailScreenKt.AnimeDetailScreen$openEpisode((State<AnimeDetailUiState>)var2_2, (AppNavigator)var3_3, ((Episode)object2).getNumber());
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeDetailScreen$activate(AppNavigator navigator, AnimeDetailViewModel $viewModel, EpisodeBrowserState browser, List<Episode> page, List<? extends List<Anime>> sections, EpisodeResumeAction resume, Episode firstEpisode, State<AnimeDetailUiState> state$delegate, State<EpisodesViewModel.EpisodesUiState> episodesState$delegate, EpisodeSelection selection, EpisodesViewModel episodesViewModel, MutableState<DownloadSource> downloadSource$delegate, DetailZone current) {
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class}, (Object)current, 0)) {
            case 0: {
                switch (((DetailZone.Hero)current).getControl()) {
                    case 0: {
                        navigator.navigateBack();
                        return;
                    }
                    case 1: {
                        AnimeDetailScreenKt.AnimeDetailScreen$playPrimary(resume, firstEpisode, state$delegate, navigator);
                        return;
                    }
                    case 2: {
                        $viewModel.toggleFavorite();
                        return;
                    }
                    case 3: {
                        $viewModel.toggleWatching();
                        return;
                    }
                    case 4: {
                        $viewModel.toggleView();
                        return;
                    }
                    case 5: {
                        $viewModel.toggleWatchLater();
                    }
                }
                return;
            }
            case 1: {
                switch (((DetailZone.Toolbar)current).getControl()) {
                    case 0: {
                        void var2_2;
                        var2_2.toggleOrder();
                        return;
                    }
                    case 1: {
                        if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium()) {
                            AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, downloadSource$delegate);
                            return;
                        }
                        AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                        return;
                    }
                }
                AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                return;
            }
            case 2: {
                Object it;
                void var3_3;
                Episode episode = (Episode)CollectionsKt.getOrNull((List)var3_3, (int)((DetailZone.Episodes)current).getIndex());
                if (episode != null) {
                    it = episode;
                    AnimeDetailScreenKt.AnimeDetailScreen$openEpisode(state$delegate, navigator, ((Episode)it).getNumber());
                    return;
                }
                return;
            }
            case 3: {
                Object it;
                Object object = (List)CollectionsKt.getOrNull(sections, (int)((DetailZone.Section)current).getRow());
                if (object != null && (object = (Anime)CollectionsKt.getOrNull((List)object, (int)((DetailZone.Section)current).getIndex())) != null) {
                    void var1_1;
                    AppNavigator appNavigator;
                    it = object;
                    AppNavigator.pushDetail$default$2fb4af10(appNavigator, var1_1.getId(), 0, 2);
                    return;
                }
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean AnimeDetailScreen$handleKey(EpisodesViewModel episodesViewModel, List<? extends AnimeLanguage> downloadLanguages, DetailLayout layout, List<Episode> page, EpisodeSelection selection, EpisodeBrowserState browser, JumpBuffer jump, AppNavigator navigator, List<Integer> allNumbers, EpisodeResumeAction resume, List<Episode> ordered, State<EpisodesViewModel.EpisodesUiState> episodesState$delegate, MutableState<DownloadSource> downloadSource$delegate, State<AnimeDetailUiState> state$delegate, MutableState<DetailZone> zone$delegate, AnimeDetailViewModel $viewModel, List<? extends List<Anime>> sections, Episode firstEpisode, Object event) {
        block74: {
            long l;
            Episode it;
            DetailZone current;
            block73: {
                EpisodeBrowserState episodeBrowserState;
                DetailZone.Episodes destination$iv$iv;
                DetailMove move2;
                Object p0;
                if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                    return false;
                }
                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(episodesState$delegate).getShowBulkDownload()) {
                    int step;
                    int currentIndex;
                    AnimeLanguage animeLanguage;
                    long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getEscape-EK5gGoQ())) {
                        episodesViewModel.closeBulkDownload();
                    } else if (Key.equals-impl0((long)l2, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l2, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                        episodesViewModel.queueSelectedRange();
                    } else if ((Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionRight-EK5gGoQ())) && (animeLanguage = (AnimeLanguage)((Object)CollectionsKt.getOrNull(downloadLanguages, (int)Math.floorMod((currentIndex = RangesKt.coerceAtLeast((int)CollectionsKt.indexOf(downloadLanguages, (Object)((Object)AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(episodesState$delegate).getSelectedDownloadLanguage())), (int)0)) + (step = Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getDirectionLeft-EK5gGoQ()) ? -1 : 1), RangesKt.coerceAtLeast((int)downloadLanguages.size(), (int)1))))) != null) {
                        p0 = animeLanguage;
                        AnimeDetailScreenKt.AnimeDetailScreen$chooseDownloadLanguage(episodesViewModel, downloadSource$delegate, state$delegate, episodesState$delegate, (AnimeLanguage)((Object)p0));
                    }
                    return true;
                }
                String toast = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(episodesState$delegate).getDownloadMessage();
                if (toast != null && (Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getNumPadEnter-EK5gGoQ())) && DesktopToastParser.INSTANCE.parse(toast).getKind() == ToastKind.Download) {
                    AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(episodesViewModel, (AppNavigator)navigator);
                    return true;
                }
                current = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13(zone$delegate);
                long step = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                if ((Key.equals-impl0((long)step, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) ? DetailMove.Left : (Key.equals-impl0((long)step, (long)Key.Companion.getDirectionRight-EK5gGoQ()) ? DetailMove.Right : (Key.equals-impl0((long)step, (long)Key.Companion.getDirectionUp-EK5gGoQ()) ? DetailMove.Up : (move2 = Key.equals-impl0((long)step, (long)Key.Companion.getDirectionDown-EK5gGoQ()) ? DetailMove.Down : null)))) != null) {
                    DetailZone next;
                    DetailZone detailZone = current;
                    DetailZone detailZone2 = next = detailZone == null ? (DetailZone)new DetailZone.Hero(1) : DetailNavigation.INSTANCE.next(detailZone, move2, layout);
                    if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)event) && current instanceof DetailZone.Episodes && next instanceof DetailZone.Episodes) {
                        Iterator $this$mapTo$iv$iv;
                        void $this$map$iv;
                        Episode episode = (Episode)CollectionsKt.getOrNull(page, (int)((DetailZone.Episodes)current).getIndex());
                        if (episode != null) {
                            it = episode;
                            ((EpisodeSelection)selection).ensureAnchor(it.getNumber());
                        }
                        Iterable iterable = page;
                        page = selection;
                        it = $this$map$iv;
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                        while ($this$mapTo$iv$iv.hasNext()) {
                            Object item$iv$iv = $this$mapTo$iv$iv.next();
                            item$iv$iv = (Episode)item$iv$iv;
                            selection = destination$iv$iv;
                            selection.add(((Episode)((Object)episodeBrowserState)).getNumber());
                        }
                        ((EpisodeSelection)((Object)page)).extendTo((List)((Object)destination$iv$iv), ((DetailZone.Episodes)next).getIndex());
                    }
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, next);
                    return true;
                }
                l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                if (!Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) break block73;
                DetailZone detailZone = current;
                if (detailZone == null) {
                    detailZone = new DetailZone.Hero(1);
                }
                p0 = detailZone;
                State<AnimeDetailUiState> state2 = navigator;
                EpisodeBrowserState episodeBrowserState2 = browser;
                EpisodeResumeAction episodeResumeAction = resume;
                State<EpisodesViewModel.EpisodesUiState> state3 = episodesState$delegate;
                MutableState<DownloadSource> mutableState = downloadSource$delegate;
                downloadSource$delegate = p0;
                episodesState$delegate = mutableState;
                ordered = destination$iv$iv;
                resume = selection;
                allNumbers = state3;
                navigator = state$delegate;
                jump = firstEpisode;
                browser = episodeResumeAction;
                selection = sections;
                episodeBrowserState = episodeBrowserState2;
                p0 = $viewModel;
                destination$iv$iv = state2;
                switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class}, downloadSource$delegate, 0)) {
                    case 0: {
                        switch (((DetailZone.Hero)downloadSource$delegate).getControl()) {
                            case 0: {
                                ((AppNavigator)((Object)destination$iv$iv)).navigateBack();
                                break;
                            }
                            case 1: {
                                AnimeDetailScreenKt.AnimeDetailScreen$playPrimary((EpisodeResumeAction)browser, (Episode)jump, navigator, (AppNavigator)((Object)destination$iv$iv));
                                break;
                            }
                            case 2: {
                                ((AnimeDetailViewModel)((Object)p0)).toggleFavorite();
                                break;
                            }
                            case 3: {
                                ((AnimeDetailViewModel)((Object)p0)).toggleWatching();
                                break;
                            }
                            case 4: {
                                ((AnimeDetailViewModel)((Object)p0)).toggleView();
                                break;
                            }
                            case 5: {
                                ((AnimeDetailViewModel)((Object)p0)).toggleWatchLater();
                            }
                        }
                        break block74;
                    }
                    case 1: {
                        switch (((DetailZone.Toolbar)downloadSource$delegate).getControl()) {
                            case 0: {
                                episodeBrowserState.toggleOrder();
                                break;
                            }
                            case 1: {
                                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(allNumbers).isPremium()) {
                                    AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll((EpisodeSelection)resume, ordered, episodesState$delegate);
                                    break;
                                }
                                AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(ordered, (AppNavigator)((Object)destination$iv$iv));
                                break;
                            }
                            default: {
                                AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(ordered, (AppNavigator)((Object)destination$iv$iv));
                                break;
                            }
                        }
                        break block74;
                    }
                    case 2: {
                        Episode episode = (Episode)CollectionsKt.getOrNull(page, (int)((DetailZone.Episodes)downloadSource$delegate).getIndex());
                        if (episode != null) {
                            p0 = episode;
                            AnimeDetailScreenKt.AnimeDetailScreen$openEpisode(navigator, (AppNavigator)((Object)destination$iv$iv), ((Episode)p0).getNumber());
                        }
                        break block74;
                    }
                    case 3: {
                        Object object = (List)CollectionsKt.getOrNull((List)selection, (int)((DetailZone.Section)downloadSource$delegate).getRow());
                        if (object != null && (object = (Anime)CollectionsKt.getOrNull((List)object, (int)((DetailZone.Section)downloadSource$delegate).getIndex())) != null) {
                            p0 = object;
                            AppNavigator.pushDetail$default$2fb4af10((AppNavigator)((Object)destination$iv$iv), ((Anime)p0).getId(), 0, 2);
                        }
                        break block74;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                if (!((EpisodeSelection)selection).isEmpty()) {
                    ((EpisodeSelection)selection).clear();
                } else if (((CharSequence)((EpisodeBrowserState)browser).getQuery()).length() > 0) {
                    ((EpisodeBrowserState)browser).clearSearch();
                    ((JumpBuffer)jump).clear();
                } else {
                    navigator.navigateBack();
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                DetailZone.Episodes episodes = current instanceof DetailZone.Episodes ? (DetailZone.Episodes)current : null;
                if (episodes != null) {
                    DetailZone.Episodes zoneNow = episodes;
                    Episode episode = (Episode)CollectionsKt.getOrNull(page, (int)zoneNow.getIndex());
                    if (episode != null) {
                        it = episode;
                        ((EpisodeSelection)selection).toggle(it.getNumber());
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getA-EK5gGoQ())) {
                ((EpisodeSelection)selection).selectAll((Collection<Integer>)allNumbers);
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getV-EK5gGoQ())) {
                if (!((EpisodeSelection)selection).isEmpty()) {
                    AnimeDetailScreenKt.AnimeDetailScreen$markSelectedViewed(state$delegate, (EpisodeSelection)selection, $viewModel);
                } else {
                    DetailZone.Episodes episodes = current instanceof DetailZone.Episodes ? (DetailZone.Episodes)current : null;
                    if (episodes != null) {
                        it = episodes;
                        Episode episode = (Episode)CollectionsKt.getOrNull(page, (int)it.getIndex());
                        if (episode != null) {
                            Episode episode2 = episode;
                            $viewModel.toggleViewed(episode2.getId());
                        }
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getO-EK5gGoQ())) {
                ((EpisodeBrowserState)browser).toggleOrder();
                if (current instanceof DetailZone.Episodes) {
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(0));
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getD-EK5gGoQ())) {
                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium()) {
                    AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll((EpisodeSelection)selection, (EpisodesViewModel)((Object)it), downloadSource$delegate);
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
                Object object = resume;
                if (object != null && (object = ((EpisodeResumeAction)object).getEpisode()) != null) {
                    target = object;
                    ((EpisodeBrowserState)browser).clearSearch();
                    Object object2 = browser;
                    Integer index = ((EpisodeBrowserState)object2).jumpTo(((EpisodeBrowserState)object2).ordered(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(state$delegate).getEpisodes()), ((Episode)((Object)target)).getNumber());
                    if (index != null) {
                        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(index));
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                int n;
                int n2;
                target = Integer.valueOf(ordered.size());
                int index = ((Number)((Object)target)).intValue();
                Object object = index > 0 ? target : null;
                if (object != null) {
                    int it2 = ((Number)object).intValue();
                    n = EpisodeBrowserLogic.INSTANCE.ranges(n2).size();
                } else {
                    n = 0;
                }
                int count22 = n;
                int n3 = count22;
                n2 = Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getPageDown-EK5gGoQ()) ? 1 : -1;
                Object count22 = browser;
                ((EpisodeBrowserState)count22).selectRange(((EpisodeBrowserState)count22).getRange() + n2, n3);
                AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(0));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                if (current instanceof DetailZone.Episodes) {
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(0));
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                if (current instanceof DetailZone.Episodes) {
                    void var3_7;
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(RangesKt.coerceAtLeast((int)(var3_7.size() - 1), (int)0)));
                }
            } else {
                DetailZone.Episodes episodes;
                DetailZone.Episodes typed = TypeToSearchKt.typedCharacter-ZmokQxo(event);
                if (typed == null || !Character.isDigit(((Character)((Object)typed)).charValue())) {
                    return false;
                }
                ((JumpBuffer)jump).push(((Character)((Object)episodes)).charValue(), System.currentTimeMillis());
                ((EpisodeBrowserState)browser).search(((JumpBuffer)jump).getPending());
                AnimeDetailScreenKt.AnimeDetailScreen$lambda$14(zone$delegate, new DetailZone.Episodes(0));
            }
        }
        return true;
    }

    private static final ParametersHolder AnimeDetailScreen$lambda$1$0(AnimeDetailKey $route) {
        AnimeDetailKey animeDetailKey;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new EpisodesKey(animeDetailKey.getAnimeId());
        return ParametersHolderKt.parametersOf((Object[])objectArray2);
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$2$0(AppNavigator $navigator, String genre) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)genre, (String)"genre");
        appNavigator.navigateTo(new GenreResultsKey((String)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1986431546, startOffset=17836, endOffset=17876)
    private static final Unit AnimeDetailScreen$lambda$53$0$3(Anime $anime, State $state$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1986431546, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:347)");
            }
            AnimeDetailSectionsKt.HeroInfoCard(anime, AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)var1_1).getLanguages(), null, $composer, Anime.$stable, 4);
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
    @FunctionKeyMeta(key=-640677339, startOffset=18105, endOffset=18918)
    private static final Unit AnimeDetailScreen$lambda$53$0$4(DetailZone.Hero $heroZone, AnimeDetailViewModel $viewModel, State $state$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-640677339, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:352)");
            }
            if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).isLoggedIn()) {
                KFunction kFunction;
                Object object;
                void $this$cache$iv;
                Composer composer;
                void $this$cache$iv2;
                Object object2;
                KFunction $this$cache$iv3;
                KFunction kFunction2;
                Object object3;
                KFunction $this$cache$iv4;
                DetailZone.Hero hero;
                void var2_3;
                $composer.startReplaceGroup(416155950);
                boolean bl = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).isFavorite();
                boolean bl2 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).isWatching();
                boolean bl3 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).isView();
                boolean bl4 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)var2_3).isWatchLater();
                DetailZone.Hero hero2 = hero;
                int n = hero2 != null ? hero2.getControl() : -1;
                Composer composer2 = $composer;
                boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
                Object it$iv = $this$cache$iv4.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    KFunction value$iv = (KFunction)new Function0<Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).toggleFavorite();
                        }
                    };
                    $this$cache$iv4.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                KFunction kFunction3 = kFunction2 = (KFunction)object3;
                Composer value$iv = $composer;
                boolean invalid$iv22 = $composer.changedInstance((Object)$viewModel);
                Object it$iv2 = $this$cache$iv3.rememberedValue();
                if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                    KFunction value$iv2 = (KFunction)new Function0<Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).toggleWatching();
                        }
                    };
                    $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                    object2 = value$iv2;
                } else {
                    object2 = it$iv2;
                }
                kFunction2 = $this$cache$iv4 = (KFunction)object2;
                Composer invalid$iv22 = $composer;
                boolean invalid$iv32 = $composer.changedInstance((Object)$viewModel);
                Object it$iv3 = $this$cache$iv2.rememberedValue();
                if (invalid$iv32 || it$iv3 == Composer.Companion.getEmpty()) {
                    KFunction value$iv3 = (KFunction)new Function0<Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).toggleView();
                        }
                    };
                    $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                    composer = value$iv3;
                } else {
                    composer = composer2;
                }
                $this$cache$iv3 = (KFunction)composer;
                composer2 = $this$cache$iv3;
                Composer invalid$iv32 = $composer;
                boolean invalid$iv4 = $composer.changedInstance((Object)$viewModel);
                Object it$iv4 = $this$cache$iv.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    void var1_2;
                    KFunction value$iv4 = (KFunction)new Function0<Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        private void invoke() {
                            ((AnimeDetailViewModel)((Object)((CallableReference)this).receiver)).toggleWatchLater();
                        }
                    };
                    $this$cache$iv.updateRememberedValue((Object)value$iv4);
                    object = var1_2;
                } else {
                    object = it$iv4;
                }
                KFunction kFunction4 = kFunction = (KFunction)object;
                DetailHeroKt.HeroListActions(bl, bl2, bl3, bl4, (Function0<Unit>)((Function0)kFunction3), (Function0<Unit>)((Function0)kFunction2), (Function0<Unit>)((Function0)composer2), (Function0<Unit>)((Function0)kFunction4), n, $composer, 0, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(416841949);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_5;
            var3_5.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$5$0$0(State $state$delegate, AppNavigator $navigator, Episode it) {
        void var2_2;
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        AnimeDetailScreenKt.AnimeDetailScreen$openEpisode((State<AnimeDetailUiState>)state2, (AppNavigator)var1_1, var2_2.getNumber());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$5$2$0(MutableState $zone$delegate, int it) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)$zone$delegate, new DetailZone.Episodes((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$5$3$0(EpisodesViewModel $episodesViewModel, MutableState $downloadSource$delegate) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$startDownload($episodesViewModel, (MutableState<DownloadSource>)var1_1, DownloadSource.All.INSTANCE);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$5$9$0(MutableIntState $episodeColumns$delegate, int it) {
        void var1_1;
        MutableIntState mutableIntState = $episodeColumns$delegate;
        mutableIntState.setIntValue((int)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$1$0(MutableState $zone$delegate, int it) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)$zone$delegate, new DetailZone.Section(0, (int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$2$0(Anime $anime, AppNavigator $navigator, Anime it) {
        Anime anime;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (it.getId() != anime.getId()) {
            void var2_2;
            void var1_1;
            AppNavigator.pushDetail$default$2fb4af10((AppNavigator)var1_1, var2_2.getId(), 0, 2);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$4$0(MutableState $zone$delegate, int it) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)$zone$delegate, new DetailZone.Section(1, (int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$5$0(AppNavigator $navigator, Anime it) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        AppNavigator.pushDetail$default$2fb4af10(appNavigator, var1_1.getId(), 0, 2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$7$0(MutableState $zone$delegate, int it) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)$zone$delegate, new DetailZone.Section(2, (int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$8$0(AppNavigator $navigator, Anime it) {
        void var1_1;
        AppNavigator appNavigator;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        AppNavigator.pushDetail$default$2fb4af10(appNavigator, var1_1.getId(), 0, 2);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2028281651, startOffset=21145, endOffset=23064)
    private static final Unit AnimeDetailScreen$lambda$53$0$6(List $franchise, Anime $anime, MutableState $zone$delegate, AppNavigator $navigator, State $state$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        block30: {
            block23: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                block25: {
                                    block24: {
                                        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
                                        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) break block23;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart((int)-2028281651, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:409)");
                                        }
                                        $this$AnimatedVisibility = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)24.0f));
                                        $changed = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
                                        $composer$iv = $composer;
                                        horizontalAlignment$iv = Alignment.Companion.getStart();
                                        measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
                                        $composer$iv$iv = $composer$iv;
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                                        localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                                        materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                                        var10_34 = ComposeUiNode.Companion.getConstructor();
                                        $composer$iv$iv$iv = $composer$iv$iv;
                                        if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer$iv$iv$iv.startReusableNode();
                                        if ($composer$iv$iv$iv.getInserting()) {
                                            $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                                        } else {
                                            $composer$iv$iv$iv.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                                        Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                                        Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                                        $composer$iv = $composer$iv$iv$iv;
                                        (ColumnScope)ColumnScopeInstance.INSTANCE;
                                        if (!(((Collection)$franchise).isEmpty() == false)) break block24;
                                        $composer.startReplaceGroup(1775741674);
                                        v0 = $franchise;
                                        v1 = $anime.getId();
                                        $franchise = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)$zone$delegate);
                                        v2 = $franchise instanceof DetailZone.Section != false ? (DetailZone.Section)$franchise : null;
                                        if (v2 == null) ** GOTO lbl-1000
                                        measurePolicy$iv$iv = v2;
                                        $franchise = v2;
                                        compositeKeyHash$iv$iv = v1;
                                        var9_33 = v0;
                                        var10_35 = it.getRow() == 0;
                                        v0 = var9_33;
                                        v1 = compositeKeyHash$iv$iv;
                                        v2 = var10_35 != false ? measurePolicy$iv$iv : null;
                                        if (v2 != null) {
                                            v3 = v2.getIndex();
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            v3 = null;
                                        }
                                        it = $composer;
                                        invalid$iv = $composer.changed((Object)$zone$delegate);
                                        it$iv = $this$cache$iv.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                            var10_36 = v3;
                                            it$iv = v1;
                                            var9_33 = v0;
                                            invalid$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$1$0(androidx.compose.runtime.MutableState int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((MutableState)$zone$delegate);
                                            v0 = var9_33;
                                            v1 = it$iv;
                                            v3 = var10_36;
                                            value$iv = invalid$iv;
                                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                                            v4 = value$iv;
                                        } else {
                                            v4 = it$iv;
                                        }
                                        $this$cache$iv = (Function1)v4;
                                        v5 /* !! */  = $this$cache$iv;
                                        $this$cache$iv = $composer;
                                        invalid$iv = $composer.changedInstance((Object)$anime) | $composer.changedInstance((Object)$navigator);
                                        it$iv = $this$cache$iv.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                            invalid$iv = v5 /* !! */ ;
                                            var10_37 = v3;
                                            it$iv = v1;
                                            var9_33 = v0;
                                            var1_1 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$2$0(com.darkdeveloper.kawaiianimes.domain.model.Anime com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((Anime)var1_1, (AppNavigator)$navigator);
                                            v0 = var9_33;
                                            v1 = it$iv;
                                            v3 = var10_37;
                                            v5 /* !! */  = invalid$iv;
                                            value$iv = var1_1;
                                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                                            v6 = value$iv;
                                        } else {
                                            v6 = it$iv;
                                        }
                                        $this$cache$iv = (Function1)v6;
                                        DesktopFranchiseSectionKt.DesktopFranchiseSection((List<Anime>)v0, v1, v3, (Function1<? super Integer, Unit>)v5 /* !! */ , (Function1<? super Anime, Unit>)$this$cache$iv, null, (Composer)$composer, 0, 32);
                                        $composer.endReplaceGroup();
                                        break block25;
                                    }
                                    $composer.startReplaceGroup(1776234667);
                                    $composer.endReplaceGroup();
                                }
                                if (!(((Collection)AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).getRelated()).isEmpty() == false)) break block26;
                                $composer.startReplaceGroup(1776304975);
                                v7 = "Relacionados";
                                v8 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).getRelated();
                                $this$cache$iv = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)$zone$delegate);
                                v9 = $this$cache$iv instanceof DetailZone.Section != false ? (DetailZone.Section)$this$cache$iv : null;
                                if (v9 == null) ** GOTO lbl-1000
                                value$iv = v9;
                                $this$cache$iv = v9;
                                it$iv = v8;
                                var9_33 = v7;
                                var10_38 = it.getRow() == 1;
                                v7 = var9_33;
                                v8 = it$iv;
                                v9 = var10_38 != false ? value$iv : null;
                                if (v9 != null) {
                                    v10 = v9.getIndex();
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v10 = null;
                                }
                                it = $composer;
                                invalid$iv = $composer.changed((Object)$zone$delegate);
                                it$iv /* !! */  = $this$cache$iv.rememberedValue();
                                if (invalid$iv || it$iv /* !! */  == Composer.Companion.getEmpty()) {
                                    var10_39 = v10;
                                    it$iv /* !! */  = v8;
                                    var9_33 = v7;
                                    invalid$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$4$0(androidx.compose.runtime.MutableState int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((MutableState)$zone$delegate);
                                    v7 = var9_33;
                                    v8 = it$iv /* !! */ ;
                                    v10 = var10_39;
                                    value$iv = invalid$iv;
                                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                                    v11 = value$iv;
                                } else {
                                    v11 = it$iv /* !! */ ;
                                }
                                $this$cache$iv = v11;
                                v12 /* !! */  = $this$cache$iv;
                                $this$cache$iv = $composer;
                                invalid$iv = $composer.changedInstance((Object)$navigator);
                                it$iv /* !! */  = $this$cache$iv.rememberedValue();
                                if (invalid$iv || it$iv /* !! */  == Composer.Companion.getEmpty()) {
                                    invalid$iv = v12 /* !! */ ;
                                    var10_40 = v10;
                                    it$iv /* !! */  = v8;
                                    var9_33 = v7;
                                    var1_1 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$5$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)$navigator);
                                    v7 = var9_33;
                                    v8 = it$iv /* !! */ ;
                                    v10 = var10_40;
                                    v12 /* !! */  = invalid$iv;
                                    value$iv = var1_1;
                                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                                    v13 /* !! */  = value$iv;
                                } else {
                                    v13 /* !! */  = it$iv /* !! */ ;
                                }
                                $this$cache$iv = v13 /* !! */ ;
                                AnimeDetailSectionsKt.DesktopAnimeSection((String)v7, (List<Anime>)v8, v10, (Function1<? super Integer, Unit>)v12 /* !! */ , (Function1<? super Anime, Unit>)v13 /* !! */ , (Composer)$composer, 6);
                                $composer.endReplaceGroup();
                                break block27;
                            }
                            $composer.startReplaceGroup(1776731659);
                            $composer.endReplaceGroup();
                        }
                        if (!(((Collection)AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).getRecommendations()).isEmpty() == false)) break block28;
                        $composer.startReplaceGroup(1776810244);
                        v14 = "Recomendaciones";
                        v15 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate).getRecommendations();
                        $this$cache$iv = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)$zone$delegate);
                        v16 = $this$cache$iv instanceof DetailZone.Section != false ? (DetailZone.Section)$this$cache$iv : null;
                        if (v16 == null) ** GOTO lbl-1000
                        value$iv = v16;
                        $this$cache$iv = v16;
                        it$iv = v15;
                        var9_33 = v14;
                        var10_41 = it.getRow() == 2;
                        v14 = var9_33;
                        v15 = it$iv;
                        v16 = var10_41 != false ? value$iv : null;
                        if (v16 != null) {
                            v17 = v16.getIndex();
                        } else lbl-1000:
                        // 2 sources

                        {
                            v17 = null;
                        }
                        it = $composer;
                        invalid$iv = $composer.changed((Object)$zone$delegate);
                        it$iv /* !! */  = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv /* !! */  == Composer.Companion.getEmpty()) {
                            var10_42 = v17;
                            it$iv /* !! */  = v15;
                            var9_33 = v14;
                            invalid$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$7$0(androidx.compose.runtime.MutableState int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((MutableState)var2_2);
                            v14 = var9_33;
                            v15 = it$iv /* !! */ ;
                            v17 = var10_42;
                            value$iv = invalid$iv;
                            $this$cache$iv.updateRememberedValue((Object)value$iv);
                            v18 = value$iv;
                        } else {
                            v18 = it$iv /* !! */ ;
                        }
                        $this$cache$iv = v18;
                        v19 /* !! */  = $this$cache$iv;
                        $this$cache$iv = $composer;
                        invalid$iv = $composer.changedInstance((Object)$navigator);
                        it$iv /* !! */  = $this$cache$iv.rememberedValue();
                        if (invalid$iv || it$iv /* !! */  == Composer.Companion.getEmpty()) {
                            invalid$iv = v19 /* !! */ ;
                            var10_43 = v17;
                            it$iv /* !! */  = v15;
                            var9_33 = v14;
                            var1_1 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, AnimeDetailScreen$lambda$53$0$6$0$8$0(com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator com.darkdeveloper.kawaiianimes.domain.model.Anime ), (Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;)Lkotlin/Unit;)((AppNavigator)var3_3);
                            v14 = var9_33;
                            v15 = it$iv /* !! */ ;
                            v17 = var10_43;
                            v19 /* !! */  = invalid$iv;
                            value$iv = var1_1;
                            var0.updateRememberedValue((Object)value$iv);
                            v20 /* !! */  = value$iv;
                        } else {
                            v20 /* !! */  = it$iv /* !! */ ;
                        }
                        var0 = v20 /* !! */ ;
                        AnimeDetailSectionsKt.DesktopAnimeSection((String)v14, (List<Anime>)v15, v17, (Function1<? super Integer, Unit>)v19 /* !! */ , (Function1<? super Anime, Unit>)v20 /* !! */ , (Composer)$composer, 6);
                        $composer.endReplaceGroup();
                        break block29;
                    }
                    $composer.startReplaceGroup(1777247499);
                    $composer.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block30;
            }
            var6_6.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeDetailScreen$lambda$54(AnimeDetailViewModel $viewModel, AnimeDetailKey $route, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen($viewModel, (AnimeDetailKey)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ DetailZone access$AnimeDetailScreen$lambda$13(MutableState $zone$delegate) {
        return AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)$zone$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$lambda$14(MutableState $zone$delegate, DetailZone detailZone) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)$zone$delegate, (DetailZone)var1_1);
    }

    public static final /* synthetic */ EpisodesViewModel.EpisodesUiState access$AnimeDetailScreen$lambda$2(State $episodesState$delegate) {
        return AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)$episodesState$delegate);
    }

    public static final /* synthetic */ void access$AnimeDetailScreen$lambda$11(MutableState $downloadSource$delegate, DownloadSource downloadSource) {
        AnimeDetailScreenKt.AnimeDetailScreen$lambda$11((MutableState<DownloadSource>)$downloadSource$delegate, null);
    }

    public static final /* synthetic */ DownloadSource access$AnimeDetailScreen$lambda$10(MutableState $downloadSource$delegate) {
        return AnimeDetailScreenKt.AnimeDetailScreen$lambda$10((MutableState<DownloadSource>)$downloadSource$delegate);
    }

    public static final /* synthetic */ AnimeDetailUiState access$AnimeDetailScreen$lambda$0(State $state$delegate) {
        return AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)$state$delegate);
    }

    public static final /* synthetic */ boolean access$AnimeDetailScreen$handleKey(EpisodesViewModel episodesViewModel, List downloadLanguages, DetailLayout layout, List page, EpisodeSelection selection, EpisodeBrowserState browser, JumpBuffer jump, AppNavigator navigator, List allNumbers, EpisodeResumeAction resume, List ordered, State episodesState$delegate, MutableState downloadSource$delegate, State state$delegate, MutableState zone$delegate, AnimeDetailViewModel $viewModel, List sections, Episode firstEpisode, Object event) {
        block72: {
            EpisodeSelection episodeSelection;
            long l;
            DetailZone detailZone;
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            AppNavigator appNavigator;
            List list;
            Object object6;
            Object object7;
            State state2;
            MutableState mutableState;
            State state3;
            MutableState mutableState2;
            AnimeDetailViewModel animeDetailViewModel;
            Object object8;
            block74: {
                Object object9;
                List list2;
                Episode episode;
                block73: {
                    DetailZone detailZone2;
                    DetailMove detailMove;
                    block71: {
                        object8 = event;
                        episode = firstEpisode;
                        list2 = sections;
                        animeDetailViewModel = $viewModel;
                        mutableState2 = zone$delegate;
                        state3 = state$delegate;
                        mutableState = downloadSource$delegate;
                        state2 = episodesState$delegate;
                        object7 = ordered;
                        object6 = resume;
                        list = allNumbers;
                        appNavigator = navigator;
                        object5 = jump;
                        object4 = browser;
                        object3 = selection;
                        object2 = episodesViewModel;
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)object8), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return false;
                        }
                        if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)state2).getShowBulkDownload()) {
                            int n;
                            int n2;
                            AnimeLanguage animeLanguage;
                            long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8);
                            if (Key.equals-impl0((long)l2, (long)Key.Companion.getEscape-EK5gGoQ())) {
                                ((EpisodesViewModel)((Object)object2)).closeBulkDownload();
                            } else if (Key.equals-impl0((long)l2, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l2, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                ((EpisodesViewModel)((Object)object2)).queueSelectedRange();
                            } else if ((Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionRight-EK5gGoQ())) && (animeLanguage = (AnimeLanguage)((Object)CollectionsKt.getOrNull((List)object, (int)Math.floorMod((n2 = RangesKt.coerceAtLeast((int)CollectionsKt.indexOf((List)object, (Object)((Object)AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)state2).getSelectedDownloadLanguage())), (int)0)) + (n = Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8), (long)Key.Companion.getDirectionLeft-EK5gGoQ()) ? -1 : 1), RangesKt.coerceAtLeast((int)object.size(), (int)1))))) != null) {
                                object = animeLanguage;
                                AnimeDetailScreenKt.AnimeDetailScreen$chooseDownloadLanguage((EpisodesViewModel)((Object)object2), (MutableState<DownloadSource>)mutableState, (State<AnimeDetailUiState>)state3, (State<EpisodesViewModel.EpisodesUiState>)state2, (AnimeLanguage)((Object)object));
                            }
                            return true;
                        }
                        String string2 = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)state2).getDownloadMessage();
                        if (string2 == null || !Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8), (long)Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8), (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || DesktopToastParser.INSTANCE.parse(string2).getKind() != ToastKind.Download) break block71;
                        AnimeDetailScreenKt.AnimeDetailScreen$openDownloads((EpisodesViewModel)((Object)object2), appNavigator);
                        break block72;
                    }
                    detailZone = AnimeDetailScreenKt.AnimeDetailScreen$lambda$13((MutableState<DetailZone>)mutableState2);
                    l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8);
                    if ((Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ()) ? DetailMove.Left : (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) ? DetailMove.Right : (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) ? DetailMove.Up : (detailMove = Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) ? DetailMove.Down : null)))) == null) break block73;
                    DetailZone detailZone3 = detailZone;
                    DetailZone detailZone4 = detailZone2 = detailZone3 == null ? (DetailZone)new DetailZone.Hero(1) : DetailNavigation.INSTANCE.next(detailZone3, detailMove, (DetailLayout)object9);
                    if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)object8) && detailZone instanceof DetailZone.Episodes && detailZone2 instanceof DetailZone.Episodes) {
                        Episode episode2 = (Episode)CollectionsKt.getOrNull((List)((Object)episodeSelection), (int)((DetailZone.Episodes)detailZone).getIndex());
                        if (episode2 != null) {
                            object = episode2;
                            ((EpisodeSelection)object3).ensureAnchor(((Episode)object).getNumber());
                        }
                        Iterable iterable = (Iterable)((Object)episodeSelection);
                        episodeSelection = object3;
                        object = iterable;
                        object2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                        object = object.iterator();
                        while (object.hasNext()) {
                            object9 = object.next();
                            object9 = (Episode)object9;
                            object3 = object2;
                            object3.add(((Episode)object9).getNumber());
                        }
                        episodeSelection.extendTo((List)object2, ((DetailZone.Episodes)detailZone2).getIndex());
                    }
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, detailZone2);
                    break block72;
                }
                l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8);
                if (!Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) break block74;
                DetailZone detailZone5 = detailZone;
                if (detailZone5 == null) {
                    detailZone5 = new DetailZone.Hero(1);
                }
                object = detailZone5;
                AppNavigator appNavigator2 = appNavigator;
                EpisodeBrowserState episodeBrowserState = object4;
                EpisodeResumeAction episodeResumeAction = object6;
                State state4 = state2;
                DetailZone detailZone6 = object;
                state2 = mutableState;
                object7 = object2;
                object6 = object3;
                list = state4;
                appNavigator = state3;
                object5 = episode;
                object4 = episodeResumeAction;
                object3 = list2;
                object9 = episodeBrowserState;
                object = animeDetailViewModel;
                object2 = appNavigator2;
                switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class}, (Object)detailZone6, 0)) {
                    case 0: {
                        switch (((DetailZone.Hero)detailZone6).getControl()) {
                            case 0: {
                                ((AppNavigator)object2).navigateBack();
                                break;
                            }
                            case 1: {
                                AnimeDetailScreenKt.AnimeDetailScreen$playPrimary((EpisodeResumeAction)object4, (Episode)object5, (State<AnimeDetailUiState>)appNavigator, (AppNavigator)object2);
                                break;
                            }
                            case 2: {
                                ((AnimeDetailViewModel)((Object)object)).toggleFavorite();
                                break;
                            }
                            case 3: {
                                ((AnimeDetailViewModel)((Object)object)).toggleWatching();
                                break;
                            }
                            case 4: {
                                ((AnimeDetailViewModel)((Object)object)).toggleView();
                                break;
                            }
                            case 5: {
                                ((AnimeDetailViewModel)((Object)object)).toggleWatchLater();
                            }
                        }
                        break block72;
                    }
                    case 1: {
                        switch (((DetailZone.Toolbar)detailZone6).getControl()) {
                            case 0: {
                                ((EpisodeBrowserState)object9).toggleOrder();
                                break;
                            }
                            case 1: {
                                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)list).isPremium()) {
                                    AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll((EpisodeSelection)object6, (EpisodesViewModel)((Object)object7), (MutableState<DownloadSource>)state2);
                                    break;
                                }
                                AnimeDetailScreenKt.AnimeDetailScreen$openDownloads((EpisodesViewModel)((Object)object7), (AppNavigator)object2);
                                break;
                            }
                            default: {
                                AnimeDetailScreenKt.AnimeDetailScreen$openDownloads((EpisodesViewModel)((Object)object7), (AppNavigator)object2);
                                break;
                            }
                        }
                        break block72;
                    }
                    case 2: {
                        Episode episode3 = (Episode)CollectionsKt.getOrNull((List)((Object)episodeSelection), (int)((DetailZone.Episodes)detailZone6).getIndex());
                        if (episode3 != null) {
                            Episode episode4 = episode3;
                            AnimeDetailScreenKt.AnimeDetailScreen$openEpisode((State<AnimeDetailUiState>)appNavigator, (AppNavigator)object2, episode4.getNumber());
                        }
                        break block72;
                    }
                    case 3: {
                        Object object10 = (List)CollectionsKt.getOrNull((List)object3, (int)((DetailZone.Section)detailZone6).getRow());
                        if (object10 != null && (object10 = (Anime)CollectionsKt.getOrNull((List)object10, (int)((DetailZone.Section)detailZone6).getIndex())) != null) {
                            Object object11 = object10;
                            AppNavigator.pushDetail$default$2fb4af10((AppNavigator)object2, ((Anime)object11).getId(), 0, 2);
                        }
                        break block72;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                if (!((EpisodeSelection)object3).isEmpty()) {
                    ((EpisodeSelection)object3).clear();
                } else if (((CharSequence)((EpisodeBrowserState)object4).getQuery()).length() > 0) {
                    ((EpisodeBrowserState)object4).clearSearch();
                    ((JumpBuffer)object5).clear();
                } else {
                    appNavigator.navigateBack();
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                DetailZone.Episodes episodes = detailZone instanceof DetailZone.Episodes ? (DetailZone.Episodes)detailZone : null;
                if (episodes != null) {
                    object2 = episodes;
                    Episode episode = (Episode)CollectionsKt.getOrNull((List)((Object)episodeSelection), (int)((DetailZone.Episodes)object2).getIndex());
                    if (episode != null) {
                        object = episode;
                        ((EpisodeSelection)object3).toggle(((Episode)object).getNumber());
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getA-EK5gGoQ())) {
                ((EpisodeSelection)object3).selectAll(list);
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getV-EK5gGoQ())) {
                if (!((EpisodeSelection)object3).isEmpty()) {
                    AnimeDetailScreenKt.AnimeDetailScreen$markSelectedViewed((State<AnimeDetailUiState>)state3, (EpisodeSelection)object3, animeDetailViewModel);
                } else {
                    DetailZone.Episodes episodes = detailZone instanceof DetailZone.Episodes ? (DetailZone.Episodes)detailZone : null;
                    if (episodes != null) {
                        object2 = episodes;
                        Episode episode = (Episode)CollectionsKt.getOrNull((List)((Object)episodeSelection), (int)((DetailZone.Episodes)object2).getIndex());
                        if (episode != null) {
                            object = episode;
                            animeDetailViewModel.toggleViewed(((Episode)object).getId());
                        }
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getO-EK5gGoQ())) {
                ((EpisodeBrowserState)object4).toggleOrder();
                if (detailZone instanceof DetailZone.Episodes) {
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes(0));
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getD-EK5gGoQ())) {
                if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2((State<EpisodesViewModel.EpisodesUiState>)state2).isPremium()) {
                    AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll((EpisodeSelection)object3, (EpisodesViewModel)((Object)object2), (MutableState<DownloadSource>)mutableState);
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getR-EK5gGoQ())) {
                Object object12 = object6;
                if (object12 != null && (object12 = ((EpisodeResumeAction)object12).getEpisode()) != null) {
                    object2 = object12;
                    ((EpisodeBrowserState)object4).clearSearch();
                    Object object13 = object4;
                    object = ((EpisodeBrowserState)object13).jumpTo(((EpisodeBrowserState)object13).ordered(AnimeDetailScreenKt.AnimeDetailScreen$lambda$0((State<AnimeDetailUiState>)state3).getEpisodes()), ((Episode)object2).getNumber());
                    if (object != null) {
                        AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes((Integer)object));
                    }
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                int n;
                object2 = object7.size();
                int n3 = ((Number)object2).intValue();
                Object object14 = n3 > 0 ? object2 : null;
                if (object14 != null) {
                    n3 = ((Number)object14).intValue();
                    n = EpisodeBrowserLogic.INSTANCE.ranges(n3).size();
                } else {
                    n = 0;
                }
                int n4 = n;
                int n5 = n4;
                n3 = Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)object8), (long)Key.Companion.getPageDown-EK5gGoQ()) ? 1 : -1;
                Object object15 = object4;
                ((EpisodeBrowserState)object15).selectRange(((EpisodeBrowserState)object15).getRange() + n3, n5);
                AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes(0));
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                if (detailZone instanceof DetailZone.Episodes) {
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes(0));
                }
            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                if (detailZone instanceof DetailZone.Episodes) {
                    AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes(RangesKt.coerceAtLeast((int)(episodeSelection.size() - 1), (int)0)));
                }
            } else {
                object2 = TypeToSearchKt.typedCharacter-ZmokQxo(object8);
                if (object2 == null || !Character.isDigit(((Character)object2).charValue())) {
                    return false;
                }
                ((JumpBuffer)object5).push(((Character)object2).charValue(), System.currentTimeMillis());
                ((EpisodeBrowserState)object4).search(((JumpBuffer)object5).getPending());
                AnimeDetailScreenKt.AnimeDetailScreen$lambda$14((MutableState<DetailZone>)mutableState2, new DetailZone.Episodes(0));
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$playPrimary(EpisodeResumeAction resume, Episode firstEpisode, State state$delegate, AppNavigator navigator) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$playPrimary(resume, (Episode)var1_1, (State<AnimeDetailUiState>)var2_2, (AppNavigator)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$markSelectedViewed(State state$delegate, EpisodeSelection selection, AnimeDetailViewModel $viewModel) {
        void var2_2;
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$markSelectedViewed((State<AnimeDetailUiState>)state$delegate, (EpisodeSelection)var1_1, (AnimeDetailViewModel)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$downloadSelectionOrAll(EpisodeSelection selection, EpisodesViewModel episodesViewModel, MutableState downloadSource$delegate) {
        void var2_2;
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll(selection, (EpisodesViewModel)var1_1, (MutableState<DownloadSource>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$openDownloads(EpisodesViewModel episodesViewModel, AppNavigator navigator) {
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(episodesViewModel, (AppNavigator)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$AnimeDetailScreen$chooseDownloadLanguage(EpisodesViewModel episodesViewModel, MutableState downloadSource$delegate, State state$delegate, State episodesState$delegate, AnimeLanguage language) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailScreenKt.AnimeDetailScreen$chooseDownloadLanguage(episodesViewModel, (MutableState<DownloadSource>)var1_1, (State<AnimeDetailUiState>)var2_2, (State<EpisodesViewModel.EpisodesUiState>)var3_3, language);
    }
}

