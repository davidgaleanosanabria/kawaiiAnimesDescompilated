package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveDownloadsByAnimeUseCase;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopDownloadModalKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailFocusMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailMove;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailNavigation;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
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
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"HERO_CONTROLS_GUEST", "", "DOWNLOAD_TOAST_MS", "", "HERO_CONTROLS_MEMBER", "TOOLBAR_BASIC", "TOOLBAR_PREMIUM", "AnimeDetailScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailUiState;", "episodesState", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "downloadStatus", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/AnimeDownloadStatus;", "downloadSource", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "episodeColumns"})
@SourceDebugExtension({"SMAP\nAnimeDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 5 Inject.kt\norg/koin/compose/InjectKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 13 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 14 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,470:1\n75#2:471\n1047#3,6:472\n1128#3,3:493\n1131#3,3:497\n1047#3,3:500\n1050#3,3:508\n1047#3,6:511\n1047#3,6:517\n1047#3,6:523\n1047#3,6:529\n1047#3,6:535\n1047#3,6:541\n1047#3,6:547\n1047#3,6:553\n1047#3,6:559\n1047#3,6:565\n1047#3,3:571\n1050#3,3:588\n1047#3,3:591\n1050#3,3:595\n1047#3,6:598\n1047#3,6:608\n1047#3,6:614\n1047#3,6:620\n1047#3,6:626\n1047#3,3:632\n1050#3,3:639\n1047#3,3:642\n1050#3,3:651\n1047#3,6:654\n1047#3,6:660\n1047#3,6:666\n1047#3,6:672\n1047#3,6:678\n1047#3,6:748\n1047#3,6:754\n1047#3,6:760\n1047#3,6:800\n1047#3,6:806\n1047#3,6:812\n1047#3,6:818\n1047#3,6:824\n1047#3,6:830\n1047#3,6:836\n1047#3,6:842\n1047#3,6:848\n1047#3,6:854\n1047#3,6:869\n1047#3,6:875\n1047#3,6:881\n1047#3,6:887\n1047#3,6:893\n1047#3,6:899\n1047#3,6:936\n1047#3,6:942\n1047#3,6:948\n1047#3,6:954\n1047#3,6:993\n1047#3,6:999\n1047#3,6:1005\n1047#3,6:1011\n1047#3,6:1017\n1047#3,6:1023\n54#4:478\n48#4,9:479\n90#5:488\n88#5,4:489\n92#5:496\n49#6:503\n51#6:507\n45#7:504\n49#7:506\n105#8:505\n2753#9,14:574\n1745#9:604\n1820#9,3:605\n1745#9:635\n1820#9,3:636\n777#9:645\n873#9:646\n2091#9,3:647\n874#9:650\n777#9:921\n873#9,2:922\n1945#9,3:924\n777#9:927\n873#9,2:928\n2199#9,2:930\n1745#9:932\n1820#9,3:933\n1#10:594\n70#11:684\n67#11,9:685\n77#11:908\n81#12,6:694\n88#12,6:709\n81#12,6:726\n88#12,6:741\n81#12,6:777\n88#12,6:792\n96#12:862\n96#12:867\n96#12:907\n81#12,6:971\n88#12,6:986\n96#12:1031\n402#13,9:700\n411#13:715\n402#13,9:732\n411#13:747\n402#13,9:783\n411#13:798\n412#13,2:860\n412#13,2:865\n412#13,2:905\n402#13,9:977\n411#13:992\n412#13,2:1029\n87#14:716\n84#14,9:717\n87#14:767\n84#14,9:768\n94#14:863\n94#14:868\n87#14:962\n85#14,8:963\n94#14:1032\n142#15:766\n142#15:799\n142#15:864\n142#15:960\n142#15:961\n85#16:909\n85#16:910\n85#16:911\n85#16:912\n117#16,2:913\n85#16:915\n117#16,2:916\n78#17:918\n111#17,2:919\n*S KotlinDebug\n*F\n+ 1 AnimeDetailScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt\n*L\n115#1:471\n119#1:472,6\n124#1:493,3\n124#1:497,3\n125#1:500,3\n125#1:508,3\n129#1:511,6\n130#1:517,6\n133#1:523,6\n134#1:529,6\n135#1:535,6\n136#1:541,6\n137#1:547,6\n139#1:553,6\n140#1:559,6\n141#1:565,6\n142#1:571,3\n142#1:588,3\n143#1:591,3\n143#1:595,3\n144#1:598,6\n153#1:608,6\n154#1:614,6\n157#1:620,6\n161#1:626,6\n174#1:632,3\n174#1:639,3\n175#1:642,3\n175#1:651,3\n194#1:654,6\n202#1:660,6\n205#1:666,6\n213#1:672,6\n331#1:678,6\n349#1:748,6\n350#1:754,6\n351#1:760,6\n395#1:800,6\n396#1:806,6\n397#1:812,6\n398#1:818,6\n399#1:824,6\n400#1:830,6\n401#1:836,6\n402#1:842,6\n403#1:848,6\n405#1:854,6\n450#1:869,6\n456#1:875,6\n457#1:881,6\n458#1:887,6\n463#1:893,6\n466#1:899,6\n360#1:936,6\n361#1:942,6\n362#1:948,6\n363#1:954,6\n421#1:993,6\n422#1:999,6\n430#1:1005,6\n431#1:1011,6\n438#1:1017,6\n439#1:1023,6\n117#1:478\n117#1:479,9\n124#1:488\n124#1:489,4\n124#1:496\n126#1:503\n126#1:507\n126#1:504\n126#1:506\n126#1:505\n142#1:574,14\n150#1:604\n150#1:605,3\n174#1:635\n174#1:636,3\n176#1:645\n176#1:646\n176#1:647,3\n176#1:650\n189#1:921\n189#1:922,2\n190#1:924,3\n191#1:927\n191#1:928,2\n191#1:930,2\n277#1:932\n277#1:933,3\n327#1:684\n327#1:685,9\n327#1:908\n327#1:694,6\n327#1:709,6\n339#1:726,6\n339#1:741,6\n369#1:777,6\n369#1:792,6\n369#1:862\n339#1:867\n327#1:907\n410#1:971,6\n410#1:986,6\n410#1:1031\n327#1:700,9\n327#1:715\n339#1:732,9\n339#1:747\n369#1:783,9\n369#1:798\n369#1:860,2\n339#1:865,2\n327#1:905,2\n410#1:977,9\n410#1:992\n410#1:1029,2\n339#1:716\n339#1:717,9\n369#1:767\n369#1:768,9\n369#1:863\n339#1:868\n410#1:962\n410#1:963,8\n410#1:1032\n372#1:766\n375#1:799\n444#1:864\n413#1:960\n414#1:961\n116#1:909\n121#1:910\n125#1:911\n135#1:912\n135#1:913,2\n136#1:915\n136#1:916,2\n137#1:918\n137#1:919,2\n*E\n"})
public final class AnimeDetailScreenKt {
    private static final int HERO_CONTROLS_GUEST = 2;
    private static final long DOWNLOAD_TOAST_MS = 5200;
    private static final int HERO_CONTROLS_MEMBER = 6;
    private static final int TOOLBAR_BASIC = 1;
    private static final int TOOLBAR_PREMIUM = 2;

    private static final Unit AnimeDetailScreen$lambda$54(AnimeDetailViewModel $viewModel, AnimeDetailKey $route, int $$changed, Composer $composer, int $force) {
        AnimeDetailScreen($viewModel, $route, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:345:0x11d6  */
    /* JADX WARN: Code duplicated, block: B:380:0x14cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0322  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -572288475, startOffset = 6181, endOffset = 23844)
    @Composable
    public static final void AnimeDetailScreen(AnimeDetailViewModel viewModel, AnimeDetailKey route, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        EpisodeOrder order;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        List listEmptyList;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        Object obj23;
        boolean z;
        Object obj24;
        Object obj25;
        Object obj26;
        Object obj27;
        Object obj28;
        String label;
        Object obj29;
        Object obj30;
        Object obj31;
        Integer numValueOf;
        Object obj32;
        Object obj33;
        Object obj34;
        Object obj35;
        Object obj36;
        Object obj37;
        Object obj38;
        Object obj39;
        Object obj40;
        Object obj41;
        Object obj42;
        Object obj43;
        Object obj44;
        Object obj45;
        Object obj46;
        Object obj47;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(route, "route");
        Composer $composer2 = $composer.startRestartGroup(-572288475);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(route) : $composer2.changedInstance(route) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-572288475, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen (AnimeDetailScreen.kt:113)");
            }
            CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
            AppNavigator navigator = (AppNavigator) $composer2.consume(this_$iv);
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            String key$iv = "desktop_episodes_" + route.getAnimeId();
            boolean invalid$iv = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(route));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return AnimeDetailScreen$lambda$1$0(r0);
                };
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 parameters$iv = (Function0) obj;
            ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner$iv == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
            EpisodesViewModel episodesViewModel = (EpisodesViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(EpisodesViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), key$iv, extras$iv, (Qualifier) null, KoinApplicationKt.currentKoinScope($composer2, 0), parameters$iv);
            State episodesState$delegate = FlowExtKt.collectAsStateWithLifecycle(episodesViewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            ScrollState verticalScrollState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            boolean bodyReady = AnimeDetailScreen$lambda$0(state$delegate).getAnime() != null;
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(ObserveDownloadsByAnimeUseCase.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj2 = value$iv$iv;
            } else {
                obj2 = it$iv$iv;
            }
            ObserveDownloadsByAnimeUseCase observeDownloads = (ObserveDownloadsByAnimeUseCase) obj2;
            boolean invalid$iv2 = $composer2.changed(route.getAnimeId());
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = FlowKt.distinctUntilChanged(new AnimeDetailScreenKt$AnimeDetailScreen$lambda$3$$inlined$map$1(observeDownloads.invoke(route.getAnimeId()), route));
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            AnimeDownloadStatus animeDownloadStatus = new AnimeDownloadStatus(route.getAnimeId(), 0, 0, null);
            int i = AnimeDownloadStatus.$stable;
            State downloadStatus$delegate = FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, animeDownloadStatus, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 14);
            boolean invalid$iv3 = $composer2.changed(route.getAnimeId());
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = DetailFocusMemoryKt.getDefaultDetailFocusMemory().get(route.getAnimeId());
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            SavedDetail saved = (SavedDetail) obj4;
            boolean invalid$iv4 = $composer2.changed(route.getAnimeId());
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                if (saved != null) {
                    order = saved.getOrder();
                    if (order == null) {
                        order = EpisodeOrder.Newest;
                    }
                } else {
                    order = EpisodeOrder.Newest;
                }
                int range = saved != null ? saved.getRange() : 0;
                String query = saved != null ? saved.getQuery() : null;
                if (query == null) {
                    query = "";
                }
                Object value$iv4 = new EpisodeBrowserState(order, range, query);
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv4;
            }
            EpisodeBrowserState browser = (EpisodeBrowserState) obj5;
            boolean invalid$iv5 = $composer2.changed(route.getAnimeId());
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new JumpBuffer(0L, 1);
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv5;
            }
            JumpBuffer jump = (JumpBuffer) obj6;
            boolean invalid$iv6 = $composer2.changed(route.getAnimeId());
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new EpisodeSelection();
                $composer2.updateRememberedValue(value$iv6);
                obj7 = value$iv6;
            } else {
                obj7 = it$iv6;
            }
            EpisodeSelection selection = (EpisodeSelection) obj7;
            boolean invalid$iv7 = $composer2.changed(route.getAnimeId());
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj8 = value$iv7;
            } else {
                obj8 = it$iv7;
            }
            MutableState downloadSource$delegate = (MutableState) obj8;
            boolean invalid$iv8 = $composer2.changed(route.getAnimeId());
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(saved != null ? saved.getZone() : null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj9 = value$iv8;
            } else {
                obj9 = it$iv8;
            }
            MutableState zone$delegate = (MutableState) obj9;
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotIntStateKt.mutableIntStateOf(6);
                $composer2.updateRememberedValue(value$iv9);
                obj10 = value$iv9;
            } else {
                obj10 = it$iv9;
            }
            MutableIntState episodeColumns$delegate = (MutableIntState) obj10;
            boolean invalid$iv9 = $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes()) | $composer2.changed(browser.getQuery()) | $composer2.changed(browser.getOrder().ordinal());
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = browser.ordered(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes());
                $composer2.updateRememberedValue(value$iv10);
                obj11 = value$iv10;
            } else {
                obj11 = it$iv10;
            }
            List<Episode> list = (List) obj11;
            boolean invalid$iv10 = $composer2.changed(list) | $composer2.changed(browser.getRange());
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = browser.page(list);
                $composer2.updateRememberedValue(value$iv11);
                obj12 = value$iv11;
            } else {
                obj12 = it$iv11;
            }
            List page = (List) obj12;
            boolean invalid$iv11 = $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes()) | $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getLastProgress());
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes(), AnimeDetailScreen$lambda$0(state$delegate).getLastProgress());
                $composer2.updateRememberedValue(value$iv12);
                obj13 = value$iv12;
            } else {
                obj13 = it$iv12;
            }
            EpisodeResumeAction resume = (EpisodeResumeAction) obj13;
            boolean invalid$iv12 = $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes());
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv12 || it$iv13 == Composer.Companion.getEmpty()) {
                Iterator iterator$iv = AnimeDetailScreen$lambda$0(state$delegate).getEpisodes().iterator();
                if (iterator$iv.hasNext()) {
                    Object minElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        int minValue$iv = ((Episode) minElem$iv).getNumber();
                        do {
                            Object e$iv = iterator$iv.next();
                            int v$iv = ((Episode) e$iv).getNumber();
                            if (minValue$iv > v$iv) {
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                        obj14 = minElem$iv;
                    } else {
                        obj14 = minElem$iv;
                    }
                } else {
                    obj14 = null;
                }
                Object value$iv13 = (Episode) obj14;
                $composer2.updateRememberedValue(value$iv13);
                obj15 = value$iv13;
            } else {
                obj15 = it$iv13;
            }
            Episode firstEpisode = (Episode) obj15;
            boolean invalid$iv13 = $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getFranchiseTimeline());
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv13 || it$iv14 == Composer.Companion.getEmpty()) {
                List<Anime> franchiseTimeline = AnimeDetailScreen$lambda$0(state$delegate).getFranchiseTimeline();
                Object objEmptyList = franchiseTimeline.size() > 1 ? franchiseTimeline : null;
                if (objEmptyList == null) {
                    objEmptyList = CollectionsKt.emptyList();
                }
                Object value$iv14 = objEmptyList;
                $composer2.updateRememberedValue(value$iv14);
                obj16 = value$iv14;
            } else {
                obj16 = it$iv14;
            }
            List franchise = (List) obj16;
            boolean invalid$iv14 = $composer2.changed(franchise) | $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getRelated()) | $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getRecommendations());
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv14 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = CollectionsKt.listOf(new List[]{franchise, AnimeDetailScreen$lambda$0(state$delegate).getRelated(), AnimeDetailScreen$lambda$0(state$delegate).getRecommendations()});
                $composer2.updateRememberedValue(value$iv15);
                obj17 = value$iv15;
            } else {
                obj17 = it$iv15;
            }
            List sections = (List) obj17;
            int i2 = AnimeDetailScreen$lambda$0(state$delegate).isLoggedIn() ? 6 : 2;
            int i3 = (!bodyReady || AnimeDetailScreen$lambda$0(state$delegate).getEpisodes().isEmpty()) ? 0 : (AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium() ? 2 : 1) + (AnimeDetailScreen$lambda$4(downloadStatus$delegate).getVisible() ? 1 : 0);
            int size = bodyReady ? page.size() : 0;
            int iAnimeDetailScreen$lambda$16 = AnimeDetailScreen$lambda$16(episodeColumns$delegate);
            if (bodyReady) {
                List $this$map$iv = sections;
                int i4 = size;
                int i5 = i3;
                int i6 = i2;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    List it = (List) item$iv$iv;
                    destination$iv$iv.add(Integer.valueOf(it.size()));
                }
                ArrayList arrayList = (List) destination$iv$iv;
                i2 = i6;
                i3 = i5;
                size = i4;
                iAnimeDetailScreen$lambda$16 = iAnimeDetailScreen$lambda$16;
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            DetailLayout layout = new DetailLayout(i2, i3, size, iAnimeDetailScreen$lambda$16, listEmptyList);
            Integer numValueOf2 = Integer.valueOf(route.getAnimeId());
            boolean invalid$iv15 = $composer2.changedInstance(saved) | $composer2.changed(verticalScrollState);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv15 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$1$1(saved, verticalScrollState, null);
                numValueOf2 = numValueOf2;
                $composer2.updateRememberedValue(value$iv16);
                obj18 = value$iv16;
            } else {
                obj18 = it$iv16;
            }
            EffectsKt.LaunchedEffect(numValueOf2, (Function2) obj18, $composer2, 0);
            DetailZone detailZoneAnimeDetailScreen$lambda$13 = AnimeDetailScreen$lambda$13(zone$delegate);
            EpisodeOrder order2 = browser.getOrder();
            Integer numValueOf3 = Integer.valueOf(browser.getRange());
            String query2 = browser.getQuery();
            boolean invalid$iv16 = (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(route))) | $composer2.changed(zone$delegate) | $composer2.changedInstance(browser);
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv16 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$2$1(route, browser, zone$delegate, null);
                detailZoneAnimeDetailScreen$lambda$13 = detailZoneAnimeDetailScreen$lambda$13;
                order2 = order2;
                numValueOf3 = numValueOf3;
                query2 = query2;
                $composer2.updateRememberedValue(value$iv17);
                obj19 = value$iv17;
            } else {
                obj19 = it$iv17;
            }
            EffectsKt.LaunchedEffect(detailZoneAnimeDetailScreen$lambda$13, order2, numValueOf3, query2, (Function2) obj19, $composer2, 0);
            DetailLayout detailLayout = layout;
            boolean invalid$iv17 = $composer2.changed(zone$delegate) | $composer2.changedInstance(layout) | $composer2.changed(bodyReady);
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv17 || it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$3$1(layout, bodyReady, zone$delegate, null);
                detailLayout = detailLayout;
                $composer2.updateRememberedValue(value$iv18);
                obj20 = value$iv18;
            } else {
                obj20 = it$iv18;
            }
            EffectsKt.LaunchedEffect(detailLayout, (Function2) obj20, $composer2, DetailLayout.$stable);
            Boolean boolValueOf = Boolean.valueOf(AnimeDetailScreen$lambda$13(zone$delegate) instanceof DetailZone.Hero);
            boolean invalid$iv18 = $composer2.changed(zone$delegate) | $composer2.changed(verticalScrollState);
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv18 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv19 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$4$1(verticalScrollState, zone$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv19);
                obj21 = value$iv19;
            } else {
                obj21 = it$iv19;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj21, $composer2, 0);
            boolean invalid$iv19 = $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes());
            Object it$iv20 = $composer2.rememberedValue();
            if (invalid$iv19 || it$iv20 == Composer.Companion.getEmpty()) {
                Iterable $this$map$iv2 = AnimeDetailScreen$lambda$0(state$delegate).getEpisodes();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    Episode it2 = (Episode) item$iv$iv2;
                    destination$iv$iv2.add(Integer.valueOf(it2.getNumber()));
                }
                Object value$iv20 = (List) destination$iv$iv2;
                $composer2.updateRememberedValue(value$iv20);
                obj22 = value$iv20;
            } else {
                obj22 = it$iv20;
            }
            List allNumbers = (List) obj22;
            boolean invalid$iv20 = $composer2.changed(AnimeDetailScreen$lambda$2(episodesState$delegate).getEpisodeLanguages());
            Object it$iv21 = $composer2.rememberedValue();
            if (invalid$iv20 || it$iv21 == Composer.Companion.getEmpty()) {
                Iterable $this$filterTo$iv$iv = AnimeLanguage.getEntries();
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    AnimeLanguage language = (AnimeLanguage) element$iv$iv;
                    Iterable $this$any$iv = AnimeDetailScreen$lambda$2(episodesState$delegate).getEpisodeLanguages().values();
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it3 = $this$any$iv.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((List) it3.next()).contains(language)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    if (z) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                }
                Object value$iv21 = (List) destination$iv$iv3;
                $composer2.updateRememberedValue(value$iv21);
                obj23 = value$iv21;
            } else {
                obj23 = it$iv21;
            }
            List downloadLanguages = (List) obj23;
            List list2 = allNumbers;
            boolean invalid$iv21 = $composer2.changedInstance(selection) | $composer2.changedInstance(allNumbers);
            Object it$iv22 = $composer2.rememberedValue();
            if (invalid$iv21 || it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv22 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$5$1(selection, allNumbers, null);
                list2 = list2;
                $composer2.updateRememberedValue(value$iv22);
                obj24 = value$iv22;
            } else {
                obj24 = it$iv22;
            }
            EffectsKt.LaunchedEffect(list2, (Function2) obj24, $composer2, 0);
            Boolean boolValueOf2 = Boolean.valueOf(AnimeDetailScreen$lambda$2(episodesState$delegate).getShowBulkDownload());
            boolean invalid$iv22 = $composer2.changed(episodesState$delegate) | $composer2.changed(downloadSource$delegate);
            Object it$iv23 = $composer2.rememberedValue();
            if (invalid$iv22 || it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv23 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$6$1(episodesState$delegate, downloadSource$delegate, null);
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv23);
                obj25 = value$iv23;
            } else {
                obj25 = it$iv23;
            }
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj25, $composer2, 0);
            Boolean boolValueOf3 = Boolean.valueOf(AnimeDetailScreen$lambda$2(episodesState$delegate).getShowBulkDownload());
            DownloadSource downloadSourceAnimeDetailScreen$lambda$10 = AnimeDetailScreen$lambda$10(downloadSource$delegate);
            boolean invalid$iv23 = $composer2.changed(downloadSource$delegate) | $composer2.changed(episodesState$delegate) | $composer2.changed(state$delegate) | $composer2.changedInstance(episodesViewModel);
            Object it$iv24 = $composer2.rememberedValue();
            if (invalid$iv23 || it$iv24 == Composer.Companion.getEmpty()) {
                Object value$iv24 = (Function2) new AnimeDetailScreenKt$AnimeDetailScreen$7$1(episodesViewModel, downloadSource$delegate, episodesState$delegate, state$delegate, null);
                boolValueOf3 = boolValueOf3;
                downloadSourceAnimeDetailScreen$lambda$10 = downloadSourceAnimeDetailScreen$lambda$10;
                $composer2.updateRememberedValue(value$iv24);
                obj26 = value$iv24;
            } else {
                obj26 = it$iv24;
            }
            EffectsKt.LaunchedEffect(boolValueOf3, downloadSourceAnimeDetailScreen$lambda$10, (Function2) obj26, $composer2, 0);
            boolean invalid$iv24 = $composer2.changed(AnimeDetailScreen$lambda$10(downloadSource$delegate)) | $composer2.changed(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes()) | $composer2.changed(AnimeDetailScreen$lambda$2(episodesState$delegate).getEpisodeLanguages());
            Object it$iv25 = $composer2.rememberedValue();
            if (invalid$iv24 || it$iv25 == Composer.Companion.getEmpty()) {
                DownloadPlan downloadPlan = DownloadPlan.INSTANCE;
                Object value$iv25 = DownloadPlan.choices(AnimeDetailScreen$lambda$10(downloadSource$delegate), AnimeDetailScreen$lambda$0(state$delegate).getEpisodes(), AnimeDetailScreen$lambda$2(episodesState$delegate).getEpisodeLanguages());
                $composer2.updateRememberedValue(value$iv25);
                obj27 = value$iv25;
            } else {
                obj27 = it$iv25;
            }
            List downloadChoices = (List) obj27;
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            boolean invalid$iv25 = $composer2.changed(episodesState$delegate) | $composer2.changedInstance(episodesViewModel) | $composer2.changedInstance(downloadLanguages) | $composer2.changedInstance(navigator) | $composer2.changed(zone$delegate) | $composer2.changedInstance(layout) | $composer2.changedInstance(page) | $composer2.changedInstance(selection) | $composer2.changedInstance(browser) | $composer2.changedInstance(jump) | $composer2.changedInstance(allNumbers) | $composer2.changed(state$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(downloadSource$delegate) | $composer2.changedInstance(resume) | $composer2.changedInstance(list);
            Object it$iv26 = $composer2.rememberedValue();
            if (invalid$iv25 || it$iv26 == Composer.Companion.getEmpty()) {
                Object value$iv26 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$8$1(episodesViewModel, downloadLanguages, layout, page, selection, browser, jump, navigator, allNumbers, resume, list, episodesState$delegate, downloadSource$delegate, state$delegate, zone$delegate, viewModel, sections, firstEpisode);
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv26);
                obj28 = value$iv26;
            } else {
                obj28 = it$iv26;
            }
            Modifier modifier$iv = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent(modifier, (KFunction) obj28), null, false, $composer2, 0, 3);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Anime anime = AnimeDetailScreen$lambda$0(state$delegate).getAnime();
            if (AnimeDetailScreen$lambda$0(state$delegate).isLoading()) {
                $composer2.startReplaceGroup(957717462);
                UiStateContentKt.LoadingStateContent(null, null, $composer2, 0, 3);
                $composer2.endReplaceGroup();
            } else if (anime != null) {
                $composer2.startReplaceGroup(957963664);
                DetailZone detailZoneAnimeDetailScreen$lambda$14 = AnimeDetailScreen$lambda$13(zone$delegate);
                DetailZone.Hero heroZone = detailZoneAnimeDetailScreen$lambda$14 instanceof DetailZone.Hero ? (DetailZone.Hero) detailZoneAnimeDetailScreen$lambda$14 : null;
                Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), verticalScrollState, false, (FlingBehavior) null, false, 14, (Object) null);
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
                ColumnScope $this$AnimeDetailScreen_u24lambda_u2453_u240 = ColumnScopeInstance.INSTANCE;
                if (resume != null) {
                    label = resume.getLabel();
                    if (label == null) {
                        label = "Ver ahora";
                    }
                } else {
                    label = "Ver ahora";
                }
                String str = label;
                int control = heroZone != null ? heroZone.getControl() : -1;
                Anime anime2 = anime;
                String str2 = str;
                boolean invalid$iv26 = $composer2.changedInstance(navigator);
                Object it$iv27 = $composer2.rememberedValue();
                if (invalid$iv26 || it$iv27 == Composer.Companion.getEmpty()) {
                    Object value$iv27 = () -> {
                        return AnimeDetailScreen$lambda$53$0$0$0(r0);
                    };
                    anime2 = anime2;
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv27);
                    obj29 = value$iv27;
                } else {
                    obj29 = it$iv27;
                }
                Function0 function0 = (Function0) obj29;
                boolean invalid$iv27 = $composer2.changedInstance(resume) | $composer2.changedInstance(firstEpisode) | $composer2.changed(state$delegate) | $composer2.changedInstance(navigator);
                Object it$iv28 = $composer2.rememberedValue();
                if (invalid$iv27 || it$iv28 == Composer.Companion.getEmpty()) {
                    Anime anime3 = anime2;
                    Object value$iv28 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$2$1(resume, firstEpisode, state$delegate, navigator);
                    anime2 = anime3;
                    str2 = str2;
                    function0 = function0;
                    $composer2.updateRememberedValue(value$iv28);
                    obj30 = value$iv28;
                } else {
                    obj30 = it$iv28;
                }
                Function0 function1 = (KFunction) obj30;
                boolean invalid$iv28 = $composer2.changedInstance(navigator);
                Object it$iv29 = $composer2.rememberedValue();
                if (invalid$iv28 || it$iv29 == Composer.Companion.getEmpty()) {
                    Anime anime4 = anime2;
                    Object value$iv29 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$2$0(r0, v1);
                    };
                    anime2 = anime4;
                    str2 = str2;
                    function0 = function0;
                    function1 = function1;
                    $composer2.updateRememberedValue(value$iv29);
                    obj31 = value$iv29;
                } else {
                    obj31 = it$iv29;
                }
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1986431546, true, (v2, v3) -> {
                    return AnimeDetailScreen$lambda$53$0$3(r9, r10, v2, v3);
                }, $composer2, 54);
                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-640677339, true, (v3, v4) -> {
                    return AnimeDetailScreen$lambda$53$0$4(r10, r11, r12, v3, v4);
                }, $composer2, 54);
                int i7 = Anime.$stable;
                DetailHeroKt.DetailHero(anime2, str2, function0, function1, (Function1) obj31, null, control, function2RememberComposableLambda, function2RememberComposableLambda2, $composer2, 113246208, 32);
                Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), Dp.constructor-impl(8.0f), Dp.constructor-impl(48.0f), 0.0f, 8, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                AnimeDetailSectionsKt.Synopsis(anime.getOverview(), $composer2, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $composer2, 6);
                boolean z2 = bodyReady;
                List<Episode> episodes = AnimeDetailScreen$lambda$0(state$delegate).getEpisodes();
                Map<Integer, List<AnimeLanguage>> episodeLanguages = AnimeDetailScreen$lambda$0(state$delegate).getEpisodeLanguages();
                Set<Integer> viewedEpisodeIds = AnimeDetailScreen$lambda$0(state$delegate).getViewedEpisodeIds();
                WatchProgress lastProgress = AnimeDetailScreen$lambda$0(state$delegate).getLastProgress();
                if (resume != null) {
                    Episode episode = resume.getEpisode();
                    if (episode != null) {
                        numValueOf = Integer.valueOf(episode.getId());
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                EpisodeSectionData episodeSectionData = new EpisodeSectionData(episodes, episodeLanguages, viewedEpisodeIds, lastProgress, numValueOf, anime.getStatus() == AnimeStatus.AIRING, AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium(), AnimeDetailScreen$lambda$4(downloadStatus$delegate));
                EpisodeBrowserState episodeBrowserState = browser;
                List<Episode> list3 = list;
                List list4 = page;
                EpisodeSelection episodeSelection = selection;
                DetailZone detailZoneAnimeDetailScreen$lambda$15 = AnimeDetailScreen$lambda$13(zone$delegate);
                DetailZone.Toolbar toolbar = detailZoneAnimeDetailScreen$lambda$15 instanceof DetailZone.Toolbar ? (DetailZone.Toolbar) detailZoneAnimeDetailScreen$lambda$15 : null;
                Integer numValueOf4 = toolbar != null ? Integer.valueOf(toolbar.getControl()) : null;
                DetailZone detailZoneAnimeDetailScreen$lambda$16 = AnimeDetailScreen$lambda$13(zone$delegate);
                DetailZone.Episodes episodes2 = detailZoneAnimeDetailScreen$lambda$16 instanceof DetailZone.Episodes ? (DetailZone.Episodes) detailZoneAnimeDetailScreen$lambda$16 : null;
                Integer numValueOf5 = episodes2 != null ? Integer.valueOf(episodes2.getIndex()) : null;
                boolean invalid$iv29 = $composer2.changed(state$delegate) | $composer2.changedInstance(navigator);
                Object it$iv30 = $composer2.rememberedValue();
                if (invalid$iv29 || it$iv30 == Composer.Companion.getEmpty()) {
                    Object value$iv30 = (v2) -> {
                        return AnimeDetailScreen$lambda$53$0$5$0$0(r0, r1, v2);
                    };
                    z2 = z2;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    $composer2.updateRememberedValue(value$iv30);
                    obj32 = value$iv30;
                } else {
                    obj32 = it$iv30;
                }
                Function1 function2 = (Function1) obj32;
                boolean invalid$iv30 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv31 = $composer2.rememberedValue();
                if (invalid$iv30 || it$iv31 == Composer.Companion.getEmpty()) {
                    boolean z3 = z2;
                    Object value$iv31 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$2$1(viewModel);
                    z2 = z3;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv31);
                    obj33 = value$iv31;
                } else {
                    obj33 = it$iv31;
                }
                Function1 function3 = (KFunction) obj33;
                boolean invalid$iv31 = $composer2.changed(zone$delegate);
                Object it$iv32 = $composer2.rememberedValue();
                if (invalid$iv31 || it$iv32 == Composer.Companion.getEmpty()) {
                    boolean z4 = z2;
                    Object value$iv32 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$5$2$0(r0, v1);
                    };
                    z2 = z4;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv32);
                    obj34 = value$iv32;
                } else {
                    obj34 = it$iv32;
                }
                Function1 function4 = (Function1) obj34;
                boolean invalid$iv32 = $composer2.changed(downloadSource$delegate) | $composer2.changedInstance(episodesViewModel);
                Object it$iv33 = $composer2.rememberedValue();
                if (invalid$iv32 || it$iv33 == Composer.Companion.getEmpty()) {
                    boolean z5 = z2;
                    Object value$iv33 = () -> {
                        return AnimeDetailScreen$lambda$53$0$5$3$0(r0, r1);
                    };
                    z2 = z5;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv33);
                    obj35 = value$iv33;
                } else {
                    obj35 = it$iv33;
                }
                Function0 function5 = (Function0) obj35;
                boolean invalid$iv33 = $composer2.changedInstance(selection);
                Object it$iv34 = $composer2.rememberedValue();
                if (invalid$iv33 || it$iv34 == Composer.Companion.getEmpty()) {
                    boolean z6 = z2;
                    Object value$iv34 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$5$1(selection);
                    z2 = z6;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    $composer2.updateRememberedValue(value$iv34);
                    obj36 = value$iv34;
                } else {
                    obj36 = it$iv34;
                }
                Function1 function6 = (KFunction) obj36;
                boolean invalid$iv34 = $composer2.changed(state$delegate) | $composer2.changedInstance(selection) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
                Object it$iv35 = $composer2.rememberedValue();
                if (invalid$iv34 || it$iv35 == Composer.Companion.getEmpty()) {
                    boolean z7 = z2;
                    Object value$iv35 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$6$1(state$delegate, selection, viewModel);
                    z2 = z7;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    $composer2.updateRememberedValue(value$iv35);
                    obj37 = value$iv35;
                } else {
                    obj37 = it$iv35;
                }
                Function0 function7 = (KFunction) obj37;
                boolean invalid$iv35 = $composer2.changedInstance(selection) | $composer2.changed(downloadSource$delegate) | $composer2.changedInstance(episodesViewModel);
                Object it$iv36 = $composer2.rememberedValue();
                if (invalid$iv35 || it$iv36 == Composer.Companion.getEmpty()) {
                    boolean z8 = z2;
                    Object value$iv36 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$7$1(selection, episodesViewModel, downloadSource$delegate);
                    z2 = z8;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    $composer2.updateRememberedValue(value$iv36);
                    obj38 = value$iv36;
                } else {
                    obj38 = it$iv36;
                }
                Function0 function8 = (KFunction) obj38;
                boolean invalid$iv36 = $composer2.changedInstance(selection);
                Object it$iv37 = $composer2.rememberedValue();
                if (invalid$iv36 || it$iv37 == Composer.Companion.getEmpty()) {
                    boolean z9 = z2;
                    Object value$iv37 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$8$1(selection);
                    z2 = z9;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    $composer2.updateRememberedValue(value$iv37);
                    obj39 = value$iv37;
                } else {
                    obj39 = it$iv37;
                }
                Function0 function9 = (KFunction) obj39;
                boolean invalid$iv37 = $composer2.changedInstance(episodesViewModel) | $composer2.changedInstance(navigator);
                Object it$iv38 = $composer2.rememberedValue();
                if (invalid$iv37 || it$iv38 == Composer.Companion.getEmpty()) {
                    boolean z10 = z2;
                    Object value$iv38 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$9$1(episodesViewModel, navigator);
                    z2 = z10;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    function9 = function9;
                    $composer2.updateRememberedValue(value$iv38);
                    obj40 = value$iv38;
                } else {
                    obj40 = it$iv38;
                }
                Function0 function10 = function5;
                Function1 function11 = function4;
                Function1 function12 = function3;
                Function1 function13 = function2;
                EpisodeSectionActions episodeSectionActions = new EpisodeSectionActions(function13, function12, function11, function10, function6, function7, function8, function9, (KFunction) obj40);
                Object it$iv39 = $composer2.rememberedValue();
                if (it$iv39 == Composer.Companion.getEmpty()) {
                    boolean z11 = z2;
                    Object value$iv39 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$5$9$0(r0, v1);
                    };
                    z2 = z11;
                    episodeSectionData = episodeSectionData;
                    episodeBrowserState = episodeBrowserState;
                    list3 = list3;
                    list4 = list4;
                    episodeSelection = episodeSelection;
                    numValueOf4 = numValueOf4;
                    numValueOf5 = numValueOf5;
                    episodeSectionActions = episodeSectionActions;
                    $composer2.updateRememberedValue(value$iv39);
                    obj41 = value$iv39;
                } else {
                    obj41 = it$iv39;
                }
                int i8 = 805306368 | (EpisodeSectionData.$stable << 3);
                int i9 = EpisodeBrowserState.$stable;
                int i10 = i8 | (EpisodeSelection.$stable << 15);
                int i11 = EpisodeSectionActions.$stable;
                AnimeDetailSectionsKt.EpisodesBlock(z2, episodeSectionData, episodeBrowserState, list3, list4, episodeSelection, numValueOf4, numValueOf5, episodeSectionActions, (Function1) obj41, $composer2, i10);
                $composer2.endNode();
                AnimatedVisibilityKt.AnimatedVisibility($this$AnimeDetailScreen_u24lambda_u2453_u240, bodyReady, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(280, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-2028281651, true, (v5, v6, v7) -> {
                    return AnimeDetailScreen$lambda$53$0$6(r8, r9, r10, r11, r12, v5, v6, v7);
                }, $composer2, 54), $composer2, 1575942, 26);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), $composer2, 6);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(963486531);
                $composer2.endReplaceGroup();
            }
            String toastMessage = AnimeDetailScreen$lambda$0(state$delegate).getToastMessage();
            boolean invalid$iv38 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv40 = $composer2.rememberedValue();
            if (invalid$iv38 || it$iv40 == Composer.Companion.getEmpty()) {
                Object value$iv40 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$2$1(viewModel);
                toastMessage = toastMessage;
                $composer2.updateRememberedValue(value$iv40);
                obj42 = value$iv40;
            } else {
                obj42 = it$iv40;
            }
            DesktopToastKt.DesktopToast(toastMessage, (KFunction) obj42, null, 0L, null, null, $composer2, 0, 60);
            EpisodesViewModel.EpisodesUiState episodesUiStateAnimeDetailScreen$lambda$2 = AnimeDetailScreen$lambda$2(episodesState$delegate);
            List list5 = downloadChoices;
            boolean invalid$iv39 = $composer2.changed(downloadSource$delegate) | $composer2.changedInstance(episodesViewModel) | $composer2.changed(state$delegate) | $composer2.changed(episodesState$delegate);
            Object it$iv41 = $composer2.rememberedValue();
            if (invalid$iv39 || it$iv41 == Composer.Companion.getEmpty()) {
                Object value$iv41 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$3$1(episodesViewModel, downloadSource$delegate, state$delegate, episodesState$delegate);
                episodesUiStateAnimeDetailScreen$lambda$2 = episodesUiStateAnimeDetailScreen$lambda$2;
                list5 = list5;
                $composer2.updateRememberedValue(value$iv41);
                obj43 = value$iv41;
            } else {
                obj43 = it$iv41;
            }
            Function1 function14 = (KFunction) obj43;
            boolean invalid$iv40 = $composer2.changedInstance(episodesViewModel);
            Object it$iv42 = $composer2.rememberedValue();
            if (invalid$iv40 || it$iv42 == Composer.Companion.getEmpty()) {
                EpisodesViewModel.EpisodesUiState episodesUiState = episodesUiStateAnimeDetailScreen$lambda$2;
                Object value$iv42 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$4$1(episodesViewModel);
                episodesUiStateAnimeDetailScreen$lambda$2 = episodesUiState;
                list5 = list5;
                function14 = function14;
                $composer2.updateRememberedValue(value$iv42);
                obj44 = value$iv42;
            } else {
                obj44 = it$iv42;
            }
            Function0 function15 = (KFunction) obj44;
            boolean invalid$iv41 = $composer2.changedInstance(episodesViewModel);
            Object it$iv43 = $composer2.rememberedValue();
            if (invalid$iv41 || it$iv43 == Composer.Companion.getEmpty()) {
                EpisodesViewModel.EpisodesUiState episodesUiState2 = episodesUiStateAnimeDetailScreen$lambda$2;
                Object value$iv43 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$5$1(episodesViewModel);
                episodesUiStateAnimeDetailScreen$lambda$2 = episodesUiState2;
                list5 = list5;
                function14 = function14;
                function15 = function15;
                $composer2.updateRememberedValue(value$iv43);
                obj45 = value$iv43;
            } else {
                obj45 = it$iv43;
            }
            DesktopDownloadModalKt.DesktopDownloadModal(episodesUiStateAnimeDetailScreen$lambda$2, list5, function14, function15, (KFunction) obj45, $composer2, EpisodesViewModel.EpisodesUiState.$stable);
            String downloadMessage = AnimeDetailScreen$lambda$2(episodesState$delegate).getDownloadMessage();
            boolean invalid$iv42 = $composer2.changedInstance(episodesViewModel);
            Object it$iv44 = $composer2.rememberedValue();
            if (invalid$iv42 || it$iv44 == Composer.Companion.getEmpty()) {
                Object value$iv44 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$6$1(episodesViewModel);
                downloadMessage = downloadMessage;
                $composer2.updateRememberedValue(value$iv44);
                obj46 = value$iv44;
            } else {
                obj46 = it$iv44;
            }
            Function0 function16 = (KFunction) obj46;
            Modifier modifier2 = null;
            long j = DOWNLOAD_TOAST_MS;
            String str3 = "Ver descargas";
            boolean invalid$iv43 = $composer2.changedInstance(episodesViewModel) | $composer2.changedInstance(navigator);
            Object it$iv45 = $composer2.rememberedValue();
            if (invalid$iv43 || it$iv45 == Composer.Companion.getEmpty()) {
                String str4 = downloadMessage;
                Object value$iv45 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$7$1(episodesViewModel, navigator);
                downloadMessage = str4;
                function16 = function16;
                modifier2 = null;
                j = DOWNLOAD_TOAST_MS;
                str3 = "Ver descargas";
                $composer2.updateRememberedValue(value$iv45);
                obj47 = value$iv45;
            } else {
                obj47 = it$iv45;
            }
            DesktopToastKt.DesktopToast(downloadMessage, function16, modifier2, j, str3, (KFunction) obj47, $composer2, 27648, 4);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return AnimeDetailScreen$lambda$54(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimeDetailUiState AnimeDetailScreen$lambda$0(State<AnimeDetailUiState> state) {
        return (AnimeDetailUiState) state.getValue();
    }

    private static final ParametersHolder AnimeDetailScreen$lambda$1$0(AnimeDetailKey $route) {
        return ParametersHolderKt.parametersOf(new Object[]{new EpisodesKey($route.getAnimeId())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EpisodesViewModel.EpisodesUiState AnimeDetailScreen$lambda$2(State<EpisodesViewModel.EpisodesUiState> state) {
        return (EpisodesViewModel.EpisodesUiState) state.getValue();
    }

    private static final AnimeDownloadStatus AnimeDetailScreen$lambda$4(State<AnimeDownloadStatus> state) {
        return (AnimeDownloadStatus) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadSource AnimeDetailScreen$lambda$10(MutableState<DownloadSource> mutableState) {
        return (DownloadSource) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailZone AnimeDetailScreen$lambda$13(MutableState<DetailZone> mutableState) {
        return (DetailZone) ((State) mutableState).getValue();
    }

    private static final int AnimeDetailScreen$lambda$16(MutableIntState $episodeColumns$delegate) {
        return ((IntState) $episodeColumns$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimeDetailScreen$openDownloads(EpisodesViewModel episodesViewModel, AppNavigator navigator) {
        episodesViewModel.dismissDownloadMessage();
        navigator.navigateTo(DownloadsKey.INSTANCE);
    }

    private static final void AnimeDetailScreen$openEpisode(State<AnimeDetailUiState> state, AppNavigator navigator, int number) {
        Anime it = AnimeDetailScreen$lambda$0(state).getAnime();
        if (it != null) {
            navigator.navigateTo(new LanguageSelectionKey(it.getId(), number));
        }
    }

    private static final void AnimeDetailScreen$startDownload(EpisodesViewModel episodesViewModel, MutableState<DownloadSource> mutableState, DownloadSource source) {
        mutableState.setValue(source);
        episodesViewModel.openBulkDownload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimeDetailScreen$downloadSelectionOrAll(EpisodeSelection selection, EpisodesViewModel episodesViewModel, MutableState<DownloadSource> mutableState) {
        if (selection.isEmpty()) {
            AnimeDetailScreen$startDownload(episodesViewModel, mutableState, DownloadSource.All.INSTANCE);
        } else {
            AnimeDetailScreen$startDownload(episodesViewModel, mutableState, new DownloadSource.Selected(selection.getNumbers()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
    public static final void AnimeDetailScreen$markSelectedViewed(State<AnimeDetailUiState> state, EpisodeSelection selection, AnimeDetailViewModel $viewModel) {
        boolean z;
        boolean z2;
        Iterable $this$filterTo$iv$iv = AnimeDetailScreen$lambda$0(state).getEpisodes();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Episode it = (Episode) element$iv$iv;
            if (selection.contains(it.getNumber())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable targets = (List) destination$iv$iv;
        if (!((Collection) targets).isEmpty()) {
            Iterable $this$all$iv = targets;
            if (!((Collection) $this$all$iv).isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Episode it3 = (Episode) it2.next();
                        if (!AnimeDetailScreen$lambda$0(state).getViewedEpisodeIds().contains(Integer.valueOf(it3.getId()))) {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean allViewed = z;
        Iterable $this$filterTo$iv$iv2 = targets;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
            Episode it4 = (Episode) element$iv$iv2;
            if (AnimeDetailScreen$lambda$0(state).getViewedEpisodeIds().contains(Integer.valueOf(it4.getId())) == allViewed) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        for (Episode it5 : (List) destination$iv$iv2) {
            $viewModel.toggleViewed(it5.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void AnimeDetailScreen$chooseDownloadLanguage(EpisodesViewModel episodesViewModel, MutableState<DownloadSource> mutableState, State<AnimeDetailUiState> state, State<EpisodesViewModel.EpisodesUiState> state2, AnimeLanguage language) throws NoWhenBranchMatchedException, IOException {
        DownloadSource source = AnimeDetailScreen$lambda$10(mutableState);
        if (source == null) {
            return;
        }
        episodesViewModel.selectDownloadLanguage(language);
        DownloadPlan downloadPlan = DownloadPlan.INSTANCE;
        episodesViewModel.updateCustomDownloadRange(DownloadRangeText.INSTANCE.from(DownloadPlan.numbersFor(source, language, AnimeDetailScreen$lambda$0(state).getEpisodes(), AnimeDetailScreen$lambda$2(state2).getEpisodeLanguages())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    public static final void AnimeDetailScreen$playPrimary(EpisodeResumeAction resume, Episode firstEpisode, State<AnimeDetailUiState> state, AppNavigator navigator) {
        Episode episode;
        if (resume != null) {
            episode = resume.getEpisode();
            if (episode == null) {
                episode = firstEpisode;
            }
        } else {
            episode = firstEpisode;
        }
        if (episode != null) {
            Episode it = episode;
            AnimeDetailScreen$openEpisode(state, navigator, it.getNumber());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void AnimeDetailScreen$activate(AppNavigator navigator, AnimeDetailViewModel $viewModel, EpisodeBrowserState browser, List<Episode> list, List<? extends List<Anime>> list2, EpisodeResumeAction resume, Episode firstEpisode, State<AnimeDetailUiState> state, State<EpisodesViewModel.EpisodesUiState> state2, EpisodeSelection selection, EpisodesViewModel episodesViewModel, MutableState<DownloadSource> mutableState, DetailZone current) throws NoWhenBranchMatchedException {
        Anime it;
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class).dynamicInvoker().invoke(current, 0) /* invoke-custom */) {
            case 0:
                switch (((DetailZone.Hero) current).getControl()) {
                    case 0:
                        navigator.navigateBack();
                        return;
                    case 1:
                        AnimeDetailScreen$playPrimary(resume, firstEpisode, state, navigator);
                        return;
                    case 2:
                        $viewModel.toggleFavorite();
                        return;
                    case 3:
                        $viewModel.toggleWatching();
                        return;
                    case 4:
                        $viewModel.toggleView();
                        return;
                    case 5:
                        $viewModel.toggleWatchLater();
                        return;
                    default:
                        return;
                }
            case 1:
                switch (((DetailZone.Toolbar) current).getControl()) {
                    case 0:
                        browser.toggleOrder();
                        return;
                    case 1:
                        if (AnimeDetailScreen$lambda$2(state2).isPremium()) {
                            AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, mutableState);
                            return;
                        } else {
                            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                            return;
                        }
                    default:
                        AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                        return;
                }
            case 2:
                Episode it2 = (Episode) CollectionsKt.getOrNull(list, ((DetailZone.Episodes) current).getIndex());
                if (it2 != null) {
                    AnimeDetailScreen$openEpisode(state, navigator, it2.getNumber());
                    return;
                }
                return;
            case 3:
                List list3 = (List) CollectionsKt.getOrNull(list2, ((DetailZone.Section) current).getRow());
                if (list3 == null || (it = (Anime) CollectionsKt.getOrNull(list3, ((DetailZone.Section) current).getIndex())) == null) {
                    return;
                }
                AppNavigator.pushDetail$default$2fb4af10(navigator, it.getId(), 0, 2);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final boolean AnimeDetailScreen$handleKey(EpisodesViewModel episodesViewModel, List<? extends AnimeLanguage> list, DetailLayout layout, List<Episode> list2, EpisodeSelection selection, EpisodeBrowserState browser, JumpBuffer jump, AppNavigator navigator, List<Integer> list3, EpisodeResumeAction resume, List<Episode> list4, State<EpisodesViewModel.EpisodesUiState> state, MutableState<DownloadSource> mutableState, State<AnimeDetailUiState> state2, MutableState<DetailZone> mutableState2, AnimeDetailViewModel $viewModel, List<? extends List<Anime>> list5, Episode firstEpisode, Object event) throws NoWhenBranchMatchedException, IOException {
        DetailMove detailMove;
        Anime anime;
        int size;
        Episode target;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (AnimeDetailScreen$lambda$2(state).getShowBulkDownload()) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                episodesViewModel.closeBulkDownload();
                return true;
            }
            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                episodesViewModel.queueSelectedRange();
                return true;
            }
            if (!Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                return true;
            }
            int currentIndex = RangesKt.coerceAtLeast(CollectionsKt.indexOf(list, AnimeDetailScreen$lambda$2(state).getSelectedDownloadLanguage()), 0);
            int step = Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getDirectionLeft-EK5gGoQ()) ? -1 : 1;
            AnimeLanguage p0 = (AnimeLanguage) CollectionsKt.getOrNull(list, Math.floorMod(currentIndex + step, RangesKt.coerceAtLeast(list.size(), 1)));
            if (p0 == null) {
                return true;
            }
            AnimeDetailScreen$chooseDownloadLanguage(episodesViewModel, mutableState, state2, state, p0);
            return true;
        }
        String toast = AnimeDetailScreen$lambda$2(state).getDownloadMessage();
        if (toast != null && ((Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getNumPadEnter-EK5gGoQ())) && DesktopToastParser.INSTANCE.parse(toast).getKind() == ToastKind.Download)) {
            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
            return true;
        }
        DetailZone current = AnimeDetailScreen$lambda$13(mutableState2);
        long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            detailMove = DetailMove.Left;
        } else if (Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ())) {
            detailMove = DetailMove.Right;
        } else if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
            detailMove = DetailMove.Up;
        } else {
            detailMove = Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ()) ? DetailMove.Down : null;
        }
        DetailMove move = detailMove;
        if (detailMove != null) {
            DetailZone next = current == null ? new DetailZone.Hero(1) : DetailNavigation.INSTANCE.next(current, move, layout);
            if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event) && (current instanceof DetailZone.Episodes) && (next instanceof DetailZone.Episodes)) {
                Episode it = (Episode) CollectionsKt.getOrNull(list2, ((DetailZone.Episodes) current).getIndex());
                if (it != null) {
                    selection.ensureAnchor(it.getNumber());
                }
                List<Episode> $this$map$iv = list2;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Episode it2 = (Episode) item$iv$iv;
                    destination$iv$iv.add(Integer.valueOf(it2.getNumber()));
                }
                selection.extendTo((List) destination$iv$iv, ((DetailZone.Episodes) next).getIndex());
            }
            mutableState2.setValue(next);
            return true;
        }
        long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
            DetailZone.Hero hero = current;
            if (hero == null) {
                hero = new DetailZone.Hero(1);
            }
            DetailZone p1 = hero;
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class).dynamicInvoker().invoke(p1, 0) /* invoke-custom */) {
                case 0:
                    switch (((DetailZone.Hero) p1).getControl()) {
                        case 0:
                            navigator.navigateBack();
                            return true;
                        case 1:
                            AnimeDetailScreen$playPrimary(resume, firstEpisode, state2, navigator);
                            return true;
                        case 2:
                            $viewModel.toggleFavorite();
                            return true;
                        case 3:
                            $viewModel.toggleWatching();
                            return true;
                        case 4:
                            $viewModel.toggleView();
                            return true;
                        case 5:
                            $viewModel.toggleWatchLater();
                            return true;
                        default:
                            return true;
                    }
                case 1:
                    switch (((DetailZone.Toolbar) p1).getControl()) {
                        case 0:
                            browser.toggleOrder();
                            return true;
                        case 1:
                            if (AnimeDetailScreen$lambda$2(state).isPremium()) {
                                AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, mutableState);
                                return true;
                            }
                            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                            return true;
                        default:
                            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                            return true;
                    }
                case 2:
                    Episode episode = (Episode) CollectionsKt.getOrNull(list2, ((DetailZone.Episodes) p1).getIndex());
                    if (episode == null) {
                        return true;
                    }
                    AnimeDetailScreen$openEpisode(state2, navigator, episode.getNumber());
                    return true;
                case 3:
                    List list6 = (List) CollectionsKt.getOrNull(list5, ((DetailZone.Section) p1).getRow());
                    if (list6 == null || (anime = (Anime) CollectionsKt.getOrNull(list6, ((DetailZone.Section) p1).getIndex())) == null) {
                        return true;
                    }
                    AppNavigator.pushDetail$default$2fb4af10(navigator, anime.getId(), 0, 2);
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
            if (!selection.isEmpty()) {
                selection.clear();
                return true;
            }
            if (!(browser.getQuery().length() > 0)) {
                navigator.navigateBack();
                return true;
            }
            browser.clearSearch();
            jump.clear();
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getSpacebar-EK5gGoQ())) {
            DetailZone.Episodes episodes = current instanceof DetailZone.Episodes ? (DetailZone.Episodes) current : null;
            if (episodes == null) {
                return true;
            }
            DetailZone.Episodes zoneNow = episodes;
            Episode it3 = (Episode) CollectionsKt.getOrNull(list2, zoneNow.getIndex());
            if (it3 == null) {
                return true;
            }
            selection.toggle(it3.getNumber());
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getA-EK5gGoQ())) {
            selection.selectAll(list3);
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getV-EK5gGoQ())) {
            if (!selection.isEmpty()) {
                AnimeDetailScreen$markSelectedViewed(state2, selection, $viewModel);
                return true;
            }
            DetailZone.Episodes episodes2 = current instanceof DetailZone.Episodes ? (DetailZone.Episodes) current : null;
            if (episodes2 == null) {
                return true;
            }
            DetailZone.Episodes it4 = episodes2;
            Episode episode2 = (Episode) CollectionsKt.getOrNull(list2, it4.getIndex());
            if (episode2 == null) {
                return true;
            }
            $viewModel.toggleViewed(episode2.getId());
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getO-EK5gGoQ())) {
            browser.toggleOrder();
            if (!(current instanceof DetailZone.Episodes)) {
                return true;
            }
            mutableState2.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getD-EK5gGoQ())) {
            if (!AnimeDetailScreen$lambda$2(state).isPremium()) {
                return true;
            }
            AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, mutableState);
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getR-EK5gGoQ())) {
            if (resume == null || (target = resume.getEpisode()) == null) {
                return true;
            }
            browser.clearSearch();
            Integer index = browser.jumpTo(browser.ordered(AnimeDetailScreen$lambda$0(state2).getEpisodes()), target.getNumber());
            if (index == null) {
                return true;
            }
            mutableState2.setValue(new DetailZone.Episodes(index.intValue()));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getPageDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getPageUp-EK5gGoQ())) {
            Integer numValueOf = Integer.valueOf(list4.size());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                int it5 = num.intValue();
                size = EpisodeBrowserLogic.INSTANCE.ranges(it5).size();
            } else {
                size = 0;
            }
            int count = size;
            browser.selectRange(browser.getRange() + (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getPageDown-EK5gGoQ()) ? 1 : -1), count);
            mutableState2.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getMoveHome-EK5gGoQ())) {
            if (!(current instanceof DetailZone.Episodes)) {
                return true;
            }
            mutableState2.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getMoveEnd-EK5gGoQ())) {
            if (!(current instanceof DetailZone.Episodes)) {
                return true;
            }
            mutableState2.setValue(new DetailZone.Episodes(RangesKt.coerceAtLeast(list2.size() - 1, 0)));
            return true;
        }
        Character typed = TypeToSearchKt.m943typedCharacterZmokQxo(event);
        if (typed == null || !Character.isDigit(typed.charValue())) {
            return false;
        }
        jump.push(typed.charValue(), System.currentTimeMillis());
        browser.search(jump.getPending());
        mutableState2.setValue(new DetailZone.Episodes(0));
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1986431546, startOffset = 17836, endOffset = 17876)
    @Composable
    private static final Unit AnimeDetailScreen$lambda$53$0$3(Anime $anime, State $state$delegate, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1986431546, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:347)");
            }
            AnimeDetailSectionsKt.HeroInfoCard($anime, AnimeDetailScreen$lambda$0($state$delegate).getLanguages(), null, $composer, Anime.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$0$0(AppNavigator $navigator) {
        $navigator.navigateBack();
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$2$0(AppNavigator $navigator, String genre) {
        Intrinsics.checkNotNullParameter(genre, "genre");
        $navigator.navigateTo(new GenreResultsKey(genre));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -640677339, startOffset = 18105, endOffset = 18918)
    @Composable
    private static final Unit AnimeDetailScreen$lambda$53$0$4(DetailZone.Hero $heroZone, AnimeDetailViewModel $viewModel, State $state$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-640677339, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:352)");
            }
            if (AnimeDetailScreen$lambda$0($state$delegate).isLoggedIn()) {
                $composer.startReplaceGroup(416155950);
                boolean zIsFavorite = AnimeDetailScreen$lambda$0($state$delegate).isFavorite();
                boolean zIsWatching = AnimeDetailScreen$lambda$0($state$delegate).isWatching();
                boolean zIsView = AnimeDetailScreen$lambda$0($state$delegate).isView();
                boolean zIsWatchLater = AnimeDetailScreen$lambda$0($state$delegate).isWatchLater();
                int control = $heroZone != null ? $heroZone.getControl() : -1;
                boolean invalid$iv = $composer.changedInstance($viewModel);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$1$1($viewModel);
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (KFunction) obj;
                boolean invalid$iv2 = $composer.changedInstance($viewModel);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$2$1($viewModel);
                    $composer.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                Function0 function1 = (KFunction) obj2;
                boolean invalid$iv3 = $composer.changedInstance($viewModel);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$3$1($viewModel);
                    $composer.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Function0 function2 = (KFunction) obj3;
                boolean invalid$iv4 = $composer.changedInstance($viewModel);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (KFunction) new AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$4$1($viewModel);
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                DetailHeroKt.HeroListActions(zIsFavorite, zIsWatching, zIsView, zIsWatchLater, function0, function1, function2, (KFunction) obj4, control, $composer, 0, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(416841949);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$5$0$0(State $state$delegate, AppNavigator $navigator, Episode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AnimeDetailScreen$openEpisode($state$delegate, $navigator, it.getNumber());
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$5$2$0(MutableState $zone$delegate, int it) {
        $zone$delegate.setValue(new DetailZone.Episodes(it));
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$5$3$0(EpisodesViewModel $episodesViewModel, MutableState $downloadSource$delegate) {
        AnimeDetailScreen$startDownload($episodesViewModel, $downloadSource$delegate, DownloadSource.All.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x042e A[PHI: r0 r1
  0x042e: PHI (r0v74 java.lang.String) = (r0v73 java.lang.String), (r0v89 java.lang.String) binds: [B:102:0x03f8, B:112:0x0422] A[DONT_GENERATE, DONT_INLINE]
  0x042e: PHI (r1v31 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>) = 
  (r1v30 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>)
  (r1v38 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>)
 binds: [B:102:0x03f8, B:112:0x0422] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x01a2 A[PHI: r0 r1
  0x01a2: PHI (r0v114 java.util.List) = (r0v113 java.util.List), (r0v129 java.util.List) binds: [B:28:0x016d, B:38:0x0196] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r1v54 int) = (r1v53 int), (r1v61 int) binds: [B:28:0x016d, B:38:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x02ee A[PHI: r0 r1
  0x02ee: PHI (r0v94 java.lang.String) = (r0v93 java.lang.String), (r0v109 java.lang.String) binds: [B:65:0x02b8, B:75:0x02e2] A[DONT_GENERATE, DONT_INLINE]
  0x02ee: PHI (r1v43 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>) = 
  (r1v42 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>)
  (r1v50 java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>)
 binds: [B:65:0x02b8, B:75:0x02e2] A[DONT_GENERATE, DONT_INLINE]] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2028281651, startOffset = 21145, endOffset = 23064)
    @Composable
    private static final Unit AnimeDetailScreen$lambda$53$0$6(List $franchise, Anime $anime, MutableState $zone$delegate, AppNavigator $navigator, State $state$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Integer numValueOf;
        Object obj;
        Object obj2;
        Integer numValueOf2;
        Object obj3;
        Object obj4;
        Integer numValueOf3;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2028281651, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreen.<anonymous>.<anonymous>.<anonymous> (AnimeDetailScreen.kt:409)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            if (!(!$franchise.isEmpty())) {
                $composer.startReplaceGroup(1776234667);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1775741674);
                List list = $franchise;
                int id = $anime.getId();
                DetailZone detailZoneAnimeDetailScreen$lambda$13 = AnimeDetailScreen$lambda$13($zone$delegate);
                DetailZone.Section section = detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Section ? (DetailZone.Section) detailZoneAnimeDetailScreen$lambda$13 : null;
                if (section != null) {
                    DetailZone.Section it = section;
                    list = list;
                    id = id;
                    DetailZone.Section section2 = it.getRow() == 0 ? section : null;
                    if (section2 != null) {
                        numValueOf3 = Integer.valueOf(section2.getIndex());
                    } else {
                        numValueOf3 = null;
                    }
                } else {
                    numValueOf3 = null;
                }
                boolean invalid$iv = $composer.changed($zone$delegate);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    List list2 = list;
                    Object value$iv = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$1$0(r0, v1);
                    };
                    list = list2;
                    id = id;
                    numValueOf3 = numValueOf3;
                    $composer.updateRememberedValue(value$iv);
                    obj5 = value$iv;
                } else {
                    obj5 = it$iv;
                }
                Function1 function1 = (Function1) obj5;
                boolean invalid$iv2 = $composer.changedInstance($anime) | $composer.changedInstance($navigator);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    List list3 = list;
                    Object value$iv2 = (v2) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$2$0(r0, r1, v2);
                    };
                    list = list3;
                    id = id;
                    numValueOf3 = numValueOf3;
                    function1 = function1;
                    $composer.updateRememberedValue(value$iv2);
                    obj6 = value$iv2;
                } else {
                    obj6 = it$iv2;
                }
                DesktopFranchiseSectionKt.DesktopFranchiseSection(list, id, numValueOf3, function1, (Function1) obj6, null, $composer, 0, 32);
                $composer.endReplaceGroup();
            }
            if (!(!AnimeDetailScreen$lambda$0($state$delegate).getRelated().isEmpty())) {
                $composer.startReplaceGroup(1776731659);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1776304975);
                String str = "Relacionados";
                List<Anime> related = AnimeDetailScreen$lambda$0($state$delegate).getRelated();
                DetailZone detailZoneAnimeDetailScreen$lambda$14 = AnimeDetailScreen$lambda$13($zone$delegate);
                DetailZone.Section section3 = detailZoneAnimeDetailScreen$lambda$14 instanceof DetailZone.Section ? (DetailZone.Section) detailZoneAnimeDetailScreen$lambda$14 : null;
                if (section3 != null) {
                    DetailZone.Section it2 = section3;
                    str = "Relacionados";
                    related = related;
                    DetailZone.Section section4 = it2.getRow() == 1 ? section3 : null;
                    if (section4 != null) {
                        numValueOf2 = Integer.valueOf(section4.getIndex());
                    } else {
                        numValueOf2 = null;
                    }
                } else {
                    numValueOf2 = null;
                }
                boolean invalid$iv3 = $composer.changed($zone$delegate);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    String str2 = str;
                    Object value$iv3 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$4$0(r0, v1);
                    };
                    str = str2;
                    related = related;
                    numValueOf2 = numValueOf2;
                    $composer.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Function1 function2 = (Function1) obj3;
                boolean invalid$iv4 = $composer.changedInstance($navigator);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    String str3 = str;
                    Object value$iv4 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$5$0(r0, v1);
                    };
                    str = str3;
                    related = related;
                    numValueOf2 = numValueOf2;
                    function2 = function2;
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                AnimeDetailSectionsKt.DesktopAnimeSection(str, related, numValueOf2, function2, (Function1) obj4, $composer, 6);
                $composer.endReplaceGroup();
            }
            if (!(!AnimeDetailScreen$lambda$0($state$delegate).getRecommendations().isEmpty())) {
                $composer.startReplaceGroup(1777247499);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1776810244);
                String str4 = "Recomendaciones";
                List<Anime> recommendations = AnimeDetailScreen$lambda$0($state$delegate).getRecommendations();
                DetailZone detailZoneAnimeDetailScreen$lambda$15 = AnimeDetailScreen$lambda$13($zone$delegate);
                DetailZone.Section section5 = detailZoneAnimeDetailScreen$lambda$15 instanceof DetailZone.Section ? (DetailZone.Section) detailZoneAnimeDetailScreen$lambda$15 : null;
                if (section5 != null) {
                    DetailZone.Section it3 = section5;
                    str4 = "Recomendaciones";
                    recommendations = recommendations;
                    DetailZone.Section section6 = it3.getRow() == 2 ? section5 : null;
                    if (section6 != null) {
                        numValueOf = Integer.valueOf(section6.getIndex());
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                boolean invalid$iv5 = $composer.changed($zone$delegate);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    String str5 = str4;
                    Object value$iv5 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$7$0(r0, v1);
                    };
                    str4 = str5;
                    recommendations = recommendations;
                    numValueOf = numValueOf;
                    $composer.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                } else {
                    obj = it$iv5;
                }
                Function1 function3 = (Function1) obj;
                boolean invalid$iv6 = $composer.changedInstance($navigator);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    String str6 = str4;
                    Object value$iv6 = (v1) -> {
                        return AnimeDetailScreen$lambda$53$0$6$0$8$0(r0, v1);
                    };
                    str4 = str6;
                    recommendations = recommendations;
                    numValueOf = numValueOf;
                    function3 = function3;
                    $composer.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                } else {
                    obj2 = it$iv6;
                }
                AnimeDetailSectionsKt.DesktopAnimeSection(str4, recommendations, numValueOf, function3, (Function1) obj2, $composer, 6);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$1$0(MutableState $zone$delegate, int it) {
        $zone$delegate.setValue(new DetailZone.Section(0, it));
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$2$0(Anime $anime, AppNavigator $navigator, Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() != $anime.getId()) {
            AppNavigator.pushDetail$default$2fb4af10($navigator, it.getId(), 0, 2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$4$0(MutableState $zone$delegate, int it) {
        $zone$delegate.setValue(new DetailZone.Section(1, it));
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$5$0(AppNavigator $navigator, Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppNavigator.pushDetail$default$2fb4af10($navigator, it.getId(), 0, 2);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$7$0(MutableState $zone$delegate, int it) {
        $zone$delegate.setValue(new DetailZone.Section(2, it));
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$6$0$8$0(AppNavigator $navigator, Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppNavigator.pushDetail$default$2fb4af10($navigator, it.getId(), 0, 2);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeDetailScreen$lambda$53$0$5$9$0(MutableIntState $episodeColumns$delegate, int it) {
        $episodeColumns$delegate.setIntValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ boolean access$AnimeDetailScreen$handleKey(EpisodesViewModel episodesViewModel, List downloadLanguages, DetailLayout layout, List page, EpisodeSelection selection, EpisodeBrowserState browser, JumpBuffer jump, AppNavigator navigator, List allNumbers, EpisodeResumeAction resume, List ordered, State episodesState$delegate, MutableState downloadSource$delegate, State state$delegate, MutableState zone$delegate, AnimeDetailViewModel $viewModel, List sections, Episode firstEpisode, Object event) throws NoWhenBranchMatchedException, IOException {
        DetailMove detailMove;
        Anime anime;
        Episode episode;
        Episode episode2;
        Episode episode3;
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        if (AnimeDetailScreen$lambda$2(episodesState$delegate).getShowBulkDownload()) {
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
            if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                episodesViewModel.closeBulkDownload();
                return true;
            }
            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                episodesViewModel.queueSelectedRange();
                return true;
            }
            if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                AnimeLanguage animeLanguage = (AnimeLanguage) CollectionsKt.getOrNull(downloadLanguages, Math.floorMod(RangesKt.coerceAtLeast(CollectionsKt.indexOf(downloadLanguages, AnimeDetailScreen$lambda$2(episodesState$delegate).getSelectedDownloadLanguage()), 0) + (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getDirectionLeft-EK5gGoQ()) ? -1 : 1), RangesKt.coerceAtLeast(downloadLanguages.size(), 1)));
                if (animeLanguage != null) {
                    AnimeDetailScreen$chooseDownloadLanguage(episodesViewModel, downloadSource$delegate, state$delegate, episodesState$delegate, animeLanguage);
                    return true;
                }
                return true;
            }
            return true;
        }
        String downloadMessage = AnimeDetailScreen$lambda$2(episodesState$delegate).getDownloadMessage();
        if (downloadMessage != null && ((Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getNumPadEnter-EK5gGoQ())) && DesktopToastParser.INSTANCE.parse(downloadMessage).getKind() == ToastKind.Download)) {
            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
            return true;
        }
        DetailZone detailZoneAnimeDetailScreen$lambda$13 = AnimeDetailScreen$lambda$13(zone$delegate);
        long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j2, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            detailMove = DetailMove.Left;
        } else if (Key.equals-impl0(j2, Key.Companion.getDirectionRight-EK5gGoQ())) {
            detailMove = DetailMove.Right;
        } else if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
            detailMove = DetailMove.Up;
        } else {
            detailMove = Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ()) ? DetailMove.Down : null;
        }
        DetailMove detailMove2 = detailMove;
        if (detailMove != null) {
            DetailZone hero = detailZoneAnimeDetailScreen$lambda$13 == null ? new DetailZone.Hero(1) : DetailNavigation.INSTANCE.next(detailZoneAnimeDetailScreen$lambda$13, detailMove2, layout);
            if (KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event) && (detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes) && (hero instanceof DetailZone.Episodes)) {
                Episode episode4 = (Episode) CollectionsKt.getOrNull(page, ((DetailZone.Episodes) detailZoneAnimeDetailScreen$lambda$13).getIndex());
                if (episode4 != null) {
                    selection.ensureAnchor(episode4.getNumber());
                }
                List list = page;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((Episode) it.next()).getNumber()));
                }
                selection.extendTo(arrayList, ((DetailZone.Episodes) hero).getIndex());
            }
            zone$delegate.setValue(hero);
            return true;
        }
        long j3 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j3, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getNumPadEnter-EK5gGoQ())) {
            DetailZone.Hero hero2 = detailZoneAnimeDetailScreen$lambda$13;
            if (hero2 == null) {
                hero2 = new DetailZone.Hero(1);
            }
            DetailZone detailZone = hero2;
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class).dynamicInvoker().invoke(detailZone, 0) /* invoke-custom */) {
                case 0:
                    switch (((DetailZone.Hero) detailZone).getControl()) {
                        case 0:
                            navigator.navigateBack();
                            return true;
                        case 1:
                            AnimeDetailScreen$playPrimary(resume, firstEpisode, state$delegate, navigator);
                            return true;
                        case 2:
                            $viewModel.toggleFavorite();
                            return true;
                        case 3:
                            $viewModel.toggleWatching();
                            return true;
                        case 4:
                            $viewModel.toggleView();
                            return true;
                        case 5:
                            $viewModel.toggleWatchLater();
                            return true;
                        default:
                            return true;
                    }
                case 1:
                    switch (((DetailZone.Toolbar) detailZone).getControl()) {
                        case 0:
                            browser.toggleOrder();
                            return true;
                        case 1:
                            if (AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium()) {
                                AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, downloadSource$delegate);
                                return true;
                            }
                            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                            return true;
                        default:
                            AnimeDetailScreen$openDownloads(episodesViewModel, navigator);
                            return true;
                    }
                case 2:
                    Episode episode5 = (Episode) CollectionsKt.getOrNull(page, ((DetailZone.Episodes) detailZone).getIndex());
                    if (episode5 == null) {
                        return true;
                    }
                    AnimeDetailScreen$openEpisode(state$delegate, navigator, episode5.getNumber());
                    return true;
                case 3:
                    List list2 = (List) CollectionsKt.getOrNull(sections, ((DetailZone.Section) detailZone).getRow());
                    if (list2 == null || (anime = (Anime) CollectionsKt.getOrNull(list2, ((DetailZone.Section) detailZone).getIndex())) == null) {
                        return true;
                    }
                    AppNavigator.pushDetail$default$2fb4af10(navigator, anime.getId(), 0, 2);
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (Key.equals-impl0(j3, Key.Companion.getEscape-EK5gGoQ())) {
            if (!selection.isEmpty()) {
                selection.clear();
                return true;
            }
            if (!(browser.getQuery().length() > 0)) {
                navigator.navigateBack();
                return true;
            }
            browser.clearSearch();
            jump.clear();
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getSpacebar-EK5gGoQ())) {
            DetailZone.Episodes episodes = detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes ? (DetailZone.Episodes) detailZoneAnimeDetailScreen$lambda$13 : null;
            if (episodes == null || (episode3 = (Episode) CollectionsKt.getOrNull(page, episodes.getIndex())) == null) {
                return true;
            }
            selection.toggle(episode3.getNumber());
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getA-EK5gGoQ())) {
            selection.selectAll(allNumbers);
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getV-EK5gGoQ())) {
            if (!selection.isEmpty()) {
                AnimeDetailScreen$markSelectedViewed(state$delegate, selection, $viewModel);
                return true;
            }
            DetailZone.Episodes episodes2 = detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes ? (DetailZone.Episodes) detailZoneAnimeDetailScreen$lambda$13 : null;
            if (episodes2 == null || (episode2 = (Episode) CollectionsKt.getOrNull(page, episodes2.getIndex())) == null) {
                return true;
            }
            $viewModel.toggleViewed(episode2.getId());
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getO-EK5gGoQ())) {
            browser.toggleOrder();
            if (!(detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes)) {
                return true;
            }
            zone$delegate.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getD-EK5gGoQ())) {
            if (!AnimeDetailScreen$lambda$2(episodesState$delegate).isPremium()) {
                return true;
            }
            AnimeDetailScreen$downloadSelectionOrAll(selection, episodesViewModel, downloadSource$delegate);
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getR-EK5gGoQ())) {
            if (resume == null || (episode = resume.getEpisode()) == null) {
                return true;
            }
            browser.clearSearch();
            Integer numJumpTo = browser.jumpTo(browser.ordered(AnimeDetailScreen$lambda$0(state$delegate).getEpisodes()), episode.getNumber());
            if (numJumpTo == null) {
                return true;
            }
            zone$delegate.setValue(new DetailZone.Episodes(numJumpTo.intValue()));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getPageDown-EK5gGoQ()) || Key.equals-impl0(j3, Key.Companion.getPageUp-EK5gGoQ())) {
            Integer numValueOf = Integer.valueOf(ordered.size());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            browser.selectRange(browser.getRange() + (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getPageDown-EK5gGoQ()) ? 1 : -1), num != null ? EpisodeBrowserLogic.INSTANCE.ranges(num.intValue()).size() : 0);
            zone$delegate.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getMoveHome-EK5gGoQ())) {
            if (!(detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes)) {
                return true;
            }
            zone$delegate.setValue(new DetailZone.Episodes(0));
            return true;
        }
        if (Key.equals-impl0(j3, Key.Companion.getMoveEnd-EK5gGoQ())) {
            if (!(detailZoneAnimeDetailScreen$lambda$13 instanceof DetailZone.Episodes)) {
                return true;
            }
            zone$delegate.setValue(new DetailZone.Episodes(RangesKt.coerceAtLeast(page.size() - 1, 0)));
            return true;
        }
        Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
        if (chM943typedCharacterZmokQxo == null || !Character.isDigit(chM943typedCharacterZmokQxo.charValue())) {
            return false;
        }
        jump.push(chM943typedCharacterZmokQxo.charValue(), System.currentTimeMillis());
        browser.search(jump.getPending());
        zone$delegate.setValue(new DetailZone.Episodes(0));
        return true;
    }
}
