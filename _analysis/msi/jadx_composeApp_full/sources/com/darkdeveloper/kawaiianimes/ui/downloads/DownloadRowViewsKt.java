package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DeleteOutlineKt;
import androidx.compose.material.icons.rounded.ExpandMoreKt;
import androidx.compose.material.icons.rounded.PauseKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DownloadRowViews.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u00020\u0001H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0015\u001ao\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u001e\u001aZ\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\fH\u0003b\u0002\b\fb\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0004\b$\u0010%\u001a)\u0010)\u001a\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0015\u001a1\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b/\u00100\u001a?\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b4\u00105\u001aG\u00106\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b8\u00109\u001a\u0010\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020<H\u0002\u001a\u0010\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<H\u0002\u001a\u0010\u0010>\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a/\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010C¨\u0006D²\u0006\n\u0010E\u001a\u00020-X\u008a\u0084\u0002²\u0006\n\u0010F\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010G\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010H\u001a\u00020-X\u008a\u0084\u0002"}, d2 = {"AnimeRowView", "", "row", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "focused", "", "onToggle", "Lkotlin/Function0;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ReadyBadge", "(Landroidx/compose/runtime/Composer;I)V", "LanguagePill", "label", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "EpisodeRowView", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "showAnime", "bytesPerSecond", "", "onPrimary", "watched", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;ZZDLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RowSurface", "tint", "Landroidx/compose/ui/graphics/Color;", "onClick", "content", "RowSurface-sW7UJKQ", "(ZJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "Poster", "url", "ProgressLine", "progress", "", "accent", "ProgressLine-RPmYEkk", "(FJLandroidx/compose/runtime/Composer;I)V", "RoundAction", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RoundAction-iJQMabo", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionPill", "key", "ActionPill-FNF3uiM", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "primaryIcon", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "primaryLabel", "animeSubtitle", "SectionHeaderView", "title", "count", "", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "arrow", "ring", "background", "animated"})
@SourceDebugExtension({"SMAP\nDownloadRowViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n142#2:264\n142#2:265\n142#2:266\n142#2:295\n142#2:300\n142#2:301\n142#2:302\n142#2:303\n142#2:304\n142#2:347\n142#2:385\n142#2:422\n142#2:460\n142#2:465\n142#2:472\n142#2:473\n142#2:506\n142#2:507\n142#2:536\n142#2:545\n142#2:546\n142#2:575\n142#2:607\n142#2:651\n142#2:656\n142#2:657\n142#2:686\n142#2:718\n142#2:723\n142#2:755\n99#3,6:267\n106#3:299\n99#3,6:474\n106#3:505\n99#3,6:508\n106#3:540\n99#3,6:547\n99#3:608\n95#3,10:609\n106#3:646\n106#3:655\n99#3,6:658\n99#3:756\n95#3,10:757\n106#3:792\n106#3:800\n81#4,6:273\n88#4,6:288\n96#4:298\n81#4,6:321\n88#4,6:336\n96#4:345\n81#4,6:358\n88#4,6:373\n96#4:383\n81#4,6:396\n88#4,6:411\n96#4:420\n81#4,6:438\n88#4,6:453\n96#4:463\n81#4,6:480\n88#4,6:495\n96#4:504\n81#4,6:514\n88#4,6:529\n96#4:539\n81#4,6:553\n88#4,6:568\n81#4,6:585\n88#4,6:600\n81#4,6:619\n88#4,6:634\n96#4:645\n96#4:649\n96#4:654\n81#4,6:664\n88#4,6:679\n81#4,6:696\n88#4,6:711\n96#4:721\n81#4,6:733\n88#4,6:748\n81#4,6:767\n88#4,6:782\n96#4:791\n96#4:795\n96#4:799\n402#5,9:279\n411#5:294\n412#5,2:296\n402#5,9:327\n411#5,3:342\n402#5,9:364\n411#5:379\n412#5,2:381\n402#5,9:402\n411#5,3:417\n402#5,9:444\n411#5:459\n412#5,2:461\n402#5,9:486\n411#5,3:501\n402#5,9:520\n411#5:535\n412#5,2:537\n402#5,9:559\n411#5:574\n402#5,9:591\n411#5:606\n402#5,9:625\n411#5:640\n412#5,2:643\n412#5,2:647\n412#5,2:652\n402#5,9:670\n411#5:685\n402#5,9:702\n411#5:717\n412#5,2:719\n402#5,9:739\n411#5:754\n402#5,9:773\n411#5,3:788\n412#5,2:793\n412#5,2:797\n1047#6,6:305\n1047#6,6:423\n1047#6,6:466\n70#7:311\n67#7,9:312\n77#7:346\n70#7:348\n67#7,9:349\n77#7:384\n70#7:386\n67#7,9:387\n77#7:421\n70#7:429\n68#7,8:430\n77#7:464\n70#7:687\n68#7,8:688\n77#7:722\n1#8:380\n85#9:541\n85#9:542\n85#9:543\n85#9:544\n87#10:576\n85#10,8:577\n94#10:650\n87#10:724\n85#10,8:725\n94#10:796\n2199#11,2:641\n*S KotlinDebug\n*F\n+ 1 DownloadRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt\n*L\n62#1:264\n86#1:265\n87#1:266\n90#1:295\n103#1:300\n121#1:301\n171#1:302\n177#1:303\n180#1:304\n187#1:347\n195#1:385\n204#1:422\n209#1:460\n218#1:465\n220#1:472\n221#1:473\n249#1:506\n250#1:507\n259#1:536\n64#1:545\n65#1:546\n69#1:575\n72#1:607\n78#1:651\n123#1:656\n124#1:657\n128#1:686\n131#1:718\n133#1:723\n134#1:755\n85#1:267,6\n85#1:299\n214#1:474,6\n214#1:505\n248#1:508,6\n248#1:540\n63#1:547,6\n72#1:608\n72#1:609,10\n72#1:646\n63#1:655\n122#1:658,6\n134#1:756\n134#1:757,10\n134#1:792\n122#1:800\n85#1:273,6\n85#1:288,6\n85#1:298\n174#1:321,6\n174#1:336,6\n174#1:345\n187#1:358,6\n187#1:373,6\n187#1:383\n195#1:396,6\n195#1:411,6\n195#1:420\n202#1:438,6\n202#1:453,6\n202#1:463\n214#1:480,6\n214#1:495,6\n214#1:504\n248#1:514,6\n248#1:529,6\n248#1:539\n63#1:553,6\n63#1:568,6\n69#1:585,6\n69#1:600,6\n72#1:619,6\n72#1:634,6\n72#1:645\n69#1:649\n63#1:654\n122#1:664,6\n122#1:679,6\n127#1:696,6\n127#1:711,6\n127#1:721\n133#1:733,6\n133#1:748,6\n134#1:767,6\n134#1:782,6\n134#1:791\n133#1:795\n122#1:799\n85#1:279,9\n85#1:294\n85#1:296,2\n174#1:327,9\n174#1:342,3\n187#1:364,9\n187#1:379\n187#1:381,2\n195#1:402,9\n195#1:417,3\n202#1:444,9\n202#1:459\n202#1:461,2\n214#1:486,9\n214#1:501,3\n248#1:520,9\n248#1:535\n248#1:537,2\n63#1:559,9\n63#1:574\n69#1:591,9\n69#1:606\n72#1:625,9\n72#1:640\n72#1:643,2\n69#1:647,2\n63#1:652,2\n122#1:670,9\n122#1:685\n127#1:702,9\n127#1:717\n127#1:719,2\n133#1:739,9\n133#1:754\n134#1:773,9\n134#1:788,3\n133#1:793,2\n122#1:797,2\n181#1:305,6\n207#1:423,6\n219#1:466,6\n174#1:311\n174#1:312,9\n174#1:346\n187#1:348\n187#1:349,9\n187#1:384\n195#1:386\n195#1:387,9\n195#1:421\n202#1:429\n202#1:430,8\n202#1:464\n127#1:687\n127#1:688,8\n127#1:722\n61#1:541\n172#1:542\n173#1:543\n194#1:544\n69#1:576\n69#1:577,8\n69#1:650\n133#1:724\n133#1:725,8\n133#1:796\n74#1:641,2\n*E\n"})
public final class DownloadRowViewsKt {

    /* JADX INFO: compiled from: DownloadRowViews.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RowAction.values().length];
            try {
                iArr[RowAction.Play.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RowAction.Resume.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RowAction.Pause.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RowAction.Retry.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit AnimeRowView$lambda$2(DownloadRow.Anime $row, boolean $focused, Function0 $onToggle, Function0 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        AnimeRowView($row, $focused, $onToggle, $onDelete, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ReadyBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        ReadyBadge($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit LanguagePill$lambda$0(String $label, int $$changed, Composer $composer, int $force) {
        LanguagePill($label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeRowView$lambda$1(DownloadedEpisode $download, boolean $focused, boolean $showAnime, double $bytesPerSecond, Function0 $onPrimary, Function0 $onDelete, boolean $watched, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        EpisodeRowView($download, $focused, $showAnime, $bytesPerSecond, $onPrimary, $onDelete, $watched, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit RowSurface_sW7UJKQ$lambda$4(boolean $focused, long $tint, Function0 $onClick, Modifier $modifier, Function2 $content, int $$changed, Composer $composer, int $force) {
        m1090RowSurfacesW7UJKQ($focused, $tint, $onClick, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Poster$lambda$1(String $url, int $$changed, Composer $composer, int $force) {
        Poster($url, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProgressLine_RPmYEkk$lambda$2(float $progress, long $accent, int $$changed, Composer $composer, int $force) {
        m1091ProgressLineRPmYEkk($progress, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RoundAction_iJQMabo$lambda$2(ImageVector $icon, long $tint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        m1092RoundActioniJQMabo($icon, $tint, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ActionPill_FNF3uiM$lambda$2(String $label, String $key, long $tint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        m1093ActionPillFNF3uiM($label, $key, $tint, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SectionHeaderView$lambda$1(String $title, int $count, int $$changed, Composer $composer, int $force) {
        SectionHeaderView($title, $count, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1688150259, startOffset = 2512, endOffset = 4038)
    @Composable
    public static final void AnimeRowView(DownloadRow.Anime row, boolean focused, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(function0, "onToggle");
        Intrinsics.checkNotNullParameter(function1, "onDelete");
        Composer $composer2 = $composer.startRestartGroup(-1688150259);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(row) : $composer2.changedInstance(row) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1688150259, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.AnimeRowView (DownloadRowViews.kt:59)");
                }
                if (row.getCollapsed()) {
                    f = -90.0f;
                } else {
                    f = 0.0f;
                }
                State arrow$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), 0.0f, "animeArrow", (Function1) null, $composer2, 3120, 20);
                m1090RowSurfacesW7UJKQ(focused, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), function0, PaddingKt.padding-qDBjuR0$default(modifier, 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1319024623, true, (v3, v4) -> {
                    return AnimeRowView$lambda$1(r6, r7, r8, v3, v4);
                }, $composer2, 54), $composer2, 24624 | (14 & ($dirty >> 3)) | (896 & $dirty));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeRowView$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688150259, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.AnimeRowView (DownloadRowViews.kt:59)");
            }
            if (row.getCollapsed()) {
                f = -90.0f;
            } else {
                f = 0.0f;
            }
            State arrow$delegate2 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), 0.0f, "animeArrow", (Function1) null, $composer2, 3120, 20);
            m1090RowSurfacesW7UJKQ(focused, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), function0, PaddingKt.padding-qDBjuR0$default(modifier, 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1319024623, true, (v3, v4) -> {
                return AnimeRowView$lambda$1(r6, r7, r8, v3, v4);
            }, $composer2, 54), $composer2, 24624 | (14 & ($dirty >> 3)) | (896 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return AnimeRowView$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1872455261, startOffset = 4060, endOffset = 4630)
    @Composable
    private static final void ReadyBadge(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1872455261);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1872455261, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ReadyBadge (DownloadRowViews.kt:83)");
            }
            Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50));
            DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(modifierClip, Color.copy-wmQWz5c$default(DownloadsPalette.m1113getDone0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(9.0f), Dp.constructor-impl(3.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
            ImageVector checkCircle = CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
            DownloadsPalette downloadsPalette2 = DownloadsPalette.INSTANCE;
            IconKt.Icon-ww6aTOc(checkCircle, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(13.0f)), DownloadsPalette.m1113getDone0d7_KjU(), $composer2, 432, 0);
            DownloadsPalette downloadsPalette3 = DownloadsPalette.INSTANCE;
            TextKt.Text-Nvy7gAk("Listo sin conexión", (Modifier) null, DownloadsPalette.m1113getDone0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597446, 27648, 237482);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return ReadyBadge$lambda$1(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2033638525, startOffset = 4652, endOffset = 5007)
    @Composable
    private static final void LanguagePill(String label, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2033638525);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2033638525, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.LanguagePill (DownloadRowViews.kt:95)");
            }
            TextKt.Text-Nvy7gAk(label, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(9.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(0.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102261120 | (14 & $dirty), 0, 261800);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return LanguagePill$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:85:0x01be  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:96:0x023b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0257 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1021174059, startOffset = 5030, endOffset = 8135)
    @Composable
    public static final void EpisodeRowView(DownloadedEpisode download, boolean focused, boolean showAnime, double bytesPerSecond, Function0<Unit> function0, Function0<Unit> function1, boolean watched, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        DownloadStatus status;
        boolean z2;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(function0, "onPrimary");
        Intrinsics.checkNotNullParameter(function1, "onDelete");
        Composer $composer2 = $composer.startRestartGroup(1021174059);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(download) : $composer2.changedInstance(download) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(showAnime) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(bytesPerSecond) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(watched) ? 1048576 : 524288;
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 64) != 0) {
                        watched = false;
                    }
                    if ((i & 128) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1021174059, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView (DownloadRowViews.kt:116)");
                    }
                    status = download.getDownloadStatus();
                    DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
                    long accent = DownloadsPalette.m1114colorvNxB06k(status);
                    if (status != DownloadStatus.COMPLETED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean inFlight = z2;
                    DownloadsPalette downloadsPalette2 = DownloadsPalette.INSTANCE;
                    long jM1108getCard0d7_KjU = DownloadsPalette.m1108getCard0d7_KjU();
                    if (showAnime) {
                        modifier2 = modifier;
                    } else {
                        modifier2 = PaddingKt.padding-qDBjuR0$default(modifier, Dp.constructor-impl(34.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    boolean z3 = watched;
                    m1090RowSurfacesW7UJKQ(focused, jM1108getCard0d7_KjU, function0, modifier2, ComposableLambdaKt.rememberComposableLambda(1315277479, true, (v10, v11) -> {
                        return EpisodeRowView$lambda$0(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v10, v11);
                    }, $composer2, 54), $composer2, 24576 | (14 & ($dirty >> 3)) | (896 & ($dirty >> 6)));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z4 = watched;
                    Modifier modifier3 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return EpisodeRowView$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = User32.WS_CAPTION;
            $dirty = i4 | i5;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 64) != 0) {
                    watched = false;
                }
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1021174059, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView (DownloadRowViews.kt:116)");
                }
                status = download.getDownloadStatus();
                DownloadsPalette downloadsPalette3 = DownloadsPalette.INSTANCE;
                long accent2 = DownloadsPalette.m1114colorvNxB06k(status);
                if (status != DownloadStatus.COMPLETED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean inFlight2 = z2;
                DownloadsPalette downloadsPalette4 = DownloadsPalette.INSTANCE;
                long jM1108getCard0d7_KjU2 = DownloadsPalette.m1108getCard0d7_KjU();
                if (showAnime) {
                    modifier2 = modifier;
                } else {
                    modifier2 = PaddingKt.padding-qDBjuR0$default(modifier, Dp.constructor-impl(34.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                boolean z5 = watched;
                m1090RowSurfacesW7UJKQ(focused, jM1108getCard0d7_KjU2, function0, modifier2, ComposableLambdaKt.rememberComposableLambda(1315277479, true, (v10, v11) -> {
                    return EpisodeRowView$lambda$0(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v10, v11);
                }, $composer2, 54), $composer2, 24576 | (14 & ($dirty >> 3)) | (896 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z6 = watched;
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return EpisodeRowView$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 1572864;
        $dirty = i2 | i3;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 64) != 0) {
                    watched = false;
                }
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1021174059, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView (DownloadRowViews.kt:116)");
                }
                status = download.getDownloadStatus();
                DownloadsPalette downloadsPalette5 = DownloadsPalette.INSTANCE;
                long accent3 = DownloadsPalette.m1114colorvNxB06k(status);
                if (status != DownloadStatus.COMPLETED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean inFlight3 = z2;
                DownloadsPalette downloadsPalette6 = DownloadsPalette.INSTANCE;
                long jM1108getCard0d7_KjU3 = DownloadsPalette.m1108getCard0d7_KjU();
                if (showAnime) {
                    modifier2 = modifier;
                } else {
                    modifier2 = PaddingKt.padding-qDBjuR0$default(modifier, Dp.constructor-impl(34.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                boolean z7 = watched;
                m1090RowSurfacesW7UJKQ(focused, jM1108getCard0d7_KjU3, function0, modifier2, ComposableLambdaKt.rememberComposableLambda(1315277479, true, (v10, v11) -> {
                    return EpisodeRowView$lambda$0(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v10, v11);
                }, $composer2, 54), $composer2, 24576 | (14 & ($dirty >> 3)) | (896 & ($dirty >> 6)));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z8 = watched;
                Modifier modifier5 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return EpisodeRowView$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = User32.WS_CAPTION;
        $dirty = i4 | i5;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 64) != 0) {
                watched = false;
            }
            if ((i & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1021174059, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView (DownloadRowViews.kt:116)");
            }
            status = download.getDownloadStatus();
            DownloadsPalette downloadsPalette7 = DownloadsPalette.INSTANCE;
            long accent4 = DownloadsPalette.m1114colorvNxB06k(status);
            if (status != DownloadStatus.COMPLETED) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean inFlight4 = z2;
            DownloadsPalette downloadsPalette8 = DownloadsPalette.INSTANCE;
            long jM1108getCard0d7_KjU4 = DownloadsPalette.m1108getCard0d7_KjU();
            if (showAnime) {
                modifier2 = modifier;
            } else {
                modifier2 = PaddingKt.padding-qDBjuR0$default(modifier, Dp.constructor-impl(34.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            boolean z9 = watched;
            m1090RowSurfacesW7UJKQ(focused, jM1108getCard0d7_KjU4, function0, modifier2, ComposableLambdaKt.rememberComposableLambda(1315277479, true, (v10, v11) -> {
                return EpisodeRowView$lambda$0(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v10, v11);
            }, $composer2, 54), $composer2, 24576 | (14 & ($dirty >> 3)) | (896 & ($dirty >> 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z10 = watched;
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return EpisodeRowView$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    @FunctionKeyMeta(key = 1593277601, startOffset = 8157, endOffset = 8970)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: RowSurface-sW7UJKQ, reason: not valid java name */
    private static final void m1090RowSurfacesW7UJKQ(boolean focused, long tint, Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(1593277601);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(focused) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1593277601, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.RowSurface (DownloadRowViews.kt:169)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "rowRing", (Function1) null, $composer2, 432, 8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.copy-wmQWz5c$default(tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : tint, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "rowBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(4.0f)), shape), RowSurface_sW7UJKQ$lambda$1(background$delegate), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), RowSurface_sW7UJKQ$lambda$0(ring$delegate), shape);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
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
            function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 12)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return RowSurface_sW7UJKQ$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final long RowSurface_sW7UJKQ$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long RowSurface_sW7UJKQ$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1173408481, startOffset = 8992, endOffset = 9382)
    @Composable
    private static final void Poster(String url, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1173408481);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(url) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1173408481, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.Poster (DownloadRowViews.kt:185)");
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(62.0f), Dp.constructor-impl(88.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
            if (url != null) {
                $composer2.startReplaceGroup(-1650423851);
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(StringsKt.startsWith$default(url, "http", false, 2, (Object) null) ? url : "https://image.tmdb.org/t/p/w154" + url, (String) null, SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573296, 0, 1976);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1650233573);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return Poster$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -166681294, startOffset = 9859, endOffset = 10322)
    @Composable
    /* JADX INFO: renamed from: RoundAction-iJQMabo, reason: not valid java name */
    private static final void m1092RoundActioniJQMabo(ImageVector icon, long tint, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-166681294);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-166681294, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.RoundAction (DownloadRowViews.kt:200)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), tint, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty << 6)), 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return RoundAction_iJQMabo$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1272505817, startOffset = 10344, endOffset = 11113)
    @Composable
    /* JADX INFO: renamed from: ActionPill-FNF3uiM, reason: not valid java name */
    private static final void m1093ActionPillFNF3uiM(String label, String key, long tint, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1272505817);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(key) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1272505817, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ActionPill (DownloadRowViews.kt:212)");
            }
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(tint, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(tint, 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50));
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f), Dp.constructor-impl(8.0f), Dp.constructor-impl(7.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 27648, 237482);
            KeyCapKt.KeyCap(key, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 3)), 2);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ActionPill_FNF3uiM$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ImageVector primaryIcon(DownloadStatus status) throws NoWhenBranchMatchedException {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(status).ordinal()]) {
            case 1:
            case 2:
                return PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE);
            case 3:
                return PauseKt.getPause(Icons.Rounded.INSTANCE);
            case 4:
                return RefreshKt.getRefresh(Icons.Rounded.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String primaryLabel(DownloadStatus status) throws NoWhenBranchMatchedException {
        DownloadActions downloadActions = DownloadActions.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(status).ordinal()]) {
            case 1:
                return "Ver";
            case 2:
                return "Reanudar";
            case 3:
                return "Pausar";
            case 4:
                return "Reintentar";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final String animeSubtitle(DownloadRow.Anime row) {
        String str;
        int size = row.getEpisodes().size();
        String str2 = row.getEpisodes().size() == 1 ? "capítulo" : "capítulos";
        Long lValueOf = Long.valueOf(row.getBytes());
        long it = lValueOf.longValue();
        int i = size;
        String str3 = str2;
        Long l = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 ? lValueOf : null;
        if (l != null) {
            long it2 = l.longValue();
            DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
            i = i;
            str3 = str3;
            str = " · " + DownloadsFormat.bytes(it2);
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        return i + " " + str3 + str;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -514456234, startOffset = 11867, endOffset = 12589)
    @Composable
    public static final void SectionHeaderView(String title, int count, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer2 = $composer.startRestartGroup(-514456234);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-514456234, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.SectionHeaderView (DownloadRowViews.kt:246)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44.0f), Dp.constructor-impl(22.0f), Dp.constructor-impl(40.0f), Dp.constructor-impl(6.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(String.valueOf(count), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return SectionHeaderView$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1957398269, startOffset = 9404, endOffset = 9837)
    @Composable
    /* JADX INFO: renamed from: ProgressLine-RPmYEkk, reason: not valid java name */
    private static final void m1091ProgressLineRPmYEkk(float progress, long accent, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1957398269);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(progress) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(accent) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1957398269, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ProgressLine (DownloadRowViews.kt:192)");
            }
            State animated$delegate = AnimateAsStateKt.animateFloatAsState(RangesKt.coerceIn(progress, 0.0f, 1.0f), AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "rowProgress", (Function1) null, $composer2, 3072, 20);
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceAtLeast(((Number) animated$delegate.getValue()).floatValue(), 0.02f)), accent, (Shape) null, 2, (Object) null), $composer2, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ProgressLine_RPmYEkk$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1319024623, startOffset = 2929, endOffset = 4036)
    @Composable
    private static final Unit AnimeRowView$lambda$1(DownloadRow.Anime $row, Function0 $onDelete, State $arrow$delegate, Composer $composer, int $changed) {
        String str;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1319024623, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.AnimeRowView.<anonymous> (DownloadRowViews.kt:62)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(14.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope $this$AnimeRowView_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
            Poster($row.getPoster(), $composer, 0);
            Modifier modifier$iv2 = RowScope.weight$default($this$AnimeRowView_u24lambda_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(7.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($row.getName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(19), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 24960, 241578);
            int size = $row.getEpisodes().size();
            String str2 = $row.getEpisodes().size() == 1 ? "capítulo" : "capítulos";
            Long lValueOf = Long.valueOf($row.getBytes());
            int i = size;
            String str3 = str2;
            Long l = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
            if (l != null) {
                long jLongValue = l.longValue();
                DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
                i = i;
                str3 = str3;
                str = " · " + DownloadsFormat.bytes(jLongValue);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            TextKt.Text-Nvy7gAk(i + " " + str3 + str, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv3 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, 54);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ReadyBadge($composer, 0);
            $composer.startReplaceGroup(-414776629);
            Iterator<T> it = $row.getLanguages().iterator();
            while (it.hasNext()) {
                LanguagePill((String) it.next(), $composer, 0);
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            $composer.endNode();
            ImageVector deleteOutline = DeleteOutlineKt.getDeleteOutline(Icons.Rounded.INSTANCE);
            DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
            m1092RoundActioniJQMabo(deleteOutline, DownloadsPalette.m1112getFailed0d7_KjU(), $onDelete, $composer, 0);
            IconKt.Icon-ww6aTOc(ExpandMoreKt.getExpandMore(Icons.Rounded.INSTANCE), (String) null, RotateKt.rotate(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), ((Number) $arrow$delegate.getValue()).floatValue()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3120, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1315277479, startOffset = 5580, endOffset = 8133)
    @Composable
    private static final Unit EpisodeRowView$lambda$0(long $accent, boolean $focused, DownloadStatus $status, Function0 $onPrimary, Function0 $onDelete, DownloadedEpisode $download, double $bytesPerSecond, boolean $inFlight, boolean $showAnime, boolean $watched, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        ImageVector refresh;
        String str;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1315277479, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView.<anonymous> (DownloadRowViews.kt:121)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14.0f), Dp.constructor-impl(10.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope $this$EpisodeRowView_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(38.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default($accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
            IconKt.Icon-ww6aTOc(DownloadsPalette.icon($status), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $accent, $composer, 432, 0);
            $composer.endNode();
            Modifier modifier$iv3 = RowScope.weight$default($this$EpisodeRowView_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, 54);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$EpisodeRowView_u24lambda_u240_u240_u241_u240 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($showAnime ? $download.getAnimeName() + " · Ep. " + $download.getEpisodeNumber() : "Episodio " + $download.getEpisodeNumber(), $this$EpisodeRowView_u24lambda_u240_u240_u241_u240.weight(Modifier.Companion, 1.0f, false), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 24960, 241576);
            TextKt.Text-Nvy7gAk($download.getLanguageName(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 102261120, 0, 261802);
            if (!$watched || $status != DownloadStatus.COMPLETED) {
                $composer.startReplaceGroup(-1229094951);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1229254477);
                DownloadsPalette downloadsPalette2 = DownloadsPalette.INSTANCE;
                TextKt.Text-Nvy7gAk("✓ VISTO", (Modifier) null, DownloadsPalette.m1113getDone0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(0.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 102260742, 0, 261802);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            DownloadsFormat downloadsFormat = DownloadsFormat.INSTANCE;
            TextKt.Text-Nvy7gAk(DownloadsFormat.statusLabel($status) + " · " + DownloadsFormat.INSTANCE.detail($download, $bytesPerSecond), (Modifier) null, $status == DownloadStatus.FAILED ? $accent : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 24576, 24960, 241642);
            if ($inFlight) {
                $composer.startReplaceGroup(1256483228);
                m1091ProgressLineRPmYEkk($download.getDownloadProgress(), $accent, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(296319573);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if ($focused) {
                $composer.startReplaceGroup(-1603481129);
                DownloadActions downloadActions = DownloadActions.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary($status).ordinal()]) {
                    case 1:
                        str = "Ver";
                        break;
                    case 2:
                        str = "Reanudar";
                        break;
                    case 3:
                        str = "Pausar";
                        break;
                    case 4:
                        str = "Reintentar";
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                m1093ActionPillFNF3uiM(str, "↵", $accent, $onPrimary, $composer, 48);
                DownloadsPalette downloadsPalette3 = DownloadsPalette.INSTANCE;
                m1093ActionPillFNF3uiM("Borrar", "Supr", DownloadsPalette.m1112getFailed0d7_KjU(), $onDelete, $composer, 54);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1603308304);
                DownloadActions downloadActions2 = DownloadActions.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary($status).ordinal()]) {
                    case 1:
                    case 2:
                        refresh = PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE);
                        break;
                    case 3:
                        refresh = PauseKt.getPause(Icons.Rounded.INSTANCE);
                        break;
                    case 4:
                        refresh = RefreshKt.getRefresh(Icons.Rounded.INSTANCE);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                m1092RoundActioniJQMabo(refresh, $accent, $onPrimary, $composer, 0);
                ImageVector deleteOutline = DeleteOutlineKt.getDeleteOutline(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette4 = DownloadsPalette.INSTANCE;
                m1092RoundActioniJQMabo(deleteOutline, DownloadsPalette.m1112getFailed0d7_KjU(), $onDelete, $composer, 0);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
