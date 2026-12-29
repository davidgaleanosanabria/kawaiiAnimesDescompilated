package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.ArrowDownwardKt;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material.icons.filled.ArrowUpwardKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import androidx.compose.ui.window.PopupProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEpisodeRange;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.components.UiStateContentKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\r\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001aI\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a\u008d\u0001\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u001b\u001a5\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u001e\u001a;\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00182\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010%\u001aG\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u00182\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0004\b-\u0010.\u001ak\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0013042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0004\b6\u00107\u001ag\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u00152\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010?\"\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006@²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010A\u001a\u000202X\u008a\u008e\u0002"}, d2 = {"EpisodesScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;", "onEpisodeClick", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EpisodesScreenContent", "BulkDownloadDialog", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;", "onLanguageSelected", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onRangeSelected", "", "onCustomRangeSelected", "onCustomRangeChanged", "", "onConfirm", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel$EpisodesUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadMessageDialog", "message", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "WatchedGreen", "Landroidx/compose/ui/graphics/Color;", "J", "EpisodeNumberSearch", "query", "onQueryChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LastWatchedCard", "label", "onClick", "cardHeight", "Landroidx/compose/ui/unit/Dp;", "epNumSize", "Landroidx/compose/ui/unit/TextUnit;", "LastWatchedCard-5NEyAB4", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;FJLandroidx/compose/runtime/Composer;I)V", "EpisodeGridCard", "episode", "isViewed", "", "languages", "", "onLongClick", "EpisodeGridCard-Hrtwx8A", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FJLandroidx/compose/runtime/Composer;I)V", "PaginationControls", "currentPage", "totalPages", "pageSize", "onPageSizeChange", "onPreviousPage", "onNextPage", "(IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "expanded"})
@SourceDebugExtension({"SMAP\nEpisodesScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodesScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,769:1\n1047#2,6:770\n1047#2,6:776\n1047#2,6:782\n1047#2,6:788\n1047#2,6:794\n1047#2,6:800\n1047#2,6:806\n1047#2,6:1010\n1047#2,6:1016\n1047#2,6:1120\n1047#2,6:1126\n1047#2,6:1222\n1047#2,6:1228\n1047#2,6:1234\n1047#2,6:1240\n1047#2,6:1246\n1047#2,6:1252\n1047#2,6:1258\n1047#2,6:1315\n1047#2,6:1323\n1047#2,6:1402\n1047#2,6:1415\n1047#2,6:1454\n1047#2,6:1542\n1047#2,6:1549\n777#3:812\n873#3:813\n2091#3,3:814\n874#3:817\n1227#3:996\n2199#3:1401\n2200#3:1408\n2208#3,2:1413\n2210#3:1464\n2199#3:1548\n2200#3:1555\n142#4:818\n142#4:819\n142#4:820\n142#4:885\n142#4:894\n142#4:895\n142#4:896\n142#4:961\n142#4:962\n142#4:997\n142#4:1022\n142#4:1023\n142#4:1024\n142#4:1086\n142#4:1119\n142#4:1185\n142#4:1264\n142#4:1321\n142#4:1322\n142#4:1333\n142#4:1334\n142#4:1335\n142#4:1367\n142#4:1421\n142#4:1465\n142#4:1530\n142#4:1539\n142#4:1540\n142#4:1541\n70#5:821\n68#5,8:822\n77#5:893\n70#5:897\n68#5,8:898\n77#5:1009\n70#5:1087\n67#5,9:1088\n77#5:1135\n70#5:1283\n67#5,9:1284\n77#5:1332\n81#6,6:830\n88#6,6:845\n81#6,6:863\n88#6,6:878\n96#6:888\n96#6:892\n81#6,6:906\n88#6,6:921\n81#6,6:939\n88#6,6:954\n81#6,6:974\n88#6,6:989\n96#6:1000\n96#6:1004\n96#6:1008\n81#6,6:1031\n88#6,6:1046\n81#6,6:1064\n88#6,6:1079\n81#6,6:1097\n88#6,6:1112\n96#6:1134\n96#6:1138\n81#6,6:1151\n88#6,6:1166\n96#6:1175\n96#6:1179\n81#6,6:1196\n88#6,6:1211\n96#6:1220\n81#6,6:1293\n88#6,6:1308\n96#6:1331\n81#6,6:1345\n88#6,6:1360\n81#6,6:1379\n88#6,6:1394\n96#6:1411\n81#6,6:1432\n88#6,6:1447\n96#6:1462\n81#6,6:1476\n88#6,6:1491\n96#6:1500\n81#6,6:1508\n88#6,6:1523\n96#6:1533\n96#6:1537\n402#7,9:836\n411#7:851\n402#7,9:869\n411#7:884\n412#7,2:886\n412#7,2:890\n402#7,9:912\n411#7:927\n402#7,9:945\n411#7:960\n402#7,9:980\n411#7:995\n412#7,2:998\n412#7,2:1002\n412#7,2:1006\n402#7,9:1037\n411#7:1052\n402#7,9:1070\n411#7:1085\n402#7,9:1103\n411#7:1118\n412#7,2:1132\n412#7,2:1136\n402#7,9:1157\n411#7,3:1172\n412#7,2:1177\n402#7,9:1202\n411#7,3:1217\n402#7,9:1299\n411#7:1314\n412#7,2:1329\n402#7,9:1351\n411#7:1366\n402#7,9:1385\n411#7:1400\n412#7,2:1409\n402#7,9:1438\n411#7:1453\n412#7,2:1460\n402#7,9:1482\n411#7,3:1497\n402#7,9:1514\n411#7:1529\n412#7,2:1531\n412#7,2:1535\n99#8:852\n95#8,10:853\n106#8:889\n99#8:963\n95#8,10:964\n106#8:1001\n99#8,6:1025\n99#8:1053\n95#8,10:1054\n106#8:1139\n99#8:1140\n95#8,10:1141\n106#8:1176\n106#8:1180\n99#8:1368\n95#8,10:1369\n106#8:1412\n99#8:1422\n96#8,9:1423\n106#8:1463\n99#8:1466\n96#8,9:1467\n106#8:1501\n99#8,6:1502\n106#8:1534\n87#9:928\n83#9,10:929\n94#9:1005\n87#9:1186\n84#9,9:1187\n94#9:1221\n87#9:1336\n85#9,8:1337\n94#9:1538\n85#10:1181\n85#10:1182\n117#10,2:1183\n669#11,18:1265\n*S KotlinDebug\n*F\n+ 1 EpisodesScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt\n*L\n336#1:770,6\n337#1:776,6\n338#1:782,6\n339#1:788,6\n340#1:794,6\n341#1:800,6\n346#1:806,6\n690#1:1010,6\n691#1:1016,6\n713#1:1120,6\n730#1:1126,6\n168#1:1222,6\n190#1:1228,6\n248#1:1234,6\n249#1:1240,6\n250#1:1246,6\n263#1:1252,6\n276#1:1258,6\n215#1:1315,6\n237#1:1323,6\n404#1:1402,6\n425#1:1415,6\n432#1:1454,6\n546#1:1542,6\n735#1:1549,6\n360#1:812\n360#1:813\n361#1:814,3\n360#1:817\n668#1:996\n402#1:1401\n402#1:1408\n421#1:1413,2\n421#1:1464\n732#1:1548\n732#1:1555\n556#1:818\n575#1:819\n577#1:820\n590#1:885\n633#1:894\n637#1:895\n639#1:896\n663#1:961\n665#1:962\n669#1:997\n701#1:1022\n702#1:1023\n704#1:1024\n711#1:1086\n714#1:1119\n145#1:1185\n295#1:1264\n234#1:1321\n235#1:1322\n386#1:1333\n388#1:1334\n389#1:1335\n401#1:1367\n426#1:1421\n443#1:1465\n486#1:1530\n377#1:1539\n379#1:1540\n381#1:1541\n571#1:821\n571#1:822,8\n571#1:893\n629#1:897\n629#1:898,8\n629#1:1009\n711#1:1087\n711#1:1088,9\n711#1:1135\n201#1:1283\n201#1:1284,9\n201#1:1332\n571#1:830,6\n571#1:845,6\n581#1:863,6\n581#1:878,6\n581#1:888\n571#1:892\n629#1:906,6\n629#1:921,6\n649#1:939,6\n649#1:954,6\n664#1:974,6\n664#1:989,6\n664#1:1000\n649#1:1004\n629#1:1008\n696#1:1031,6\n696#1:1046,6\n706#1:1064,6\n706#1:1079,6\n711#1:1097,6\n711#1:1112,6\n711#1:1134\n706#1:1138\n745#1:1151,6\n745#1:1166,6\n745#1:1175\n696#1:1179\n142#1:1196,6\n142#1:1211,6\n142#1:1220\n201#1:1293,6\n201#1:1308,6\n201#1:1331\n383#1:1345,6\n383#1:1360,6\n401#1:1379,6\n401#1:1394,6\n401#1:1411\n422#1:1432,6\n422#1:1447,6\n422#1:1462\n439#1:1476,6\n439#1:1491,6\n439#1:1500\n478#1:1508,6\n478#1:1523,6\n478#1:1533\n383#1:1537\n571#1:836,9\n571#1:851\n581#1:869,9\n581#1:884\n581#1:886,2\n571#1:890,2\n629#1:912,9\n629#1:927\n649#1:945,9\n649#1:960\n664#1:980,9\n664#1:995\n664#1:998,2\n649#1:1002,2\n629#1:1006,2\n696#1:1037,9\n696#1:1052\n706#1:1070,9\n706#1:1085\n711#1:1103,9\n711#1:1118\n711#1:1132,2\n706#1:1136,2\n745#1:1157,9\n745#1:1172,3\n696#1:1177,2\n142#1:1202,9\n142#1:1217,3\n201#1:1299,9\n201#1:1314\n201#1:1329,2\n383#1:1351,9\n383#1:1366\n401#1:1385,9\n401#1:1400\n401#1:1409,2\n422#1:1438,9\n422#1:1453\n422#1:1460,2\n439#1:1482,9\n439#1:1497,3\n478#1:1514,9\n478#1:1529\n478#1:1531,2\n383#1:1535,2\n581#1:852\n581#1:853,10\n581#1:889\n664#1:963\n664#1:964,10\n664#1:1001\n696#1:1025,6\n706#1:1053\n706#1:1054,10\n706#1:1139\n745#1:1140\n745#1:1141,10\n745#1:1176\n696#1:1180\n401#1:1368\n401#1:1369,10\n401#1:1412\n422#1:1422\n422#1:1423,9\n422#1:1463\n439#1:1466\n439#1:1467,9\n439#1:1501\n478#1:1502,6\n478#1:1534\n649#1:928\n649#1:929,10\n649#1:1005\n142#1:1186\n142#1:1187,9\n142#1:1221\n383#1:1336\n383#1:1337,8\n383#1:1538\n118#1:1181\n691#1:1182\n691#1:1183,2\n303#1:1265,18\n*E\n"})
public final class EpisodesScreenKt {
    private static final long WatchedGreen = ColorKt.Color(4283215696L);

    private static final Unit EpisodesScreen$lambda$0(EpisodesViewModel $viewModel, Function1 $onEpisodeClick, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        EpisodesScreen($viewModel, $onEpisodeClick, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$11(EpisodesViewModel $viewModel, Function1 $onEpisodeClick, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        EpisodesScreenContent($viewModel, $onEpisodeClick, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BulkDownloadDialog$lambda$2(EpisodesViewModel.EpisodesUiState $state, Function1 $onLanguageSelected, Function1 $onRangeSelected, Function0 $onCustomRangeSelected, Function1 $onCustomRangeChanged, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        BulkDownloadDialog($state, $onLanguageSelected, $onRangeSelected, $onCustomRangeSelected, $onCustomRangeChanged, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadMessageDialog$lambda$2(String $message, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        DownloadMessageDialog($message, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EpisodeNumberSearch$lambda$1(String $query, Function1 $onQueryChange, int $$changed, Composer $composer, int $force) {
        EpisodeNumberSearch($query, $onQueryChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit LastWatchedCard_5NEyAB4$lambda$1(String $label, Function0 $onClick, float $cardHeight, long $epNumSize, int $$changed, Composer $composer, int $force) {
        m1174LastWatchedCard5NEyAB4($label, $onClick, $cardHeight, $epNumSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit EpisodeGridCard_Hrtwx8A$lambda$1(Episode $episode, boolean $isViewed, List $languages, Function0 $onClick, Function0 $onLongClick, float $cardHeight, long $epNumSize, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m1175EpisodeGridCardHrtwx8A($episode, $isViewed, $languages, $onClick, $onLongClick, $cardHeight, $epNumSize, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PaginationControls$lambda$5(int $currentPage, int $totalPages, int $pageSize, Function1 $onPageSizeChange, Function0 $onPreviousPage, Function0 $onNextPage, int $$changed, Composer $composer, int $force) {
        PaginationControls($currentPage, $totalPages, $pageSize, $onPageSizeChange, $onPreviousPage, $onNextPage, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1206355381, startOffset = 4603, endOffset = 4786)
    @Composable
    public static final void EpisodesScreen(EpisodesViewModel viewModel, Function1<? super Episode, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onEpisodeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1206355381);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1206355381, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreen (EpisodesScreen.kt:97)");
            }
            EpisodesScreenContent(viewModel, function1, function0, $composer2, EpisodesViewModel.$stable | (14 & $dirty) | (112 & $dirty) | (896 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return EpisodesScreen$lambda$0(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 777968480, startOffset = 5201, endOffset = 15797)
    @Composable
    private static void EpisodesScreenContent(EpisodesViewModel viewModel, Function1<? super Episode, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onEpisodeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(777968480);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(777968480, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent (EpisodesScreen.kt:116)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            TopAppBarScrollBehavior scrollBehavior = TopAppBarDefaults.INSTANCE.enterAlwaysScrollBehavior((TopAppBarState) null, (Function0) null, (AnimationSpec) null, (DecayAnimationSpec) null, $composer2, 24576, 15);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            float screenPadding = Dimens.INSTANCE.m1900episodeScreenPaddingchRvn1I($composer2, 6);
            float gridSpacing = Dimens.INSTANCE.m1898episodeGridSpacingchRvn1I($composer2, 6);
            float gridMinSize = Dimens.INSTANCE.m1897episodeGridMinSizechRvn1I($composer2, 6);
            float cardHeight = Dimens.INSTANCE.m1899episodeGridCardHeightchRvn1I($composer2, 6);
            long epNumSize = Dimens.INSTANCE.m1901episodeNumberSize5XXgJZs($composer2, 6);
            ScaffoldKt.Scaffold-TvnljyQ(NestedScrollModifierKt.nestedScroll$default(Modifier.Companion, scrollBehavior.getNestedScrollConnection(), (NestedScrollDispatcher) null, 2, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1077042404, true, (v4, v5) -> {
                return EpisodesScreenContent$lambda$1(r3, r4, r5, r6, v4, v5);
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1993945991, true, (v2, v3) -> {
                return EpisodesScreenContent$lambda$2(r6, r7, v2, v3);
            }, $composer2, 54), 0, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1663485775, true, (v9, v10, v11) -> {
                return EpisodesScreenContent$lambda$3(r11, r12, r13, r14, r15, r16, r17, r18, r19, v9, v10, v11);
            }, $composer2, 54), $composer2, 805330992, 428);
            if (EpisodesScreenContent$lambda$0(state$delegate).getShowBulkDownload()) {
                $composer2.startReplaceGroup(825403576);
                EpisodesViewModel.EpisodesUiState episodesUiStateEpisodesScreenContent$lambda$0 = EpisodesScreenContent$lambda$0(state$delegate);
                boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$4$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiStateEpisodesScreenContent$lambda$0;
                    $composer2.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv;
                }
                Function1 function2 = (KFunction) obj2;
                boolean invalid$iv2 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    EpisodesViewModel.EpisodesUiState episodesUiState = episodesUiStateEpisodesScreenContent$lambda$0;
                    Object value$iv2 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$5$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiState;
                    function2 = function2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj3 = value$iv2;
                } else {
                    obj3 = it$iv2;
                }
                Function1 function3 = (KFunction) obj3;
                boolean invalid$iv3 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    EpisodesViewModel.EpisodesUiState episodesUiState2 = episodesUiStateEpisodesScreenContent$lambda$0;
                    Object value$iv3 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$6$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiState2;
                    function2 = function2;
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv3);
                    obj4 = value$iv3;
                } else {
                    obj4 = it$iv3;
                }
                Function0 function4 = (KFunction) obj4;
                boolean invalid$iv4 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    EpisodesViewModel.EpisodesUiState episodesUiState3 = episodesUiStateEpisodesScreenContent$lambda$0;
                    Object value$iv4 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$7$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiState3;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    $composer2.updateRememberedValue(value$iv4);
                    obj5 = value$iv4;
                } else {
                    obj5 = it$iv4;
                }
                Function1 function5 = (KFunction) obj5;
                boolean invalid$iv5 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    EpisodesViewModel.EpisodesUiState episodesUiState4 = episodesUiStateEpisodesScreenContent$lambda$0;
                    Object value$iv5 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$8$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiState4;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    $composer2.updateRememberedValue(value$iv5);
                    obj6 = value$iv5;
                } else {
                    obj6 = it$iv5;
                }
                Function0 function6 = (KFunction) obj6;
                boolean invalid$iv6 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    EpisodesViewModel.EpisodesUiState episodesUiState5 = episodesUiStateEpisodesScreenContent$lambda$0;
                    Object value$iv6 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$9$1(viewModel);
                    episodesUiStateEpisodesScreenContent$lambda$0 = episodesUiState5;
                    function2 = function2;
                    function3 = function3;
                    function4 = function4;
                    function5 = function5;
                    function6 = function6;
                    $composer2.updateRememberedValue(value$iv6);
                    obj7 = value$iv6;
                } else {
                    obj7 = it$iv6;
                }
                BulkDownloadDialog(episodesUiStateEpisodesScreenContent$lambda$0, function2, function3, function4, function5, function6, (KFunction) obj7, $composer2, EpisodesViewModel.EpisodesUiState.$stable);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(825843714);
                $composer2.endReplaceGroup();
            }
            String downloadMessage = EpisodesScreenContent$lambda$0(state$delegate).getDownloadMessage();
            if (downloadMessage == null) {
                $composer2.startReplaceGroup(825875457);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(825875458);
                String str = downloadMessage;
                boolean invalid$iv7 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$10$1$1(viewModel);
                    str = str;
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                } else {
                    obj = it$iv7;
                }
                DownloadMessageDialog(str, (KFunction) obj, $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return EpisodesScreenContent$lambda$11(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EpisodesViewModel.EpisodesUiState EpisodesScreenContent$lambda$0(State<EpisodesViewModel.EpisodesUiState> state) {
        return (EpisodesViewModel.EpisodesUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 502441954, startOffset = 5997, endOffset = 6313)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$1$1(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(502441954, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous> (EpisodesScreen.kt:133)");
            }
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodesScreenKt.lambda$582117760, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2067683104, startOffset = 6339, endOffset = 7492)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$1$0(State $state$delegate, Composer $composer, int $changed) {
        String str;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2067683104, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous> (EpisodesScreen.kt:141)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, Dp.constructor-impl(16.0f), 0.0f, 11, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getEnd();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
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
            String animeName = EpisodesScreenContent$lambda$0($state$delegate).getAnimeName();
            if (animeName == null) {
                $composer.startReplaceGroup(-408072385);
                String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_title(Res.string.INSTANCE), $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource;
            } else {
                $composer.startReplaceGroup(-408072974);
                $composer.endReplaceGroup();
                str = animeName;
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall(), $composer, 0, 28032, 101374);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall(), ColorKt.Color(3019898879L), 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777210, (Object) null), $composer, 0, 0, 130046);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1344376587, startOffset = 7520, endOffset = 7979)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$1$2(EpisodesViewModel $viewModel, State $state$delegate, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1344376587, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous> (EpisodesScreen.kt:166)");
            }
            if (EpisodesScreenContent$lambda$0($state$delegate).isPremium()) {
                if (!(!EpisodesScreenContent$lambda$0($state$delegate).getAllEpisodes().isEmpty())) {
                    $composer.startReplaceGroup(-246694409);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-247044213);
                    boolean invalid$iv = $composer.changedInstance($viewModel);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$1$3$1$1($viewModel);
                        $composer.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
                    IconButtonKt.IconButton((KFunction) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodesScreenKt.f34lambda$2141186958, $composer, 1572864, 62);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(-246694409);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1077042404, startOffset = 5939, endOffset = 8453)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$1(TopAppBarScrollBehavior $scrollBehavior, State $state$delegate, Function0 $onBack, EpisodesViewModel $viewModel, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1077042404, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous> (EpisodesScreen.kt:131)");
            }
            AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(-2067683104, true, (v1, v2) -> {
                return EpisodesScreenContent$lambda$1$0(r2, v1, v2);
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(502441954, true, (v1, v2) -> {
                return EpisodesScreenContent$lambda$1$1(r4, v1, v2);
            }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(1344376587, true, (v2, v3, v4) -> {
                return EpisodesScreenContent$lambda$1$2(r5, r6, v2, v3, v4);
            }, $composer, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, $composer, 1600896, 32), $scrollBehavior, (PaddingValues) null, $composer, 3462, 306);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1993945991, startOffset = 8486, endOffset = 9079)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$2(EpisodesViewModel $viewModel, State $state$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1993945991, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous> (EpisodesScreen.kt:186)");
            }
            if (EpisodesScreenContent$lambda$0($state$delegate).getAnimeName() != null && !EpisodesScreenContent$lambda$0($state$delegate).isLoading() && EpisodesScreenContent$lambda$0($state$delegate).getError() == null) {
                $composer.startReplaceGroup(2047770680);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                boolean invalid$iv = $composer.changedInstance($viewModel);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return EpisodesScreenContent$lambda$2$0$0(r0);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, (Modifier) null, (Shape) null, j, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-377005700, true, (v1, v2) -> {
                    return EpisodesScreenContent$lambda$2$1(r9, v1, v2);
                }, $composer, 54), $composer, User32.WS_CAPTION, 118);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2048231433);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$2$0$0(EpisodesViewModel $viewModel) {
        $viewModel.toggleSort();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -377005700, startOffset = 8758, endOffset = 9055)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$2$1(State $state$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377005700, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous> (EpisodesScreen.kt:191)");
            }
            IconKt.Icon-ww6aTOc(EpisodesScreenContent$lambda$0($state$delegate).isSortAsc() ? ArrowDownwardKt.getArrowDownward(Icons.INSTANCE.getDefault()) : ArrowUpwardKt.getArrowUpward(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_sort(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1663485775, startOffset = 9087, endOffset = 15178)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$3(EpisodesViewModel $viewModel, float $gridMinSize, LazyGridState $gridState, float $screenPadding, float $gridSpacing, State $state$delegate, Function1 $onEpisodeClick, float $cardHeight, long $epNumSize, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1663485775, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous> (EpisodesScreen.kt:200)");
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, padding.calculateTopPadding-D9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            if (EpisodesScreenContent$lambda$0($state$delegate).isLoading()) {
                $composer.startReplaceGroup(859187534);
                UiStateContentKt.LoadingStateContent(null, null, $composer, 0, 3);
                $composer.endReplaceGroup();
            } else if (EpisodesScreenContent$lambda$0($state$delegate).getError() != null) {
                $composer.startReplaceGroup(859292686);
                String error = EpisodesScreenContent$lambda$0($state$delegate).getError();
                if (error == null) {
                    error = "";
                }
                boolean invalid$iv = $composer.changedInstance($viewModel);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    String str = error;
                    Object value$iv = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$3$1$1$1($viewModel);
                    error = str;
                    $composer.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv;
                }
                UiStateContentKt.ErrorStateContent(error, (KFunction) obj2, null, null, $composer, 0, 12);
                $composer.endReplaceGroup();
            } else if (EpisodesScreenContent$lambda$0($state$delegate).getAnimeName() != null) {
                $composer.startReplaceGroup(859680465);
                boolean showEpisodeNavigation = EpisodesScreenContent$lambda$0($state$delegate).getAllEpisodes().size() >= 25;
                GridCells adaptive = new GridCells.Adaptive($gridMinSize, (DefaultConstructorMarker) null);
                Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, $gridState, EpisodesScreenContent$lambda$0($state$delegate).getFilteredEpisodes().size() + 3, true), 0.0f, 1, (Object) null), $screenPadding, 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4($gridSpacing);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4($gridSpacing);
                GridCells gridCells = adaptive;
                Modifier modifier2 = modifier;
                LazyGridState lazyGridState = $gridState;
                PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, Dp.constructor-impl(8.0f), 0.0f, Dp.constructor-impl(80.0f), 5, (Object) null);
                boolean z = false;
                Arrangement.Vertical vertical2 = vertical;
                Arrangement.Horizontal horizontal2 = horizontal;
                FlingBehavior flingBehavior = null;
                boolean z2 = false;
                OverscrollEffect overscrollEffect = null;
                LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                boolean invalid$iv2 = $composer.changed(showEpisodeNavigation) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel) | $composer.changed($onEpisodeClick) | $composer.changed($cardHeight) | $composer.changed($epNumSize);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v6) -> {
                        return EpisodesScreenContent$lambda$3$0$1$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    gridCells = gridCells;
                    modifier2 = modifier2;
                    lazyGridState = lazyGridState;
                    paddingValues = paddingValues;
                    z = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior = null;
                    z2 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    obj = it$iv2;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 3072, 0, 1936);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(864719422);
                UiStateContentKt.EmptyStateContent(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_information(Res.string.INSTANCE), $composer, 0), null, null, null, $composer, 48, 12);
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

    private static final Unit EpisodesScreenContent$lambda$3$0$1$0(boolean $showEpisodeNavigation, final EpisodesViewModel $viewModel, final State $state$delegate, final Function1 $onEpisodeClick, final float $cardHeight, final long $epNumSize, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        if ($showEpisodeNavigation) {
            LazyGridScope.item$default($this$LazyVerticalGrid, "pagination", EpisodesScreenKt::EpisodesScreenContent$lambda$3$0$1$0$0, (Object) null, ComposableLambdaKt.composableLambdaInstance(-761528375, true, (v2, v3, v4) -> {
                return EpisodesScreenContent$lambda$3$0$1$0$1(r6, r7, v2, v3, v4);
            }), 4, (Object) null);
        }
        if ($showEpisodeNavigation) {
            LazyGridScope.item$default($this$LazyVerticalGrid, "episode_search", EpisodesScreenKt::EpisodesScreenContent$lambda$3$0$1$0$2, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1705992398, true, (v2, v3, v4) -> {
                return EpisodesScreenContent$lambda$3$0$1$0$3(r6, r7, v2, v3, v4);
            }), 4, (Object) null);
        }
        EpisodeResumeAction action = EpisodesScreenContent$lambda$0($state$delegate).getResumeAction();
        if (action != null) {
            LazyGridScope.item$default($this$LazyVerticalGrid, "last_watched", EpisodesScreenKt::EpisodesScreenContent$lambda$3$0$1$0$4$0, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1566821845, true, (v4, v5, v6) -> {
                return EpisodesScreenContent$lambda$3$0$1$0$4$1(r6, r7, r8, r9, v4, v5, v6);
            }), 4, (Object) null);
        }
        if ((!StringsKt.isBlank(EpisodesScreenContent$lambda$0($state$delegate).getEpisodeSearchQuery())) && EpisodesScreenContent$lambda$0($state$delegate).getFilteredEpisodes().isEmpty()) {
            LazyGridScope.item$default($this$LazyVerticalGrid, "empty_episode_search", EpisodesScreenKt::EpisodesScreenContent$lambda$3$0$1$0$5, (Object) null, ComposableLambdaKt.composableLambdaInstance(-134757615, true, (v1, v2, v3) -> {
                return EpisodesScreenContent$lambda$3$0$1$0$6(r6, v1, v2, v3);
            }), 4, (Object) null);
        }
        final List<Episode> filteredEpisodes = EpisodesScreenContent$lambda$0($state$delegate).getFilteredEpisodes();
        final Function1 key$iv = EpisodesScreenKt::EpisodesScreenContent$lambda$3$0$1$0$7;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt$EpisodesScreenContent$lambda$3$0$1$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items(filteredEpisodes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt$EpisodesScreenContent$lambda$3$0$1$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke(filteredEpisodes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke(filteredEpisodes.get(((Number) p1).intValue()));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt$EpisodesScreenContent$lambda$3$0$1$0$$inlined$items$default$4
            private Object invoke(int index) {
                return contentType$iv.invoke(filteredEpisodes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke(filteredEpisodes.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt$EpisodesScreenContent$lambda$3$0$1$0$$inlined$items$default$5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @FunctionKeyMeta(key = -1117249557, startOffset = 31394, endOffset = 31432)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                Object obj;
                Object obj2;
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
                    ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                }
                int $changed2 = 14 & $dirty;
                Episode episode = (Episode) filteredEpisodes.get(it);
                $composer.startReplaceGroup(1695975335);
                boolean isViewed = EpisodesScreenKt.EpisodesScreenContent$lambda$0($state$delegate).getViewedEpisodeIds().contains(Integer.valueOf(episode.getId()));
                List<AnimeLanguage> listEmptyList = EpisodesScreenKt.EpisodesScreenContent$lambda$0($state$delegate).getEpisodeLanguages().get(Integer.valueOf(episode.getId()));
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<AnimeLanguage> list = listEmptyList;
                Episode episode2 = episode;
                boolean z = isViewed;
                List<AnimeLanguage> list2 = list;
                boolean invalid$iv = $composer.changed($onEpisodeClick) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(episode)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1($onEpisodeClick, episode);
                    episode2 = episode2;
                    z = z;
                    list2 = list2;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                boolean invalid$iv2 = $composer.changedInstance($viewModel) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(episode)) || ($changed2 & 48) == 32);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Episode episode3 = episode2;
                    Object value$iv2 = (Function0) new EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1($viewModel, episode);
                    episode2 = episode3;
                    z = z;
                    list2 = list2;
                    function0 = function0;
                    $composer.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                EpisodesScreenKt.m1175EpisodeGridCardHrtwx8A(episode2, z, list2, function0, (Function0) obj2, $cardHeight, $epNumSize, $composer, Episode.$stable | (14 & ($changed2 >> 3)));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                Object obj;
                Object obj2;
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    Object obj3 = filteredEpisodes.get(iIntValue);
                    int i2 = 14 & i;
                    Episode episode = (Episode) obj3;
                    composer.startReplaceGroup(1695975335);
                    boolean zContains = EpisodesScreenKt.EpisodesScreenContent$lambda$0($state$delegate).getViewedEpisodeIds().contains(Integer.valueOf(episode.getId()));
                    List<AnimeLanguage> listEmptyList = EpisodesScreenKt.EpisodesScreenContent$lambda$0($state$delegate).getEpisodeLanguages().get(Integer.valueOf(episode.getId()));
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<AnimeLanguage> list = listEmptyList;
                    Episode episode2 = episode;
                    boolean z = zContains;
                    List<AnimeLanguage> list2 = list;
                    boolean zChanged = composer.changed($onEpisodeClick) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(episode)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1 episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1 = new EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1($onEpisodeClick, episode);
                        episode2 = episode2;
                        z = z;
                        list2 = list2;
                        composer.updateRememberedValue(episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1);
                        obj = episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    boolean zChangedInstance = composer.changedInstance($viewModel) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(episode)) || (i2 & 48) == 32);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Episode episode3 = episode2;
                        EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1 episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1 = new EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1($viewModel, episode);
                        episode2 = episode3;
                        z = z;
                        list2 = list2;
                        function0 = function0;
                        composer.updateRememberedValue(episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1);
                        obj2 = episodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    EpisodesScreenKt.m1175EpisodeGridCardHrtwx8A(episode2, z, list2, function0, (Function0) obj2, $cardHeight, $epNumSize, composer, Episode.$stable | (14 & (i2 >> 3)));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final GridItemSpan EpisodesScreenContent$lambda$3$0$1$0$0(LazyGridItemSpanScope $this$item) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan($this$item.getMaxLineSpan()));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -761528375, startOffset = 10986, endOffset = 11549)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$1(EpisodesViewModel $viewModel, State $state$delegate, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-761528375, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:243)");
            }
            int currentPage = EpisodesScreenContent$lambda$0($state$delegate).getCurrentPage();
            int totalPages = EpisodesScreenContent$lambda$0($state$delegate).getTotalPages();
            int pageSize = EpisodesScreenContent$lambda$0($state$delegate).getPageSize();
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return EpisodesScreenContent$lambda$3$0$1$0$1$0$0(r0, v1);
                };
                currentPage = currentPage;
                totalPages = totalPages;
                pageSize = pageSize;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                int i = currentPage;
                Object value$iv2 = () -> {
                    return EpisodesScreenContent$lambda$3$0$1$0$1$1$0(r0);
                };
                currentPage = i;
                totalPages = totalPages;
                pageSize = pageSize;
                function1 = function1;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function0 = (Function0) obj2;
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                int i2 = currentPage;
                Object value$iv3 = () -> {
                    return EpisodesScreenContent$lambda$3$0$1$0$1$2$0(r0);
                };
                currentPage = i2;
                totalPages = totalPages;
                pageSize = pageSize;
                function1 = function1;
                function0 = function0;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            PaginationControls(currentPage, totalPages, pageSize, function1, function0, (Function0) obj3, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$1$0$0(EpisodesViewModel $viewModel, int it) {
        $viewModel.updatePageSize(it);
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$1$1$0(EpisodesViewModel $viewModel) {
        $viewModel.previousPage();
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$1$2$0(EpisodesViewModel $viewModel) {
        $viewModel.nextPage();
        return Unit.INSTANCE;
    }

    private static final GridItemSpan EpisodesScreenContent$lambda$3$0$1$0$2(LazyGridItemSpanScope $this$item) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan($this$item.getMaxLineSpan()));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1705992398, startOffset = 11891, endOffset = 12163)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$3(EpisodesViewModel $viewModel, State $state$delegate, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1705992398, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:260)");
            }
            String episodeSearchQuery = EpisodesScreenContent$lambda$0($state$delegate).getEpisodeSearchQuery();
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$4$1$1($viewModel);
                episodeSearchQuery = episodeSearchQuery;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EpisodeNumberSearch(episodeSearchQuery, (KFunction) obj, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final GridItemSpan EpisodesScreenContent$lambda$3$0$1$0$4$0(LazyGridItemSpanScope $this$item) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan($this$item.getMaxLineSpan()));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1566821845, startOffset = 12530, endOffset = 12904)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$4$1(EpisodeResumeAction $action, Function1 $onEpisodeClick, float $cardHeight, long $epNumSize, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1566821845, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:273)");
            }
            String label = $action.getLabel();
            boolean invalid$iv = $composer.changed($onEpisodeClick) | $composer.changedInstance($action);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return EpisodesScreenContent$lambda$3$0$1$0$4$1$0$0(r0, r1);
                };
                label = label;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            m1174LastWatchedCard5NEyAB4(label, (Function0) obj, $cardHeight, $epNumSize, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$4$1$0$0(Function1 $onEpisodeClick, EpisodeResumeAction $action) {
        $onEpisodeClick.invoke($action.getEpisode());
        return Unit.INSTANCE;
    }

    private static final GridItemSpan EpisodesScreenContent$lambda$3$0$1$0$5(LazyGridItemSpanScope $this$item) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan($this$item.getMaxLineSpan()));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -134757615, startOffset = 13233, endOffset = 13918)
    @Composable
    private static final Unit EpisodesScreenContent$lambda$3$0$1$0$6(State $state$delegate, LazyGridItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-134757615, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:287)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_not_found(Res.string.INSTANCE), new Object[]{EpisodesScreenContent$lambda$0($state$delegate).getEpisodeSearchQuery()}, $composer, 0), PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(24.0f), 1, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 48, 0, 261112);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object EpisodesScreenContent$lambda$3$0$1$0$7(Episode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getId());
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 452254540, startOffset = 15811, endOffset = 22647)
    @Composable
    private static void BulkDownloadDialog(EpisodesViewModel.EpisodesUiState state, Function1<? super AnimeLanguage, Unit> function1, Function1<? super Integer, Unit> function2, Function0<Unit> function0, Function1<? super String, Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Composer $composer, int $changed) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function2, "onRangeSelected");
        Intrinsics.checkNotNullParameter(function0, "onCustomRangeSelected");
        Intrinsics.checkNotNullParameter(function3, "onCustomRangeChanged");
        Intrinsics.checkNotNullParameter(function4, "onConfirm");
        Intrinsics.checkNotNullParameter(function5, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(452254540);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 1048576 : 524288;
        }
        if (!$composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(452254540, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog (EpisodesScreen.kt:358)");
            }
            Iterable $this$filterTo$iv$iv = AnimeLanguage.getEntries();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                AnimeLanguage language = (AnimeLanguage) element$iv$iv;
                Iterable $this$any$iv = state.getEpisodeLanguages().values();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((List) it.next()).contains(language)) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                if (z2) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List languages = (List) destination$iv$iv;
            if (state.isCustomDownloadRange()) {
                z = (!state.getCustomDownloadEpisodes().isEmpty()) && state.getCustomDownloadRangeError() == null;
            } else {
                z = !state.getDownloadRanges().isEmpty();
            }
            boolean canConfirm = z;
            Dialog_skikoKt.Dialog(function5, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1261549597, true, (v9, v10) -> {
                return BulkDownloadDialog$lambda$1(r4, r5, r6, r7, r8, r9, r10, r11, r12, v9, v10);
            }, $composer2, 54), $composer2, 432 | (14 & ($dirty >> 18)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return BulkDownloadDialog$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1261549597, startOffset = 16576, endOffset = 22645)
    @Composable
    private static final Unit BulkDownloadDialog$lambda$1(EpisodesViewModel.EpisodesUiState $state, Function0 $onCustomRangeSelected, Function1 $onCustomRangeChanged, List $languages, Function1 $onLanguageSelected, Function1 $onRangeSelected, Function0 $onDismiss, Function0 $onConfirm, boolean $canConfirm, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1261549597, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog.<anonymous> (EpisodesScreen.kt:373)");
            }
            SurfaceKt.Surface-T9BRK9s(WindowInsetsPadding_skikoKt.imePadding(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxWidth(Modifier.Companion, 0.92f), 0.0f, Dp.constructor-impl(640.0f), 1, (Object) null)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), 0L, Dp.constructor-impl(6.0f), 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1223678338, true, (v9, v10) -> {
                return BulkDownloadDialog$lambda$1$0(r9, r10, r11, r12, r13, r14, r15, r16, r17, v9, v10);
            }, $composer, 54), $composer, 12607488, 104);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1223678338, startOffset = 16881, endOffset = 22639)
    @Composable
    private static final Unit BulkDownloadDialog$lambda$1$0(EpisodesViewModel.EpisodesUiState $state, Function0 $onCustomRangeSelected, Function1 $onCustomRangeChanged, List $languages, Function1 $onLanguageSelected, Function1 $onRangeSelected, Function0 $onDismiss, Function0 $onConfirm, boolean $canConfirm, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        long jM548getPrimaryColor0d7_KjU;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1223678338, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog.<anonymous>.<anonymous> (EpisodesScreen.kt:382)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(720.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_download_anime(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineSmall(), $composer, 1572864, 0, 131006);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_bulk_description(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 0, 131070);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_language(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262078);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 6);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            $composer.startReplaceGroup(65305748);
            Iterator it = $languages.iterator();
            while (it.hasNext()) {
                AnimeLanguage language = (AnimeLanguage) it.next();
                boolean invalid$iv = $composer.changed($onLanguageSelected) | $composer.changed(language.ordinal());
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return BulkDownloadDialog$lambda$1$0$0$0$0$0$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj3 = value$iv;
                } else {
                    obj3 = it$iv;
                }
                Function0 function0 = (Function0) obj3;
                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                if ($state.getSelectedDownloadLanguage() != language) {
                    $composer.startReplaceGroup(960153091);
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceVariant-0d7_KjU();
                    $composer.endReplaceGroup();
                    jM548getPrimaryColor0d7_KjU = j;
                } else {
                    $composer.startReplaceGroup(960054294);
                    $composer.endReplaceGroup();
                    jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
                }
                ButtonKt.Button(function0, (Modifier) null, false, (Shape) null, buttonDefaults.buttonColors-ro_MJ88(jM548getPrimaryColor0d7_KjU, 0L, 0L, 0L, $composer, 24576, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2109862847, true, (v1, v2, v3) -> {
                    return BulkDownloadDialog$lambda$1$0$0$0$0$1(r11, v1, v2, v3);
                }, $composer, 54), $composer, 805306368, 494);
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_range(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262078);
            if (!$state.getDownloadRanges().isEmpty()) {
                $composer.startReplaceGroup(2023660631);
                Iterable $this$forEachIndexed$iv = $state.getDownloadRanges();
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    DownloadEpisodeRange range = (DownloadEpisodeRange) item$iv;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    boolean z = false;
                    String str = null;
                    Role role = null;
                    MutableInteractionSource mutableInteractionSource = null;
                    boolean invalid$iv2 = $composer.changed($onRangeSelected) | $composer.changed(index);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return BulkDownloadDialog$lambda$1$0$0$1$0$0(r0, r1);
                        };
                        modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                        z = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        obj = it$iv2;
                    }
                    Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, z, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer, 48);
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
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    boolean z2 = !$state.isCustomDownloadRange() && $state.getSelectedDownloadRange() == index;
                    boolean invalid$iv3 = $composer.changed($onRangeSelected) | $composer.changed(index);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        boolean z3 = z2;
                        Object value$iv3 = () -> {
                            return BulkDownloadDialog$lambda$1$0$0$1$1$0$0(r0, r1);
                        };
                        z2 = z3;
                        $composer.updateRememberedValue(value$iv3);
                        obj2 = value$iv3;
                    } else {
                        obj2 = it$iv3;
                    }
                    RadioButtonKt.RadioButton(z2, (Function0) obj2, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, $composer, 0, 60);
                    TextKt.Text-Nvy7gAk(range.getLabel(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                    $composer.endNode();
                }
            } else {
                $composer.startReplaceGroup(2023534616);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_none_in_language(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, $onCustomRangeSelected, 15, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer, 48);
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
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            RadioButtonKt.RadioButton($state.isCustomDownloadRange(), $onCustomRangeSelected, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, $composer, 0, 60);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_custom_selection(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            $composer.endNode();
            if ($state.isCustomDownloadRange()) {
                $composer.startReplaceGroup(2025151669);
                String customDownloadRangeText = $state.getCustomDownloadRangeText();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean z4 = $state.getCustomDownloadRangeError() != null;
                ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function2 = ComposableSingletons$EpisodesScreenKt.lambda$911351900;
                ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt2 = ComposableSingletons$EpisodesScreenKt.INSTANCE;
                OutlinedTextFieldKt.OutlinedTextField(customDownloadRangeText, $onCustomRangeChanged, modifierFillMaxWidth$default2, false, false, (TextStyle) null, function2, ComposableSingletons$EpisodesScreenKt.lambda$682561949, (Function2) null, (Function2) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1742559343, true, (v1, v2) -> {
                    return BulkDownloadDialog$lambda$1$0$0$3(r14, v1, v2);
                }, $composer, 54), z4, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 14156160, 12583296, 0, 8245048);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2026373658);
                $composer.endReplaceGroup();
            }
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv4, $composer, 54);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv5);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            boolean z5 = !$state.isQueueingDownloads();
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt3 = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, (Modifier) null, z5, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$EpisodesScreenKt.lambda$1197884239, $composer, 805306368, 506);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            ButtonKt.TextButton($onConfirm, (Modifier) null, $canConfirm && !$state.isQueueingDownloads(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1887140936, true, (v1, v2, v3) -> {
                return BulkDownloadDialog$lambda$1$0$0$4$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306368, 506);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit BulkDownloadDialog$lambda$1$0$0$0$0$0$0(Function1 $onLanguageSelected, AnimeLanguage $language) {
        $onLanguageSelected.invoke($language);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2109862847, startOffset = 18374, endOffset = 18481)
    @Composable
    private static final Unit BulkDownloadDialog$lambda$1$0$0$0$0$1(AnimeLanguage $language, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2109862847, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:412)");
            }
            TextKt.Text-Nvy7gAk($language.getFlagEmoji() + " " + $language.getShortName(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit BulkDownloadDialog$lambda$1$0$0$1$0$0(Function1 $onRangeSelected, int $index) {
        $onRangeSelected.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    private static final Unit BulkDownloadDialog$lambda$1$0$0$1$1$0$0(Function1 $onRangeSelected, int $index) {
        $onRangeSelected.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1742559343, startOffset = 20811, endOffset = 21492)
    @Composable
    private static final Unit BulkDownloadDialog$lambda$1$0$0$3(EpisodesViewModel.EpisodesUiState $state, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1742559343, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:462)");
            }
            String customDownloadRangeError = $state.getCustomDownloadRangeError();
            if (customDownloadRangeError == null) {
                if (!$state.getCustomDownloadEpisodes().isEmpty()) {
                    $composer.startReplaceGroup(-684119797);
                    String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_selected_count(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getCustomDownloadEpisodes().size())}, $composer, 0);
                    $composer.endReplaceGroup();
                    customDownloadRangeError = strStringResource;
                } else {
                    $composer.startReplaceGroup(-683825359);
                    String strStringResource2 = StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_combine_ranges(Res.string.INSTANCE), $composer, 0);
                    $composer.endReplaceGroup();
                    customDownloadRangeError = strStringResource2;
                }
            }
            TextKt.Text-Nvy7gAk(customDownloadRangeError, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1887140936, startOffset = 22170, endOffset = 22597)
    @Composable
    private static final Unit BulkDownloadDialog$lambda$1$0$0$4$0(EpisodesViewModel.EpisodesUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        StringResource episodes_add_to_queue;
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1887140936, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.BulkDownloadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:490)");
            }
            if ($state.isQueueingDownloads()) {
                episodes_add_to_queue = String0_commonMainKt.getEpisodes_adding(Res.string.INSTANCE);
            } else {
                episodes_add_to_queue = String0_commonMainKt.getEpisodes_add_to_queue(Res.string.INSTANCE);
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(episodes_add_to_queue, $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 85477528, startOffset = 22661, endOffset = 23062)
    @Composable
    private static void DownloadMessageDialog(String message, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(85477528);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(85477528, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadMessageDialog (EpisodesScreen.kt:507)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1240696496, true, (v1, v2) -> {
                return DownloadMessageDialog$lambda$0(r3, v1, v2);
            }, $composer2, 54);
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            AlertDialog_skikoKt.AlertDialog-Oix01E0(function0, function2RememberComposableLambda, (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$EpisodesScreenKt.f35lambda$404919092, ComposableLambdaKt.rememberComposableLambda(1951508907, true, (v1, v2) -> {
                return DownloadMessageDialog$lambda$1(r8, v1, v2);
            }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769520 | (14 & ($dirty >> 3)), 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DownloadMessageDialog$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1951508907, startOffset = 22869, endOffset = 22886)
    @Composable
    private static final Unit DownloadMessageDialog$lambda$1(String $message, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1951508907, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadMessageDialog.<anonymous> (EpisodesScreen.kt:511)");
            }
            TextKt.Text-Nvy7gAk($message, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1240696496, startOffset = 22912, endOffset = 23053)
    @Composable
    private static final Unit DownloadMessageDialog$lambda$0(Function0 $onDismiss, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1240696496, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadMessageDialog.<anonymous> (EpisodesScreen.kt:513)");
            }
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$EpisodesScreenKt.lambda$1780105011, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1955739556, startOffset = 23293, endOffset = 24357)
    @Composable
    private static final void EpisodeNumberSearch(String query, Function1<? super String, Unit> function1, Composer $composer, int $changed) {
        Function2 function2;
        Composer $composer2 = $composer.startRestartGroup(-1955739556);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(query) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1955739556, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNumberSearch (EpisodesScreen.kt:530)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function3 = ComposableSingletons$EpisodesScreenKt.lambda$234960374;
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt2 = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function4 = ComposableSingletons$EpisodesScreenKt.f36lambda$1707218091;
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt3 = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function5 = ComposableSingletons$EpisodesScreenKt.lambda$645570740;
            if (query.length() > 0) {
                $composer2.startReplaceGroup(2089807015);
                Function2 function6 = (Function2) ComposableLambdaKt.rememberComposableLambda(-720034664, true, (v1, v2) -> {
                    return EpisodeNumberSearch$lambda$0(r11, v1, v2);
                }, $composer2, 54);
                $composer2.endReplaceGroup();
                function2 = function6;
            } else {
                $composer2.startReplaceGroup(2090119649);
                $composer2.endReplaceGroup();
                function2 = null;
            }
            OutlinedTextFieldKt.OutlinedTextField(query, function1, modifierFillMaxWidth$default, false, false, (TextStyle) null, function3, function4, function5, function2, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), (TextFieldColors) null, $composer2, 114819456 | (14 & $dirty) | (112 & $dirty), 12779520, 0, 6126648);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return EpisodeNumberSearch$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit EpisodeNumberSearch$lambda$0$0$0(Function1 $onQueryChange) {
        $onQueryChange.invoke("");
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -720034664, startOffset = 23884, endOffset = 24179)
    @Composable
    private static final Unit EpisodeNumberSearch$lambda$0(Function1 $onQueryChange, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720034664, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeNumberSearch.<anonymous> (EpisodesScreen.kt:545)");
            }
            boolean invalid$iv = $composer.changed($onQueryChange);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return EpisodeNumberSearch$lambda$0$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$EpisodesScreenKt composableSingletons$EpisodesScreenKt = ComposableSingletons$EpisodesScreenKt.INSTANCE;
            IconButtonKt.IconButton((Function0) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EpisodesScreenKt.f37lambda$1355078982, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -299971308, startOffset = 24554, endOffset = 25671)
    @Composable
    /* JADX INFO: renamed from: LastWatchedCard-5NEyAB4, reason: not valid java name */
    private static final void m1174LastWatchedCard5NEyAB4(String label, Function0<Unit> function0, float cardHeight, long epNumSize, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-299971308);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(cardHeight) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(epNumSize) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-299971308, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LastWatchedCard (EpisodesScreen.kt:569)");
            }
            Modifier modifier$iv = ClickableKt.clickable-oSLSa3U$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), cardHeight), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), Color.copy-wmQWz5c$default(WatchedGreen, 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(WatchedGreen, 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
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
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("▶", (Modifier) null, WatchedGreen, (TextAutoSize) null, epNumSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390 | (57344 & ($dirty << 3)), 0, 262122);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, WatchedGreen, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, epNumSize, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 384 | (14 & $dirty), 0, 131066);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return LastWatchedCard_5NEyAB4$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1878761807, startOffset = 25969, endOffset = 27968)
    @Composable
    /* JADX INFO: renamed from: EpisodeGridCard-Hrtwx8A, reason: not valid java name */
    public static final void m1175EpisodeGridCardHrtwx8A(Episode episode, boolean isViewed, List<? extends AnimeLanguage> list, Function0<Unit> function0, Function0<Unit> function1, float cardHeight, long epNumSize, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long j;
        Composer $composer2 = $composer.startRestartGroup(1878761807);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(episode) : $composer2.changedInstance(episode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isViewed) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(cardHeight) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(epNumSize) ? 1048576 : 524288;
        }
        if ($composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1878761807, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeGridCard (EpisodesScreen.kt:620)");
            }
            if (isViewed) {
                $composer2.startReplaceGroup(-1820572572);
                $composer2.endReplaceGroup();
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                $composer2.startReplaceGroup(-1820519934);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j2;
            }
            long bgColor = j;
            float contentAlpha = isViewed ? 0.5f : 1.0f;
            Modifier modifier$iv = AlphaKt.alpha(ClickableKt.combinedClickable-hoGz1lA$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), cardHeight), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), bgColor, (Shape) null, 2, (Object) null).then(isViewed ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))) : Modifier.Companion), false, (String) null, (Role) null, (String) null, function1, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), contentAlpha);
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
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            TextKt.Text-Nvy7gAk("Ep. " + episode.getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, epNumSize, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 0, 0, 131066);
            if (!list.isEmpty()) {
                $composer2.startReplaceGroup(33275852);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv3 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                $composer2.startReplaceGroup(-2143171343);
                Iterator it = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesScreenKt$EpisodeGridCard_Hrtwx8A$lambda$0$0$0$$inlined$sortedBy$1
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
                $composer2.startReplaceGroup(33716951);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return EpisodeGridCard_Hrtwx8A$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1016220244, startOffset = 28108, endOffset = 31504)
    @Composable
    private static final void PaginationControls(int currentPage, int totalPages, int pageSize, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Composer $composer2 = $composer.startRestartGroup(1016220244);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(currentPage) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(totalPages) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(pageSize) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : 65536;
        }
        if ($composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1016220244, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls (EpisodesScreen.kt:688)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = CollectionsKt.listOf(new Integer[]{25, 50, 100, 200, 500, 1000});
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            List pageSizeOptions = (List) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            State state = (MutableState) obj2;
            boolean canGoNext = currentPage < totalPages - 1;
            boolean canGoPrevious = currentPage > 0;
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv = spaceBetween;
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
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_show(Res.string.INSTANCE), $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 262138);
            Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 24624, 12);
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = () -> {
                    return PaginationControls$lambda$4$0$0$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            ButtonKt.Button((Function0) obj3, (Modifier) null, false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, paddingValues, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(112829586, true, (v1, v2, v3) -> {
                return PaginationControls$lambda$4$0$0$1(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 817889286, 366);
            boolean zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = () -> {
                    return PaginationControls$lambda$4$0$0$2$0(r0);
                };
                zBooleanValue = zBooleanValue;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(113137223, true, (v3, v4, v5) -> {
                return PaginationControls$lambda$4$0$0$3(r13, r14, r15, v3, v4, v5);
            }, $composer2, 54), $composer2, 48, 48, 2044);
            $composer2.endNode();
            $composer2.endNode();
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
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
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_page(Res.string.INSTANCE), new Object[]{Integer.valueOf(currentPage + 1), Integer.valueOf(totalPages)}, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 262138);
            IconButtonKt.IconButton(function0, (Modifier) null, canGoPrevious, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(757813745, true, (v1, v2) -> {
                return PaginationControls$lambda$4$1$0(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 12)), 58);
            IconButtonKt.IconButton(function2, (Modifier) null, canGoNext, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(368481576, true, (v1, v2) -> {
                return PaginationControls$lambda$4$1$1(r8, v1, v2);
            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 15)), 58);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PaginationControls$lambda$5(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final void PaginationControls$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit PaginationControls$lambda$4$0$0$0$0(MutableState $expanded$delegate) {
        PaginationControls$lambda$3($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 112829586, startOffset = 29518, endOffset = 29810)
    @Composable
    private static final Unit PaginationControls$lambda$4$0$0$1(int $pageSize, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(112829586, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:719)");
            }
            TextKt.Text-Nvy7gAk(String.valueOf($pageSize), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            IconKt.Icon-ww6aTOc(ArrowDropDownKt.getArrowDropDown(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getEpisodes_options(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PaginationControls$lambda$4$0$0$2$0(MutableState $expanded$delegate) {
        PaginationControls$lambda$3($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 113137223, startOffset = 29962, endOffset = 30354)
    @Composable
    private static final Unit PaginationControls$lambda$4$0$0$3(List $pageSizeOptions, Function1 $onPageSizeChange, MutableState $expanded$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(113137223, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:731)");
            }
            Iterator it = $pageSizeOptions.iterator();
            while (it.hasNext()) {
                int size = ((Number) it.next()).intValue();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-762748321, true, (v1, v2) -> {
                    return PaginationControls$lambda$4$0$0$3$0$0(r2, v1, v2);
                }, $composer, 54);
                boolean invalid$iv = $composer.changed($onPageSizeChange) | $composer.changed(size);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PaginationControls$lambda$4$0$0$3$0$1$0(r0, r1, r2);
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
    @FunctionKeyMeta(key = -762748321, startOffset = 30095, endOffset = 30112)
    @Composable
    private static final Unit PaginationControls$lambda$4$0$0$3$0$0(int $size, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-762748321, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:733)");
            }
            TextKt.Text-Nvy7gAk(String.valueOf($size), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PaginationControls$lambda$4$0$0$3$0$1$0(Function1 $onPageSizeChange, int $size, MutableState $expanded$delegate) {
        $onPageSizeChange.invoke(Integer.valueOf($size));
        PaginationControls$lambda$3($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 757813745, startOffset = 30696, endOffset = 31061)
    @Composable
    private static final Unit PaginationControls$lambda$4$1$0(boolean $canGoPrevious, Composer $composer, int $changed) {
        long j;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(757813745, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:750)");
            }
            ImageVector keyboardArrowLeft = KeyboardArrowLeftKt.getKeyboardArrowLeft(Icons.AutoMirrored.Filled.INSTANCE);
            String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_previous(Res.string.INSTANCE), $composer, 0);
            if ($canGoPrevious) {
                $composer.startReplaceGroup(-1885423498);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(-1885421340);
                long j3 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer.endReplaceGroup();
                j = j3;
            }
            IconKt.Icon-ww6aTOc(keyboardArrowLeft, strStringResource, (Modifier) null, j, $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 368481576, startOffset = 31128, endOffset = 31486)
    @Composable
    private static final Unit PaginationControls$lambda$4$1$1(boolean $canGoNext, Composer $composer, int $changed) {
        long j;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(368481576, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PaginationControls.<anonymous>.<anonymous>.<anonymous> (EpisodesScreen.kt:758)");
            }
            ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
            String strStringResource = StringResourcesKt.stringResource(String0_commonMainKt.getAction_next(Res.string.INSTANCE), $composer, 0);
            if ($canGoNext) {
                $composer.startReplaceGroup(1923483917);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            } else {
                $composer.startReplaceGroup(1923486075);
                long j3 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer.endReplaceGroup();
                j = j3;
            }
            IconKt.Icon-ww6aTOc(keyboardArrowRight, strStringResource, (Modifier) null, j, $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
