/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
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
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.KeyboardOptions
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.automirrored.filled.ArrowBackKt
 *  androidx.compose.material.icons.automirrored.filled.ArrowForwardKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.OutlinedTextFieldDefaults
 *  androidx.compose.material3.OutlinedTextFieldKt
 *  androidx.compose.material3.SkikoMenu_skikoKt
 *  androidx.compose.material3.TextFieldColors
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.AlphaKt
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.input.KeyboardType
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$EpisodeGridKt;
import com.darkdeveloper.kawaiianimes.ui.anime.components.SortOrder;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNavigationPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000z\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009f\u0001\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u00a2\u0006\u0002\u0010\u001b\u001a5\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0003b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u00a2\u0006\u0002\u0010%\u001ac\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130\u00012\u0006\u0010)\u001a\u00020*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u00a2\u0006\u0002\u0010,\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0002X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\t\u00a8\u0006-\u00b2\u0006\n\u0010.\u001a\u00020\"X\u008a\u008e\u0002\u00b2\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002\u00b2\u0006\n\u00101\u001a\u00020*X\u008a\u008e\u0002\u00b2\u0006\n\u00102\u001a\u00020\u0002X\u008a\u008e\u0002\u00b2\u0006\n\u00103\u001a\u00020\u0002X\u008a\u008e\u0002\u00b2\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u008a\u0084\u0002"}, d2={"PAGE_SIZES", "", "", "GRID_COLUMNS", "CARD_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "WatchedGreen", "Landroidx/compose/ui/graphics/Color;", "J", "EpisodeGrid", "", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "allEpisodes", "episodeLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "onEpisodeClick", "Lkotlin/Function1;", "onToggleViewed", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/util/List;Ljava/util/Map;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LastWatchedCard", "label", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EpisodeCard", "episode", "languages", "isViewed", "", "onLongClick", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "searchQuery", "sortOrder", "Lcom/darkdeveloper/kawaiianimes/ui/anime/components/SortOrder;", "showSortMenu", "pageSize", "currentPage", "filteredEpisodes"})
@SourceDebugExtension(value={"SMAP\nEpisodeGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,419:1\n1047#2,6:420\n1047#2,6:426\n1047#2,6:432\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:456\n1047#2,6:494\n1047#2,6:532\n1047#2,6:571\n1047#2,6:577\n1047#2,6:660\n1047#2,6:666\n1047#2,6:711\n1047#2,6:718\n1047#2,6:757\n1047#2,6:951\n87#3:462\n84#3,9:463\n87#3:595\n85#3,8:596\n94#3:681\n94#3:771\n87#3:844\n83#3,10:845\n94#3:921\n81#4,6:472\n88#4,6:487\n81#4,6:508\n88#4,6:523\n81#4,6:549\n88#4,6:564\n96#4:585\n96#4:589\n81#4,6:604\n88#4,6:619\n81#4,6:637\n88#4,6:652\n96#4:675\n96#4:680\n81#4,6:689\n88#4,6:704\n96#4:726\n81#4,6:734\n88#4,6:749\n96#4:766\n96#4:770\n81#4,6:783\n88#4,6:798\n96#4:808\n81#4,6:822\n88#4,6:837\n81#4,6:855\n88#4,6:870\n81#4,6:890\n88#4,6:905\n96#4:916\n96#4:920\n96#4:924\n402#5,9:478\n411#5:493\n402#5,9:514\n411#5:529\n402#5,9:555\n411#5:570\n412#5,2:583\n412#5,2:587\n402#5,9:610\n411#5:625\n402#5,9:643\n411#5:658\n412#5,2:673\n412#5,2:678\n402#5,9:695\n411#5:710\n412#5,2:724\n402#5,9:740\n411#5:755\n412#5,2:764\n412#5,2:768\n402#5,9:789\n411#5:804\n412#5,2:806\n402#5,9:828\n411#5:843\n402#5,9:861\n411#5:876\n402#5,9:896\n411#5:911\n412#5,2:914\n412#5,2:918\n412#5,2:922\n142#6:500\n142#6:501\n142#6:530\n142#6:531\n142#6:591\n142#6:592\n142#6:593\n142#6:594\n142#6:627\n142#6:682\n142#6:717\n142#6:772\n142#6:773\n142#6:805\n142#6:810\n142#6:811\n142#6:812\n142#6:877\n142#6:878\n142#6:913\n142#6:958\n99#7,6:502\n106#7:590\n99#7:628\n97#7,8:629\n106#7:676\n99#7,6:683\n106#7:727\n99#7,6:728\n106#7:767\n99#7:879\n95#7,10:880\n106#7:917\n70#8:538\n66#8,10:539\n77#8:586\n70#8:774\n68#8,8:775\n77#8:809\n70#8:813\n68#8,8:814\n77#8:925\n2199#9:626\n2199#9:659\n2200#9:672\n2200#9:677\n2199#9:756\n2200#9:763\n1227#9:912\n1239#9:942\n1227#9:943\n2199#9:950\n2200#9:957\n85#10:926\n117#10,2:927\n85#10:929\n117#10,2:930\n85#10:932\n117#10,2:933\n85#10:941\n78#11:935\n111#11,2:936\n78#11:938\n111#11,2:939\n441#12:944\n517#12,5:945\n*S KotlinDebug\n*F\n+ 1 EpisodeGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt\n*L\n98#1:420,6\n99#1:426,6\n100#1:432,6\n101#1:438,6\n102#1:444,6\n105#1:450,6\n109#1:456,6\n139#1:494,6\n152#1:532,6\n176#1:571,6\n181#1:577,6\n242#1:660,6\n243#1:666,6\n265#1:711,6\n283#1:718,6\n302#1:757,6\n192#1:951,6\n134#1:462\n134#1:463,9\n220#1:595\n220#1:596,8\n220#1:681\n134#1:771\n391#1:844\n391#1:845,10\n391#1:921\n134#1:472,6\n134#1:487,6\n145#1:508,6\n145#1:523,6\n175#1:549,6\n175#1:564,6\n175#1:585\n145#1:589\n220#1:604,6\n220#1:619,6\n231#1:637,6\n231#1:652,6\n231#1:675\n220#1:680\n259#1:689,6\n259#1:704,6\n259#1:726\n294#1:734,6\n294#1:749,6\n294#1:766\n134#1:770\n327#1:783,6\n327#1:798,6\n327#1:808\n372#1:822,6\n372#1:837,6\n391#1:855,6\n391#1:870,6\n407#1:890,6\n407#1:905,6\n407#1:916\n391#1:920\n372#1:924\n134#1:478,9\n134#1:493\n145#1:514,9\n145#1:529\n175#1:555,9\n175#1:570\n175#1:583,2\n145#1:587,2\n220#1:610,9\n220#1:625\n231#1:643,9\n231#1:658\n231#1:673,2\n220#1:678,2\n259#1:695,9\n259#1:710\n259#1:724,2\n294#1:740,9\n294#1:755\n294#1:764,2\n134#1:768,2\n327#1:789,9\n327#1:804\n327#1:806,2\n372#1:828,9\n372#1:843\n391#1:861,9\n391#1:876\n407#1:896,9\n407#1:911\n407#1:914,2\n391#1:918,2\n372#1:922,2\n141#1:500\n147#1:501\n171#1:530\n172#1:531\n209#1:591\n217#1:592\n221#1:593\n224#1:594\n233#1:627\n255#1:682\n279#1:717\n331#1:772\n333#1:773\n339#1:805\n375#1:810\n379#1:811\n381#1:812\n406#1:877\n408#1:878\n412#1:913\n67#1:958\n145#1:502,6\n145#1:590\n231#1:628\n231#1:629,8\n231#1:676\n259#1:683,6\n259#1:727\n294#1:728,6\n294#1:767\n407#1:879\n407#1:880,10\n407#1:917\n175#1:538\n175#1:539,10\n175#1:586\n327#1:774\n327#1:775,8\n327#1:809\n372#1:813\n372#1:814,8\n372#1:925\n230#1:626\n235#1:659\n235#1:672\n230#1:677\n300#1:756\n300#1:763\n411#1:912\n113#1:942\n114#1:943\n183#1:950\n183#1:957\n98#1:926\n98#1:927,2\n99#1:929\n99#1:930,2\n100#1:932\n100#1:933,2\n109#1:941\n101#1:935\n101#1:936,2\n102#1:938\n102#1:939,2\n153#1:944\n153#1:945,5\n*E\n"})
public final class EpisodeGridKt {
    private static final List<Integer> PAGE_SIZES;
    private static final int GRID_COLUMNS = 5;
    private static final float CARD_HEIGHT;
    private static final long WatchedGreen;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1900990521, startOffset=3674, endOffset=13155)
    private static void EpisodeGrid(List<Episode> episodes, WatchProgress lastProgress, List<Episode> allEpisodes, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, Set<Integer> viewedEpisodeIds, Function1<? super Episode, Unit> onEpisodeClick, Function1<? super Integer, Unit> onToggleViewed, Modifier modifier, Composer $composer, int $changed, int n) {
        ScopeUpdateScope scopeUpdateScope;
        int $dirty;
        block86: {
            int n2;
            int n3;
            block85: {
                block84: {
                    Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
                    Intrinsics.checkNotNullParameter(allEpisodes, (String)"allEpisodes");
                    Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
                    Intrinsics.checkNotNullParameter(viewedEpisodeIds, (String)"viewedEpisodeIds");
                    Intrinsics.checkNotNullParameter(onEpisodeClick, (String)"onEpisodeClick");
                    Intrinsics.checkNotNullParameter(onToggleViewed, (String)"onToggleViewed");
                    $composer = $composer.startRestartGroup(1900990521);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed(episodes) : $composer.changedInstance(episodes)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)lastProgress) : $composer.changedInstance((Object)lastProgress)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= (($changed & 0x200) == 0 ? $composer.changed(allEpisodes) : $composer.changedInstance(allEpisodes)) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= (($changed & 0x1000) == 0 ? $composer.changed(episodeLanguages) : $composer.changedInstance(episodeLanguages)) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= (($changed & 0x8000) == 0 ? $composer.changed(viewedEpisodeIds) : $composer.changedInstance(viewedEpisodeIds)) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onEpisodeClick) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleViewed) ? 0x100000 : 524288;
                    }
                    if ((n & 0x80) == 0) break block84;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block85;
                }
                if (($changed & 0xC00000) != 0) break block86;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Modifier measurePolicy$iv$iv;
            Modifier materialized$iv$iv;
            CompositionLocalMap localMap$iv$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            Object object2;
            Function0 value$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv;
            Object object3;
            Object $composer3;
            MeasurePolicy measurePolicy$iv$iv3;
            Function0 factory$iv$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            EpisodeResumeAction action;
            void $composer4;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv3;
            void $composer$iv2;
            List<Episode> list;
            Object object4;
            void $this$cache$iv;
            Object object5;
            String $this$cache$iv2;
            Object object6;
            Object object7;
            Object object8;
            MutableState value$iv2;
            Object object9;
            MutableState mutableState;
            Object object10;
            Composer $this$cache$iv3;
            Object it$iv;
            if ((n & 0x80) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1900990521, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
            }
            if ((it$iv = ($this$cache$iv3 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object10 = value$iv3;
            } else {
                object10 = it$iv;
            }
            MutableState searchQuery$delegate = mutableState = (MutableState)object10;
            Composer $this$cache$iv4 = $composer;
            Object it$iv2 = $this$cache$iv4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)((Object)SortOrder.NEWEST), null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object9 = value$iv4;
            } else {
                object9 = it$iv2;
            }
            $this$cache$iv3 = (MutableState)object9;
            MutableState sortOrder$delegate = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            Object it$iv3 = $this$cache$iv5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                object8 = value$iv2;
            } else {
                object8 = it$iv3;
            }
            $this$cache$iv4 = (MutableState)object8;
            MutableState showSortMenu$delegate = $this$cache$iv4;
            Composer $this$cache$iv6 = $composer;
            Object it$iv4 = $this$cache$iv6.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotIntStateKt.mutableIntStateOf((int)30);
                $this$cache$iv6.updateRememberedValue((Object)value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv4;
            }
            $this$cache$iv5 = (MutableIntState)object7;
            MutableIntState pageSize$delegate = $this$cache$iv5;
            Composer $this$cache$iv7 = $composer;
            Object it$iv5 = $this$cache$iv7.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableIntState value$iv5 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv7.updateRememberedValue((Object)value$iv5);
                object6 = value$iv5;
            } else {
                object6 = it$iv5;
            }
            $this$cache$iv6 = (MutableIntState)object6;
            MutableIntState currentPage$delegate = $this$cache$iv6;
            boolean showPagination = episodes.size() > 30;
            it$iv4 = $composer;
            boolean invalid$iv22 = (($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changed(allEpisodes)) | (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changed((Object)lastProgress));
            Object it$iv6 = $this$cache$iv2.rememberedValue();
            if (invalid$iv22 || it$iv6 == Composer.Companion.getEmpty()) {
                EpisodeResumeAction value$iv6 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(allEpisodes, lastProgress);
                $this$cache$iv2.updateRememberedValue((Object)value$iv6);
                object5 = value$iv6;
            } else {
                object5 = it$iv6;
            }
            it$iv3 = (EpisodeResumeAction)object5;
            EpisodeResumeAction resumeAction = it$iv3;
            $this$cache$iv2 = EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)searchQuery$delegate);
            SortOrder invalid$iv22 = EpisodeGridKt.EpisodeGrid$lambda$4((MutableState<SortOrder>)sortOrder$delegate);
            it$iv6 = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changed(episodes)) | $composer.changed((Object)$this$cache$iv2) | $composer.changed(((Enum)invalid$iv22).ordinal());
            Object it$iv7 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                State value$iv7 = SnapshotStateKt.derivedStateOf(() -> EpisodeGridKt.EpisodeGrid$lambda$16$0(episodes, searchQuery$delegate, sortOrder$delegate));
                $this$cache$iv.updateRememberedValue((Object)value$iv7);
                object4 = value$iv7;
            } else {
                object4 = it$iv7;
            }
            invalid$iv22 = (State)object4;
            State filteredEpisodes$delegate = invalid$iv22;
            int totalPages = showPagination ? RangesKt.coerceAtLeast((int)((EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate).size() + EpisodeGridKt.EpisodeGrid$lambda$10(pageSize$delegate) - 1) / EpisodeGridKt.EpisodeGrid$lambda$10(pageSize$delegate)), (int)1) : 1;
            int safePage = RangesKt.coerceIn((int)EpisodeGridKt.EpisodeGrid$lambda$13(currentPage$delegate), (int)0, (int)RangesKt.coerceAtLeast((int)(totalPages - 1), (int)0));
            if (safePage != EpisodeGridKt.EpisodeGrid$lambda$13(currentPage$delegate)) {
                EpisodeGridKt.EpisodeGrid$lambda$14(currentPage$delegate, safePage);
            }
            if (showPagination) {
                int start2 = safePage * EpisodeGridKt.EpisodeGrid$lambda$10(pageSize$delegate);
                int end = RangesKt.coerceAtMost((int)(start2 + EpisodeGridKt.EpisodeGrid$lambda$10(pageSize$delegate)), (int)EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate).size());
                list = start2 < EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate).size() ? EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate).subList(start2, end) : CollectionsKt.emptyList();
            } else {
                list = EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate);
            }
            List<Episode> displayedEpisodes = list;
            Modifier start2 = modifier;
            it$iv7 = $composer;
            int $changed$iv = 0xE & $dirty >> 21;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (resumeAction == null) {
                $composer4.startReplaceGroup(-1797652096);
                $composer4.endReplaceGroup();
            } else {
                Object object11;
                void $this$cache$iv8;
                $composer4.startReplaceGroup(-1797652095);
                action = resumeAction;
                String string2 = resumeAction.getLabel();
                localMap$iv$iv2 = $composer4;
                boolean invalid$iv3 = ($dirty & 0x70000) == 131072 | $composer.changedInstance((Object)action);
                it$iv22 = $this$cache$iv8.rememberedValue();
                if (invalid$iv3 || it$iv22 == Composer.Companion.getEmpty()) {
                    $this$Layout_u24lambda_u240$iv$iv = string2;
                    string2 = $this$Layout_u24lambda_u240$iv$iv;
                    Function0 value$iv8 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$0$0$0(onEpisodeClick, action);
                    $this$cache$iv8.updateRememberedValue((Object)value$iv8);
                    object11 = value$iv8;
                } else {
                    object11 = it$iv22;
                }
                it$iv22 = (Function0)object11;
                EpisodeGridKt.LastWatchedCard(string2, (Function0<Unit>)it$iv22, (Composer)$composer4, 0);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer4, (int)6);
                $composer4.endReplaceGroup();
            }
            Modifier value$iv8 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            action = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical it$iv22 = Alignment.Companion.getCenterVertically();
            void $composer$iv4 = $composer4;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            $this$Layout_u24lambda_u240$iv$iv = measurePolicy$iv3;
            void $composer$iv$iv2 = $composer$iv4;
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            Modifier $composer$iv5 = $composer$iv$iv$iv2;
            RowScope $this$EpisodeGrid_u24lambda_u2418_u241 = (RowScope)RowScopeInstance.INSTANCE;
            String string3 = EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)searchQuery$delegate);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, null, null, null, 123, null);
            Object object12 = OutlinedTextFieldDefaults.INSTANCE;
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU();
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = Color.Companion.getWhite-0d7_KjU();
            long l4 = Color.Companion.getWhite-0d7_KjU();
            long l5 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU();
            long l6 = Color.Companion.getGray-0d7_KjU();
            long l7 = Color.Companion.getGray-0d7_KjU();
            TextFieldColors textFieldColors = object12.colors-0hiis_0(l3, l4, 0L, 0L, 0L, 0L, 0L, 0L, l5, 0L, null, l, l2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l6, l7, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (Composer)$composer3, 54, 384, 0x6C00000, 0, 3072, 1744824060, 4095);
            object12 = SizeKt.height-3ABfNKs((Modifier)RowScope.weight$default((RowScope)$this$EpisodeGrid_u24lambda_u2418_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)52.0f));
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f));
            String string4 = string3;
            void $this$cache$iv9 = $composer3;
            Object it$iv8 = $this$cache$iv9.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                String string5;
                string4 = string5 = string4;
                Function1 value$iv9 = arg_0 -> EpisodeGridKt.EpisodeGrid$lambda$18$1$0$0(searchQuery$delegate, currentPage$delegate, arg_0);
                $this$cache$iv9.updateRememberedValue((Object)value$iv9);
                object3 = value$iv9;
            } else {
                object3 = it$iv8;
            }
            Function1 function1 = (Function1)object3;
            OutlinedTextFieldKt.OutlinedTextField((String)string4, (Function1)function1, (Modifier)object12, (boolean)false, (boolean)false, null, null, ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$1715763590$KawaiiAnimesKMP_composeApp(), ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$-749997369$KawaiiAnimesKMP_composeApp(), null, null, null, null, (boolean)false, null, (KeyboardOptions)keyboardOptions, null, (boolean)true, (int)0, (int)0, null, (Shape)((Shape)roundedCornerShape), (TextFieldColors)textFieldColors, (Composer)$composer3, (int)113246256, (int)0xC30000, (int)0, (int)1932920);
            void $composer$iv6 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Modifier modifier2 = modifier$iv;
            MeasurePolicy measurePolicy = measurePolicy$iv4;
            Function0 $composer$iv$iv3 = $composer$iv6;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var103_86 = $composer$iv = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            void $this$cache$iv10 = $composer2;
            Object it$iv9 = $this$cache$iv10.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv = () -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$0$0(showSortMenu$delegate);
                $this$cache$iv10.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv9;
            }
            Object object13 = (Function0)object2;
            IconButtonKt.IconButton((Function0)object13, null, (boolean)false, null, null, null, ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$-1282318341$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)1572870, (int)62);
            MutableState mutableState2 = showSortMenu$delegate;
            State state2 = (State)mutableState2;
            boolean bl = (Boolean)state2.getValue();
            $this$cache$iv10 = $composer2;
            it$iv9 = $this$cache$iv10.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                boolean bl2 = bl;
                Function0 function04 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$1$0(showSortMenu$delegate);
                bl = bl2;
                value$iv = function04;
                $this$cache$iv10.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv9;
            }
            object13 = (Function0)object;
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew((boolean)bl, (Function0)object13, null, (long)0L, null, null, null, (long)0L, (float)0.0f, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-14359148, (boolean)true, (arg_0, arg_1, arg_2) -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$2(sortOrder$delegate, currentPage$delegate, showSortMenu$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)48, (int)48, (int)2044);
            $composer$iv$iv$iv3.endNode();
            TextKt.Text-Nvy7gAk((String)(EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)filteredEpisodes$delegate).size() + " eps"), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer4, (int)6);
            if (displayedEpisodes.isEmpty()) {
                $composer4.startReplaceGroup(-1794457421);
                $composer3 = !StringsKt.isBlank((CharSequence)EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)searchQuery$delegate)) ? "Sin resultados para \"" + EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)searchQuery$delegate) + "\"" : "Sin episodios";
                long l8 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                localMap$iv$iv2 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)32.0f), (int)1, null);
                TextKt.Text-Nvy7gAk((String)$composer3, (Modifier)localMap$iv$iv2, (long)l8, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer4, (int)432, (int)0, (int)262136);
                $composer4.endReplaceGroup();
            } else {
                void $composer5;
                void modifier$iv$iv4;
                void modifier$iv2;
                void verticalArrangement$iv2;
                $composer4.startReplaceGroup(-1794118374);
                $composer3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                Modifier compositeKeyHash$iv$iv3 = $composer$iv$iv$iv2 = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)468.0f), (int)1, null), false, null, false, (Composer)$composer4, 3078, 3);
                localMap$iv$iv2 = (Arrangement.Vertical)$composer3;
                Function0 $composer$iv7 = $composer4;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv7, (int)6);
                $composer$iv$iv$iv2 = modifier$iv2;
                horizontalAlignment$iv2 = measurePolicy$iv;
                void $composer$iv$iv4 = $composer$iv7;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                localMap$iv$iv = $composer$iv$iv4.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv4);
                $composer$iv7 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv4 = $composer$iv$iv4;
                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv4.startReusableNode();
                if ($composer$iv$iv$iv4.getInserting()) {
                    void factory$iv$iv$iv4;
                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv4);
                } else {
                    $composer$iv$iv$iv4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                Function0 function05 = $composer$iv7 = $composer$iv$iv$iv4;
                ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                $composer5.startReplaceGroup(-1766918934);
                Iterable $this$forEach$iv = CollectionsKt.chunked((Iterable)displayedEpisodes, (int)5);
                for (Object element$iv : $this$forEach$iv) {
                    void $composer6;
                    void $composer$iv8;
                    void measurePolicy$iv$iv5;
                    void modifier$iv$iv5;
                    void modifier$iv3;
                    void horizontalArrangement$iv2;
                    List rowItems = (List)element$iv;
                    Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    void $composer$iv9 = $composer5;
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv9, (int)6);
                    void var127_128 = modifier$iv3;
                    MeasurePolicy measurePolicy2 = measurePolicy$iv5;
                    void $composer$iv$iv5 = $composer$iv9;
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
                    CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv5);
                    $composer$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    void $composer$iv$iv$iv5 = $composer$iv$iv5;
                    if (!($composer$iv$iv$iv5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv$iv$iv5.startReusableNode();
                    if ($composer$iv$iv$iv5.getInserting()) {
                        void factory$iv$iv$iv5;
                        $composer$iv$iv$iv5.createNode((Function0)factory$iv$iv$iv5);
                    } else {
                        $composer$iv$iv$iv5.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl((Composer)$composer$iv$iv$iv5);
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)materialized$iv$iv5, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void var97_110 = $composer$iv8 = $composer$iv$iv$iv5;
                    RowScope $this$EpisodeGrid_u24lambda_u2418_u242_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
                    $composer6.startReplaceGroup(-879914627);
                    Iterable $this$forEach$iv2 = rowItems;
                    for (Object element$iv2 : $this$forEach$iv2) {
                        Object object14;
                        Function0 function06;
                        Object object15;
                        Function0 value$iv10;
                        Function0 function07;
                        void $this$cache$iv11;
                        Episode episode = (Episode)element$iv2;
                        List list2 = episodeLanguages.get(episode.getId());
                        if (list2 == null) {
                            list2 = CollectionsKt.emptyList();
                        }
                        List languages = list2;
                        boolean isViewed = viewedEpisodeIds.contains(episode.getId());
                        Episode episode2 = episode;
                        List list3 = languages;
                        boolean bl3 = isViewed;
                        void var106_116 = $composer6;
                        boolean invalid$iv4 = ($dirty & 0x70000) == 131072 | $composer.changedInstance((Object)episode);
                        Object it$iv10 = $this$cache$iv11.rememberedValue();
                        if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                            boolean bl4 = bl3;
                            object13 = list3;
                            Episode episode3 = episode2;
                            function07 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$2$0$0$0$0$0(onEpisodeClick, episode);
                            episode2 = episode3;
                            list3 = object13;
                            bl3 = bl4;
                            value$iv10 = function07;
                            $this$cache$iv11.updateRememberedValue((Object)value$iv10);
                            object15 = value$iv10;
                        } else {
                            object15 = it$iv10;
                        }
                        Function0 function08 = function06 = (Function0)object15;
                        $this$cache$iv11 = $composer6;
                        invalid$iv4 = ($dirty & 0x380000) == 0x100000 | $composer.changedInstance((Object)episode);
                        it$iv10 = $this$cache$iv11.rememberedValue();
                        if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                            function07 = function08;
                            boolean bl5 = bl3;
                            object13 = list3;
                            Episode episode4 = episode2;
                            Function0 function09 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$2$0$0$0$1$0(onToggleViewed, episode);
                            episode2 = episode4;
                            list3 = object13;
                            bl3 = bl5;
                            function08 = function07;
                            value$iv10 = function09;
                            $this$cache$iv11.updateRememberedValue((Object)value$iv10);
                            object14 = value$iv10;
                        } else {
                            object14 = it$iv10;
                        }
                        function06 = (Function0)object14;
                        EpisodeGridKt.EpisodeCard(episode2, list3, bl3, (Function0<Unit>)function08, (Function0<Unit>)function06, RowScope.weight$default((RowScope)$this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer6, Episode.$stable, 0);
                    }
                    $composer6.endReplaceGroup();
                    $composer6.startReplaceGroup(-879893453);
                    int n4 = 5 - rowItems.size();
                    for (int i = 0; i < n4; ++i) {
                        SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer6, (int)0);
                    }
                    $composer6.endReplaceGroup();
                    $composer$iv$iv$iv5.endNode();
                }
                $composer5.endReplaceGroup();
                $composer$iv$iv$iv4.endNode();
                $composer4.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer4, (int)6);
            if (showPagination) {
                Object object16;
                Object object17;
                Function0 value$iv11;
                $composer4.startReplaceGroup(-1792299728);
                measurePolicy$iv$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                materialized$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
                Alignment.Vertical $composer$iv$iv4 = Alignment.Companion.getCenterVertically();
                $composer$iv4 = $composer4;
                measurePolicy$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
                $composer$iv$iv2 = $composer$iv4;
                int compositeKeyHash$iv$iv222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    $composer$iv$iv$iv2.createNode(factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv5 = $composer$iv$iv$iv2;
                RowScope cfr_ignored_3 = (RowScope)RowScopeInstance.INSTANCE;
                Object $this$cache$iv12 = $composer3;
                Object it$iv11 = $this$cache$iv12.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    value$iv11 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$3$0$0(currentPage$delegate);
                    $this$cache$iv12.updateRememberedValue((Object)value$iv11);
                    object17 = value$iv11;
                } else {
                    object17 = it$iv11;
                }
                Object object18 = (Function0)object17;
                IconButtonKt.IconButton((Function0)object18, null, (EpisodeGridKt.EpisodeGrid$lambda$13(currentPage$delegate) > 0 ? 1 : 0) != 0, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)573501103, (boolean)true, (arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$18$3$1(currentPage$delegate, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)1572870, (int)58);
                object18 = "P\u00e1g " + (EpisodeGridKt.EpisodeGrid$lambda$13(currentPage$delegate) + 1) + " / " + totalPages;
                long l9 = Color.Companion.getWhite-0d7_KjU();
                long l10 = TextUnitKt.getSp((int)14);
                Modifier modifier4 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
                TextKt.Text-Nvy7gAk((String)object18, (Modifier)modifier4, (long)l9, null, (long)l10, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)25008, (int)0, (int)262120);
                $this$cache$iv12 = $composer3;
                boolean invalid$iv5 = $composer3.changed(totalPages);
                it$iv11 = $this$cache$iv12.rememberedValue();
                if (invalid$iv5 || it$iv11 == Composer.Companion.getEmpty()) {
                    value$iv11 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$3$2$0(totalPages, currentPage$delegate);
                    $this$cache$iv12.updateRememberedValue((Object)value$iv11);
                    object16 = value$iv11;
                } else {
                    object16 = it$iv11;
                }
                object18 = (Function0)object16;
                IconButtonKt.IconButton((Function0)object18, null, (EpisodeGridKt.EpisodeGrid$lambda$13(currentPage$delegate) < totalPages - 1 ? 1 : 0) != 0, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)820719192, (boolean)true, (arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$18$3$3(totalPages, currentPage$delegate, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)0x180000, (int)58);
                $composer$iv$iv$iv2.endNode();
                $composer3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                $composer$iv$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
                Alignment.Vertical compositeKeyHash$iv$iv222 = Alignment.Companion.getCenterVertically();
                $composer$iv4 = $composer4;
                measurePolicy$iv$iv3 = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
                $composer$iv$iv2 = $composer$iv4;
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    $composer$iv$iv$iv2.createNode(factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv5 = $composer$iv$iv$iv2;
                RowScope cfr_ignored_4 = (RowScope)RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)"Mostrar: ", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24966, (int)0, (int)262122);
                $composer3.startReplaceGroup(1543138250);
                Iterable $this$forEach$iv = PAGE_SIZES;
                for (Object element$iv : $this$forEach$iv) {
                    Object object19;
                    void $this$cache$iv13;
                    int size = ((Number)element$iv).intValue();
                    boolean isSelected = EpisodeGridKt.EpisodeGrid$lambda$10(pageSize$delegate) == size;
                    object18 = $composer3;
                    boolean invalid$iv6 = $composer3.changed(size);
                    Object it$iv12 = $this$cache$iv13.rememberedValue();
                    if (invalid$iv6 || it$iv12 == Composer.Companion.getEmpty()) {
                        Function0 value$iv12 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$4$0$0$0(size, pageSize$delegate, currentPage$delegate);
                        $this$cache$iv13.updateRememberedValue((Object)value$iv12);
                        object19 = value$iv12;
                    } else {
                        object19 = it$iv12;
                    }
                    Function0 function010 = (Function0)object19;
                    ButtonKt.TextButton((Function0)function010, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)82807681, (boolean)true, (arg_0, arg_1, arg_2) -> EpisodeGridKt.EpisodeGrid$lambda$18$4$0$1(size, isSelected, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)0x30000000, (int)510);
                }
                $composer3.endReplaceGroup();
                $composer$iv$iv$iv2.endNode();
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-1790101921);
                $composer4.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            List<Episode> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$19(list, (WatchProgress)var1_1, (List)var2_2, (Map)var3_3, viewedEpisodeIds, onEpisodeClick, onToggleViewed, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=483195656, startOffset=13365, endOffset=14095)
    private static final void LastWatchedCard(String label, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(483195656);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)483195656, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.LastWatchedCard (EpisodeGrid.kt:325)");
            }
            Modifier modifier = ClickableKt.clickable-oSLSa3U$default((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)CARD_HEIGHT), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)Color.copy-wmQWz5c$default((long)WatchedGreen, (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)WatchedGreen, (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (boolean)false, null, null, null, onClick, (int)15, null);
            Alignment alignment = Alignment.Companion.getCenterStart();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
            alignment = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleSmall(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null);
            long l = WatchedGreen;
            TextKt.Text-Nvy7gAk((String)label, (Modifier)modifier2, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)alignment, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty), (int)0, (int)131064);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeGridKt.LastWatchedCard$lambda$1(string2, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-914290798, startOffset=14410, endOffset=16410)
    private static final void EpisodeCard(Episode episode, List<? extends AnimeLanguage> languages, boolean isViewed, Function0<Unit> onClick, Function0<Unit> onLongClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty2;
        block31: {
            int n2;
            int n3;
            block30: {
                block29: {
                    $composer = $composer.startRestartGroup(-914290798);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)episode) : $composer.changedInstance((Object)episode)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= (($changed & 0x40) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changed(isViewed) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty2 |= $composer.changedInstance(onClick) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty2 |= $composer.changedInstance(onLongClick) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block29;
                    n3 = $dirty2;
                    n2 = 196608;
                    break block30;
                }
                if (($changed & 0x30000) != 0) break block31;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x12493) != 74898, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            Modifier verticalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Modifier modifier$iv;
            void contentAlignment$iv;
            long l;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-914290798, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeCard (EpisodeGrid.kt:363)");
            }
            if (isViewed) {
                $composer.startReplaceGroup(1045650689);
                $composer.endReplaceGroup();
                l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            } else {
                $composer.startReplaceGroup(1045703327);
                long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU();
                $composer.endReplaceGroup();
                l = l2;
            }
            long bgColor = l;
            float contentAlpha = isViewed ? 0.5f : 1.0f;
            Modifier modifier2 = AlphaKt.alpha((Modifier)ClickableKt.combinedClickable-hoGz1lA$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)modifier, (float)CARD_HEIGHT), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)bgColor, null, (int)2, null).then(isViewed ? BorderKt.border-xT4_qwU((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.15f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))) : (Modifier)Modifier.Companion), (boolean)false, null, null, null, onLongClick, null, (boolean)false, null, onClick, (int)239, null), (float)contentAlpha);
            Alignment $dirty2 = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void var11_22 = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            materialized$iv$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical compositeKeyHash$iv$iv22 = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
            $composer$iv2 = $composer3;
            modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)54);
            verticalArrangement$iv = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv4222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Object materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv4222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv2 = "Ep. " + episode.getNumber();
            TextStyle compositeKeyHash$iv$iv4222 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleSmall();
            localMap$iv$iv2 = FontWeight.Companion.getSemiBold();
            long l3 = TextUnitKt.getSp((int)14);
            $this$Layout_u24lambda_u240$iv$iv2 = TextStyle.copy-p1EtxEg$default((TextStyle)compositeKeyHash$iv$iv4222, (long)0L, (long)l3, (FontWeight)localMap$iv$iv2, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFF9, null);
            long l4 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnSurface-0d7_KjU();
            int compositeKeyHash$iv$iv4222 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)materialized$iv$iv2, null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)compositeKeyHash$iv$iv4222), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$this$Layout_u24lambda_u240$iv$iv2, (Composer)$composer2, (int)0, (int)0, (int)130042);
            if (!((Collection)languages).isEmpty()) {
                void $composer4;
                void $composer$iv4;
                void measurePolicy$iv$iv3;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                $composer2.startReplaceGroup(144982633);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f)), (Composer)$composer2, (int)6);
                $this$Layout_u24lambda_u240$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
                Alignment.Vertical compositeKeyHash$iv$iv4222 = Alignment.Companion.getCenterVertically();
                void $composer$iv5 = $composer2;
                Modifier modifier$iv2 = (Modifier)Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)54);
                void $composer$iv$iv3 = $composer$iv5;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var65_31 = $composer$iv4 = $composer$iv$iv$iv3;
                RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                $composer4.startReplaceGroup(700215604);
                Iterable $this$sortedBy$iv = languages;
                for (AnimeLanguage lang : CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (AnimeLanguage)((Object)a);
                        AnimeLanguage it = (AnimeLanguage)((Object)comparable);
                        comparable = (Comparable)((Object)((AnimeLanguage)((Object)a)).getCode());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var1_1.getCode())));
                    }
                })) {
                    LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY(lang, null, Dp.constructor-impl((float)16.0f), Dp.constructor-impl((float)11.0f), Dp.constructor-impl((float)2.0f), (Composer)$composer4, 28032, 2);
                }
                $composer4.endReplaceGroup();
                $composer$iv$iv$iv3.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(145423732);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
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
            Episode episode2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeGridKt.EpisodeCard$lambda$1(episode2, (List)var1_1, (boolean)var2_2, (Function0)var3_3, onLongClick, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final String EpisodeGrid$lambda$1(MutableState<String> $searchQuery$delegate) {
        State state2 = (State)$searchQuery$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void EpisodeGrid$lambda$2(MutableState<String> $searchQuery$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final SortOrder EpisodeGrid$lambda$4(MutableState<SortOrder> $sortOrder$delegate) {
        State state2 = (State)$sortOrder$delegate;
        return (SortOrder)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void EpisodeGrid$lambda$5(MutableState<SortOrder> $sortOrder$delegate, SortOrder sortOrder) {
        void var1_1;
        MutableState<SortOrder> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean EpisodeGrid$lambda$7(MutableState<Boolean> $showSortMenu$delegate) {
        State state2 = (State)$showSortMenu$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void EpisodeGrid$lambda$8(MutableState<Boolean> $showSortMenu$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int EpisodeGrid$lambda$10(MutableIntState $pageSize$delegate) {
        MutableIntState mutableIntState = (IntState)$pageSize$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void EpisodeGrid$lambda$11(MutableIntState $pageSize$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final int EpisodeGrid$lambda$13(MutableIntState $currentPage$delegate) {
        MutableIntState mutableIntState = (IntState)$currentPage$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void EpisodeGrid$lambda$14(MutableIntState $currentPage$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final List<Episode> EpisodeGrid$lambda$17(State<? extends List<Episode>> $filteredEpisodes$delegate) {
        State<? extends List<Episode>> state2 = $filteredEpisodes$delegate;
        return (List)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final List EpisodeGrid$lambda$16$0(List $episodes, MutableState $searchQuery$delegate, MutableState $sortOrder$delegate) {
        void var2_2;
        void var1_1;
        Iterable<Episode> filtered = EpisodeNavigationPolicyKt.filterEpisodesByNumber($episodes, EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)var1_1));
        switch (WhenMappings.$EnumSwitchMapping$0[EpisodeGridKt.EpisodeGrid$lambda$4((MutableState<SortOrder>)var2_2).ordinal()]) {
            case 1: {
                filtered = filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Episode)b;
                        Episode it = (Episode)((Object)comparable);
                        comparable = Integer.valueOf(((Episode)b).getNumber());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getNumber()));
                    }
                });
            }
            case 2: {
                Iterable<Episode> iterable;
                iterable = iterable;
                return CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (Episode)a;
                        Episode it = (Episode)((Object)comparable);
                        comparable = Integer.valueOf(((Episode)a).getNumber());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getNumber()));
                    }
                });
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeGrid$lambda$18$0$0$0(Function1 $onEpisodeClick, EpisodeResumeAction $action) {
        void var1_1;
        $onEpisodeClick.invoke((Object)var1_1.getEpisode());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeGrid$lambda$18$1$0$0(MutableState $searchQuery$delegate, MutableIntState $currentPage$delegate, String it) {
        void var1_1;
        String string2;
        CharSequence $this$filterTo$iv$iv;
        CharSequence $this$filter$iv;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        MutableState mutableState = $searchQuery$delegate;
        $searchQuery$delegate = it;
        MutableState mutableState2 = mutableState;
        $this$filter$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        string2 = ((StringBuilder)((Object)string2)).toString();
        CharSequence charSequence = mutableState2;
        charSequence.setValue(string2);
        EpisodeGridKt.EpisodeGrid$lambda$14((MutableIntState)var1_1, 0);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$1$1$0$0(MutableState $showSortMenu$delegate) {
        EpisodeGridKt.EpisodeGrid$lambda$8((MutableState<Boolean>)$showSortMenu$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$1$1$1$0(MutableState $showSortMenu$delegate) {
        EpisodeGridKt.EpisodeGrid$lambda$8((MutableState<Boolean>)$showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=698740509, startOffset=7685, endOffset=8081)
    private static final Unit EpisodeGrid$lambda$18$1$1$2$0$0(SortOrder $order, MutableState $sortOrder$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            long l;
            SortOrder sortOrder;
            void var1_1;
            FontWeight fontWeight;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)698740509, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:185)");
            }
            String string2 = $order.getLabel();
            FontWeight fontWeight2 = fontWeight = EpisodeGridKt.EpisodeGrid$lambda$4((MutableState<SortOrder>)$sortOrder$delegate) == $order ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
            if (EpisodeGridKt.EpisodeGrid$lambda$4((MutableState<SortOrder>)var1_1) == sortOrder) {
                $composer.startReplaceGroup(1474740674);
                long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                l = l2;
            } else {
                $composer.startReplaceGroup(1474741224);
                $composer.endReplaceGroup();
                l = Color.Companion.getUnspecified-0d7_KjU();
            }
            long l3 = l;
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l3, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262074);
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
    private static final Unit EpisodeGrid$lambda$18$1$1$2$0$1$0(SortOrder $order, MutableState $sortOrder$delegate, MutableIntState $currentPage$delegate, MutableState $showSortMenu$delegate) {
        void var3_3;
        void var2_2;
        SortOrder sortOrder;
        SortOrder sortOrder2 = sortOrder;
        sortOrder = $sortOrder$delegate;
        sortOrder.setValue((Object)sortOrder2);
        EpisodeGridKt.EpisodeGrid$lambda$14((MutableIntState)var2_2, 0);
        EpisodeGridKt.EpisodeGrid$lambda$8((MutableState<Boolean>)var3_3, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-14359148, startOffset=7549, endOffset=8370)
    private static final Unit EpisodeGrid$lambda$18$1$1$2(MutableState $sortOrder$delegate, MutableIntState $currentPage$delegate, MutableState $showSortMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$DropdownMenu, (String)"$this$DropdownMenu");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-14359148, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:182)");
            }
            Object object = (Iterable)SortOrder.getEntries();
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                Object $changed2 = object.next();
                SortOrder order = (SortOrder)((Object)$changed2);
                Function2 function2 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)698740509, (boolean)true, (arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$2$0$0(order, $sortOrder$delegate, arg_0, arg_1), (Composer)$composer, (int)54);
                Composer composer = $composer;
                boolean invalid$iv = $composer.changed(((Enum)order).ordinal());
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Function2 function22;
                    function2 = function22 = function2;
                    Function0 value$iv = () -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$2$0$1$0(order, $sortOrder$delegate, $currentPage$delegate, $showSortMenu$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function0 function0 = (Function0)object2;
                SkikoMenu_skikoKt.DropdownMenuItem((Function2)function2, (Function0)function0, null, null, null, (boolean)false, null, null, null, (Composer)$composer, (int)6, (int)508);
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
    private static final Unit EpisodeGrid$lambda$18$2$0$0$0$0$0(Function1 $onEpisodeClick, Episode $episode) {
        void var1_1;
        $onEpisodeClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeGrid$lambda$18$2$0$0$0$1$0(Function1 $onToggleViewed, Episode $episode) {
        void var1_1;
        $onToggleViewed.invoke((Object)var1_1.getId());
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$3$0$0(MutableIntState $currentPage$delegate) {
        MutableIntState mutableIntState = $currentPage$delegate;
        EpisodeGridKt.EpisodeGrid$lambda$14(mutableIntState, RangesKt.coerceAtLeast((int)(EpisodeGridKt.EpisodeGrid$lambda$13(mutableIntState) - 1), (int)0));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=573501103, startOffset=11248, endOffset=11493)
    private static final Unit EpisodeGrid$lambda$18$3$1(MutableIntState $currentPage$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            MutableIntState mutableIntState;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)573501103, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:267)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowBackKt.getArrowBack((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)"Anterior", null, (long)(EpisodeGridKt.EpisodeGrid$lambda$13(mutableIntState) > 0 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU()), (Composer)$composer, (int)48, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$3$2$0(int $totalPages, MutableIntState $currentPage$delegate) {
        int n;
        MutableIntState mutableIntState = $currentPage$delegate;
        EpisodeGridKt.EpisodeGrid$lambda$14(mutableIntState, RangesKt.coerceAtMost((int)(EpisodeGridKt.EpisodeGrid$lambda$13(mutableIntState) + 1), (int)(n - 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=820719192, startOffset=11953, endOffset=12215)
    private static final Unit EpisodeGrid$lambda$18$3$3(int $totalPages, MutableIntState $currentPage$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            int n;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)820719192, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:285)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowForwardKt.getArrowForward((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)"Siguiente", null, (long)(EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)var1_1) < n - 1 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU()), (Composer)$composer, (int)48, (int)4);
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
    private static final Unit EpisodeGrid$lambda$18$4$0$0$0(int $size, MutableIntState $pageSize$delegate, MutableIntState $currentPage$delegate) {
        void var2_4;
        int n;
        int n2 = n;
        MutableIntState mutableIntState = $pageSize$delegate;
        mutableIntState.setIntValue(n2);
        EpisodeGridKt.EpisodeGrid$lambda$14((MutableIntState)var2_4, 0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=82807681, startOffset=12710, endOffset=13105)
    private static final Unit EpisodeGrid$lambda$18$4$0$1(int $size, boolean $isSelected, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_2;
            long l;
            int n;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)82807681, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:302)");
            }
            String string2 = String.valueOf(n);
            if ($isSelected) {
                $composer.startReplaceGroup(-2026191994);
                long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                l = l2;
            } else {
                $composer.startReplaceGroup(-2026191245);
                $composer.endReplaceGroup();
                l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            }
            long l3 = l;
            FontWeight fontWeight = var1_2 != false ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
            long l4 = TextUnitKt.getSp((int)13);
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l3, null, (long)l4, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24576, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_4;
            var3_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeGrid$lambda$19(List $episodes, WatchProgress $lastProgress, List $allEpisodes, Map $episodeLanguages, Set $viewedEpisodeIds, Function1 $onEpisodeClick, Function1 $onToggleViewed, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block86: {
            ScopeUpdateScope scopeUpdateScope;
            void var1_1;
            int n;
            void var3_3;
            void var2_2;
            List list;
            Set set;
            Function1 function1;
            Function1 function12;
            Modifier modifier;
            Composer composer;
            int n2;
            int n3;
            block85: {
                int n4;
                int n5;
                block84: {
                    block83: {
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                        composer = $composer;
                        modifier = $modifier;
                        function12 = $onToggleViewed;
                        function1 = $onEpisodeClick;
                        set = $viewedEpisodeIds;
                        list = $episodes;
                        Intrinsics.checkNotNullParameter((Object)list, (String)"episodes");
                        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"allEpisodes");
                        Intrinsics.checkNotNullParameter((Object)var3_3, (String)"episodeLanguages");
                        Intrinsics.checkNotNullParameter((Object)set, (String)"viewedEpisodeIds");
                        Intrinsics.checkNotNullParameter((Object)function1, (String)"onEpisodeClick");
                        Intrinsics.checkNotNullParameter((Object)function12, (String)"onToggleViewed");
                        composer = composer.startRestartGroup(1900990521);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= ((n2 & 8) == 0 ? composer.changed((Object)list) : composer.changedInstance((Object)list)) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= ((n2 & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                        }
                        if ((n2 & 0x180) == 0) {
                            n |= ((n2 & 0x200) == 0 ? composer.changed((Object)var2_2) : composer.changedInstance((Object)var2_2)) ? 256 : 128;
                        }
                        if ((n2 & 0xC00) == 0) {
                            n |= ((n2 & 0x1000) == 0 ? composer.changed((Object)var3_3) : composer.changedInstance((Object)var3_3)) ? 2048 : 1024;
                        }
                        if ((n2 & 0x6000) == 0) {
                            n |= ((n2 & 0x8000) == 0 ? composer.changed((Object)set) : composer.changedInstance((Object)set)) ? 16384 : 8192;
                        }
                        if ((n2 & 0x30000) == 0) {
                            n |= composer.changedInstance((Object)function1) ? 131072 : 65536;
                        }
                        if ((n2 & 0x180000) == 0) {
                            n |= composer.changedInstance((Object)function12) ? 0x100000 : 524288;
                        }
                        if ((n3 & 0x80) == 0) break block83;
                        n5 = n;
                        n4 = 0xC00000;
                        break block84;
                    }
                    if ((n2 & 0xC00000) != 0) break block85;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 0x800000 : 0x400000;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x492493) != 0x492492, n & 1)) {
                MeasurePolicy measurePolicy;
                Object object;
                List list2;
                Modifier modifier2;
                Object object2;
                Object object3;
                Function0 function0;
                Object object4;
                Object object5;
                Object object6;
                List<Episode> list3;
                Object object7;
                Object object8;
                Object object9;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Composer composer2;
                Object object19;
                if ((n3 & 0x80) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1900990521, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
                }
                if ((object19 = (composer2 = composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    object18 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    composer2.updateRememberedValue(object18);
                    object17 = object18;
                } else {
                    object17 = object19;
                }
                MutableState mutableState = (MutableState)object17;
                scopeUpdateScope = mutableState;
                Composer composer3 = composer;
                Object object20 = composer3.rememberedValue();
                if (object20 == Composer.Companion.getEmpty()) {
                    object16 = SnapshotStateKt.mutableStateOf$default((Object)((Object)SortOrder.NEWEST), null, (int)2, null);
                    composer3.updateRememberedValue(object16);
                    object15 = object16;
                } else {
                    object15 = object20;
                }
                composer2 = (MutableState)object15;
                mutableState = composer2;
                Composer composer4 = composer;
                object18 = composer4.rememberedValue();
                if (object18 == Composer.Companion.getEmpty()) {
                    object14 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    composer4.updateRememberedValue(object14);
                    object13 = object14;
                } else {
                    object13 = object18;
                }
                composer3 = object13;
                composer2 = object13;
                object19 = composer;
                object16 = object19.rememberedValue();
                if (object16 == Composer.Companion.getEmpty()) {
                    object14 = SnapshotIntStateKt.mutableIntStateOf((int)30);
                    object19.updateRememberedValue(object14);
                    object12 = object14;
                } else {
                    object12 = object16;
                }
                composer3 = composer4 = (MutableIntState)object12;
                object20 = composer;
                object14 = object20.rememberedValue();
                if (object14 == Composer.Companion.getEmpty()) {
                    object11 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                    object20.updateRememberedValue(object11);
                    object10 = object11;
                } else {
                    object10 = object14;
                }
                object19 = (MutableIntState)object10;
                composer4 = object19;
                boolean bl = list.size() > 30;
                object16 = composer;
                boolean bl2 = ((n & 0x380) == 256 || (n & 0x200) != 0 && composer.changed((Object)var2_2)) | ((n & 0x70) == 32 || (n & 0x40) != 0 && composer.changed((Object)var1_1));
                object11 = object16.rememberedValue();
                if (bl2 || object11 == Composer.Companion.getEmpty()) {
                    object9 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction((List<Episode>)var2_2, (WatchProgress)var1_1);
                    object16.updateRememberedValue(object9);
                    object8 = object9;
                } else {
                    object8 = object11;
                }
                object18 = (EpisodeResumeAction)object8;
                object20 = object18;
                object16 = EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)scopeUpdateScope);
                SortOrder sortOrder = EpisodeGridKt.EpisodeGrid$lambda$4((MutableState<SortOrder>)mutableState);
                object11 = composer;
                boolean bl3 = ((n & 0xE) == 4 || (n & 8) != 0 && composer.changed((Object)list)) | composer.changed(object16) | composer.changed(((Enum)sortOrder).ordinal());
                object9 = object11.rememberedValue();
                if (bl3 || object9 == Composer.Companion.getEmpty()) {
                    State state2 = SnapshotStateKt.derivedStateOf(() -> EpisodeGridKt.EpisodeGrid$lambda$16$0(list, (MutableState)scopeUpdateScope, mutableState));
                    object11.updateRememberedValue((Object)state2);
                    object7 = state2;
                } else {
                    object7 = object9;
                }
                sortOrder = (State)object7;
                object18 = sortOrder;
                int n6 = bl ? RangesKt.coerceAtLeast((int)((EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18).size() + EpisodeGridKt.EpisodeGrid$lambda$10((MutableIntState)composer3) - 1) / EpisodeGridKt.EpisodeGrid$lambda$10((MutableIntState)composer3)), (int)1) : 1;
                int n7 = RangesKt.coerceIn((int)EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)composer4), (int)0, (int)RangesKt.coerceAtLeast((int)(n6 - 1), (int)0));
                if (n7 != EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)composer4)) {
                    EpisodeGridKt.EpisodeGrid$lambda$14((MutableIntState)composer4, n7);
                }
                if (bl) {
                    int n8 = n7 * EpisodeGridKt.EpisodeGrid$lambda$10((MutableIntState)composer3);
                    int n9 = RangesKt.coerceAtMost((int)(n8 + EpisodeGridKt.EpisodeGrid$lambda$10((MutableIntState)composer3)), (int)EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18).size());
                    list3 = n8 < EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18).size() ? EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18).subList(n8, n9) : CollectionsKt.emptyList();
                } else {
                    list3 = EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18);
                }
                List<Episode> list4 = list3;
                Modifier modifier3 = modifier;
                object9 = composer;
                int n10 = 0xE & n >> 21;
                Object object21 = Arrangement.INSTANCE.getTop();
                Object object22 = Alignment.Companion.getStart();
                object21 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)object21, (Alignment.Horizontal)object22, (Composer)object9, (int)(0xE & n10 >> 3 | 0x70 & n10 >> 3));
                object22 = object9;
                int n11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object22, (int)0));
                CompositionLocalMap compositionLocalMap = object22.getCurrentCompositionLocalMap();
                modifier3 = ComposedModifierKt.materializeModifier((Composer)object22, (Modifier)modifier3);
                Object object23 = ComposeUiNode.Companion.getConstructor();
                if (!(object22.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object22.startReusableNode();
                if (object22.getInserting()) {
                    object22.createNode(object23);
                } else {
                    object22.useNode();
                }
                object23 = Updater.constructor-impl((Composer)object22);
                Updater.set-impl((Composer)object23, (Object)object21, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)object23, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)object23, (Object)n11, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)object23, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)object23, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier3 = object22;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                if (object20 == null) {
                    modifier3.startReplaceGroup(-1797652096);
                    modifier3.endReplaceGroup();
                } else {
                    Object object24;
                    modifier3.startReplaceGroup(-1797652095);
                    object21 = object20;
                    String string2 = ((EpisodeResumeAction)object20).getLabel();
                    compositionLocalMap = modifier3;
                    boolean bl4 = (n & 0x70000) == 131072 | composer.changedInstance(object21);
                    Object object25 = compositionLocalMap.rememberedValue();
                    if (bl4 || object25 == Composer.Companion.getEmpty()) {
                        object23 = string2;
                        string2 = object23;
                        Function0 function02 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$0$0$0(function1, (EpisodeResumeAction)object21);
                        compositionLocalMap.updateRememberedValue((Object)function02);
                        object24 = function02;
                    } else {
                        object24 = object25;
                    }
                    object25 = (Function0)object24;
                    EpisodeGridKt.LastWatchedCard(string2, (Function0<Unit>)object25, (Composer)modifier3, 0);
                    SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)modifier3, (int)6);
                    modifier3.endReplaceGroup();
                }
                Object object26 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                object21 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
                compositionLocalMap = modifier3;
                vertical = RowKt.rowMeasurePolicy((Arrangement.Horizontal)object21, (Alignment.Vertical)vertical, (Composer)compositionLocalMap, (int)54);
                object23 = vertical;
                object21 = compositionLocalMap;
                int n12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object21, (int)0));
                CompositionLocalMap compositionLocalMap2 = object21.getCurrentCompositionLocalMap();
                Modifier modifier4 = ComposedModifierKt.materializeModifier((Composer)object21, (Modifier)object26);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                Object object27 = object21;
                if (!(object27.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object27.startReusableNode();
                if (object27.getInserting()) {
                    object27.createNode(function03);
                } else {
                    object27.useNode();
                }
                Composer composer5 = Updater.constructor-impl((Composer)object27);
                Updater.set-impl((Composer)composer5, (Object)object23, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer5, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)composer5, (Object)n12, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)composer5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)composer5, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                Object object28 = object6 = object27;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                Object object29 = EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)scopeUpdateScope);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, null, null, null, 123, null);
                Object object30 = OutlinedTextFieldDefaults.INSTANCE;
                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)object28, 6).getError-0d7_KjU();
                long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                long l3 = Color.Companion.getWhite-0d7_KjU();
                long l4 = Color.Companion.getWhite-0d7_KjU();
                long l5 = MaterialTheme.INSTANCE.getColorScheme((Composer)object28, 6).getError-0d7_KjU();
                long l6 = Color.Companion.getGray-0d7_KjU();
                long l7 = Color.Companion.getGray-0d7_KjU();
                TextFieldColors textFieldColors = object30.colors-0hiis_0(l3, l4, 0L, 0L, 0L, 0L, 0L, 0L, l5, 0L, null, l, l2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l6, l7, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (Composer)object28, 54, 384, 0x6C00000, 0, 3072, 1744824060, 4095);
                object30 = SizeKt.height-3ABfNKs((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)52.0f));
                RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f));
                String string3 = object29;
                Object object31 = object28;
                Object object32 = object31.rememberedValue();
                if (object32 == Composer.Companion.getEmpty()) {
                    String string4;
                    string3 = string4 = string3;
                    Function1 function13 = arg_0 -> EpisodeGridKt.EpisodeGrid$lambda$18$1$0$0((MutableState)scopeUpdateScope, (MutableIntState)composer4, arg_0);
                    object31.updateRememberedValue((Object)function13);
                    object5 = function13;
                } else {
                    object5 = object32;
                }
                Function1 function14 = (Function1)object5;
                OutlinedTextFieldKt.OutlinedTextField((String)string3, (Function1)function14, (Modifier)object30, (boolean)false, (boolean)false, null, null, ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$1715763590$KawaiiAnimesKMP_composeApp(), ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$-749997369$KawaiiAnimesKMP_composeApp(), null, null, null, null, (boolean)false, null, (KeyboardOptions)keyboardOptions, null, (boolean)true, (int)0, (int)0, null, (Shape)((Shape)roundedCornerShape), (TextFieldColors)textFieldColors, (Composer)object28, (int)113246256, (int)0xC30000, (int)0, (int)1932920);
                object30 = object28;
                object29 = (Modifier)Modifier.Companion;
                keyboardOptions = Alignment.Companion.getTopStart();
                object31 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)keyboardOptions, (boolean)false);
                String string5 = object29;
                Object object33 = object31;
                object32 = object30;
                int n13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object32, (int)0));
                CompositionLocalMap compositionLocalMap3 = object32.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)object32, (Modifier)string5);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
                Object object34 = object32;
                if (!(object34.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                object34.startReusableNode();
                if (object34.getInserting()) {
                    object34.createNode(function04);
                } else {
                    object34.useNode();
                }
                Composer composer6 = Updater.constructor-impl((Composer)object34);
                Updater.set-impl((Composer)composer6, (Object)object33, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)composer6, (Object)n13, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)composer6, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                Object object35 = object4 = object34;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                Object object36 = object35;
                Object object37 = object36.rememberedValue();
                if (object37 == Composer.Companion.getEmpty()) {
                    function0 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$0$0((MutableState)composer2);
                    object36.updateRememberedValue((Object)function0);
                    object3 = function0;
                } else {
                    object3 = object37;
                }
                Object object38 = (Function0)object3;
                IconButtonKt.IconButton((Function0)object38, null, (boolean)false, null, null, null, ComposableSingletons$EpisodeGridKt.INSTANCE.getLambda$-1282318341$KawaiiAnimesKMP_composeApp(), (Composer)object35, (int)1572870, (int)62);
                Composer composer7 = composer2;
                State state3 = (State)composer7;
                boolean bl5 = (Boolean)state3.getValue();
                object36 = object35;
                object37 = object36.rememberedValue();
                if (object37 == Composer.Companion.getEmpty()) {
                    boolean bl6 = bl5;
                    Function0 function05 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$1$0((MutableState)composer2);
                    bl5 = bl6;
                    function0 = function05;
                    object36.updateRememberedValue((Object)function0);
                    object2 = function0;
                } else {
                    object2 = object37;
                }
                object38 = (Function0)object2;
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew((boolean)bl5, (Function0)object38, null, (long)0L, null, null, null, (long)0L, (float)0.0f, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-14359148, (boolean)true, (arg_0, arg_1, arg_2) -> EpisodeGridKt.EpisodeGrid$lambda$18$1$1$2(mutableState, (MutableIntState)composer4, (MutableState)composer2, arg_0, arg_1, arg_2), (Composer)object35, (int)54)), (Composer)object35, (int)48, (int)48, (int)2044);
                object34.endNode();
                TextKt.Text-Nvy7gAk((String)(EpisodeGridKt.EpisodeGrid$lambda$17((State<? extends List<Episode>>)object18).size() + " eps"), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)object28, (int)24960, (int)0, (int)262122);
                object27.endNode();
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)modifier3, (int)6);
                if (list4.isEmpty()) {
                    modifier3.startReplaceGroup(-1794457421);
                    object26 = !StringsKt.isBlank((CharSequence)EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)scopeUpdateScope)) ? "Sin resultados para \"" + EpisodeGridKt.EpisodeGrid$lambda$1((MutableState<String>)scopeUpdateScope) + "\"" : "Sin episodios";
                    long l8 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    compositionLocalMap = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)32.0f), (int)1, null);
                    TextKt.Text-Nvy7gAk((String)object26, (Modifier)compositionLocalMap, (long)l8, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier3, (int)432, (int)0, (int)262136);
                    modifier3.endReplaceGroup();
                } else {
                    Alignment.Vertical vertical2;
                    modifier3.startReplaceGroup(-1794118374);
                    object26 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    object21 = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)468.0f), (int)1, null), false, null, false, (Composer)modifier3, 3078, 3);
                    vertical = object21;
                    compositionLocalMap = (Arrangement.Vertical)object26;
                    scopeUpdateScope = modifier3;
                    object26 = Alignment.Companion.getStart();
                    object23 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)compositionLocalMap, (Alignment.Horizontal)object26, (Composer)scopeUpdateScope, (int)6);
                    object21 = vertical;
                    object26 = object23;
                    vertical = scopeUpdateScope;
                    int n14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)vertical, (int)0));
                    function03 = vertical.getCurrentCompositionLocalMap();
                    object27 = ComposedModifierKt.materializeModifier((Composer)vertical, (Modifier)object21);
                    Function0 function06 = ComposeUiNode.Companion.getConstructor();
                    Alignment.Vertical vertical3 = vertical;
                    if (!(vertical3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    vertical3.startReusableNode();
                    if (vertical3.getInserting()) {
                        vertical3.createNode(function06);
                    } else {
                        vertical3.useNode();
                    }
                    Composer composer8 = Updater.constructor-impl((Composer)vertical3);
                    Updater.set-impl((Composer)composer8, (Object)object26, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer8, (Object)function03, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer8, (Object)n14, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer8, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer8, (Object)object27, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Alignment.Vertical vertical4 = vertical2 = vertical3;
                    ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    vertical4.startReplaceGroup(-1766918934);
                    object30 = CollectionsKt.chunked((Iterable)list4, (int)5);
                    modifier2 = object30.iterator();
                    while (modifier2.hasNext()) {
                        Object t = modifier2.next();
                        list2 = (List)t;
                        Modifier modifier6 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                        Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                        Alignment.Vertical vertical5 = vertical4;
                        object = Alignment.Companion.getTop();
                        measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)object, (Composer)vertical5, (int)6);
                        Modifier modifier7 = modifier6;
                        MeasurePolicy measurePolicy2 = measurePolicy;
                        textFieldColors = vertical5;
                        int n15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)textFieldColors, (int)0));
                        string5 = textFieldColors.getCurrentCompositionLocalMap();
                        object33 = ComposedModifierKt.materializeModifier((Composer)textFieldColors, (Modifier)modifier7);
                        object32 = ComposeUiNode.Companion.getConstructor();
                        TextFieldColors textFieldColors2 = textFieldColors;
                        if (!(textFieldColors2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        textFieldColors2.startReusableNode();
                        if (textFieldColors2.getInserting()) {
                            textFieldColors2.createNode((Function0)object32);
                        } else {
                            textFieldColors2.useNode();
                        }
                        Composer composer9 = Updater.constructor-impl((Composer)textFieldColors2);
                        Updater.set-impl((Composer)composer9, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)composer9, (Object)string5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl((Composer)composer9, (Object)n15, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl((Composer)composer9, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl((Composer)composer9, (Object)object33, (Function2)ComposeUiNode.Companion.getSetModifier());
                        Function0 function07 = function04 = textFieldColors2;
                        composer6 = (RowScope)RowScopeInstance.INSTANCE;
                        function07.startReplaceGroup(-879914627);
                        Iterable iterable = list2;
                        for (Object t2 : iterable) {
                            Object object39;
                            Function0 function08;
                            Object object40;
                            Function0 function09;
                            Function0 function010;
                            object35 = (Episode)t2;
                            List list5 = (List)var3_3.get(((Episode)object35).getId());
                            if (list5 == null) {
                                list5 = CollectionsKt.emptyList();
                            }
                            List list6 = list5;
                            boolean bl7 = set.contains(((Episode)object35).getId());
                            Object object41 = object35;
                            List list7 = list6;
                            boolean bl8 = bl7;
                            Function0 function011 = function07;
                            boolean bl9 = (n & 0x70000) == 131072 | composer.changedInstance(object35);
                            Object object42 = function011.rememberedValue();
                            if (bl9 || object42 == Composer.Companion.getEmpty()) {
                                boolean bl10 = bl8;
                                object38 = list7;
                                Object object43 = object41;
                                function010 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$2$0$0$0$0$0(function1, (Episode)object35);
                                object41 = object43;
                                list7 = object38;
                                bl8 = bl10;
                                function09 = function010;
                                function011.updateRememberedValue((Object)function09);
                                object40 = function09;
                            } else {
                                object40 = object42;
                            }
                            Function0 function012 = function08 = (Function0)object40;
                            function011 = function07;
                            bl9 = (n & 0x380000) == 0x100000 | composer.changedInstance(object35);
                            object42 = function011.rememberedValue();
                            if (bl9 || object42 == Composer.Companion.getEmpty()) {
                                function010 = function012;
                                boolean bl11 = bl8;
                                object38 = list7;
                                Object object44 = object41;
                                Function0 function013 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$2$0$0$0$1$0(function12, (Episode)object35);
                                object41 = object44;
                                list7 = object38;
                                bl8 = bl11;
                                function012 = function010;
                                function09 = function013;
                                function011.updateRememberedValue((Object)function09);
                                object39 = function09;
                            } else {
                                object39 = object42;
                            }
                            function08 = (Function0)object39;
                            EpisodeGridKt.EpisodeCard((Episode)object41, list7, bl8, (Function0<Unit>)function012, (Function0<Unit>)function08, RowScope.weight$default((RowScope)composer6, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)function07, Episode.$stable, 0);
                        }
                        function07.endReplaceGroup();
                        function07.startReplaceGroup(-879893453);
                        int n16 = 5 - list2.size();
                        for (int i = 0; i < n16; ++i) {
                            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)composer6, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)function07, (int)0);
                        }
                        function07.endReplaceGroup();
                        textFieldColors2.endNode();
                    }
                    vertical4.endReplaceGroup();
                    vertical3.endNode();
                    modifier3.endReplaceGroup();
                }
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)modifier3, (int)6);
                if (bl) {
                    Object object45;
                    Object object46;
                    modifier3.startReplaceGroup(-1792299728);
                    object26 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    object21 = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
                    vertical = Alignment.Companion.getCenterVertically();
                    compositionLocalMap = modifier3;
                    vertical = RowKt.rowMeasurePolicy((Arrangement.Horizontal)object21, (Alignment.Vertical)vertical, (Composer)compositionLocalMap, (int)54);
                    object23 = vertical;
                    object21 = compositionLocalMap;
                    n12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object21, (int)0));
                    compositionLocalMap2 = object21.getCurrentCompositionLocalMap();
                    modifier4 = ComposedModifierKt.materializeModifier((Composer)object21, (Modifier)object26);
                    function03 = ComposeUiNode.Companion.getConstructor();
                    object27 = object21;
                    if (!(object27.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    object27.startReusableNode();
                    if (object27.getInserting()) {
                        object27.createNode(function03);
                    } else {
                        object27.useNode();
                    }
                    composer5 = Updater.constructor-impl((Composer)object27);
                    Updater.set-impl((Composer)composer5, (Object)object23, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer5, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer5, (Object)n12, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer5, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    object28 = object6 = object27;
                    RowScope cfr_ignored_3 = (RowScope)RowScopeInstance.INSTANCE;
                    object29 = object28;
                    Object object47 = object29.rememberedValue();
                    if (object47 == Composer.Companion.getEmpty()) {
                        list2 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$3$0$0((MutableIntState)composer4);
                        object29.updateRememberedValue((Object)list2);
                        object46 = list2;
                    } else {
                        object46 = object47;
                    }
                    Object object48 = (Function0)object46;
                    IconButtonKt.IconButton((Function0)object48, null, (EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)composer4) > 0 ? 1 : 0) != 0, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)573501103, (boolean)true, (arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$18$3$1((MutableIntState)composer4, arg_0, arg_1), (Composer)object28, (int)54)), (Composer)object28, (int)1572870, (int)58);
                    object48 = "P\u00e1g " + (EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)composer4) + 1) + " / " + n6;
                    long l9 = Color.Companion.getWhite-0d7_KjU();
                    long l10 = TextUnitKt.getSp((int)14);
                    modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f), (float)0.0f, (int)2, null);
                    TextKt.Text-Nvy7gAk((String)object48, (Modifier)modifier2, (long)l9, null, (long)l10, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)object28, (int)25008, (int)0, (int)262120);
                    object29 = object28;
                    boolean bl12 = object28.changed(n6);
                    object47 = object29.rememberedValue();
                    if (bl12 || object47 == Composer.Companion.getEmpty()) {
                        list2 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$3$2$0(n6, (MutableIntState)composer4);
                        object29.updateRememberedValue((Object)list2);
                        object45 = list2;
                    } else {
                        object45 = object47;
                    }
                    object48 = (Function0)object45;
                    IconButtonKt.IconButton((Function0)object48, null, (EpisodeGridKt.EpisodeGrid$lambda$13((MutableIntState)composer4) < n6 - 1 ? 1 : 0) != 0, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)820719192, (boolean)true, (arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$18$3$3(n6, (MutableIntState)composer4, arg_0, arg_1), (Composer)object28, (int)54)), (Composer)object28, (int)0x180000, (int)58);
                    object27.endNode();
                    object26 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    object21 = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
                    vertical = Alignment.Companion.getCenterVertically();
                    compositionLocalMap = modifier3;
                    vertical = RowKt.rowMeasurePolicy((Arrangement.Horizontal)object21, (Alignment.Vertical)vertical, (Composer)compositionLocalMap, (int)54);
                    object23 = vertical;
                    object21 = compositionLocalMap;
                    n12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)object21, (int)0));
                    compositionLocalMap2 = object21.getCurrentCompositionLocalMap();
                    modifier4 = ComposedModifierKt.materializeModifier((Composer)object21, (Modifier)object26);
                    function03 = ComposeUiNode.Companion.getConstructor();
                    object27 = object21;
                    if (!(object27.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    object27.startReusableNode();
                    if (object27.getInserting()) {
                        object27.createNode(function03);
                    } else {
                        object27.useNode();
                    }
                    composer5 = Updater.constructor-impl((Composer)object27);
                    Updater.set-impl((Composer)composer5, (Object)object23, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer5, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer5, (Object)n12, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer5, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    object28 = object6 = object27;
                    RowScope cfr_ignored_4 = (RowScope)RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk((String)"Mostrar: ", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)object28, (int)24966, (int)0, (int)262122);
                    object28.startReplaceGroup(1543138250);
                    object29 = PAGE_SIZES;
                    object30 = object29.iterator();
                    while (object30.hasNext()) {
                        Object object49;
                        object47 = object30.next();
                        int n17 = ((Number)object47).intValue();
                        boolean bl13 = EpisodeGridKt.EpisodeGrid$lambda$10((MutableIntState)composer3) == n17;
                        object48 = object28;
                        boolean bl14 = object28.changed(n17);
                        object = object48.rememberedValue();
                        if (bl14 || object == Composer.Companion.getEmpty()) {
                            Function0 function014 = () -> EpisodeGridKt.EpisodeGrid$lambda$18$4$0$0$0(n17, (MutableIntState)composer3, (MutableIntState)composer4);
                            object48.updateRememberedValue((Object)function014);
                            object49 = function014;
                        } else {
                            object49 = object;
                        }
                        measurePolicy = (Function0)object49;
                        ButtonKt.TextButton((Function0)measurePolicy, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)82807681, (boolean)true, (arg_0, arg_1, arg_2) -> EpisodeGridKt.EpisodeGrid$lambda$18$4$0$1(n17, bl13, arg_0, arg_1, arg_2), (Composer)object28, (int)54)), (Composer)object28, (int)0x30000000, (int)510);
                    }
                    object28.endReplaceGroup();
                    object27.endNode();
                    modifier3.endReplaceGroup();
                } else {
                    modifier3.startReplaceGroup(-1790101921);
                    modifier3.endReplaceGroup();
                }
                object22.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            if ((scopeUpdateScope = composer.endRestartGroup()) == null) break block86;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> EpisodeGridKt.EpisodeGrid$lambda$19(list, (WatchProgress)var1_1, (List)var2_2, (Map)var3_3, set, function1, function12, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LastWatchedCard$lambda$1(String $label, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        EpisodeGridKt.LastWatchedCard($label, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EpisodeCard$lambda$1(Episode $episode, List $languages, boolean $isViewed, Function0 $onClick, Function0 $onLongClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        EpisodeGridKt.EpisodeCard($episode, (List<? extends AnimeLanguage>)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onLongClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new Integer[5];
        Object[] objectArray2 = objectArray;
        objectArray[0] = 30;
        objectArray2[1] = 50;
        objectArray2[2] = 100;
        objectArray2[3] = 500;
        objectArray2[4] = 1000;
        PAGE_SIZES = CollectionsKt.listOf((Object[])objectArray2);
        CARD_HEIGHT = Dp.constructor-impl((float)70.0f);
        WatchedGreen = ColorKt.Color((long)4283215696L);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[SortOrder.values().length];
            try {
                nArray[SortOrder.NEWEST.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[SortOrder.OLDEST.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

