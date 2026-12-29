package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.PopupProperties;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNavigationPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EpisodeGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000z\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009f\u0001\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f¢\u0006\u0002\u0010\u001b\u001a5\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0003b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f¢\u0006\u0002\u0010%\u001ac\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130\u00012\u0006\u0010)\u001a\u00020*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u001cb\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f¢\u0006\u0002\u0010,\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006-²\u0006\n\u0010.\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u008a\u0084\u0002"}, d2 = {"PAGE_SIZES", "", "", "GRID_COLUMNS", "CARD_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "WatchedGreen", "Landroidx/compose/ui/graphics/Color;", "J", "EpisodeGrid", "", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "lastProgress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "allEpisodes", "episodeLanguages", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "viewedEpisodeIds", "", "onEpisodeClick", "Lkotlin/Function1;", "onToggleViewed", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Ljava/util/List;Ljava/util/Map;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LastWatchedCard", "label", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EpisodeCard", "episode", "languages", "isViewed", "", "onLongClick", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "searchQuery", "sortOrder", "Lcom/darkdeveloper/kawaiianimes/ui/anime/components/SortOrder;", "showSortMenu", "pageSize", "currentPage", "filteredEpisodes"})
@SourceDebugExtension({"SMAP\nEpisodeGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,419:1\n1047#2,6:420\n1047#2,6:426\n1047#2,6:432\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:456\n1047#2,6:494\n1047#2,6:532\n1047#2,6:571\n1047#2,6:577\n1047#2,6:660\n1047#2,6:666\n1047#2,6:711\n1047#2,6:718\n1047#2,6:757\n1047#2,6:951\n87#3:462\n84#3,9:463\n87#3:595\n85#3,8:596\n94#3:681\n94#3:771\n87#3:844\n83#3,10:845\n94#3:921\n81#4,6:472\n88#4,6:487\n81#4,6:508\n88#4,6:523\n81#4,6:549\n88#4,6:564\n96#4:585\n96#4:589\n81#4,6:604\n88#4,6:619\n81#4,6:637\n88#4,6:652\n96#4:675\n96#4:680\n81#4,6:689\n88#4,6:704\n96#4:726\n81#4,6:734\n88#4,6:749\n96#4:766\n96#4:770\n81#4,6:783\n88#4,6:798\n96#4:808\n81#4,6:822\n88#4,6:837\n81#4,6:855\n88#4,6:870\n81#4,6:890\n88#4,6:905\n96#4:916\n96#4:920\n96#4:924\n402#5,9:478\n411#5:493\n402#5,9:514\n411#5:529\n402#5,9:555\n411#5:570\n412#5,2:583\n412#5,2:587\n402#5,9:610\n411#5:625\n402#5,9:643\n411#5:658\n412#5,2:673\n412#5,2:678\n402#5,9:695\n411#5:710\n412#5,2:724\n402#5,9:740\n411#5:755\n412#5,2:764\n412#5,2:768\n402#5,9:789\n411#5:804\n412#5,2:806\n402#5,9:828\n411#5:843\n402#5,9:861\n411#5:876\n402#5,9:896\n411#5:911\n412#5,2:914\n412#5,2:918\n412#5,2:922\n142#6:500\n142#6:501\n142#6:530\n142#6:531\n142#6:591\n142#6:592\n142#6:593\n142#6:594\n142#6:627\n142#6:682\n142#6:717\n142#6:772\n142#6:773\n142#6:805\n142#6:810\n142#6:811\n142#6:812\n142#6:877\n142#6:878\n142#6:913\n142#6:958\n99#7,6:502\n106#7:590\n99#7:628\n97#7,8:629\n106#7:676\n99#7,6:683\n106#7:727\n99#7,6:728\n106#7:767\n99#7:879\n95#7,10:880\n106#7:917\n70#8:538\n66#8,10:539\n77#8:586\n70#8:774\n68#8,8:775\n77#8:809\n70#8:813\n68#8,8:814\n77#8:925\n2199#9:626\n2199#9:659\n2200#9:672\n2200#9:677\n2199#9:756\n2200#9:763\n1227#9:912\n1239#9:942\n1227#9:943\n2199#9:950\n2200#9:957\n85#10:926\n117#10,2:927\n85#10:929\n117#10,2:930\n85#10:932\n117#10,2:933\n85#10:941\n78#11:935\n111#11,2:936\n78#11:938\n111#11,2:939\n441#12:944\n517#12,5:945\n*S KotlinDebug\n*F\n+ 1 EpisodeGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt\n*L\n98#1:420,6\n99#1:426,6\n100#1:432,6\n101#1:438,6\n102#1:444,6\n105#1:450,6\n109#1:456,6\n139#1:494,6\n152#1:532,6\n176#1:571,6\n181#1:577,6\n242#1:660,6\n243#1:666,6\n265#1:711,6\n283#1:718,6\n302#1:757,6\n192#1:951,6\n134#1:462\n134#1:463,9\n220#1:595\n220#1:596,8\n220#1:681\n134#1:771\n391#1:844\n391#1:845,10\n391#1:921\n134#1:472,6\n134#1:487,6\n145#1:508,6\n145#1:523,6\n175#1:549,6\n175#1:564,6\n175#1:585\n145#1:589\n220#1:604,6\n220#1:619,6\n231#1:637,6\n231#1:652,6\n231#1:675\n220#1:680\n259#1:689,6\n259#1:704,6\n259#1:726\n294#1:734,6\n294#1:749,6\n294#1:766\n134#1:770\n327#1:783,6\n327#1:798,6\n327#1:808\n372#1:822,6\n372#1:837,6\n391#1:855,6\n391#1:870,6\n407#1:890,6\n407#1:905,6\n407#1:916\n391#1:920\n372#1:924\n134#1:478,9\n134#1:493\n145#1:514,9\n145#1:529\n175#1:555,9\n175#1:570\n175#1:583,2\n145#1:587,2\n220#1:610,9\n220#1:625\n231#1:643,9\n231#1:658\n231#1:673,2\n220#1:678,2\n259#1:695,9\n259#1:710\n259#1:724,2\n294#1:740,9\n294#1:755\n294#1:764,2\n134#1:768,2\n327#1:789,9\n327#1:804\n327#1:806,2\n372#1:828,9\n372#1:843\n391#1:861,9\n391#1:876\n407#1:896,9\n407#1:911\n407#1:914,2\n391#1:918,2\n372#1:922,2\n141#1:500\n147#1:501\n171#1:530\n172#1:531\n209#1:591\n217#1:592\n221#1:593\n224#1:594\n233#1:627\n255#1:682\n279#1:717\n331#1:772\n333#1:773\n339#1:805\n375#1:810\n379#1:811\n381#1:812\n406#1:877\n408#1:878\n412#1:913\n67#1:958\n145#1:502,6\n145#1:590\n231#1:628\n231#1:629,8\n231#1:676\n259#1:683,6\n259#1:727\n294#1:728,6\n294#1:767\n407#1:879\n407#1:880,10\n407#1:917\n175#1:538\n175#1:539,10\n175#1:586\n327#1:774\n327#1:775,8\n327#1:809\n372#1:813\n372#1:814,8\n372#1:925\n230#1:626\n235#1:659\n235#1:672\n230#1:677\n300#1:756\n300#1:763\n411#1:912\n113#1:942\n114#1:943\n183#1:950\n183#1:957\n98#1:926\n98#1:927,2\n99#1:929\n99#1:930,2\n100#1:932\n100#1:933,2\n109#1:941\n101#1:935\n101#1:936,2\n102#1:938\n102#1:939,2\n153#1:944\n153#1:945,5\n*E\n"})
public final class EpisodeGridKt {
    private static final int GRID_COLUMNS = 5;
    private static final List<Integer> PAGE_SIZES = CollectionsKt.listOf(new Integer[]{30, 50, 100, 500, 1000});
    private static final float CARD_HEIGHT = Dp.constructor-impl(70.0f);
    private static final long WatchedGreen = ColorKt.Color(4283215696L);

    /* JADX INFO: compiled from: EpisodeGrid.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/EpisodeGridKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SortOrder.values().length];
            try {
                iArr[SortOrder.NEWEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SortOrder.OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit LastWatchedCard$lambda$1(String $label, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        LastWatchedCard($label, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit EpisodeCard$lambda$1(Episode $episode, List $languages, boolean $isViewed, Function0 $onClick, Function0 $onLongClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        EpisodeCard($episode, $languages, $isViewed, $onClick, $onLongClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02be  */
    /* JADX WARN: Code duplicated, block: B:106:0x02de  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:110:0x0307  */
    /* JADX WARN: Code duplicated, block: B:111:0x030b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0332  */
    /* JADX WARN: Code duplicated, block: B:126:0x0354  */
    /* JADX WARN: Code duplicated, block: B:132:0x0375  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:150:0x0428  */
    /* JADX WARN: Code duplicated, block: B:151:0x0447  */
    /* JADX WARN: Code duplicated, block: B:154:0x0466  */
    /* JADX WARN: Code duplicated, block: B:157:0x0472  */
    /* JADX WARN: Code duplicated, block: B:159:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:160:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:164:0x053b  */
    /* JADX WARN: Code duplicated, block: B:167:0x054f  */
    /* JADX WARN: Code duplicated, block: B:168:0x055b  */
    /* JADX WARN: Code duplicated, block: B:171:0x05be  */
    /* JADX WARN: Code duplicated, block: B:172:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:174:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:175:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:180:0x061d  */
    /* JADX WARN: Code duplicated, block: B:185:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:188:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:189:0x0704  */
    /* JADX WARN: Code duplicated, block: B:192:0x085e  */
    /* JADX WARN: Code duplicated, block: B:193:0x087c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0913  */
    /* JADX WARN: Code duplicated, block: B:199:0x0927  */
    /* JADX WARN: Code duplicated, block: B:200:0x0933  */
    /* JADX WARN: Code duplicated, block: B:203:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:204:0x09be  */
    /* JADX WARN: Code duplicated, block: B:207:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:208:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:211:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:213:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:214:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:216:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:217:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:219:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:221:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:224:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:225:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:229:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0d12  */
    /* JADX WARN: Code duplicated, block: B:234:0x0d26  */
    /* JADX WARN: Code duplicated, block: B:235:0x0d32  */
    /* JADX WARN: Code duplicated, block: B:239:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:241:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:244:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:245:0x0e06  */
    /* JADX WARN: Code duplicated, block: B:250:0x0e2c  */
    /* JADX WARN: Code duplicated, block: B:254:0x0e6b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0e6f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0e95  */
    /* JADX WARN: Code duplicated, block: B:266:0x0f0a A[LOOP:3: B:264:0x0f03->B:266:0x0f0a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x0f65  */
    /* JADX WARN: Code duplicated, block: B:273:0x0fe0  */
    /* JADX WARN: Code duplicated, block: B:276:0x0ff4  */
    /* JADX WARN: Code duplicated, block: B:277:0x1000  */
    /* JADX WARN: Code duplicated, block: B:280:0x1074  */
    /* JADX WARN: Code duplicated, block: B:281:0x108b  */
    /* JADX WARN: Code duplicated, block: B:284:0x109c  */
    /* JADX WARN: Code duplicated, block: B:285:0x10a0  */
    /* JADX WARN: Code duplicated, block: B:290:0x113c  */
    /* JADX WARN: Code duplicated, block: B:294:0x116a  */
    /* JADX WARN: Code duplicated, block: B:295:0x116e  */
    /* JADX WARN: Code duplicated, block: B:298:0x120a  */
    /* JADX WARN: Code duplicated, block: B:301:0x121e  */
    /* JADX WARN: Code duplicated, block: B:302:0x122a  */
    /* JADX WARN: Code duplicated, block: B:306:0x12dd  */
    /* JADX WARN: Code duplicated, block: B:308:0x12f9  */
    /* JADX WARN: Code duplicated, block: B:309:0x12fd  */
    /* JADX WARN: Code duplicated, block: B:314:0x1328  */
    /* JADX WARN: Code duplicated, block: B:318:0x138e  */
    /* JADX WARN: Code duplicated, block: B:322:0x13ae  */
    /* JADX WARN: Code duplicated, block: B:325:0x13c3  */
    /* JADX WARN: Code duplicated, block: B:328:0x13df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x0237  */
    /* JADX WARN: Code duplicated, block: B:95:0x0250  */
    /* JADX WARN: Code duplicated, block: B:98:0x0270  */
    /* JADX WARN: Code duplicated, block: B:99:0x0289  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1900990521, startOffset = 3674, endOffset = 13155)
    @Composable
    private static void EpisodeGrid(List<Episode> list, WatchProgress lastProgress, List<Episode> list2, Map<Integer, ? extends List<? extends AnimeLanguage>> map, Set<Integer> set, Function1<? super Episode, Unit> function1, Function1<? super Integer, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        MutableState searchQuery$delegate;
        Object it$iv2;
        Object obj2;
        MutableState sortOrder$delegate;
        Object it$iv3;
        Object obj3;
        State state;
        Object it$iv4;
        Object obj4;
        MutableIntState pageSize$delegate;
        Object it$iv5;
        Object obj5;
        MutableIntState currentPage$delegate;
        boolean z2;
        boolean showPagination;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj6;
        EpisodeResumeAction resumeAction;
        boolean z5;
        boolean invalid$iv2;
        Object obj7;
        State filteredEpisodes$delegate;
        int iCoerceAtLeast;
        int totalPages;
        int safePage;
        List<Episode> listEpisodeGrid$lambda$17;
        List<Episode> list3;
        Function0 factory$iv$iv$iv;
        String label;
        boolean z6;
        boolean invalid$iv3;
        Object obj8;
        Function0 factory$iv$iv$iv2;
        String str;
        Object it$iv6;
        Object obj9;
        Function0 factory$iv$iv$iv3;
        Object it$iv7;
        Object obj10;
        boolean zBooleanValue;
        Object it$iv8;
        Object obj11;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        RowScope $this$EpisodeGrid_u24lambda_u2418_u242_u240_u240;
        int size;
        int i4;
        List<? extends AnimeLanguage> listEmptyList;
        Episode episode;
        List<? extends AnimeLanguage> list4;
        boolean z7;
        boolean z8;
        boolean invalid$iv4;
        Object obj12;
        Function0 function0;
        boolean z9;
        boolean invalid$iv5;
        Object obj13;
        Function0 factory$iv$iv$iv6;
        Object it$iv9;
        Object obj14;
        boolean z10;
        boolean invalid$iv6;
        Object obj15;
        boolean z11;
        Function0 factory$iv$iv$iv7;
        Iterator<T> it;
        int size2;
        boolean z12;
        boolean invalid$iv7;
        Object obj16;
        boolean z13;
        String str2;
        int start;
        int end;
        Intrinsics.checkNotNullParameter(list, "episodes");
        Intrinsics.checkNotNullParameter(list2, "allEpisodes");
        Intrinsics.checkNotNullParameter(map, "episodeLanguages");
        Intrinsics.checkNotNullParameter(set, "viewedEpisodeIds");
        Intrinsics.checkNotNullParameter(function1, "onEpisodeClick");
        Intrinsics.checkNotNullParameter(function2, "onToggleViewed");
        Composer $composer2 = $composer.startRestartGroup(1900990521);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(lastProgress) : $composer2.changedInstance(lastProgress) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(list2) : $composer2.changedInstance(list2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(map) : $composer2.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1900990521, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                searchQuery$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(SortOrder.NEWEST, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                sortOrder$delegate = (MutableState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                state = (MutableState) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = SnapshotIntStateKt.mutableIntStateOf(30);
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                pageSize$delegate = (MutableIntState) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = SnapshotIntStateKt.mutableIntStateOf(0);
                    $composer2.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv5;
                }
                currentPage$delegate = (MutableIntState) obj5;
                if (list.size() > 30) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                showPagination = z2;
                if (($dirty & 896) != 256 || (($dirty & 512) != 0 && $composer2.changed(list2))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changed(lastProgress))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z3 | z4;
                Object it$iv10 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(list2, lastProgress);
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv10;
                }
                resumeAction = (EpisodeResumeAction) obj6;
                String strEpisodeGrid$lambda$1 = EpisodeGrid$lambda$1(searchQuery$delegate);
                SortOrder sortOrderEpisodeGrid$lambda$4 = EpisodeGrid$lambda$4(sortOrder$delegate);
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changed(list))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z5 | $composer2.changed(strEpisodeGrid$lambda$1) | $composer2.changed(sortOrderEpisodeGrid$lambda$4.ordinal());
                Object it$iv11 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = SnapshotStateKt.derivedStateOf(() -> {
                        return EpisodeGrid$lambda$16$0(r0, r1, r2);
                    });
                    $composer2.updateRememberedValue(value$iv7);
                    obj7 = value$iv7;
                } else {
                    obj7 = it$iv11;
                }
                filteredEpisodes$delegate = (State) obj7;
                if (showPagination) {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(((EpisodeGrid$lambda$17(filteredEpisodes$delegate).size() + EpisodeGrid$lambda$10(pageSize$delegate)) - 1) / EpisodeGrid$lambda$10(pageSize$delegate), 1);
                } else {
                    iCoerceAtLeast = 1;
                }
                totalPages = iCoerceAtLeast;
                safePage = RangesKt.coerceIn(EpisodeGrid$lambda$13(currentPage$delegate), 0, RangesKt.coerceAtLeast(totalPages - 1, 0));
                if (safePage != EpisodeGrid$lambda$13(currentPage$delegate)) {
                    currentPage$delegate.setIntValue(safePage);
                }
                if (showPagination) {
                    start = safePage * EpisodeGrid$lambda$10(pageSize$delegate);
                    end = RangesKt.coerceAtMost(start + EpisodeGrid$lambda$10(pageSize$delegate), EpisodeGrid$lambda$17(filteredEpisodes$delegate).size());
                    if (start < EpisodeGrid$lambda$17(filteredEpisodes$delegate).size()) {
                        listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(filteredEpisodes$delegate).subList(start, end);
                    } else {
                        listEpisodeGrid$lambda$17 = CollectionsKt.emptyList();
                    }
                } else {
                    listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(filteredEpisodes$delegate);
                }
                list3 = listEpisodeGrid$lambda$17;
                Modifier modifier$iv = modifier;
                int $changed$iv = 14 & ($dirty >> 21);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                if (resumeAction == null) {
                    $composer2.startReplaceGroup(-1797652096);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1797652095);
                    label = resumeAction.getLabel();
                    if (($dirty & 458752) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv3 = z6 | $composer2.changedInstance(resumeAction);
                    Object it$iv12 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = () -> {
                            return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                        };
                        label = label;
                        $composer2.updateRememberedValue(value$iv8);
                        obj8 = value$iv8;
                    } else {
                        obj8 = it$iv12;
                    }
                    LastWatchedCard(label, (Function0) obj8, $composer2, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                    Unit unit = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope $this$EpisodeGrid_u24lambda_u2418_u241 = RowScopeInstance.INSTANCE;
                String strEpisodeGrid$lambda$2 = EpisodeGrid$lambda$1(searchQuery$delegate);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                TextFieldColors textFieldColors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.Companion.getGray-0d7_KjU(), Color.Companion.getGray-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 113246208, 0, 3072, 1744824060, 4095);
                Modifier modifier2 = SizeKt.height-3ABfNKs(RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52.0f));
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f));
                str = strEpisodeGrid$lambda$2;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = (v2) -> {
                        return EpisodeGrid$lambda$18$1$0$0(r0, r1, v2);
                    };
                    str = str;
                    $composer2.updateRememberedValue(value$iv9);
                    obj9 = value$iv9;
                } else {
                    obj9 = it$iv6;
                }
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt = ComposableSingletons$EpisodeGridKt.INSTANCE;
                Function2<Composer, Integer, Unit> function3 = ComposableSingletons$EpisodeGridKt.lambda$1715763590;
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt2 = ComposableSingletons$EpisodeGridKt.INSTANCE;
                OutlinedTextFieldKt.OutlinedTextField(str, (Function1) obj9, modifier2, false, false, (TextStyle) null, (Function2) null, function3, ComposableSingletons$EpisodeGridKt.f3lambda$749997369, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shape, textFieldColors, $composer2, 113246256, 12779520, 0, 1932920);
                Modifier modifier$iv3 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = () -> {
                        return EpisodeGrid$lambda$18$1$1$0$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    obj10 = value$iv10;
                } else {
                    obj10 = it$iv7;
                }
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt3 = ComposableSingletons$EpisodeGridKt.INSTANCE;
                IconButtonKt.IconButton((Function0) obj10, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodeGridKt.f4lambda$1282318341, $composer2, 1572870, 62);
                zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = () -> {
                        return EpisodeGrid$lambda$18$1$1$1$0(r0);
                    };
                    zBooleanValue = zBooleanValue;
                    $composer2.updateRememberedValue(value$iv11);
                    obj11 = value$iv11;
                } else {
                    obj11 = it$iv8;
                }
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj11, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-14359148, true, (v3, v4, v5) -> {
                    return EpisodeGrid$lambda$18$1$1$2(r13, r14, r15, v3, v4, v5);
                }, $composer2, 54), $composer2, 48, 48, 2044);
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(EpisodeGrid$lambda$17(filteredEpisodes$delegate).size() + " eps", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                if (list3.isEmpty()) {
                    $composer2.startReplaceGroup(-1794457421);
                    if (StringsKt.isBlank(EpisodeGrid$lambda$1(searchQuery$delegate))) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z13) {
                        str2 = "Sin resultados para \"" + EpisodeGrid$lambda$1(searchQuery$delegate) + "\"";
                    } else {
                        str2 = "Sin episodios";
                    }
                    TextKt.Text-Nvy7gAk(str2, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 432, 0, 262136);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1794118374);
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifier$iv4 = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(468.0f), 1, (Object) null), false, null, false, $composer2, 3078, 3);
                    Arrangement.Vertical verticalArrangement$iv2 = vertical;
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(-1766918934);
                    for (List<Episode> rowItems : CollectionsKt.chunked(list3, 5)) {
                        Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        $this$EpisodeGrid_u24lambda_u2418_u242_u240_u240 = RowScopeInstance.INSTANCE;
                        $composer2.startReplaceGroup(-879914627);
                        for (Episode episode2 : rowItems) {
                            listEmptyList = map.get(Integer.valueOf(episode2.getId()));
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List<? extends AnimeLanguage> list5 = listEmptyList;
                            boolean isViewed = set.contains(Integer.valueOf(episode2.getId()));
                            episode = episode2;
                            list4 = list5;
                            z7 = isViewed;
                            if (($dirty & 458752) == 131072) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            invalid$iv4 = z8 | $composer2.changedInstance(episode2);
                            Object it$iv13 = $composer2.rememberedValue();
                            if (!invalid$iv4 || it$iv13 == Composer.Companion.getEmpty()) {
                                Object value$iv12 = () -> {
                                    return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                                };
                                episode = episode;
                                list4 = list4;
                                z7 = z7;
                                $composer2.updateRememberedValue(value$iv12);
                                obj12 = value$iv12;
                            } else {
                                obj12 = it$iv13;
                            }
                            function0 = (Function0) obj12;
                            if (($dirty & 3670016) == 1048576) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            invalid$iv5 = z9 | $composer2.changedInstance(episode2);
                            Object it$iv14 = $composer2.rememberedValue();
                            if (!invalid$iv5 || it$iv14 == Composer.Companion.getEmpty()) {
                                Episode episode3 = episode;
                                Object value$iv13 = () -> {
                                    return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                                };
                                episode = episode3;
                                list4 = list4;
                                z7 = z7;
                                function0 = function0;
                                $composer2.updateRememberedValue(value$iv13);
                                obj13 = value$iv13;
                            } else {
                                obj13 = it$iv14;
                            }
                            EpisodeCard(episode, list4, z7, function0, (Function0) obj13, RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, Episode.$stable, 0);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(-879893453);
                        size = 5 - rowItems.size();
                        for (i4 = 0; i4 < size; i4++) {
                            SpacerKt.Spacer(RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endNode();
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                if (showPagination) {
                    $composer2.startReplaceGroup(-1792299728);
                    Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = () -> {
                            return EpisodeGrid$lambda$18$3$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv14);
                        obj14 = value$iv14;
                    } else {
                        obj14 = it$iv9;
                    }
                    Function0 function4 = (Function0) obj14;
                    if (EpisodeGrid$lambda$13(currentPage$delegate) > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    IconButtonKt.IconButton(function4, (Modifier) null, z10, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(573501103, true, (v1, v2) -> {
                        return EpisodeGrid$lambda$18$3$1(r8, v1, v2);
                    }, $composer2, 54), $composer2, 1572870, 58);
                    TextKt.Text-Nvy7gAk("Pág " + (EpisodeGrid$lambda$13(currentPage$delegate) + 1) + " / " + totalPages, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 25008, 0, 262120);
                    invalid$iv6 = $composer2.changed(totalPages);
                    Object it$iv15 = $composer2.rememberedValue();
                    if (!invalid$iv6 || it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv15 = () -> {
                            return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                        };
                        $composer2.updateRememberedValue(value$iv15);
                        obj15 = value$iv15;
                    } else {
                        obj15 = it$iv15;
                    }
                    Function0 function5 = (Function0) obj15;
                    if (EpisodeGrid$lambda$13(currentPage$delegate) < totalPages - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    IconButtonKt.IconButton(function5, (Modifier) null, z11, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(820719192, true, (v2, v3) -> {
                        return EpisodeGrid$lambda$18$3$3(r8, r9, v2, v3);
                    }, $composer2, 54), $composer2, 1572864, 58);
                    $composer2.endNode();
                    Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
                    int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv7);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Mostrar: ", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                    $composer2.startReplaceGroup(1543138250);
                    it = PAGE_SIZES.iterator();
                    while (it.hasNext()) {
                        size2 = ((Number) it.next()).intValue();
                        if (EpisodeGrid$lambda$10(pageSize$delegate) == size2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean isSelected = z12;
                        invalid$iv7 = $composer2.changed(size2);
                        Object it$iv16 = $composer2.rememberedValue();
                        if (!invalid$iv7 || it$iv16 == Composer.Companion.getEmpty()) {
                            Object value$iv16 = () -> {
                                return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                            };
                            $composer2.updateRememberedValue(value$iv16);
                            obj16 = value$iv16;
                        } else {
                            obj16 = it$iv16;
                        }
                        ButtonKt.TextButton((Function0) obj16, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(82807681, true, (v2, v3, v4) -> {
                            return EpisodeGrid$lambda$18$4$0$1(r11, r12, v2, v3, v4);
                        }, $composer2, 54), $composer2, 805306368, 510);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1790101921);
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
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return EpisodeGrid$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = User32.WS_CAPTION;
        $dirty = i2 | i3;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1900990521, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv17 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv17);
                obj = value$iv17;
            } else {
                obj = it$iv;
            }
            searchQuery$delegate = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv18 = SnapshotStateKt.mutableStateOf$default(SortOrder.NEWEST, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv18);
                obj2 = value$iv18;
            } else {
                obj2 = it$iv2;
            }
            sortOrder$delegate = (MutableState) obj2;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv19 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv19);
                obj3 = value$iv19;
            } else {
                obj3 = it$iv3;
            }
            state = (MutableState) obj3;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv20 = SnapshotIntStateKt.mutableIntStateOf(30);
                $composer2.updateRememberedValue(value$iv20);
                obj4 = value$iv20;
            } else {
                obj4 = it$iv4;
            }
            pageSize$delegate = (MutableIntState) obj4;
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv21 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv21);
                obj5 = value$iv21;
            } else {
                obj5 = it$iv5;
            }
            currentPage$delegate = (MutableIntState) obj5;
            if (list.size() > 30) {
                z2 = true;
            } else {
                z2 = false;
            }
            showPagination = z2;
            if (($dirty & 896) != 256) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (($dirty & 112) != 32) {
                z4 = true;
            } else {
                z4 = true;
            }
            invalid$iv = z3 | z4;
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv22 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(list2, lastProgress);
                $composer2.updateRememberedValue(value$iv22);
                obj6 = value$iv22;
            } else {
                Object value$iv23 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction(list2, lastProgress);
                $composer2.updateRememberedValue(value$iv23);
                obj6 = value$iv23;
            }
            resumeAction = (EpisodeResumeAction) obj6;
            String strEpisodeGrid$lambda$3 = EpisodeGrid$lambda$1(searchQuery$delegate);
            SortOrder sortOrderEpisodeGrid$lambda$5 = EpisodeGrid$lambda$4(sortOrder$delegate);
            if (($dirty & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            invalid$iv2 = z5 | $composer2.changed(strEpisodeGrid$lambda$3) | $composer2.changed(sortOrderEpisodeGrid$lambda$5.ordinal());
            Object it$iv18 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv24 = SnapshotStateKt.derivedStateOf(() -> {
                    return EpisodeGrid$lambda$16$0(r0, r1, r2);
                });
                $composer2.updateRememberedValue(value$iv24);
                obj7 = value$iv24;
            } else {
                Object value$iv25 = SnapshotStateKt.derivedStateOf(() -> {
                    return EpisodeGrid$lambda$16$0(r0, r1, r2);
                });
                $composer2.updateRememberedValue(value$iv25);
                obj7 = value$iv25;
            }
            filteredEpisodes$delegate = (State) obj7;
            if (showPagination) {
                iCoerceAtLeast = RangesKt.coerceAtLeast(((EpisodeGrid$lambda$17(filteredEpisodes$delegate).size() + EpisodeGrid$lambda$10(pageSize$delegate)) - 1) / EpisodeGrid$lambda$10(pageSize$delegate), 1);
            } else {
                iCoerceAtLeast = 1;
            }
            totalPages = iCoerceAtLeast;
            safePage = RangesKt.coerceIn(EpisodeGrid$lambda$13(currentPage$delegate), 0, RangesKt.coerceAtLeast(totalPages - 1, 0));
            if (safePage != EpisodeGrid$lambda$13(currentPage$delegate)) {
                currentPage$delegate.setIntValue(safePage);
            }
            if (showPagination) {
                start = safePage * EpisodeGrid$lambda$10(pageSize$delegate);
                end = RangesKt.coerceAtMost(start + EpisodeGrid$lambda$10(pageSize$delegate), EpisodeGrid$lambda$17(filteredEpisodes$delegate).size());
                if (start < EpisodeGrid$lambda$17(filteredEpisodes$delegate).size()) {
                    listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(filteredEpisodes$delegate).subList(start, end);
                } else {
                    listEpisodeGrid$lambda$17 = CollectionsKt.emptyList();
                }
            } else {
                listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(filteredEpisodes$delegate);
            }
            list3 = listEpisodeGrid$lambda$17;
            Modifier modifier$iv8 = modifier;
            int $changed$iv2 = 14 & ($dirty >> 21);
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            if (resumeAction == null) {
                $composer2.startReplaceGroup(-1797652096);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1797652095);
                label = resumeAction.getLabel();
                if (($dirty & 458752) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv3 = z6 | $composer2.changedInstance(resumeAction);
                Object it$iv19 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv26 = () -> {
                        return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                    };
                    label = label;
                    $composer2.updateRememberedValue(value$iv26);
                    obj8 = value$iv26;
                } else {
                    Object value$iv27 = () -> {
                        return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                    };
                    label = label;
                    $composer2.updateRememberedValue(value$iv27);
                    obj8 = value$iv27;
                }
                LastWatchedCard(label, (Function0) obj8, $composer2, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                Unit unit3 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$EpisodeGrid_u24lambda_u2418_u242 = RowScopeInstance.INSTANCE;
            String strEpisodeGrid$lambda$4 = EpisodeGrid$lambda$1(searchQuery$delegate);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            TextFieldColors textFieldColors2 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.Companion.getGray-0d7_KjU(), Color.Companion.getGray-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 113246208, 0, 3072, 1744824060, 4095);
            Modifier modifier4 = SizeKt.height-3ABfNKs(RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52.0f));
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f));
            str = strEpisodeGrid$lambda$4;
            it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv28 = (v2) -> {
                    return EpisodeGrid$lambda$18$1$0$0(r0, r1, v2);
                };
                str = str;
                $composer2.updateRememberedValue(value$iv28);
                obj9 = value$iv28;
            } else {
                obj9 = it$iv6;
            }
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt4 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            Function2<Composer, Integer, Unit> function6 = ComposableSingletons$EpisodeGridKt.lambda$1715763590;
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt5 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1) obj9, modifier4, false, false, (TextStyle) null, (Function2) null, function6, ComposableSingletons$EpisodeGridKt.f3lambda$749997369, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shape2, textFieldColors2, $composer2, 113246256, 12779520, 0, 1932920);
            Modifier modifier$iv10 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv110 = () -> {
                    return EpisodeGrid$lambda$18$1$1$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv110);
                obj10 = value$iv110;
            } else {
                obj10 = it$iv7;
            }
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt6 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            IconButtonKt.IconButton((Function0) obj10, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodeGridKt.f4lambda$1282318341, $composer2, 1572870, 62);
            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv111 = () -> {
                    return EpisodeGrid$lambda$18$1$1$1$0(r0);
                };
                zBooleanValue = zBooleanValue;
                $composer2.updateRememberedValue(value$iv111);
                obj11 = value$iv111;
            } else {
                obj11 = it$iv8;
            }
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj11, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-14359148, true, (v3, v4, v5) -> {
                return EpisodeGrid$lambda$18$1$1$2(r13, r14, r15, v3, v4, v5);
            }, $composer2, 54), $composer2, 48, 48, 2044);
            $composer2.endNode();
            TextKt.Text-Nvy7gAk(EpisodeGrid$lambda$17(filteredEpisodes$delegate).size() + " eps", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
            if (list3.isEmpty()) {
                $composer2.startReplaceGroup(-1794457421);
                if (StringsKt.isBlank(EpisodeGrid$lambda$1(searchQuery$delegate))) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    str2 = "Sin resultados para \"" + EpisodeGrid$lambda$1(searchQuery$delegate) + "\"";
                } else {
                    str2 = "Sin episodios";
                }
                TextKt.Text-Nvy7gAk(str2, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 432, 0, 262136);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1794118374);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifier$iv11 = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(468.0f), 1, (Object) null), false, null, false, $composer2, 3078, 3);
                Arrangement.Vertical verticalArrangement$iv4 = vertical2;
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(-1766918934);
                while (r0.hasNext()) {
                    Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    $this$EpisodeGrid_u24lambda_u2418_u242_u240_u240 = RowScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(-879914627);
                    while (r0.hasNext()) {
                        listEmptyList = map.get(Integer.valueOf(episode2.getId()));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<? extends AnimeLanguage> list6 = listEmptyList;
                        boolean isViewed2 = set.contains(Integer.valueOf(episode2.getId()));
                        episode = episode2;
                        list4 = list6;
                        z7 = isViewed2;
                        if (($dirty & 458752) == 131072) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        invalid$iv4 = z8 | $composer2.changedInstance(episode2);
                        Object it$iv110 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            Object value$iv112 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                            };
                            episode = episode;
                            list4 = list4;
                            z7 = z7;
                            $composer2.updateRememberedValue(value$iv112);
                            obj12 = value$iv112;
                        } else {
                            Object value$iv113 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                            };
                            episode = episode;
                            list4 = list4;
                            z7 = z7;
                            $composer2.updateRememberedValue(value$iv113);
                            obj12 = value$iv113;
                        }
                        function0 = (Function0) obj12;
                        if (($dirty & 3670016) == 1048576) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        invalid$iv5 = z9 | $composer2.changedInstance(episode2);
                        Object it$iv111 = $composer2.rememberedValue();
                        if (invalid$iv5) {
                            Episode episode4 = episode;
                            Object value$iv114 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                            };
                            episode = episode4;
                            list4 = list4;
                            z7 = z7;
                            function0 = function0;
                            $composer2.updateRememberedValue(value$iv114);
                            obj13 = value$iv114;
                        } else {
                            Episode episode5 = episode;
                            Object value$iv115 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                            };
                            episode = episode5;
                            list4 = list4;
                            z7 = z7;
                            function0 = function0;
                            $composer2.updateRememberedValue(value$iv115);
                            obj13 = value$iv115;
                        }
                        EpisodeCard(episode, list4, z7, function0, (Function0) obj13, RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, Episode.$stable, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-879893453);
                    size = 5 - rowItems.size();
                    while (i4 < size) {
                        SpacerKt.Spacer(RowScope.weight$default($this$EpisodeGrid_u24lambda_u2418_u242_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
            if (showPagination) {
                $composer2.startReplaceGroup(-1792299728);
                Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
                int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv116 = () -> {
                        return EpisodeGrid$lambda$18$3$0$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv116);
                    obj14 = value$iv116;
                } else {
                    obj14 = it$iv9;
                }
                Function0 function7 = (Function0) obj14;
                if (EpisodeGrid$lambda$13(currentPage$delegate) > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                IconButtonKt.IconButton(function7, (Modifier) null, z10, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(573501103, true, (v1, v2) -> {
                    return EpisodeGrid$lambda$18$3$1(r8, v1, v2);
                }, $composer2, 54), $composer2, 1572870, 58);
                TextKt.Text-Nvy7gAk("Pág " + (EpisodeGrid$lambda$13(currentPage$delegate) + 1) + " / " + totalPages, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 25008, 0, 262120);
                invalid$iv6 = $composer2.changed(totalPages);
                Object it$iv112 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    Object value$iv117 = () -> {
                        return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv117);
                    obj15 = value$iv117;
                } else {
                    Object value$iv118 = () -> {
                        return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv118);
                    obj15 = value$iv118;
                }
                Function0 function8 = (Function0) obj15;
                if (EpisodeGrid$lambda$13(currentPage$delegate) < totalPages - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                IconButtonKt.IconButton(function8, (Modifier) null, z11, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(820719192, true, (v2, v3) -> {
                    return EpisodeGrid$lambda$18$3$3(r8, r9, v2, v3);
                }, $composer2, 54), $composer2, 1572864, 58);
                $composer2.endNode();
                Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
                int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv7);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Mostrar: ", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.startReplaceGroup(1543138250);
                it = PAGE_SIZES.iterator();
                while (it.hasNext()) {
                    size2 = ((Number) it.next()).intValue();
                    if (EpisodeGrid$lambda$10(pageSize$delegate) == size2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean isSelected2 = z12;
                    invalid$iv7 = $composer2.changed(size2);
                    Object it$iv113 = $composer2.rememberedValue();
                    if (invalid$iv7) {
                        Object value$iv119 = () -> {
                            return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv119);
                        obj16 = value$iv119;
                    } else {
                        Object value$iv1110 = () -> {
                            return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv1110);
                        obj16 = value$iv1110;
                    }
                    ButtonKt.TextButton((Function0) obj16, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(82807681, true, (v2, v3, v4) -> {
                        return EpisodeGrid$lambda$18$4$0$1(r11, r12, v2, v3, v4);
                    }, $composer2, 54), $composer2, 805306368, 510);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1790101921);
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
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return EpisodeGrid$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final String EpisodeGrid$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final SortOrder EpisodeGrid$lambda$4(MutableState<SortOrder> mutableState) {
        return (SortOrder) ((State) mutableState).getValue();
    }

    private static final void EpisodeGrid$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int EpisodeGrid$lambda$10(MutableIntState $pageSize$delegate) {
        return ((IntState) $pageSize$delegate).getIntValue();
    }

    private static final int EpisodeGrid$lambda$13(MutableIntState $currentPage$delegate) {
        return ((IntState) $currentPage$delegate).getIntValue();
    }

    private static final List<Episode> EpisodeGrid$lambda$17(State<? extends List<Episode>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final List EpisodeGrid$lambda$16$0(List $episodes, MutableState $searchQuery$delegate, MutableState $sortOrder$delegate) throws NoWhenBranchMatchedException {
        List<Episode> listFilterEpisodesByNumber = EpisodeNavigationPolicyKt.filterEpisodesByNumber($episodes, EpisodeGrid$lambda$1($searchQuery$delegate));
        switch (WhenMappings.$EnumSwitchMapping$0[EpisodeGrid$lambda$4($sortOrder$delegate).ordinal()]) {
            case 1:
                return CollectionsKt.sortedWith(listFilterEpisodesByNumber, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGridKt$EpisodeGrid$lambda$16$0$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Episode it = (Episode) t;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t2).getNumber()), Integer.valueOf(it.getNumber()));
                    }
                });
            case 2:
                return CollectionsKt.sortedWith(listFilterEpisodesByNumber, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGridKt$EpisodeGrid$lambda$16$0$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Episode it = (Episode) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(it.getNumber()));
                    }
                });
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final Unit EpisodeGrid$lambda$18$0$0$0(Function1 $onEpisodeClick, EpisodeResumeAction $action) {
        $onEpisodeClick.invoke($action.getEpisode());
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$1$1$0$0(MutableState $showSortMenu$delegate) {
        EpisodeGrid$lambda$8($showSortMenu$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$1$1$1$0(MutableState $showSortMenu$delegate) {
        EpisodeGrid$lambda$8($showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -14359148, startOffset = 7549, endOffset = 8370)
    @Composable
    private static final Unit EpisodeGrid$lambda$18$1$1$2(MutableState $sortOrder$delegate, MutableIntState $currentPage$delegate, MutableState $showSortMenu$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-14359148, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:182)");
            }
            for (SortOrder order : SortOrder.getEntries()) {
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(698740509, true, (v2, v3) -> {
                    return EpisodeGrid$lambda$18$1$1$2$0$0(r2, r3, v2, v3);
                }, $composer, 54);
                boolean invalid$iv = $composer.changed(order.ordinal());
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return EpisodeGrid$lambda$18$1$1$2$0$1$0(r0, r1, r2, r3);
                    };
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                SkikoMenu_skikoKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) obj, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 698740509, startOffset = 7685, endOffset = 8081)
    @Composable
    private static final Unit EpisodeGrid$lambda$18$1$1$2$0$0(SortOrder $order, MutableState $sortOrder$delegate, Composer $composer, int $changed) {
        long j;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(698740509, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:185)");
            }
            String label = $order.getLabel();
            FontWeight bold = EpisodeGrid$lambda$4($sortOrder$delegate) == $order ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
            if (EpisodeGrid$lambda$4($sortOrder$delegate) == $order) {
                $composer.startReplaceGroup(1474740674);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(1474741224);
                $composer.endReplaceGroup();
                j = Color.Companion.getUnspecified-0d7_KjU();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, j, (TextAutoSize) null, 0L, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$2$0$0$0$0$0(Function1 $onEpisodeClick, Episode $episode) {
        $onEpisodeClick.invoke($episode);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$2$0$0$0$1$0(Function1 $onToggleViewed, Episode $episode) {
        $onToggleViewed.invoke(Integer.valueOf($episode.getId()));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$3$0$0(MutableIntState $currentPage$delegate) {
        $currentPage$delegate.setIntValue(RangesKt.coerceAtLeast(EpisodeGrid$lambda$13($currentPage$delegate) - 1, 0));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 573501103, startOffset = 11248, endOffset = 11493)
    @Composable
    private static final Unit EpisodeGrid$lambda$18$3$1(MutableIntState $currentPage$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(573501103, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:267)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Anterior", (Modifier) null, EpisodeGrid$lambda$13($currentPage$delegate) > 0 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$3$2$0(int $totalPages, MutableIntState $currentPage$delegate) {
        $currentPage$delegate.setIntValue(RangesKt.coerceAtMost(EpisodeGrid$lambda$13($currentPage$delegate) + 1, $totalPages - 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 820719192, startOffset = 11953, endOffset = 12215)
    @Composable
    private static final Unit EpisodeGrid$lambda$18$3$3(int $totalPages, MutableIntState $currentPage$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(820719192, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:285)");
            }
            IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), "Siguiente", (Modifier) null, EpisodeGrid$lambda$13($currentPage$delegate) < $totalPages - 1 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 82807681, startOffset = 12710, endOffset = 13105)
    @Composable
    private static final Unit EpisodeGrid$lambda$18$4$0$1(int $size, boolean $isSelected, RowScope $this$TextButton, Composer $composer, int $changed) {
        long j;
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82807681, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodeGrid.kt:302)");
            }
            String strValueOf = String.valueOf($size);
            if ($isSelected) {
                $composer.startReplaceGroup(-2026191994);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(-2026191245);
                $composer.endReplaceGroup();
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            TextKt.Text-Nvy7gAk(strValueOf, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, $isSelected ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24576, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 483195656, startOffset = 13365, endOffset = 14095)
    @Composable
    private static final void LastWatchedCard(String label, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(483195656);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(483195656, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.LastWatchedCard (EpisodeGrid.kt:325)");
            }
            Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CARD_HEIGHT), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), Color.copy-wmQWz5c$default(WatchedGreen, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(WatchedGreen, 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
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
            TextKt.Text-Nvy7gAk(label, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), WatchedGreen, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 432 | (14 & $dirty), 0, 131064);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return LastWatchedCard$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0508  */
    /* JADX WARN: Code duplicated, block: B:102:0x0514  */
    /* JADX WARN: Code duplicated, block: B:106:0x05a0 A[LOOP:0: B:104:0x0596->B:106:0x05a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:112:0x0607  */
    /* JADX WARN: Code duplicated, block: B:115:0x0619  */
    /* JADX WARN: Code duplicated, block: B:118:0x0631 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0260  */
    /* JADX WARN: Code duplicated, block: B:82:0x0274  */
    /* JADX WARN: Code duplicated, block: B:83:0x0280  */
    /* JADX WARN: Code duplicated, block: B:86:0x034e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0362  */
    /* JADX WARN: Code duplicated, block: B:90:0x036e  */
    /* JADX WARN: Code duplicated, block: B:93:0x045e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0462  */
    /* JADX WARN: Code duplicated, block: B:96:0x0466  */
    /* JADX WARN: Code duplicated, block: B:98:0x04f4  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -914290798, startOffset = 14410, endOffset = 16410)
    @Composable
    private static final void EpisodeCard(Episode episode, List<? extends AnimeLanguage> list, boolean isViewed, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        float f;
        Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        boolean z2;
        Function0 factory$iv$iv$iv3;
        Iterator it;
        Composer $composer2 = $composer.startRestartGroup(-914290798);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isViewed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-914290798, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeCard (EpisodeGrid.kt:363)");
                }
                if (isViewed) {
                    $composer2.startReplaceGroup(1045650689);
                    $composer2.endReplaceGroup();
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    $composer2.startReplaceGroup(1045703327);
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                    $composer2.endReplaceGroup();
                    j = j2;
                }
                long bgColor = j;
                if (isViewed) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                float contentAlpha = f;
                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(modifier, CARD_HEIGHT), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), bgColor, (Shape) null, 2, (Object) null);
                if (isViewed) {
                    modifier2 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)));
                } else {
                    modifier2 = Modifier.Companion;
                }
                Modifier modifier$iv = AlphaKt.alpha(ClickableKt.combinedClickable-hoGz1lA$default(modifier3.then(modifier2), false, (String) null, (Role) null, (String) null, function1, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), contentAlpha);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Ep. " + episode.getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, TextUnitKt.getSp(14), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 0, 0, 130042);
                if (list.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    $composer2.startReplaceGroup(144982633);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
                    $composer2.startReplaceGroup(700215604);
                    it = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGridKt$EpisodeCard$lambda$0$0$0$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            AnimeLanguage it2 = (AnimeLanguage) t2;
                            return ComparisonsKt.compareValues(((AnimeLanguage) t).getCode(), it2.getCode());
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY((AnimeLanguage) it.next(), null, Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f), Dp.constructor-impl(2.0f), $composer2, 28032, 2);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(145423732);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return EpisodeCard$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914290798, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeCard (EpisodeGrid.kt:363)");
            }
            if (isViewed) {
                $composer2.startReplaceGroup(1045650689);
                $composer2.endReplaceGroup();
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                $composer2.startReplaceGroup(1045703327);
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j3;
            }
            long bgColor2 = j;
            if (isViewed) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            float contentAlpha2 = f;
            Modifier modifier5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(modifier, CARD_HEIGHT), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), bgColor2, (Shape) null, 2, (Object) null);
            if (isViewed) {
                modifier2 = BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)));
            } else {
                modifier2 = Modifier.Companion;
            }
            Modifier modifier$iv4 = AlphaKt.alpha(ClickableKt.combinedClickable-hoGz1lA$default(modifier5.then(modifier2), false, (String) null, (Role) null, (String) null, function1, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), contentAlpha2);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv5 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Ep. " + episode.getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, TextUnitKt.getSp(14), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 0, 0, 130042);
            if (list.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer2.startReplaceGroup(144982633);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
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
                $composer2.startReplaceGroup(700215604);
                it = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGridKt$EpisodeCard$lambda$0$0$0$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        AnimeLanguage it2 = (AnimeLanguage) t2;
                        return ComparisonsKt.compareValues(((AnimeLanguage) t).getCode(), it2.getCode());
                    }
                }).iterator();
                while (it.hasNext()) {
                    LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY((AnimeLanguage) it.next(), null, Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f), Dp.constructor-impl(2.0f), $composer2, 28032, 2);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(145423732);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return EpisodeCard$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit EpisodeGrid$lambda$18$1$0$0(MutableState $searchQuery$delegate, MutableIntState $currentPage$delegate, String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        String $this$filterTo$iv$iv = it;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        $searchQuery$delegate.setValue(((StringBuilder) destination$iv$iv).toString());
        $currentPage$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$1$1$2$0$1$0(SortOrder $order, MutableState $sortOrder$delegate, MutableIntState $currentPage$delegate, MutableState $showSortMenu$delegate) {
        $sortOrder$delegate.setValue($order);
        $currentPage$delegate.setIntValue(0);
        EpisodeGrid$lambda$8($showSortMenu$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeGrid$lambda$18$4$0$0$0(int $size, MutableIntState $pageSize$delegate, MutableIntState $currentPage$delegate) {
        $pageSize$delegate.setIntValue($size);
        $currentPage$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:106:0x0307  */
    /* JADX WARN: Code duplicated, block: B:107:0x031b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0330  */
    /* JADX WARN: Code duplicated, block: B:111:0x0334  */
    /* JADX WARN: Code duplicated, block: B:118:0x035b  */
    /* JADX WARN: Code duplicated, block: B:126:0x037d  */
    /* JADX WARN: Code duplicated, block: B:132:0x039e  */
    /* JADX WARN: Code duplicated, block: B:140:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:146:0x0425  */
    /* JADX WARN: Code duplicated, block: B:150:0x0451  */
    /* JADX WARN: Code duplicated, block: B:151:0x0470  */
    /* JADX WARN: Code duplicated, block: B:154:0x048f  */
    /* JADX WARN: Code duplicated, block: B:157:0x049b  */
    /* JADX WARN: Code duplicated, block: B:159:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:160:0x04db  */
    /* JADX WARN: Code duplicated, block: B:161:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:164:0x0564  */
    /* JADX WARN: Code duplicated, block: B:167:0x0578  */
    /* JADX WARN: Code duplicated, block: B:168:0x0584  */
    /* JADX WARN: Code duplicated, block: B:171:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:172:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:174:0x061c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0620  */
    /* JADX WARN: Code duplicated, block: B:180:0x0646  */
    /* JADX WARN: Code duplicated, block: B:185:0x070d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0721  */
    /* JADX WARN: Code duplicated, block: B:189:0x072d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0887  */
    /* JADX WARN: Code duplicated, block: B:193:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:196:0x093c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0950  */
    /* JADX WARN: Code duplicated, block: B:200:0x095c  */
    /* JADX WARN: Code duplicated, block: B:203:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:204:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:208:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:213:0x0b07  */
    /* JADX WARN: Code duplicated, block: B:214:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:216:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:221:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0c22  */
    /* JADX WARN: Code duplicated, block: B:225:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:231:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0d5b  */
    /* JADX WARN: Code duplicated, block: B:239:0x0ddc  */
    /* JADX WARN: Code duplicated, block: B:241:0x0e01  */
    /* JADX WARN: Code duplicated, block: B:244:0x0e2b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:254:0x0e94  */
    /* JADX WARN: Code duplicated, block: B:255:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:260:0x0ebe  */
    /* JADX WARN: Code duplicated, block: B:266:0x0f33 A[LOOP:3: B:264:0x0f2c->B:266:0x0f33, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x0f8e  */
    /* JADX WARN: Code duplicated, block: B:273:0x1009  */
    /* JADX WARN: Code duplicated, block: B:276:0x101d  */
    /* JADX WARN: Code duplicated, block: B:277:0x1029  */
    /* JADX WARN: Code duplicated, block: B:280:0x109d  */
    /* JADX WARN: Code duplicated, block: B:281:0x10b4  */
    /* JADX WARN: Code duplicated, block: B:284:0x10c5  */
    /* JADX WARN: Code duplicated, block: B:285:0x10c9  */
    /* JADX WARN: Code duplicated, block: B:290:0x1165  */
    /* JADX WARN: Code duplicated, block: B:294:0x1193  */
    /* JADX WARN: Code duplicated, block: B:295:0x1197  */
    /* JADX WARN: Code duplicated, block: B:298:0x1233  */
    /* JADX WARN: Code duplicated, block: B:301:0x1247  */
    /* JADX WARN: Code duplicated, block: B:302:0x1253  */
    /* JADX WARN: Code duplicated, block: B:306:0x1306  */
    /* JADX WARN: Code duplicated, block: B:308:0x1322  */
    /* JADX WARN: Code duplicated, block: B:309:0x1326  */
    /* JADX WARN: Code duplicated, block: B:314:0x1351  */
    /* JADX WARN: Code duplicated, block: B:318:0x13b7  */
    /* JADX WARN: Code duplicated, block: B:322:0x13d7  */
    /* JADX WARN: Code duplicated, block: B:325:0x13ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:0x0228  */
    /* JADX WARN: Code duplicated, block: B:91:0x0240  */
    /* JADX WARN: Code duplicated, block: B:94:0x0260  */
    /* JADX WARN: Code duplicated, block: B:95:0x0279  */
    /* JADX WARN: Code duplicated, block: B:98:0x0299  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b2  */
    private static final Unit EpisodeGrid$lambda$19(List $episodes, WatchProgress $lastProgress, List $allEpisodes, Map $episodeLanguages, Set $viewedEpisodeIds, Function1 $onEpisodeClick, Function1 $onToggleViewed, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        MutableState mutableState;
        Object objRememberedValue2;
        Object obj2;
        MutableState mutableState2;
        Object objRememberedValue3;
        Object obj3;
        State state;
        Object objRememberedValue4;
        Object obj4;
        MutableIntState mutableIntState;
        Object objRememberedValue5;
        Object obj5;
        MutableIntState mutableIntState2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object obj6;
        EpisodeResumeAction episodeResumeAction;
        boolean z7;
        boolean zChanged;
        Object obj7;
        State state2;
        int iCoerceAtLeast;
        int i3;
        int iCoerceIn;
        List<Episode> listEpisodeGrid$lambda$17;
        List<Episode> list;
        Function0 constructor;
        String label;
        boolean z8;
        boolean zChangedInstance;
        Object obj8;
        Function0 constructor2;
        String str;
        Object objRememberedValue6;
        Object obj9;
        Function0 constructor3;
        Object objRememberedValue7;
        Object obj10;
        boolean zBooleanValue;
        Object objRememberedValue8;
        Object obj11;
        Function0 constructor4;
        Function0 constructor5;
        RowScope rowScope;
        int size;
        int i4;
        List listEmptyList;
        Episode episode;
        List list2;
        boolean z9;
        boolean z10;
        boolean zChangedInstance2;
        Object obj12;
        Function0 function0;
        boolean z11;
        boolean zChangedInstance3;
        Object obj13;
        Function0 constructor6;
        Object objRememberedValue9;
        Object obj14;
        boolean z12;
        boolean zChanged2;
        Object obj15;
        boolean z13;
        Function0 constructor7;
        Iterator<T> it;
        int iIntValue;
        boolean z14;
        boolean zChanged3;
        Object obj16;
        boolean z15;
        String str2;
        int iEpisodeGrid$lambda$10;
        int iCoerceAtMost;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($episodes, "episodes");
        Intrinsics.checkNotNullParameter($allEpisodes, "allEpisodes");
        Intrinsics.checkNotNullParameter($episodeLanguages, "episodeLanguages");
        Intrinsics.checkNotNullParameter($viewedEpisodeIds, "viewedEpisodeIds");
        Intrinsics.checkNotNullParameter($onEpisodeClick, "onEpisodeClick");
        Intrinsics.checkNotNullParameter($onToggleViewed, "onToggleViewed");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1900990521);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($episodes) : composerStartRestartGroup.changedInstance($episodes) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i5 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($lastProgress) : composerStartRestartGroup.changedInstance($lastProgress) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i5 |= (iUpdateChangedFlags & 512) == 0 ? composerStartRestartGroup.changed($allEpisodes) : composerStartRestartGroup.changedInstance($allEpisodes) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i5 |= (iUpdateChangedFlags & 4096) == 0 ? composerStartRestartGroup.changed($episodeLanguages) : composerStartRestartGroup.changedInstance($episodeLanguages) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i5 |= (iUpdateChangedFlags & 32768) == 0 ? composerStartRestartGroup.changed($viewedEpisodeIds) : composerStartRestartGroup.changedInstance($viewedEpisodeIds) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onEpisodeClick) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onToggleViewed) ? 1048576 : 524288;
        }
        if (($$default & 128) == 0) {
            if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changed(modifier) ? 8388608 : 4194304;
            }
            if ((i5 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 128) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1900990521, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj = mutableStateMutableStateOf$default;
                } else {
                    obj = objRememberedValue;
                }
                mutableState = (MutableState) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(SortOrder.NEWEST, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    obj2 = mutableStateMutableStateOf$default2;
                } else {
                    obj2 = objRememberedValue2;
                }
                mutableState2 = (MutableState) obj2;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    obj3 = mutableStateMutableStateOf$default3;
                } else {
                    obj3 = objRememberedValue3;
                }
                state = (MutableState) obj3;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    MutableIntState mutableIntStateMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(30);
                    composerStartRestartGroup.updateRememberedValue(mutableIntStateMutableIntStateOf);
                    obj4 = mutableIntStateMutableIntStateOf;
                } else {
                    obj4 = objRememberedValue4;
                }
                mutableIntState = (MutableIntState) obj4;
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    MutableIntState mutableIntStateMutableIntStateOf2 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(mutableIntStateMutableIntStateOf2);
                    obj5 = mutableIntStateMutableIntStateOf2;
                } else {
                    obj5 = objRememberedValue5;
                }
                mutableIntState2 = (MutableIntState) obj5;
                if ($episodes.size() > 30) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2;
                if ((i5 & 896) != 256 || ((i5 & 512) != 0 && composerStartRestartGroup.changed($allEpisodes))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i5 & 112) != 32 || ((i5 & 64) != 0 && composerStartRestartGroup.changed($lastProgress))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z4 | z5;
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!z6 || objRememberedValue10 == Composer.Companion.getEmpty()) {
                    EpisodeResumeAction episodeResumeActionResolveEpisodeResumeAction = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction($allEpisodes, $lastProgress);
                    composerStartRestartGroup.updateRememberedValue(episodeResumeActionResolveEpisodeResumeAction);
                    obj6 = episodeResumeActionResolveEpisodeResumeAction;
                } else {
                    obj6 = objRememberedValue10;
                }
                episodeResumeAction = (EpisodeResumeAction) obj6;
                String strEpisodeGrid$lambda$1 = EpisodeGrid$lambda$1(mutableState);
                SortOrder sortOrderEpisodeGrid$lambda$4 = EpisodeGrid$lambda$4(mutableState2);
                if ((i5 & 14) != 4 || ((i5 & 8) != 0 && composerStartRestartGroup.changed($episodes))) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged = z7 | composerStartRestartGroup.changed(strEpisodeGrid$lambda$1) | composerStartRestartGroup.changed(sortOrderEpisodeGrid$lambda$4.ordinal());
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue11 == Composer.Companion.getEmpty()) {
                    State stateDerivedStateOf = SnapshotStateKt.derivedStateOf(() -> {
                        return EpisodeGrid$lambda$16$0(r0, r1, r2);
                    });
                    composerStartRestartGroup.updateRememberedValue(stateDerivedStateOf);
                    obj7 = stateDerivedStateOf;
                } else {
                    obj7 = objRememberedValue11;
                }
                state2 = (State) obj7;
                if (z3) {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(((EpisodeGrid$lambda$17(state2).size() + EpisodeGrid$lambda$10(mutableIntState)) - 1) / EpisodeGrid$lambda$10(mutableIntState), 1);
                } else {
                    iCoerceAtLeast = 1;
                }
                i3 = iCoerceAtLeast;
                iCoerceIn = RangesKt.coerceIn(EpisodeGrid$lambda$13(mutableIntState2), 0, RangesKt.coerceAtLeast(i3 - 1, 0));
                if (iCoerceIn != EpisodeGrid$lambda$13(mutableIntState2)) {
                    mutableIntState2.setIntValue(iCoerceIn);
                }
                if (z3) {
                    iEpisodeGrid$lambda$10 = iCoerceIn * EpisodeGrid$lambda$10(mutableIntState);
                    iCoerceAtMost = RangesKt.coerceAtMost(iEpisodeGrid$lambda$10 + EpisodeGrid$lambda$10(mutableIntState), EpisodeGrid$lambda$17(state2).size());
                    if (iEpisodeGrid$lambda$10 < EpisodeGrid$lambda$17(state2).size()) {
                        listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(state2).subList(iEpisodeGrid$lambda$10, iCoerceAtMost);
                    } else {
                        listEpisodeGrid$lambda$17 = CollectionsKt.emptyList();
                    }
                } else {
                    listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(state2);
                }
                list = listEpisodeGrid$lambda$17;
                int i6 = 14 & (i5 >> 21);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i6 >> 3)) | (112 & (i6 >> 3)));
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                if (episodeResumeAction == null) {
                    composerStartRestartGroup.startReplaceGroup(-1797652096);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1797652095);
                    label = episodeResumeAction.getLabel();
                    if ((i5 & 458752) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChangedInstance = z8 | composerStartRestartGroup.changedInstance(episodeResumeAction);
                    Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue12 == Composer.Companion.getEmpty()) {
                        Function0 function1 = () -> {
                            return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                        };
                        label = label;
                        composerStartRestartGroup.updateRememberedValue(function1);
                        obj8 = function1;
                    } else {
                        obj8 = objRememberedValue12;
                    }
                    LastWatchedCard(label, (Function0) obj8, composerStartRestartGroup, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
                    Unit unit = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                String strEpisodeGrid$lambda$2 = EpisodeGrid$lambda$1(mutableState);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                TextFieldColors textFieldColors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.Companion.getGray-0d7_KjU(), Color.Companion.getGray-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 113246208, 0, 3072, 1744824060, 4095);
                Modifier modifier2 = SizeKt.height-3ABfNKs(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52.0f));
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f));
                str = strEpisodeGrid$lambda$2;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Function1 function2 = (v2) -> {
                        return EpisodeGrid$lambda$18$1$0$0(r0, r1, v2);
                    };
                    str = str;
                    composerStartRestartGroup.updateRememberedValue(function2);
                    obj9 = function2;
                } else {
                    obj9 = objRememberedValue6;
                }
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt = ComposableSingletons$EpisodeGridKt.INSTANCE;
                Function2<Composer, Integer, Unit> function3 = ComposableSingletons$EpisodeGridKt.lambda$1715763590;
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt2 = ComposableSingletons$EpisodeGridKt.INSTANCE;
                OutlinedTextFieldKt.OutlinedTextField(str, (Function1) obj9, modifier2, false, false, (TextStyle) null, (Function2) null, function3, ComposableSingletons$EpisodeGridKt.f3lambda$749997369, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shape, textFieldColors, composerStartRestartGroup, 113246256, 12779520, 0, 1932920);
                Modifier modifier3 = Modifier.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                    Function0 function4 = () -> {
                        return EpisodeGrid$lambda$18$1$1$0$0(r0);
                    };
                    composerStartRestartGroup.updateRememberedValue(function4);
                    obj10 = function4;
                } else {
                    obj10 = objRememberedValue7;
                }
                ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt3 = ComposableSingletons$EpisodeGridKt.INSTANCE;
                IconButtonKt.IconButton((Function0) obj10, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodeGridKt.f4lambda$1282318341, composerStartRestartGroup, 1572870, 62);
                zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                    Function0 function5 = () -> {
                        return EpisodeGrid$lambda$18$1$1$1$0(r0);
                    };
                    zBooleanValue = zBooleanValue;
                    composerStartRestartGroup.updateRememberedValue(function5);
                    obj11 = function5;
                } else {
                    obj11 = objRememberedValue8;
                }
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj11, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-14359148, true, (v3, v4, v5) -> {
                    return EpisodeGrid$lambda$18$1$1$2(r13, r14, r15, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 2044);
                composerStartRestartGroup.endNode();
                TextKt.Text-Nvy7gAk(EpisodeGrid$lambda$17(state2).size() + " eps", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 262122);
                composerStartRestartGroup.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
                if (list.isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(-1794457421);
                    if (StringsKt.isBlank(EpisodeGrid$lambda$1(mutableState))) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (z15) {
                        str2 = "Sin resultados para \"" + EpisodeGrid$lambda$1(mutableState) + "\"";
                    } else {
                        str2 = "Sin episodios";
                    }
                    TextKt.Text-Nvy7gAk(str2, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 432, 0, 262136);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1794118374);
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Modifier modifierVerticalScrollWithKeyboard = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(468.0f), 1, (Object) null), false, null, false, composerStartRestartGroup, 3078, 3);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScrollWithKeyboard);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1766918934);
                    for (List<Episode> list3 : CollectionsKt.chunked(list, 5)) {
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
                        constructor5 = ComposeUiNode.Companion.getConstructor();
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor5);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer5, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                        rowScope = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-879914627);
                        for (Episode episode2 : list3) {
                            listEmptyList = (List) $episodeLanguages.get(Integer.valueOf(episode2.getId()));
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List list4 = listEmptyList;
                            boolean zContains = $viewedEpisodeIds.contains(Integer.valueOf(episode2.getId()));
                            episode = episode2;
                            list2 = list4;
                            z9 = zContains;
                            if ((i5 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zChangedInstance2 = z10 | composerStartRestartGroup.changedInstance(episode2);
                            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue13 == Composer.Companion.getEmpty()) {
                                Function0 function6 = () -> {
                                    return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                                };
                                episode = episode;
                                list2 = list2;
                                z9 = z9;
                                composerStartRestartGroup.updateRememberedValue(function6);
                                obj12 = function6;
                            } else {
                                obj12 = objRememberedValue13;
                            }
                            function0 = (Function0) obj12;
                            if ((i5 & 3670016) == 1048576) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zChangedInstance3 = z11 | composerStartRestartGroup.changedInstance(episode2);
                            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance3 || objRememberedValue14 == Composer.Companion.getEmpty()) {
                                Episode episode3 = episode;
                                Function0 function7 = () -> {
                                    return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                                };
                                episode = episode3;
                                list2 = list2;
                                z9 = z9;
                                function0 = function0;
                                composerStartRestartGroup.updateRememberedValue(function7);
                                obj13 = function7;
                            } else {
                                obj13 = objRememberedValue14;
                            }
                            EpisodeCard(episode, list2, z9, function0, (Function0) obj13, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, Episode.$stable, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-879893453);
                        size = 5 - list3.size();
                        for (i4 = 0; i4 < size; i4++) {
                            SpacerKt.Spacer(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endNode();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
                if (z3) {
                    composerStartRestartGroup.startReplaceGroup(-1792299728);
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
                    constructor6 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor6);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer6, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                        Function0 function8 = () -> {
                            return EpisodeGrid$lambda$18$3$0$0(r0);
                        };
                        composerStartRestartGroup.updateRememberedValue(function8);
                        obj14 = function8;
                    } else {
                        obj14 = objRememberedValue9;
                    }
                    Function0 function9 = (Function0) obj14;
                    if (EpisodeGrid$lambda$13(mutableIntState2) > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    IconButtonKt.IconButton(function9, (Modifier) null, z12, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(573501103, true, (v1, v2) -> {
                        return EpisodeGrid$lambda$18$3$1(r8, v1, v2);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 58);
                    TextKt.Text-Nvy7gAk("Pág " + (EpisodeGrid$lambda$13(mutableIntState2) + 1) + " / " + i3, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 25008, 0, 262120);
                    zChanged2 = composerStartRestartGroup.changed(i3);
                    Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue15 == Composer.Companion.getEmpty()) {
                        Function0 function10 = () -> {
                            return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                        };
                        composerStartRestartGroup.updateRememberedValue(function10);
                        obj15 = function10;
                    } else {
                        obj15 = objRememberedValue15;
                    }
                    Function0 function11 = (Function0) obj15;
                    if (EpisodeGrid$lambda$13(mutableIntState2) < i3 - 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    IconButtonKt.IconButton(function11, (Modifier) null, z13, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(820719192, true, (v2, v3) -> {
                        return EpisodeGrid$lambda$18$3$3(r8, r9, v2, v3);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 58);
                    composerStartRestartGroup.endNode();
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default4);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor7);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer7, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Mostrar: ", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24966, 0, 262122);
                    composerStartRestartGroup.startReplaceGroup(1543138250);
                    it = PAGE_SIZES.iterator();
                    while (it.hasNext()) {
                        iIntValue = ((Number) it.next()).intValue();
                        if (EpisodeGrid$lambda$10(mutableIntState) == iIntValue) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean z16 = z14;
                        zChanged3 = composerStartRestartGroup.changed(iIntValue);
                        Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3 || objRememberedValue16 == Composer.Companion.getEmpty()) {
                            Function0 function12 = () -> {
                                return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                            };
                            composerStartRestartGroup.updateRememberedValue(function12);
                            obj16 = function12;
                        } else {
                            obj16 = objRememberedValue16;
                        }
                        ButtonKt.TextButton((Function0) obj16, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(82807681, true, (v2, v3, v4) -> {
                            return EpisodeGrid$lambda$18$4$0$1(r11, r12, v2, v3, v4);
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306368, 510);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1790101921);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return EpisodeGrid$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = User32.WS_CAPTION;
        i5 = i | i2;
        if ((i5 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 128) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1900990521, i5, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.EpisodeGrid (EpisodeGrid.kt:96)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                obj = mutableStateMutableStateOf$default4;
            } else {
                obj = objRememberedValue;
            }
            mutableState = (MutableState) obj;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(SortOrder.NEWEST, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                obj2 = mutableStateMutableStateOf$default5;
            } else {
                obj2 = objRememberedValue2;
            }
            mutableState2 = (MutableState) obj2;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                obj3 = mutableStateMutableStateOf$default6;
            } else {
                obj3 = objRememberedValue3;
            }
            state = (MutableState) obj3;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                MutableIntState mutableIntStateMutableIntStateOf3 = SnapshotIntStateKt.mutableIntStateOf(30);
                composerStartRestartGroup.updateRememberedValue(mutableIntStateMutableIntStateOf3);
                obj4 = mutableIntStateMutableIntStateOf3;
            } else {
                obj4 = objRememberedValue4;
            }
            mutableIntState = (MutableIntState) obj4;
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                MutableIntState mutableIntStateMutableIntStateOf4 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(mutableIntStateMutableIntStateOf4);
                obj5 = mutableIntStateMutableIntStateOf4;
            } else {
                obj5 = objRememberedValue5;
            }
            mutableIntState2 = (MutableIntState) obj5;
            if ($episodes.size() > 30) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2;
            if ((i5 & 896) != 256) {
                z4 = true;
            } else {
                z4 = true;
            }
            if ((i5 & 112) != 32) {
                z5 = true;
            } else {
                z5 = true;
            }
            z6 = z4 | z5;
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                EpisodeResumeAction episodeResumeActionResolveEpisodeResumeAction2 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction($allEpisodes, $lastProgress);
                composerStartRestartGroup.updateRememberedValue(episodeResumeActionResolveEpisodeResumeAction2);
                obj6 = episodeResumeActionResolveEpisodeResumeAction2;
            } else {
                EpisodeResumeAction episodeResumeActionResolveEpisodeResumeAction3 = EpisodeNavigationPolicyKt.resolveEpisodeResumeAction($allEpisodes, $lastProgress);
                composerStartRestartGroup.updateRememberedValue(episodeResumeActionResolveEpisodeResumeAction3);
                obj6 = episodeResumeActionResolveEpisodeResumeAction3;
            }
            episodeResumeAction = (EpisodeResumeAction) obj6;
            String strEpisodeGrid$lambda$3 = EpisodeGrid$lambda$1(mutableState);
            SortOrder sortOrderEpisodeGrid$lambda$5 = EpisodeGrid$lambda$4(mutableState2);
            if ((i5 & 14) != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            zChanged = z7 | composerStartRestartGroup.changed(strEpisodeGrid$lambda$3) | composerStartRestartGroup.changed(sortOrderEpisodeGrid$lambda$5.ordinal());
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                State stateDerivedStateOf2 = SnapshotStateKt.derivedStateOf(() -> {
                    return EpisodeGrid$lambda$16$0(r0, r1, r2);
                });
                composerStartRestartGroup.updateRememberedValue(stateDerivedStateOf2);
                obj7 = stateDerivedStateOf2;
            } else {
                State stateDerivedStateOf3 = SnapshotStateKt.derivedStateOf(() -> {
                    return EpisodeGrid$lambda$16$0(r0, r1, r2);
                });
                composerStartRestartGroup.updateRememberedValue(stateDerivedStateOf3);
                obj7 = stateDerivedStateOf3;
            }
            state2 = (State) obj7;
            if (z3) {
                iCoerceAtLeast = RangesKt.coerceAtLeast(((EpisodeGrid$lambda$17(state2).size() + EpisodeGrid$lambda$10(mutableIntState)) - 1) / EpisodeGrid$lambda$10(mutableIntState), 1);
            } else {
                iCoerceAtLeast = 1;
            }
            i3 = iCoerceAtLeast;
            iCoerceIn = RangesKt.coerceIn(EpisodeGrid$lambda$13(mutableIntState2), 0, RangesKt.coerceAtLeast(i3 - 1, 0));
            if (iCoerceIn != EpisodeGrid$lambda$13(mutableIntState2)) {
                mutableIntState2.setIntValue(iCoerceIn);
            }
            if (z3) {
                iEpisodeGrid$lambda$10 = iCoerceIn * EpisodeGrid$lambda$10(mutableIntState);
                iCoerceAtMost = RangesKt.coerceAtMost(iEpisodeGrid$lambda$10 + EpisodeGrid$lambda$10(mutableIntState), EpisodeGrid$lambda$17(state2).size());
                if (iEpisodeGrid$lambda$10 < EpisodeGrid$lambda$17(state2).size()) {
                    listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(state2).subList(iEpisodeGrid$lambda$10, iCoerceAtMost);
                } else {
                    listEpisodeGrid$lambda$17 = CollectionsKt.emptyList();
                }
            } else {
                listEpisodeGrid$lambda$17 = EpisodeGrid$lambda$17(state2);
            }
            list = listEpisodeGrid$lambda$17;
            int i7 = 14 & (i5 >> 21);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, (14 & (i7 >> 3)) | (112 & (i7 >> 3)));
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer8, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            if (episodeResumeAction == null) {
                composerStartRestartGroup.startReplaceGroup(-1797652096);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1797652095);
                label = episodeResumeAction.getLabel();
                if ((i5 & 458752) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChangedInstance = z8 | composerStartRestartGroup.changedInstance(episodeResumeAction);
                Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    Function0 function13 = () -> {
                        return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                    };
                    label = label;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    obj8 = function13;
                } else {
                    Function0 function14 = () -> {
                        return EpisodeGrid$lambda$18$0$0$0(r0, r1);
                    };
                    label = label;
                    composerStartRestartGroup.updateRememberedValue(function14);
                    obj8 = function14;
                }
                LastWatchedCard(label, (Function0) obj8, composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
                Unit unit3 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default5);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer9 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer9, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer9, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer9, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            String strEpisodeGrid$lambda$4 = EpisodeGrid$lambda$1(mutableState);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            TextFieldColors textFieldColors2 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0L, (TextSelectionColors) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.Companion.getGray-0d7_KjU(), Color.Companion.getGray-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 113246208, 0, 3072, 1744824060, 4095);
            Modifier modifier5 = SizeKt.height-3ABfNKs(RowScope.weight$default(rowScope5, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52.0f));
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f));
            str = strEpisodeGrid$lambda$4;
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Function1 function15 = (v2) -> {
                    return EpisodeGrid$lambda$18$1$0$0(r0, r1, v2);
                };
                str = str;
                composerStartRestartGroup.updateRememberedValue(function15);
                obj9 = function15;
            } else {
                obj9 = objRememberedValue6;
            }
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt4 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            Function2<Composer, Integer, Unit> function16 = ComposableSingletons$EpisodeGridKt.lambda$1715763590;
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt5 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1) obj9, modifier5, false, false, (TextStyle) null, (Function2) null, function16, ComposableSingletons$EpisodeGridKt.f3lambda$749997369, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shape2, textFieldColors2, composerStartRestartGroup, 113246256, 12779520, 0, 1932920);
            Modifier modifier6 = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer10 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer10, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer10, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer10, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer10, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Function0 function17 = () -> {
                    return EpisodeGrid$lambda$18$1$1$0$0(r0);
                };
                composerStartRestartGroup.updateRememberedValue(function17);
                obj10 = function17;
            } else {
                obj10 = objRememberedValue7;
            }
            ComposableSingletons$EpisodeGridKt composableSingletons$EpisodeGridKt6 = ComposableSingletons$EpisodeGridKt.INSTANCE;
            IconButtonKt.IconButton((Function0) obj10, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodeGridKt.f4lambda$1282318341, composerStartRestartGroup, 1572870, 62);
            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Function0 function18 = () -> {
                    return EpisodeGrid$lambda$18$1$1$1$0(r0);
                };
                zBooleanValue = zBooleanValue;
                composerStartRestartGroup.updateRememberedValue(function18);
                obj11 = function18;
            } else {
                obj11 = objRememberedValue8;
            }
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj11, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-14359148, true, (v3, v4, v5) -> {
                return EpisodeGrid$lambda$18$1$1$2(r13, r14, r15, v3, v4, v5);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 2044);
            composerStartRestartGroup.endNode();
            TextKt.Text-Nvy7gAk(EpisodeGrid$lambda$17(state2).size() + " eps", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 262122);
            composerStartRestartGroup.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
            if (list.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1794457421);
                if (StringsKt.isBlank(EpisodeGrid$lambda$1(mutableState))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (z15) {
                    str2 = "Sin resultados para \"" + EpisodeGrid$lambda$1(mutableState) + "\"";
                } else {
                    str2 = "Sin episodios";
                }
                TextKt.Text-Nvy7gAk(str2, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 432, 0, 262136);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1794118374);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Modifier modifierVerticalScrollWithKeyboard2 = KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(468.0f), 1, (Object) null), false, null, false, composerStartRestartGroup, 3078, 3);
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(vertical2, Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScrollWithKeyboard2);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer11 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer11, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer11, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer11, Integer.valueOf(iHashCode11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer11, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1766918934);
                while (r0.hasNext()) {
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default6);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer12 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer12, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer12, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer12, Integer.valueOf(iHashCode12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer12, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
                    rowScope = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-879914627);
                    while (r0.hasNext()) {
                        listEmptyList = (List) $episodeLanguages.get(Integer.valueOf(episode2.getId()));
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List list5 = listEmptyList;
                        boolean zContains2 = $viewedEpisodeIds.contains(Integer.valueOf(episode2.getId()));
                        episode = episode2;
                        list2 = list5;
                        z9 = zContains2;
                        if ((i5 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChangedInstance2 = z10 | composerStartRestartGroup.changedInstance(episode2);
                        Object objRememberedValue110 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            Function0 function19 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                            };
                            episode = episode;
                            list2 = list2;
                            z9 = z9;
                            composerStartRestartGroup.updateRememberedValue(function19);
                            obj12 = function19;
                        } else {
                            Function0 function110 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$0$0(r0, r1);
                            };
                            episode = episode;
                            list2 = list2;
                            z9 = z9;
                            composerStartRestartGroup.updateRememberedValue(function110);
                            obj12 = function110;
                        }
                        function0 = (Function0) obj12;
                        if ((i5 & 3670016) == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChangedInstance3 = z11 | composerStartRestartGroup.changedInstance(episode2);
                        Object objRememberedValue111 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3) {
                            Episode episode4 = episode;
                            Function0 function20 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                            };
                            episode = episode4;
                            list2 = list2;
                            z9 = z9;
                            function0 = function0;
                            composerStartRestartGroup.updateRememberedValue(function20);
                            obj13 = function20;
                        } else {
                            Episode episode5 = episode;
                            Function0 function21 = () -> {
                                return EpisodeGrid$lambda$18$2$0$0$0$1$0(r0, r1);
                            };
                            episode = episode5;
                            list2 = list2;
                            z9 = z9;
                            function0 = function0;
                            composerStartRestartGroup.updateRememberedValue(function21);
                            obj13 = function21;
                        }
                        EpisodeCard(episode, list2, z9, function0, (Function0) obj13, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, Episode.$stable, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-879893453);
                    size = 5 - list3.size();
                    while (i4 < size) {
                        SpacerKt.Spacer(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composerStartRestartGroup, 6);
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(-1792299728);
                Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default7);
                constructor6 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor6);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer13 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer13, measurePolicyRowMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer13, currentCompositionLocalMap13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer13, Integer.valueOf(iHashCode13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer13, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope6 = RowScopeInstance.INSTANCE;
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                    Function0 function22 = () -> {
                        return EpisodeGrid$lambda$18$3$0$0(r0);
                    };
                    composerStartRestartGroup.updateRememberedValue(function22);
                    obj14 = function22;
                } else {
                    obj14 = objRememberedValue9;
                }
                Function0 function23 = (Function0) obj14;
                if (EpisodeGrid$lambda$13(mutableIntState2) > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                IconButtonKt.IconButton(function23, (Modifier) null, z12, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(573501103, true, (v1, v2) -> {
                    return EpisodeGrid$lambda$18$3$1(r8, v1, v2);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 58);
                TextKt.Text-Nvy7gAk("Pág " + (EpisodeGrid$lambda$13(mutableIntState2) + 1) + " / " + i3, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 25008, 0, 262120);
                zChanged2 = composerStartRestartGroup.changed(i3);
                Object objRememberedValue112 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    Function0 function111 = () -> {
                        return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                    };
                    composerStartRestartGroup.updateRememberedValue(function111);
                    obj15 = function111;
                } else {
                    Function0 function112 = () -> {
                        return EpisodeGrid$lambda$18$3$2$0(r0, r1);
                    };
                    composerStartRestartGroup.updateRememberedValue(function112);
                    obj15 = function112;
                }
                Function0 function113 = (Function0) obj15;
                if (EpisodeGrid$lambda$13(mutableIntState2) < i3 - 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                IconButtonKt.IconButton(function113, (Modifier) null, z13, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(820719192, true, (v2, v3) -> {
                    return EpisodeGrid$lambda$18$3$3(r8, r9, v2, v3);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 58);
                composerStartRestartGroup.endNode();
                Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default8);
                constructor7 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor7);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer14 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer14, measurePolicyRowMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer14, currentCompositionLocalMap14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer14, Integer.valueOf(iHashCode14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer14, modifierMaterializeModifier14, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Mostrar: ", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24966, 0, 262122);
                composerStartRestartGroup.startReplaceGroup(1543138250);
                it = PAGE_SIZES.iterator();
                while (it.hasNext()) {
                    iIntValue = ((Number) it.next()).intValue();
                    if (EpisodeGrid$lambda$10(mutableIntState) == iIntValue) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z17 = z14;
                    zChanged3 = composerStartRestartGroup.changed(iIntValue);
                    Object objRememberedValue113 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        Function0 function114 = () -> {
                            return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                        };
                        composerStartRestartGroup.updateRememberedValue(function114);
                        obj16 = function114;
                    } else {
                        Function0 function115 = () -> {
                            return EpisodeGrid$lambda$18$4$0$0$0(r0, r1, r2);
                        };
                        composerStartRestartGroup.updateRememberedValue(function115);
                        obj16 = function115;
                    }
                    ButtonKt.TextButton((Function0) obj16, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(82807681, true, (v2, v3, v4) -> {
                        return EpisodeGrid$lambda$18$4$0$1(r11, r12, v2, v3, v4);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306368, 510);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1790101921);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier7 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return EpisodeGrid$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
        return Unit.INSTANCE;
    }
}
