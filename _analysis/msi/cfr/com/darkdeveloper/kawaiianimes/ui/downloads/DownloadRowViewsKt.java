/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.DeleteOutlineKt
 *  androidx.compose.material.icons.rounded.ExpandMoreKt
 *  androidx.compose.material.icons.rounded.PauseKt
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material.icons.rounded.RefreshKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.draw.RotateKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  coil3.compose.SingletonAsyncImageKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadActions;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFormat;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsPalette;
import com.darkdeveloper.kawaiianimes.ui.downloads.RowAction;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u00020\u0001H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0015\u001ao\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u001e\u001aZ\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007\u00a2\u0006\u0002\b\fH\u0003b\u0002\b\fb\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0004\b$\u0010%\u001a)\u0010)\u001a\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0015\u001a1\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b/\u00100\u001a?\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b4\u00105\u001aG\u00106\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b8\u00109\u001a\u0010\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020<H\u0002\u001a\u0010\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<H\u0002\u001a\u0010\u0010>\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a/\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010C\u00a8\u0006D\u00b2\u0006\n\u0010E\u001a\u00020-X\u008a\u0084\u0002\u00b2\u0006\n\u0010F\u001a\u00020!X\u008a\u0084\u0002\u00b2\u0006\n\u0010G\u001a\u00020!X\u008a\u0084\u0002\u00b2\u0006\n\u0010H\u001a\u00020-X\u008a\u0084\u0002"}, d2={"AnimeRowView", "", "row", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "focused", "", "onToggle", "Lkotlin/Function0;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ReadyBadge", "(Landroidx/compose/runtime/Composer;I)V", "LanguagePill", "label", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "EpisodeRowView", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "showAnime", "bytesPerSecond", "", "onPrimary", "watched", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;ZZDLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RowSurface", "tint", "Landroidx/compose/ui/graphics/Color;", "onClick", "content", "RowSurface-sW7UJKQ", "(ZJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "Poster", "url", "ProgressLine", "progress", "", "accent", "ProgressLine-RPmYEkk", "(FJLandroidx/compose/runtime/Composer;I)V", "RoundAction", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RoundAction-iJQMabo", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionPill", "key", "ActionPill-FNF3uiM", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "primaryIcon", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "primaryLabel", "animeSubtitle", "SectionHeaderView", "title", "count", "", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "arrow", "ring", "background", "animated"})
@SourceDebugExtension(value={"SMAP\nDownloadRowViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n142#2:264\n142#2:265\n142#2:266\n142#2:295\n142#2:300\n142#2:301\n142#2:302\n142#2:303\n142#2:304\n142#2:347\n142#2:385\n142#2:422\n142#2:460\n142#2:465\n142#2:472\n142#2:473\n142#2:506\n142#2:507\n142#2:536\n142#2:545\n142#2:546\n142#2:575\n142#2:607\n142#2:651\n142#2:656\n142#2:657\n142#2:686\n142#2:718\n142#2:723\n142#2:755\n99#3,6:267\n106#3:299\n99#3,6:474\n106#3:505\n99#3,6:508\n106#3:540\n99#3,6:547\n99#3:608\n95#3,10:609\n106#3:646\n106#3:655\n99#3,6:658\n99#3:756\n95#3,10:757\n106#3:792\n106#3:800\n81#4,6:273\n88#4,6:288\n96#4:298\n81#4,6:321\n88#4,6:336\n96#4:345\n81#4,6:358\n88#4,6:373\n96#4:383\n81#4,6:396\n88#4,6:411\n96#4:420\n81#4,6:438\n88#4,6:453\n96#4:463\n81#4,6:480\n88#4,6:495\n96#4:504\n81#4,6:514\n88#4,6:529\n96#4:539\n81#4,6:553\n88#4,6:568\n81#4,6:585\n88#4,6:600\n81#4,6:619\n88#4,6:634\n96#4:645\n96#4:649\n96#4:654\n81#4,6:664\n88#4,6:679\n81#4,6:696\n88#4,6:711\n96#4:721\n81#4,6:733\n88#4,6:748\n81#4,6:767\n88#4,6:782\n96#4:791\n96#4:795\n96#4:799\n402#5,9:279\n411#5:294\n412#5,2:296\n402#5,9:327\n411#5,3:342\n402#5,9:364\n411#5:379\n412#5,2:381\n402#5,9:402\n411#5,3:417\n402#5,9:444\n411#5:459\n412#5,2:461\n402#5,9:486\n411#5,3:501\n402#5,9:520\n411#5:535\n412#5,2:537\n402#5,9:559\n411#5:574\n402#5,9:591\n411#5:606\n402#5,9:625\n411#5:640\n412#5,2:643\n412#5,2:647\n412#5,2:652\n402#5,9:670\n411#5:685\n402#5,9:702\n411#5:717\n412#5,2:719\n402#5,9:739\n411#5:754\n402#5,9:773\n411#5,3:788\n412#5,2:793\n412#5,2:797\n1047#6,6:305\n1047#6,6:423\n1047#6,6:466\n70#7:311\n67#7,9:312\n77#7:346\n70#7:348\n67#7,9:349\n77#7:384\n70#7:386\n67#7,9:387\n77#7:421\n70#7:429\n68#7,8:430\n77#7:464\n70#7:687\n68#7,8:688\n77#7:722\n1#8:380\n85#9:541\n85#9:542\n85#9:543\n85#9:544\n87#10:576\n85#10,8:577\n94#10:650\n87#10:724\n85#10,8:725\n94#10:796\n2199#11,2:641\n*S KotlinDebug\n*F\n+ 1 DownloadRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRowViewsKt\n*L\n62#1:264\n86#1:265\n87#1:266\n90#1:295\n103#1:300\n121#1:301\n171#1:302\n177#1:303\n180#1:304\n187#1:347\n195#1:385\n204#1:422\n209#1:460\n218#1:465\n220#1:472\n221#1:473\n249#1:506\n250#1:507\n259#1:536\n64#1:545\n65#1:546\n69#1:575\n72#1:607\n78#1:651\n123#1:656\n124#1:657\n128#1:686\n131#1:718\n133#1:723\n134#1:755\n85#1:267,6\n85#1:299\n214#1:474,6\n214#1:505\n248#1:508,6\n248#1:540\n63#1:547,6\n72#1:608\n72#1:609,10\n72#1:646\n63#1:655\n122#1:658,6\n134#1:756\n134#1:757,10\n134#1:792\n122#1:800\n85#1:273,6\n85#1:288,6\n85#1:298\n174#1:321,6\n174#1:336,6\n174#1:345\n187#1:358,6\n187#1:373,6\n187#1:383\n195#1:396,6\n195#1:411,6\n195#1:420\n202#1:438,6\n202#1:453,6\n202#1:463\n214#1:480,6\n214#1:495,6\n214#1:504\n248#1:514,6\n248#1:529,6\n248#1:539\n63#1:553,6\n63#1:568,6\n69#1:585,6\n69#1:600,6\n72#1:619,6\n72#1:634,6\n72#1:645\n69#1:649\n63#1:654\n122#1:664,6\n122#1:679,6\n127#1:696,6\n127#1:711,6\n127#1:721\n133#1:733,6\n133#1:748,6\n134#1:767,6\n134#1:782,6\n134#1:791\n133#1:795\n122#1:799\n85#1:279,9\n85#1:294\n85#1:296,2\n174#1:327,9\n174#1:342,3\n187#1:364,9\n187#1:379\n187#1:381,2\n195#1:402,9\n195#1:417,3\n202#1:444,9\n202#1:459\n202#1:461,2\n214#1:486,9\n214#1:501,3\n248#1:520,9\n248#1:535\n248#1:537,2\n63#1:559,9\n63#1:574\n69#1:591,9\n69#1:606\n72#1:625,9\n72#1:640\n72#1:643,2\n69#1:647,2\n63#1:652,2\n122#1:670,9\n122#1:685\n127#1:702,9\n127#1:717\n127#1:719,2\n133#1:739,9\n133#1:754\n134#1:773,9\n134#1:788,3\n133#1:793,2\n122#1:797,2\n181#1:305,6\n207#1:423,6\n219#1:466,6\n174#1:311\n174#1:312,9\n174#1:346\n187#1:348\n187#1:349,9\n187#1:384\n195#1:386\n195#1:387,9\n195#1:421\n202#1:429\n202#1:430,8\n202#1:464\n127#1:687\n127#1:688,8\n127#1:722\n61#1:541\n172#1:542\n173#1:543\n194#1:544\n69#1:576\n69#1:577,8\n69#1:650\n133#1:724\n133#1:725,8\n133#1:796\n74#1:641,2\n*E\n"})
public final class DownloadRowViewsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1688150259, startOffset=2512, endOffset=4038)
    public static final void AnimeRowView(DownloadRow.Anime row, boolean focused, Function0<Unit> onToggle, Function0<Unit> onDelete, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    Intrinsics.checkNotNullParameter((Object)row, (String)"row");
                    Intrinsics.checkNotNullParameter(onToggle, (String)"onToggle");
                    Intrinsics.checkNotNullParameter(onDelete, (String)"onDelete");
                    $composer = $composer.startRestartGroup(-1688150259);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)row) : $composer.changedInstance((Object)row)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focused) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onToggle) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onDelete) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block14;
                    n3 = $dirty;
                    n2 = 24576;
                    break block15;
                }
                if (($changed & 0x6000) != 0) break block16;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1688150259, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.AnimeRowView (DownloadRowViews.kt:59)");
            }
            State arrow$delegate = AnimateAsStateKt.animateFloatAsState((float)(row.getCollapsed() ? -90.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (float)0.0f, (String)"animeArrow", null, (Composer)$composer, (int)3120, (int)20);
            DownloadRowViewsKt.RowSurface-sW7UJKQ(focused, Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), onToggle, PaddingKt.padding-qDBjuR0$default((Modifier)modifier, (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, (float)0.0f, (int)13, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1319024623, (boolean)true, (arg_0, arg_1) -> DownloadRowViewsKt.AnimeRowView$lambda$1(row, onDelete, arrow$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x6030 | 0xE & $dirty >> 3 | 0x380 & $dirty);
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
            DownloadRow.Anime anime;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.AnimeRowView$lambda$2(anime, (boolean)var1_1, (Function0)var2_2, (Function0)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1872455261, startOffset=4060, endOffset=4630)
    private static final void ReadyBadge(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(1872455261)).shouldExecute($changed != 0, $changed & 1)) {
            void $composer2;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1872455261, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.ReadyBadge (DownloadRowViews.kt:83)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)DownloadsPalette.INSTANCE.getDone-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)9.0f), (float)Dp.constructor-impl((float)3.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            horizontal = CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = DownloadsPalette.INSTANCE.getDone-0d7_KjU();
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)13.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)432, (int)0);
            long l2 = DownloadsPalette.INSTANCE.getDone-0d7_KjU();
            long l3 = TextUnitKt.getSp((int)11);
            horizontal = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)"Listo sin conexi\u00f3n", null, (long)l2, null, (long)l3, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)modifier, (int)1597446, (int)27648, (int)237482);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.ReadyBadge$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2033638525, startOffset=4652, endOffset=5007)
    private static final void LanguagePill(String label, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(2033638525);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2033638525, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.LanguagePill (DownloadRowViews.kt:95)");
            }
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)10);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l3 = TextUnitKt.getSp((double)0.8);
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)9.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)label, (Modifier)modifier, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)l3, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)(0x6186180 | 0xE & var3_3), (int)0, (int)261800);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.LanguagePill$lambda$0(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1021174059, startOffset=5030, endOffset=8135)
    public static final void EpisodeRowView(DownloadedEpisode download2, boolean focused, boolean showAnime, double bytesPerSecond, Function0<Unit> onPrimary, Function0<Unit> onDelete, boolean watched, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    block23: {
                        int n4;
                        int n5;
                        block22: {
                            block21: {
                                Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
                                Intrinsics.checkNotNullParameter(onPrimary, (String)"onPrimary");
                                Intrinsics.checkNotNullParameter(onDelete, (String)"onDelete");
                                $composer = $composer.startRestartGroup(1021174059);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)download2) : $composer.changedInstance((Object)download2)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed(focused) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changed(showAnime) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changed(bytesPerSecond) ? 2048 : 1024;
                                }
                                if (($changed & 0x6000) == 0) {
                                    $dirty |= $composer.changedInstance(onPrimary) ? 16384 : 8192;
                                }
                                if (($changed & 0x30000) == 0) {
                                    $dirty |= $composer.changedInstance(onDelete) ? 131072 : 65536;
                                }
                                if ((n & 0x40) == 0) break block21;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block22;
                            }
                            if (($changed & 0x180000) != 0) break block23;
                            n5 = $dirty;
                            n4 = $composer.changed(watched) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block24;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block25;
                }
                if (($changed & 0xC00000) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            if ((n & 0x40) != 0) {
                watched = false;
            }
            if ((n & 0x80) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1021174059, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView (DownloadRowViews.kt:116)");
            }
            DownloadStatus status = download2.getDownloadStatus();
            long accent = DownloadsPalette.color-vNxB06k(status);
            boolean inFlight = status != DownloadStatus.COMPLETED;
            DownloadRowViewsKt.RowSurface-sW7UJKQ(focused, DownloadsPalette.INSTANCE.getCard-0d7_KjU(), onPrimary, showAnime ? modifier : PaddingKt.padding-qDBjuR0$default((Modifier)modifier, (float)Dp.constructor-impl((float)34.0f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1315277479, (boolean)true, (arg_0, arg_1) -> DownloadRowViewsKt.EpisodeRowView$lambda$0(accent, focused, status, onPrimary, onDelete, download2, bytesPerSecond, inFlight, showAnime, watched, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0x6000 | 0xE & $dirty >> 3 | 0x380 & $dirty >> 6);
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
            DownloadedEpisode downloadedEpisode;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.EpisodeRowView$lambda$1(downloadedEpisode, (boolean)var1_1, (boolean)var2_2, (double)var3_3, onPrimary, onDelete, watched, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1593277601, startOffset=8157, endOffset=8970)
    private static final void RowSurface-sW7UJKQ(boolean focused, long tint, Function0<Unit> onClick, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1593277601);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(focused) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(tint) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1593277601, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.RowSurface (DownloadRowViews.kt:169)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"rowRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.copy-wmQWz5c$default((long)tint, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : tint), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"rowBackground", null, (Composer)$composer, (int)432, (int)8);
            Object object2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)4.0f)), (Shape)((Shape)shape)), (long)DownloadRowViewsKt.RowSurface_sW7UJKQ$lambda$1((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)DownloadRowViewsKt.RowSurface_sW7UJKQ$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)shape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null);
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            $this$cache$iv = measurePolicy$iv;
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
            content.invoke((Object)$composer2, (Object)(0xE & $dirty >> 12));
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.RowSurface_sW7UJKQ$lambda$4(bl, (long)var1_1, (Function0)var3_2, modifier, content, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1173408481, startOffset=8992, endOffset=9382)
    private static final void Poster(String url, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(1173408481);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed((Object)url) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1173408481, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.Poster (DownloadRowViews.kt:185)");
            }
            Modifier $dirty2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)62.0f), (float)Dp.constructor-impl((float)88.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)10.0f)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            if (url != null) {
                $composer.startReplaceGroup(-1650423851);
                String it = url;
                Object object = StringsKt.startsWith$default((String)it, (String)"http", (boolean)false, (int)2, null) ? it : "https://image.tmdb.org/t/p/w154" + it;
                ContentScale contentScale = ContentScale.Companion.getCrop();
                alignment = SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (int)1, null);
                SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)object, null, (Modifier)alignment, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer, (int)1573296, (int)0, (int)1976);
                $composer.endReplaceGroup();
            } else {
                void var3_4;
                $composer.startReplaceGroup(-1650233573);
                var3_4.endReplaceGroup();
            }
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.Poster$lambda$1(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1957398269, startOffset=9404, endOffset=9837)
    private static final void ProgressLine-RPmYEkk(float progress, long accent, Composer $composer, int $changed) {
        void var3_2;
        $composer = $composer.startRestartGroup(1957398269);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(progress) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(accent) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1957398269, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.ProgressLine (DownloadRowViews.kt:192)");
            }
            State animated$delegate = AnimateAsStateKt.animateFloatAsState((float)RangesKt.coerceIn((float)progress, (float)0.0f, (float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)500, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"rowProgress", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)4.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            State state2 = animated$delegate;
            State state3 = state2;
            state3 = state2;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)RangesKt.coerceAtLeast((float)((Number)state2.getValue()).floatValue(), (float)0.02f)), (long)accent, null, (int)2, null), (Composer)$composer2, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            float f;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.ProgressLine_RPmYEkk$lambda$2(f, (long)var1_1, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-166681294, startOffset=9859, endOffset=10322)
    private static final void RoundAction-iJQMabo(ImageVector icon, long tint, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-166681294);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(tint) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-166681294, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.RoundAction (DownloadRowViews.kt:200)");
            }
            Object object2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)36.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            contentAlignment$iv = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)icon, null, (Modifier)modifier, (long)tint, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty | 0x1C00 & $dirty << 6), (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.RoundAction_iJQMabo$lambda$2(imageVector, (long)var1_1, (Function0)var3_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1272505817, startOffset=10344, endOffset=11113)
    private static final void ActionPill-FNF3uiM(String label, String key, long tint, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1272505817);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)key) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(tint) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1272505817, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.ActionPill (DownloadRowViews.kt:212)");
            }
            Object object = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)tint, (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)tint, (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50)));
            Composer $this$cache$iv322 = $composer;
            Object it$iv = $this$cache$iv322.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                object = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv322.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object, (MutableInteractionSource)mutableInteractionSource2, null, (boolean)false, null, null, onClick, (int)28, null);
            float f = Dp.constructor-impl((float)14.0f);
            float $this$cache$iv322 = Dp.constructor-impl((float)8.0f);
            float f2 = Dp.constructor-impl((float)7.0f);
            float f3 = Dp.constructor-impl((float)7.0f);
            value$iv = PaddingKt.padding-qDBjuR0((Modifier)value$iv, (float)f, (float)f2, (float)$this$cache$iv322, (float)f3);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical $this$cache$iv322 = Alignment.Companion.getCenterVertically();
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
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)13);
            horizontal = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l, null, (long)l2, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)27648, (int)237482);
            KeyCapKt.KeyCap(key, null, 11.0f, (Composer)$composer2, 0x180 | 0xE & $dirty >> 3, 2);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.ActionPill_FNF3uiM$lambda$2(string2, (String)var1_1, (long)var2_2, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final ImageVector primaryIcon(DownloadStatus status) {
        DownloadStatus downloadStatus;
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(downloadStatus).ordinal()]) {
            case 1: 
            case 2: {
                return PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 3: {
                return PauseKt.getPause((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
            case 4: {
                return RefreshKt.getRefresh((Icons.Rounded)Icons.Rounded.INSTANCE);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final String primaryLabel(DownloadStatus status) {
        DownloadStatus downloadStatus;
        switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(downloadStatus).ordinal()]) {
            case 1: {
                return "Ver";
            }
            case 3: {
                return "Pausar";
            }
            case 2: {
                return "Reanudar";
            }
            case 4: {
                return "Reintentar";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final String animeSubtitle(DownloadRow.Anime row) {
        String string2;
        Object object;
        void it222;
        Long l;
        l = ((DownloadRow.Anime)((Object)l)).getBytes();
        long l2 = ((Number)l).longValue();
        String string3 = row.getEpisodes().size() == 1 ? "cap\u00edtulo" : "cap\u00edtulos";
        int n = row.getEpisodes().size();
        boolean it222 = it222 > 0L;
        int n2 = n;
        String string4 = string3;
        Object object2 = it222 ? l : null;
        if (object2 != null) {
            void var2_3;
            long it222 = ((Number)object2).longValue();
            string3 = string4;
            n = n2;
            String string5 = " \u00b7 " + DownloadsFormat.bytes((long)var2_3);
            n2 = n;
            string4 = string3;
            object = string5;
        } else {
            object = string2 = null;
        }
        if (object == null) {
            string2 = "";
        }
        return n2 + " " + string4 + string2;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-514456234, startOffset=11867, endOffset=12589)
    public static final void SectionHeaderView(String title, int count, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        $composer = $composer.startRestartGroup(-514456234);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)title) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(count) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-514456234, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.SectionHeaderView (DownloadRowViews.kt:246)");
            }
            Modifier modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            float f = Dp.constructor-impl((float)44.0f);
            float f2 = Dp.constructor-impl((float)40.0f);
            float f3 = Dp.constructor-impl((float)22.0f);
            float f4 = Dp.constructor-impl((float)6.0f);
            modifier = PaddingKt.padding-qDBjuR0((Modifier)modifier, (float)f, (float)f3, (float)f2, (float)f4);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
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
            TextKt.Text-Nvy7gAk((String)title, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            String string2 = String.valueOf(count);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)12);
            horizontal = FontWeight.Companion.getBold();
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)l2, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262056);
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
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadRowViewsKt.SectionHeaderView$lambda$1(string3, (int)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final float AnimeRowView$lambda$0(State<Float> $arrow$delegate) {
        State<Float> state2 = $arrow$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long RowSurface_sW7UJKQ$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long RowSurface_sW7UJKQ$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float ProgressLine_RPmYEkk$lambda$0(State<Float> $animated$delegate) {
        State<Float> state2 = $animated$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1319024623, startOffset=2929, endOffset=4036)
    private static final Unit AnimeRowView$lambda$1(DownloadRow.Anime $row, Function0 $onDelete, State $arrow$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var2_2;
            void var1_1;
            Object object;
            Iterator iterator;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            String string2;
            Object object2;
            void $composer3;
            String measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            void $composer$iv;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1319024623, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.AnimeRowView.<anonymous> (DownloadRowViews.kt:62)");
            }
            Modifier $changed2 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv, (int)54);
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$AnimeRowView_u24lambda_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
            DownloadRowViewsKt.Poster($row.getPoster(), (Composer)$composer4, 0);
            $this$AnimeRowView_u24lambda_u241_u240 = RowScope.weight$default((RowScope)$this$AnimeRowView_u24lambda_u241_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Arrangement.Vertical compositeKeyHash$iv$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)7.0f));
            void $composer$iv3 = $composer4;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv322 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv322, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = $row.getName();
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)19);
            FontWeight compositeKeyHash$iv$iv32 = FontWeight.Companion.getExtraBold();
            int localMap$iv$iv322 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)measurePolicy$iv$iv2, null, (long)l, null, (long)l2, null, (FontWeight)compositeKeyHash$iv$iv32, null, (long)0L, null, null, (long)0L, (int)localMap$iv$iv322, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)24960, (int)241578);
            DownloadRow.Anime anime = $row;
            Long l3 = anime.getBytes();
            long l4 = ((Number)l3).longValue();
            String string3 = anime.getEpisodes().size() == 1 ? "cap\u00edtulo" : "cap\u00edtulos";
            int n = anime.getEpisodes().size();
            boolean bl = l4 > 0L;
            int n2 = n;
            String string4 = string3;
            Long l5 = bl ? l3 : null;
            if (l5 != null) {
                l4 = ((Number)l5).longValue();
                string3 = string4;
                n = n2;
                String string5 = " \u00b7 " + DownloadsFormat.bytes(l4);
                n2 = n;
                string4 = string3;
                object2 = string5;
            } else {
                object2 = string2 = null;
            }
            if (object2 == null) {
                string2 = "";
            }
            TextKt.Text-Nvy7gAk((String)(n2 + " " + string4 + string2), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
            compositeKeyHash$iv$iv32 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Alignment.Vertical localMap$iv$iv322 = Alignment.Companion.getCenterVertically();
            $composer$iv4 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            void $composer$iv$iv3 = $composer$iv4;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv3;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            DownloadRowViewsKt.ReadyBadge((Composer)$composer2, 0);
            $composer2.startReplaceGroup(-414776629);
            iterator = ((DownloadRow.Anime)((Object)iterator)).getLanguages();
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                object = iterator.next();
                object = (String)object;
                DownloadRowViewsKt.LanguagePill((String)object, (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            DownloadRowViewsKt.RoundAction-iJQMabo(DeleteOutlineKt.getDeleteOutline((Icons.Rounded)Icons.Rounded.INSTANCE), DownloadsPalette.INSTANCE.getFailed-0d7_KjU(), (Function0<Unit>)var1_1, (Composer)$composer4, 0);
            horizontal = ExpandMoreKt.getExpandMore((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l6 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.75f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            anime = var2_2;
            l3 = anime;
            object = RotateKt.rotate((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (float)((Number)anime.getValue()).floatValue());
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, object, (long)l6, (Composer)$composer4, (int)3120, (int)0);
            var3_3.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeRowView$lambda$2(DownloadRow.Anime $row, boolean $focused, Function0 $onToggle, Function0 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadRowViewsKt.AnimeRowView($row, (boolean)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ReadyBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        DownloadRowViewsKt.ReadyBadge($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguagePill$lambda$0(String $label, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DownloadRowViewsKt.LanguagePill($label, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1315277479, startOffset=5580, endOffset=8133)
    private static final Unit EpisodeRowView$lambda$0(long $accent, boolean $focused, DownloadStatus $status, Function0 $onPrimary, Function0 $onDelete, DownloadedEpisode $download, double $bytesPerSecond, boolean $inFlight, boolean $showAnime, boolean $watched, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var2_1;
            void $composer2;
            Modifier $composer$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            Modifier horizontalArrangement$iv;
            void verticalArrangement$iv;
            Modifier $composer3;
            ImageVector measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            void $composer4;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1315277479, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.EpisodeRowView.<anonymous> (DownloadRowViews.kt:121)");
            }
            Modifier $changed2 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)10.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv2 = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv2, (int)54);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            RowScope $this$EpisodeRowView_u24lambda_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)38.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)$accent, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            localMap$iv$iv = Alignment.Companion.getCenter();
            void $composer$iv4 = $composer4;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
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
            void $composer$iv5 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv = DownloadsPalette.icon($status);
            Modifier compositeKeyHash$iv$iv32 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)measurePolicy$iv$iv, null, (Modifier)compositeKeyHash$iv$iv32, (long)$accent, (Composer)$composer3, (int)432, (int)0);
            $composer$iv$iv$iv2.endNode();
            $composer3 = RowScope.weight$default((RowScope)$this$EpisodeRowView_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            measurePolicy$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            $composer$iv4 = $composer4;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv4, (int)6);
            $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv5 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            horizontalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier $composer$iv6 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv6, (int)54);
            horizontalArrangement$iv = modifier$iv;
            Modifier $composer$iv$iv3 = $composer$iv6;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            Modifier modifier = $composer$iv = $composer$iv$iv$iv3;
            RowScope $this$EpisodeRowView_u24lambda_u240_u240_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
            String string2 = $showAnime ? $download.getAnimeName() + " \u00b7 Ep. " + $download.getEpisodeNumber() : "Episodio " + $download.getEpisodeNumber();
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)15);
            FontWeight fontWeight = FontWeight.Companion.getSemiBold();
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            Modifier modifier2 = $this$EpisodeRowView_u24lambda_u240_u240_u241_u240.weight((Modifier)Modifier.Companion, 1.0f, false);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)24960, (int)241576);
            TextKt.Text-Nvy7gAk((String)$download.getLanguageName(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)10), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((int)1), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)102261120, (int)0, (int)261802);
            if ($watched && $status == DownloadStatus.COMPLETED) {
                $composer2.startReplaceGroup(-1229254477);
                TextKt.Text-Nvy7gAk((String)"\u2713 VISTO", null, (long)DownloadsPalette.INSTANCE.getDone-0d7_KjU(), null, (long)TextUnitKt.getSp((int)10), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)0.8), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)102260742, (int)0, (int)261802);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1229094951);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            String string3 = DownloadsFormat.statusLabel($status) + " \u00b7 " + DownloadsFormat.INSTANCE.detail($download, $bytesPerSecond);
            long l3 = $status == DownloadStatus.FAILED ? $accent : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l4 = TextUnitKt.getSp((int)12);
            int n2 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)string3, null, (long)l3, null, (long)l4, null, null, null, (long)0L, null, null, (long)0L, (int)n2, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer3, (int)24576, (int)24960, (int)241642);
            if ($inFlight) {
                $composer3.startReplaceGroup(1256483228);
                DownloadRowViewsKt.ProgressLine-RPmYEkk($download.getDownloadProgress(), $accent, (Composer)$composer3, 0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(296319573);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (var2_1 != false) {
                $composer4.startReplaceGroup(-1603481129);
                DownloadStatus downloadStatus = $status;
                DownloadRowViewsKt.ActionPill-FNF3uiM(switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary(downloadStatus).ordinal()]) {
                    case 1 -> "Ver";
                    case 3 -> "Pausar";
                    case 2 -> "Reanudar";
                    case 4 -> "Reintentar";
                    default -> throw new NoWhenBranchMatchedException();
                }, "\u21b5", $accent, (Function0<Unit>)$onPrimary, (Composer)$composer4, 48);
                DownloadRowViewsKt.ActionPill-FNF3uiM("Borrar", "Supr", DownloadsPalette.INSTANCE.getFailed-0d7_KjU(), (Function0<Unit>)$onDelete, (Composer)$composer4, 54);
                $composer4.endReplaceGroup();
            } else {
                long l5;
                void var3_2;
                $composer4.startReplaceGroup(-1603308304);
                void var78_40 = var3_2;
                DownloadRowViewsKt.RoundAction-iJQMabo(switch (WhenMappings.$EnumSwitchMapping$0[DownloadActions.primary((DownloadStatus)var78_40).ordinal()]) {
                    case 1, 2 -> PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE);
                    case 3 -> PauseKt.getPause((Icons.Rounded)Icons.Rounded.INSTANCE);
                    case 4 -> RefreshKt.getRefresh((Icons.Rounded)Icons.Rounded.INSTANCE);
                    default -> throw new NoWhenBranchMatchedException();
                }, l5, (Function0<Unit>)$onPrimary, (Composer)$composer4, 0);
                DownloadRowViewsKt.RoundAction-iJQMabo(DeleteOutlineKt.getDeleteOutline((Icons.Rounded)Icons.Rounded.INSTANCE), DownloadsPalette.INSTANCE.getFailed-0d7_KjU(), (Function0<Unit>)$onDelete, (Composer)$composer4, 0);
                $composer4.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var12_11;
            var12_11.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeRowView$lambda$1(DownloadedEpisode $download, boolean $focused, boolean $showAnime, double $bytesPerSecond, Function0 $onPrimary, Function0 $onDelete, boolean $watched, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadRowViewsKt.EpisodeRowView($download, (boolean)var1_1, (boolean)var2_2, (double)var3_3, (Function0<Unit>)$onPrimary, (Function0<Unit>)$onDelete, $watched, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RowSurface_sW7UJKQ$lambda$4(boolean $focused, long $tint, Function0 $onClick, Modifier $modifier, Function2 $content, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        DownloadRowViewsKt.RowSurface-sW7UJKQ($focused, (long)var1_1, (Function0<Unit>)var3_2, $modifier, (Function2<? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Poster$lambda$1(String $url, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        DownloadRowViewsKt.Poster($url, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProgressLine_RPmYEkk$lambda$2(float $progress, long $accent, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        DownloadRowViewsKt.ProgressLine-RPmYEkk($progress, (long)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RoundAction_iJQMabo$lambda$2(ImageVector $icon, long $tint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        DownloadRowViewsKt.RoundAction-iJQMabo($icon, (long)var1_1, (Function0<Unit>)var3_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ActionPill_FNF3uiM$lambda$2(String $label, String $key, long $tint, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        DownloadRowViewsKt.ActionPill-FNF3uiM($label, (String)var1_1, (long)var2_2, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SectionHeaderView$lambda$1(String $title, int $count, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DownloadRowViewsKt.SectionHeaderView($title, (int)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[RowAction.values().length];
            try {
                nArray[RowAction.Play.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Resume.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Pause.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RowAction.Retry.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

