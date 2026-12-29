package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: LanguageSelectionScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001b\u0002\b\t¢\u0006\u0002\u0010\b\u001a\u0089\u0001\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\tb\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u0015\u001aK\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0001b\u0002\b\tb\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u001e\u001a\u0091\u0001\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\tb\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010 \u001aU\u0010!\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\u001dH\u0001b\u0002\b\tb\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010#¨\u0006$²\u0006\n\u0010%\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2 = {"DownloadMessageHandler", "", "message", "", "onDismiss", "Lkotlin/Function0;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "DesktopLanguageSelection", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "onLanguageSelected", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onDownload", "onBack", "onNavigateToAnime", "onNavigateToDownloads", "onSpendPoint", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DesktopLanguageCard", "language", "onClick", "isPremium", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "MobileLanguageSelection", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/SnackbarHostState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MobileLanguageCard", "isPreferred", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "showBlockDialog", "pendingLanguage", "networkState", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "showMobileDataDialog", "pendingDownloadLanguage"})
@SourceDebugExtension({"SMAP\nLanguageSelectionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Inject.kt\norg/koin/compose/InjectKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,911:1\n1047#2,6:912\n1047#2,6:918\n1047#2,6:924\n1047#2,6:930\n1047#2,6:936\n1047#2,6:942\n1047#2,6:948\n1047#2,6:1090\n1047#2,6:1096\n1047#2,6:1192\n1128#2,3:1203\n1131#2,3:1207\n1047#2,6:1210\n1047#2,6:1216\n1047#2,6:1222\n1047#2,6:1228\n1047#2,6:1251\n1047#2,6:1257\n1047#2,6:1386\n1047#2,6:1392\n1047#2,6:1582\n1047#2,6:1588\n70#3:954\n67#3,9:955\n77#3:1188\n70#3:1511\n67#3,9:1512\n77#3:1606\n81#4,6:964\n88#4,6:979\n81#4,6:993\n88#4,6:1008\n81#4,6:1025\n88#4,6:1040\n96#4:1049\n81#4,6:1067\n88#4,6:1082\n96#4:1105\n81#4,6:1119\n88#4,6:1134\n96#4:1145\n96#4:1149\n81#4,6:1159\n88#4,6:1174\n96#4:1183\n96#4:1187\n81#4,6:1274\n88#4,6:1289\n96#4:1300\n81#4,6:1315\n88#4,6:1330\n81#4,6:1353\n88#4,6:1368\n96#4:1379\n96#4:1383\n81#4,6:1409\n88#4,6:1424\n96#4:1433\n81#4,6:1447\n88#4,6:1462\n96#4:1471\n81#4,6:1480\n88#4,6:1495\n96#4:1509\n81#4,6:1521\n88#4,6:1536\n81#4,6:1555\n88#4,6:1570\n96#4:1601\n96#4:1605\n81#4,6:1619\n88#4,6:1634\n81#4,6:1653\n88#4,6:1668\n96#4:1677\n96#4:1684\n402#5,9:970\n411#5:985\n402#5,9:999\n411#5:1014\n402#5,9:1031\n411#5,3:1046\n402#5,9:1073\n411#5:1088\n412#5,2:1103\n402#5,9:1125\n411#5:1140\n412#5,2:1143\n412#5,2:1147\n402#5,9:1165\n411#5,3:1180\n412#5,2:1185\n402#5,9:1280\n411#5:1295\n412#5,2:1298\n402#5,9:1321\n411#5:1336\n402#5,9:1359\n411#5:1374\n412#5,2:1377\n412#5,2:1381\n402#5,9:1415\n411#5,3:1430\n402#5,9:1453\n411#5,3:1468\n402#5,9:1486\n411#5:1501\n412#5,2:1507\n402#5,9:1527\n411#5:1542\n402#5,9:1561\n411#5:1576\n412#5,2:1599\n412#5,2:1603\n402#5,9:1625\n411#5:1640\n402#5,9:1659\n411#5,3:1674\n412#5,2:1682\n142#6:986\n142#6:1051\n142#6:1052\n142#6:1053\n142#6:1054\n142#6:1055\n142#6:1107\n142#6:1141\n142#6:1142\n142#6:1151\n142#6:1152\n142#6:1189\n142#6:1190\n142#6:1191\n148#6:1234\n142#6:1235\n142#6:1249\n142#6:1250\n142#6:1296\n142#6:1297\n142#6:1302\n142#6:1303\n142#6:1304\n142#6:1337\n142#6:1338\n142#6:1339\n142#6:1340\n142#6:1341\n142#6:1375\n142#6:1376\n142#6:1398\n142#6:1435\n142#6:1473\n142#6:1502\n142#6:1503\n142#6:1504\n142#6:1505\n142#6:1506\n142#6:1543\n142#6:1544\n142#6:1577\n142#6:1578\n142#6:1579\n142#6:1580\n142#6:1594\n142#6:1596\n142#6:1597\n142#6:1598\n142#6:1607\n142#6:1608\n142#6:1641\n142#6:1642\n142#6:1679\n142#6:1680\n142#6:1681\n87#7,6:987\n94#7:1150\n87#7,6:1153\n94#7:1184\n87#7:1263\n83#7,10:1264\n94#7:1301\n87#7:1305\n84#7,9:1306\n94#7:1384\n87#7:1399\n84#7,9:1400\n94#7:1434\n87#7:1436\n83#7,10:1437\n94#7:1472\n87#7:1545\n84#7,9:1546\n94#7:1602\n87#7:1643\n84#7,9:1644\n94#7:1678\n99#8:1015\n96#8,9:1016\n106#8:1050\n99#8:1056\n95#8,10:1057\n106#8:1106\n99#8:1108\n95#8,10:1109\n106#8:1146\n99#8:1342\n95#8,10:1343\n106#8:1380\n99#8,6:1474\n106#8:1510\n99#8:1609\n96#8,9:1610\n106#8:1685\n2199#9:1089\n2200#9:1102\n2199#9:1581\n2200#9:1595\n90#10:1198\n88#10,4:1199\n92#10:1206\n85#11:1236\n117#11,2:1237\n85#11:1239\n117#11,2:1240\n85#11:1242\n85#11:1243\n117#11,2:1244\n85#11:1246\n117#11,2:1247\n1#12:1385\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreenKt\n*L\n107#1:912,6\n127#1:918,6\n130#1:924,6\n131#1:930,6\n134#1:936,6\n146#1:942,6\n209#1:948,6\n329#1:1090,6\n330#1:1096,6\n509#1:1192,6\n511#1:1203,3\n511#1:1207,3\n513#1:1210,6\n514#1:1216,6\n518#1:1222,6\n530#1:1228,6\n176#1:1251,6\n197#1:1257,6\n554#1:1386,6\n568#1:1392,6\n736#1:1582,6\n737#1:1588,6\n219#1:954\n219#1:955,9\n219#1:1188\n678#1:1511\n678#1:1512,9\n678#1:1606\n219#1:964,6\n219#1:979,6\n250#1:993,6\n250#1:1008,6\n261#1:1025,6\n261#1:1040,6\n261#1:1049\n322#1:1067,6\n322#1:1082,6\n322#1:1105\n340#1:1119,6\n340#1:1134,6\n340#1:1145\n250#1:1149\n360#1:1159,6\n360#1:1174,6\n360#1:1183\n219#1:1187\n150#1:1274,6\n150#1:1289,6\n150#1:1300\n421#1:1315,6\n421#1:1330,6\n453#1:1353,6\n453#1:1368,6\n453#1:1379\n421#1:1383\n644#1:1409,6\n644#1:1424,6\n644#1:1433\n597#1:1447,6\n597#1:1462,6\n597#1:1471\n759#1:1480,6\n759#1:1495,6\n759#1:1509\n678#1:1521,6\n678#1:1536,6\n691#1:1555,6\n691#1:1570,6\n691#1:1601\n678#1:1605\n864#1:1619,6\n864#1:1634,6\n872#1:1653,6\n872#1:1668,6\n872#1:1677\n864#1:1684\n219#1:970,9\n219#1:985\n250#1:999,9\n250#1:1014\n261#1:1031,9\n261#1:1046,3\n322#1:1073,9\n322#1:1088\n322#1:1103,2\n340#1:1125,9\n340#1:1140\n340#1:1143,2\n250#1:1147,2\n360#1:1165,9\n360#1:1180,3\n219#1:1185,2\n150#1:1280,9\n150#1:1295\n150#1:1298,2\n421#1:1321,9\n421#1:1336\n453#1:1359,9\n453#1:1374\n453#1:1377,2\n421#1:1381,2\n644#1:1415,9\n644#1:1430,3\n597#1:1453,9\n597#1:1468,3\n759#1:1486,9\n759#1:1501\n759#1:1507,2\n678#1:1527,9\n678#1:1542\n691#1:1561,9\n691#1:1576\n691#1:1599,2\n678#1:1603,2\n864#1:1625,9\n864#1:1640\n872#1:1659,9\n872#1:1674,3\n864#1:1682,2\n253#1:986\n281#1:1051\n294#1:1052\n303#1:1053\n312#1:1054\n323#1:1055\n337#1:1107\n347#1:1141\n349#1:1142\n363#1:1151\n364#1:1152\n413#1:1189\n418#1:1190\n419#1:1191\n862#1:1234\n862#1:1235\n184#1:1249\n185#1:1250\n156#1:1296\n164#1:1297\n469#1:1302\n486#1:1303\n424#1:1304\n435#1:1337\n438#1:1338\n445#1:1339\n452#1:1340\n454#1:1341\n460#1:1375\n477#1:1376\n647#1:1398\n598#1:1435\n766#1:1473\n772#1:1502\n773#1:1503\n781#1:1504\n784#1:1505\n791#1:1506\n686#1:1543\n694#1:1544\n702#1:1577\n705#1:1578\n720#1:1579\n723#1:1580\n740#1:1594\n751#1:1596\n757#1:1597\n804#1:1598\n897#1:1607\n867#1:1608\n870#1:1641\n871#1:1642\n891#1:1679\n900#1:1680\n906#1:1681\n250#1:987,6\n250#1:1150\n360#1:1153,6\n360#1:1184\n150#1:1263\n150#1:1264,10\n150#1:1301\n421#1:1305\n421#1:1306,9\n421#1:1384\n644#1:1399\n644#1:1400,9\n644#1:1434\n597#1:1436\n597#1:1437,10\n597#1:1472\n691#1:1545\n691#1:1546,9\n691#1:1602\n872#1:1643\n872#1:1644,9\n872#1:1678\n261#1:1015\n261#1:1016,9\n261#1:1050\n322#1:1056\n322#1:1057,10\n322#1:1106\n340#1:1108\n340#1:1109,10\n340#1:1146\n453#1:1342\n453#1:1343,10\n453#1:1380\n759#1:1474,6\n759#1:1510\n864#1:1609\n864#1:1610,9\n864#1:1685\n326#1:1089\n326#1:1102\n732#1:1581\n732#1:1595\n511#1:1198\n511#1:1199,4\n511#1:1206\n130#1:1236\n130#1:1237,2\n131#1:1239\n131#1:1240,2\n512#1:1242\n513#1:1243\n513#1:1244,2\n514#1:1246\n514#1:1247,2\n*E\n"})
public final class LanguageSelectionScreenKt {

    /* JADX INFO: compiled from: LanguageSelectionScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimeLanguage.values().length];
            try {
                iArr[AnimeLanguage.SUBTITULADO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimeLanguage.LATINO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimeLanguage.CASTELLANO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit DownloadMessageHandler$lambda$1(String $message, Function0 $onDismiss, SnackbarHostState $snackbarHostState, int $$changed, Composer $composer, int $force) {
        DownloadMessageHandler($message, $onDismiss, $snackbarHostState, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageCard$lambda$1(AnimeLanguage $language, Function0 $onClick, Function0 $onDownload, boolean $isPremium, int $$changed, Composer $composer, int $force) {
        DesktopLanguageCard($language, $onClick, $onDownload, $isPremium, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageCard$lambda$1(AnimeLanguage $language, Function0 $onClick, Function0 $onDownload, boolean $isPremium, boolean $isPreferred, int $$changed, int $$default, Composer $composer, int $force) {
        MobileLanguageCard($language, $onClick, $onDownload, $isPremium, $isPreferred, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -220994390, startOffset = 4632, endOffset = 4909)
    @Composable
    public static final void DownloadMessageHandler(String message, Function0<Unit> function0, SnackbarHostState snackbarHostState, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Composer $composer2 = $composer.startRestartGroup(-220994390);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(snackbarHostState) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-220994390, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadMessageHandler (LanguageSelectionScreen.kt:105)");
            }
            String str = message;
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 896) == 256) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new LanguageSelectionScreenKt$DownloadMessageHandler$1$1(message, snackbarHostState, function0, null);
                str = str;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(str, (Function2) obj, $composer2, 14 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DownloadMessageHandler$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0357  */
    /* JADX WARN: Code duplicated, block: B:115:0x0395  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0474  */
    /* JADX WARN: Code duplicated, block: B:132:0x0488  */
    /* JADX WARN: Code duplicated, block: B:133:0x0494  */
    /* JADX WARN: Code duplicated, block: B:136:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x0506  */
    /* JADX WARN: Code duplicated, block: B:140:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x067a  */
    /* JADX WARN: Code duplicated, block: B:146:0x068e  */
    /* JADX WARN: Code duplicated, block: B:147:0x069a  */
    /* JADX WARN: Code duplicated, block: B:150:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x072c  */
    /* JADX WARN: Code duplicated, block: B:153:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:157:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x0869  */
    /* JADX WARN: Code duplicated, block: B:163:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:166:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:170:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:174:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:182:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:183:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:188:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:194:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:197:0x0cbc  */
    /* JADX WARN: Code duplicated, block: B:198:0x0cc8  */
    /* JADX WARN: Code duplicated, block: B:202:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:205:0x0e69  */
    /* JADX WARN: Code duplicated, block: B:206:0x0e75  */
    /* JADX WARN: Code duplicated, block: B:209:0x0eda  */
    /* JADX WARN: Code duplicated, block: B:210:0x0f28  */
    /* JADX WARN: Code duplicated, block: B:214:0x0f8a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0f9f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0fb9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    /* JADX WARN: Code duplicated, block: B:68:0x018a  */
    /* JADX WARN: Code duplicated, block: B:72:0x019a  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x020a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0234  */
    /* JADX WARN: Code duplicated, block: B:91:0x0243  */
    /* JADX WARN: Code duplicated, block: B:92:0x0247  */
    /* JADX WARN: Code duplicated, block: B:97:0x0264  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -821014733, startOffset = 5126, endOffset = 16269)
    @Composable
    private static void DesktopLanguageSelection(LanguageSelectionViewModel.LanguageUiState state, Function1<? super AnimeLanguage, Unit> function1, Function1<? super AnimeLanguage, Unit> function2, Function0<Unit> function0, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state2;
        Object it$iv2;
        Object obj2;
        MutableState pendingLanguage$delegate;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj3;
        Function1 handleLanguageClick;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object obj4;
        Function0 factory$iv$iv$iv;
        String animeBanner;
        String bgImage;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String animeName;
        Function0 factory$iv$iv$iv4;
        boolean invalid$iv3;
        Object obj5;
        Function0 function6;
        boolean z6;
        boolean invalid$iv4;
        Object obj6;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Object obj7;
        Object it$iv3;
        Object obj8;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function2, "onDownload");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter(function4, "onNavigateToDownloads");
        Composer $composer2 = $composer.startRestartGroup(-821014733);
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
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function5) ? 1048576 : 524288;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv = LanguageSelectionScreenKt::DesktopLanguageSelection$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv);
                        obj8 = value$iv;
                    } else {
                        obj8 = it$iv3;
                    }
                    function5 = (Function0) obj8;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-821014733, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection (LanguageSelectionScreen.kt:127)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    obj = it$iv;
                }
                state2 = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv3);
                    obj2 = value$iv3;
                } else {
                    obj2 = it$iv2;
                }
                pendingLanguage$delegate = (MutableState) obj2;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v4) -> {
                        return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    obj3 = value$iv4;
                } else {
                    obj3 = it$iv4;
                }
                handleLanguageClick = (Function1) obj3;
                if (((Boolean) state2.getValue()).booleanValue() || !state.getCanSpendPoints()) {
                    $composer2.startReplaceGroup(992378383);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(989818093);
                    long jColor = ColorKt.Color(4279900698L);
                    Object objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv5 = () -> {
                            return DesktopLanguageSelection$lambda$8$0(r0, r1);
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        obj7 = value$iv5;
                    } else {
                        obj7 = objRememberedValue;
                    }
                    Function0<Unit> function7 = function5;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1260654784, true, (v3, v4) -> {
                        return DesktopLanguageSelection$lambda$9(r3, r4, r5, v3, v4);
                    }, $composer2, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-502170942, true, (v2, v3) -> {
                        return DesktopLanguageSelection$lambda$10(r5, r6, v2, v3);
                    }, $composer2, 54);
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj7, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, (Function2) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$2029970628, ComposableLambdaKt.rememberComposableLambda(-998925883, true, (v1, v2) -> {
                        return DesktopLanguageSelection$lambda$11(r8, v1, v2);
                    }, $composer2, 54), (Shape) null, jColor, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 102435894, 0, 16020);
                    $composer2.endReplaceGroup();
                }
                boolValueOf = Boolean.valueOf(state.getCanPlayWithoutPoints());
                boolValueOf2 = Boolean.valueOf(state.getCanSpendPoints());
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (($dirty & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = z4 | z5;
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = (Function2) new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1(state, function1, pendingLanguage$delegate, state2, null);
                    boolValueOf = boolValueOf;
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj4 = value$iv6;
                } else {
                    obj4 = it$iv5;
                }
                EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) obj4, $composer2, 0);
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope $this$DesktopLanguageSelection_u24lambda_u2413 = BoxScopeInstance.INSTANCE;
                animeBanner = state.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = state.getAnimePoster();
                }
                bgImage = animeBanner;
                if (animeBanner != null) {
                    $composer2.startReplaceGroup(-7685281);
                    SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8("https://image.tmdb.org/t/p/w780" + bgImage, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 432, 48, 63480);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-6833835);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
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
                if (state.isLoading()) {
                    $composer2.startReplaceGroup(2092645993);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 0, 61);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2092869937);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt2 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$77007570, $composer2, 805306368 | (14 & ($dirty >> 9)), 510);
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
                    animeName = state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24960, 240554);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisode_number(Res.string.INSTANCE), new Object[]{Integer.valueOf(state.getEpisodeNumber())}, $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_select_playback(Res.string.INSTANCE), $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
                    if (state.getAvailableLanguages().isEmpty()) {
                        $composer2.startReplaceGroup(2094956516);
                        TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261114);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(2095236198);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(32.0f));
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv4 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, 54);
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
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        $composer2.startReplaceGroup(-484310865);
                        for (AnimeLanguage language : state.getAvailableLanguages()) {
                            invalid$iv3 = $composer2.changed(handleLanguageClick) | $composer2.changed(language.ordinal());
                            Object it$iv6 = $composer2.rememberedValue();
                            if (!invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv7 = () -> {
                                    return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                                };
                                language = language;
                                $composer2.updateRememberedValue(value$iv7);
                                obj5 = value$iv7;
                            } else {
                                obj5 = it$iv6;
                            }
                            function6 = (Function0) obj5;
                            if (($dirty & 896) == 256) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            invalid$iv4 = z6 | $composer2.changed(language.ordinal());
                            Object it$iv7 = $composer2.rememberedValue();
                            if (!invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                                AnimeLanguage animeLanguage = language;
                                Object value$iv8 = () -> {
                                    return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                                };
                                language = animeLanguage;
                                function6 = function6;
                                $composer2.updateRememberedValue(value$iv8);
                                obj6 = value$iv8;
                            } else {
                                obj6 = it$iv7;
                            }
                            DesktopLanguageCard(language, function6, (Function0) obj6, state.isPremium(), $composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), $composer2, 6);
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv5 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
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
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk("Preload automático · Cambio al 90%", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                Modifier modifier$iv6 = PaddingKt.padding-3ABfNKs($this$DesktopLanguageSelection_u24lambda_u2413.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(24.0f));
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getEnd();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                if (state.isPremium()) {
                    $composer2.startReplaceGroup(-455435699);
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt3 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function8 = ComposableSingletons$LanguageSelectionScreenKt.f39lambda$930596079;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt4 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function8, ComposableSingletons$LanguageSelectionScreenKt.f40lambda$73945936, function4, (Modifier) null, false, (Shape) null, j, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 54 | (896 & ($dirty >> 9)), 952);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-454848094);
                    $composer2.endReplaceGroup();
                }
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt5 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function9 = ComposableSingletons$LanguageSelectionScreenKt.lambda$167783756;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt6 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function9, ComposableSingletons$LanguageSelectionScreenKt.lambda$899959211, function3, (Modifier) null, false, (Shape) null, j2, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 54 | (896 & ($dirty >> 6)), 952);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function10 = function5;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopLanguageSelection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 1572864;
        $dirty = i2 | i3;
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 64) != 0) {
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = LanguageSelectionScreenKt::DesktopLanguageSelection$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv9);
                    obj8 = value$iv9;
                } else {
                    obj8 = it$iv3;
                }
                function5 = (Function0) obj8;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-821014733, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection (LanguageSelectionScreen.kt:127)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv10);
                obj = value$iv10;
            } else {
                obj = it$iv;
            }
            state2 = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                obj2 = value$iv11;
            } else {
                obj2 = it$iv2;
            }
            pendingLanguage$delegate = (MutableState) obj2;
            if (($dirty & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z2 | z3;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv12 = (v4) -> {
                    return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv12);
                obj3 = value$iv12;
            } else {
                Object value$iv13 = (v4) -> {
                    return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv13);
                obj3 = value$iv13;
            }
            handleLanguageClick = (Function1) obj3;
            if (((Boolean) state2.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(992378383);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(992378383);
                $composer2.endReplaceGroup();
            }
            boolValueOf = Boolean.valueOf(state.getCanPlayWithoutPoints());
            boolValueOf2 = Boolean.valueOf(state.getCanSpendPoints());
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (($dirty & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv2 = z4 | z5;
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv14 = (Function2) new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1(state, function1, pendingLanguage$delegate, state2, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv14);
                obj4 = value$iv14;
            } else {
                Object value$iv15 = (Function2) new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1(state, function1, pendingLanguage$delegate, state2, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv15);
                obj4 = value$iv15;
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) obj4, $composer2, 0);
            Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$DesktopLanguageSelection_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
            animeBanner = state.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = state.getAnimePoster();
            }
            bgImage = animeBanner;
            if (animeBanner != null) {
                $composer2.startReplaceGroup(-7685281);
                SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8("https://image.tmdb.org/t/p/w780" + bgImage, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 432, 48, 63480);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-6833835);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv8 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f));
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 54);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            if (state.isLoading()) {
                $composer2.startReplaceGroup(2092645993);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 0, 61);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2092869937);
                Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer2, 48);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt7 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$77007570, $composer2, 805306368 | (14 & ($dirty >> 9)), 510);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
                animeName = state.getAnimeName();
                if (animeName == null) {
                    animeName = "";
                }
                TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24960, 240554);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisode_number(Res.string.INSTANCE), new Object[]{Integer.valueOf(state.getEpisodeNumber())}, $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_select_playback(Res.string.INSTANCE), $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
                if (state.getAvailableLanguages().isEmpty()) {
                    $composer2.startReplaceGroup(2094956516);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 261114);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2095236198);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(32.0f));
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv10 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv5, $composer2, 54);
                    int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope5 = RowScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(-484310865);
                    while (r0.hasNext()) {
                        invalid$iv3 = $composer2.changed(handleLanguageClick) | $composer2.changed(language.ordinal());
                        Object it$iv10 = $composer2.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv16 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                            };
                            language = language;
                            $composer2.updateRememberedValue(value$iv16);
                            obj5 = value$iv16;
                        } else {
                            Object value$iv17 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                            };
                            language = language;
                            $composer2.updateRememberedValue(value$iv17);
                            obj5 = value$iv17;
                        }
                        function6 = (Function0) obj5;
                        if (($dirty & 896) == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        invalid$iv4 = z6 | $composer2.changed(language.ordinal());
                        Object it$iv11 = $composer2.rememberedValue();
                        if (invalid$iv4) {
                            AnimeLanguage animeLanguage2 = language;
                            Object value$iv18 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                            };
                            language = animeLanguage2;
                            function6 = function6;
                            $composer2.updateRememberedValue(value$iv18);
                            obj6 = value$iv18;
                        } else {
                            AnimeLanguage animeLanguage3 = language;
                            Object value$iv19 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                            };
                            language = animeLanguage3;
                            function6 = function6;
                            $composer2.updateRememberedValue(value$iv19);
                            obj6 = value$iv19;
                        }
                        DesktopLanguageCard(language, function6, (Function0) obj6, state.isPremium(), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), $composer2, 6);
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv11 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv6, $composer2, 48);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope6 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk("Preload automático · Cambio al 90%", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            Modifier modifier$iv12 = PaddingKt.padding-3ABfNKs($this$DesktopLanguageSelection_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getEnd();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 54);
            int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
            Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            if (state.isPremium()) {
                $composer2.startReplaceGroup(-455435699);
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt8 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function11 = ComposableSingletons$LanguageSelectionScreenKt.f39lambda$930596079;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt9 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function11, ComposableSingletons$LanguageSelectionScreenKt.f40lambda$73945936, function4, (Modifier) null, false, (Shape) null, j3, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 54 | (896 & ($dirty >> 9)), 952);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-454848094);
                $composer2.endReplaceGroup();
            }
            long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt10 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function12 = ComposableSingletons$LanguageSelectionScreenKt.lambda$167783756;
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt11 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function12, ComposableSingletons$LanguageSelectionScreenKt.lambda$899959211, function3, (Modifier) null, false, (Shape) null, j4, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 54 | (896 & ($dirty >> 6)), 952);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function13 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopLanguageSelection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final Unit DesktopLanguageSelection$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopLanguageSelection$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final AnimeLanguage DesktopLanguageSelection$lambda$5(MutableState<AnimeLanguage> mutableState) {
        return (AnimeLanguage) ((State) mutableState).getValue();
    }

    private static final Unit DesktopLanguageSelection$lambda$7$0(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, MutableState $pendingLanguage$delegate, MutableState $showBlockDialog$delegate, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        if ($state.getCanPlayWithoutPoints()) {
            $onLanguageSelected.invoke(language);
        } else {
            $pendingLanguage$delegate.setValue(language);
            DesktopLanguageSelection$lambda$3($showBlockDialog$delegate, $state.getCanSpendPoints());
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageSelection$lambda$8$0(MutableState $showBlockDialog$delegate, MutableState $pendingLanguage$delegate) {
        DesktopLanguageSelection$lambda$3($showBlockDialog$delegate, false);
        $pendingLanguage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1260654784, startOffset = 7437, endOffset = 8343)
    @Composable
    private static final Unit DesktopLanguageSelection$lambda$9(LanguageSelectionViewModel.LanguageUiState $state, Function0 $onSpendPoint, MutableState $showBlockDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1260654784, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:173)");
            }
            if ($state.getPointKawaii() <= 0) {
                $composer.startReplaceGroup(973518786);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(972704819);
                boolean invalid$iv = $composer.changed($onSpendPoint);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return DesktopLanguageSelection$lambda$9$0$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ButtonKt.TextButton((Function0) obj, (Modifier) null, !$state.isSpendingPoint(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1212245992, true, (v1, v2, v3) -> {
                    return DesktopLanguageSelection$lambda$9$1(r11, v1, v2, v3);
                }, $composer, 54), $composer, 805306368, 506);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageSelection$lambda$9$0$0(Function0 $onSpendPoint, MutableState $showBlockDialog$delegate) {
        DesktopLanguageSelection$lambda$3($showBlockDialog$delegate, false);
        $onSpendPoint.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1212245992, startOffset = 7754, endOffset = 8311)
    @Composable
    private static final Unit DesktopLanguageSelection$lambda$9$1(LanguageSelectionViewModel.LanguageUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1212245992, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:181)");
            }
            if ($state.isSpendingPoint()) {
                $composer.startReplaceGroup(-1935263227);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 390, 58);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1935029549);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_use_one_point(Res.string.INSTANCE), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageSelection$lambda$10$0$0(MutableState $showBlockDialog$delegate, MutableState $pendingLanguage$delegate) {
        DesktopLanguageSelection$lambda$3($showBlockDialog$delegate, false);
        $pendingLanguage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -502170942, startOffset = 8373, endOffset = 8676)
    @Composable
    private static final Unit DesktopLanguageSelection$lambda$10(MutableState $showBlockDialog$delegate, MutableState $pendingLanguage$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-502170942, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:196)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DesktopLanguageSelection$lambda$10$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.f38lambda$6328513, $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageSelection$lambda$13$0$1$0$0$0(Function1 $handleLanguageClick, AnimeLanguage $language) {
        $handleLanguageClick.invoke($language);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageSelection$lambda$13$0$1$0$1$0(Function1 $onDownload, AnimeLanguage $language) {
        $onDownload.invoke($language);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 410667892, startOffset = 16369, endOffset = 20082)
    @Composable
    private static void DesktopLanguageCard(AnimeLanguage language, Function0<Unit> function0, Function0<Unit> function1, boolean isPremium, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDownload");
        Composer $composer2 = $composer.startRestartGroup(410667892);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(language.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(410667892, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageCard (LanguageSelectionScreen.kt:409)");
            }
            CardKt.Card(ClickableKt.clickable-oSLSa3U$default(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(180.0f)), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(language.m548getPrimaryColor0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1428580378, true, (v4, v5, v6) -> {
                return DesktopLanguageCard$lambda$0(r7, r8, r9, r10, v4, v5, v6);
            }, $composer2, 54), $composer2, 196608, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DesktopLanguageCard$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1428580378, startOffset = 16855, endOffset = 20076)
    @Composable
    private static final Unit DesktopLanguageCard$lambda$0(AnimeLanguage $language, Function0 $onClick, boolean $isPremium, Function0 $onDownload, ColumnScope $this$Card, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        DrawableResource flag_es;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1428580378, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageCard.<anonymous> (LanguageSelectionScreen.kt:420)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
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
            switch (WhenMappings.$EnumSwitchMapping$0[$language.ordinal()]) {
                case 1:
                    flag_es = Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                    break;
                case 2:
                    flag_es = Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                    break;
                case 3:
                    flag_es = Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            ImageKt.Image(ImageResourcesKt.painterResource(flag_es, $composer, 0), (String) null, ClipKt.clip(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), Dp.constructor-impl(50.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4.0f))), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer, 24624 | Painter.$stable, 104);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($language.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(17), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($language.getShortName(), (Modifier) null, $language.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597440, 0, 262058);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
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
            IconButtonKt.IconButton($onClick, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default($language.m548getPrimaryColor0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer, 24576, 14), (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-1755584930, true, (v1, v2) -> {
                return DesktopLanguageCard$lambda$0$0$0$0(r8, v1, v2);
            }, $composer, 54), $composer, 1572912, 52);
            if ($isPremium) {
                $composer.startReplaceGroup(9453283);
                IconButtonKt.IconButton($onDownload, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default($language.m548getPrimaryColor0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer, 24576, 14), (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-1409490503, true, (v1, v2) -> {
                    return DesktopLanguageCard$lambda$0$0$0$1(r8, v1, v2);
                }, $composer, 54), $composer, 1572912, 52);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(10251874);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1755584930, startOffset = 18748, endOffset = 19102)
    @Composable
    private static final Unit DesktopLanguageCard$lambda$0$0$0$0(AnimeLanguage $language, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1755584930, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:464)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_play(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $language.m548getPrimaryColor0d7_KjU(), $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1409490503, startOffset = 19608, endOffset = 20012)
    @Composable
    private static final Unit DesktopLanguageCard$lambda$0$0$0$1(AnimeLanguage $language, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1409490503, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:481)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_download(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.copy-wmQWz5c$default($language.m548getPrimaryColor0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:106:0x0331  */
    /* JADX WARN: Code duplicated, block: B:108:0x0358  */
    /* JADX WARN: Code duplicated, block: B:109:0x0371  */
    /* JADX WARN: Code duplicated, block: B:111:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x0469  */
    /* JADX WARN: Code duplicated, block: B:118:0x047b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0497 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0209  */
    /* JADX WARN: Code duplicated, block: B:88:0x025e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0277  */
    /* JADX WARN: Code duplicated, block: B:92:0x0297  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d5  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1411598857, startOffset = 20327, endOffset = 35285)
    @Composable
    private static void MobileLanguageSelection(LanguageSelectionViewModel.LanguageUiState state, Function1<? super AnimeLanguage, Unit> function1, Function1<? super AnimeLanguage, Unit> function2, Function0<Unit> function0, Function0<Unit> function3, Function0<Unit> function4, SnackbarHostState snackbarHostState, Function0<Unit> function5, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj;
        State networkState$delegate;
        Object it$iv;
        Object obj2;
        State state2;
        Object it$iv2;
        Object obj3;
        MutableState pendingDownloadLanguage$delegate;
        boolean z2;
        boolean invalid$iv;
        Object obj4;
        Object it$iv3;
        Object obj5;
        Object it$iv4;
        Object obj6;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function2, "onDownload");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter(function4, "onNavigateToDownloads");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Composer $composer2 = $composer.startRestartGroup(1411598857);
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
            $dirty |= $composer2.changed(snackbarHostState) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function5) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 128) != 0) {
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv = LanguageSelectionScreenKt::MobileLanguageSelection$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv);
                        obj6 = value$iv;
                    } else {
                        obj6 = it$iv4;
                    }
                    function5 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1411598857, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection (LanguageSelectionScreen.kt:509)");
                }
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv = $composer2.rememberedValue();
                if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv);
                    obj = value$iv$iv;
                } else {
                    obj = it$iv$iv;
                }
                networkState$delegate = FlowExtKt.collectAsStateWithLifecycle(((NetworkMonitor) obj).getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                state2 = (MutableState) obj2;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv2;
                }
                pendingDownloadLanguage$delegate = (MutableState) obj3;
                boolean zChanged = $composer2.changed(networkState$delegate);
                if (($dirty & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChanged | z2;
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v4) -> {
                        return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv5;
                }
                Function1 handleDownload = (Function1) obj4;
                if (((Boolean) state2.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(917959777);
                    long jColor = ColorKt.Color(4279900698L);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = () -> {
                            return MobileLanguageSelection$lambda$9$0(r0, r1);
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        obj5 = value$iv5;
                    } else {
                        obj5 = it$iv3;
                    }
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1615016988, true, (v3, v4) -> {
                        return MobileLanguageSelection$lambda$10(r3, r4, r5, v3, v4);
                    }, $composer2, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-776286630, true, (v2, v3) -> {
                        return MobileLanguageSelection$lambda$11(r5, r6, v2, v3);
                    }, $composer2, 54);
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function6 = ComposableSingletons$LanguageSelectionScreenKt.lambda$175545209;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt2 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function7 = ComposableSingletons$LanguageSelectionScreenKt.lambda$1127377048;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt3 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, function6, function7, ComposableSingletons$LanguageSelectionScreenKt.lambda$2079208887, (Shape) null, jColor, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 102460470, 0, 16004);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(919772409);
                    $composer2.endReplaceGroup();
                }
                Function0<Unit> function8 = function5;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-202868531, true, (v2, v3) -> {
                    return MobileLanguageSelection$lambda$12(r3, r4, v2, v3);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(573379023, true, (v1, v2) -> {
                    return MobileLanguageSelection$lambda$13(r5, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1185980848, true, (v3, v4) -> {
                    return MobileLanguageSelection$lambda$14(r6, r7, r8, v3, v4);
                }, $composer2, 54), 0, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-555440360, true, (v4, v5, v6) -> {
                    return MobileLanguageSelection$lambda$15(r11, r12, r13, r14, v4, v5, v6);
                }, $composer2, 54), $composer2, 805334064, 421);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function9 = function5;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return MobileLanguageSelection$lambda$16(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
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
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = LanguageSelectionScreenKt::MobileLanguageSelection$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv4;
                }
                function5 = (Function0) obj6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1411598857, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection (LanguageSelectionScreen.kt:509)");
            }
            scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv2 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv2 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv2);
                obj = value$iv$iv2;
            } else {
                Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv3);
                obj = value$iv$iv3;
            }
            networkState$delegate = FlowExtKt.collectAsStateWithLifecycle(((NetworkMonitor) obj).getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            } else {
                obj2 = it$iv;
            }
            state2 = (MutableState) obj2;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            } else {
                obj3 = it$iv2;
            }
            pendingDownloadLanguage$delegate = (MutableState) obj3;
            boolean zChanged2 = $composer2.changed(networkState$delegate);
            if (($dirty & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = zChanged2 | z2;
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv9 = (v4) -> {
                    return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv9);
                obj4 = value$iv9;
            } else {
                Object value$iv10 = (v4) -> {
                    return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv10);
                obj4 = value$iv10;
            }
            Function1 handleDownload2 = (Function1) obj4;
            if (((Boolean) state2.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(917959777);
                long jColor2 = ColorKt.Color(4279900698L);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = () -> {
                        return MobileLanguageSelection$lambda$9$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    obj5 = value$iv11;
                } else {
                    obj5 = it$iv3;
                }
                Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1615016988, true, (v3, v4) -> {
                    return MobileLanguageSelection$lambda$10(r3, r4, r5, v3, v4);
                }, $composer2, 54);
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-776286630, true, (v2, v3) -> {
                    return MobileLanguageSelection$lambda$11(r5, r6, v2, v3);
                }, $composer2, 54);
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt4 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function10 = ComposableSingletons$LanguageSelectionScreenKt.lambda$175545209;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt5 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function11 = ComposableSingletons$LanguageSelectionScreenKt.lambda$1127377048;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt6 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda3, (Modifier) null, function2RememberComposableLambda4, function10, function11, ComposableSingletons$LanguageSelectionScreenKt.lambda$2079208887, (Shape) null, jColor2, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 102460470, 0, 16004);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(919772409);
                $composer2.endReplaceGroup();
            }
            Function0<Unit> function12 = function5;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-202868531, true, (v2, v3) -> {
                return MobileLanguageSelection$lambda$12(r3, r4, v2, v3);
            }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(573379023, true, (v1, v2) -> {
                return MobileLanguageSelection$lambda$13(r5, v1, v2);
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1185980848, true, (v3, v4) -> {
                return MobileLanguageSelection$lambda$14(r6, r7, r8, v3, v4);
            }, $composer2, 54), 0, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-555440360, true, (v4, v5, v6) -> {
                return MobileLanguageSelection$lambda$15(r11, r12, r13, r14, v4, v5, v6);
            }, $composer2, 54), $composer2, 805334064, 421);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function13 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return MobileLanguageSelection$lambda$16(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit MobileLanguageSelection$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final NetworkState MobileLanguageSelection$lambda$1(State<NetworkState> state) {
        return (NetworkState) state.getValue();
    }

    private static final void MobileLanguageSelection$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final AnimeLanguage MobileLanguageSelection$lambda$6(MutableState<AnimeLanguage> mutableState) {
        return (AnimeLanguage) ((State) mutableState).getValue();
    }

    private static final Unit MobileLanguageSelection$lambda$9$0(MutableState $showMobileDataDialog$delegate, MutableState $pendingDownloadLanguage$delegate) {
        MobileLanguageSelection$lambda$4($showMobileDataDialog$delegate, false);
        $pendingDownloadLanguage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1615016988, startOffset = 22349, endOffset = 22901)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$10(Function1 $onDownload, MutableState $showMobileDataDialog$delegate, MutableState $pendingDownloadLanguage$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1615016988, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:552)");
            }
            boolean invalid$iv = $composer.changed($onDownload);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return MobileLanguageSelection$lambda$10$0$0(r0, r1, r2);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.Color(4294940672L), 0L, 0L, 0L, $composer, 24582, 14);
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            ButtonKt.Button((Function0) obj, (Modifier) null, false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.f41lambda$1132849620, $composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -776286630, startOffset = 22931, endOffset = 23353)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$11(MutableState $showMobileDataDialog$delegate, MutableState $pendingDownloadLanguage$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-776286630, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:566)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return MobileLanguageSelection$lambda$11$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.f42lambda$426851459, $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageSelection$lambda$11$0$0(MutableState $showMobileDataDialog$delegate, MutableState $pendingDownloadLanguage$delegate) {
        MobileLanguageSelection$lambda$4($showMobileDataDialog$delegate, false);
        $pendingDownloadLanguage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 573379023, startOffset = 23472, endOffset = 23897)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$13(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(573379023, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:584)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_skikoKt.navigationBarsPadding(Modifier.Companion);
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            SnackbarHostKt.SnackbarHost($snackbarHostState, modifierNavigationBarsPadding, ComposableSingletons$LanguageSelectionScreenKt.f43lambda$709542756, $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1185980848, startOffset = 23930, endOffset = 25453)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$14(LanguageSelectionViewModel.LanguageUiState $state, Function0 $onNavigateToDownloads, Function0 $onNavigateToAnime, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1185980848, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:596)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getEnd();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 54);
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
            if ($state.isPremium()) {
                $composer.startReplaceGroup(-891365389);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function2 = ComposableSingletons$LanguageSelectionScreenKt.f44lambda$1298919179;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt2 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, ComposableSingletons$LanguageSelectionScreenKt.f45lambda$2122729994, $onNavigateToDownloads, (Modifier) null, false, (Shape) null, j, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer, 54, 952);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-890723844);
                $composer.endReplaceGroup();
            }
            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt3 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function3 = ComposableSingletons$LanguageSelectionScreenKt.lambda$1694628826;
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt4 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function3, ComposableSingletons$LanguageSelectionScreenKt.f46lambda$1813987813, $onNavigateToAnime, (Modifier) null, false, (Shape) null, j2, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer, 54, 952);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 77997639, startOffset = 25530, endOffset = 25846)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$12$1(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77997639, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:635)");
            }
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$1118603241, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 613911689, startOffset = 25872, endOffset = 27011)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$12$0(LanguageSelectionViewModel.LanguageUiState $state, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(613911689, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:643)");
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
            String animeName = $state.getAnimeName();
            if (animeName == null) {
                animeName = "";
            }
            TextKt.Text-Nvy7gAk(animeName, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall(), $composer, 0, 28032, 101374);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisode_number(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getEpisodeNumber())}, $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall(), ColorKt.Color(3019898879L), 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777210, (Object) null), $composer, 0, 0, 130046);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -202868531, startOffset = 25472, endOffset = 27436)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$12(LanguageSelectionViewModel.LanguageUiState $state, Function0 $onBack, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-202868531, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:633)");
            }
            AppBarKt.TopAppBar-gNPyAyM(ComposableLambdaKt.rememberComposableLambda(613911689, true, (v1, v2) -> {
                return MobileLanguageSelection$lambda$12$0(r2, v1, v2);
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(77997639, true, (v1, v2) -> {
                return MobileLanguageSelection$lambda$12$1(r4, v1, v2);
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, $composer, 1600896, 32), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer, 390, 442);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -555440360, startOffset = 27444, endOffset = 35283)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$15(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, Function1 $handleDownload, Function0 $onSpendPoint, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-555440360, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:677)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, padding.calculateTopPadding-D9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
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
            BoxScope $this$MobileLanguageSelection_u24lambda_u2415_u240 = BoxScopeInstance.INSTANCE;
            if (!$state.isLoading()) {
                $composer.startReplaceGroup(-1613534688);
                Modifier modifier$iv2 = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer, 6), Dp.constructor-impl(24.0f)), false, null, false, $composer, 0, 7);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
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
                IconKt.Icon-ww6aTOc(LanguageKt.getLanguage(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(56.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU(), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_select(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 261034);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getLanguage_auto_next(Res.string.INSTANCE), $composer, 0), PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null), Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 25008, 0, 261096);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer, 6);
                if (!$state.getAvailableLanguages().isEmpty()) {
                    $composer.startReplaceGroup(755220098);
                    for (AnimeLanguage language : $state.getAvailableLanguages()) {
                        boolean z = language == $state.getPreferredLanguage();
                        boolean zIsPremium = $state.isPremium();
                        AnimeLanguage animeLanguage = language;
                        boolean invalid$iv = $composer.changed($onLanguageSelected) | $composer.changed(language.ordinal());
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = () -> {
                                return MobileLanguageSelection$lambda$15$0$0$0$0$0(r0, r1);
                            };
                            animeLanguage = animeLanguage;
                            $composer.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        Function0 function0 = (Function0) obj;
                        boolean invalid$iv2 = $composer.changed($handleDownload) | $composer.changed(language.ordinal());
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            AnimeLanguage animeLanguage2 = animeLanguage;
                            Object value$iv2 = () -> {
                                return MobileLanguageSelection$lambda$15$0$0$0$1$0(r0, r1);
                            };
                            animeLanguage = animeLanguage2;
                            function0 = function0;
                            $composer.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        MobileLanguageCard(animeLanguage, function0, (Function0) obj2, zIsPremium, z, $composer, 0, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
                    }
                } else {
                    $composer.startReplaceGroup(754938463);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 261114);
                }
                $composer.endReplaceGroup();
                if ($state.getCanSpendPoints() && !$state.getAdRewarded() && !$state.getPointUnlocked() && $state.getPointKawaii() > 0) {
                    $composer.startReplaceGroup(756227939);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(ColorKt.Color(4294951175L), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer, 24582, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1937093964, true, (v2, v3, v4) -> {
                        return MobileLanguageSelection$lambda$15$0$0$1(r7, r8, v2, v3, v4);
                    }, $composer, 54), $composer, 196614, 24);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(758940842);
                    $composer.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, 24576, 14);
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                CardKt.Card(modifierFillMaxWidth$default, (Shape) null, cardColors, (CardElevation) null, (BorderStroke) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$19408198, $composer, 196614, 26);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1614033540);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$MobileLanguageSelection_u24lambda_u2415_u240.align(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(64.0f), 0.0f, 0.0f, 13, (Object) null), Alignment.Companion.getTopCenter()), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer, 0, 60);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageSelection$lambda$15$0$0$0$0$0(Function1 $onLanguageSelected, AnimeLanguage $language) {
        $onLanguageSelected.invoke($language);
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageSelection$lambda$15$0$0$0$1$0(Function1 $handleDownload, AnimeLanguage $language) {
        $handleDownload.invoke($language);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1937093964, startOffset = 31045, endOffset = 33415)
    @Composable
    private static final Unit MobileLanguageSelection$lambda$15$0$0$1(LanguageSelectionViewModel.LanguageUiState $state, Function0 $onSpendPoint, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1937093964, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:758)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), !$state.isSpendingPoint(), (String) null, (Role) null, (MutableInteractionSource) null, $onSpendPoint, 14, (Object) null), Dp.constructor-impl(16.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            if ($state.isSpendingPoint()) {
                $composer.startReplaceGroup(1960783306);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.Color(4294951175L), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1961124430);
                IconKt.Icon-ww6aTOc(StarsKt.getStars(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.Color(4294951175L), $composer, 3504, 0);
                $composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_skip_ad_point(Res.string.INSTANCE), $composer, 0), (Modifier) null, ColorKt.Color(4294951175L), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getLanguage_available_short(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getPointKawaii())}, $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(ColorKt.Color(4294951175L), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x013d  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bf A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 605094002, startOffset = 35360, endOffset = 37669)
    @Composable
    private static void MobileLanguageCard(AnimeLanguage language, Function0<Unit> function0, Function0<Unit> function1, boolean isPremium, boolean isPreferred, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDownload");
        Composer $composer2 = $composer.startRestartGroup(605094002);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(language.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(isPreferred) ? 16384 : 8192;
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
                    isPreferred = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(605094002, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageCard (LanguageSelectionScreen.kt:853)");
                }
                Modifier modifier = ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                CardDefaults cardDefaults = CardDefaults.INSTANCE;
                long jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
                if (isPreferred) {
                    f = 0.18f;
                } else {
                    f = 0.1f;
                }
                CardColors cardColors = cardDefaults.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(jM548getPrimaryColor0d7_KjU, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24576, 14);
                if (isPreferred) {
                    f2 = Dp.constructor-impl(2.5f);
                } else {
                    f2 = Dp.constructor-impl(2.0f);
                }
                boolean z2 = isPreferred;
                CardKt.Card(modifier, (Shape) null, cardColors, (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(f2, language.m548getPrimaryColor0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(342503360, true, (v4, v5, v6) -> {
                    return MobileLanguageCard$lambda$0(r7, r8, r9, r10, v4, v5, v6);
                }, $composer2, 54), $composer2, 196608, 10);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z3 = isPreferred;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return MobileLanguageCard$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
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
                isPreferred = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(605094002, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageCard (LanguageSelectionScreen.kt:853)");
            }
            Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            CardDefaults cardDefaults2 = CardDefaults.INSTANCE;
            long jM548getPrimaryColor0d7_KjU2 = language.m548getPrimaryColor0d7_KjU();
            if (isPreferred) {
                f = 0.18f;
            } else {
                f = 0.1f;
            }
            CardColors cardColors2 = cardDefaults2.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(jM548getPrimaryColor0d7_KjU2, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24576, 14);
            if (isPreferred) {
                f2 = Dp.constructor-impl(2.5f);
            } else {
                f2 = Dp.constructor-impl(2.0f);
            }
            boolean z4 = isPreferred;
            CardKt.Card(modifier2, (Shape) null, cardColors2, (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(f2, language.m548getPrimaryColor0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(342503360, true, (v4, v5, v6) -> {
                return MobileLanguageCard$lambda$0(r7, r8, r9, r10, v4, v5, v6);
            }, $composer2, 54), $composer2, 196608, 10);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z5 = isPreferred;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return MobileLanguageCard$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 342503360, startOffset = 35884, endOffset = 37667)
    @Composable
    private static final Unit MobileLanguageCard$lambda$0(AnimeLanguage $language, boolean $isPremium, Function0 $onDownload, boolean $isPreferred, ColumnScope $this$Card, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(342503360, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageCard.<anonymous> (LanguageSelectionScreen.kt:863)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope $this$MobileLanguageCard_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY($language, null, Dp.constructor-impl(36.0f), Dp.constructor-impl(24.0f), Dp.constructor-impl(4.0f), $composer, 28032, 2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$MobileLanguageCard_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            TextKt.Text-Nvy7gAk($language.getDisplayName(), (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597440, 0, 262062);
            if ($isPreferred) {
                $composer.startReplaceGroup(2052729848);
                TextKt.Text-Nvy7gAk("★ Preferido", (Modifier) null, $language.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597446, 0, 262058);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2052966812);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (!$isPremium) {
                $composer.startReplaceGroup(-1795213594);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1795752715);
                IconButtonKt.IconButton($onDownload, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(-1126659645, true, (v1, v2) -> {
                    return MobileLanguageCard$lambda$0$0$1(r8, v1, v2);
                }, $composer, 54), $composer, 1572912, 60);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
                $composer.endReplaceGroup();
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_play(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $language.m548getPrimaryColor0d7_KjU(), $composer, 384, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1126659645, startOffset = 36974, endOffset = 37322)
    @Composable
    private static final Unit MobileLanguageCard$lambda$0$0$1(AnimeLanguage $language, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126659645, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageCard.<anonymous>.<anonymous>.<anonymous> (LanguageSelectionScreen.kt:892)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_download(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.copy-wmQWz5c$default($language.m548getPrimaryColor0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -998925883, startOffset = 6294, endOffset = 7407)
    @Composable
    private static final Unit DesktopLanguageSelection$lambda$11(LanguageSelectionViewModel.LanguageUiState $state, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-998925883, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection.<anonymous> (LanguageSelectionScreen.kt:149)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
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
            if ($state.getPointKawaii() <= 0) {
                $composer.startReplaceGroup(1158562211);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_no_points(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_earn_points_hint(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1158014658);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_unlock_with_point(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_points_available(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getPointKawaii())}, $composer, 0), (Modifier) null, ColorKt.Color(4294951175L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x037c  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:129:0x0499  */
    /* JADX WARN: Code duplicated, block: B:132:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:133:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0521  */
    /* JADX WARN: Code duplicated, block: B:139:0x052b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0609  */
    /* JADX WARN: Code duplicated, block: B:143:0x069f  */
    /* JADX WARN: Code duplicated, block: B:146:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:147:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:150:0x0724  */
    /* JADX WARN: Code duplicated, block: B:151:0x0751  */
    /* JADX WARN: Code duplicated, block: B:153:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:156:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:160:0x088e  */
    /* JADX WARN: Code duplicated, block: B:163:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:166:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:169:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:170:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:174:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:178:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:183:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:188:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:194:0x0ccd  */
    /* JADX WARN: Code duplicated, block: B:197:0x0ce1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:202:0x0e7a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0e8e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0eff  */
    /* JADX WARN: Code duplicated, block: B:210:0x0f4d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0faf  */
    /* JADX WARN: Code duplicated, block: B:217:0x0fc4  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b  */
    /* JADX WARN: Code duplicated, block: B:60:0x016f  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0184  */
    /* JADX WARN: Code duplicated, block: B:67:0x019a  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x01df  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0218  */
    /* JADX WARN: Code duplicated, block: B:80:0x022f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0259  */
    /* JADX WARN: Code duplicated, block: B:91:0x0268  */
    /* JADX WARN: Code duplicated, block: B:92:0x026c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0289  */
    private static final Unit DesktopLanguageSelection$lambda$14(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, Function1 $onDownload, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, Function0 $onSpendPoint, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state;
        Object objRememberedValue2;
        Object obj2;
        MutableState mutableState;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj3;
        Function1 function1;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj4;
        Function0 constructor;
        String animeBanner;
        String str;
        Function0 constructor2;
        Function0 constructor3;
        String animeName;
        Function0 constructor4;
        boolean zChanged;
        Object obj5;
        Function0 function0;
        boolean z8;
        boolean zChanged2;
        Object obj6;
        Function0 constructor5;
        Function0 constructor6;
        Object obj7;
        Object objRememberedValue3;
        Object obj8;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function0 function2 = $onSpendPoint;
        Intrinsics.checkNotNullParameter($state, "state");
        Intrinsics.checkNotNullParameter($onLanguageSelected, "onLanguageSelected");
        Intrinsics.checkNotNullParameter($onDownload, "onDownload");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Intrinsics.checkNotNullParameter($onNavigateToAnime, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter($onNavigateToDownloads, "onNavigateToDownloads");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-821014733);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($state) : composerStartRestartGroup.changedInstance($state) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onLanguageSelected) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onDownload) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onBack) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onNavigateToAnime) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onNavigateToDownloads) ? 131072 : 65536;
        }
        if (($$default & 64) == 0) {
            if ((iUpdateChangedFlags & 1572864) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 64) != 0) {
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Function0 function3 = LanguageSelectionScreenKt::DesktopLanguageSelection$lambda$0$0;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        obj8 = function3;
                    } else {
                        obj8 = objRememberedValue3;
                    }
                    function2 = (Function0) obj8;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-821014733, i3, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection (LanguageSelectionScreen.kt:127)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj = mutableStateMutableStateOf$default;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    obj2 = mutableStateMutableStateOf$default2;
                } else {
                    obj2 = objRememberedValue2;
                }
                mutableState = (MutableState) obj2;
                if ((i3 & 14) != 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance($state))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Function1 function4 = (v4) -> {
                        return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                    };
                    composerStartRestartGroup.updateRememberedValue(function4);
                    obj3 = function4;
                } else {
                    obj3 = objRememberedValue4;
                }
                function1 = (Function1) obj3;
                if (((Boolean) state.getValue()).booleanValue() || !$state.getCanSpendPoints()) {
                    composerStartRestartGroup.startReplaceGroup(992378383);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(989818093);
                    long jColor = ColorKt.Color(4279900698L);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Function0 function5 = () -> {
                            return DesktopLanguageSelection$lambda$8$0(r0, r1);
                        };
                        composerStartRestartGroup.updateRememberedValue(function5);
                        obj7 = function5;
                    } else {
                        obj7 = objRememberedValue5;
                    }
                    Function0 function6 = function2;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1260654784, true, (v3, v4) -> {
                        return DesktopLanguageSelection$lambda$9(r3, r4, r5, v3, v4);
                    }, composerStartRestartGroup, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-502170942, true, (v2, v3) -> {
                        return DesktopLanguageSelection$lambda$10(r5, r6, v2, v3);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj7, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, (Function2) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$2029970628, ComposableLambdaKt.rememberComposableLambda(-998925883, true, (v1, v2) -> {
                        return DesktopLanguageSelection$lambda$11(r8, v1, v2);
                    }, composerStartRestartGroup, 54), (Shape) null, jColor, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 102435894, 0, 16020);
                    composerStartRestartGroup.endReplaceGroup();
                }
                boolValueOf = Boolean.valueOf($state.getCanPlayWithoutPoints());
                boolValueOf2 = Boolean.valueOf($state.getCanSpendPoints());
                if ((i3 & 14) != 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance($state))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((i3 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z7 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                    LanguageSelectionScreenKt$DesktopLanguageSelection$6$1 languageSelectionScreenKt$DesktopLanguageSelection$6$1 = new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1($state, $onLanguageSelected, mutableState, state, null);
                    boolValueOf = boolValueOf;
                    boolValueOf2 = boolValueOf2;
                    composerStartRestartGroup.updateRememberedValue(languageSelectionScreenKt$DesktopLanguageSelection$6$1);
                    obj4 = languageSelectionScreenKt$DesktopLanguageSelection$6$1;
                } else {
                    obj4 = objRememberedValue6;
                }
                EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) obj4, composerStartRestartGroup, 0);
                Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                animeBanner = $state.getAnimeBanner();
                if (animeBanner == null) {
                    animeBanner = $state.getAnimePoster();
                }
                str = animeBanner;
                if (animeBanner != null) {
                    composerStartRestartGroup.startReplaceGroup(-7685281);
                    SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8("https://image.tmdb.org/t/p/w780" + str, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 432, 48, 63480);
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-6833835);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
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
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                if ($state.isLoading()) {
                    composerStartRestartGroup.startReplaceGroup(2092645993);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2092869937);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                    Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt2 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    ButtonKt.TextButton($onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$77007570, composerStartRestartGroup, 805306368 | (14 & (i3 >> 9)), 510);
                    composerStartRestartGroup.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
                    animeName = $state.getAnimeName();
                    if (animeName == null) {
                        animeName = "";
                    }
                    TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 1597824, 24960, 240554);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), composerStartRestartGroup, 6);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisode_number(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getEpisodeNumber())}, composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 261098);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), composerStartRestartGroup, 6);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_select_playback(Res.string.INSTANCE), composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 261098);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
                    if ($state.getAvailableLanguages().isEmpty()) {
                        composerStartRestartGroup.startReplaceGroup(2094956516);
                        TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 384, 0, 261114);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2095236198);
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(32.0f));
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        Modifier modifier3 = Modifier.Companion;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal, centerVertically, composerStartRestartGroup, 54);
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                        Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-484310865);
                        for (AnimeLanguage animeLanguage : $state.getAvailableLanguages()) {
                            zChanged = composerStartRestartGroup.changed(function1) | composerStartRestartGroup.changed(animeLanguage.ordinal());
                            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue7 == Composer.Companion.getEmpty()) {
                                Function0 function7 = () -> {
                                    return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                                };
                                animeLanguage = animeLanguage;
                                composerStartRestartGroup.updateRememberedValue(function7);
                                obj5 = function7;
                            } else {
                                obj5 = objRememberedValue7;
                            }
                            function0 = (Function0) obj5;
                            if ((i3 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            zChanged2 = z8 | composerStartRestartGroup.changed(animeLanguage.ordinal());
                            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                                AnimeLanguage animeLanguage2 = animeLanguage;
                                Function0 function8 = () -> {
                                    return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                                };
                                animeLanguage = animeLanguage2;
                                function0 = function0;
                                composerStartRestartGroup.updateRememberedValue(function8);
                                obj6 = function8;
                            } else {
                                obj6 = objRememberedValue8;
                            }
                            DesktopLanguageCard(animeLanguage, function0, (Function0) obj6, $state.isPremium(), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), composerStartRestartGroup, 6);
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Modifier modifier4 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
                    Updater.set-impl(composer5, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer5, Integer.valueOf(iHashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer5, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                    TextKt.Text-Nvy7gAk("Preload automático · Cambio al 90%", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24966, 0, 262122);
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endNode();
                Modifier modifier5 = PaddingKt.padding-3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(24.0f));
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f)), Alignment.Companion.getEnd(), composerStartRestartGroup, 54);
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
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
                Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer6, Integer.valueOf(iHashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer6, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                if ($state.isPremium()) {
                    composerStartRestartGroup.startReplaceGroup(-455435699);
                    long j = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU();
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt3 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function9 = ComposableSingletons$LanguageSelectionScreenKt.f39lambda$930596079;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt4 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function9, ComposableSingletons$LanguageSelectionScreenKt.f40lambda$73945936, $onNavigateToDownloads, (Modifier) null, false, (Shape) null, j, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, composerStartRestartGroup, 54 | (896 & (i3 >> 9)), 952);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-454848094);
                    composerStartRestartGroup.endReplaceGroup();
                }
                long j2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU();
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt5 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function10 = ComposableSingletons$LanguageSelectionScreenKt.lambda$167783756;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt6 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function10, ComposableSingletons$LanguageSelectionScreenKt.lambda$899959211, $onNavigateToAnime, (Modifier) null, false, (Shape) null, j2, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, composerStartRestartGroup, 54 | (896 & (i3 >> 6)), 952);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0 function11 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopLanguageSelection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 1572864;
        i3 = i | i2;
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 64) != 0) {
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Function0 function12 = LanguageSelectionScreenKt::DesktopLanguageSelection$lambda$0$0;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    obj8 = function12;
                } else {
                    obj8 = objRememberedValue3;
                }
                function2 = (Function0) obj8;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-821014733, i3, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageSelection (LanguageSelectionScreen.kt:127)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                obj = mutableStateMutableStateOf$default3;
            } else {
                obj = objRememberedValue;
            }
            state = (MutableState) obj;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                obj2 = mutableStateMutableStateOf$default4;
            } else {
                obj2 = objRememberedValue2;
            }
            mutableState = (MutableState) obj2;
            if ((i3 & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (z4) {
                Function1 function13 = (v4) -> {
                    return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                };
                composerStartRestartGroup.updateRememberedValue(function13);
                obj3 = function13;
            } else {
                Function1 function14 = (v4) -> {
                    return DesktopLanguageSelection$lambda$7$0(r0, r1, r2, r3, v4);
                };
                composerStartRestartGroup.updateRememberedValue(function14);
                obj3 = function14;
            }
            function1 = (Function1) obj3;
            if (((Boolean) state.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(992378383);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(992378383);
                composerStartRestartGroup.endReplaceGroup();
            }
            boolValueOf = Boolean.valueOf($state.getCanPlayWithoutPoints());
            boolValueOf2 = Boolean.valueOf($state.getCanSpendPoints());
            if ((i3 & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            if ((i3 & 112) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z5 | z6;
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (z7) {
                LanguageSelectionScreenKt$DesktopLanguageSelection$6$1 languageSelectionScreenKt$DesktopLanguageSelection$6$2 = new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1($state, $onLanguageSelected, mutableState, state, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                composerStartRestartGroup.updateRememberedValue(languageSelectionScreenKt$DesktopLanguageSelection$6$2);
                obj4 = languageSelectionScreenKt$DesktopLanguageSelection$6$2;
            } else {
                LanguageSelectionScreenKt$DesktopLanguageSelection$6$1 languageSelectionScreenKt$DesktopLanguageSelection$6$3 = new LanguageSelectionScreenKt$DesktopLanguageSelection$6$1($state, $onLanguageSelected, mutableState, state, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                composerStartRestartGroup.updateRememberedValue(languageSelectionScreenKt$DesktopLanguageSelection$6$3);
                obj4 = languageSelectionScreenKt$DesktopLanguageSelection$6$3;
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) obj4, composerStartRestartGroup, 0);
            Modifier modifier6 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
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
            Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer7, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer7, Integer.valueOf(iHashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer7, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            animeBanner = $state.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = $state.getAnimePoster();
            }
            str = animeBanner;
            if (animeBanner != null) {
                composerStartRestartGroup.startReplaceGroup(-7685281);
                SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-nc27qi8("https://image.tmdb.org/t/p/w780" + str, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function4) null, (Function4) null, (Function4) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, composerStartRestartGroup, 432, 48, 63480);
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-6833835);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifier7 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier7);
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
            Composer composer8 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer8, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer8, Integer.valueOf(iHashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer8, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            if ($state.isLoading()) {
                composerStartRestartGroup.startReplaceGroup(2092645993);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2092869937);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
                Composer composer9 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer9, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer9, Integer.valueOf(iHashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer9, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt7 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                ButtonKt.TextButton($onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LanguageSelectionScreenKt.lambda$77007570, composerStartRestartGroup, 805306368 | (14 & (i3 >> 9)), 510);
                composerStartRestartGroup.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
                animeName = $state.getAnimeName();
                if (animeName == null) {
                    animeName = "";
                }
                TextKt.Text-Nvy7gAk(animeName, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 1597824, 24960, 240554);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getEpisode_number(Res.string.INSTANCE), new Object[]{Integer.valueOf($state.getEpisodeNumber())}, composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 261098);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_select_playback(Res.string.INSTANCE), composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24960, 0, 261098);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
                if ($state.getAvailableLanguages().isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(2094956516);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), composerStartRestartGroup, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 384, 0, 261114);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2095236198);
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(32.0f));
                    Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                    Modifier modifier8 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontal2, centerVertically3, composerStartRestartGroup, 54);
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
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
                    Composer composer10 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer10, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer10, Integer.valueOf(iHashCode10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer10, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope5 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-484310865);
                    while (r0.hasNext()) {
                        zChanged = composerStartRestartGroup.changed(function1) | composerStartRestartGroup.changed(animeLanguage.ordinal());
                        Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            Function0 function15 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                            };
                            animeLanguage = animeLanguage;
                            composerStartRestartGroup.updateRememberedValue(function15);
                            obj5 = function15;
                        } else {
                            Function0 function16 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$0$0(r0, r1);
                            };
                            animeLanguage = animeLanguage;
                            composerStartRestartGroup.updateRememberedValue(function16);
                            obj5 = function16;
                        }
                        function0 = (Function0) obj5;
                        if ((i3 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged2 = z8 | composerStartRestartGroup.changed(animeLanguage.ordinal());
                        Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                            AnimeLanguage animeLanguage3 = animeLanguage;
                            Function0 function17 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                            };
                            animeLanguage = animeLanguage3;
                            function0 = function0;
                            composerStartRestartGroup.updateRememberedValue(function17);
                            obj6 = function17;
                        } else {
                            AnimeLanguage animeLanguage4 = animeLanguage;
                            Function0 function18 = () -> {
                                return DesktopLanguageSelection$lambda$13$0$1$0$1$0(r0, r1);
                            };
                            animeLanguage = animeLanguage4;
                            function0 = function0;
                            composerStartRestartGroup.updateRememberedValue(function18);
                            obj6 = function18;
                        }
                        DesktopLanguageCard(animeLanguage, function0, (Function0) obj6, $state.isPremium(), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), composerStartRestartGroup, 6);
                Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                Modifier modifier9 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier9);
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
                Composer composer11 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer11, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer11, Integer.valueOf(iHashCode11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer11, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope6 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composerStartRestartGroup, 6);
                TextKt.Text-Nvy7gAk("Preload automático · Cambio al 90%", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 24966, 0, 262122);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            Modifier modifier10 = PaddingKt.padding-3ABfNKs(boxScope2.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(24.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f)), Alignment.Companion.getEnd(), composerStartRestartGroup, 54);
            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier10);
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
            Composer composer12 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer12, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer12, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer12, Integer.valueOf(iHashCode12), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer12, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            if ($state.isPremium()) {
                composerStartRestartGroup.startReplaceGroup(-455435699);
                long j3 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU();
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt8 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function19 = ComposableSingletons$LanguageSelectionScreenKt.f39lambda$930596079;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt9 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function19, ComposableSingletons$LanguageSelectionScreenKt.f40lambda$73945936, $onNavigateToDownloads, (Modifier) null, false, (Shape) null, j3, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, composerStartRestartGroup, 54 | (896 & (i3 >> 9)), 952);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-454848094);
                composerStartRestartGroup.endReplaceGroup();
            }
            long j4 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError-0d7_KjU();
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt10 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function110 = ComposableSingletons$LanguageSelectionScreenKt.lambda$167783756;
            ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt11 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
            FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function110, ComposableSingletons$LanguageSelectionScreenKt.lambda$899959211, $onNavigateToAnime, (Modifier) null, false, (Shape) null, j4, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, composerStartRestartGroup, 54 | (896 & (i3 >> 6)), 952);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0 function111 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopLanguageSelection$lambda$14(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageSelection$lambda$8$0(Function1 $onDownload, State $networkState$delegate, MutableState $pendingDownloadLanguage$delegate, MutableState $showMobileDataDialog$delegate, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        if (((NetworkState) $networkState$delegate.getValue()).isCellular()) {
            $pendingDownloadLanguage$delegate.setValue(language);
            MobileLanguageSelection$lambda$4($showMobileDataDialog$delegate, true);
        } else {
            $onDownload.invoke(language);
        }
        return Unit.INSTANCE;
    }

    private static final Unit MobileLanguageSelection$lambda$10$0$0(MutableState $showMobileDataDialog$delegate, MutableState $pendingDownloadLanguage$delegate, Function1 $onDownload) {
        MobileLanguageSelection$lambda$4($showMobileDataDialog$delegate, false);
        AnimeLanguage it = (AnimeLanguage) ((State) $pendingDownloadLanguage$delegate).getValue();
        if (it != null) {
            $onDownload.invoke(it);
        }
        $pendingDownloadLanguage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x031b  */
    /* JADX WARN: Code duplicated, block: B:106:0x035a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0381  */
    /* JADX WARN: Code duplicated, block: B:109:0x039a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0402  */
    /* JADX WARN: Code duplicated, block: B:115:0x0492  */
    /* JADX WARN: Code duplicated, block: B:118:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x0232  */
    /* JADX WARN: Code duplicated, block: B:88:0x0287  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fe  */
    private static final Unit MobileLanguageSelection$lambda$16(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, Function1 $onDownload, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, SnackbarHostState $snackbarHostState, Function0 $onSpendPoint, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Scope scopeCurrentKoinScope;
        boolean zChanged;
        Object obj;
        State stateCollectAsStateWithLifecycle;
        Object objRememberedValue;
        Object obj2;
        State state;
        Object objRememberedValue2;
        Object obj3;
        MutableState mutableState;
        boolean z2;
        boolean z3;
        Object obj4;
        Object objRememberedValue3;
        Object obj5;
        Object objRememberedValue4;
        Object obj6;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function0 function0 = $onSpendPoint;
        Intrinsics.checkNotNullParameter($state, "state");
        Intrinsics.checkNotNullParameter($onLanguageSelected, "onLanguageSelected");
        Intrinsics.checkNotNullParameter($onDownload, "onDownload");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Intrinsics.checkNotNullParameter($onNavigateToAnime, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter($onNavigateToDownloads, "onNavigateToDownloads");
        Intrinsics.checkNotNullParameter($snackbarHostState, "snackbarHostState");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1411598857);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($state) : composerStartRestartGroup.changedInstance($state) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onLanguageSelected) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onDownload) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onBack) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onNavigateToAnime) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onNavigateToDownloads) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changed($snackbarHostState) ? 1048576 : 524288;
        }
        if (($$default & 128) == 0) {
            if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
            }
            if ((i3 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 128) != 0) {
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        Function0 function1 = LanguageSelectionScreenKt::MobileLanguageSelection$lambda$0$0;
                        composerStartRestartGroup.updateRememberedValue(function1);
                        obj6 = function1;
                    } else {
                        obj6 = objRememberedValue4;
                    }
                    function0 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1411598857, i3, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection (LanguageSelectionScreen.kt:509)");
                }
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue5 == Composer.Companion.getEmpty()) {
                    Object obj7 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj7);
                    obj = obj7;
                } else {
                    obj = objRememberedValue5;
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(((NetworkMonitor) obj).getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj2 = mutableStateMutableStateOf$default;
                } else {
                    obj2 = objRememberedValue;
                }
                state = (MutableState) obj2;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    obj3 = mutableStateMutableStateOf$default2;
                } else {
                    obj3 = objRememberedValue2;
                }
                mutableState = (MutableState) obj3;
                boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChanged2 | z2;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Function1 function2 = (v4) -> {
                        return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                    };
                    composerStartRestartGroup.updateRememberedValue(function2);
                    obj4 = function2;
                } else {
                    obj4 = objRememberedValue6;
                }
                Function1 function3 = (Function1) obj4;
                if (((Boolean) state.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(917959777);
                    long jColor = ColorKt.Color(4279900698L);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Function0 function4 = () -> {
                            return MobileLanguageSelection$lambda$9$0(r0, r1);
                        };
                        composerStartRestartGroup.updateRememberedValue(function4);
                        obj5 = function4;
                    } else {
                        obj5 = objRememberedValue3;
                    }
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1615016988, true, (v3, v4) -> {
                        return MobileLanguageSelection$lambda$10(r3, r4, r5, v3, v4);
                    }, composerStartRestartGroup, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-776286630, true, (v2, v3) -> {
                        return MobileLanguageSelection$lambda$11(r5, r6, v2, v3);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function5 = ComposableSingletons$LanguageSelectionScreenKt.lambda$175545209;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt2 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function6 = ComposableSingletons$LanguageSelectionScreenKt.lambda$1127377048;
                    ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt3 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, function5, function6, ComposableSingletons$LanguageSelectionScreenKt.lambda$2079208887, (Shape) null, jColor, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 102460470, 0, 16004);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(919772409);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Function0 function7 = function0;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-202868531, true, (v2, v3) -> {
                    return MobileLanguageSelection$lambda$12(r3, r4, v2, v3);
                }, composerStartRestartGroup, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(573379023, true, (v1, v2) -> {
                    return MobileLanguageSelection$lambda$13(r5, v1, v2);
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1185980848, true, (v3, v4) -> {
                    return MobileLanguageSelection$lambda$14(r6, r7, r8, v3, v4);
                }, composerStartRestartGroup, 54), 0, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-555440360, true, (v4, v5, v6) -> {
                    return MobileLanguageSelection$lambda$15(r11, r12, r13, r14, v4, v5, v6);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805334064, 421);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0 function8 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return MobileLanguageSelection$lambda$16(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = User32.WS_CAPTION;
        i3 = i | i2;
        if ((i3 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 128) != 0) {
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Function0 function9 = LanguageSelectionScreenKt::MobileLanguageSelection$lambda$0$0;
                    composerStartRestartGroup.updateRememberedValue(function9);
                    obj6 = function9;
                } else {
                    obj6 = objRememberedValue4;
                }
                function0 = (Function0) obj6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1411598857, i3, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.MobileLanguageSelection (LanguageSelectionScreen.kt:509)");
            }
            scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                Object obj8 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj8);
                obj = obj8;
            } else {
                Object obj9 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NetworkMonitor.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj9);
                obj = obj9;
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(((NetworkMonitor) obj).getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                obj2 = mutableStateMutableStateOf$default3;
            } else {
                obj2 = objRememberedValue;
            }
            state = (MutableState) obj2;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                obj3 = mutableStateMutableStateOf$default4;
            } else {
                obj3 = objRememberedValue2;
            }
            mutableState = (MutableState) obj3;
            boolean zChanged3 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zChanged3 | z2;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                Function1 function10 = (v4) -> {
                    return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                };
                composerStartRestartGroup.updateRememberedValue(function10);
                obj4 = function10;
            } else {
                Function1 function11 = (v4) -> {
                    return MobileLanguageSelection$lambda$8$0(r0, r1, r2, r3, v4);
                };
                composerStartRestartGroup.updateRememberedValue(function11);
                obj4 = function11;
            }
            Function1 function12 = (Function1) obj4;
            if (((Boolean) state.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(917959777);
                long jColor2 = ColorKt.Color(4279900698L);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Function0 function13 = () -> {
                        return MobileLanguageSelection$lambda$9$0(r0, r1);
                    };
                    composerStartRestartGroup.updateRememberedValue(function13);
                    obj5 = function13;
                } else {
                    obj5 = objRememberedValue3;
                }
                Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1615016988, true, (v3, v4) -> {
                    return MobileLanguageSelection$lambda$10(r3, r4, r5, v3, v4);
                }, composerStartRestartGroup, 54);
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-776286630, true, (v2, v3) -> {
                    return MobileLanguageSelection$lambda$11(r5, r6, v2, v3);
                }, composerStartRestartGroup, 54);
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt4 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function14 = ComposableSingletons$LanguageSelectionScreenKt.lambda$175545209;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt5 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function15 = ComposableSingletons$LanguageSelectionScreenKt.lambda$1127377048;
                ComposableSingletons$LanguageSelectionScreenKt composableSingletons$LanguageSelectionScreenKt6 = ComposableSingletons$LanguageSelectionScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda3, (Modifier) null, function2RememberComposableLambda4, function14, function15, ComposableSingletons$LanguageSelectionScreenKt.lambda$2079208887, (Shape) null, jColor2, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 102460470, 0, 16004);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(919772409);
                composerStartRestartGroup.endReplaceGroup();
            }
            Function0 function16 = function0;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-202868531, true, (v2, v3) -> {
                return MobileLanguageSelection$lambda$12(r3, r4, v2, v3);
            }, composerStartRestartGroup, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(573379023, true, (v1, v2) -> {
                return MobileLanguageSelection$lambda$13(r5, v1, v2);
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1185980848, true, (v3, v4) -> {
                return MobileLanguageSelection$lambda$14(r6, r7, r8, v3, v4);
            }, composerStartRestartGroup, 54), 0, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-555440360, true, (v4, v5, v6) -> {
                return MobileLanguageSelection$lambda$15(r11, r12, r13, r14, v4, v5, v6);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805334064, 421);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0 function17 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return MobileLanguageSelection$lambda$16(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AnimeLanguage access$DesktopLanguageSelection$lambda$5(MutableState $pendingLanguage$delegate) {
        return (AnimeLanguage) ((State) $pendingLanguage$delegate).getValue();
    }
}
