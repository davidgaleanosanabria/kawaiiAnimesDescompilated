/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.StarKt
 *  androidx.compose.material.icons.filled.TvKt
 *  androidx.compose.material.icons.filled.VisibilityKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 */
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
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeIconKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadgesKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreBadge;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategories;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreHeroKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreUiState;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001aU\u0010\u0012\u001a \u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0004\u0018\u0001`\u0015\u00a2\u0006\u0002\b\u000e\u00a2\u0006\u0002\b\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001f\u00a8\u0006 \u00b2\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002"}, d2={"DesktopExploreScreen", "", "showTabs", "", "onAnimeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "badgeFor", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;", "anime", "episodeCount", "", "secondary", "Landroidx/compose/ui/graphics/Color;", "error", "badgeFor-jZ3TX3s", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;IJJ)Lkotlin/jvm/functions/Function3;", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;"})
@SourceDebugExtension(value={"SMAP\nDesktopExploreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,97:1\n1047#2,3:98\n1050#2,3:106\n1047#2,3:109\n1050#2,3:118\n1047#2,6:121\n1047#2,6:127\n1047#2,6:133\n1047#2,6:139\n1047#2,6:146\n1#3:101\n1745#4:102\n1820#4,3:103\n1364#4,2:112\n1441#4,4:114\n85#5:145\n*S KotlinDebug\n*F\n+ 1 DesktopExploreScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt\n*L\n35#1:98,3\n35#1:106,3\n38#1:109,3\n38#1:118,3\n39#1:121,6\n50#1:127,6\n52#1:133,6\n53#1:139,6\n68#1:146,6\n36#1:102\n36#1:103,3\n38#1:112,2\n38#1:114,4\n33#1:145\n*E\n"})
public final class DesktopExploreScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1630575464, startOffset=1134, endOffset=3031)
    public static final void DesktopExploreScreen(boolean showTabs, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onBack, Modifier modifier, ExploreViewModel viewModel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        $composer = $composer.startRestartGroup(-1630575464);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(showTabs) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (($changed & 0x8000) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            Object object2;
            List list;
            Modifier modifier2;
            Function1 $this$cache$iv;
            Function0<Unit> function0;
            Function0 value$iv;
            Composer it$iv;
            BrowseSpec browseSpec;
            Object object3;
            Map map2;
            Object object4;
            Composer $this$cache$iv2;
            List list2;
            Object object5;
            List<AnimeWithCount> $this$mapTo$iv$iv;
            Collection collection;
            Composer $this$cache$iv22;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1630575464, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreen (DesktopExploreScreen.kt:31)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            ExploreCategory category = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getSelectedCategory();
            Function1 function1 = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimes();
            Iterable<AnimeWithCount> iterable = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimesWithCount();
            Composer composer = $composer;
            boolean invalid$iv22 = $composer.changed(function1) | $composer.changed(iterable);
            Object it$iv2 = $this$cache$iv22.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                List list3;
                collection = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimes();
                if (collection.isEmpty()) {
                    Iterable $this$map$iv = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimesWithCount();
                    iterable = $this$map$iv;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    for (Object t : $this$mapTo$iv$iv) {
                        void it;
                        AnimeWithCount invalid$iv22 = (AnimeWithCount)t;
                        Collection collection2 = destination$iv$iv;
                        collection2.add(it.getAnime());
                    }
                    list3 = (List)destination$iv$iv;
                } else {
                    list3 = destination$iv$iv;
                }
                List value$iv2 = list3;
                $this$cache$iv22.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv2;
            }
            List animes = list2 = (List)object5;
            $this$mapTo$iv$iv = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimesWithCount();
            $this$cache$iv22 = $composer;
            boolean invalid$iv = $composer.changed($this$mapTo$iv$iv);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Iterator $this$associateTo$iv$iv;
                Iterable $this$associate$iv = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).getAnimesWithCount();
                int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                function1 = $this$associate$iv;
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                $this$associateTo$iv$iv = $this$associateTo$iv$iv.iterator();
                while ($this$associateTo$iv$iv.hasNext()) {
                    Object element$iv$iv = $this$associateTo$iv$iv.next();
                    Map map3 = destination$iv$iv;
                    AnimeWithCount it = (AnimeWithCount)element$iv$iv;
                    it = TuplesKt.to((Object)it.getAnime().getId(), (Object)it.getEpisodeCount());
                    map3.put(it.getFirst(), it.getSecond());
                }
                Map value$iv3 = destination$iv$iv;
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv3;
            }
            Map episodeCounts = map2 = (Map)object4;
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changed(((Enum)category).ordinal());
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                BrowseSpec value$iv4 = ExploreCategories.spec(category);
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv3;
            }
            BrowseSpec spec = browseSpec = (BrowseSpec)object3;
            ExploreBadge exploreBadge = ExploreCategories.badge(category);
            long secondary = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU();
            long error = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
            $composer.startMovableGroup(680068304, (Object)category);
            boolean bl = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)state$delegate).isLoading();
            if (onBack == null) {
                Function0 function02;
                $composer.startReplaceGroup(-392552088);
                Composer $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = DesktopExploreScreenKt::DesktopExploreScreen$lambda$4$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    function02 = value$iv;
                } else {
                    function02 = it$iv;
                }
                it$iv = function02;
                it$iv = function02;
                $composer.endReplaceGroup();
                function0 = it$iv;
            } else {
                $composer.startReplaceGroup(680073380);
                $composer.endReplaceGroup();
                function0 = onBack;
            }
            it$iv = function0;
            List list4 = animes;
            boolean bl2 = bl;
            Object object6 = spec;
            Function1<? super Anime, Unit> function12 = onAnimeClick;
            Object object7 = it$iv;
            Function4 function4 = (Function4)ComposableLambdaKt.rememberComposableLambda((int)95902134, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopExploreScreenKt.DesktopExploreScreen$lambda$5(category, showTabs, viewModel, onBack, state$delegate, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54);
            Modifier modifier3 = modifier;
            it$iv = $composer;
            boolean invalid$iv322 = $composer.changed(((Enum)exploreBadge).ordinal()) | $composer.changedInstance((Object)episodeCounts) | $composer.changed(secondary) | $composer.changed(error);
            Object it$iv32 = $this$cache$iv.rememberedValue();
            if (invalid$iv322 || it$iv32 == Composer.Companion.getEmpty()) {
                modifier2 = modifier3;
                value$iv = function4;
                Object invalid$iv322 = object7;
                Function1<? super Anime, Unit> function13 = function12;
                it$iv32 = object6;
                boolean bl3 = bl2;
                list = list4;
                function1 = arg_0 -> DesktopExploreScreenKt.DesktopExploreScreen$lambda$6$0(exploreBadge, episodeCounts, secondary, error, arg_0);
                list4 = list;
                bl2 = bl3;
                object6 = it$iv32;
                function12 = function13;
                object7 = invalid$iv322;
                function4 = value$iv;
                modifier3 = modifier2;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv32;
            }
            Function1 function14 = $this$cache$iv = (Function1)object2;
            $this$cache$iv = $composer;
            boolean invalid$iv4 = ($dirty & 0xE) == 4 | (($dirty & 0xE000) == 16384 || ($dirty & 0x8000) != 0 && $composer.changedInstance((Object)viewModel)) | $composer.changed(((Enum)category).ordinal());
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                function1 = function14;
                modifier2 = modifier3;
                value$iv = function4;
                Object object8 = object7;
                Function1<? super Anime, Unit> function15 = function12;
                it$iv4 = object6;
                boolean bl4 = bl2;
                list = list4;
                Function1 function16 = (Function1)new Function1<KeyEvent, Boolean>(showTabs, viewModel, category){
                    private /* synthetic */ boolean $showTabs;
                    private /* synthetic */ ExploreViewModel $viewModel;
                    private /* synthetic */ ExploreCategory $category;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$showTabs = var1_1;
                        this.$viewModel = var2_2;
                        this.$category = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (this.$showTabs && Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getTab-EK5gGoQ())) {
                            void var1_1;
                            this.$viewModel.selectCategory(ExploreCategories.shifted(this.$category, KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)var1_1) ? -1 : 1));
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                list4 = list;
                bl2 = bl4;
                object6 = it$iv4;
                function12 = function15;
                object7 = object8;
                function4 = value$iv;
                modifier3 = modifier2;
                function14 = function1;
                value$iv = function16;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv4;
            }
            collection = (Function1)object;
            AnimeBrowserKt.AnimeBrowser(list4, bl2, (BrowseSpec)object6, function12, object7, (Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit>)function4, modifier3, (Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>>)function14, (Function1<? super KeyEvent, Boolean>)collection, $composer, 0x30000 | 0x1C00 & $dirty << 6 | 0x380000 & $dirty << 9, 0);
            $composer.endMovableGroup();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopExploreScreenKt.DesktopExploreScreen$lambda$8(bl, (Function1)var1_1, (Function0)var2_2, (Modifier)var3_3, viewModel, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Function3<BoxScope, Composer, Integer, Unit> badgeFor-jZ3TX3s(ExploreBadge kind, Anime anime, int episodeCount, long secondary, long error) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1: {
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)1338746223, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$0(anime, arg_0, arg_1, arg_2));
            }
            case 2: {
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1949497050, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$1(error, anime, arg_0, arg_1, arg_2));
            }
            case 3: {
                void var1_1;
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1756565849, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$2(secondary, (Anime)var1_1, arg_0, arg_1, arg_2));
            }
            case 4: {
                if (episodeCount > 0) {
                    void var2_2;
                    void var3_3;
                    return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1234740243, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$3((long)var3_3, (int)var2_2, arg_0, arg_1, arg_2));
                }
                return null;
            }
            case 5: {
                return null;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final ExploreUiState DesktopExploreScreen$lambda$0(State<ExploreUiState> $state$delegate) {
        State<ExploreUiState> state2 = $state$delegate;
        return (ExploreUiState)state2.getValue();
    }

    private static final Unit DesktopExploreScreen$lambda$4$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=95902134, startOffset=2607, endOffset=3012)
    private static final Unit DesktopExploreScreen$lambda$5(ExploreCategory $category, boolean $showTabs, ExploreViewModel $viewModel, Function0 $onBack, State $state$delegate, boolean collapsed, int visibleCount, Composer $composer, int $changed) {
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(collapsed) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var3_4;
            Object object;
            ExploreCategory exploreCategory;
            ExploreCategory $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)95902134, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.DesktopExploreScreen.<anonymous>.<anonymous> (DesktopExploreScreen.kt:61)");
            }
            ExploreCategory exploreCategory2 = $category;
            int n = visibleCount;
            boolean bl = DesktopExploreScreenKt.DesktopExploreScreen$lambda$0((State<ExploreUiState>)$state$delegate).isLoading();
            boolean bl2 = collapsed;
            boolean bl3 = $showTabs;
            $category = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$viewModel);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                void var1_2;
                KFunction kFunction;
                boolean bl4 = bl3;
                boolean bl5 = bl2;
                boolean bl6 = bl;
                int it$iv2 = n;
                ExploreCategory invalid$iv2 = exploreCategory2;
                kFunction = (KFunction)new Function1<ExploreCategory, Unit>((ExploreViewModel)kFunction){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(ExploreCategory p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)((Object)p0), (String)"p0");
                        ((ExploreViewModel)((Object)((CallableReference)this).receiver)).selectCategory((ExploreCategory)var1_1);
                    }
                };
                exploreCategory2 = invalid$iv2;
                n = it$iv2;
                bl = bl6;
                bl2 = bl5;
                bl3 = bl4;
                KFunction value$iv = kFunction;
                exploreCategory.updateRememberedValue(value$iv);
                object = var1_2;
            } else {
                object = it$iv2;
            }
            exploreCategory = (KFunction)object;
            ExploreHeroKt.ExploreHero(exploreCategory2, n, bl, bl2, bl3, (Function1<? super ExploreCategory, Unit>)((Function1)exploreCategory), (Function0<Unit>)var3_4, null, $composer, 0x70 & $dirty | 0x1C00 & $dirty << 9, 128);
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
    private static final Function3 DesktopExploreScreen$lambda$6$0(ExploreBadge $badgeKind, Map $episodeCounts, long $secondary, long $error, Anime anime) {
        ExploreBadge exploreBadge;
        void var2_2;
        Anime anime2;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        Integer n = (Integer)anime2.get(anime.getId());
        long l = $error;
        void var10_7 = var2_2;
        int n2 = n != null ? n : 0;
        anime2 = anime;
        switch (WhenMappings.$EnumSwitchMapping$0[exploreBadge.ordinal()]) {
            case 1: {
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)1338746223, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$0(anime2, arg_0, arg_1, arg_2));
            }
            case 2: {
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1949497050, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$1(l, anime2, arg_0, arg_1, arg_2));
            }
            case 3: {
                return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1756565849, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$2((long)var10_7, anime2, arg_0, arg_1, arg_2));
            }
            case 4: {
                if (n2 > 0) {
                    return (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1234740243, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopExploreScreenKt.badgeFor_jZ3TX3s$lambda$3((long)var10_7, n2, arg_0, arg_1, arg_2));
                }
                return null;
            }
            case 5: {
                return null;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopExploreScreen$lambda$8(boolean $showTabs, Function1 $onAnimeClick, Function0 $onBack, Modifier $modifier, ExploreViewModel $viewModel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopExploreScreenKt.DesktopExploreScreen($showTabs, (Function1<? super Anime, Unit>)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1338746223, startOffset=3220, endOffset=3249)
    private static final Unit badgeFor_jZ3TX3s$lambda$0(Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)boxScope, (String)"<this>");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Anime anime;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1338746223, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:82)");
            }
            AnimeMetricsBadgesKt.AnimeMetricsBadges(anime, null, false, $composer, Anime.$stable, 6);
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
    @FunctionKeyMeta(key=-1949497050, startOffset=3288, endOffset=3369)
    private static final Unit badgeFor_jZ3TX3s$lambda$1(long $error, Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)boxScope, (String)"<this>");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_1;
            long l;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1949497050, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:84)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(VisibilityKt.getVisibility((Icons.Filled)Icons.INSTANCE.getDefault()), l, FormatUtilsKt.compactDecimalFormat(var2_1.getViews()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=-1756565849, startOffset=3413, endOffset=3487)
    private static final Unit badgeFor_jZ3TX3s$lambda$2(long $secondary, Anime $anime, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)boxScope, (String)"<this>");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_1;
            long l;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1756565849, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:87)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(StarKt.getStar((Icons.Filled)Icons.INSTANCE.getDefault()), l, String.valueOf(var2_1.getVoteAverage()), null, false, $composer, 0, 24);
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
    @FunctionKeyMeta(key=-1234740243, startOffset=3555, endOffset=3624)
    private static final Unit badgeFor_jZ3TX3s$lambda$3(long $secondary, int $episodeCount, BoxScope boxScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)boxScope, (String)"<this>");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var2_1;
            long l;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1234740243, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.badgeFor.<anonymous> (DesktopExploreScreen.kt:90)");
            }
            AnimeIconKt.AnimeIcon-8V94_ZQ(TvKt.getTv((Icons.Filled)Icons.INSTANCE.getDefault()), l, (int)var2_1 + " Capitulos", null, false, $composer, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ExploreBadge.values().length];
            try {
                nArray[ExploreBadge.Metrics.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreBadge.Views.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreBadge.Rating.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreBadge.Episodes.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreBadge.None.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

