package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.PlayCircleKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material.icons.filled.TimerKt;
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
import androidx.compose.material3.IconButtonColors;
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
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftDialogKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KawaiiPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001aG\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0007b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a=\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u001b\u001aa\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010#\u001a\u001f\u0010$\u001a\u00020\u0007H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010%\u001a\u001f\u0010&\u001a\u00020\u0007H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010%\u001aA\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0001H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0004\b.\u0010/\u001a\u001f\u00100\u001a\u00020\u0007H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010%\u001a7\u00101\u001a\u00020\u00072\u0006\u0010(\u001a\u00020)2\u0006\u00102\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u00103\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u00064²\u0006\n\u00105\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002"}, d2 = {"KawaiiGold", "Landroidx/compose/ui/graphics/Color;", "J", "KawaiiGoldDark", "KawaiiPurple", "KawaiiPink", "SharedKawaiiPointsScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "onBack", "Lkotlin/Function0;", "onWatchAd", "(Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SyncPointsButton", "isRefreshing", "", "enabled", "onClick", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PointsCounter", "points", "", "(ILandroidx/compose/runtime/Composer;I)V", "EarnPointSection", "canEarn", "isEarning", "cooldownSeconds", "isDailyLimitReached", "earnedToday", "dailyLimit", "(ZZIZLjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PremiumBanner", "(Landroidx/compose/runtime/Composer;I)V", "NoAdsSupportBanner", "InfoCard", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "description", "accentColor", "InfoCard-Bx497Mc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "HowToUseSection", "UsageRow", "label", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "showTutorial", "scale", ""})
@SourceDebugExtension({"SMAP\nKawaiiPointsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,678:1\n1047#2,6:679\n1047#2,6:685\n1047#2,6:691\n1047#2,6:733\n1047#2,6:739\n1047#2,6:827\n1047#2,6:868\n1047#2,6:957\n1047#2,6:963\n1047#2,6:1006\n70#3:697\n67#3,9:698\n77#3:732\n70#3:882\n68#3,8:883\n77#3:956\n70#3:1017\n68#3,8:1018\n77#3:1090\n81#4,6:707\n88#4,6:722\n96#4:731\n81#4,6:758\n88#4,6:773\n81#4,6:792\n88#4,6:807\n96#4:816\n96#4:820\n81#4,6:844\n88#4,6:859\n96#4:880\n81#4,6:891\n88#4,6:906\n81#4,6:924\n88#4,6:939\n96#4:951\n96#4:955\n81#4,6:979\n88#4,6:994\n96#4:1004\n81#4,6:1026\n88#4,6:1041\n81#4,6:1059\n88#4,6:1074\n96#4:1085\n96#4:1089\n81#4,6:1106\n88#4,6:1121\n96#4:1132\n81#4,6:1145\n88#4,6:1160\n96#4:1172\n81#4,6:1185\n88#4,6:1200\n96#4:1212\n402#5,9:713\n411#5,3:728\n402#5,9:764\n411#5:779\n402#5,9:798\n411#5,3:813\n412#5,2:818\n402#5,9:850\n411#5:865\n412#5,2:878\n402#5,9:897\n411#5:912\n402#5,9:930\n411#5:945\n412#5,2:949\n412#5,2:953\n402#5,9:985\n411#5:1000\n412#5,2:1002\n402#5,9:1032\n411#5:1047\n402#5,9:1065\n411#5:1080\n412#5,2:1083\n412#5,2:1087\n402#5,9:1112\n411#5:1127\n412#5,2:1130\n402#5,9:1151\n411#5:1166\n412#5,2:1170\n402#5,9:1191\n411#5:1206\n412#5,2:1210\n142#6:745\n142#6:746\n142#6:747\n142#6:748\n142#6:749\n142#6:750\n142#6:751\n142#6:780\n142#6:833\n142#6:866\n142#6:867\n142#6:874\n142#6:876\n142#6:877\n142#6:913\n142#6:946\n142#6:947\n142#6:948\n142#6:1001\n142#6:1012\n142#6:1013\n142#6:1014\n142#6:1015\n142#6:1016\n142#6:1081\n142#6:1082\n142#6:1091\n142#6:1092\n142#6:1093\n142#6:1094\n142#6:1095\n142#6:1128\n142#6:1129\n142#6:1134\n142#6:1167\n142#6:1168\n142#6:1169\n142#6:1174\n142#6:1207\n142#6:1208\n142#6:1209\n99#7,6:752\n106#7:821\n99#7:1096\n96#7,9:1097\n106#7:1133\n87#8:781\n83#8,10:782\n94#8:817\n87#8:834\n84#8,9:835\n94#8:881\n87#8:914\n84#8,9:915\n94#8:952\n87#8:969\n84#8,9:970\n94#8:1005\n87#8:1048\n83#8,10:1049\n94#8:1086\n87#8:1135\n84#8,9:1136\n94#8:1173\n87#8:1175\n84#8,9:1176\n94#8:1213\n85#9:822\n85#9:823\n117#9,2:824\n85#9:826\n75#10:875\n*S KotlinDebug\n*F\n+ 1 KawaiiPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt\n*L\n106#1:679,6\n107#1:685,6\n110#1:691,6\n253#1:733,6\n293#1:739,6\n131#1:827,6\n168#1:868,6\n278#1:957,6\n285#1:963,6\n311#1:1006,6\n117#1:697\n117#1:698,9\n117#1:732\n214#1:882\n214#1:883,8\n214#1:956\n381#1:1017\n381#1:1018,8\n381#1:1090\n117#1:707,6\n117#1:722,6\n117#1:731\n652#1:758,6\n652#1:773,6\n663#1:792,6\n663#1:807,6\n663#1:816\n652#1:820\n149#1:844,6\n149#1:859,6\n149#1:880\n214#1:891,6\n214#1:906,6\n220#1:924,6\n220#1:939,6\n220#1:951\n214#1:955\n263#1:979,6\n263#1:994,6\n263#1:1004\n381#1:1026,6\n381#1:1041,6\n396#1:1059,6\n396#1:1074,6\n396#1:1085\n381#1:1089\n504#1:1106,6\n504#1:1121,6\n504#1:1132\n441#1:1145,6\n441#1:1160,6\n441#1:1172\n577#1:1185,6\n577#1:1200,6\n577#1:1212\n117#1:713,9\n117#1:728,3\n652#1:764,9\n652#1:779\n663#1:798,9\n663#1:813,3\n652#1:818,2\n149#1:850,9\n149#1:865\n149#1:878,2\n214#1:897,9\n214#1:912\n220#1:930,9\n220#1:945\n220#1:949,2\n214#1:953,2\n263#1:985,9\n263#1:1000\n263#1:1002,2\n381#1:1032,9\n381#1:1047\n396#1:1065,9\n396#1:1080\n396#1:1083,2\n381#1:1087,2\n504#1:1112,9\n504#1:1127\n504#1:1130,2\n441#1:1151,9\n441#1:1166\n441#1:1170,2\n577#1:1191,9\n577#1:1206\n577#1:1210,2\n333#1:745\n334#1:746\n376#1:747\n436#1:748\n572#1:749\n613#1:750\n655#1:751\n661#1:780\n155#1:833\n158#1:866\n163#1:867\n171#1:874\n199#1:876\n204#1:877\n221#1:913\n225#1:946\n226#1:947\n229#1:948\n269#1:1001\n344#1:1012\n345#1:1013\n351#1:1014\n391#1:1015\n393#1:1016\n401#1:1081\n405#1:1082\n483#1:1091\n484#1:1092\n487#1:1093\n493#1:1094\n505#1:1095\n512#1:1128\n514#1:1129\n444#1:1134\n463#1:1167\n472#1:1168\n473#1:1169\n580#1:1174\n587#1:1207\n589#1:1208\n596#1:1209\n652#1:752,6\n652#1:821\n504#1:1096\n504#1:1097,9\n504#1:1133\n663#1:781\n663#1:782,10\n663#1:817\n149#1:834\n149#1:835,9\n149#1:881\n220#1:914\n220#1:915,9\n220#1:952\n263#1:969\n263#1:970,9\n263#1:1005\n396#1:1048\n396#1:1049,10\n396#1:1086\n441#1:1135\n441#1:1136,9\n441#1:1173\n577#1:1175\n577#1:1176,9\n577#1:1213\n105#1:822\n107#1:823\n107#1:824,2\n364#1:826\n177#1:875\n*E\n"})
public final class KawaiiPointsScreenKt {
    private static final long KawaiiGold = ColorKt.Color(4294951175L);
    private static final long KawaiiGoldDark = ColorKt.Color(4294938368L);
    private static final long KawaiiPurple = ColorKt.Color(4288423856L);
    private static final long KawaiiPink = 0;

    /* JADX INFO: compiled from: KawaiiPointsScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdLoadStage.values().length];
            try {
                iArr[AdLoadStage.CHECKING_CONNECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdLoadStage.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdLoadStage.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdLoadStage.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdLoadStage.SHOWING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PointsAdProblem.values().length];
            try {
                iArr2[PointsAdProblem.NO_INTERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PointsAdProblem.CONNECTION_BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PointsAdProblem.LOAD_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final Unit SyncPointsButton$lambda$1(boolean $isRefreshing, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        SyncPointsButton($isRefreshing, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PointsCounter$lambda$2(int $points, int $$changed, Composer $composer, int $force) {
        PointsCounter($points, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EarnPointSection$lambda$1(boolean $canEarn, boolean $isEarning, int $cooldownSeconds, boolean $isDailyLimitReached, Integer $earnedToday, Integer $dailyLimit, Function0 $onWatchAd, int $$changed, Composer $composer, int $force) {
        EarnPointSection($canEarn, $isEarning, $cooldownSeconds, $isDailyLimitReached, $earnedToday, $dailyLimit, $onWatchAd, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumBanner$lambda$0(int $$changed, Composer $composer, int $force) {
        PremiumBanner($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit NoAdsSupportBanner$lambda$0(int $$changed, Composer $composer, int $force) {
        NoAdsSupportBanner($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit InfoCard_Bx497Mc$lambda$1(ImageVector $icon, String $title, String $description, long $accentColor, int $$changed, Composer $composer, int $force) {
        m1575InfoCardBx497Mc($icon, $title, $description, $accentColor, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit HowToUseSection$lambda$0(int $$changed, Composer $composer, int $force) {
        HowToUseSection($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit UsageRow$lambda$1(ImageVector $icon, String $label, String $description, int $$changed, Composer $composer, int $force) {
        UsageRow($icon, $label, $description, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    static {
        ColorKt.Color(4293467747L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PointsUiState SharedKawaiiPointsScreen$lambda$0(State<PointsUiState> state) {
        return (PointsUiState) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0529  */
    /* JADX WARN: Code duplicated, block: B:105:0x0540  */
    /* JADX WARN: Code duplicated, block: B:108:0x0550  */
    /* JADX WARN: Code duplicated, block: B:111:0x0563 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:55:0x0178  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x022b  */
    /* JADX WARN: Code duplicated, block: B:68:0x023f  */
    /* JADX WARN: Code duplicated, block: B:69:0x024b  */
    /* JADX WARN: Code duplicated, block: B:74:0x031b  */
    /* JADX WARN: Code duplicated, block: B:78:0x037c  */
    /* JADX WARN: Code duplicated, block: B:79:0x038d  */
    /* JADX WARN: Code duplicated, block: B:85:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:91:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0482  */
    /* JADX WARN: Code duplicated, block: B:98:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:99:0x04e0  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2095065787, startOffset = 4642, endOffset = 14790)
    @Composable
    private static void SharedKawaiiPointsScreen(PointsViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State state$delegate;
        Object it$iv;
        Object obj;
        SnackbarHostState snackbarHostState;
        Object it$iv2;
        Object obj2;
        State state;
        String message;
        boolean z2;
        boolean invalid$iv;
        Object obj3;
        Function0 factory$iv$iv$iv;
        boolean z3;
        PointsAdProblem problem;
        boolean z4;
        boolean invalid$iv2;
        Object obj4;
        Object it$iv3;
        Object obj5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(2095065787);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function1) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2095065787, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen (KawaiiPointsScreen.kt:103)");
                }
                state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new SnackbarHostState();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                snackbarHostState = (SnackbarHostState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                state = (MutableState) obj2;
                message = SharedKawaiiPointsScreen$lambda$0(state$delegate).getMessage();
                boolean zChanged = $composer2.changed(state$delegate);
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChanged | z2;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (Function2) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(state$delegate, snackbarHostState, viewModel, null);
                    message = message;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv4;
                }
                EffectsKt.LaunchedEffect(message, (Function2) obj3, $composer2, 0);
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Function0<Unit> function2 = function1;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1118541691, true, (v2, v3) -> {
                    return SharedKawaiiPointsScreen$lambda$6$0(r3, r4, v2, v3);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1901501959, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$6$1(r5, v1, v2);
                }, $composer2, 54), (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(152511376, true, (v3, v4, v5) -> {
                    return SharedKawaiiPointsScreen$lambda$6$2(r11, r12, r13, v3, v4, v5);
                }, $composer2, 54), $composer2, 805309488, 437);
                if (!SharedKawaiiPointsScreen$lambda$0(state$delegate).isAdLoading() || SharedKawaiiPointsScreen$lambda$0(state$delegate).isEarning()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z3, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-457754727, true, (v1, v2, v3) -> {
                    return SharedKawaiiPointsScreen$lambda$6$3(r7, v1, v2, v3);
                }, $composer2, 54), $composer2, 200064, 18);
                $composer2.endNode();
                problem = SharedKawaiiPointsScreen$lambda$0(state$delegate).getAdProblem();
                if (problem == null) {
                    $composer2.startReplaceGroup(-353495637);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-353495636);
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z4;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (KFunction) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1(viewModel);
                        $composer2.updateRememberedValue(value$iv4);
                        obj4 = value$iv4;
                    } else {
                        obj4 = it$iv5;
                    }
                    Function0<Unit> function3 = function1;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-425876185, true, (v3, v4) -> {
                        return SharedKawaiiPointsScreen$lambda$7$1(r3, r4, r5, v3, v4);
                    }, $composer2, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2132005787, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$2(r5, v1, v2);
                    }, $composer2, 54);
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((KFunction) obj4, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, ComposableSingletons$KawaiiPointsScreenKt.f78lambda$837586940, ComposableLambdaKt.rememberComposableLambda(456831907, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$3(r7, v1, v2);
                    }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1751250754, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$4(r8, v1, v2);
                    }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1797168, 0, 16260);
                    $composer2.endReplaceGroup();
                }
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(-351774020);
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU();
                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU();
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = () -> {
                            return SharedKawaiiPointsScreen$lambda$8$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        obj5 = value$iv5;
                    } else {
                        obj5 = it$iv3;
                    }
                    Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(349842638, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$9(r3, v1, v2);
                    }, $composer2, 54);
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt2 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function4 = ComposableSingletons$KawaiiPointsScreenKt.lambda$1638613322;
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt3 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda3, (Modifier) null, (Function2) null, (Function2) null, function4, ComposableSingletons$KawaiiPointsScreenKt.lambda$887064169, (Shape) null, j, 0L, j2, j3, 0.0f, (DialogProperties) null, $composer2, 1769526, 0, 12956);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-349820121);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function5 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedKawaiiPointsScreen$lambda$10(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2095065787, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen (KawaiiPointsScreen.kt:103)");
            }
            state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv6 = new SnackbarHostState();
                $composer2.updateRememberedValue(value$iv6);
                obj = value$iv6;
            } else {
                obj = it$iv;
            }
            snackbarHostState = (SnackbarHostState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            } else {
                obj2 = it$iv2;
            }
            state = (MutableState) obj2;
            message = SharedKawaiiPointsScreen$lambda$0(state$delegate).getMessage();
            boolean zChanged2 = $composer2.changed(state$delegate);
            if (($dirty & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = zChanged2 | z2;
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv8 = (Function2) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(state$delegate, snackbarHostState, viewModel, null);
                message = message;
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            } else {
                Object value$iv9 = (Function2) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(state$delegate, snackbarHostState, viewModel, null);
                message = message;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            }
            EffectsKt.LaunchedEffect(message, (Function2) obj3, $composer2, 0);
            Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Function0<Unit> function6 = function1;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1118541691, true, (v2, v3) -> {
                return SharedKawaiiPointsScreen$lambda$6$0(r3, r4, v2, v3);
            }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1901501959, true, (v1, v2) -> {
                return SharedKawaiiPointsScreen$lambda$6$1(r5, v1, v2);
            }, $composer2, 54), (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(152511376, true, (v3, v4, v5) -> {
                return SharedKawaiiPointsScreen$lambda$6$2(r11, r12, r13, v3, v4, v5);
            }, $composer2, 54), $composer2, 805309488, 437);
            if (SharedKawaiiPointsScreen$lambda$0(state$delegate).isAdLoading()) {
                z3 = true;
            } else {
                z3 = true;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z3, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-457754727, true, (v1, v2, v3) -> {
                return SharedKawaiiPointsScreen$lambda$6$3(r7, v1, v2, v3);
            }, $composer2, 54), $composer2, 200064, 18);
            $composer2.endNode();
            problem = SharedKawaiiPointsScreen$lambda$0(state$delegate).getAdProblem();
            if (problem == null) {
                $composer2.startReplaceGroup(-353495637);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-353495636);
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv2 = z4;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv10 = (KFunction) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1(viewModel);
                    $composer2.updateRememberedValue(value$iv10);
                    obj4 = value$iv10;
                } else {
                    Object value$iv11 = (KFunction) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1(viewModel);
                    $composer2.updateRememberedValue(value$iv11);
                    obj4 = value$iv11;
                }
                Function0<Unit> function7 = function1;
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-425876185, true, (v3, v4) -> {
                    return SharedKawaiiPointsScreen$lambda$7$1(r3, r4, r5, v3, v4);
                }, $composer2, 54);
                Function2 function2RememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-2132005787, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$2(r5, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt4 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((KFunction) obj4, function2RememberComposableLambda4, (Modifier) null, function2RememberComposableLambda5, ComposableSingletons$KawaiiPointsScreenKt.f78lambda$837586940, ComposableLambdaKt.rememberComposableLambda(456831907, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$3(r7, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1751250754, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$4(r8, v1, v2);
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1797168, 0, 16260);
                $composer2.endReplaceGroup();
            }
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(-351774020);
                long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                long j5 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU();
                long j6 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU();
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv12 = () -> {
                        return SharedKawaiiPointsScreen$lambda$8$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    obj5 = value$iv12;
                } else {
                    obj5 = it$iv3;
                }
                Function2 function2RememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(349842638, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$9(r3, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt5 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function8 = ComposableSingletons$KawaiiPointsScreenKt.lambda$1638613322;
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt6 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda6, (Modifier) null, (Function2) null, (Function2) null, function8, ComposableSingletons$KawaiiPointsScreenKt.lambda$887064169, (Shape) null, j4, 0L, j5, j6, 0.0f, (DialogProperties) null, $composer2, 1769526, 0, 12956);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-349820121);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function9 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedKawaiiPointsScreen$lambda$10(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final void SharedKawaiiPointsScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1118541691, startOffset = 5243, endOffset = 6444)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$0(Function0 $onBack, MutableState $showTutorial$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1118541691, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:119)");
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$KawaiiPointsScreenKt.lambda$620901185, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1315020673, true, (v1, v2) -> {
                return SharedKawaiiPointsScreen$lambda$6$0$0(r4, v1, v2);
            }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(1648489590, true, (v1, v2, v3) -> {
                return SharedKawaiiPointsScreen$lambda$6$0$1(r5, v1, v2, v3);
            }, $composer, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(Color.Companion.getTransparent-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, $composer, 1600902, 34), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer, 3462, 434);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1315020673, startOffset = 5364, endOffset = 5694)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$0$0(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1315020673, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:122)");
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$KawaiiPointsScreenKt.lambda$733038241, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedKawaiiPointsScreen$lambda$6$0$1$0$0(MutableState $showTutorial$delegate) {
        SharedKawaiiPointsScreen$lambda$4($showTutorial$delegate, true);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1648489590, startOffset = 5726, endOffset = 6079)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$0$1(MutableState $showTutorial$delegate, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1648489590, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:130)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedKawaiiPointsScreen$lambda$6$0$1$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            IconButtonKt.IconButton((Function0) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$KawaiiPointsScreenKt.f77lambda$1982671724, $composer, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1901501959, startOffset = 6473, endOffset = 6508)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$1(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1901501959, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:145)");
            }
            SnackbarHostKt.SnackbarHost($snackbarHostState, (Modifier) null, (Function3) null, $composer, 6, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 152511376, startOffset = 6587, endOffset = 9032)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$2(PointsViewModel $viewModel, Function0 $onWatchAd, State $state$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(152511376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:148)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(KeyboardScrollKt.verticalScrollWithKeyboard(WindowInsetsPadding_skikoKt.navigationBarsPadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding)), false, null, false, $composer, 0, 7), Dp.constructor-impl(24.0f), 0.0f, 2, (Object) null);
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
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            PointsCounter(SharedKawaiiPointsScreen$lambda$0($state$delegate).getCurrentPoints(), $composer, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            boolean zIsRefreshingPoints = SharedKawaiiPointsScreen$lambda$0($state$delegate).isRefreshingPoints();
            boolean z = (SharedKawaiiPointsScreen$lambda$0($state$delegate).isRefreshingPoints() || SharedKawaiiPointsScreen$lambda$0($state$delegate).isEarning() || SharedKawaiiPointsScreen$lambda$0($state$delegate).isAdLoading()) ? false : true;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$2$3$1$1$1($viewModel);
                zIsRefreshingPoints = zIsRefreshingPoints;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SyncPointsButton(zIsRefreshingPoints, z, (KFunction) obj, $composer, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            $composer.startReplaceGroup(1594126548);
            if (!SharedKawaiiPointsScreen$lambda$0($state$delegate).isPremium()) {
                CompositionLocal this_$iv = ChristmasGiftDialogKt.getLocalChristmasGiftActive();
                if (!((Boolean) $composer.consume(this_$iv)).booleanValue()) {
                    if ($onWatchAd == null) {
                        $composer.startReplaceGroup(-2120628423);
                        NoAdsSupportBanner($composer, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-2121193274);
                        EarnPointSection((!SharedKawaiiPointsScreen$lambda$0($state$delegate).getCanEarnPoint() || SharedKawaiiPointsScreen$lambda$0($state$delegate).isEarning() || SharedKawaiiPointsScreen$lambda$0($state$delegate).isAdLoading()) ? false : true, SharedKawaiiPointsScreen$lambda$0($state$delegate).isEarning(), SharedKawaiiPointsScreen$lambda$0($state$delegate).getCooldownSeconds(), SharedKawaiiPointsScreen$lambda$0($state$delegate).isDailyLimitReached(), SharedKawaiiPointsScreen$lambda$0($state$delegate).getEarnedToday(), SharedKawaiiPointsScreen$lambda$0($state$delegate).getDailyLimit(), $onWatchAd, $composer, 0);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(-2121543636);
                    TextKt.Text-Nvy7gAk("Durante el regalo de Navidad, los anuncios para ganar puntos están en pausa.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 6, 0, 131066);
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(-2121697985);
                PremiumBanner($composer, 0);
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer, 6);
            HowToUseSection($composer, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -457754727, startOffset = 9334, endOffset = 11002)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$6$3(State $state$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-457754727, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:213)");
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f));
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
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), KawaiiGold, Dp.constructor-impl(4.0f), 0L, 0, 0.0f, $composer, 438, 56);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            if (!SharedKawaiiPointsScreen$lambda$0($state$delegate).isAdLoading() && SharedKawaiiPointsScreen$lambda$0($state$delegate).isEarning()) {
                str = "Guardando tu punto…";
            } else {
                AdLoadStage adLoadStage = SharedKawaiiPointsScreen$lambda$0($state$delegate).getAdLoadStage();
                switch (adLoadStage == null ? -1 : WhenMappings.$EnumSwitchMapping$0[adLoadStage.ordinal()]) {
                    case 1:
                        str = "Comprobando conexión de anuncios…";
                        break;
                    case 2:
                        str = "Cargando anuncio…";
                        break;
                    case 3:
                        str = "Anuncio listo. Esperando a que vuelvas a la app…";
                        break;
                    case 4:
                        str = "Abriendo anuncio…";
                        break;
                    case 5:
                        str = "Anuncio en curso…";
                        break;
                    default:
                        str = "Preparando la carga del anuncio…";
                        break;
                }
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyLarge(), $composer, 1573248, 0, 129978);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 456831907, startOffset = 11222, endOffset = 11542)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$7$3(PointsAdProblem $problem, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456831907, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:255)");
            }
            switch (WhenMappings.$EnumSwitchMapping$1[$problem.ordinal()]) {
                case 1:
                    str = "Sin conexión a internet";
                    break;
                case 2:
                    str = "La conexión de anuncios está bloqueada";
                    break;
                case 3:
                    str = "No se pudo cargar el anuncio";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1751250754, startOffset = 11563, endOffset = 12206)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$7$4(PointsAdProblem $problem, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1751250754, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:262)");
            }
            Modifier modifier$iv = KeyboardScrollKt.verticalScrollWithKeyboard(Modifier.Companion, false, null, false, $composer, 6, 7);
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
            if ($problem != PointsAdProblem.NO_INTERNET) {
                $composer.startReplaceGroup(107341482);
                if ($problem != PointsAdProblem.LOAD_FAILED) {
                    $composer.startReplaceGroup(107616886);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(107406427);
                    TextKt.Text-Nvy7gAk("Puede ser la red o que no haya anuncios disponibles. Si usas un bloqueador, revisa lo siguiente:", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
                    $composer.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk("1. Si usas AdAway u otro bloqueador, excluye Kawaii Animes del filtro o pausa el bloqueo.\n\n2. Si tu DNS privado filtra anuncios, cambia a uno sin filtrado. Después vuelve a Kawaii.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(107217575);
                TextKt.Text-Nvy7gAk("Activa el Wi-Fi o los datos móviles y pulsa Reintentar.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -425876185, startOffset = 12236, endOffset = 12543)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$7$1(Function0 $onWatchAd, PointsViewModel $viewModel, State $state$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-425876185, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:275)");
            }
            boolean z = SharedKawaiiPointsScreen$lambda$0($state$delegate).getCanEarnPoint() && $onWatchAd != null;
            boolean invalid$iv = $composer.changedInstance($viewModel) | $composer.changed($onWatchAd);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedKawaiiPointsScreen$lambda$7$1$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$KawaiiPointsScreenKt.lambda$1828058826, $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedKawaiiPointsScreen$lambda$7$1$0$0(PointsViewModel $viewModel, Function0 $onWatchAd) {
        $viewModel.dismissAdProblem();
        if ($onWatchAd != null) {
            $onWatchAd.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2132005787, startOffset = 12573, endOffset = 12673)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$7$2(PointsViewModel $viewModel, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2132005787, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:284)");
            }
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$3$1$1($viewModel);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            ButtonKt.TextButton((KFunction) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$KawaiiPointsScreenKt.lambda$121929224, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedKawaiiPointsScreen$lambda$8$0(MutableState $showTutorial$delegate) {
        SharedKawaiiPointsScreen$lambda$4($showTutorial$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SharedKawaiiPointsScreen$lambda$9$0$0(MutableState $showTutorial$delegate) {
        SharedKawaiiPointsScreen$lambda$4($showTutorial$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 349842638, startOffset = 14375, endOffset = 14563)
    @Composable
    private static final Unit SharedKawaiiPointsScreen$lambda$9(MutableState $showTutorial$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(349842638, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen.<anonymous> (KawaiiPointsScreen.kt:310)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedKawaiiPointsScreen$lambda$9$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$KawaiiPointsScreenKt.f79lambda$2090288655, $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1039447464, startOffset = 14812, endOffset = 15878)
    @Composable
    private static final void SyncPointsButton(boolean isRefreshing, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1039447464);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isRefreshing) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1039447464, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.SyncPointsButton (KawaiiPointsScreen.kt:326)");
            }
            ButtonKt.Button(function0, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(50.0f)), enabled, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(KawaiiPurple, Color.Companion.getWhite-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getGray-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 28086, 0), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1265417832, true, (v1, v2, v3) -> {
                return SyncPointsButton$lambda$0(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 805306416 | (14 & ($dirty >> 6)) | (896 & ($dirty << 3)), 480);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SyncPointsButton$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1265417832, startOffset = 15386, endOffset = 15876)
    @Composable
    private static final Unit SyncPointsButton$lambda$0(boolean $isRefreshing, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1265417832, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.SyncPointsButton.<anonymous> (KawaiiPointsScreen.kt:341)");
            }
            if ($isRefreshing) {
                $composer.startReplaceGroup(-1134629432);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1134455460);
                IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
                $composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($isRefreshing ? "Sincronizando..." : "Sincronizar puntos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -944171908, startOffset = 15970, endOffset = 17978)
    @Composable
    private static final void PointsCounter(int points, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-944171908);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(points) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-944171908, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.PointsCounter (KawaiiPointsScreen.kt:361)");
            }
            State scale$delegate = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("star_pulse", $composer2, 6, 0), 1.0f, 1.1f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1000, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "star_scale", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1168539978, true, (v2, v3, v4) -> {
                return PointsCounter$lambda$1(r7, r8, v2, v3, v4);
            }, $composer2, 54), $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return PointsCounter$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1890710362, startOffset = 18067, endOffset = 22681)
    @Composable
    private static final void EarnPointSection(boolean canEarn, boolean isEarning, int cooldownSeconds, boolean isDailyLimitReached, Integer earnedToday, Integer dailyLimit, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1890710362);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(canEarn) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isEarning) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(cooldownSeconds) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isDailyLimitReached) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(earnedToday) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(dailyLimit) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (!$composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1890710362, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.EarnPointSection (KawaiiPointsScreen.kt:432)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-59500904, true, (v7, v8, v9) -> {
                return EarnPointSection$lambda$0(r7, r8, r9, r10, r11, r12, r13, v7, v8, v9);
            }, $composer2, 54), $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return EarnPointSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -59500904, startOffset = 18489, endOffset = 22679)
    @Composable
    private static final Unit EarnPointSection$lambda$0(Integer $earnedToday, Integer $dailyLimit, Function0 $onWatchAd, boolean $canEarn, int $cooldownSeconds, boolean $isDailyLimitReached, boolean $isEarning, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59500904, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.EarnPointSection.<anonymous> (KawaiiPointsScreen.kt:440)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f));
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
            ColumnScope $this$EarnPointSection_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Puntos diarios conseguidos:", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 390, 0, 130042);
            TextKt.Text-Nvy7gAk(($earnedToday == null || $dailyLimit == null) ? "— / —" : $earnedToday + " / " + $dailyLimit, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2.0f), 0.0f, Dp.constructor-impl(8.0f), 5, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(28), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597872, 0, 261032);
            ButtonKt.Button($onWatchAd, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56.0f)), $canEarn, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(KawaiiGold, Color.Companion.getBlack-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getGray-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 28086, 0), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(82117118, true, (v2, v3, v4) -> {
                return EarnPointSection$lambda$0$0$0(r11, r12, v2, v3, v4);
            }, $composer, 54), $composer, 805306416, 480);
            AnimatedVisibilityKt.AnimatedVisibility($this$EarnPointSection_u24lambda_u240_u240, $cooldownSeconds > 0 || $isDailyLimitReached, (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1578636570, true, (v2, v3, v4) -> {
                return EarnPointSection$lambda$0$0$1(r8, r9, v2, v3, v4);
            }, $composer, 54), $composer, 1600518, 18);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 82117118, startOffset = 20045, endOffset = 20812)
    @Composable
    private static final Unit EarnPointSection$lambda$0$0$0(boolean $isEarning, boolean $isDailyLimitReached, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82117118, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.EarnPointSection.<anonymous>.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:480)");
            }
            if ($isEarning) {
                $composer.startReplaceGroup(-1780252639);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.Companion.getBlack-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk("Procesando...", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262078);
                $composer.endReplaceGroup();
            } else if ($isDailyLimitReached) {
                $composer.startReplaceGroup(-1779877601);
                TextKt.Text-Nvy7gAk("Límite diario alcanzado", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262078);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1779767551);
                IconKt.Icon-ww6aTOc(PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                TextKt.Text-Nvy7gAk("Ver anuncio (+1 punto)", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262078);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1578636570, startOffset = 21028, endOffset = 22663)
    @Composable
    private static final Unit EarnPointSection$lambda$0$0$1(boolean $isDailyLimitReached, int $cooldownSeconds, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578636570, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.EarnPointSection.<anonymous>.<anonymous>.<anonymous> (KawaiiPointsScreen.kt:503)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(16.0f), 0.0f, 0.0f, 13, (Object) null);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(TimerKt.getTimer(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(KawaiiGold, 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            if (!$isDailyLimitReached) {
                $composer.startReplaceGroup(-221015145);
                int minutes = $cooldownSeconds / 60;
                int secs = $cooldownSeconds % 60;
                String minStr = StringsKt.padStart(String.valueOf(minutes), 2, '0');
                String secStr = StringsKt.padStart(String.valueOf(secs), 2, '0');
                TextKt.Text-Nvy7gAk("Siguiente en " + minStr + ":" + secStr, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-221539634);
                int hours = $cooldownSeconds / 3600;
                int minutes2 = ($cooldownSeconds % 3600) / 60;
                TextKt.Text-Nvy7gAk("Límite superado. Espera " + (hours > 0 ? hours + "h " : "") + minutes2 + "m para restablecer", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 384, 0, 131066);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -870332261, startOffset = 22770, endOffset = 23021)
    @Composable
    private static final void PremiumBanner(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-870332261);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-870332261, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.PremiumBanner (KawaiiPointsScreen.kt:543)");
            }
            m1575InfoCardBx497Mc(StarsKt.getStars(Icons.INSTANCE.getDefault()), "¡Eres Premium!", "No necesitas puntos. Disfruta de todo el contenido sin anuncios ni bloqueos.", KawaiiPurple, $composer2, 3504);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return PremiumBanner$lambda$0(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1239446656, startOffset = 23043, endOffset = 23333)
    @Composable
    private static final void NoAdsSupportBanner(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1239446656);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1239446656, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.NoAdsSupportBanner (KawaiiPointsScreen.kt:553)");
            }
            m1575InfoCardBx497Mc(InfoKt.getInfo(Icons.INSTANCE.getDefault()), "Anuncios no disponibles", "Gana puntos desde tu móvil Android.\nTus puntos se sincronizan automáticamente en todas tus plataformas.", KawaiiGold, $composer2, 3504);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return NoAdsSupportBanner$lambda$0(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 149543157, startOffset = 23355, endOffset = 24609)
    @Composable
    /* JADX INFO: renamed from: InfoCard-Bx497Mc, reason: not valid java name */
    private static final void m1575InfoCardBx497Mc(ImageVector icon, String title, String description, long accentColor, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(149543157);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(description) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(accentColor) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(149543157, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.InfoCard (KawaiiPointsScreen.kt:568)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(accentColor, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24576, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1578900377, true, (v4, v5, v6) -> {
                return InfoCard_Bx497Mc$lambda$0(r7, r8, r9, r10, v4, v5, v6);
            }, $composer2, 54), $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return InfoCard_Bx497Mc$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1578900377, startOffset = 23682, endOffset = 24607)
    @Composable
    private static final Unit InfoCard_Bx497Mc$lambda$0(ImageVector $icon, long $accentColor, String $title, String $description, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578900377, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.InfoCard.<anonymous> (KawaiiPointsScreen.kt:576)");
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
            IconKt.Icon-ww6aTOc($icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), $accentColor, $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 1573248, 0, 131002);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk($description, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 384, 0, 130042);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 668042721, startOffset = 24698, endOffset = 25810)
    @Composable
    private static final void HowToUseSection(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(668042721);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(668042721, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.HowToUseSection (KawaiiPointsScreen.kt:609)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14);
            ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
            CardKt.Card(modifierFillMaxWidth$default, shape, cardColors, (CardElevation) null, (BorderStroke) null, ComposableSingletons$KawaiiPointsScreenKt.f80lambda$1757657261, $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return HowToUseSection$lambda$0(r1, v1, v2);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1738220721, startOffset = 25832, endOffset = 26699)
    @Composable
    public static final void UsageRow(ImageVector icon, String label, String description, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1738220721);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(description) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1738220721, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.points.UsageRow (KawaiiPointsScreen.kt:650)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.copy-wmQWz5c$default(KawaiiGold, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 3504 | (14 & $dirty), 0);
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), $composer2, 1573248 | (14 & ($dirty >> 3)), 0, 131002);
            TextKt.Text-Nvy7gAk(description, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 384 | (14 & ($dirty >> 6)), 0, 131066);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return UsageRow$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1168539978, startOffset = 16564, endOffset = 17976)
    @Composable
    private static final Unit PointsCounter$lambda$1(int $points, State $scale$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1168539978, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.PointsCounter.<anonymous> (KawaiiPointsScreen.kt:380)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(KawaiiGoldDark, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(KawaiiPurple, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f)), 0.0f, 4, (Object) null), 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv2 = Modifier.Companion;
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
            IconKt.Icon-ww6aTOc(StarsKt.getStars(Icons.INSTANCE.getDefault()), (String) null, ScaleKt.scale(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), ((Number) $scale$delegate.getValue()).floatValue()), KawaiiGold, $composer, 3120, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(String.valueOf($points), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(48), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            TextKt.Text-Nvy7gAk("Puntos Kawaii", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyLarge(), $composer, 390, 0, 131066);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x053e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0555  */
    /* JADX WARN: Code duplicated, block: B:108:0x0565  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x018d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x0240  */
    /* JADX WARN: Code duplicated, block: B:68:0x0254  */
    /* JADX WARN: Code duplicated, block: B:69:0x0260  */
    /* JADX WARN: Code duplicated, block: B:74:0x0330  */
    /* JADX WARN: Code duplicated, block: B:78:0x0391  */
    /* JADX WARN: Code duplicated, block: B:79:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:91:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x0497  */
    /* JADX WARN: Code duplicated, block: B:98:0x04de  */
    /* JADX WARN: Code duplicated, block: B:99:0x04f5  */
    private static final Unit SharedKawaiiPointsScreen$lambda$10(PointsViewModel $viewModel, Function0 $onBack, Function0 $onWatchAd, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State stateCollectAsStateWithLifecycle;
        Object objRememberedValue;
        Object obj;
        SnackbarHostState snackbarHostState;
        Object objRememberedValue2;
        Object obj2;
        State state;
        String message;
        boolean z2;
        boolean z3;
        Object obj3;
        Function0 constructor;
        boolean z4;
        PointsAdProblem adProblem;
        boolean z5;
        boolean z6;
        Object obj4;
        Object objRememberedValue3;
        Object obj5;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function0 function0 = $onWatchAd;
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(2095065787);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onBack) ? 32 : 16;
        }
        if (($$default & 4) == 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 4) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2095065787, i3, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen (KawaiiPointsScreen.kt:103)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    SnackbarHostState snackbarHostState2 = new SnackbarHostState();
                    composerStartRestartGroup.updateRememberedValue(snackbarHostState2);
                    obj = snackbarHostState2;
                } else {
                    obj = objRememberedValue;
                }
                snackbarHostState = (SnackbarHostState) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj2 = mutableStateMutableStateOf$default;
                } else {
                    obj2 = objRememberedValue2;
                }
                state = (MutableState) obj2;
                message = SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).getMessage();
                boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                if ((i3 & 14) != 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChanged | z2;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1 kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState, $viewModel, null);
                    message = message;
                    composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1);
                    obj3 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1;
                } else {
                    obj3 = objRememberedValue4;
                }
                EffectsKt.LaunchedEffect(message, (Function2) obj3, composerStartRestartGroup, 0);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
                Function0 function1 = function0;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1118541691, true, (v2, v3) -> {
                    return SharedKawaiiPointsScreen$lambda$6$0(r3, r4, v2, v3);
                }, composerStartRestartGroup, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1901501959, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$6$1(r5, v1, v2);
                }, composerStartRestartGroup, 54), (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(152511376, true, (v3, v4, v5) -> {
                    return SharedKawaiiPointsScreen$lambda$6$2(r11, r12, r13, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805309488, 437);
                if (!SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).isAdLoading() || SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).isEarning()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z4, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-457754727, true, (v1, v2, v3) -> {
                    return SharedKawaiiPointsScreen$lambda$6$3(r7, v1, v2, v3);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
                composerStartRestartGroup.endNode();
                adProblem = SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAdProblem();
                if (adProblem == null) {
                    composerStartRestartGroup.startReplaceGroup(-353495637);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-353495636);
                    if ((i3 & 14) != 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z6 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        KFunction kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1($viewModel);
                        composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1);
                        obj4 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1;
                    } else {
                        obj4 = objRememberedValue5;
                    }
                    Function0 function2 = function0;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-425876185, true, (v3, v4) -> {
                        return SharedKawaiiPointsScreen$lambda$7$1(r3, r4, r5, v3, v4);
                    }, composerStartRestartGroup, 54);
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2132005787, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$2(r5, v1, v2);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((KFunction) obj4, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, ComposableSingletons$KawaiiPointsScreenKt.f78lambda$837586940, ComposableLambdaKt.rememberComposableLambda(456831907, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$3(r7, v1, v2);
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1751250754, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$7$4(r8, v1, v2);
                    }, composerStartRestartGroup, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1797168, 0, 16260);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (((Boolean) state.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-351774020);
                    long j = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    long j2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurface-0d7_KjU();
                    long j3 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurfaceVariant-0d7_KjU();
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Function0 function3 = () -> {
                            return SharedKawaiiPointsScreen$lambda$8$0(r0);
                        };
                        composerStartRestartGroup.updateRememberedValue(function3);
                        obj5 = function3;
                    } else {
                        obj5 = objRememberedValue3;
                    }
                    Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(349842638, true, (v1, v2) -> {
                        return SharedKawaiiPointsScreen$lambda$9(r3, v1, v2);
                    }, composerStartRestartGroup, 54);
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt2 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function4 = ComposableSingletons$KawaiiPointsScreenKt.lambda$1638613322;
                    ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt3 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda3, (Modifier) null, (Function2) null, (Function2) null, function4, ComposableSingletons$KawaiiPointsScreenKt.lambda$887064169, (Shape) null, j, 0L, j2, j3, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1769526, 0, 12956);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-349820121);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0 function5 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedKawaiiPointsScreen$lambda$10(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 384;
        i3 = i | i2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 4) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2095065787, i3, -1, "com.darkdeveloper.kawaiianimes.ui.points.SharedKawaiiPointsScreen (KawaiiPointsScreen.kt:103)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                SnackbarHostState snackbarHostState3 = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(snackbarHostState3);
                obj = snackbarHostState3;
            } else {
                obj = objRememberedValue;
            }
            snackbarHostState = (SnackbarHostState) obj;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj2 = mutableStateMutableStateOf$default2;
            } else {
                obj2 = objRememberedValue2;
            }
            state = (MutableState) obj2;
            message = SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).getMessage();
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            if ((i3 & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            z3 = zChanged2 | z2;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1 kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$2 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState, $viewModel, null);
                message = message;
                composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$2);
                obj3 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$2;
            } else {
                KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1 kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$3 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState, $viewModel, null);
                message = message;
                composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$3);
                obj3 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$1$3;
            }
            EffectsKt.LaunchedEffect(message, (Function2) obj3, composerStartRestartGroup, 0);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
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
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Function0 function6 = function0;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1118541691, true, (v2, v3) -> {
                return SharedKawaiiPointsScreen$lambda$6$0(r3, r4, v2, v3);
            }, composerStartRestartGroup, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1901501959, true, (v1, v2) -> {
                return SharedKawaiiPointsScreen$lambda$6$1(r5, v1, v2);
            }, composerStartRestartGroup, 54), (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(152511376, true, (v3, v4, v5) -> {
                return SharedKawaiiPointsScreen$lambda$6$2(r11, r12, r13, v3, v4, v5);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805309488, 437);
            if (SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).isAdLoading()) {
                z4 = true;
            } else {
                z4 = true;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z4, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-457754727, true, (v1, v2, v3) -> {
                return SharedKawaiiPointsScreen$lambda$6$3(r7, v1, v2, v3);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
            composerStartRestartGroup.endNode();
            adProblem = SharedKawaiiPointsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAdProblem();
            if (adProblem == null) {
                composerStartRestartGroup.startReplaceGroup(-353495637);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-353495636);
                if ((i3 & 14) != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                z6 = z5;
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    KFunction kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$2 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$2);
                    obj4 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$2;
                } else {
                    KFunction kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$3 = new KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$1($viewModel);
                    composerStartRestartGroup.updateRememberedValue(kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$3);
                    obj4 = kawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$1$3;
                }
                Function0 function7 = function0;
                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-425876185, true, (v3, v4) -> {
                    return SharedKawaiiPointsScreen$lambda$7$1(r3, r4, r5, v3, v4);
                }, composerStartRestartGroup, 54);
                Function2 function2RememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-2132005787, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$2(r5, v1, v2);
                }, composerStartRestartGroup, 54);
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt4 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((KFunction) obj4, function2RememberComposableLambda4, (Modifier) null, function2RememberComposableLambda5, ComposableSingletons$KawaiiPointsScreenKt.f78lambda$837586940, ComposableLambdaKt.rememberComposableLambda(456831907, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$3(r7, v1, v2);
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1751250754, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$7$4(r8, v1, v2);
                }, composerStartRestartGroup, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1797168, 0, 16260);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (((Boolean) state.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(-351774020);
                long j4 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                long j5 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurface-0d7_KjU();
                long j6 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurfaceVariant-0d7_KjU();
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Function0 function8 = () -> {
                        return SharedKawaiiPointsScreen$lambda$8$0(r0);
                    };
                    composerStartRestartGroup.updateRememberedValue(function8);
                    obj5 = function8;
                } else {
                    obj5 = objRememberedValue3;
                }
                Function2 function2RememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(349842638, true, (v1, v2) -> {
                    return SharedKawaiiPointsScreen$lambda$9(r3, v1, v2);
                }, composerStartRestartGroup, 54);
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt5 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                Function2<Composer, Integer, Unit> function9 = ComposableSingletons$KawaiiPointsScreenKt.lambda$1638613322;
                ComposableSingletons$KawaiiPointsScreenKt composableSingletons$KawaiiPointsScreenKt6 = ComposableSingletons$KawaiiPointsScreenKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj5, function2RememberComposableLambda6, (Modifier) null, (Function2) null, (Function2) null, function9, ComposableSingletons$KawaiiPointsScreenKt.lambda$887064169, (Shape) null, j4, 0L, j5, j6, 0.0f, (DialogProperties) null, composerStartRestartGroup, 1769526, 0, 12956);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-349820121);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0 function10 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedKawaiiPointsScreen$lambda$10(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }
}
