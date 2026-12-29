package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.TvKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeIconKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadgesKt;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopExploreScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001aU\u0010\u0012\u001a \u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0004\u0018\u0001`\u0015¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"DesktopExploreScreen", "", "showTabs", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "badgeFor", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;", "anime", "episodeCount", "", "secondary", "Landroidx/compose/ui/graphics/Color;", "error", "badgeFor-jZ3TX3s", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;IJJ)Lkotlin/jvm/functions/Function3;", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;"})
@SourceDebugExtension({"SMAP\nDesktopExploreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,97:1\n1047#2,3:98\n1050#2,3:106\n1047#2,3:109\n1050#2,3:118\n1047#2,6:121\n1047#2,6:127\n1047#2,6:133\n1047#2,6:139\n1047#2,6:146\n1#3:101\n1745#4:102\n1820#4,3:103\n1364#4,2:112\n1441#4,4:114\n85#5:145\n*S KotlinDebug\n*F\n+ 1 DesktopExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt\n*L\n35#1:98,3\n35#1:106,3\n38#1:109,3\n38#1:118,3\n39#1:121,6\n50#1:127,6\n52#1:133,6\n53#1:139,6\n68#1:146,6\n36#1:102\n36#1:103,3\n38#1:112,2\n38#1:114,4\n33#1:145\n*E\n"})
public final class DesktopExploreScreenKt {

    /* JADX INFO: compiled from: DesktopExploreScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExploreBadge.values().length];
            try {
                iArr[ExploreBadge.Metrics.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExploreBadge.Views.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExploreBadge.Rating.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExploreBadge.Episodes.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExploreBadge.None.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopExploreScreen$lambda$8(boolean $showTabs, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, ExploreViewModel $viewModel, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopExploreScreen($showTabs, $onAnimeClick, $onBack, $modifier, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1630575464, startOffset = 1134, endOffset = 3031)
    @Composable
    public static final void DesktopExploreScreen(final boolean showTabs, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Modifier modifier, final ExploreViewModel viewModel, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Function0<Unit> function2;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-1630575464);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(showTabs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1630575464, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreen (DesktopExploreScreen.kt:31)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final ExploreCategory category = DesktopExploreScreen$lambda$0(state$delegate).getSelectedCategory();
            boolean invalid$iv = $composer2.changed(DesktopExploreScreen$lambda$0(state$delegate).getAnimes()) | $composer2.changed(DesktopExploreScreen$lambda$0(state$delegate).getAnimesWithCount());
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                List<Anime> animes = DesktopExploreScreen$lambda$0(state$delegate).getAnimes();
                if (animes.isEmpty()) {
                    Iterable $this$map$iv = DesktopExploreScreen$lambda$0(state$delegate).getAnimesWithCount();
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv.add(((AnimeWithCount) item$iv$iv).getAnime());
                    }
                    obj = (List) destination$iv$iv;
                } else {
                    obj = animes;
                }
                Object value$iv = (List) obj;
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            List animes2 = (List) obj2;
            boolean invalid$iv2 = $composer2.changed(DesktopExploreScreen$lambda$0(state$delegate).getAnimesWithCount());
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Iterable $this$associate$iv = DesktopExploreScreen$lambda$0(state$delegate).getAnimesWithCount();
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associate$iv) {
                    AnimeWithCount it = (AnimeWithCount) element$iv$iv;
                    Pair pair = TuplesKt.to(Integer.valueOf(it.getAnime().getId()), Integer.valueOf(it.getEpisodeCount()));
                    destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
                }
                $composer2.updateRememberedValue(destination$iv$iv2);
                obj3 = destination$iv$iv2;
            } else {
                obj3 = it$iv2;
            }
            Map episodeCounts = (Map) obj3;
            boolean invalid$iv3 = $composer2.changed(category.ordinal());
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                ExploreCategories exploreCategories = ExploreCategories.INSTANCE;
                Object value$iv2 = ExploreCategories.spec(category);
                $composer2.updateRememberedValue(value$iv2);
                obj4 = value$iv2;
            } else {
                obj4 = it$iv3;
            }
            BrowseSpec spec = (BrowseSpec) obj4;
            ExploreCategories exploreCategories2 = ExploreCategories.INSTANCE;
            ExploreBadge badgeKind = ExploreCategories.badge(category);
            long secondary = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSecondary-0d7_KjU();
            long error = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
            $composer2.startMovableGroup(680068304, category);
            boolean zIsLoading = DesktopExploreScreen$lambda$0(state$delegate).isLoading();
            if (function0 == null) {
                $composer2.startReplaceGroup(-392552088);
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = DesktopExploreScreenKt::DesktopExploreScreen$lambda$4$0;
                    $composer2.updateRememberedValue(value$iv3);
                    obj7 = value$iv3;
                } else {
                    obj7 = it$iv4;
                }
                $composer2.endReplaceGroup();
                function2 = (Function0) obj7;
            } else {
                $composer2.startReplaceGroup(680073380);
                $composer2.endReplaceGroup();
                function2 = function0;
            }
            Function0<Unit> function3 = function2;
            List list = animes2;
            boolean z = zIsLoading;
            BrowseSpec browseSpec = spec;
            Function1<? super Anime, Unit> function4 = function1;
            Function0<Unit> function5 = function3;
            Function4 function4RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(95902134, true, (v5, v6, v7, v8) -> {
                return DesktopExploreScreen$lambda$5(r7, r8, r9, r10, r11, v5, v6, v7, v8);
            }, $composer2, 54);
            Modifier modifier2 = modifier;
            boolean invalid$iv4 = $composer2.changed(badgeKind.ordinal()) | $composer2.changedInstance(episodeCounts) | $composer2.changed(secondary) | $composer2.changed(error);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v4) -> {
                    return DesktopExploreScreen$lambda$6$0(r0, r1, r2, r3, v4);
                };
                list = list;
                z = z;
                browseSpec = browseSpec;
                function4 = function4;
                function5 = function5;
                function4RememberComposableLambda = function4RememberComposableLambda;
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv5;
            }
            Function1 function6 = (Function1) obj5;
            boolean invalid$iv5 = (($dirty & 14) == 4) | (($dirty & 57344) == 16384 || (($dirty & 32768) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changed(category.ordinal());
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                List list2 = list;
                Object value$iv5 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreenKt$DesktopExploreScreen$4$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1203invokeZmokQxo(Object event) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (showTabs && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getTab-EK5gGoQ())) {
                            ExploreViewModel exploreViewModel = viewModel;
                            ExploreCategories exploreCategories3 = ExploreCategories.INSTANCE;
                            exploreViewModel.selectCategory(ExploreCategories.shifted(category, KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event) ? -1 : 1));
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z2;
                        Object obj8 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj8, "event");
                        if (showTabs && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj8), Key.Companion.getTab-EK5gGoQ())) {
                            ExploreViewModel exploreViewModel = viewModel;
                            ExploreCategories exploreCategories3 = ExploreCategories.INSTANCE;
                            exploreViewModel.selectCategory(ExploreCategories.shifted(category, KeyEvent_desktopKt.isShiftPressed-ZmokQxo(obj8) ? -1 : 1));
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }
                };
                list = list2;
                z = z;
                browseSpec = browseSpec;
                function4 = function4;
                function5 = function5;
                function4RememberComposableLambda = function4RememberComposableLambda;
                modifier2 = modifier2;
                function6 = function6;
                $composer2.updateRememberedValue(value$iv5);
                obj6 = value$iv5;
            } else {
                obj6 = it$iv6;
            }
            int i = BrowseSpec.$stable;
            AnimeBrowserKt.AnimeBrowser(list, z, browseSpec, function4, function5, function4RememberComposableLambda, modifier2, function6, (Function1) obj6, $composer2, 196608 | (7168 & ($dirty << 6)) | (3670016 & ($dirty << 9)), 0);
            $composer2.endMovableGroup();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DesktopExploreScreen$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final ExploreUiState DesktopExploreScreen$lambda$0(State<ExploreUiState> state) {
        return (ExploreUiState) state.getValue();
    }

    private static final Unit DesktopExploreScreen$lambda$4$0() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 95902134, startOffset = 2607, endOffset = 3012)
    @Composable
    private static final Unit DesktopExploreScreen$lambda$5(ExploreCategory $category, boolean $showTabs, ExploreViewModel $viewModel, Function0 $onBack, State $state$delegate, boolean collapsed, int visibleCount, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(collapsed) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(95902134, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreen.<anonymous>.<anonymous> (DesktopExploreScreen.kt:61)");
            }
            ExploreCategory exploreCategory = $category;
            int i = visibleCount;
            boolean zIsLoading = DesktopExploreScreen$lambda$0($state$delegate).isLoading();
            boolean z = collapsed;
            boolean z2 = $showTabs;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopExploreScreenKt$DesktopExploreScreen$2$1$1($viewModel);
                exploreCategory = exploreCategory;
                i = i;
                zIsLoading = zIsLoading;
                z = z;
                z2 = z2;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ExploreHeroKt.ExploreHero(exploreCategory, i, zIsLoading, z, z2, (KFunction) obj, $onBack, null, $composer, (112 & $dirty) | (7168 & ($dirty << 9)), 128);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: badgeFor-jZ3TX3s, reason: not valid java name */
    private static final Function3<BoxScope, Composer, Integer, Unit> m1202badgeForjZ3TX3s(ExploreBadge kind, Anime anime, int episodeCount, long secondary, long error) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return ComposableLambdaKt.composableLambdaInstance(1338746223, true, (v1, v2, v3) -> {
                    return badgeFor_jZ3TX3s$lambda$0(r2, v1, v2, v3);
                });
            case 2:
                return ComposableLambdaKt.composableLambdaInstance(-1949497050, true, (v2, v3, v4) -> {
                    return badgeFor_jZ3TX3s$lambda$1(r2, r3, v2, v3, v4);
                });
            case 3:
                return ComposableLambdaKt.composableLambdaInstance(-1756565849, true, (v2, v3, v4) -> {
                    return badgeFor_jZ3TX3s$lambda$2(r2, r3, v2, v3, v4);
                });
            case 4:
                if (episodeCount > 0) {
                    return ComposableLambdaKt.composableLambdaInstance(-1234740243, true, (v2, v3, v4) -> {
                        return badgeFor_jZ3TX3s$lambda$3(r2, r3, v2, v3, v4);
                    });
                }
                return null;
            case 5:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1338746223, startOffset = 3220, endOffset = 3249)
    @Composable
    private static final Unit badgeFor_jZ3TX3s$lambda$0(Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338746223, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:82)");
            }
            AnimeMetricsBadgesKt.AnimeMetricsBadges($anime, null, false, $composer, Anime.$stable, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1949497050, startOffset = 3288, endOffset = 3369)
    @Composable
    private static final Unit badgeFor_jZ3TX3s$lambda$1(long $error, Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949497050, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:84)");
            }
            AnimeIconKt.m944AnimeIcon8V94_ZQ(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), $error, FormatUtilsKt.compactDecimalFormat($anime.getViews()), null, false, $composer, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1756565849, startOffset = 3413, endOffset = 3487)
    @Composable
    private static final Unit badgeFor_jZ3TX3s$lambda$2(long $secondary, Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1756565849, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:87)");
            }
            AnimeIconKt.m944AnimeIcon8V94_ZQ(StarKt.getStar(Icons.INSTANCE.getDefault()), $secondary, String.valueOf($anime.getVoteAverage()), null, false, $composer, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1234740243, startOffset = 3555, endOffset = 3624)
    @Composable
    private static final Unit badgeFor_jZ3TX3s$lambda$3(long $secondary, int $episodeCount, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1234740243, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:90)");
            }
            AnimeIconKt.m944AnimeIcon8V94_ZQ(TvKt.getTv(Icons.INSTANCE.getDefault()), $secondary, $episodeCount + " Capitulos", null, false, $composer, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Function3 DesktopExploreScreen$lambda$6$0(ExploreBadge $badgeKind, Map $episodeCounts, long $secondary, long $error, Anime anime) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(anime, "anime");
        Integer num = (Integer) $episodeCounts.get(Integer.valueOf(anime.getId()));
        int iIntValue = num != null ? num.intValue() : 0;
        switch (WhenMappings.$EnumSwitchMapping$0[$badgeKind.ordinal()]) {
            case 1:
                return ComposableLambdaKt.composableLambdaInstance(1338746223, true, (v1, v2, v3) -> {
                    return badgeFor_jZ3TX3s$lambda$0(r2, v1, v2, v3);
                });
            case 2:
                return ComposableLambdaKt.composableLambdaInstance(-1949497050, true, (v2, v3, v4) -> {
                    return badgeFor_jZ3TX3s$lambda$1(r2, r3, v2, v3, v4);
                });
            case 3:
                return ComposableLambdaKt.composableLambdaInstance(-1756565849, true, (v2, v3, v4) -> {
                    return badgeFor_jZ3TX3s$lambda$2(r2, r3, v2, v3, v4);
                });
            case 4:
                if (iIntValue > 0) {
                    return ComposableLambdaKt.composableLambdaInstance(-1234740243, true, (v2, v3, v4) -> {
                        return badgeFor_jZ3TX3s$lambda$3(r2, r3, v2, v3, v4);
                    });
                }
                return null;
            case 5:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
