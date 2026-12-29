package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.TooltipArea_desktopKt;
import androidx.compose.foundation.TooltipPlacement;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.BlurredEdgeTreatment;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeWithAnime;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasNavPalette;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import com.darkdeveloper.kawaiianimes.ui.downloads.PlatformDownloadsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.explore.PlatformExploreScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBusKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeViewModel;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.profile.PlatformProfileScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel;
import com.darkdeveloper.kawaiianimes.ui.search.SearchScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.settings.PlatformSettingsScreen_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.compose.resources.StringResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: AppNavigation.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000j\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007\u001a'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007\u001a'\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0010\u001a9\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u0004H\u0003b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u001a\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002"}, d2 = {"desktopItems", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "DesktopLoginGate", "", "navigator", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HomeContent", "RailRefreshButton", "bus", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/runtime/Composer;I)V", "UpdateStatus", "refreshing", "", "lastUpdated", "", "now", "(ZLjava/lang/Long;JLandroidx/compose/runtime/Composer;I)V", "IS_MAC", "RefreshShortcuts", "(Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "sessionState", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "selectedId", "", "homeRefreshing", "refreshOutcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "premium", "activity", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "railFocused", "railIndex", "", "angle", "", "tint", "Landroidx/compose/ui/graphics/Color;", "dot"})
@SourceDebugExtension({"SMAP\nAppNavigation.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigation.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Inject.kt\norg/koin/compose/InjectKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 ViewModel.kt\norg/koin/compose/viewmodel/ViewModelKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 14 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 15 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 16 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 18 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 19 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 20 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,436:1\n1047#2,6:437\n1047#2,6:443\n1128#2,3:454\n1131#2,3:458\n1047#2,6:462\n1128#2,3:474\n1131#2,3:478\n1047#2,6:491\n1047#2,6:497\n1047#2,6:503\n1128#2,3:514\n1131#2,3:518\n1128#2,3:526\n1131#2,3:530\n1047#2,3:533\n1050#2,3:541\n1047#2,6:550\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:574\n1047#2,6:580\n1047#2,6:739\n1047#2,6:777\n1047#2,6:850\n1047#2,6:856\n1047#2,6:862\n1047#2,6:868\n1047#2,6:874\n1047#2,6:880\n1047#2,6:886\n1047#2,6:892\n1047#2,6:898\n1047#2,6:904\n1047#2,6:920\n1047#2,6:926\n1047#2,6:932\n1047#2,6:938\n1047#2,6:944\n1047#2,6:950\n1047#2,6:956\n1047#2,6:972\n1047#2,6:978\n1047#2,6:994\n1047#2,6:1015\n1047#2,6:1021\n1047#2,6:1093\n90#3:449\n88#3,4:450\n92#3:457\n90#3:469\n88#3,4:470\n92#3:477\n90#3:509\n88#3,4:510\n92#3:517\n90#3:521\n88#3,4:522\n92#3:529\n75#4:461\n75#4:468\n75#4:783\n54#5:481\n48#5,9:482\n54#5:910\n48#5,9:911\n54#5:962\n48#5,9:963\n54#5:984\n48#5,9:985\n49#6:536\n51#6:540\n45#7:537\n49#7:539\n105#8:538\n1459#9,2:544\n1474#9,4:546\n363#9,7:729\n296#9,2:736\n142#10:586\n225#10:587\n142#10:592\n142#10:625\n142#10:659\n142#10:664\n142#10:669\n142#10:738\n142#10:784\n142#10:817\n142#10:1000\n142#10:1013\n142#10:1014\n142#10:1027\n142#10:1060\n142#10:1092\n142#10:1103\n142#10:1104\n53#11,3:588\n1#12:591\n87#13:593\n84#13,9:594\n94#13:668\n87#13:1028\n84#13,9:1029\n94#13:1108\n81#14,6:603\n88#14,6:618\n81#14,6:637\n88#14,6:652\n96#14:662\n96#14:667\n81#14,6:681\n88#14,6:696\n96#14:705\n81#14,6:755\n88#14,6:770\n81#14,6:795\n88#14,6:810\n81#14,6:828\n88#14,6:843\n96#14:1003\n96#14:1007\n96#14:1011\n81#14,6:1038\n88#14,6:1053\n81#14,6:1070\n88#14,6:1085\n96#14:1101\n96#14:1107\n402#15,9:609\n411#15:624\n402#15,9:643\n411#15:658\n412#15,2:660\n412#15,2:665\n402#15,9:687\n411#15,3:702\n402#15,9:761\n411#15:776\n402#15,9:801\n411#15:816\n402#15,9:834\n411#15:849\n412#15,2:1001\n412#15,2:1005\n412#15,2:1009\n402#15,9:1044\n411#15:1059\n402#15,9:1076\n411#15:1091\n412#15,2:1099\n412#15,2:1105\n99#16:626\n95#16,10:627\n106#16:663\n99#16:670\n95#16,10:671\n106#16:706\n99#16:745\n96#16,9:746\n106#16:1012\n85#17:707\n85#17:708\n117#17,2:709\n85#17:711\n85#17:712\n85#17:713\n85#17:714\n85#17:715\n117#17,2:716\n85#17:721\n85#17:722\n85#17:726\n85#17:727\n85#17:728\n78#18:718\n111#18,2:719\n79#19:723\n112#19,2:724\n70#20:785\n67#20,9:786\n70#20:818\n67#20,9:819\n77#20:1004\n77#20:1008\n70#20:1061\n68#20,8:1062\n77#20:1102\n*S KotlinDebug\n*F\n+ 1 AppNavigation.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigation_desktopKt\n*L\n114#1:437,6\n115#1:443,6\n121#1:454,3\n121#1:458,3\n129#1:462,6\n131#1:474,3\n131#1:478,3\n135#1:491,6\n138#1:497,6\n141#1:503,6\n146#1:514,3\n146#1:518,3\n148#1:526,3\n148#1:530,3\n149#1:533,3\n149#1:541,3\n153#1:550,6\n157#1:556,6\n158#1:562,6\n159#1:568,6\n306#1:574,6\n307#1:580,6\n170#1:739,6\n206#1:777,6\n223#1:850,6\n224#1:856,6\n232#1:862,6\n241#1:868,6\n242#1:874,6\n250#1:880,6\n255#1:886,6\n258#1:892,6\n259#1:898,6\n262#1:904,6\n266#1:920,6\n267#1:926,6\n268#1:932,6\n269#1:938,6\n270#1:944,6\n271#1:950,6\n272#1:956,6\n276#1:972,6\n277#1:978,6\n283#1:994,6\n355#1:1015,6\n357#1:1021,6\n371#1:1093,6\n121#1:449\n121#1:450,4\n121#1:457\n131#1:469\n131#1:470,4\n131#1:477\n146#1:509\n146#1:510,4\n146#1:517\n148#1:521\n148#1:522,4\n148#1:529\n124#1:461\n130#1:468\n213#1:783\n132#1:481\n132#1:482,9\n265#1:910\n265#1:911,9\n275#1:962\n275#1:963,9\n282#1:984\n282#1:985,9\n150#1:536\n150#1:540\n150#1:537\n150#1:539\n150#1:538\n152#1:544,2\n152#1:546,4\n160#1:729,7\n206#1:736,2\n346#1:586\n346#1:587\n403#1:592\n404#1:625\n405#1:659\n415#1:664\n431#1:669\n210#1:738\n215#1:784\n220#1:817\n291#1:1000\n351#1:1013\n352#1:1014\n358#1:1027\n362#1:1060\n371#1:1092\n374#1:1103\n376#1:1104\n346#1:588,3\n403#1:593\n403#1:594,9\n403#1:668\n348#1:1028\n348#1:1029,9\n348#1:1108\n403#1:603,6\n403#1:618,6\n404#1:637,6\n404#1:652,6\n404#1:662\n403#1:667\n431#1:681,6\n431#1:696,6\n431#1:705\n169#1:755,6\n169#1:770,6\n219#1:795,6\n219#1:810,6\n220#1:828,6\n220#1:843,6\n220#1:1003\n219#1:1007\n169#1:1011\n348#1:1038,6\n348#1:1053,6\n360#1:1070,6\n360#1:1085,6\n360#1:1101\n348#1:1107\n403#1:609,9\n403#1:624\n404#1:643,9\n404#1:658\n404#1:660,2\n403#1:665,2\n431#1:687,9\n431#1:702,3\n169#1:761,9\n169#1:776\n219#1:801,9\n219#1:816\n220#1:834,9\n220#1:849\n220#1:1001,2\n219#1:1005,2\n169#1:1009,2\n348#1:1044,9\n348#1:1059\n360#1:1076,9\n360#1:1091\n360#1:1099,2\n348#1:1105,2\n404#1:626\n404#1:627,10\n404#1:663\n431#1:670\n431#1:671,10\n431#1:706\n169#1:745\n169#1:746,9\n169#1:1012\n122#1:707\n129#1:708\n129#1:709,2\n133#1:711\n134#1:712\n147#1:713\n149#1:714\n157#1:715\n157#1:716,2\n304#1:721\n305#1:722\n315#1:726\n325#1:727\n392#1:728\n158#1:718\n158#1:719,2\n306#1:723\n306#1:724,2\n219#1:785\n219#1:786,9\n220#1:818\n220#1:819,9\n220#1:1004\n219#1:1008\n360#1:1061\n360#1:1062,8\n360#1:1102\n*E\n"})
public final class AppNavigation_desktopKt {
    private static final List<AppTab> desktopItems = CollectionsKt.listOf(new AppTab[]{AppTab.HOME, AppTab.SEARCH, AppTab.DIRECTORY, AppTab.CALENDAR, AppTab.GENRES, AppTab.PROFILE, AppTab.SETTINGS});
    private static final boolean IS_MAC;

    private static final Unit DesktopLoginGate$lambda$2(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        DesktopLoginGate($navigator, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$1(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        HomeContent($navigator, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$23(AppNavigator $navigator, int $$changed, Composer $composer, int $force) {
        HomeContent($navigator, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RailRefreshButton$lambda$9(HomeRefreshBus $bus, int $$changed, Composer $composer, int $force) {
        RailRefreshButton($bus, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit UpdateStatus$lambda$4(boolean $refreshing, Long $lastUpdated, long $now, int $$changed, Composer $composer, int $force) {
        UpdateStatus($refreshing, $lastUpdated, $now, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RefreshShortcuts$lambda$1(int $$changed, Composer $composer, int $force) {
        RefreshShortcuts($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    static {
        String property = System.getProperty("os.name");
        if (property == null) {
            property = "";
        }
        IS_MAC = StringsKt.contains(property, "Mac", true);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 408190007, startOffset = 5441, endOffset = 5636)
    @Composable
    private static final void DesktopLoginGate(AppNavigator navigator, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(408190007);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(navigator) : $composer2.changedInstance(navigator) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(408190007, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopLoginGate (AppNavigation.desktop.kt:111)");
            }
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(navigator));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DesktopLoginGate$lambda$0$0(r0);
                };
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (Function0) obj;
            boolean invalid$iv2 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(navigator));
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return DesktopLoginGate$lambda$1$0(r0);
                };
                function0 = function0;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            DesktopWelcomeScreenKt.DesktopWelcomeScreen(function0, (Function0) obj2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return DesktopLoginGate$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit DesktopLoginGate$lambda$0$0(AppNavigator $navigator) {
        $navigator.navigateTo(LoginKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLoginGate$lambda$1$0(AppNavigator $navigator) {
        $navigator.navigateTo(RegisterKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final SessionState HomeContent$lambda$0(State<? extends SessionState> state) {
        return (SessionState) state.getValue();
    }

    private static final String HomeContent$lambda$3(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final MutableState HomeContent$lambda$2$0() {
        return SnapshotStateKt.mutableStateOf$default("home", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeContent$lambda$5(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RefreshOutcome HomeContent$lambda$6(State<RefreshOutcome> state) {
        return (RefreshOutcome) state.getValue();
    }

    private static final boolean HomeContent$lambda$10(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final DownloadActivity HomeContent$lambda$12(State<DownloadActivity> state) {
        return (DownloadActivity) state.getValue();
    }

    private static final String HomeContent$lambda$14$0(Map $tabLabels, AppTab it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) MapsKt.getValue($tabLabels, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeContent$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeContent$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HomeContent$lambda$19(MutableIntState $railIndex$delegate) {
        return ((IntState) $railIndex$delegate).getIntValue();
    }

    private static final Unit HomeContent$lambda$21$0(List $railItems, MutableState $selectedId$delegate, MutableIntState $railIndex$delegate, MutableState $railFocused$delegate) {
        int i;
        int index$iv = 0;
        Iterator it = $railItems.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((RailItem) it.next()).getId(), HomeContent$lambda$3($selectedId$delegate))) {
                i = index$iv;
                $railIndex$delegate.setIntValue(RangesKt.coerceAtLeast(i, 0));
                HomeContent$lambda$17($railFocused$delegate, true);
                return Unit.INSTANCE;
            }
            index$iv++;
        }
        i = -1;
        $railIndex$delegate.setIntValue(RangesKt.coerceAtLeast(i, 0));
        HomeContent$lambda$17($railFocused$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeContent$chooseRailItem(MutableState<Boolean> mutableState, MutableState<String> mutableState2, RailItem item) {
        HomeContent$lambda$17(mutableState, false);
        mutableState2.setValue(item.getId());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:225:0x0d1d  */
    /* JADX WARN: Code duplicated, block: B:228:0x0d3c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0d6f  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ed  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1886618321, startOffset = 7885, endOffset = 13847)
    @Composable
    private static final Unit HomeContent$lambda$22(final HomeRefreshBus $refreshBus, final Function0 $focusRail, final List $railItems, final MutableState $railFocused$delegate, final MutableIntState $railIndex$delegate, final MutableState $selectedId$delegate, float $refreshBlur, AppNavigator $navigator, SessionManager $sessionManager, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        String id;
        long jM909getBarBorder0d7_KjU;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1886618321, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent.<anonymous> (AppNavigation.desktop.kt:168)");
            }
            Modifier modifier = Modifier.Companion;
            boolean invalid$iv = $composer.changedInstance($refreshBus) | $composer.changed($focusRail) | $composer.changedInstance($railItems);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigation_desktopKt$HomeContent$5$1$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1310invokeZmokQxo(Object event) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (!Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getF5-EK5gGoQ()) && (!Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getR-EK5gGoQ()) || (!KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(event) && !KeyEvent_desktopKt.isMetaPressed-ZmokQxo(event)))) {
                            if (!AppNavigation_desktopKt.HomeContent$lambda$16($railFocused$delegate)) {
                                if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getDirectionLeft-EK5gGoQ()) && (KeyEvent_desktopKt.isAltPressed-ZmokQxo(event) || KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(event))) {
                                    $focusRail.invoke();
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                                if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                    if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                            RailItem p0 = (RailItem) CollectionsKt.getOrNull($railItems, AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate));
                                            if (p0 != null) {
                                                AppNavigation_desktopKt.HomeContent$chooseRailItem($railFocused$delegate, $selectedId$delegate, p0);
                                            }
                                            z = true;
                                        } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                            AppNavigation_desktopKt.HomeContent$lambda$17($railFocused$delegate, false);
                                            z = true;
                                        } else {
                                            z = Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ());
                                        }
                                    } else {
                                        $railIndex$delegate.setIntValue(RangesKt.coerceAtMost(AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate) + 1, CollectionsKt.getLastIndex($railItems)));
                                        z = true;
                                    }
                                } else {
                                    $railIndex$delegate.setIntValue(RangesKt.coerceAtLeast(AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate) - 1, 0));
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        }
                        $refreshBus.request();
                        return Boolean.TRUE;
                    }

                    /* JADX WARN: Code duplicated, block: B:46:0x0170  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z;
                        Object obj23 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj23, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj23), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            z = false;
                        } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj23), Key.Companion.getF5-EK5gGoQ()) || (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj23), Key.Companion.getR-EK5gGoQ()) && (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(obj23) || KeyEvent_desktopKt.isMetaPressed-ZmokQxo(obj23)))) {
                            $refreshBus.request();
                            z = true;
                        } else if (AppNavigation_desktopKt.HomeContent$lambda$16($railFocused$delegate)) {
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj23);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                $railIndex$delegate.setIntValue(RangesKt.coerceAtLeast(AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate) - 1, 0));
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                $railIndex$delegate.setIntValue(RangesKt.coerceAtMost(AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate) + 1, CollectionsKt.getLastIndex($railItems)));
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                RailItem railItem = (RailItem) CollectionsKt.getOrNull($railItems, AppNavigation_desktopKt.HomeContent$lambda$19($railIndex$delegate));
                                if (railItem != null) {
                                    AppNavigation_desktopKt.HomeContent$chooseRailItem($railFocused$delegate, $selectedId$delegate, railItem);
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                AppNavigation_desktopKt.HomeContent$lambda$17($railFocused$delegate, false);
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj23), Key.Companion.getDirectionLeft-EK5gGoQ()) && (KeyEvent_desktopKt.isAltPressed-ZmokQxo(obj23) || KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(obj23))) {
                            $focusRail.invoke();
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = KeyInputModifierKt.onPreviewKeyEvent(modifier, (Function1) obj);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 0);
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
            RowScope $this$HomeContent_u24lambda_u2422_u241 = RowScopeInstance.INSTANCE;
            List list = $railItems;
            String strHomeContent$lambda$3 = HomeContent$lambda$3($selectedId$delegate);
            boolean invalid$iv2 = $composer.changedInstance($railItems);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v3) -> {
                    return HomeContent$lambda$22$1$0$0(r0, r1, r2, v3);
                };
                list = list;
                strHomeContent$lambda$3 = strHomeContent$lambda$3;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function1 function1 = (Function1) obj2;
            if (HomeContent$lambda$16($railFocused$delegate)) {
                RailItem railItem = (RailItem) CollectionsKt.getOrNull($railItems, HomeContent$lambda$19($railIndex$delegate));
                if (railItem != null) {
                    id = railItem.getId();
                } else {
                    id = null;
                }
            } else {
                id = null;
            }
            DesktopRailKt.DesktopRail(list, strHomeContent$lambda$3, function1, null, id, ComposableLambdaKt.rememberComposableLambda(568300799, true, (v1, v2, v3) -> {
                return HomeContent$lambda$22$1$1(r7, v1, v2, v3);
            }, $composer, 54), $composer, 196608, 8);
            CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            boolean christmasNav = ((ChristmasEffects) $composer.consume(this_$iv)).getDecorations();
            Modifier modifier2 = SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(1.0f));
            if (christmasNav) {
                ChristmasNavPalette christmasNavPalette = ChristmasNavPalette.INSTANCE;
                jM909getBarBorder0d7_KjU = ChristmasNavPalette.m909getBarBorder0d7_KjU();
            } else {
                jM909getBarBorder0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            DividerKt.VerticalDivider-9IZ8Weo(modifier2, 0.0f, jM909getBarBorder0d7_KjU, $composer, 6, 2);
            Modifier modifier$iv2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$HomeContent_u24lambda_u2422_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null).then(Dp.compareTo-0680j_4($refreshBlur, Dp.constructor-impl(0.0f)) > 0 ? BlurKt.blur-F8QBwvs$default(Modifier.Companion, $refreshBlur, (BlurredEdgeTreatment) null, 2, (Object) null) : Modifier.Companion);
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$HomeContent_u24lambda_u2422_u241_u242_u240 = BoxScopeInstance.INSTANCE;
            switch (HomeContent$lambda$3($selectedId$delegate)) {
                case "explore":
                    $composer.startReplaceGroup(-507363830);
                    String str = null;
                    boolean z = true;
                    boolean z2 = false;
                    boolean invalid$iv3 = $composer.changedInstance($navigator);
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$7$0(r0, v1);
                        };
                        str = null;
                        z = true;
                        z2 = false;
                        $composer.updateRememberedValue(value$iv3);
                        obj18 = value$iv3;
                    } else {
                        obj18 = it$iv3;
                    }
                    PlatformExploreScreen_desktopKt.ExploreScreen(str, z, z2, (Function1) obj18, null, null, null, $composer, 432, 113);
                    $composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                case "genres":
                    $composer.startReplaceGroup(-507349939);
                    boolean invalid$iv4 = $composer.changedInstance($navigator);
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$10$0(r0, v1);
                        };
                        $composer.updateRememberedValue(value$iv4);
                        obj15 = value$iv4;
                    } else {
                        obj15 = it$iv4;
                    }
                    DesktopGenresScreenKt.DesktopGenresScreen((Function1) obj15, null, $composer, 0, 2);
                    $composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                case "search":
                    $composer.startReplaceGroup(-507368587);
                    boolean invalid$iv5 = $composer.changedInstance($navigator);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$6$0(r0, v1);
                        };
                        $composer.updateRememberedValue(value$iv5);
                        obj19 = value$iv5;
                    } else {
                        obj19 = it$iv5;
                    }
                    SearchScreen_desktopKt.SearchScreen((Function1) obj19, null, $composer, 0, 2);
                    $composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                case "profile":
                    $composer.startReplaceGroup(-507343946);
                    ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
                    Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
                    ProfileViewModel profileViewModel = (ProfileViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ProfileViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, scope$iv, (Function0) null);
                    boolean invalid$iv6 = $composer.changedInstance($navigator);
                    Object it$iv6 = $composer.rememberedValue();
                    if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = () -> {
                            return HomeContent$lambda$22$1$2$0$11$0(r0);
                        };
                        profileViewModel = profileViewModel;
                        $composer.updateRememberedValue(value$iv6);
                        obj8 = value$iv6;
                    } else {
                        obj8 = it$iv6;
                    }
                    Function0 function0 = (Function0) obj8;
                    boolean invalid$iv7 = $composer.changedInstance($navigator);
                    Object it$iv7 = $composer.rememberedValue();
                    if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel2 = profileViewModel;
                        Object value$iv7 = () -> {
                            return HomeContent$lambda$22$1$2$0$12$0(r0);
                        };
                        profileViewModel = profileViewModel2;
                        function0 = function0;
                        $composer.updateRememberedValue(value$iv7);
                        obj9 = value$iv7;
                    } else {
                        obj9 = it$iv7;
                    }
                    Function0 function2 = (Function0) obj9;
                    boolean invalid$iv8 = $composer.changed($selectedId$delegate);
                    Object it$iv8 = $composer.rememberedValue();
                    if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel3 = profileViewModel;
                        Object value$iv8 = () -> {
                            return HomeContent$lambda$22$1$2$0$13$0(r0);
                        };
                        profileViewModel = profileViewModel3;
                        function0 = function0;
                        function2 = function2;
                        $composer.updateRememberedValue(value$iv8);
                        obj10 = value$iv8;
                    } else {
                        obj10 = it$iv8;
                    }
                    Function0 function3 = (Function0) obj10;
                    boolean invalid$iv9 = $composer.changedInstance($navigator);
                    Object it$iv9 = $composer.rememberedValue();
                    if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel4 = profileViewModel;
                        Object value$iv9 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$14$0(r0, v1);
                        };
                        profileViewModel = profileViewModel4;
                        function0 = function0;
                        function2 = function2;
                        function3 = function3;
                        $composer.updateRememberedValue(value$iv9);
                        obj11 = value$iv9;
                    } else {
                        obj11 = it$iv9;
                    }
                    Function1 function4 = (Function1) obj11;
                    boolean invalid$iv10 = $composer.changed($selectedId$delegate);
                    Object it$iv10 = $composer.rememberedValue();
                    if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel5 = profileViewModel;
                        Object value$iv10 = () -> {
                            return HomeContent$lambda$22$1$2$0$15$0(r0);
                        };
                        profileViewModel = profileViewModel5;
                        function0 = function0;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        $composer.updateRememberedValue(value$iv10);
                        obj12 = value$iv10;
                    } else {
                        obj12 = it$iv10;
                    }
                    Function0 function5 = (Function0) obj12;
                    boolean invalid$iv11 = $composer.changedInstance($navigator);
                    Object it$iv11 = $composer.rememberedValue();
                    if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel6 = profileViewModel;
                        Object value$iv11 = () -> {
                            return HomeContent$lambda$22$1$2$0$16$0(r0);
                        };
                        profileViewModel = profileViewModel6;
                        function0 = function0;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        $composer.updateRememberedValue(value$iv11);
                        obj13 = value$iv11;
                    } else {
                        obj13 = it$iv11;
                    }
                    Function0 function6 = (Function0) obj13;
                    boolean invalid$iv12 = $composer.changedInstance($navigator);
                    Object it$iv12 = $composer.rememberedValue();
                    if (invalid$iv12 || it$iv12 == Composer.Companion.getEmpty()) {
                        ProfileViewModel profileViewModel7 = profileViewModel;
                        Object value$iv12 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$17$0(r0, v1);
                        };
                        profileViewModel = profileViewModel7;
                        function0 = function0;
                        function2 = function2;
                        function3 = function3;
                        function4 = function4;
                        function5 = function5;
                        function6 = function6;
                        $composer.updateRememberedValue(value$iv12);
                        obj14 = value$iv12;
                    } else {
                        obj14 = it$iv12;
                    }
                    PlatformProfileScreen_desktopKt.ProfileScreen(profileViewModel, function0, function2, function3, function4, function5, function6, (Function1) obj14, $composer, ProfileViewModel.$stable, 0);
                    $composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                case "calendar":
                    $composer.startReplaceGroup(-507356432);
                    boolean invalid$iv13 = $composer.changedInstance($navigator);
                    Object it$iv13 = $composer.rememberedValue();
                    if (invalid$iv13 || it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv13 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$8$0(r0, v1);
                        };
                        $composer.updateRememberedValue(value$iv13);
                        obj21 = value$iv13;
                    } else {
                        obj21 = it$iv13;
                    }
                    Function1 function7 = (Function1) obj21;
                    boolean invalid$iv14 = $composer.changed($selectedId$delegate);
                    Object it$iv14 = $composer.rememberedValue();
                    if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = () -> {
                            return HomeContent$lambda$22$1$2$0$9$0(r0);
                        };
                        function7 = function7;
                        $composer.updateRememberedValue(value$iv14);
                        obj22 = value$iv14;
                    } else {
                        obj22 = it$iv14;
                    }
                    CalendarScreen_desktopKt.CalendarScreen(function7, (Function0) obj22, null, null, $composer, 0, 12);
                    $composer.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                case "home":
                    $composer.startReplaceGroup(-507410861);
                    boolean invalid$iv15 = $composer.changedInstance($navigator);
                    Object it$iv15 = $composer.rememberedValue();
                    if (invalid$iv15 || it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv15 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$0$0(r0, v1);
                        };
                        $composer.updateRememberedValue(value$iv15);
                        obj3 = value$iv15;
                    } else {
                        obj3 = it$iv15;
                    }
                    Function1 function8 = (Function1) obj3;
                    boolean invalid$iv16 = $composer.changedInstance($navigator);
                    Object it$iv16 = $composer.rememberedValue();
                    if (invalid$iv16 || it$iv16 == Composer.Companion.getEmpty()) {
                        Object value$iv16 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$1$0(r0, v1);
                        };
                        function8 = function8;
                        $composer.updateRememberedValue(value$iv16);
                        obj4 = value$iv16;
                    } else {
                        obj4 = it$iv16;
                    }
                    Function1 function9 = (Function1) obj4;
                    boolean invalid$iv17 = $composer.changedInstance($navigator);
                    Object it$iv17 = $composer.rememberedValue();
                    if (invalid$iv17 || it$iv17 == Composer.Companion.getEmpty()) {
                        Function1 function10 = function8;
                        Object value$iv17 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$2$0(r0, v1);
                        };
                        function8 = function10;
                        function9 = function9;
                        $composer.updateRememberedValue(value$iv17);
                        obj5 = value$iv17;
                    } else {
                        obj5 = it$iv17;
                    }
                    Function1 function11 = (Function1) obj5;
                    boolean invalid$iv18 = $composer.changedInstance($navigator);
                    Object it$iv18 = $composer.rememberedValue();
                    if (invalid$iv18 || it$iv18 == Composer.Companion.getEmpty()) {
                        Function1 function12 = function8;
                        Object value$iv18 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$3$0(r0, v1);
                        };
                        function8 = function12;
                        function9 = function9;
                        function11 = function11;
                        $composer.updateRememberedValue(value$iv18);
                        obj6 = value$iv18;
                    } else {
                        obj6 = it$iv18;
                    }
                    Function1 function13 = (Function1) obj6;
                    boolean invalid$iv19 = $composer.changedInstance($navigator);
                    Object it$iv19 = $composer.rememberedValue();
                    if (invalid$iv19 || it$iv19 == Composer.Companion.getEmpty()) {
                        Function1 function14 = function8;
                        Object value$iv19 = (v1) -> {
                            return HomeContent$lambda$22$1$2$0$4$0(r0, v1);
                        };
                        function8 = function14;
                        function9 = function9;
                        function11 = function11;
                        function13 = function13;
                        $composer.updateRememberedValue(value$iv19);
                        obj7 = value$iv19;
                    } else {
                        obj7 = it$iv19;
                    }
                    $composer.startReplaceGroup(1451341805);
                    $composer.endReplaceGroup();
                    HomeScreenKt.HomeScreen(function8, function9, function11, function13, (Function1) obj7, null, $composer, 0, 0);
                    $composer.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                case "downloads":
                    $composer.startReplaceGroup(1452921751);
                    ViewModelStoreOwner viewModelStoreOwner$iv2 = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv2 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv2 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv2);
                    Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer, 0);
                    DownloadsViewModel downloadsViewModel = (DownloadsViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(DownloadsViewModel.class), viewModelStoreOwner$iv2.getViewModelStore(), (String) null, extras$iv2, (Qualifier) null, scope$iv2, (Function0) null);
                    boolean invalid$iv20 = $composer.changed($selectedId$delegate);
                    Object it$iv20 = $composer.rememberedValue();
                    if (invalid$iv20 || it$iv20 == Composer.Companion.getEmpty()) {
                        Object value$iv20 = () -> {
                            return HomeContent$lambda$22$1$2$0$18$0(r0);
                        };
                        $composer.updateRememberedValue(value$iv20);
                        obj16 = value$iv20;
                    } else {
                        obj16 = it$iv20;
                    }
                    Function0 function15 = (Function0) obj16;
                    boolean invalid$iv21 = $composer.changedInstance($sessionManager) | $composer.changedInstance($navigator);
                    Object it$iv21 = $composer.rememberedValue();
                    if (invalid$iv21 || it$iv21 == Composer.Companion.getEmpty()) {
                        Object value$iv21 = (v2) -> {
                            return HomeContent$lambda$22$1$2$0$19$0(r0, r1, v2);
                        };
                        function15 = function15;
                        $composer.updateRememberedValue(value$iv21);
                        obj17 = value$iv21;
                    } else {
                        obj17 = it$iv21;
                    }
                    PlatformDownloadsScreen_desktopKt.DownloadsScreen(function15, (Function1) obj17, downloadsViewModel, $composer, DownloadsViewModel.$stable << 6, 0);
                    $composer.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                case "settings":
                    $composer.startReplaceGroup(1453305283);
                    ViewModelStoreOwner viewModelStoreOwner$iv3 = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, LocalViewModelStoreOwner.$stable);
                    if (viewModelStoreOwner$iv3 == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv3 = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv3);
                    Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer, 0);
                    SettingsViewModel settingsViewModel = (SettingsViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStoreOwner$iv3.getViewModelStore(), (String) null, extras$iv3, (Qualifier) null, scope$iv3, (Function0) null);
                    boolean invalid$iv22 = $composer.changed($selectedId$delegate);
                    Object it$iv22 = $composer.rememberedValue();
                    if (invalid$iv22 || it$iv22 == Composer.Companion.getEmpty()) {
                        Object value$iv22 = () -> {
                            return HomeContent$lambda$22$1$2$0$20$0(r0);
                        };
                        $composer.updateRememberedValue(value$iv22);
                        obj20 = value$iv22;
                    } else {
                        obj20 = it$iv22;
                    }
                    PlatformSettingsScreen_desktopKt.SettingsScreen((Function0) obj20, settingsViewModel, false, $composer, SettingsViewModel.$stable << 3, 4);
                    $composer.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                default:
                    $composer.startReplaceGroup(1453471009);
                    $composer.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$0$0(List $railItems, MutableState $railFocused$delegate, MutableState $selectedId$delegate, String id) {
        Object obj;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator it = $railItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (Intrinsics.areEqual(((RailItem) element$iv).getId(), id)) {
                obj = element$iv;
                break;
            }
        }
        RailItem p0 = (RailItem) obj;
        if (p0 != null) {
            HomeContent$chooseRailItem($railFocused$delegate, $selectedId$delegate, p0);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 568300799, startOffset = 9496, endOffset = 9603)
    @Composable
    private static final Unit HomeContent$lambda$22$1$1(HomeRefreshBus $refreshBus, ColumnScope $this$DesktopRail, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DesktopRail, "$this$DesktopRail");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(568300799, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent.<anonymous>.<anonymous>.<anonymous> (AppNavigation.desktop.kt:208)");
            }
            RailRefreshButton($refreshBus, $composer, HomeRefreshBus.$stable);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$0$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$1$0(AppNavigator $navigator, EpisodeWithAnime episodeWithAnime) {
        Intrinsics.checkNotNullParameter(episodeWithAnime, "episodeWithAnime");
        $navigator.navigateTo(new LanguageSelectionKey(episodeWithAnime.getEpisode().getAnimeId(), episodeWithAnime.getEpisode().getNumber()));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$2$0(AppNavigator $navigator, KeepWatchingItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getWaitingForNextEpisode()) {
            $navigator.navigateToAnime(item.getProgress().getAnimeId());
        } else {
            $navigator.navigateTo(new LanguageSelectionKey(item.getProgress().getAnimeId(), item.getResumeEpisodeNumber()));
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$3$0(AppNavigator $navigator, String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        $navigator.navigateTo(new AnimeListKey(category));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$4$0(AppNavigator $navigator, String genreSlug) {
        Intrinsics.checkNotNullParameter(genreSlug, "genreSlug");
        $navigator.navigateTo(new GenreResultsKey(genreSlug));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$5$0(AppNavigator $navigator) {
        $navigator.navigateToDebug();
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$6$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$7$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$8$0(AppNavigator $navigator, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        $navigator.navigateToAnime(anime.getId());
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$9$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue("explore");
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$10$0(AppNavigator $navigator, String genreSlug) {
        Intrinsics.checkNotNullParameter(genreSlug, "genreSlug");
        $navigator.navigateTo(new GenreResultsKey(genreSlug));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$11$0(AppNavigator $navigator) {
        $navigator.navigateTo(LoginKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$12$0(AppNavigator $navigator) {
        $navigator.navigateTo(RegisterKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$13$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue("settings");
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$14$0(AppNavigator $navigator, ProfileListType listType) {
        Intrinsics.checkNotNullParameter(listType, "listType");
        $navigator.navigateTo(new ProfileListKey(listType.name()));
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$15$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue("downloads");
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$16$0(AppNavigator $navigator) {
        $navigator.navigateTo(KawaiiPointsKey.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$17$0(AppNavigator $navigator, int animeId) {
        $navigator.navigateToAnime(animeId);
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$18$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue("home");
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$19$0(SessionManager $sessionManager, AppNavigator $navigator, DownloadedEpisode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        PlayerKey it = DownloadedPlaybackKt.downloadedPlaybackDestination(episode, $sessionManager.isPremium());
        if (it != null) {
            $navigator.navigateTo(it);
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeContent$lambda$22$1$2$0$20$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue("profile");
        return Unit.INSTANCE;
    }

    private static final boolean RailRefreshButton$lambda$0(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final Long RailRefreshButton$lambda$1(State<Long> state) {
        return (Long) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1308575426, startOffset = 13912, endOffset = 16914)
    @Composable
    private static final void RailRefreshButton(HomeRefreshBus bus, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        float f;
        Composer $composer2 = $composer.startRestartGroup(-1308575426);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(bus) : $composer2.changedInstance(bus) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1308575426, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RailRefreshButton (AppNavigation.desktop.kt:302)");
            }
            State refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State lastUpdated$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getLastUpdatedAt(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableLongState now$delegate = (MutableLongState) obj;
            Object it$iv2 = RailRefreshButton$lambda$1(lastUpdated$delegate);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AppNavigation_desktopKt$RailRefreshButton$1$1(now$delegate, null);
                it$iv2 = it$iv2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = objRememberedValue;
            }
            EffectsKt.LaunchedEffect(it$iv2, (Function2) obj2, $composer2, 0);
            if (RailRefreshButton$lambda$0(refreshing$delegate)) {
                $composer2.startReplaceGroup(1648075670);
                float fFloatValue = ((Number) InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("refreshSpin", $composer2, 6, 0), 0.0f, 360.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(900, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "refreshAngle", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0).getValue()).floatValue();
                $composer2.endReplaceGroup();
                f = fFloatValue;
            } else {
                $composer2.startReplaceGroup(1648403154);
                $composer2.endReplaceGroup();
                f = 0.0f;
            }
            float rotation = f;
            State tint$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(RailRefreshButton$lambda$0(refreshing$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), AnimationSpecKt.tween$default(250, 0, (Easing) null, 6, (Object) null), "refreshTint", (Function1) null, $composer2, 432, 8);
            ComposableSingletons$AppNavigation_desktopKt composableSingletons$AppNavigation_desktopKt = ComposableSingletons$AppNavigation_desktopKt.INSTANCE;
            Function2<Composer, Integer, Unit> function2 = ComposableSingletons$AppNavigation_desktopKt.lambda$499773145;
            float x$iv = Dp.constructor-impl(16.0f);
            float y$iv = Dp.constructor-impl(0.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            TooltipArea_desktopKt.TooltipArea(function2, (Modifier) null, 400, new TooltipPlacement.CursorPoint(DpOffset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), (Alignment) null, 0.0f, 6, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1219000797, true, (v6, v7) -> {
                return RailRefreshButton$lambda$8(r6, r7, r8, r9, r10, r11, v6, v7);
            }, $composer2, 54), $composer2, 24966 | (TooltipPlacement.CursorPoint.$stable << 9), 2);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return RailRefreshButton$lambda$9(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit RailRefreshButton$lambda$8$1$0(HomeRefreshBus $bus) {
        $bus.request();
        return Unit.INSTANCE;
    }

    private static final Unit RailRefreshButton$lambda$8$2$0$0$0(float $rotation, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setRotationZ($rotation);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 754354088, startOffset = 16936, endOffset = 18613)
    @Composable
    private static final void UpdateStatus(boolean refreshing, Long lastUpdated, long now, Composer $composer, int $changed) {
        Long lValueOf;
        long jColor;
        String str;
        String string;
        Composer $composer2 = $composer.startRestartGroup(754354088);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(refreshing) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(lastUpdated) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(now) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(754354088, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.UpdateStatus (AppNavigation.desktop.kt:382)");
            }
            if (lastUpdated != null) {
                long it = lastUpdated.longValue();
                lValueOf = Long.valueOf(RangesKt.coerceAtLeast((now - it) / 60000, 0L));
            } else {
                lValueOf = null;
            }
            Long minutes = lValueOf;
            if (refreshing) {
                jColor = ColorKt.Color(4284790262L);
            } else if (minutes == null) {
                jColor = ColorKt.Color(4285887861L);
            } else if (minutes.longValue() < 15) {
                jColor = ColorKt.Color(4283215696L);
            } else {
                jColor = minutes.longValue() < 180 ? ColorKt.Color(4294947584L) : ColorKt.Color(4293880832L);
            }
            State dot$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jColor, AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), "updateDot", (Function1) null, $composer2, 432, 8);
            if (refreshing) {
                str = "EN CURSO";
            } else {
                str = lastUpdated == null ? "PENDIENTE" : "AL DÍA";
            }
            String caption = str;
            if (refreshing) {
                string = "en curso";
            } else if (lastUpdated == null) {
                string = "—";
            } else {
                String strRemovePrefix = StringsKt.removePrefix(HomeRefreshBusKt.relativeUpdateLabel(lastUpdated, now), "Actualizado ");
                if (strRemovePrefix.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char it2 = strRemovePrefix.charAt(0);
                    String strValueOf = String.valueOf(it2);
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    StringBuilder sbAppend = sb.append((Object) lowerCase);
                    String strSubstring = strRemovePrefix.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    string = sbAppend.append(strSubstring).toString();
                } else {
                    string = strRemovePrefix;
                }
            }
            String value = string;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv = SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(70.0f), 1, (Object) null);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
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
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(5.0f));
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
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), RoundedCornerShapeKt.getCircleShape()), ((Color) dot$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), $composer2, 0);
            TextKt.Text-Nvy7gAk(caption, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(8), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(0.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 102261120, 24576, 245418);
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(value, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.88f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24576, 244650);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return UpdateStatus$lambda$4(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1898256359, startOffset = 18732, endOffset = 18943)
    @Composable
    public static final void RefreshShortcuts(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1898256359);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1898256359, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RefreshShortcuts (AppNavigation.desktop.kt:429)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("F5", null, 0.0f, $composer2, 6, 6);
            KeyCapKt.KeyCap(IS_MAC ? "⌘ R" : "Ctrl R", null, 0.0f, $composer2, 0, 6);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return RefreshShortcuts$lambda$1(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 615436177, startOffset = 5657, endOffset = 13849)
    @Composable
    public static final void HomeContent(AppNavigator navigator, Composer $composer, int $changed) {
        Object obj;
        boolean z;
        Object obj2;
        boolean z2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Composer $composer2 = $composer.startRestartGroup(615436177);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(navigator) : $composer2.changedInstance(navigator) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(615436177, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.HomeContent (AppNavigation.desktop.kt:119)");
            }
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            SessionManager sessionManager = (SessionManager) obj;
            if (((SessionState) FlowExtKt.collectAsStateWithLifecycle(sessionManager.getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue()) instanceof SessionState.LoggedIn) {
                $composer2.startReplaceGroup(-755984381);
                $composer2.endReplaceGroup();
                z = false;
            } else {
                $composer2.startReplaceGroup(-1271312622);
                CompositionLocal this_$iv = ChristmasGiftDialogKt.getLocalChristmasGiftActive();
                boolean z3 = !((Boolean) $composer2.consume(this_$iv)).booleanValue();
                $composer2.endReplaceGroup();
                z = z3;
            }
            if (z) {
                $composer2.startReplaceGroup(-755950121);
                DesktopLoginGate(navigator, $composer2, AppNavigator.$stable | (14 & $dirty));
                $composer2.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                        return HomeContent$lambda$1(r1, r2, v2, v3);
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-755894383);
            $composer2.endReplaceGroup();
            Object[] objArr = new Object[0];
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = AppNavigation_desktopKt::HomeContent$lambda$2$0;
                objArr = objArr;
                $composer2.updateRememberedValue(value$iv);
                obj2 = value$iv;
            } else {
                obj2 = it$iv;
            }
            MutableState selectedId$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) obj2, $composer2, 48);
            if (Intrinsics.areEqual(HomeContent$lambda$3(selectedId$delegate), "home")) {
                $composer2.startReplaceGroup(-1271304488);
                CompositionLocal this_$iv2 = AppNavigationKt.getLocalHomeChristmasGreetingEnabled();
                boolean zBooleanValue = ((Boolean) $composer2.consume(this_$iv2)).booleanValue();
                $composer2.endReplaceGroup();
                z2 = zBooleanValue;
            } else {
                $composer2.startReplaceGroup(-755732227);
                $composer2.endReplaceGroup();
                z2 = false;
            }
            ChristmasGreetingDialogKt.ChristmasGreetingHost(z2, $composer2, 0, 0);
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv2 = $composer2.rememberedValue();
            if (invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(HomeRefreshBus.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv2);
                obj3 = value$iv$iv2;
            } else {
                obj3 = it$iv$iv2;
            }
            HomeRefreshBus refreshBus = (HomeRefreshBus) obj3;
            ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, LocalViewModelStoreOwner.$stable);
            if (viewModelStoreOwner$iv == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner$iv);
            HomeViewModel homeViewModel = (HomeViewModel) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStoreOwner$iv.getViewModelStore(), (String) null, extras$iv, (Qualifier) null, KoinApplicationKt.currentKoinScope($composer2, 0), (Function0) null);
            State homeRefreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(homeViewModel.isRefreshing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State refreshOutcome$delegate = FlowExtKt.collectAsStateWithLifecycle(homeViewModel.getRefreshOutcome(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            HomeViewModel homeViewModel2 = homeViewModel;
            HomeRefreshBus homeRefreshBus = refreshBus;
            boolean invalid$iv = $composer2.changedInstance(refreshBus) | $composer2.changedInstance(homeViewModel);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AppNavigation_desktopKt$HomeContent$2$1(refreshBus, homeViewModel, null);
                homeViewModel2 = homeViewModel2;
                homeRefreshBus = homeRefreshBus;
                $composer2.updateRememberedValue(value$iv2);
                obj4 = value$iv2;
            } else {
                obj4 = it$iv2;
            }
            EffectsKt.LaunchedEffect(homeViewModel2, homeRefreshBus, (Function2) obj4, $composer2, HomeViewModel.$stable | (HomeRefreshBus.$stable << 3));
            Boolean boolValueOf = Boolean.valueOf(HomeContent$lambda$5(homeRefreshing$delegate));
            boolean invalid$iv2 = $composer2.changedInstance(refreshBus) | $composer2.changed(homeRefreshing$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new AppNavigation_desktopKt$HomeContent$3$1(refreshBus, homeRefreshing$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv3);
                obj5 = value$iv3;
            } else {
                obj5 = it$iv3;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj5, $composer2, 0);
            RefreshOutcome refreshOutcomeHomeContent$lambda$6 = HomeContent$lambda$6(refreshOutcome$delegate);
            boolean invalid$iv3 = $composer2.changed(refreshOutcome$delegate) | $composer2.changedInstance(refreshBus);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new AppNavigation_desktopKt$HomeContent$4$1(refreshBus, refreshOutcome$delegate, null);
                refreshOutcomeHomeContent$lambda$6 = refreshOutcomeHomeContent$lambda$6;
                $composer2.updateRememberedValue(value$iv4);
                obj6 = value$iv4;
            } else {
                obj6 = it$iv4;
            }
            EffectsKt.LaunchedEffect(refreshOutcomeHomeContent$lambda$6, (Function2) obj6, $composer2, RefreshOutcome.$stable);
            float refreshBlur = RefreshOverlayKt.rememberRefreshBlur(refreshBus, $composer2, HomeRefreshBus.$stable);
            Scope scope$iv3 = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv3 = $composer2.changed((Object) null) | $composer2.changed(scope$iv3);
            Object it$iv$iv3 = $composer2.rememberedValue();
            if (invalid$iv$iv3 || it$iv$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv$iv3 = Scope.get$default(scope$iv3, Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv3);
                obj7 = value$iv$iv3;
            } else {
                obj7 = it$iv$iv3;
            }
            State premium$delegate = FlowExtKt.collectAsStateWithLifecycle(((PremiumEntitlementAuthorizer) obj7).isPremium(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Scope scope$iv4 = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv4 = $composer2.changed((Object) null) | $composer2.changed(scope$iv4);
            Object it$iv$iv4 = $composer2.rememberedValue();
            if (invalid$iv$iv4 || it$iv$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv$iv4 = Scope.get$default(scope$iv4, Reflection.getOrCreateKotlinClass(DownloadRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv4);
                obj8 = value$iv$iv4;
            } else {
                obj8 = it$iv$iv4;
            }
            DownloadRepository downloadRepository = (DownloadRepository) obj8;
            boolean invalid$iv4 = $composer2.changed(downloadRepository);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = FlowKt.distinctUntilChanged(new AppNavigation_desktopKt$HomeContent$lambda$11$$inlined$map$1(downloadRepository.getAllDownloads(), DownloadActivity.INSTANCE));
                $composer2.updateRememberedValue(value$iv5);
                obj9 = value$iv5;
            } else {
                obj9 = it$iv5;
            }
            DownloadActivity.Companion companion = DownloadActivity.INSTANCE;
            DownloadActivity none = DownloadActivity.Companion.getNone();
            int i = DownloadActivity.$stable;
            State activity$delegate = FlowExtKt.collectAsStateWithLifecycle((Flow) obj9, none, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 14);
            $composer2.startReplaceGroup(-1271269725);
            Iterable $this$associateWith$iv = desktopItems;
            Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
            Map destination$iv$iv = result$iv;
            for (Object element$iv$iv : $this$associateWith$iv) {
                AppTab it = (AppTab) element$iv$iv;
                destination$iv$iv.put(element$iv$iv, StringResourcesKt.stringResource(it.getLabelResource(), $composer2, 0));
            }
            $composer2.endReplaceGroup();
            boolean invalid$iv5 = $composer2.changed(HomeContent$lambda$10(premium$delegate)) | $composer2.changed(HomeContent$lambda$12(activity$delegate)) | $composer2.changed(destination$iv$iv);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                RailItems railItems = RailItems.INSTANCE;
                Object value$iv6 = RailItems.build(desktopItems, (v1) -> {
                    return HomeContent$lambda$14$0(r1, v1);
                }, HomeContent$lambda$10(premium$delegate), HomeContent$lambda$12(activity$delegate));
                $composer2.updateRememberedValue(value$iv6);
                obj10 = value$iv6;
            } else {
                obj10 = it$iv6;
            }
            List railItems2 = (List) obj10;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj11 = value$iv7;
            } else {
                obj11 = it$iv7;
            }
            MutableState railFocused$delegate = (MutableState) obj11;
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv8);
                obj12 = value$iv8;
            } else {
                obj12 = it$iv8;
            }
            MutableIntState railIndex$delegate = (MutableIntState) obj12;
            boolean invalid$iv6 = $composer2.changedInstance(railItems2) | $composer2.changed(selectedId$delegate);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = () -> {
                    return HomeContent$lambda$21$0(r0, r1, r2, r3);
                };
                $composer2.updateRememberedValue(value$iv9);
                obj13 = value$iv9;
            } else {
                obj13 = it$iv9;
            }
            Function0 focusRail = (Function0) obj13;
            CompositionLocalKt.CompositionLocalProvider(RailFocusKt.getLocalFocusNavigationRail().provides(focusRail), ComposableLambdaKt.rememberComposableLambda(1886618321, true, (v9, v10) -> {
                return HomeContent$lambda$22(r3, r4, r5, r6, r7, r8, r9, r10, r11, v9, v10);
            }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v2, v3) -> {
                return HomeContent$lambda$23(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1219000797, startOffset = 15590, endOffset = 16912)
    @Composable
    private static final Unit RailRefreshButton$lambda$8(HomeRefreshBus $bus, State $refreshing$delegate, float $rotation, State $tint$delegate, State $lastUpdated$delegate, MutableLongState $now$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1219000797, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.RailRefreshButton.<anonymous> (AppNavigation.desktop.kt:347)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifierClip = ClipKt.clip(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f)));
            boolean z = !RailRefreshButton$lambda$0($refreshing$delegate);
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
            Modifier modifier = modifierClip;
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
            Indication indication = null;
            boolean z2 = z;
            String str = null;
            Role role = null;
            boolean invalid$iv = $composer.changedInstance($bus);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return RailRefreshButton$lambda$8$1$0(r0);
                };
                modifier = modifier;
                mutableInteractionSource2 = mutableInteractionSource2;
                indication = null;
                z2 = z2;
                str = null;
                role = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource2, indication, z2, str, role, (Function0) obj2, 24, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(8.0f));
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
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), RailRefreshButton$lambda$0($refreshing$delegate) ? 0.16f : 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
            ImageVector refresh = RefreshKt.getRefresh(Icons.Rounded.INSTANCE);
            long j = ((Color) $tint$delegate.getValue()).unbox-impl();
            Modifier modifier2 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f));
            boolean invalid$iv2 = $composer.changed($rotation);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return RailRefreshButton$lambda$8$2$0$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            IconKt.Icon-ww6aTOc(refresh, "Actualizar catálogo y cuenta", GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3), j, $composer, 48, 0);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            UpdateStatus(RailRefreshButton$lambda$0($refreshing$delegate), RailRefreshButton$lambda$1($lastUpdated$delegate), ((LongState) $now$delegate).getLongValue(), $composer, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            RefreshShortcuts($composer, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
