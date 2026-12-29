package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSectionKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionActions;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionData;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.RevealWhenFocusedKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeDetailSections.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u0015\u001a)\u0010\u001a\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u001d\u001a?\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\b\b\u0002\u0010\"\u001a\u00020#H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010$\u001a/\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010(\u001a'\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u001d\u001ag\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u001c2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020 0\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u00100\u001a%\u0010:\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010=\u001a\u00020\u000fH\u0001b\u0002\b\u0016¢\u0006\u0002\u0010>\"\u0016\u00101\u001a\u000202X\u0080\u0004¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104\"\u000e\u00106\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006@²\u0006\n\u0010A\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"EpisodesBlock", "", "bodyReady", "", "data", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;", "browser", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "page", "selection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "toolbarFocus", "", "focusedIndex", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "onColumns", "Lkotlin/Function1;", "(ZLcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "Synopsis", "overview", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HeroInfoCard", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DetailItem", "label", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "DetailLabel", "text", "DesktopAnimeSection", "title", "animes", "onFocusIndex", "onClick", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EPISODES_PLACEHOLDER_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getEPISODES_PLACEHOLDER_HEIGHT", "()F", "F", "DEFAULT_COLUMNS", "NO_HERO_FOCUS", "SYNOPSIS_COLLAPSE_LENGTH", "SYNOPSIS_LINES", "rememberDeferredReady", "key", "", "frames", "(Ljava/lang/Object;ILandroidx/compose/runtime/Composer;II)Z", "REVEAL_MARGIN_DP", "KawaiiAnimesKMP:composeApp", "expanded", "ready"})
@SourceDebugExtension({"SMAP\nAnimeDetailSections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,237:1\n1#2:238\n1#2:338\n1047#3,6:239\n1047#3,6:279\n1047#3,3:324\n1050#3,3:341\n1047#3,6:467\n1047#3,6:508\n1047#3,6:518\n1047#3,6:524\n142#4:245\n142#4:289\n142#4:290\n142#4:291\n142#4:292\n142#4:344\n142#4:379\n142#4:413\n142#4:427\n142#4:466\n142#4:505\n142#4:506\n142#4:507\n142#4:549\n87#5:246\n83#5,10:247\n94#5:288\n87#5:293\n85#5,8:294\n87#5:345\n83#5,10:346\n94#5:422\n94#5:426\n87#5:428\n83#5,10:429\n94#5:464\n87#5:473\n84#5,9:474\n94#5:517\n81#6,6:257\n88#6,6:272\n96#6:287\n81#6,6:302\n88#6,6:317\n81#6,6:356\n88#6,6:371\n81#6,6:391\n88#6,6:406\n96#6:416\n96#6:421\n96#6:425\n81#6,6:439\n88#6,6:454\n96#6:463\n81#6,6:483\n88#6,6:498\n96#6:516\n402#7,9:263\n411#7:278\n412#7,2:285\n402#7,9:308\n411#7:323\n402#7,9:362\n411#7:377\n402#7,9:397\n411#7:412\n412#7,2:414\n412#7,2:419\n412#7,2:423\n402#7,9:445\n411#7,3:460\n402#7,9:489\n411#7:504\n412#7,2:514\n1801#8,10:327\n2199#8:337\n2200#8:339\n1811#8:340\n2199#8:378\n2200#8:418\n99#9:380\n95#9,10:381\n106#9:417\n75#10:465\n85#11:530\n117#11,2:531\n85#11:533\n117#11,2:534\n205#12,13:536\n*S KotlinDebug\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt\n*L\n148#1:338\n97#1:239,6\n115#1:279,6\n148#1:324,3\n148#1:341,3\n186#1:467,6\n201#1:508,6\n226#1:518,6\n227#1:524,6\n99#1:245\n127#1:289\n133#1:290\n134#1:291\n135#1:292\n150#1:344\n153#1:379\n154#1:413\n165#1:427\n185#1:466\n195#1:505\n199#1:506\n200#1:507\n218#1:549\n99#1:246\n99#1:247,10\n99#1:288\n128#1:293\n128#1:294,8\n150#1:345\n150#1:346,10\n150#1:422\n128#1:426\n165#1:428\n165#1:429,10\n165#1:464\n189#1:473\n189#1:474,9\n189#1:517\n99#1:257,6\n99#1:272,6\n99#1:287\n128#1:302,6\n128#1:317,6\n150#1:356,6\n150#1:371,6\n153#1:391,6\n153#1:406,6\n153#1:416\n150#1:421\n128#1:425\n165#1:439,6\n165#1:454,6\n165#1:463\n189#1:483,6\n189#1:498,6\n189#1:516\n99#1:263,9\n99#1:278\n99#1:285,2\n128#1:308,9\n128#1:323\n150#1:362,9\n150#1:377\n153#1:397,9\n153#1:412\n153#1:414,2\n150#1:419,2\n128#1:423,2\n165#1:445,9\n165#1:460,3\n189#1:489,9\n189#1:504\n189#1:514,2\n148#1:327,10\n148#1:337\n148#1:339\n148#1:340\n152#1:378\n152#1:418\n153#1:380\n153#1:381,10\n153#1:417\n185#1:465\n97#1:530\n97#1:531,2\n226#1:533\n226#1:534,2\n202#1:536,13\n*E\n"})
public final class AnimeDetailSectionsKt {
    private static final float EPISODES_PLACEHOLDER_HEIGHT = Dp.constructor-impl(320.0f);
    private static int DEFAULT_COLUMNS = 6;
    private static int NO_HERO_FOCUS = -1;
    private static int SYNOPSIS_COLLAPSE_LENGTH = 420;
    private static int SYNOPSIS_LINES = 5;
    private static final int REVEAL_MARGIN_DP = 24;

    private static final Unit EpisodesBlock$lambda$0(boolean $bodyReady, EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, int $$changed, Composer $composer, int $force) {
        EpisodesBlock($bodyReady, $data, $browser, $ordered, $page, $selection, $toolbarFocus, $focusedIndex, $actions, $onColumns, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesBlock$lambda$2(boolean $bodyReady, EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, int $$changed, Composer $composer, int $force) {
        EpisodesBlock($bodyReady, $data, $browser, $ordered, $page, $selection, $toolbarFocus, $focusedIndex, $actions, $onColumns, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Synopsis$lambda$1(String $overview, int $$changed, Composer $composer, int $force) {
        Synopsis($overview, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Synopsis$lambda$6(String $overview, int $$changed, Composer $composer, int $force) {
        Synopsis($overview, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit HeroInfoCard$lambda$1(Anime $anime, List $languages, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        HeroInfoCard($anime, $languages, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DetailItem$lambda$1(String $label, String $value, int $$changed, Composer $composer, int $force) {
        DetailItem($label, $value, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DetailLabel$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
        DetailLabel($text, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopAnimeSection$lambda$3(String $title, List $animes, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, int $$changed, Composer $composer, int $force) {
        DesktopAnimeSection($title, $animes, $focusedIndex, $onFocusIndex, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 733087135, startOffset = 2865, endOffset = 3908)
    @Composable
    public static final void EpisodesBlock(boolean bodyReady, EpisodeSectionData data, EpisodeBrowserState browser, List<Episode> list, List<Episode> list2, EpisodeSelection selection, Integer toolbarFocus, Integer focusedIndex, EpisodeSectionActions actions, Function1<? super Integer, Unit> function1, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(list, "ordered");
        Intrinsics.checkNotNullParameter(list2, "page");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(function1, "onColumns");
        Composer $composer2 = $composer.startRestartGroup(733087135);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(bodyReady) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(data) : $composer2.changedInstance(data) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(browser) : $composer2.changedInstance(browser) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(list2) : $composer2.changedInstance(list2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= ($changed & User32.WS_THICKFRAME) == 0 ? $composer2.changed(selection) : $composer2.changedInstance(selection) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(toolbarFocus) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= ($changed & 134217728) == 0 ? $composer2.changed(actions) : $composer2.changedInstance(actions) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 536870912 : 268435456;
        }
        if (!$composer2.shouldExecute(($dirty & 306783379) != 306783378, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(733087135, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.EpisodesBlock (AnimeDetailSections.kt:68)");
            }
            if (data.getEpisodes().isEmpty()) {
                $composer2.startReplaceGroup(-509513677);
                TextKt.Text-Nvy7gAk("No hay episodios disponibles.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 390, 0, 131066);
                $composer2.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return EpisodesBlock$lambda$0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-509313789);
            $composer2.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility(bodyReady, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(280, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(491148743, true, (v9, v10, v11) -> {
                return EpisodesBlock$lambda$1(r7, r8, r9, r10, r11, r12, r13, r14, r15, v9, v10, v11);
            }, $composer2, 54), $composer2, 196992 | (14 & $dirty), 26);
            if (bodyReady) {
                $composer2.startReplaceGroup(-508828701);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(122131891);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, EPISODES_PLACEHOLDER_HEIGHT), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v11, v12) -> {
                return EpisodesBlock$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 491148743, startOffset = 3490, endOffset = 3833)
    @Composable
    private static final Unit EpisodesBlock$lambda$1(EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(491148743, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.EpisodesBlock.<anonymous> (AnimeDetailSections.kt:78)");
            }
            int i = EpisodeSectionData.$stable;
            int i2 = EpisodeBrowserState.$stable;
            int i3 = i | (EpisodeSelection.$stable << 12);
            int i4 = EpisodeSectionActions.$stable;
            DesktopEpisodeSectionKt.DesktopEpisodeSection($data, $browser, $ordered, $page, $selection, $toolbarFocus, $focusedIndex, $actions, $onColumns, null, $composer, i3, 512);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1931160174, startOffset = 3931, endOffset = 5091)
    @Composable
    public static final void Synopsis(String overview, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(1931160174);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(overview) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1931160174, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.Synopsis (AnimeDetailSections.kt:94)");
            }
            if (overview != null) {
                String str = !StringsKt.isBlank(overview) ? overview : null;
                if (str != null) {
                    String text = str;
                    boolean invalid$iv = $composer2.changed(text);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    MutableState expanded$delegate = (MutableState) obj;
                    boolean z = text.length() > 420;
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier$iv = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                    TextKt.Text-Nvy7gAk("SINOPSIS", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium();
                    TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(23), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, (Synopsis$lambda$3(expanded$delegate) || !z) ? Integer.MAX_VALUE : 5, 0, (Function1) null, bodyMedium, $composer2, 384, 432, 108538);
                    if (z) {
                        $composer2.startReplaceGroup(1310121358);
                        String str2 = Synopsis$lambda$3(expanded$delegate) ? "Mostrar menos" : "Leer más";
                        long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                        long sp = TextUnitKt.getSp(13);
                        FontWeight bold = FontWeight.Companion.getBold();
                        Modifier modifier = Modifier.Companion;
                        Object it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                            modifier = modifier;
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
                        Indication indication = null;
                        boolean z2 = false;
                        String str3 = null;
                        Role role = null;
                        boolean invalid$iv2 = $composer2.changed(expanded$delegate);
                        Object it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                            Modifier modifier2 = modifier;
                            Object value$iv3 = () -> {
                                return Synopsis$lambda$5$1$0(r0);
                            };
                            modifier = modifier2;
                            mutableInteractionSource = mutableInteractionSource;
                            indication = null;
                            z2 = false;
                            str3 = null;
                            role = null;
                            $composer2.updateRememberedValue(value$iv3);
                            obj3 = value$iv3;
                        } else {
                            obj3 = it$iv3;
                        }
                        TextKt.Text-Nvy7gAk(str2, ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, indication, z2, str3, role, (Function0) obj3, 28, (Object) null), j, (TextAutoSize) null, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 0, 262056);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1310496458);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                    return Synopsis$lambda$1(r1, r2, v2, v3);
                });
                return;
            }
            return;
        }
        $composer2.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v2, v3) -> {
                return Synopsis$lambda$6(r1, r2, v2, v3);
            });
        }
    }

    private static final boolean Synopsis$lambda$3(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void Synopsis$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:103:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:109:0x041a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0445  */
    /* JADX WARN: Code duplicated, block: B:120:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:121:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:123:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0524  */
    /* JADX WARN: Code duplicated, block: B:128:0x0538  */
    /* JADX WARN: Code duplicated, block: B:129:0x0544  */
    /* JADX WARN: Code duplicated, block: B:133:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:135:0x0651  */
    /* JADX WARN: Code duplicated, block: B:138:0x0665  */
    /* JADX WARN: Code duplicated, block: B:139:0x0671  */
    /* JADX WARN: Code duplicated, block: B:142:0x073a  */
    /* JADX WARN: Code duplicated, block: B:146:0x075a  */
    /* JADX WARN: Code duplicated, block: B:149:0x076a  */
    /* JADX WARN: Code duplicated, block: B:152:0x077d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0268  */
    /* JADX WARN: Code duplicated, block: B:55:0x0277  */
    /* JADX WARN: Code duplicated, block: B:56:0x027b  */
    /* JADX WARN: Code duplicated, block: B:58:0x027f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0284  */
    /* JADX WARN: Code duplicated, block: B:60:0x0288  */
    /* JADX WARN: Code duplicated, block: B:63:0x0290  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:78:0x030d  */
    /* JADX WARN: Code duplicated, block: B:81:0x033c  */
    /* JADX WARN: Code duplicated, block: B:83:0x034b  */
    /* JADX WARN: Code duplicated, block: B:84:0x034f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0353  */
    /* JADX WARN: Code duplicated, block: B:87:0x0358  */
    /* JADX WARN: Code duplicated, block: B:88:0x035c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0364  */
    /* JADX WARN: Code duplicated, block: B:92:0x0377  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ca  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -987615366, startOffset = 5114, endOffset = 6881)
    @Composable
    public static final void HeroInfoCard(Anime anime, List<String> list, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        String aired;
        String str;
        String it;
        String season;
        String str2;
        String it2;
        String rating;
        String str3;
        String it3;
        boolean z2;
        boolean invalid$iv;
        Collection destination$iv$iv;
        Object obj;
        AnimeLanguage animeLanguageFromCode;
        List<AnimeLanguage> available;
        boolean z3;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        boolean z4;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Intrinsics.checkNotNullParameter(list, "languages");
        Composer $composer2 = $composer.startRestartGroup(-987615366);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-987615366, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroInfoCard (AnimeDetailSections.kt:125)");
                }
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f));
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), shape), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape), Dp.constructor-impl(22.0f), Dp.constructor-impl(20.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("DETALLES", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
                aired = anime.getAired();
                if (aired != null) {
                    if (StringsKt.isBlank(aired)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        str = aired;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                it = str;
                if (str == null) {
                    $composer2.startReplaceGroup(1333079504);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1333079505);
                    DetailItem("Estreno", it, $composer2, 6);
                    Unit unit = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                season = anime.getSeason();
                if (season != null) {
                    if (StringsKt.isBlank(season)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        str2 = season;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                it2 = str2;
                if (str2 == null) {
                    $composer2.startReplaceGroup(1333162894);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1333162895);
                    DetailItem("Temporada", it2, $composer2, 6);
                    Unit unit3 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                rating = anime.getRating();
                if (rating != null) {
                    if (StringsKt.isBlank(rating)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        str3 = rating;
                    } else {
                        str3 = null;
                    }
                } else {
                    str3 = null;
                }
                it3 = str3;
                if (str3 == null) {
                    $composer2.startReplaceGroup(1333248330);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1333248331);
                    DetailItem("Clasificación", it3, $composer2, 6);
                    Unit unit5 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                if (anime.getViews() > 0) {
                    $composer2.startReplaceGroup(458652231);
                    DetailItem("Vistas", FormatUtilsKt.compactDecimalFormat(anime.getViews()), $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1333370130);
                    $composer2.endReplaceGroup();
                }
                if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changed(list))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    List<String> $this$mapNotNullTo$iv$iv = list;
                    destination$iv$iv = new ArrayList();
                    for (String it4 : $this$mapNotNullTo$iv$iv) {
                        AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(it4);
                        if (animeLanguageFromCode != null) {
                            destination$iv$iv.add(animeLanguageFromCode);
                        }
                    }
                    Object value$iv = (List) destination$iv$iv;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                available = (List) obj;
                if (available.isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    $composer2.startReplaceGroup(1333523859);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier$iv2 = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    DetailLabel("Idiomas", $composer2, 6);
                    $composer2.startReplaceGroup(521772085);
                    for (AnimeLanguage language : available) {
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                        Modifier modifier$iv3 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(language, null, Dp.constructor-impl(22.0f), Dp.constructor-impl(15.0f), Dp.constructor-impl(3.0f), $composer2, 28032, 2);
                        TextKt.Text-Nvy7gAk(language.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                        $composer2.endNode();
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1334076434);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return HeroInfoCard$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987615366, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.HeroInfoCard (AnimeDetailSections.kt:125)");
            }
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f));
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), shape2), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape2), Dp.constructor-impl(22.0f), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("DETALLES", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.4d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261126, 0, 261802);
            aired = anime.getAired();
            if (aired != null) {
                if (StringsKt.isBlank(aired)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    str = aired;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            it = str;
            if (str == null) {
                $composer2.startReplaceGroup(1333079504);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333079505);
                DetailItem("Estreno", it, $composer2, 6);
                Unit unit7 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            season = anime.getSeason();
            if (season != null) {
                if (StringsKt.isBlank(season)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str2 = season;
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            it2 = str2;
            if (str2 == null) {
                $composer2.startReplaceGroup(1333162894);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333162895);
                DetailItem("Temporada", it2, $composer2, 6);
                Unit unit9 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit10 = Unit.INSTANCE;
            }
            rating = anime.getRating();
            if (rating != null) {
                if (StringsKt.isBlank(rating)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    str3 = rating;
                } else {
                    str3 = null;
                }
            } else {
                str3 = null;
            }
            it3 = str3;
            if (str3 == null) {
                $composer2.startReplaceGroup(1333248330);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333248331);
                DetailItem("Clasificación", it3, $composer2, 6);
                Unit unit11 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit12 = Unit.INSTANCE;
            }
            if (anime.getViews() > 0) {
                $composer2.startReplaceGroup(458652231);
                DetailItem("Vistas", FormatUtilsKt.compactDecimalFormat(anime.getViews()), $composer2, 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333370130);
                $composer2.endReplaceGroup();
            }
            if (($dirty & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = z2;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv) {
                List<String> $this$mapNotNullTo$iv$iv2 = list;
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(it4);
                    if (animeLanguageFromCode != null) {
                        destination$iv$iv.add(animeLanguageFromCode);
                    }
                }
                Object value$iv2 = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                List<String> $this$mapNotNullTo$iv$iv3 = list;
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(it4);
                    if (animeLanguageFromCode != null) {
                        destination$iv$iv.add(animeLanguageFromCode);
                    }
                }
                Object value$iv3 = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            available = (List) obj;
            if (available.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(1333523859);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier$iv5 = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                DetailLabel("Idiomas", $composer2, 6);
                $composer2.startReplaceGroup(521772085);
                while (r0.hasNext()) {
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                    Modifier modifier$iv6 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(language, null, Dp.constructor-impl(22.0f), Dp.constructor-impl(15.0f), Dp.constructor-impl(3.0f), $composer2, 28032, 2);
                    TextKt.Text-Nvy7gAk(language.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                    $composer2.endNode();
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1334076434);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return HeroInfoCard$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 77741839, startOffset = 6904, endOffset = 7146)
    @Composable
    private static void DetailItem(String label, String value, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Composer $composer2 = $composer.startRestartGroup(77741839);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77741839, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailItem (AnimeDetailSections.kt:163)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            DetailLabel(label, $composer2, 14 & $dirty);
            TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DetailItem$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -95965599, startOffset = 7169, endOffset = 7282)
    @Composable
    private static void DetailLabel(String text, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(-95965599);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-95965599, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DetailLabel (AnimeDetailSections.kt:171)");
            }
            TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return DetailLabel$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -332367816, startOffset = 7305, endOffset = 8778)
    @Composable
    public static final void DesktopAnimeSection(String title, List<Anime> list, Integer focusedIndex, Function1<? super Integer, Unit> function1, Function1<? super Anime, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(function1, "onFocusIndex");
        Intrinsics.checkNotNullParameter(function2, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-332367816);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332367816, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopAnimeSection (AnimeDetailSections.kt:182)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            float margin = ((Density) $composer2.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(24.0f));
            Object it$iv = focusedIndex;
            boolean invalid$iv = (($dirty & 896) == 256) | $composer2.changed(listState);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new AnimeDetailSectionsKt$DesktopAnimeSection$1$1(focusedIndex, listState, null);
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv2;
            }
            EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer2, 14 & ($dirty >> 6));
            Modifier modifier$iv = RevealWhenFocusedKt.revealWhenFocused(Modifier.Companion, focusedIndex != null, margin);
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
            TextKt.Text-Nvy7gAk(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 1573296 | (14 & $dirty), 0, 131000);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier = null;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4(Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f));
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv2 = (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(list))) | (($dirty & 896) == 256) | (($dirty & 7168) == 2048) | (($dirty & 57344) == 16384);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v4) -> {
                    return DesktopAnimeSection$lambda$2$0$0(r0, r1, r2, r3, v4);
                };
                modifier = null;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24576, 0, 1001);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DesktopAnimeSection$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Object DesktopAnimeSection$lambda$2$0$0$0(int i, Anime a) {
        Intrinsics.checkNotNullParameter(a, "a");
        return Integer.valueOf(a.getId());
    }

    private static final Unit DesktopAnimeSection$lambda$2$0$0(final List $animes, final Integer $focusedIndex, final Function1 $onFocusIndex, final Function1 $onClick, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function2 key$iv = (v0, v1) -> {
            return DesktopAnimeSection$lambda$2$0$0$0(v0, v1);
        };
        $this$LazyRow.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailSectionsKt$DesktopAnimeSection$lambda$2$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $animes.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailSectionsKt$DesktopAnimeSection$lambda$2$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                $animes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $animes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailSectionsKt$DesktopAnimeSection$lambda$2$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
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
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                }
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(-1230401747);
                ProvidableCompositionLocal<Boolean> localCardFocused = CardFocusKt.getLocalCardFocused();
                Integer num = $focusedIndex;
                CompositionLocalKt.CompositionLocalProvider(localCardFocused.provides(Boolean.valueOf(num != null && num.intValue() == it)), ComposableLambdaKt.rememberComposableLambda(1548792009, true, new AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1(anime, $onFocusIndex, it, $onClick), $composer, 54), $composer, 48 | ProvidedValue.$stable);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    Anime anime = (Anime) $animes.get(iIntValue);
                    composer.startReplaceGroup(-1230401747);
                    ProvidableCompositionLocal<Boolean> localCardFocused = CardFocusKt.getLocalCardFocused();
                    Integer num = $focusedIndex;
                    CompositionLocalKt.CompositionLocalProvider(localCardFocused.provides(Boolean.valueOf(num != null && num.intValue() == iIntValue)), ComposableLambdaKt.rememberComposableLambda(1548792009, true, new AnimeDetailSectionsKt$DesktopAnimeSection$2$1$1$2$1(anime, $onFocusIndex, iIntValue, $onClick), composer, 54), composer, 48 | ProvidedValue.$stable);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static float getEPISODES_PLACEHOLDER_HEIGHT() {
        return EPISODES_PLACEHOLDER_HEIGHT;
    }

    @FunctionKeyMeta(key = -955768121, startOffset = 9017, endOffset = 9301)
    @Composable
    private static boolean rememberDeferredReady(Object key, int frames, Composer $composer, int $changed, int i) {
        Object obj;
        Object obj2;
        if ((i & 2) != 0) {
            frames = 2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-955768121, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.rememberDeferredReady (AnimeDetailSections.kt:224)");
        }
        boolean invalid$iv = $composer.changed(key);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        State state = (MutableState) obj;
        Object obj3 = key;
        boolean invalid$iv2 = $composer.changedInstance(key) | (((($changed & 112) ^ 48) > 32 && $composer.changed(frames)) || ($changed & 48) == 32) | $composer.changed(state);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (Function2) new AnimeDetailSectionsKt$rememberDeferredReady$1$1(key, frames, state, null);
            obj3 = obj3;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        EffectsKt.LaunchedEffect(obj3, (Function2) obj2, $composer, 14 & $changed);
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final void rememberDeferredReady$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit Synopsis$lambda$5$1$0(MutableState $expanded$delegate) {
        $expanded$delegate.setValue(Boolean.valueOf(!Synopsis$lambda$3($expanded$delegate)));
        return Unit.INSTANCE;
    }
}
