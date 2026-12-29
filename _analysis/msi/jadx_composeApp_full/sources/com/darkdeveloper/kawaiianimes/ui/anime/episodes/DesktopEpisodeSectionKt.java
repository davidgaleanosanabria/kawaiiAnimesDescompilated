package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.AnimeDownloadStatus;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopEpisodeSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u0015\u001aQ\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u001c\u001a7\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010!\u001a'\u0010$\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010%\u001aI\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00072\u0006\u0010)\u001a\u00020\r2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0012H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010+\u001a'\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020(H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010.\u001a\u0010\u0010/\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\rH\u0000\"\u000e\u0010\"\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001a\u000203X\u008a\u0084\u0002"}, d2 = {"DesktopEpisodeSection", "", "data", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;", "browser", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;", "ordered", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "page", "selection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;", "toolbarFocus", "", "focusedIndex", "actions", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "onColumns", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SectionHeader", "viewedCount", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionData;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;ILcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Landroidx/compose/runtime/Composer;I)V", "SelectionBar", "count", "premium", "", "(IZLcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;Landroidx/compose/runtime/Composer;I)V", "TOOLBAR_ORDER", "TOOLBAR_DOWNLOAD", "JumpChip", "(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Landroidx/compose/runtime/Composer;I)V", "RangeChips", "labels", "", "selected", "onSelect", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyEpisodes", "query", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "episodeCountLabel", "RANGE_FADE_MS", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension({"SMAP\nDesktopEpisodeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEpisodeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,284:1\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,3:303\n1050#2,3:307\n1047#2,3:310\n1050#2,3:317\n1047#2,6:352\n1047#2,6:397\n1047#2,6:442\n1047#2,6:556\n1047#2,6:562\n1047#2,6:579\n1047#2,6:587\n1047#2,6:595\n1#3:306\n2118#4,4:313\n2208#4,2:520\n2208#4,2:554\n2210#4:569\n2210#4:574\n2208#4,2:593\n2210#4:602\n142#5:320\n142#5:362\n142#5:396\n142#5:407\n142#5:408\n142#5:409\n142#5:448\n142#5:449\n142#5:478\n142#5:483\n142#5:484\n154#5:486\n154#5:522\n154#5:568\n142#5:586\n142#5:601\n87#6:321\n85#6,8:322\n94#6:361\n87#6:487\n83#6,10:488\n94#6:578\n81#7,6:330\n88#7,6:345\n96#7:360\n81#7,6:374\n88#7,6:389\n96#7:405\n81#7,6:416\n88#7,6:431\n96#7:440\n81#7,6:456\n88#7,6:471\n96#7:481\n81#7,6:498\n88#7,6:513\n81#7,6:532\n88#7,6:547\n96#7:572\n96#7:577\n402#8,9:336\n411#8:351\n412#8,2:358\n402#8,9:380\n411#8:395\n412#8,2:403\n402#8,9:422\n411#8,3:437\n402#8,9:462\n411#8:477\n412#8,2:479\n402#8,9:504\n411#8:519\n402#8,9:538\n411#8:553\n412#8,2:570\n412#8,2:575\n99#9:363\n95#9,10:364\n106#9:406\n99#9,6:410\n106#9:441\n99#9,6:450\n106#9:482\n99#9:523\n97#9,8:524\n106#9:573\n85#10:485\n75#11:585\n*S KotlinDebug\n*F\n+ 1 DesktopEpisodeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DesktopEpisodeSectionKt\n*L\n92#1:285,6\n93#1:291,6\n94#1:297,6\n95#1:303,3\n95#1:307,3\n96#1:310,3\n96#1:317,3\n102#1:352,6\n181#1:397,6\n234#1:442,6\n133#1:556,6\n137#1:562,6\n105#1:579,6\n109#1:587,6\n264#1:595,6\n96#1:313,4\n116#1:520,2\n118#1:554,2\n118#1:569\n116#1:574\n249#1:593,2\n249#1:602\n98#1:320\n163#1:362\n172#1:396\n210#1:407\n212#1:408\n214#1:409\n235#1:448\n237#1:449\n241#1:478\n248#1:483\n277#1:484\n115#1:486\n117#1:522\n140#1:568\n106#1:586\n265#1:601\n98#1:321\n98#1:322,8\n98#1:361\n115#1:487\n115#1:488,10\n115#1:578\n98#1:330,6\n98#1:345,6\n98#1:360\n163#1:374,6\n163#1:389,6\n163#1:405\n207#1:416,6\n207#1:431,6\n207#1:440\n230#1:456,6\n230#1:471,6\n230#1:481\n115#1:498,6\n115#1:513,6\n117#1:532,6\n117#1:547,6\n117#1:572\n115#1:577\n98#1:336,9\n98#1:351\n98#1:358,2\n163#1:380,9\n163#1:395\n163#1:403,2\n207#1:422,9\n207#1:437,3\n230#1:462,9\n230#1:477\n230#1:479,2\n115#1:504,9\n115#1:519\n117#1:538,9\n117#1:553\n117#1:570,2\n115#1:575,2\n163#1:363\n163#1:364,10\n163#1:406\n207#1:410,6\n207#1:441\n230#1:450,6\n230#1:482\n117#1:523\n117#1:524,8\n117#1:573\n251#1:485\n106#1:585\n*E\n"})
public final class DesktopEpisodeSectionKt {
    private static int TOOLBAR_ORDER = 0;
    private static int TOOLBAR_DOWNLOAD = 1;
    private static final int RANGE_FADE_MS = 220;

    private static final Unit DesktopEpisodeSection$lambda$6(EpisodeSectionData $data, EpisodeBrowserState $browser, List $ordered, List $page, EpisodeSelection $selection, Integer $toolbarFocus, Integer $focusedIndex, EpisodeSectionActions $actions, Function1 $onColumns, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopEpisodeSection($data, $browser, $ordered, $page, $selection, $toolbarFocus, $focusedIndex, $actions, $onColumns, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SectionHeader$lambda$1(EpisodeSectionData $data, EpisodeBrowserState $browser, int $viewedCount, EpisodeSelection $selection, Integer $toolbarFocus, EpisodeSectionActions $actions, int $$changed, Composer $composer, int $force) {
        SectionHeader($data, $browser, $viewedCount, $selection, $toolbarFocus, $actions, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SelectionBar$lambda$1(int $count, boolean $premium, EpisodeSectionActions $actions, int $$changed, Composer $composer, int $force) {
        SelectionBar($count, $premium, $actions, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit JumpChip$lambda$3(EpisodeBrowserState $browser, int $$changed, Composer $composer, int $force) {
        JumpChip($browser, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RangeChips$lambda$1(List $labels, int $selected, Function1 $onSelect, int $$changed, Composer $composer, int $force) {
        RangeChips($labels, $selected, $onSelect, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EmptyEpisodes$lambda$0(String $query, int $$changed, Composer $composer, int $force) {
        EmptyEpisodes($query, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0225  */
    /* JADX WARN: Code duplicated, block: B:106:0x025f  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:126:0x031d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0375  */
    /* JADX WARN: Code duplicated, block: B:134:0x038c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0390  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x043a  */
    /* JADX WARN: Code duplicated, block: B:150:0x044a  */
    /* JADX WARN: Code duplicated, block: B:153:0x045b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0471  */
    /* JADX WARN: Code duplicated, block: B:166:0x0537  */
    /* JADX WARN: Code duplicated, block: B:169:0x054b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0557  */
    /* JADX WARN: Code duplicated, block: B:173:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:174:0x0628  */
    /* JADX WARN: Code duplicated, block: B:177:0x0647  */
    /* JADX WARN: Code duplicated, block: B:178:0x064b  */
    /* JADX WARN: Code duplicated, block: B:180:0x064f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0673  */
    /* JADX WARN: Code duplicated, block: B:184:0x068e  */
    /* JADX WARN: Code duplicated, block: B:190:0x06be  */
    /* JADX WARN: Code duplicated, block: B:196:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:199:0x0724  */
    /* JADX WARN: Code duplicated, block: B:203:0x077d  */
    /* JADX WARN: Code duplicated, block: B:206:0x078f  */
    /* JADX WARN: Code duplicated, block: B:209:0x07af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:211:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Code duplicated, block: B:96:0x020e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0217  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1528868990, startOffset = 3462, endOffset = 7784)
    @Composable
    public static final void DesktopEpisodeSection(EpisodeSectionData data, EpisodeBrowserState browser, List<Episode> list, List<Episode> list2, EpisodeSelection selection, Integer toolbarFocus, Integer focusedIndex, EpisodeSectionActions actions, Function1<? super Integer, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean invalid$iv;
        Object obj;
        List ranges;
        boolean z2;
        boolean invalid$iv2;
        Object obj2;
        List labels;
        boolean invalid$iv3;
        Object obj3;
        boolean invalid$iv4;
        Iterator<T> it;
        Integer numValueOf;
        Object obj4;
        Integer numValueOf2;
        Object obj5;
        boolean invalid$iv5;
        Iterable<Episode> $this$count$iv;
        int count$iv;
        int i4;
        Object obj6;
        Function0 factory$iv$iv$iv;
        boolean z3;
        List list3;
        int range;
        boolean z4;
        boolean invalid$iv6;
        Object obj7;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(list, "ordered");
        Intrinsics.checkNotNullParameter(list2, "page");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(function1, "onColumns");
        Composer $composer2 = $composer.startRestartGroup(-1528868990);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(data) : $composer2.changedInstance(data) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(browser) : $composer2.changedInstance(browser) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(list2) : $composer2.changedInstance(list2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(selection) : $composer2.changedInstance(selection) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(toolbarFocus) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changed(actions) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((i & 512) == 0) {
            if (($changed & 805306368) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 536870912 : 268435456;
            }
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 512) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1528868990, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection (DesktopEpisodeSection.kt:90)");
                }
                invalid$iv = $composer2.changed(list.size());
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = EpisodeBrowserLogic.INSTANCE.ranges(list.size());
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ranges = (List) obj;
                if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changed(list))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv2 = z2;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = EpisodeBrowserLogic.INSTANCE.labels(list);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                labels = (List) obj2;
                invalid$iv3 = $composer2.changed(data.getEpisodes().size());
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    EpisodeBrowserLogic episodeBrowserLogic = EpisodeBrowserLogic.INSTANCE;
                    Object value$iv3 = EpisodeBrowserLogic.densityFor(data.getEpisodes().size());
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                EpisodeDensity density = (EpisodeDensity) obj3;
                invalid$iv4 = $composer2.changed(data.getEpisodes());
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    it = data.getEpisodes().iterator();
                    if (it.hasNext()) {
                        numValueOf = Integer.valueOf(((Episode) it.next()).getNumber());
                        while (it.hasNext()) {
                            numValueOf2 = Integer.valueOf(((Episode) it.next()).getNumber());
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                        obj4 = numValueOf;
                    } else {
                        obj4 = null;
                    }
                    Object value$iv4 = (Integer) obj4;
                    $composer2.updateRememberedValue(value$iv4);
                    obj5 = value$iv4;
                } else {
                    obj5 = it$iv4;
                }
                Integer newest = (Integer) obj5;
                invalid$iv5 = $composer2.changed(data.getEpisodes()) | $composer2.changed(data.getViewedIds());
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    $this$count$iv = data.getEpisodes();
                    if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                        for (Episode it2 : $this$count$iv) {
                            if (data.getViewedIds().contains(Integer.valueOf(it2.getId()))) {
                                count$iv++;
                                if (count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        i4 = count$iv;
                    } else {
                        i4 = 0;
                    }
                    Object value$iv5 = Integer.valueOf(i4);
                    $composer2.updateRememberedValue(value$iv5);
                    obj6 = value$iv5;
                } else {
                    obj6 = it$iv5;
                }
                int viewedCount = ((Number) obj6).intValue();
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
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
                int i5 = EpisodeBrowserState.$stable;
                SectionHeader(data, browser, viewedCount, selection, toolbarFocus, actions, $composer2, (14 & $dirty) | (112 & $dirty) | (EpisodeSelection.$stable << 9) | (7168 & ($dirty >> 3)) | (57344 & ($dirty >> 3)) | (458752 & ($dirty >> 6)));
                if (selection.isEmpty()) {
                    $composer2.startReplaceGroup(628057782);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-395383742);
                    SelectionBar(selection.getCount(), data.isPremium(), actions, $composer2, 896 & ($dirty >> 15));
                    $composer2.endReplaceGroup();
                }
                if (browser.getQuery().length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer2.startReplaceGroup(-395380739);
                    JumpChip(browser, $composer2, EpisodeBrowserState.$stable | (14 & ($dirty >> 3)));
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(628115318);
                    $composer2.endReplaceGroup();
                }
                if (ranges.size() > 1) {
                    $composer2.startReplaceGroup(-395379178);
                    list3 = labels;
                    range = browser.getRange();
                    if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(browser))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv6 = z4 | $composer2.changedInstance(ranges);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = (v2) -> {
                            return DesktopEpisodeSection$lambda$5$0$0(r0, r1, v2);
                        };
                        list3 = list3;
                        range = range;
                        $composer2.updateRememberedValue(value$iv6);
                        obj7 = value$iv6;
                    } else {
                        obj7 = it$iv6;
                    }
                    RangeChips(list3, range, (Function1) obj7, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(628218486);
                    $composer2.endReplaceGroup();
                }
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(985939510, true, (v9, v10, v11) -> {
                    return DesktopEpisodeSection$lambda$5$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, v9, v10, v11);
                }, $composer2, 54), $composer2, 3078, 6);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return DesktopEpisodeSection$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i2 = $dirty;
        i3 = 805306368;
        $dirty = i2 | i3;
        if (($dirty & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 512) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528868990, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection (DesktopEpisodeSection.kt:90)");
            }
            invalid$iv = $composer2.changed(list.size());
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv7 = EpisodeBrowserLogic.INSTANCE.ranges(list.size());
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            } else {
                Object value$iv8 = EpisodeBrowserLogic.INSTANCE.ranges(list.size());
                $composer2.updateRememberedValue(value$iv8);
                obj = value$iv8;
            }
            ranges = (List) obj;
            if (($dirty & 896) != 256) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv2 = z2;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv9 = EpisodeBrowserLogic.INSTANCE.labels(list);
                $composer2.updateRememberedValue(value$iv9);
                obj2 = value$iv9;
            } else {
                Object value$iv10 = EpisodeBrowserLogic.INSTANCE.labels(list);
                $composer2.updateRememberedValue(value$iv10);
                obj2 = value$iv10;
            }
            labels = (List) obj2;
            invalid$iv3 = $composer2.changed(data.getEpisodes().size());
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3) {
                EpisodeBrowserLogic episodeBrowserLogic2 = EpisodeBrowserLogic.INSTANCE;
                Object value$iv11 = EpisodeBrowserLogic.densityFor(data.getEpisodes().size());
                $composer2.updateRememberedValue(value$iv11);
                obj3 = value$iv11;
            } else {
                EpisodeBrowserLogic episodeBrowserLogic3 = EpisodeBrowserLogic.INSTANCE;
                Object value$iv12 = EpisodeBrowserLogic.densityFor(data.getEpisodes().size());
                $composer2.updateRememberedValue(value$iv12);
                obj3 = value$iv12;
            }
            EpisodeDensity density2 = (EpisodeDensity) obj3;
            invalid$iv4 = $composer2.changed(data.getEpisodes());
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv4) {
                it = data.getEpisodes().iterator();
                if (it.hasNext()) {
                    obj4 = null;
                } else {
                    numValueOf = Integer.valueOf(((Episode) it.next()).getNumber());
                    while (it.hasNext()) {
                        numValueOf2 = Integer.valueOf(((Episode) it.next()).getNumber());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    obj4 = numValueOf;
                }
                Object value$iv13 = (Integer) obj4;
                $composer2.updateRememberedValue(value$iv13);
                obj5 = value$iv13;
            } else {
                it = data.getEpisodes().iterator();
                if (it.hasNext()) {
                    obj4 = null;
                } else {
                    numValueOf = Integer.valueOf(((Episode) it.next()).getNumber());
                    while (it.hasNext()) {
                        numValueOf2 = Integer.valueOf(((Episode) it.next()).getNumber());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    obj4 = numValueOf;
                }
                Object value$iv14 = (Integer) obj4;
                $composer2.updateRememberedValue(value$iv14);
                obj5 = value$iv14;
            }
            Integer newest2 = (Integer) obj5;
            invalid$iv5 = $composer2.changed(data.getEpisodes()) | $composer2.changed(data.getViewedIds());
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv5) {
                $this$count$iv = data.getEpisodes();
                if ($this$count$iv instanceof Collection) {
                    count$iv = 0;
                    while (r0.hasNext()) {
                        if (data.getViewedIds().contains(Integer.valueOf(it2.getId()))) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i4 = count$iv;
                } else {
                    count$iv = 0;
                    while (r0.hasNext()) {
                        if (data.getViewedIds().contains(Integer.valueOf(it2.getId()))) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i4 = count$iv;
                }
                Object value$iv15 = Integer.valueOf(i4);
                $composer2.updateRememberedValue(value$iv15);
                obj6 = value$iv15;
            } else {
                $this$count$iv = data.getEpisodes();
                if ($this$count$iv instanceof Collection) {
                    count$iv = 0;
                    while (r0.hasNext()) {
                        if (data.getViewedIds().contains(Integer.valueOf(it2.getId()))) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i4 = count$iv;
                } else {
                    count$iv = 0;
                    while (r0.hasNext()) {
                        if (data.getViewedIds().contains(Integer.valueOf(it2.getId()))) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i4 = count$iv;
                }
                Object value$iv16 = Integer.valueOf(i4);
                $composer2.updateRememberedValue(value$iv16);
                obj6 = value$iv16;
            }
            int viewedCount2 = ((Number) obj6).intValue();
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = EpisodeBrowserState.$stable;
            SectionHeader(data, browser, viewedCount2, selection, toolbarFocus, actions, $composer2, (14 & $dirty) | (112 & $dirty) | (EpisodeSelection.$stable << 9) | (7168 & ($dirty >> 3)) | (57344 & ($dirty >> 3)) | (458752 & ($dirty >> 6)));
            if (selection.isEmpty()) {
                $composer2.startReplaceGroup(-395383742);
                SelectionBar(selection.getCount(), data.isPremium(), actions, $composer2, 896 & ($dirty >> 15));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628057782);
                $composer2.endReplaceGroup();
            }
            if (browser.getQuery().length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(-395380739);
                JumpChip(browser, $composer2, EpisodeBrowserState.$stable | (14 & ($dirty >> 3)));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628115318);
                $composer2.endReplaceGroup();
            }
            if (ranges.size() > 1) {
                $composer2.startReplaceGroup(-395379178);
                list3 = labels;
                range = browser.getRange();
                if (($dirty & 112) != 32) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv6 = z4 | $composer2.changedInstance(ranges);
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    Object value$iv17 = (v2) -> {
                        return DesktopEpisodeSection$lambda$5$0$0(r0, r1, v2);
                    };
                    list3 = list3;
                    range = range;
                    $composer2.updateRememberedValue(value$iv17);
                    obj7 = value$iv17;
                } else {
                    Object value$iv18 = (v2) -> {
                        return DesktopEpisodeSection$lambda$5$0$0(r0, r1, v2);
                    };
                    list3 = list3;
                    range = range;
                    $composer2.updateRememberedValue(value$iv18);
                    obj7 = value$iv18;
                }
                RangeChips(list3, range, (Function1) obj7, $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(628218486);
                $composer2.endReplaceGroup();
            }
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(985939510, true, (v9, v10, v11) -> {
                return DesktopEpisodeSection$lambda$5$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, v9, v10, v11);
            }, $composer2, 54), $composer2, 3078, 6);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                return DesktopEpisodeSection$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
            });
        }
    }

    private static final Unit DesktopEpisodeSection$lambda$5$0$0(EpisodeBrowserState $browser, List $ranges, int it) {
        $browser.selectRange(it, $ranges.size());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 985939510, startOffset = 4750, endOffset = 7776)
    @Composable
    private static final Unit DesktopEpisodeSection$lambda$5$1(EpisodeDensity $density, Function1 $onColumns, List $page, EpisodeBrowserState $browser, Integer $focusedIndex, EpisodeSectionData $data, Integer $newest, EpisodeSelection $selection, EpisodeSectionActions $actions, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(985939510, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection.<anonymous>.<anonymous> (DesktopEpisodeSection.kt:103)");
            }
            EpisodeBrowserLogic episodeBrowserLogic = EpisodeBrowserLogic.INSTANCE;
            int columns = EpisodeBrowserLogic.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), $density.getMinTileDp(), $density.getGapDp(), $density.getMaxColumns());
            Object it$iv = Integer.valueOf(columns);
            boolean invalid$iv = $composer.changed($onColumns) | $composer.changed(columns);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new DesktopEpisodeSectionKt$DesktopEpisodeSection$1$2$1$1($onColumns, columns, null);
                it$iv = it$iv;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv2;
            }
            EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer, 0);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            float margin = ((Density) $composer.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(28.0f));
            List list = $page;
            Modifier modifier = null;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = DesktopEpisodeSectionKt::DesktopEpisodeSection$lambda$5$1$2$0;
                list = list;
                modifier = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            AnimatedContentKt.AnimatedContent(list, modifier, (Function1) obj2, (Alignment) null, "episodePage", (Function1) null, ComposableLambdaKt.rememberComposableLambda(-1431866721, true, (v9, v10, v11, v12) -> {
                return DesktopEpisodeSection$lambda$5$1$3(r8, r9, r10, r11, r12, r13, r14, r15, r16, v9, v10, v11, v12);
            }, $composer, 54), $composer, 1597824, 42);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final ContentTransform DesktopEpisodeSection$lambda$5$1$2$0(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(RANGE_FADE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(110, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:77:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x041a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1431866721, startOffset = 5265, endOffset = 7766)
    @Composable
    private static final Unit DesktopEpisodeSection$lambda$5$1$3(EpisodeBrowserState $browser, EpisodeDensity $density, int $columns, Integer $focusedIndex, EpisodeSectionData $data, Integer $newest, EpisodeSelection $selection, EpisodeSectionActions $actions, float $margin, AnimatedContentScope $this$AnimatedContent, List shown, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        boolean z;
        float progressPercent;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(shown, "shown");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer.changed(shown) : $composer.changedInstance(shown) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1431866721, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.DesktopEpisodeSection.<anonymous>.<anonymous>.<anonymous> (DesktopEpisodeSection.kt:111)");
            }
            if (shown.isEmpty()) {
                $composer.startReplaceGroup(873748287);
                EmptyEpisodes($browser.getQuery(), $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(873892902);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl($density.getGapDp() + 0.0f));
                Modifier modifier$iv = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
                $composer.startReplaceGroup(-1409686994);
                Iterable $this$forEachIndexed$iv = CollectionsKt.chunked(shown, $columns);
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int rowIndex = index$iv;
                    index$iv++;
                    if (rowIndex < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List row = (List) item$iv;
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl($density.getGapDp() + 0.0f));
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv = horizontal;
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 0);
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    RowScope $this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240 = RowScopeInstance.INSTANCE;
                    $composer.startReplaceGroup(801338482);
                    List $this$forEachIndexed$iv2 = row;
                    int index$iv2 = 0;
                    for (Object item$iv2 : $this$forEachIndexed$iv2) {
                        int column = index$iv2;
                        index$iv2++;
                        if (column < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Episode episode = (Episode) item$iv2;
                        int index = (rowIndex * $columns) + column;
                        boolean focused = $focusedIndex != null && $focusedIndex.intValue() == index;
                        Episode episode2 = episode;
                        List<AnimeLanguage> listEmptyList = $data.getLanguages().get(Integer.valueOf(episode.getId()));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        boolean zContains = $data.getViewedIds().contains(Integer.valueOf(episode.getId()));
                        int id = episode.getId();
                        Integer resumeEpisodeId = $data.getResumeEpisodeId();
                        boolean z2 = resumeEpisodeId != null && id == resumeEpisodeId.intValue();
                        if ($data.isAiring()) {
                            int number = episode.getNumber();
                            if ($newest != null && number == $newest.intValue() && $data.getEpisodes().size() > 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        WatchProgress progress = $data.getProgress();
                        boolean z3 = progress != null && episode.getId() == progress.getEpisodeId();
                        if (z3) {
                            WatchProgress progress2 = $data.getProgress();
                            boolean z4 = (progress2 == null || progress2.getCompleted()) ? false : true;
                            if (z4) {
                                progressPercent = $data.getProgress().getProgressPercent();
                            } else {
                                progressPercent = 0.0f;
                            }
                        } else {
                            progressPercent = 0.0f;
                        }
                        EpisodeTileState episodeTileState = new EpisodeTileState(zContains, z2, z, progressPercent, $selection.contains(episode.getNumber()));
                        EpisodeDensity episodeDensity = $density;
                        boolean z5 = focused;
                        boolean invalid$iv = $composer.changed($actions) | $composer.changed(index) | $composer.changedInstance(episode);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$0$0(r0, r1, r2);
                            };
                            episode2 = episode2;
                            listEmptyList = listEmptyList;
                            episodeTileState = episodeTileState;
                            episodeDensity = episodeDensity;
                            z5 = z5;
                            $composer.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        Function0 function0 = (Function0) obj;
                        boolean invalid$iv2 = $composer.changed($actions) | $composer.changedInstance(episode);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Episode episode3 = episode2;
                            Object value$iv2 = () -> {
                                return DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$1$0(r0, r1);
                            };
                            episode2 = episode3;
                            listEmptyList = listEmptyList;
                            episodeTileState = episodeTileState;
                            episodeDensity = episodeDensity;
                            z5 = z5;
                            function0 = function0;
                            $composer.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        Modifier modifierRevealWhenFocused = RevealWhenFocusedKt.revealWhenFocused(SizeKt.height-3ABfNKs(RowScope.weight$default($this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl($density.getHeightDp() + 0.0f)), focused, $margin);
                        int i = Episode.$stable;
                        int i2 = EpisodeTileState.$stable;
                        EpisodeTileKt.EpisodeTile(episode2, listEmptyList, episodeTileState, episodeDensity, z5, function0, (Function0) obj2, modifierRevealWhenFocused, $composer, 0, 0);
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(801396450);
                    int size = $columns - row.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        SpacerKt.Spacer(RowScope.weight$default($this$DesktopEpisodeSection_u24lambda_u245_u241_u243_u240_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                    }
                    $composer.endReplaceGroup();
                    $composer.endNode();
                }
                $composer.endReplaceGroup();
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$0$0(EpisodeSectionActions $actions, int $index, Episode $episode) {
        $actions.getOnFocusIndex().invoke(Integer.valueOf($index));
        $actions.getOnOpen().invoke($episode);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopEpisodeSection$lambda$5$1$3$0$0$0$0$1$0(EpisodeSectionActions $actions, Episode $episode) {
        $actions.getOnToggleViewed().invoke(Integer.valueOf($episode.getId()));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1695371154, startOffset = 7806, endOffset = 9835)
    @Composable
    private static final void SectionHeader(EpisodeSectionData data, EpisodeBrowserState browser, int viewedCount, EpisodeSelection selection, Integer toolbarFocus, EpisodeSectionActions actions, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1695371154);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(data) : $composer2.changedInstance(data) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(browser) : $composer2.changedInstance(browser) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(viewedCount) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(selection) : $composer2.changedInstance(selection) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(toolbarFocus) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(actions) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1695371154, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.SectionHeader (DesktopEpisodeSection.kt:161)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope $this$SectionHeader_u24lambda_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Episodios", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk(episodeCountLabel(data.getEpisodes().size()), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            if (viewedCount > 0) {
                $composer2.startReplaceGroup(2051945267);
                TextKt.Text-Nvy7gAk(viewedCount + " vistos", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(ColorKt.Color(4283215696L), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(4.0f)), ColorKt.Color(4283215696L), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2052290576);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(RowScope.weight$default($this$SectionHeader_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            String label = browser.getOrder().getLabel();
            ImageVector swapVert = SwapVertKt.getSwapVert(Icons.Rounded.INSTANCE);
            boolean z = toolbarFocus != null && toolbarFocus.intValue() == 0;
            boolean z2 = false;
            boolean invalid$iv = ($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(browser));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new DesktopEpisodeSectionKt$SectionHeader$1$1$1(browser);
                label = label;
                swapVert = swapVert;
                z = z;
                z2 = false;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            FocusChipKt.FocusChip(label, swapVert, z, z2, (KFunction) obj, null, $composer2, 3072, 32);
            if (!data.isPremium()) {
                $composer2.startReplaceGroup(2052985968);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2052603490);
                FocusChipKt.FocusChip(selection.isEmpty() ? "Descargar todo" : "Descargar " + selection.getCount(), DownloadKt.getDownload(Icons.Rounded.INSTANCE), toolbarFocus != null && toolbarFocus.intValue() == 1, false, selection.isEmpty() ? actions.getOnOpenBulkDownload() : actions.getOnDownloadSelection(), null, $composer2, 3072, 32);
                $composer2.endReplaceGroup();
            }
            AnimeDownloadStatus downloadStatus = data.getDownloadStatus();
            AnimeDownloadStatus animeDownloadStatus = (downloadStatus == null || !downloadStatus.getVisible()) ? null : downloadStatus;
            AnimeDownloadStatus status = animeDownloadStatus;
            if (animeDownloadStatus == null) {
                $composer2.startReplaceGroup(2053049114);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2053049115);
                FocusChipKt.FocusChip(status.getLabel(), DownloadKt.getDownload(Icons.Rounded.INSTANCE), data.getDownloadsControl() != null && Intrinsics.areEqual(toolbarFocus, data.getDownloadsControl()), status.getRunning() > 0, actions.getOnOpenDownloads(), null, $composer2, 0, 32);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return SectionHeader$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -222359559, startOffset = 9857, endOffset = 10988)
    @Composable
    private static final void SelectionBar(int count, boolean premium, EpisodeSectionActions actions, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-222359559);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(count) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(premium) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(actions) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-222359559, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.SelectionBar (DesktopEpisodeSection.kt:204)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(18.0f), Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope $this$SelectionBar_u24lambda_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(count == 1 ? "1 seleccionado" : count + " seleccionados", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            TextKt.Text-Nvy7gAk("Espacio marca  ·  Shift + flechas amplía  ·  A todos", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            SpacerKt.Spacer(RowScope.weight$default($this$SelectionBar_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Marcar vistos", actions.getOnMarkSelectedViewed(), null, DoneKt.getDone(Icons.Rounded.INSTANCE), null, false, 0L, $composer2, 6, 116);
            if (premium) {
                $composer2.startReplaceGroup(251518183);
                DesktopScreenControlsKt.m968ControlChipRFMEUTM("Descargar", actions.getOnDownloadSelection(), null, DownloadKt.getDownload(Icons.Rounded.INSTANCE), null, false, 0L, $composer2, 6, 116);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(251616205);
                $composer2.endReplaceGroup();
            }
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Quitar", actions.getOnClearSelection(), null, CloseKt.getClose(Icons.Rounded.INSTANCE), null, false, 0L, $composer2, 6, 116);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SelectionBar$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 283548766, startOffset = 11088, endOffset = 11905)
    @Composable
    private static final void JumpChip(EpisodeBrowserState browser, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(283548766);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(browser) : $composer2.changedInstance(browser) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(283548766, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.JumpChip (DesktopEpisodeSection.kt:228)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
            Indication indication = null;
            boolean z = false;
            String str = null;
            Role role = null;
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(browser));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier2 = modifier;
                Object value$iv2 = () -> {
                    return JumpChip$lambda$1$0(r0);
                };
                modifier = modifier2;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, indication, z, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Episodios que empiezan por", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            TextKt.Text-Nvy7gAk(browser.getQuery(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Quitar", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return JumpChip$lambda$3(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit JumpChip$lambda$1$0(EpisodeBrowserState $browser) throws IOException {
        $browser.clearSearch();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -690023880, startOffset = 11964, endOffset = 13079)
    @Composable
    private static final void RangeChips(List<String> list, int selected, Function1<? super Integer, Unit> function1, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-690023880);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690023880, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.RangeChips (DesktopEpisodeSection.kt:246)");
            }
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(149782557, true, (v3, v4, v5) -> {
                return RangeChips$lambda$0(r8, r9, r10, v3, v4, v5);
            }, $composer2, 54), $composer2, 1573296, 57);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return RangeChips$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit RangeChips$lambda$0$0$2$0(Function1 $onSelect, int $index) {
        $onSelect.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -425363044, startOffset = 13101, endOffset = 13377)
    @Composable
    private static final void EmptyEpisodes(String query, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-425363044);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-425363044, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.EmptyEpisodes (DesktopEpisodeSection.kt:271)");
            }
            TextKt.Text-Nvy7gAk(query.length() == 0 ? "Sin episodios" : "Ningún episodio empieza por " + query, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(28.0f), 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 25008, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return EmptyEpisodes$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    private static String episodeCountLabel(int count) {
        return count == 1 ? "1 episodio" : count + " episodios";
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 149782557, startOffset = 12157, endOffset = 13077)
    @Composable
    private static final Unit RangeChips$lambda$0(List $labels, int $selected, Function1 $onSelect, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        long j;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(149782557, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.episodes.RangeChips.<anonymous> (DesktopEpisodeSection.kt:248)");
            }
            List $this$forEachIndexed$iv = $labels;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String label = (String) item$iv;
                boolean z = index == $selected;
                boolean active = z;
                if (z) {
                    $composer.startReplaceGroup(-746427702);
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                    $composer.endReplaceGroup();
                    j = j2;
                } else {
                    $composer.startReplaceGroup(-746426890);
                    $composer.endReplaceGroup();
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(RANGE_FADE_MS, 0, (Easing) null, 6, (Object) null), "rangeChip", (Function1) null, $composer, 432, 8);
                long j3 = Color.Companion.getWhite-0d7_KjU();
                long sp = TextUnitKt.getSp(13);
                FontWeight bold = active ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    modifier = modifier;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
                Indication indication = null;
                boolean z2 = false;
                String str = null;
                Role role = null;
                boolean invalid$iv = $composer.changed($onSelect) | $composer.changed(index);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier2 = modifier;
                    Object value$iv2 = () -> {
                        return RangeChips$lambda$0$0$2$0(r0, r1);
                    };
                    modifier = modifier2;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    $composer.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                TextKt.Text-Nvy7gAk(label, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, indication, z2, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f)), j3, (TextAutoSize) null, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262056);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
