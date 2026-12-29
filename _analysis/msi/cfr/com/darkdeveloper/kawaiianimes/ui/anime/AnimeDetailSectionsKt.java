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
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MonotonicFrameClockKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidedValue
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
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
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\u001a)\u0010\u001a\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u001d\u001a?\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\b\b\u0002\u0010\"\u001a\u00020#H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010$\u001a/\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010(\u001a'\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u001cH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u001d\u001ag\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u001c2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020 0\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u00100\u001a%\u0010:\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010=\u001a\u00020\u000fH\u0001b\u0002\b\u0016\u00a2\u0006\u0002\u0010>\"\u0016\u00101\u001a\u000202X\u0080\u0004\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104\"\u000e\u00106\u001a\u00020\u000fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u000fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u000fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u000fX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u000fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006@\u00b2\u0006\n\u0010A\u001a\u00020\u0003X\u008a\u008e\u0002\u00b2\u0006\n\u0010B\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2={"EpisodesBlock", "", "bodyReady", "", "data", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;", "browser", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "page", "selection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "toolbarFocus", "", "focusedIndex", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "onColumns", "Lkotlin/Function1;", "(ZLcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "Synopsis", "overview", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HeroInfoCard", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "languages", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DetailItem", "label", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "DetailLabel", "text", "DesktopAnimeSection", "title", "animes", "onFocusIndex", "onClick", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EPISODES_PLACEHOLDER_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getEPISODES_PLACEHOLDER_HEIGHT", "()F", "F", "DEFAULT_COLUMNS", "NO_HERO_FOCUS", "SYNOPSIS_COLLAPSE_LENGTH", "SYNOPSIS_LINES", "rememberDeferredReady", "key", "", "frames", "(Ljava/lang/Object;ILandroidx/compose/runtime/Composer;II)Z", "REVEAL_MARGIN_DP", "KawaiiAnimesKMP:composeApp", "expanded", "ready"})
@SourceDebugExtension(value={"SMAP\nAnimeDetailSections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,237:1\n1#2:238\n1#2:338\n1047#3,6:239\n1047#3,6:279\n1047#3,3:324\n1050#3,3:341\n1047#3,6:467\n1047#3,6:508\n1047#3,6:518\n1047#3,6:524\n142#4:245\n142#4:289\n142#4:290\n142#4:291\n142#4:292\n142#4:344\n142#4:379\n142#4:413\n142#4:427\n142#4:466\n142#4:505\n142#4:506\n142#4:507\n142#4:549\n87#5:246\n83#5,10:247\n94#5:288\n87#5:293\n85#5,8:294\n87#5:345\n83#5,10:346\n94#5:422\n94#5:426\n87#5:428\n83#5,10:429\n94#5:464\n87#5:473\n84#5,9:474\n94#5:517\n81#6,6:257\n88#6,6:272\n96#6:287\n81#6,6:302\n88#6,6:317\n81#6,6:356\n88#6,6:371\n81#6,6:391\n88#6,6:406\n96#6:416\n96#6:421\n96#6:425\n81#6,6:439\n88#6,6:454\n96#6:463\n81#6,6:483\n88#6,6:498\n96#6:516\n402#7,9:263\n411#7:278\n412#7,2:285\n402#7,9:308\n411#7:323\n402#7,9:362\n411#7:377\n402#7,9:397\n411#7:412\n412#7,2:414\n412#7,2:419\n412#7,2:423\n402#7,9:445\n411#7,3:460\n402#7,9:489\n411#7:504\n412#7,2:514\n1801#8,10:327\n2199#8:337\n2200#8:339\n1811#8:340\n2199#8:378\n2200#8:418\n99#9:380\n95#9,10:381\n106#9:417\n75#10:465\n85#11:530\n117#11,2:531\n85#11:533\n117#11,2:534\n205#12,13:536\n*S KotlinDebug\n*F\n+ 1 AnimeDetailSections.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailSectionsKt\n*L\n148#1:338\n97#1:239,6\n115#1:279,6\n148#1:324,3\n148#1:341,3\n186#1:467,6\n201#1:508,6\n226#1:518,6\n227#1:524,6\n99#1:245\n127#1:289\n133#1:290\n134#1:291\n135#1:292\n150#1:344\n153#1:379\n154#1:413\n165#1:427\n185#1:466\n195#1:505\n199#1:506\n200#1:507\n218#1:549\n99#1:246\n99#1:247,10\n99#1:288\n128#1:293\n128#1:294,8\n150#1:345\n150#1:346,10\n150#1:422\n128#1:426\n165#1:428\n165#1:429,10\n165#1:464\n189#1:473\n189#1:474,9\n189#1:517\n99#1:257,6\n99#1:272,6\n99#1:287\n128#1:302,6\n128#1:317,6\n150#1:356,6\n150#1:371,6\n153#1:391,6\n153#1:406,6\n153#1:416\n150#1:421\n128#1:425\n165#1:439,6\n165#1:454,6\n165#1:463\n189#1:483,6\n189#1:498,6\n189#1:516\n99#1:263,9\n99#1:278\n99#1:285,2\n128#1:308,9\n128#1:323\n150#1:362,9\n150#1:377\n153#1:397,9\n153#1:412\n153#1:414,2\n150#1:419,2\n128#1:423,2\n165#1:445,9\n165#1:460,3\n189#1:489,9\n189#1:504\n189#1:514,2\n148#1:327,10\n148#1:337\n148#1:339\n148#1:340\n152#1:378\n152#1:418\n153#1:380\n153#1:381,10\n153#1:417\n185#1:465\n97#1:530\n97#1:531,2\n226#1:533\n226#1:534,2\n202#1:536,13\n*E\n"})
public final class AnimeDetailSectionsKt {
    private static final float EPISODES_PLACEHOLDER_HEIGHT = Dp.constructor-impl((float)320.0f);
    private static int DEFAULT_COLUMNS = 6;
    private static int NO_HERO_FOCUS = -1;
    private static int SYNOPSIS_COLLAPSE_LENGTH = 420;
    private static int SYNOPSIS_LINES = 5;
    private static final int REVEAL_MARGIN_DP = 24;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=733087135, startOffset=2865, endOffset=3908)
    public static final void EpisodesBlock(boolean bodyReady, EpisodeSectionData data, EpisodeBrowserState browser, List<Episode> ordered, List<Episode> page, EpisodeSelection selection, Integer toolbarFocus, Integer focusedIndex, EpisodeSectionActions actions2, Function1<? super Integer, Unit> onColumns, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)browser, (String)"browser");
        Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
        Intrinsics.checkNotNullParameter(page, (String)"page");
        Intrinsics.checkNotNullParameter((Object)selection, (String)"selection");
        Intrinsics.checkNotNullParameter((Object)actions2, (String)"actions");
        Intrinsics.checkNotNullParameter(onColumns, (String)"onColumns");
        $composer = $composer.startRestartGroup(733087135);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed(bodyReady) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= (($changed & 0x40) == 0 ? $composer.changed((Object)data) : $composer.changedInstance((Object)data)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty2 |= (($changed & 0x200) == 0 ? $composer.changed((Object)browser) : $composer.changedInstance((Object)browser)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty2 |= (($changed & 0x1000) == 0 ? $composer.changed(ordered) : $composer.changedInstance(ordered)) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty2 |= (($changed & 0x8000) == 0 ? $composer.changed(page) : $composer.changedInstance(page)) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty2 |= (($changed & 0x40000) == 0 ? $composer.changed((Object)selection) : $composer.changedInstance((Object)selection)) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty2 |= $composer.changed((Object)toolbarFocus) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty2 |= $composer.changed((Object)focusedIndex) ? 0x800000 : 0x400000;
        }
        if (($changed & 0x6000000) == 0) {
            $dirty2 |= (($changed & 0x8000000) == 0 ? $composer.changed((Object)actions2) : $composer.changedInstance((Object)actions2)) ? 0x4000000 : 0x2000000;
        }
        if (($changed & 0x30000000) == 0) {
            $dirty2 |= $composer.changedInstance(onColumns) ? 0x20000000 : 0x10000000;
        }
        if ($composer.shouldExecute(($dirty2 & 0x12492493) != 306783378, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)733087135, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.EpisodesBlock (AnimeDetailSections.kt:68)");
            }
            if (data.getEpisodes().isEmpty()) {
                $composer.startReplaceGroup(-509513677);
                TextStyle $dirty2 = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                TextKt.Text-Nvy7gAk((String)"No hay episodios disponibles.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$dirty2, (Composer)$composer, (int)390, (int)0, (int)131066);
                $composer.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.EpisodesBlock$lambda$0(bodyReady, data, browser, ordered, page, selection, toolbarFocus, focusedIndex, actions2, onColumns, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            $composer.startReplaceGroup(-509313789);
            $composer.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility((boolean)bodyReady, null, (EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)280, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)491148743, (boolean)true, (arg_0, arg_1, arg_2) -> AnimeDetailSectionsKt.EpisodesBlock$lambda$1(data, browser, ordered, page, selection, toolbarFocus, focusedIndex, actions2, onColumns, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30180 | 0xE & $dirty2), (int)26);
            if (!bodyReady) {
                $composer.startReplaceGroup(122131891);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)EPISODES_PLACEHOLDER_HEIGHT), (Composer)$composer, (int)6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-508828701);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.EpisodesBlock$lambda$2(bl, (EpisodeSectionData)var1_1, (EpisodeBrowserState)var2_2, (List)var3_3, page, selection, toolbarFocus, focusedIndex, actions2, onColumns, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1931160174, startOffset=3931, endOffset=5091)
    public static final void Synopsis(String overview, Composer $composer, int $changed) {
        void var1_1;
        block23: {
            block20: {
                void $composer2;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void verticalArrangement$iv;
                Object object;
                MutableState value$iv;
                void $this$cache$iv;
                String string2;
                String string3;
                String string4;
                block22: {
                    block21: {
                        $composer = $composer.startRestartGroup(1931160174);
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed((Object)overview) ? 4 : 2;
                        }
                        if (!$composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) break block20;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)1931160174, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.Synopsis (AnimeDetailSections.kt:94)");
                        }
                        if ((string4 = overview) == null) break block21;
                        string3 = string4;
                        string2 = string4;
                        if ((string4 = !StringsKt.isBlank((CharSequence)string4) ? string3 : null) != null) break block22;
                    }
                    ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                    if (scopeUpdateScope != null) {
                        scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.Synopsis$lambda$1(overview, $changed, arg_0, arg_1));
                        return;
                    }
                    return;
                }
                String text = string4;
                string2 = $composer;
                boolean invalid$iv22 = $composer.changed((Object)text);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                string3 = (MutableState)object;
                MutableState expanded$delegate = string3;
                boolean bl = text.length() > 420;
                Arrangement.Vertical invalid$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                Composer $composer$iv = $composer;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
                Composer $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv22 = $composer$iv$iv.getCurrentCompositionLocalMap();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv22, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Composer $composer$iv2 = $composer$iv$iv$iv;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)"SINOPSIS", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.6), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
                Object object2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.82f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                long l2 = TextUnitKt.getSp((int)23);
                int n = AnimeDetailSectionsKt.Synopsis$lambda$3((MutableState<Boolean>)expanded$delegate) || !bl ? Integer.MAX_VALUE : 5;
                int localMap$iv$iv22 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text-Nvy7gAk((String)text, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)l2, (int)localMap$iv$iv22, (boolean)false, (int)n, (int)0, null, (TextStyle)object2, (Composer)$composer2, (int)384, (int)432, (int)108538);
                if (bl) {
                    Object object3;
                    Function0 function02;
                    Object object4;
                    $composer2.startReplaceGroup(1310121358);
                    object2 = AnimeDetailSectionsKt.Synopsis$lambda$3((MutableState<Boolean>)expanded$delegate) ? "Mostrar menos" : "Leer m\u00e1s";
                    l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU();
                    l2 = TextUnitKt.getSp((int)13);
                    FontWeight fontWeight = FontWeight.Companion.getBold();
                    Modifier modifier = (Modifier)Modifier.Companion;
                    MutableInteractionSource $this$cache$iv2 = $composer2;
                    Object it$iv2 = $this$cache$iv2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        modifier = bl = modifier;
                        MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                        $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                        object4 = value$iv2;
                    } else {
                        object4 = it$iv2;
                    }
                    Object object5 = $this$cache$iv2 = (MutableInteractionSource)object4;
                    Object v6 = null;
                    boolean bl2 = false;
                    Object v8 = null;
                    Object v9 = null;
                    $this$cache$iv2 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)expanded$delegate);
                    it$iv2 = $this$cache$iv2.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        it$iv2 = object5;
                        Modifier modifier2 = modifier;
                        expanded$delegate = () -> AnimeDetailSectionsKt.Synopsis$lambda$5$1$0(expanded$delegate);
                        modifier = modifier2;
                        object5 = it$iv2;
                        v6 = null;
                        bl2 = false;
                        v8 = null;
                        v9 = null;
                        value$iv = expanded$delegate;
                        function02.updateRememberedValue((Object)value$iv);
                        object3 = value$iv;
                    } else {
                        object3 = it$iv2;
                    }
                    function02 = (Function0)object3;
                    Modifier modifier3 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier, (MutableInteractionSource)object5, v6, (boolean)bl2, v8, v9, (Function0)function02, (int)28, null);
                    TextKt.Text-Nvy7gAk((String)object2, (Modifier)modifier3, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)0, (int)262056);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1310496458);
                    $composer2.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block23;
            }
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string5;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.Synopsis$lambda$6(string5, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-987615366, startOffset=5114, endOffset=6881)
    public static final void HeroInfoCard(Anime anime, List<String> languages, Modifier modifier, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block44: {
            int n2;
            int n3;
            block43: {
                block42: {
                    Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                    Intrinsics.checkNotNullParameter(languages, (String)"languages");
                    $composer = $composer.startRestartGroup(-987615366);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block42;
                    n3 = $dirty;
                    n2 = 384;
                    break block43;
                }
                if (($changed & 0x180) != 0) break block44;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            List list;
            Object object;
            Arrangement.Vertical $this$cache$iv;
            Object object2;
            Object object3;
            Object it;
            String string2;
            void $composer2;
            String measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-987615366, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.HeroInfoCard (AnimeDetailSections.kt:125)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f));
            shape = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.42f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)22.0f), (float)Dp.constructor-impl((float)20.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"DETALLES", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.4), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
            String string3 = anime.getAired();
            if (string3 != null) {
                measurePolicy$iv$iv = string3;
                String compositeKeyHash$iv$iv2 = string3;
                string2 = !StringsKt.isBlank((CharSequence)string3) ? measurePolicy$iv$iv : null;
            } else {
                string2 = localMap$iv$iv = null;
            }
            if (string2 == null) {
                $composer2.startReplaceGroup(1333079504);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333079505);
                it = localMap$iv$iv;
                AnimeDetailSectionsKt.DetailItem("Estreno", (String)it, (Composer)$composer2, 6);
                $composer2.endReplaceGroup();
            }
            String string4 = anime.getSeason();
            if (string4 != null) {
                it = string4;
                String compositeKeyHash$iv$iv2 = string4;
                object3 = !StringsKt.isBlank((CharSequence)string4) ? it : null;
            } else {
                object3 = localMap$iv$iv = null;
            }
            if (object3 == null) {
                $composer2.startReplaceGroup(1333162894);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333162895);
                it = localMap$iv$iv;
                AnimeDetailSectionsKt.DetailItem("Temporada", (String)it, (Composer)$composer2, 6);
                $composer2.endReplaceGroup();
            }
            String string5 = anime.getRating();
            if (string5 != null) {
                it = string5;
                String compositeKeyHash$iv$iv2 = string5;
                object2 = !StringsKt.isBlank((CharSequence)string5) ? it : null;
            } else {
                object2 = localMap$iv$iv = null;
            }
            if (object2 == null) {
                $composer2.startReplaceGroup(1333248330);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333248331);
                it = localMap$iv$iv;
                AnimeDetailSectionsKt.DetailItem("Clasificaci\u00f3n", (String)it, (Composer)$composer2, 6);
                $composer2.endReplaceGroup();
            }
            if (anime.getViews() > 0L) {
                $composer2.startReplaceGroup(458652231);
                AnimeDetailSectionsKt.DetailItem("Vistas", FormatUtilsKt.compactDecimalFormat(anime.getViews()), (Composer)$composer2, 6);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1333370130);
                $composer2.endReplaceGroup();
            }
            it = $composer2;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changed(languages);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                Object $this$mapNotNullTo$iv$iv;
                Iterable invalid$iv2 = languages;
                it$iv = invalid$iv2;
                Collection destination$iv$iv = new ArrayList();
                $this$Layout_u24lambda_u240$iv$iv = $this$mapNotNullTo$iv$iv;
                Iterator iterator = $this$Layout_u24lambda_u240$iv$iv.iterator();
                while (iterator.hasNext()) {
                    $this$mapNotNullTo$iv$iv = object = iterator.next();
                    String it2 = (String)object;
                    if (AnimeLanguage.Companion.fromCode(it2) == null) continue;
                    destination$iv$iv.add(it$iv$iv);
                }
                List value$iv = (List)destination$iv$iv;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                list = value$iv;
            } else {
                list = it$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv = list;
            List available = $this$Layout_u24lambda_u240$iv$iv;
            if (!((Collection)$this$Layout_u24lambda_u240$iv$iv).isEmpty()) {
                void $composer3;
                void modifier$iv$iv2;
                $composer2.startReplaceGroup(1333523859);
                $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                void $composer$iv3 = $composer2;
                Modifier modifier$iv = (Modifier)Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv3, (int)6);
                horizontalAlignment$iv2 = modifier$iv;
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                object = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                measurePolicy$iv$iv = $composer$iv4;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                AnimeDetailSectionsKt.DetailLabel("Idiomas", (Composer)$composer3, 6);
                $composer3.startReplaceGroup(521772085);
                Object object4 = available;
                object4 = object4.iterator();
                while (object4.hasNext()) {
                    void $composer4;
                    void $composer$iv5;
                    void measurePolicy$iv$iv2;
                    void modifier$iv$iv3;
                    void verticalAlignment$iv;
                    void horizontalArrangement$iv;
                    available = object4.next();
                    AnimeLanguage language = (AnimeLanguage)((Object)available);
                    Alignment.Vertical compositeKeyHash$iv$iv32 = Alignment.Companion.getCenterVertically();
                    localMap$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
                    materialized$iv$iv2 = compositeKeyHash$iv$iv32;
                    void $composer$iv6 = $composer3;
                    modifier$iv = (Modifier)Modifier.Companion;
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv6, (int)54);
                    void $composer$iv$iv3 = $composer$iv6;
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                    CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                    Function0 function02 = ComposeUiNode.Companion.getConstructor();
                    void $composer$iv$iv$iv3 = $composer$iv$iv3;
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
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void var65_29 = $composer$iv5 = $composer$iv$iv$iv3;
                    RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                    LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY(language, null, Dp.constructor-impl((float)22.0f), Dp.constructor-impl((float)15.0f), Dp.constructor-impl((float)3.0f), (Composer)$composer4, 28032, 2);
                    TextKt.Text-Nvy7gAk((String)language.getDisplayName(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)1597824, (int)0, (int)262058);
                    $composer$iv$iv$iv3.endNode();
                }
                $composer3.endReplaceGroup();
                $composer$iv$iv$iv2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1334076434);
                $composer2.endReplaceGroup();
            }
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.HeroInfoCard$lambda$1(anime2, (List)var1_1, (Modifier)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=77741839, startOffset=6904, endOffset=7146)
    private static void DetailItem(String label, String value, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        $composer = $composer.startRestartGroup(77741839);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)value) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)77741839, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DetailItem (AnimeDetailSections.kt:163)");
            }
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            AnimeDetailSectionsKt.DetailLabel(label, (Composer)$composer2, 0xE & $dirty);
            TextKt.Text-Nvy7gAk((String)value, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty >> 3), (int)0, (int)262058);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.DetailItem$lambda$1(string2, (String)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-95965599, startOffset=7169, endOffset=7282)
    private static void DetailLabel(String text, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        $composer = $composer.startRestartGroup(-95965599);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)text) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-95965599, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DetailLabel (AnimeDetailSections.kt:171)");
            }
            TextKt.Text-Nvy7gAk((String)text, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)(0x6180 | 0xE & var3_3), (int)0, (int)262122);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.DetailLabel$lambda$0(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-332367816, startOffset=7305, endOffset=8778)
    public static final void DesktopAnimeSection(String title, List<Anime> animes, Integer focusedIndex, Function1<? super Integer, Unit> onFocusIndex, Function1<? super Anime, Unit> onClick, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        Intrinsics.checkNotNullParameter(onFocusIndex, (String)"onFocusIndex");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-332367816);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)title) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)focusedIndex) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onFocusIndex) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Function1 function1;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function2 function2;
            Function2 value$iv;
            void $this$cache$iv2;
            Object this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-332367816, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DesktopAnimeSection (AnimeDetailSections.kt:182)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            this_$iv = composer.consume((CompositionLocal)this_$iv);
            composer = (Density)this_$iv;
            float margin = composer.toPx-0680j_4(Dp.constructor-impl((float)24.0f));
            Object object = focusedIndex;
            composer = $composer;
            boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changed((Object)listState);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object = it$iv = object;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusedIndex, listState, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ Integer $focusedIndex;
                    private /* synthetic */ LazyListState $listState;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusedIndex = var1_1;
                        this.$listState = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void var1_2;
                                ResultKt.throwOnFailure((Object)$result);
                                Integer n = this.$focusedIndex;
                                if (n == null) break;
                                $result = n;
                                LazyListState lazyListState = this.$listState;
                                int it = ((Number)$result).intValue();
                                this.I$0 = var1_2;
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default((LazyListState)lazyListState, (int)RangesKt.coerceAtLeast((int)(it - 1), (int)0), (int)0, (Continuation)this, (int)2, null) != object) break;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                break;
                            }
                        }
                        return Unit.INSTANCE;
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = function2;
            EffectsKt.LaunchedEffect((Object)object, (Function2)value$iv, (Composer)$composer, (int)(0xE & $dirty >> 6));
            value$iv = RevealWhenFocusedKt.revealWhenFocused((Modifier)Modifier.Companion, focusedIndex != null, margin);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv4222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Composer $this$Layout_u24lambda_u240$iv$iv22 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)compositeKeyHash$iv$iv4222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            composer = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            long l = Color.Companion.getWhite-0d7_KjU();
            FontWeight compositeKeyHash$iv$iv4222 = FontWeight.Companion.getBold();
            $this$Layout_u24lambda_u240$iv$iv22 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)7, null);
            TextKt.Text-Nvy7gAk((String)title, (Modifier)$this$Layout_u24lambda_u240$iv$iv22, (long)l, null, (long)0L, null, (FontWeight)compositeKeyHash$iv$iv4222, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)composer, (Composer)$composer2, (int)(0x1801B0 | 0xE & $dirty), (int)0, (int)131000);
            composer = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            float f = Dp.constructor-impl((float)8.0f);
            float compositeKeyHash$iv$iv4222 = Dp.constructor-impl((float)8.0f);
            float $this$Layout_u24lambda_u240$iv$iv22 = Dp.constructor-impl((float)16.0f);
            float f2 = Dp.constructor-impl((float)16.0f);
            PaddingValues compositeKeyHash$iv$iv4222 = PaddingKt.PaddingValues-a9UjIt4((float)f, (float)$this$Layout_u24lambda_u240$iv$iv22, (float)compositeKeyHash$iv$iv4222, (float)f2);
            Object v2 = null;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = compositeKeyHash$iv$iv4222;
            boolean bl = false;
            Object object2 = (Arrangement.Horizontal)composer;
            Object v7 = null;
            Object v8 = null;
            boolean bl2 = false;
            Object v10 = null;
            Object v11 = null;
            compositeKeyHash$iv$iv4222 = $composer2;
            boolean invalid$iv2 = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x380) == 256 | ($dirty & 0x1C00) == 2048 | ($dirty & 0xE000) == 16384;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object2;
                PaddingValues paddingValues2 = paddingValues;
                composer = lazyListState;
                Function1 function12 = arg_0 -> AnimeDetailSectionsKt.DesktopAnimeSection$lambda$2$0$0(animes, focusedIndex, onFocusIndex, onClick, arg_0);
                v2 = null;
                lazyListState = composer;
                paddingValues = paddingValues2;
                bl = false;
                object2 = it$iv2;
                v7 = null;
                v8 = null;
                bl2 = false;
                v10 = null;
                v11 = null;
                Function1 value$iv2 = function12;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                function1 = value$iv2;
            } else {
                void var7_8;
                function1 = var7_8;
            }
            Function1 function13 = function1;
            LazyDslKt.LazyRow(v2, (LazyListState)lazyListState, (PaddingValues)paddingValues, (boolean)bl, (Arrangement.Horizontal)object2, v7, v8, (boolean)bl2, v10, v11, (Function1)function13, (Composer)$composer2, (int)24576, (int)0, (int)1001);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeDetailSectionsKt.DesktopAnimeSection$lambda$3(string2, (List)var1_1, (Integer)var2_2, (Function1)var3_3, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static float getEPISODES_PLACEHOLDER_HEIGHT() {
        return EPISODES_PLACEHOLDER_HEIGHT;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-955768121, startOffset=9017, endOffset=9301)
    private static boolean rememberDeferredReady(Object key, int frames, Composer $composer, int $changed, int n) {
        void var3_3;
        void var2_2;
        Object object;
        Object object2;
        Object object3;
        MutableState $this$cache$iv;
        if ((n & 2) != 0) {
            frames = 2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-955768121, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.rememberDeferredReady (AnimeDetailSections.kt:224)");
        }
        Composer composer = $composer;
        boolean invalid$iv = $composer.changed(key);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv;
        }
        MutableState ready$delegate = $this$cache$iv = (MutableState)object3;
        Object object4 = key;
        $this$cache$iv = $composer;
        invalid$iv = $composer.changedInstance(key) | (($changed & 0x70 ^ 0x30) > 32 && $composer.changed(frames) || ($changed & 0x30) == 32) | $composer.changed((Object)ready$delegate);
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            void var1_1;
            Object object5;
            object4 = object5 = object4;
            Object value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(key, (int)var1_1, (MutableState<Boolean>)ready$delegate, null){
                private int I$0;
                private int I$1;
                private int I$2;
                private int label;
                private /* synthetic */ Object $key;
                private /* synthetic */ int $frames;
                private /* synthetic */ MutableState<Boolean> $ready$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$key = var1_1;
                    this.$frames = var2_2;
                    this.$ready$delegate = var3_3;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object $result) {
                    block6: {
                        var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$key == null) break block6;
                                var2_4 = this.$frames;
                                var3_5 = 0;
lbl8:
                                // 2 sources

                                while (var3_5 < var2_4) {
                                    it = var3_5;
                                    this.I$0 = var2_4;
                                    this.I$1 = var3_5;
                                    this.I$2 = var1_2;
                                    this.label = 1;
                                    if (MonotonicFrameClockKt.withFrameNanos((Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0$0(long ), (Ljava/lang/Long;)Lkotlin/Unit;)(), (Continuation)this) == var4_3) {
                                        return var4_3;
                                    }
                                    ** GOTO lbl23
                                }
                                break;
                            }
                            case 1: {
                                var3_5 = this.I$1;
                                var2_4 = this.I$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl23:
                                // 2 sources

                                ++var3_5;
                                ** GOTO lbl8
                            }
                        }
                        AnimeDetailSectionsKt.access$rememberDeferredReady$lambda$2(this.$ready$delegate, true);
                    }
                    return Unit.INSTANCE;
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

                private static final Unit invokeSuspend$lambda$0$0(long it) {
                    return Unit.INSTANCE;
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv);
            object = object2;
        } else {
            object = it$iv;
        }
        composer = (Function2)object;
        EffectsKt.LaunchedEffect((Object)object4, (Function2)composer, (Composer)var2_2, (int)(0xE & var3_3));
        object2 = ready$delegate;
        object2 = (State)object2;
        boolean bl = (Boolean)object2.getValue();
        return bl;
    }

    private static final boolean Synopsis$lambda$3(MutableState<Boolean> $expanded$delegate) {
        State state2 = (State)$expanded$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void Synopsis$lambda$4(MutableState<Boolean> $expanded$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean rememberDeferredReady$lambda$1(MutableState<Boolean> $ready$delegate) {
        State state2 = (State)$ready$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberDeferredReady$lambda$2(MutableState<Boolean> $ready$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodesBlock$lambda$0(boolean $bodyReady, EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailSectionsKt.EpisodesBlock($bodyReady, (EpisodeSectionData)var1_1, (EpisodeBrowserState)var2_2, (List<Episode>)var3_3, $page, $selection, $toolbarFocus, $focusedIndex, $actions, (Function1<? super Integer, Unit>)$onColumns, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=491148743, startOffset=3490, endOffset=3833)
    private static final Unit EpisodesBlock$lambda$1(EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            EpisodeSectionData episodeSectionData;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)491148743, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.EpisodesBlock.<anonymous> (AnimeDetailSections.kt:78)");
            }
            DesktopEpisodeSectionKt.DesktopEpisodeSection(episodeSectionData, (EpisodeBrowserState)var1_1, (List<Episode>)var2_2, (List<Episode>)var3_3, $selection, $toolbarFocus, $focusedIndex, $actions, (Function1<? super Integer, Unit>)$onColumns, null, $composer, EpisodeSectionData.$stable | EpisodeSelection.$stable << 12, 512);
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
    private static final Unit EpisodesBlock$lambda$2(boolean $bodyReady, EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailSectionsKt.EpisodesBlock($bodyReady, (EpisodeSectionData)var1_1, (EpisodeBrowserState)var2_2, (List<Episode>)var3_3, $page, $selection, $toolbarFocus, $focusedIndex, $actions, (Function1<? super Integer, Unit>)$onColumns, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Synopsis$lambda$1(String $overview, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AnimeDetailSectionsKt.Synopsis($overview, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit Synopsis$lambda$5$1$0(MutableState $expanded$delegate) {
        MutableState mutableState = $expanded$delegate;
        boolean bl = !AnimeDetailSectionsKt.Synopsis$lambda$3((MutableState<Boolean>)mutableState);
        MutableState mutableState2 = mutableState;
        mutableState2 = mutableState;
        Boolean bl2 = bl;
        mutableState2.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Synopsis$lambda$6(String $overview, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AnimeDetailSectionsKt.Synopsis($overview, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HeroInfoCard$lambda$1(Anime $anime, List $languages, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailSectionsKt.HeroInfoCard($anime, (List<String>)var1_1, (Modifier)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DetailItem$lambda$1(String $label, String $value, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        AnimeDetailSectionsKt.DetailItem($label, (String)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DetailLabel$lambda$0(String $text, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AnimeDetailSectionsKt.DetailLabel($text, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object DesktopAnimeSection$lambda$2$0$0$0(int n, Anime a) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)a, (String)"a");
        return var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopAnimeSection$lambda$2$0$0(List $animes, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, LazyListScope $this$LazyRow) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void $this$itemsIndexed_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function2 key$iv = AnimeDetailSectionsKt::DesktopAnimeSection$lambda$2$0$0$0;
        $this$itemsIndexed_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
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
        } : null, (Function1)new Function1<Integer, Object>(items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (Integer)var1_1, (Function1)var2_2, (Function1)var3_3){
            private /* synthetic */ List $items;
            private /* synthetic */ Integer $focusedIndex$inlined;
            private /* synthetic */ Function1 $onFocusIndex$inlined;
            private /* synthetic */ Function1 $onClick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$focusedIndex$inlined = n;
                this.$onFocusIndex$inlined = function1;
                this.$onClick$inlined = function12;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var1_1;
                    void var3_5;
                    void var2_3;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    $this$items = $composer;
                    Anime anime = (Anime)this.$items.get(it);
                    int index = it;
                    $composer2.startReplaceGroup(-1230401747);
                    Integer n = this.$focusedIndex$inlined;
                    int n2 = index;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue)CardFocusKt.getLocalCardFocused().provides((Object)(n != null && n == n2 ? 1 : 0)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1548792009, (boolean)true, (Object)new Function2<Composer, Integer, Unit>((Anime)var2_3, (Function1<? super Integer, Unit>)this.$onFocusIndex$inlined, (int)var3_5, (Function1<? super Anime, Unit>)this.$onClick$inlined){
                        private /* synthetic */ Anime $anime;
                        private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
                        private /* synthetic */ int $index;
                        private /* synthetic */ Function1<Anime, Unit> $onClick;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$anime = var1_1;
                            this.$onFocusIndex = var2_2;
                            this.$index = var3_3;
                            this.$onClick = $onClick;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Composable
                        @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                        @FunctionKeyMeta(key=1548792009, startOffset=8425, endOffset=8746)
                        private void invoke(Composer $composer, int $changed2) {
                            if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                                Object object;
                                Function1 function1;
                                void invalid$iv;
                                void $this$cache$iv;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)1548792009, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DesktopAnimeSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeDetailSections.kt:203)");
                                }
                                Anime anime = this.$anime;
                                Composer $changed2 = $composer;
                                boolean bl = $composer.changed(this.$onFocusIndex) | $composer.changed(this.$index) | $composer.changed(this.$onClick);
                                Function1<Integer, Unit> function12 = this.$onFocusIndex;
                                int n = this.$index;
                                Function1<Anime, Unit> function13 = this.$onClick;
                                Object it$iv = $this$cache$iv.rememberedValue();
                                if (invalid$iv != false || it$iv == Composer.Companion.getEmpty()) {
                                    void var3_5;
                                    anime = invalid$iv = anime;
                                    Function1 value$iv = (Function1)new Function1<Anime, Unit>(function12, n, function13){
                                        private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
                                        private /* synthetic */ int $index;
                                        private /* synthetic */ Function1<Anime, Unit> $onClick;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.$onFocusIndex = var1_1;
                                            this.$index = var2_2;
                                            this.$onClick = var3_3;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private void invoke(Anime it) {
                                            void var1_1;
                                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                            this.$onFocusIndex.invoke((Object)this.$index);
                                            this.$onClick.invoke((Object)var1_1);
                                        }
                                    };
                                    function1.updateRememberedValue((Object)value$iv);
                                    object = var3_5;
                                } else {
                                    object = it$iv;
                                }
                                function1 = (Function1)object;
                                AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)function1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)150.0f)), 0.0f, null, $composer, 384, 24);
                                if (ComposerKt.isTraceInProgress()) {
                                    return;
                                }
                            } else {
                                void var1_1;
                                var1_1.skipToGroupEnd();
                            }
                        }
                    }, (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30 | ProvidedValue.$stable));
                    var1_1.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    void var3_4;
                    var3_4.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopAnimeSection$lambda$3(String $title, List $animes, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeDetailSectionsKt.DesktopAnimeSection($title, (List<Anime>)var1_1, (Integer)var2_2, (Function1<? super Integer, Unit>)var3_3, (Function1<? super Anime, Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$rememberDeferredReady$lambda$2(MutableState $ready$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $ready$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }
}

