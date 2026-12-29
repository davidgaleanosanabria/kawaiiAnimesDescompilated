/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedContentKt
 *  androidx.compose.animation.AnimatedContentScope
 *  androidx.compose.animation.AnimatedContentTransitionScope
 *  androidx.compose.animation.ContentTransform
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.FlowLayoutKt
 *  androidx.compose.foundation.layout.FlowRowScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material.icons.rounded.DoneKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.SwapVertKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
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
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.DoneKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.SwapVertKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserLogic;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeRange;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionActions;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionData;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTileKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeTileState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.FocusChipKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.RevealWhenFocusedKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.AnimeDownloadStatus;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\u001aQ\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u001c\u001a7\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010!\u001a'\u0010$\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010%\u001aI\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00072\u0006\u0010)\u001a\u00020\r2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0012H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010+\u001a'\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020(H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010.\u001a\u0010\u0010/\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\rH\u0000\"\u000e\u0010\"\u001a\u00020\rX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\rX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00061\u00b2\u0006\n\u00102\u001a\u000203X\u008a\u0084\u0002"}, d2={"DesktopEpisodeSection", "", "data", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;", "browser", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "page", "selection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "toolbarFocus", "", "focusedIndex", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "onColumns", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SectionHeader", "viewedCount", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;ILcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Landroidx/compose/runtime/Composer;I)V", "SelectionBar", "count", "premium", "", "(IZLcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Landroidx/compose/runtime/Composer;I)V", "TOOLBAR_ORDER", "TOOLBAR_DOWNLOAD", "JumpChip", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Landroidx/compose/runtime/Composer;I)V", "RangeChips", "labels", "", "selected", "onSelect", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyEpisodes", "query", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "episodeCountLabel", "RANGE_FADE_MS", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension(value={"SMAP\nDesktopEpisodeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEpisodeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,284:1\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,3:303\n1050#2,3:307\n1047#2,3:310\n1050#2,3:317\n1047#2,6:352\n1047#2,6:397\n1047#2,6:442\n1047#2,6:556\n1047#2,6:562\n1047#2,6:579\n1047#2,6:587\n1047#2,6:595\n1#3:306\n2118#4,4:313\n2208#4,2:520\n2208#4,2:554\n2210#4:569\n2210#4:574\n2208#4,2:593\n2210#4:602\n142#5:320\n142#5:362\n142#5:396\n142#5:407\n142#5:408\n142#5:409\n142#5:448\n142#5:449\n142#5:478\n142#5:483\n142#5:484\n154#5:486\n154#5:522\n154#5:568\n142#5:586\n142#5:601\n87#6:321\n85#6,8:322\n94#6:361\n87#6:487\n83#6,10:488\n94#6:578\n81#7,6:330\n88#7,6:345\n96#7:360\n81#7,6:374\n88#7,6:389\n96#7:405\n81#7,6:416\n88#7,6:431\n96#7:440\n81#7,6:456\n88#7,6:471\n96#7:481\n81#7,6:498\n88#7,6:513\n81#7,6:532\n88#7,6:547\n96#7:572\n96#7:577\n402#8,9:336\n411#8:351\n412#8,2:358\n402#8,9:380\n411#8:395\n412#8,2:403\n402#8,9:422\n411#8,3:437\n402#8,9:462\n411#8:477\n412#8,2:479\n402#8,9:504\n411#8:519\n402#8,9:538\n411#8:553\n412#8,2:570\n412#8,2:575\n99#9:363\n95#9,10:364\n106#9:406\n99#9,6:410\n106#9:441\n99#9,6:450\n106#9:482\n99#9:523\n97#9,8:524\n106#9:573\n85#10:485\n75#11:585\n*S KotlinDebug\n*F\n+ 1 DesktopEpisodeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt\n*L\n92#1:285,6\n93#1:291,6\n94#1:297,6\n95#1:303,3\n95#1:307,3\n96#1:310,3\n96#1:317,3\n102#1:352,6\n181#1:397,6\n234#1:442,6\n133#1:556,6\n137#1:562,6\n105#1:579,6\n109#1:587,6\n264#1:595,6\n96#1:313,4\n116#1:520,2\n118#1:554,2\n118#1:569\n116#1:574\n249#1:593,2\n249#1:602\n98#1:320\n163#1:362\n172#1:396\n210#1:407\n212#1:408\n214#1:409\n235#1:448\n237#1:449\n241#1:478\n248#1:483\n277#1:484\n115#1:486\n117#1:522\n140#1:568\n106#1:586\n265#1:601\n98#1:321\n98#1:322,8\n98#1:361\n115#1:487\n115#1:488,10\n115#1:578\n98#1:330,6\n98#1:345,6\n98#1:360\n163#1:374,6\n163#1:389,6\n163#1:405\n207#1:416,6\n207#1:431,6\n207#1:440\n230#1:456,6\n230#1:471,6\n230#1:481\n115#1:498,6\n115#1:513,6\n117#1:532,6\n117#1:547,6\n117#1:572\n115#1:577\n98#1:336,9\n98#1:351\n98#1:358,2\n163#1:380,9\n163#1:395\n163#1:403,2\n207#1:422,9\n207#1:437,3\n230#1:462,9\n230#1:477\n230#1:479,2\n115#1:504,9\n115#1:519\n117#1:538,9\n117#1:553\n117#1:570,2\n115#1:575,2\n163#1:363\n163#1:364,10\n163#1:406\n207#1:410,6\n207#1:441\n230#1:450,6\n230#1:482\n117#1:523\n117#1:524,8\n117#1:573\n251#1:485\n106#1:585\n*E\n"})
public final class DesktopEpisodeSectionKt {
    private static int TOOLBAR_ORDER = 0;
    private static int TOOLBAR_DOWNLOAD = 1;
    private static final int RANGE_FADE_MS = 220;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1528868990, startOffset=3462, endOffset=7784)
    public static final void DesktopEpisodeSection(EpisodeSectionData data, EpisodeBrowserState browser, List<Episode> ordered, List<Episode> page, EpisodeSelection selection, Integer toolbarFocus, Integer focusedIndex, EpisodeSectionActions actions2, Function1<? super Integer, Unit> onColumns, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block48: {
            int n2;
            int n3;
            block47: {
                block46: {
                    Intrinsics.checkNotNullParameter((Object)data, (String)"data");
                    Intrinsics.checkNotNullParameter((Object)browser, (String)"browser");
                    Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
                    Intrinsics.checkNotNullParameter(page, (String)"page");
                    Intrinsics.checkNotNullParameter((Object)selection, (String)"selection");
                    Intrinsics.checkNotNullParameter((Object)actions2, (String)"actions");
                    Intrinsics.checkNotNullParameter(onColumns, (String)"onColumns");
                    $composer = $composer.startRestartGroup(-1528868990);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)data) : $composer.changedInstance((Object)data)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)browser) : $composer.changedInstance((Object)browser)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= (($changed & 0x200) == 0 ? $composer.changed(ordered) : $composer.changedInstance(ordered)) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= (($changed & 0x1000) == 0 ? $composer.changed(page) : $composer.changedInstance(page)) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= (($changed & 0x8000) == 0 ? $composer.changed((Object)selection) : $composer.changedInstance((Object)selection)) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed((Object)toolbarFocus) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changed((Object)focusedIndex) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changed((Object)actions2) ? 0x800000 : 0x400000;
                    }
                    if (($changed & 0x6000000) == 0) {
                        $dirty |= $composer.changedInstance(onColumns) ? 0x4000000 : 0x2000000;
                    }
                    if ((n & 0x200) == 0) break block46;
                    n3 = $dirty;
                    n2 = 0x30000000;
                    break block47;
                }
                if (($changed & 0x30000000) != 0) break block48;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x20000000 : 0x10000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            Object object;
            Object it;
            void $this$cache$iv;
            Object object2;
            Set<Integer> $this$cache$iv2;
            Object value$iv3;
            Object object3;
            Object $this$cache$iv3;
            List<String> list;
            List list2;
            List<EpisodeRange> list3;
            Composer $this$cache$iv4;
            if ((n & 0x200) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1528868990, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection (DesktopEpisodeSection.kt:90)");
            }
            int n4 = ordered.size();
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed(n4);
            List<String> it$iv = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                List<EpisodeRange> value$iv2 = EpisodeBrowserLogic.INSTANCE.ranges(ordered.size());
                $this$cache$iv4.updateRememberedValue(value$iv2);
                list3 = value$iv2;
            } else {
                list3 = it$iv;
            }
            List ranges = list2 = (List)list3;
            $this$cache$iv4 = $composer;
            invalid$iv = ($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changed(ordered);
            it$iv = $this$cache$iv4.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                List<String> value$iv3 = EpisodeBrowserLogic.INSTANCE.labels(ordered);
                $this$cache$iv4.updateRememberedValue(value$iv3);
                list = value$iv3;
            } else {
                list = it$iv;
            }
            List labels = list2 = (List)list;
            int $this$cache$iv22 = data.getEpisodes().size();
            Composer composer2 = $composer;
            boolean invalid$iv2 = $composer.changed($this$cache$iv22);
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                EpisodeDensity value$iv4 = EpisodeBrowserLogic.densityFor(data.getEpisodes().size());
                $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv2;
            }
            EpisodeDensity density = value$iv3 = (EpisodeDensity)((Object)object3);
            value$iv3 = data.getEpisodes();
            Composer value$iv4 = $composer;
            int invalid$iv32 = $composer.changed(value$iv3);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv32 != 0 || it$iv3 == Composer.Companion.getEmpty()) {
                Object object4;
                $this$cache$iv3 = ((Iterable)data.getEpisodes()).iterator();
                if (!$this$cache$iv3.hasNext()) {
                    object4 = null;
                } else {
                    Object invalid$iv32 = (Episode)$this$cache$iv3.next();
                    invalid$iv32 = ((Episode)invalid$iv32).getNumber();
                    while ($this$cache$iv3.hasNext()) {
                        Object object5 = (Episode)$this$cache$iv3.next();
                        if (invalid$iv32.compareTo(object5 = (Comparable)Integer.valueOf(((Episode)object5).getNumber())) >= 0) continue;
                        invalid$iv32 = object5;
                    }
                    object4 = invalid$iv32;
                }
                value$iv3 = (Integer)object4;
                $this$cache$iv2.updateRememberedValue(value$iv3);
                object2 = value$iv3;
            } else {
                object2 = value$iv3;
            }
            $this$cache$iv3 = (Integer)object2;
            Integer newest = $this$cache$iv3;
            $this$cache$iv3 = data.getEpisodes();
            $this$cache$iv2 = data.getViewedIds();
            it$iv2 = $composer;
            invalid$iv = $composer.changed($this$cache$iv3) | $composer.changed($this$cache$iv2);
            Arrangement.Vertical it$iv22 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv22 == Composer.Companion.getEmpty()) {
                int n5;
                Iterable $this$count$iv = data.getEpisodes();
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    n5 = 0;
                } else {
                    int count$iv = 0;
                    for (Object t : $this$count$iv) {
                        it = (Episode)t;
                        if (!data.getViewedIds().contains(((Episode)it).getId()) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    n5 = count$iv;
                }
                Integer value$iv5 = n5;
                $this$cache$iv.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv22;
            }
            int viewedCount = invalid$iv32 = ((Number)object).intValue();
            it = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            it$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            horizontalAlignment$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $composer$iv = ComposeUiNode.Companion.getConstructor();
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
            DesktopEpisodeSectionKt.SectionHeader(data, browser, viewedCount, selection, toolbarFocus, actions2, (Composer)$composer2, 0xE & $dirty | 0x70 & $dirty | EpisodeSelection.$stable << 9 | 0x1C00 & $dirty >> 3 | 0xE000 & $dirty >> 3 | 0x70000 & $dirty >> 6);
            if (!selection.isEmpty()) {
                $composer2.startReplaceGroup(-395383742);
                DesktopEpisodeSectionKt.SelectionBar(selection.getCount(), data.isPremium(), actions2, (Composer)$composer2, 0x380 & $dirty >> 15);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628057782);
                $composer2.endReplaceGroup();
            }
            if (((CharSequence)browser.getQuery()).length() > 0) {
                $composer2.startReplaceGroup(-395380739);
                DesktopEpisodeSectionKt.JumpChip(browser, (Composer)$composer2, EpisodeBrowserState.$stable | 0xE & $dirty >> 3);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628115318);
                $composer2.endReplaceGroup();
            }
            if (ranges.size() > 1) {
                Object object6;
                void $this$cache$iv5;
                $composer2.startReplaceGroup(-395379178);
                Object object7 = labels;
                int n6 = browser.getRange();
                labels = $composer2;
                int invalid$iv4 = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)browser) ? 1 : 0) | $composer.changedInstance((Object)ranges);
                it$iv = $this$cache$iv5.rememberedValue();
                if (invalid$iv4 != 0 || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv4 = n6;
                    it$iv = object7;
                    Function1 function1 = arg_0 -> DesktopEpisodeSectionKt.DesktopEpisodeSection$lambda$5$0$0(browser, ranges, arg_0);
                    object7 = it$iv;
                    n6 = invalid$iv4;
                    Function1 value$iv6 = function1;
                    $this$cache$iv5.updateRememberedValue((Object)value$iv6);
                    object6 = value$iv6;
                } else {
                    object6 = it$iv;
                }
                Function1 function1 = (Function1)object6;
                DesktopEpisodeSectionKt.RangeChips((List<String>)object7, n6, (Function1<? super Integer, Unit>)function1, (Composer)$composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628218486);
                $composer2.endReplaceGroup();
            }
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)985939510, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopEpisodeSectionKt.DesktopEpisodeSection$lambda$5$1(density, onColumns, page, browser, focusedIndex, data, newest, selection, actions2, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)3078, (int)6);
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
            EpisodeSectionData episodeSectionData;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.DesktopEpisodeSection$lambda$6(episodeSectionData, (EpisodeBrowserState)var1_1, (List)var2_2, (List)var3_3, selection, toolbarFocus, focusedIndex, actions2, onColumns, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1695371154, startOffset=7806, endOffset=9835)
    private static final void SectionHeader(EpisodeSectionData data, EpisodeBrowserState browser, int viewedCount, EpisodeSelection selection, Integer toolbarFocus, EpisodeSectionActions actions2, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1695371154);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)data) : $composer.changedInstance((Object)data)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)browser) : $composer.changedInstance((Object)browser)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(viewedCount) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)selection) : $composer.changedInstance((Object)selection)) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed((Object)toolbarFocus) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed((Object)actions2) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            AnimeDownloadStatus animeDownloadStatus;
            Object object;
            void $this$cache$iv;
            Object object2;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1695371154, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.SectionHeader (DesktopEpisodeSection.kt:161)");
            }
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Object object3 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical vertical2 = vertical;
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$SectionHeader_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Episodios", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)22), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)DesktopEpisodeSectionKt.episodeCountLabel(data.getEpisodes().size()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            if (viewedCount > 0) {
                $composer2.startReplaceGroup(2051945267);
                String compositeKeyHash$iv$iv2 = viewedCount + " vistos";
                long l = ColorKt.Color((long)4283215696L);
                long l2 = TextUnitKt.getSp((int)12);
                object2 = FontWeight.Companion.getBold();
                function0 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4283215696L), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)4.0f));
                TextKt.Text-Nvy7gAk((String)compositeKeyHash$iv$iv2, (Modifier)function0, (long)l, null, (long)l2, null, (FontWeight)object2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2052290576);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$SectionHeader_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
            String string2 = browser.getOrder().getLabel();
            Object object4 = SwapVertKt.getSwapVert((Icons.Rounded)Icons.Rounded.INSTANCE);
            Integer n = toolbarFocus;
            boolean bl = n != null && n == 0;
            boolean bl2 = false;
            $this$SectionHeader_u24lambda_u240 = $composer2;
            boolean invalid$iv = ($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)browser);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = object4;
                object2 = string2;
                function0 = (KFunction)new Function0<Unit>(browser){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((EpisodeBrowserState)((CallableReference)this).receiver).toggleOrder();
                    }
                };
                string2 = object2;
                object4 = it$iv;
                bl = invalid$iv;
                bl2 = false;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            KFunction kFunction = (KFunction)object;
            FocusChipKt.FocusChip(string2, object4, bl, bl2, (Function0<Unit>)((Function0)kFunction), null, (Composer)$composer2, 3072, 32);
            if (data.isPremium()) {
                $composer2.startReplaceGroup(2052603490);
                Integer n2 = toolbarFocus;
                FocusChipKt.FocusChip((String)(selection.isEmpty() ? "Descargar todo" : "Descargar " + selection.getCount()), DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE), n2 != null && n2 == 1, false, selection.isEmpty() ? actions2.getOnOpenBulkDownload() : actions2.getOnDownloadSelection(), null, (Composer)$composer2, 3072, 32);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2052985968);
                $composer2.endReplaceGroup();
            }
            AnimeDownloadStatus animeDownloadStatus2 = data.getDownloadStatus();
            if (animeDownloadStatus2 != null) {
                AnimeDownloadStatus value$iv = animeDownloadStatus2;
                object3 = animeDownloadStatus2;
                animeDownloadStatus = animeDownloadStatus2.getVisible() ? value$iv : null;
            } else {
                animeDownloadStatus = kFunction = null;
            }
            if (animeDownloadStatus == null) {
                $composer2.startReplaceGroup(2053049114);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2053049115);
                KFunction status = kFunction;
                FocusChipKt.FocusChip(status.getLabel(), DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE), data.getDownloadsControl() != null && Intrinsics.areEqual((Object)toolbarFocus, (Object)data.getDownloadsControl()), status.getRunning() > 0, actions2.getOnOpenDownloads(), null, (Composer)$composer2, 0, 32);
                $composer2.endReplaceGroup();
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
            EpisodeSectionData episodeSectionData;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.SectionHeader$lambda$1(episodeSectionData, (EpisodeBrowserState)var1_1, (int)var2_2, (EpisodeSelection)var3_3, toolbarFocus, actions2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-222359559, startOffset=9857, endOffset=10988)
    private static final void SelectionBar(int count, boolean premium, EpisodeSectionActions actions2, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-222359559);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed(count) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changed(premium) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty2 |= $composer.changed((Object)actions2) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty2 & 0x93) != 146, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-222359559, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.SelectionBar (DesktopEpisodeSection.kt:204)");
            }
            long accent22 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
            Modifier $dirty2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (long)Color.copy-wmQWz5c$default((long)accent22, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)10.0f));
            Alignment.Vertical accent22 = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            horizontalOrVertical = (Arrangement.Horizontal)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope $this$SelectionBar_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)(count == 1 ? "1 seleccionado" : count + " seleccionados"), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"Espacio marca  \u00b7  Shift + flechas ampl\u00eda  \u00b7  A todos", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$SelectionBar_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
            ImageVector imageVector = DoneKt.getDone((Icons.Rounded)Icons.Rounded.INSTANCE);
            Function0<Unit> function02 = actions2.getOnMarkSelectedViewed();
            DesktopScreenControlsKt.ControlChip-RFMEUTM("Marcar vistos", function02, null, imageVector, null, false, 0L, (Composer)$composer2, 6, 116);
            if (premium) {
                $composer2.startReplaceGroup(251518183);
                imageVector = DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE);
                function02 = actions2.getOnDownloadSelection();
                DesktopScreenControlsKt.ControlChip-RFMEUTM("Descargar", function02, null, imageVector, null, false, 0L, (Composer)$composer2, 6, 116);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(251616205);
                $composer2.endReplaceGroup();
            }
            imageVector = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
            function02 = actions2.getOnClearSelection();
            DesktopScreenControlsKt.ControlChip-RFMEUTM("Quitar", function02, null, imageVector, null, false, 0L, (Composer)$composer2, 6, 116);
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
            int n;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.SelectionBar$lambda$1(n, (boolean)var1_1, (EpisodeSectionActions)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=283548766, startOffset=11088, endOffset=11905)
    private static final void JumpChip(EpisodeBrowserState browser, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(283548766);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)browser) : $composer.changedInstance((Object)browser)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_5;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)283548766, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.JumpChip (DesktopEpisodeSection.kt:228)");
            }
            Object object2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            MutableInteractionSource mutableInteractionSource2 = value$iv = (MutableInteractionSource)mutableInteractionSource;
            Object v3 = null;
            boolean bl = false;
            Object v5 = null;
            Object v6 = null;
            $this$cache$iv = $composer;
            boolean invalid$iv2 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)browser);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource invalid$iv2 = mutableInteractionSource2;
                it$iv = object2;
                Function0 function0 = () -> DesktopEpisodeSectionKt.JumpChip$lambda$1$0(browser);
                object2 = it$iv;
                mutableInteractionSource2 = invalid$iv2;
                v3 = null;
                bl = false;
                v5 = null;
                v6 = null;
                Function0 value$iv2 = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            it$iv = (Function0)object;
            Modifier value$iv2 = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)mutableInteractionSource2, v3, (boolean)bl, v5, v6, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)7.0f));
            it$iv = Alignment.Companion.getCenterVertically();
            $this$cache$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $this$cache$iv = (Arrangement.Horizontal)$this$cache$iv;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Episodios que empiezan por", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            TextKt.Text-Nvy7gAk((String)browser.getQuery(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            ImageVector imageVector = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Quitar", (Modifier)modifier, (long)l, (Composer)var3_5, (int)3504, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            EpisodeBrowserState episodeBrowserState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.JumpChip$lambda$3(episodeBrowserState, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-690023880, startOffset=11964, endOffset=13079)
    private static final void RangeChips(List<String> labels, int selected, Function1<? super Integer, Unit> onSelect, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-690023880);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(labels) : $composer.changedInstance(labels)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(selected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onSelect) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-690023880, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.RangeChips (DesktopEpisodeSection.kt:246)");
            }
            FlowLayoutKt.FlowRow(null, (Arrangement.Horizontal)((Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f))), (Arrangement.Vertical)((Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f))), null, (int)0, (int)0, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)149782557, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopEpisodeSectionKt.RangeChips$lambda$0(labels, selected, onSelect, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)1573296, (int)57);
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
            List<String> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.RangeChips$lambda$1(list, (int)var1_1, (Function1)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-425363044, startOffset=13101, endOffset=13377)
    private static final void EmptyEpisodes(String query, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-425363044);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)query) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-425363044, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.EmptyEpisodes (DesktopEpisodeSection.kt:271)");
            }
            Object object = ((CharSequence)query).length() == 0 ? "Sin episodios" : "Ning\u00fan episodio empieza por " + query;
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)14);
            Modifier modifier = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)28.0f), (int)1, null);
            TextKt.Text-Nvy7gAk((String)object, (Modifier)modifier, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)25008, (int)0, (int)262120);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEpisodeSectionKt.EmptyEpisodes$lambda$0(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static String episodeCountLabel(int count) {
        int n;
        if (count == 1) {
            return "1 episodio";
        }
        return n + " episodios";
    }

    private static final long RangeChips$lambda$0$0$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopEpisodeSection$lambda$5$0$0(EpisodeBrowserState $browser, List $ranges, int it) {
        void var1_1;
        void var2_2;
        $browser.selectRange((int)var2_2, var1_1.size());
        return Unit.INSTANCE;
    }

    private static final ContentTransform DesktopEpisodeSection$lambda$5$1$2$0(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedContent, (String)"$this$AnimatedContent");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)110, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$0$0(EpisodeSectionActions $actions, int $index, Episode $episode) {
        void var2_2;
        EpisodeSectionActions episodeSectionActions;
        void var1_1;
        $actions.getOnFocusIndex().invoke((Object)((int)var1_1));
        episodeSectionActions.getOnOpen().invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$1$0(EpisodeSectionActions $actions, Episode $episode) {
        void var1_1;
        $actions.getOnToggleViewed().invoke((Object)var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1431866721, startOffset=5265, endOffset=7766)
    private static final Unit DesktopEpisodeSection$lambda$5$1$3(EpisodeBrowserState $browser, EpisodeDensity $density, int $columns, Integer $focusedIndex, EpisodeSectionData $data, Integer $newest, EpisodeSelection $selection, EpisodeSectionActions $actions, float $margin, AnimatedContentScope $this$AnimatedContent, List shown, Composer $composer, int $changed) {
        block26: {
            block23: {
                block25: {
                    block24: {
                        Intrinsics.checkNotNullParameter((Object)$this$AnimatedContent, (String)"$this$AnimatedContent");
                        Intrinsics.checkNotNullParameter((Object)shown, (String)"shown");
                        $dirty = $changed;
                        if (($changed & 48) == 0) {
                            $dirty |= (($changed & 64) == 0 ? $composer.changed((Object)shown) : $composer.changedInstance((Object)shown)) != false ? 32 : 16;
                        }
                        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) break block23;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)-1431866721, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection.<anonymous>.<anonymous>.<anonymous> (DesktopEpisodeSection.kt:111)");
                        }
                        if (!shown.isEmpty()) break block24;
                        $composer.startReplaceGroup(873748287);
                        DesktopEpisodeSectionKt.EmptyEpisodes($browser.getQuery(), $composer, 0);
                        $composer.endReplaceGroup();
                        break block25;
                    }
                    $composer.startReplaceGroup(873892902);
                    $dirty = $density.getGapDp();
                    $dirty = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)($dirty + 0.0f)));
                    $composer$iv = $composer;
                    modifier$iv = (Modifier)Modifier.Companion;
                    horizontalAlignment$iv = Alignment.Companion.getStart();
                    measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
                    $composer$iv$iv = $composer$iv;
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                    localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                    var15_23 = ComposeUiNode.Companion.getConstructor();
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
                    $composer.startReplaceGroup(-1409686994);
                    $this$forEachIndexed$iv = CollectionsKt.chunked((Iterable)shown, (int)$columns);
                    index$iv = 0;
                    for (T item$iv : $this$forEachIndexed$iv) {
                        if ((localMap$iv$iv = index$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        item$iv /* !! */  = (List)item$iv /* !! */ ;
                        rowIndex = localMap$iv$iv;
                        $this$Layout_u24lambda_u240$iv$iv = $density.getGapDp();
                        var16_41 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)($this$Layout_u24lambda_u240$iv$iv + 0.0f)));
                        $this$Layout_u24lambda_u240$iv$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                        var16_41 = (Arrangement.Horizontal)var16_41;
                        $composer$iv = $composer;
                        verticalAlignment$iv = Alignment.Companion.getTop();
                        measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)0);
                        $composer$iv$iv = $composer$iv;
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                        localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                        materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                        var20_49 = ComposeUiNode.Companion.getConstructor();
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
                        $this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
                        $composer.startReplaceGroup(801338482);
                        $this$forEachIndexed$iv = (Iterable)row;
                        index$iv = 0;
                        for (T item$iv : $this$forEachIndexed$iv) {
                            if ((var21_50 = index$iv++) < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            item$iv /* !! */  = (Episode)item$iv /* !! */ ;
                            column = var21_50;
                            index = rowIndex * $columns + column;
                            v0 = $focusedIndex;
                            var65_27 = index;
                            focused = v0 != null && v0 == var65_27;
                            v1 = episode;
                            v2 = $data.getLanguages().get(episode.getId());
                            if (v2 == null) {
                                v2 = CollectionsKt.emptyList();
                            }
                            v3 = $data.getViewedIds().contains(episode.getId());
                            v4 = $data.getResumeEpisodeId();
                            v5 = v4 != null && episode.getId() == v4.intValue();
                            if (!$data.isAiring()) ** GOTO lbl-1000
                            v6 = $newest;
                            if (v6 != null && episode.getNumber() == v6.intValue() && $data.getEpisodes().size() > 1) {
                                v7 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v7 = false;
                            }
                            var65_28 = $data.getProgress();
                            v8 = var65_28 != null ? episode.getId() == var65_28.getEpisodeId() : false;
                            if (!v8) ** GOTO lbl-1000
                            v9 = $data.getProgress();
                            v10 = v9 != null ? !v9.getCompleted() : false;
                            if (v10) {
                                v11 = $data.getProgress().getProgressPercent();
                            } else lbl-1000:
                            // 2 sources

                            {
                                v11 = 0.0f;
                            }
                            v12 = new EpisodeTileState(v3, v5, v7, v11, $selection.contains(episode.getNumber()));
                            v13 = $density;
                            v14 = focused;
                            var67_30 = $composer;
                            invalid$iv = $composer.changed((Object)$actions) | $composer.changed(index) | $composer.changedInstance((Object)episode);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var70_33 = v14;
                                var71_34 = v13;
                                var72_35 = v12;
                                var73_36 = v2;
                                var74_37 = v1;
                                var75_38 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$0$0(com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionActions int com.darkdeveloper.kawaiianimes.domain.model.Episode ), ()Lkotlin/Unit;)((EpisodeSectionActions)$actions, (int)index, (Episode)episode);
                                v1 = var74_37;
                                v2 = var73_36;
                                v12 = var72_35;
                                v13 = var71_34;
                                v14 = var70_33;
                                value$iv = var75_38;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v15 = value$iv;
                            } else {
                                v15 = it$iv;
                            }
                            var65_28 = (Function0)v15;
                            v16 /* !! */  = var65_28;
                            $this$cache$iv = $composer;
                            invalid$iv = $composer.changed((Object)$actions) | $composer.changedInstance((Object)episode);
                            it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                var75_38 = v16 /* !! */ ;
                                var70_33 = v14;
                                var71_34 = v13;
                                var72_35 = v12;
                                var73_36 = v2;
                                var74_37 = v1;
                                var77_40 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$1$0(com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSectionActions com.darkdeveloper.kawaiianimes.domain.model.Episode ), ()Lkotlin/Unit;)((EpisodeSectionActions)$actions, (Episode)episode);
                                v1 = var74_37;
                                v2 = var73_36;
                                v12 = var72_35;
                                v13 = var71_34;
                                v14 = var70_33;
                                v16 /* !! */  = var75_38;
                                value$iv = var77_40;
                                $this$cache$iv.updateRememberedValue((Object)value$iv);
                                v17 = value$iv;
                            } else {
                                v17 = it$iv;
                            }
                            var65_28 = (Function0)v17;
                            $this$dp$iv = $density.getHeightDp();
                            EpisodeTileKt.EpisodeTile((Episode)v1, v2, v12, v13, v14, (Function0<Unit>)v16 /* !! */ , (Function0<Unit>)var65_28, RevealWhenFocusedKt.revealWhenFocused(SizeKt.height-3ABfNKs((Modifier)RowScope.weight$default((RowScope)$this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)($this$dp$iv + 0.0f))), focused, $margin), (Composer)$composer, 0, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(801396450);
                        var18_43 = $columns - row.size();
                        for (var13_19 = 0; var13_19 < var18_43; ++var13_19) {
                            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer, (int)0);
                        }
                        $composer.endReplaceGroup();
                        $composer$iv$iv$iv.endNode();
                    }
                    var0.endReplaceGroup();
                    $composer$iv$iv$iv.endNode();
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block26;
            }
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=985939510, startOffset=4750, endOffset=7776)
    private static final Unit DesktopEpisodeSection$lambda$5$1(EpisodeDensity $density, Function1 $onColumns, List $page, EpisodeBrowserState $browser, Integer $focusedIndex, EpisodeSectionData $data, Integer $newest, EpisodeSelection $selection, EpisodeSectionActions $actions, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var1_2;
            EpisodeDensity episodeDensity;
            void var3_4;
            Object object;
            Function1 function1;
            Object this_$iv;
            Function2 function2;
            Function2 value$iv;
            CompositionLocal $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)985939510, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection.<anonymous>.<anonymous> (DesktopEpisodeSection.kt:103)");
            }
            int columns = EpisodeBrowserLogic.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), $density.getMinTileDp(), $density.getGapDp(), $density.getMaxColumns());
            Object object2 = columns;
            Composer $changed2 = $composer;
            boolean invalid$iv22 = $composer.changed((Object)$onColumns) | $composer.changed(columns);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                object2 = it$iv = object2;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Function1<? super Integer, Unit>)$onColumns, columns, null){
                    private int label;
                    private /* synthetic */ Function1<Integer, Unit> $onColumns;
                    private /* synthetic */ int $columns;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onColumns = var1_1;
                        this.$columns = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$onColumns.invoke((Object)Boxing.boxInt((int)this.$columns));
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            $onColumns = function2;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)$onColumns, (Composer)$composer, (int)0);
            $this$cache$iv = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer invalid$iv22 = $composer;
            this_$iv = invalid$iv22.consume((CompositionLocal)this_$iv);
            invalid$iv22 = (Density)this_$iv;
            float margin = invalid$iv22.toPx-0680j_4(Dp.constructor-impl((float)28.0f));
            Function2 function22 = function1;
            Modifier modifier = null;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = function22;
                function1 = DesktopEpisodeSectionKt::DesktopEpisodeSection$lambda$5$1$2$0;
                function22 = value$iv;
                modifier = null;
                value$iv = function1;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            Function1 function12 = (Function1)object;
            AnimatedContentKt.AnimatedContent((Object)function22, modifier, (Function1)function12, null, (String)"episodePage", null, (Function4)((Function4)ComposableLambdaKt.rememberComposableLambda((int)-1431866721, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopEpisodeSectionKt.DesktopEpisodeSection$lambda$5$1$3((EpisodeBrowserState)var3_4, episodeDensity, columns, $focusedIndex, $data, $newest, $selection, $actions, (float)var1_2, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54)), (Composer)$composer, (int)1597824, (int)42);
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
    private static final Unit DesktopEpisodeSection$lambda$6(EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEpisodeSectionKt.DesktopEpisodeSection($data, (EpisodeBrowserState)var1_1, (List<Episode>)var2_2, (List<Episode>)var3_3, $selection, $toolbarFocus, $focusedIndex, $actions, (Function1<? super Integer, Unit>)$onColumns, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SectionHeader$lambda$1(EpisodeSectionData $data, EpisodeBrowserState $browser, int $viewedCount, EpisodeSelection $selection, Integer $toolbarFocus, EpisodeSectionActions $actions, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEpisodeSectionKt.SectionHeader($data, (EpisodeBrowserState)var1_1, (int)var2_2, (EpisodeSelection)var3_3, $toolbarFocus, $actions, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SelectionBar$lambda$1(int $count, boolean $premium, EpisodeSectionActions $actions, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEpisodeSectionKt.SelectionBar($count, (boolean)var1_1, (EpisodeSectionActions)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit JumpChip$lambda$1$0(EpisodeBrowserState $browser) {
        $browser.clearSearch();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit JumpChip$lambda$3(EpisodeBrowserState $browser, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopEpisodeSectionKt.JumpChip($browser, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RangeChips$lambda$0$0$2$0(Function1 $onSelect, int $index) {
        void var1_1;
        $onSelect.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=149782557, startOffset=12157, endOffset=13077)
    private static final Unit RangeChips$lambda$0(List $labels, int $selected, Function1 $onSelect, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$FlowRow, (String)"$this$FlowRow");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Iterable iterable;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)149782557, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.episodes.RangeChips.<anonymous> (DesktopEpisodeSection.kt:248)");
            }
            Iterable $this$forEachIndexed$iv = $labels;
            int index$iv = 0;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                void label;
                Object object;
                Object object2;
                long l;
                long l2;
                int n;
                Object item$iv = iterable.next();
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                int index2 = n;
                boolean active = index2 == $selected;
                if (active) {
                    $composer.startReplaceGroup(-746427702);
                    l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                    $composer.endReplaceGroup();
                    l = l2;
                } else {
                    $composer.startReplaceGroup(-746426890);
                    $composer.endReplaceGroup();
                    l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)l, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (String)"rangeChip", null, (Composer)$composer, (int)432, (int)8);
                l2 = Color.Companion.getWhite-0d7_KjU();
                long l3 = TextUnitKt.getSp((int)13);
                FontWeight fontWeight = active ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
                State state2 = background$delegate;
                background$delegate = state2;
                background$delegate = state2;
                Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null);
                Composer $this$cache$iv = $composer;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Modifier modifier2;
                    modifier = modifier2 = modifier;
                    MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                $this$cache$iv = (MutableInteractionSource)object2;
                Object object3 = $this$cache$iv;
                Object v5 = null;
                boolean bl = false;
                Object v7 = null;
                Object v8 = null;
                $this$cache$iv = $composer;
                boolean invalid$iv = $composer.changed((Object)$onSelect) | $composer.changed(index2);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = object3;
                    Modifier modifier3 = modifier;
                    Function0 index2 = () -> DesktopEpisodeSectionKt.RangeChips$lambda$0$0$2$0($onSelect, index2);
                    modifier = modifier3;
                    object3 = it$iv;
                    v5 = null;
                    bl = false;
                    v7 = null;
                    v8 = null;
                    Function0 value$iv = index2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 function0 = (Function0)object;
                Modifier modifier4 = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier, (MutableInteractionSource)object3, v5, (boolean)bl, v7, v8, (Function0)function0, (int)28, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)7.0f));
                TextKt.Text-Nvy7gAk((String)label, (Modifier)modifier4, (long)l2, null, (long)l3, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262056);
            }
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
    private static final Unit RangeChips$lambda$1(List $labels, int $selected, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEpisodeSectionKt.RangeChips($labels, (int)var1_1, (Function1<? super Integer, Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmptyEpisodes$lambda$0(String $query, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DesktopEpisodeSectionKt.EmptyEpisodes($query, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }
}

