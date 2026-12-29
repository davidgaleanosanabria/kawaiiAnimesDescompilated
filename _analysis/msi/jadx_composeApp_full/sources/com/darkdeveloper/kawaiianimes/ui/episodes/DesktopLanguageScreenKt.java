package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import java.util.Comparator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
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
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: DesktopLanguageScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0087\u0001\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\"H\u0007b\u0002\b'b\f\b(\u0012\b\b)\u0012\u0004\b\b(*¢\u0006\u0002\u0010&\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u000e\u0010\n\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\"\u0016\u0010\u0017\u001a\u00020\u0013X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015¨\u0006+²\u0006\n\u0010,\u001a\u00020-X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020-X\u008a\u008e\u0002"}, d2 = {"TitleShadow", "Landroidx/compose/ui/graphics/Shadow;", "getTitleShadow", "()Landroidx/compose/ui/graphics/Shadow;", "TextShade", "getTextShade", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "PREWARM_DWELL_MS", "", "NO_TOP_FOCUS", "", "ENTRANCE_MS", "ENTRANCE_RISE_PX", "", "RESUME_BUCKET_MS", "RESUME_BANNER_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getRESUME_BANNER_HEIGHT", "()F", "F", "RESUME_BAR_WIDTH", "getRESUME_BAR_WIDTH", "DesktopLanguageScreen", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "onLanguageSelected", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onDownload", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "onSpendPoint", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "showBlockDialog", "", "pendingLanguage", "unlockFocus", "focusedIndex", "topFocus", "neighbourFocus", "appliedPreferredFocus"})
@SourceDebugExtension({"SMAP\nDesktopLanguageScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLanguageScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,337:1\n75#2:338\n1047#3,6:339\n1047#3,6:345\n1047#3,6:351\n1047#3,6:357\n1047#3,6:363\n1047#3,6:369\n1047#3,6:375\n1047#3,6:381\n1047#3,3:388\n1050#3,3:392\n1047#3,6:395\n1047#3,6:401\n1047#3,6:407\n1047#3,6:413\n1047#3,6:419\n1047#3,6:425\n1047#3,6:431\n1047#3,6:437\n1047#3,6:475\n1047#3,6:481\n1047#3,6:487\n1047#3,6:493\n1047#3,6:499\n1047#3,6:589\n1047#3,6:620\n1047#3,6:626\n1047#3,6:632\n1#4:387\n1227#5:391\n2208#5,3:576\n70#6:443\n67#6,9:444\n77#6:598\n81#7,6:453\n88#7,6:468\n81#7,6:516\n88#7,6:531\n81#7,6:554\n88#7,6:569\n96#7:581\n96#7:586\n96#7:597\n402#8,9:459\n411#8:474\n402#8,9:522\n411#8:537\n402#8,9:560\n411#8:575\n412#8,2:579\n412#8,2:584\n412#8,2:595\n142#9:505\n142#9:538\n142#9:539\n142#9:540\n142#9:541\n142#9:542\n142#9:583\n142#9:588\n142#9:646\n142#9:647\n142#9:648\n87#10:506\n84#10,9:507\n94#10:587\n99#11:543\n95#11,10:544\n106#11:582\n85#12:599\n117#12,2:600\n85#12:602\n117#12,2:603\n85#12:617\n117#12,2:618\n78#13:605\n111#13,2:606\n78#13:608\n111#13,2:609\n78#13:611\n111#13,2:612\n78#13:614\n111#13,2:615\n30#14:638\n30#14:642\n53#15,3:639\n53#15,3:643\n*S KotlinDebug\n*F\n+ 1 DesktopLanguageScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt\n*L\n94#1:338\n95#1:339,6\n96#1:345,6\n100#1:351,6\n101#1:357,6\n102#1:363,6\n104#1:369,6\n105#1:375,6\n106#1:381,6\n113#1:388,3\n113#1:392,3\n116#1:395,6\n117#1:401,6\n128#1:407,6\n137#1:413,6\n148#1:419,6\n149#1:425,6\n166#1:431,6\n181#1:437,6\n242#1:475,6\n243#1:481,6\n244#1:487,6\n255#1:493,6\n260#1:499,6\n331#1:589,6\n307#1:620,6\n312#1:626,6\n313#1:632,6\n114#1:391\n299#1:576,3\n177#1:443\n177#1:444,9\n177#1:598\n177#1:453,6\n177#1:468,6\n257#1:516,6\n257#1:531,6\n298#1:554,6\n298#1:569,6\n298#1:581\n257#1:586\n177#1:597\n177#1:459,9\n177#1:474\n257#1:522,9\n257#1:537\n298#1:560,9\n298#1:575\n298#1:579,2\n257#1:584,2\n177#1:595,2\n264#1:505\n274#1:538\n286#1:539\n288#1:540\n290#1:541\n298#1:542\n319#1:583\n331#1:588\n67#1:646\n79#1:647\n81#1:648\n257#1:506\n257#1:507,9\n257#1:587\n298#1:543\n298#1:544,10\n298#1:582\n100#1:599\n100#1:600,2\n101#1:602\n101#1:603,2\n116#1:617\n116#1:618,2\n102#1:605\n102#1:606,2\n104#1:608\n104#1:609,2\n105#1:611\n105#1:612,2\n106#1:614\n106#1:615,2\n63#1:638\n65#1:642\n63#1:639,3\n65#1:643,3\n*E\n"})
public final class DesktopLanguageScreenKt {
    private static final Shadow TitleShadow;
    private static final Shadow TextShade;
    private static final RoundedCornerShape CardShape;
    private static long PREWARM_DWELL_MS = 600;
    private static int NO_TOP_FOCUS = -1;
    private static int ENTRANCE_MS = 450;
    private static float ENTRANCE_RISE_PX = 28.0f;
    private static long RESUME_BUCKET_MS = 30000;
    private static final float RESUME_BANNER_HEIGHT;
    private static final float RESUME_BAR_WIDTH;

    /* JADX INFO: compiled from: DesktopLanguageScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnlockAction.values().length];
            try {
                iArr[UnlockAction.SpendPoint.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnlockAction.OpenPoints.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UnlockAction.Dismiss.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit DesktopLanguageScreen$lambda$33(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, Function1 $onDownload, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, Function0 $onSpendPoint, int $$changed, Composer $composer, int $force) {
        DesktopLanguageScreen($state, $onLanguageSelected, $onDownload, $onBack, $onNavigateToAnime, $onNavigateToDownloads, $onSpendPoint, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static Shadow getTitleShadow() {
        return TitleShadow;
    }

    static {
        long j = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(4.0f);
        TitleShadow = new Shadow(j, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 26.0f, (DefaultConstructorMarker) null);
        long j2 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(2.0f);
        TextShade = new Shadow(j2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 14.0f, (DefaultConstructorMarker) null);
        CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f));
        RESUME_BANNER_HEIGHT = Dp.constructor-impl(46.0f);
        RESUME_BAR_WIDTH = Dp.constructor-impl(280.0f);
    }

    public static final Shadow getTextShade() {
        return TextShade;
    }

    public static final RoundedCornerShape getCardShape() {
        return CardShape;
    }

    public static final float getRESUME_BANNER_HEIGHT() {
        return RESUME_BANNER_HEIGHT;
    }

    public static final float getRESUME_BAR_WIDTH() {
        return RESUME_BAR_WIDTH;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1848459487, startOffset = 3587, endOffset = 15405)
    @Composable
    public static final void DesktopLanguageScreen(final LanguageSelectionViewModel.LanguageUiState state, Function1<? super AnimeLanguage, Unit> function1, Function1<? super AnimeLanguage, Unit> function2, final Function0<Unit> function0, final Function0<Unit> function3, final Function0<Unit> function4, Function0<Unit> function5, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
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
        Object obj23;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onLanguageSelected");
        Intrinsics.checkNotNullParameter(function2, "onDownload");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "onNavigateToAnime");
        Intrinsics.checkNotNullParameter(function4, "onNavigateToDownloads");
        Intrinsics.checkNotNullParameter(function5, "onSpendPoint");
        Composer $composer2 = $composer.startRestartGroup(1848459487);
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
        if ($composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1848459487, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreen (DesktopLanguageScreen.kt:92)");
            }
            CompositionLocal this_$iv = AppNavigatorKt.getLocalNavigator();
            AppNavigator navigator = (AppNavigator) $composer2.consume(this_$iv);
            boolean invalid$iv = $composer2.changedInstance(navigator) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state)));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return DesktopLanguageScreen$lambda$0$0(r0, r1, v2);
                };
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            final Function1 goToEpisode = (Function1) obj;
            boolean invalid$iv2 = (($dirty & 896) == 256) | (($dirty & 458752) == 131072);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return DesktopLanguageScreen$lambda$1$0(r0, r1, v2);
                };
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            final Function1 startDownload = (Function1) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            State state2 = (MutableState) obj3;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            MutableState pendingLanguage$delegate = (MutableState) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            final MutableIntState unlockFocus$delegate = (MutableIntState) obj5;
            final boolean unlockOpen = ((Boolean) state2.getValue()).booleanValue() && state.getCanSpendPoints();
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            final MutableIntState focusedIndex$delegate = (MutableIntState) obj6;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotIntStateKt.mutableIntStateOf(-1);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            final MutableIntState topFocus$delegate = (MutableIntState) obj7;
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotIntStateKt.mutableIntStateOf(-1);
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            final MutableIntState neighbourFocus$delegate = (MutableIntState) obj8;
            final List neighbourTargets = CollectionsKt.listOfNotNull(new Integer[]{state.getPreviousEpisode(), state.getNextEpisode()});
            Function0[] function0Arr = new Function0[3];
            function0Arr[0] = function0;
            function0Arr[1] = function3;
            function0Arr[2] = state.isPremium() ? function4 : null;
            final List topActions = CollectionsKt.listOfNotNull(function0Arr);
            boolean invalid$iv3 = $composer2.changed(state.getAvailableLanguages()) | $composer2.changed(state.getDownloadedLanguages());
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = CollectionsKt.sortedWith(CollectionsKt.distinct(CollectionsKt.plus(state.getAvailableLanguages(), state.getDownloadedLanguages())), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt$DesktopLanguageScreen$lambda$21$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        AnimeLanguage it = (AnimeLanguage) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((AnimeLanguage) t).ordinal()), Integer.valueOf(it.ordinal()));
                    }
                });
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv9;
            }
            final List languages = (List) obj9;
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv10;
            }
            MutableState appliedPreferredFocus$delegate = (MutableState) obj10;
            List list = languages;
            AnimeLanguage preferredLanguage = state.getPreferredLanguage();
            boolean invalid$iv4 = $composer2.changedInstance(languages) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state)));
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (Function2) new DesktopLanguageScreenKt$DesktopLanguageScreen$1$1(languages, state, appliedPreferredFocus$delegate, focusedIndex$delegate, null);
                list = list;
                preferredLanguage = preferredLanguage;
                $composer2.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv11;
            }
            EffectsKt.LaunchedEffect(list, preferredLanguage, (Function2) obj11, $composer2, 0);
            long pageColor = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU();
            boolean invalid$iv5 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | (($dirty & 112) == 32);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (v4) -> {
                    return DesktopLanguageScreen$lambda$26$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv12;
            }
            final Function1 requestPlay = (Function1) obj12;
            Boolean boolValueOf = Boolean.valueOf(state.getCanPlayWithoutPoints());
            Boolean boolValueOf2 = Boolean.valueOf(state.getCanSpendPoints());
            boolean invalid$iv6 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | (($dirty & 112) == 32);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = (Function2) new DesktopLanguageScreenKt$DesktopLanguageScreen$2$1(state, function1, pendingLanguage$delegate, state2, null);
                boolValueOf = boolValueOf;
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv13;
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) obj13, $composer2, 0);
            Boolean boolValueOf3 = Boolean.valueOf(unlockOpen);
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = (Function2) new DesktopLanguageScreenKt$DesktopLanguageScreen$3$1(unlockFocus$delegate, null);
                boolValueOf3 = boolValueOf3;
                $composer2.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv14;
            }
            EffectsKt.LaunchedEffect(boolValueOf3, (Function2) obj14, $composer2, 0);
            boolean invalid$iv7 = (($dirty & 3670016) == 1048576) | $composer2.changedInstance(navigator);
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = (v4) -> {
                    return DesktopLanguageScreen$lambda$29$0(r0, r1, r2, r3, v4);
                };
                $composer2.updateRememberedValue(value$iv15);
                obj15 = value$iv15;
            } else {
                obj15 = it$iv15;
            }
            final Function1 performUnlock = (Function1) obj15;
            boolean invalid$iv8 = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | $composer2.changed(performUnlock);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt$DesktopLanguageScreen$handleUnlockKey$1$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1171invokeZmokQxo(Object event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        UnlockLogic unlockLogic = UnlockLogic.INSTANCE;
                        List<UnlockAction> listActions = UnlockLogic.actions(state.getPointKawaii());
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                                if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                    UnlockAction unlockAction = (UnlockAction) CollectionsKt.getOrNull(listActions, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate));
                                    if (unlockAction != null) {
                                        performUnlock.invoke(unlockAction);
                                    }
                                } else if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                    performUnlock.invoke(UnlockAction.Dismiss);
                                }
                            } else {
                                MutableIntState mutableIntState = unlockFocus$delegate;
                                UnlockLogic unlockLogic2 = UnlockLogic.INSTANCE;
                                mutableIntState.setIntValue(UnlockLogic.step(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate), 1, listActions.size()));
                            }
                        } else {
                            MutableIntState mutableIntState2 = unlockFocus$delegate;
                            UnlockLogic unlockLogic3 = UnlockLogic.INSTANCE;
                            mutableIntState2.setIntValue(UnlockLogic.step(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate), -1, listActions.size()));
                        }
                        return Boolean.TRUE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        Object obj24 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj24, "event");
                        UnlockLogic unlockLogic = UnlockLogic.INSTANCE;
                        List<UnlockAction> listActions = UnlockLogic.actions(state.getPointKawaii());
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj24);
                        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                                if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                    UnlockAction unlockAction = (UnlockAction) CollectionsKt.getOrNull(listActions, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate));
                                    if (unlockAction != null) {
                                        performUnlock.invoke(unlockAction);
                                    }
                                } else if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                    performUnlock.invoke(UnlockAction.Dismiss);
                                }
                            } else {
                                MutableIntState mutableIntState = unlockFocus$delegate;
                                UnlockLogic unlockLogic2 = UnlockLogic.INSTANCE;
                                mutableIntState.setIntValue(UnlockLogic.step(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate), 1, listActions.size()));
                            }
                        } else {
                            MutableIntState mutableIntState2 = unlockFocus$delegate;
                            UnlockLogic unlockLogic3 = UnlockLogic.INSTANCE;
                            mutableIntState2.setIntValue(UnlockLogic.step(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate), -1, listActions.size()));
                        }
                        return Boolean.TRUE;
                    }
                };
                $composer2.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = it$iv16;
            }
            final Function1 handleUnlockKey = (Function1) obj16;
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), pageColor, (Shape) null, 2, (Object) null);
            boolean invalid$iv9 = $composer2.changed(unlockOpen) | $composer2.changed(handleUnlockKey) | $composer2.changedInstance(languages) | $composer2.changed(neighbourTargets) | $composer2.changed(topActions) | $composer2.changed(goToEpisode) | $composer2.changed(requestPlay) | (($dirty & 57344) == 16384) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | (($dirty & 458752) == 131072) | $composer2.changed(startDownload) | (($dirty & 7168) == 2048);
            Object it$iv17 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt$DesktopLanguageScreen$4$1
                    /* JADX WARN: Code duplicated, block: B:125:0x036d  */
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m1170invokeZmokQxo(Object event) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (unlockOpen) {
                            return (Boolean) handleUnlockKey.invoke(KeyEvent.box-impl(event));
                        }
                        AnimeLanguage current = (AnimeLanguage) CollectionsKt.getOrNull(languages, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate));
                        boolean inTopBar = DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) != -1;
                        boolean inNeighbours = DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) != -1;
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                            if (!inNeighbours) {
                                if (!inTopBar) {
                                    topFocus$delegate.setIntValue(0);
                                }
                            } else {
                                neighbourFocus$delegate.setIntValue(-1);
                            }
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                            if (!inTopBar) {
                                if (!inNeighbours) {
                                    if (!neighbourTargets.isEmpty()) {
                                        neighbourFocus$delegate.setIntValue(0);
                                    }
                                }
                            } else {
                                topFocus$delegate.setIntValue(-1);
                            }
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            if (!inTopBar) {
                                if (!inNeighbours) {
                                    focusedIndex$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate) - 1, 0));
                                } else {
                                    neighbourFocus$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) - 1, 0));
                                }
                            } else {
                                topFocus$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) - 1, 0));
                            }
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                            if (!inTopBar) {
                                if (!inNeighbours) {
                                    focusedIndex$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate) + 1, RangesKt.coerceAtLeast(languages.size() - 1, 0)));
                                } else {
                                    neighbourFocus$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) + 1, CollectionsKt.getLastIndex(neighbourTargets)));
                                }
                            } else {
                                topFocus$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) + 1, CollectionsKt.getLastIndex(topActions)));
                            }
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            if (inTopBar) {
                                Function0 function6 = (Function0) CollectionsKt.getOrNull(topActions, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate));
                                if (function6 != null) {
                                    function6.invoke();
                                }
                            } else if (inNeighbours) {
                                Integer num = (Integer) CollectionsKt.getOrNull(neighbourTargets, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate));
                                if (num != null) {
                                    goToEpisode.invoke(num);
                                }
                            } else if (current != null) {
                                requestPlay.invoke(current);
                            }
                            z = inTopBar || inNeighbours || current != null;
                        } else if (Key.equals-impl0(j, Key.Companion.getA-EK5gGoQ())) {
                            function3.invoke();
                            z = true;
                        } else if (Key.equals-impl0(j, Key.Companion.getM-EK5gGoQ())) {
                            if (state.isPremium()) {
                                function4.invoke();
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (Key.equals-impl0(j, Key.Companion.getD-EK5gGoQ())) {
                            if (current == null) {
                                z = false;
                            } else {
                                AnimeLanguage animeLanguage = state.isPremium() ? current : null;
                                if (animeLanguage != null) {
                                    AnimeLanguage it = animeLanguage;
                                    startDownload.invoke(it);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        } else if (Key.equals-impl0(j, Key.Companion.getP-EK5gGoQ())) {
                            Integer previousEpisode = state.getPreviousEpisode();
                            if (previousEpisode != null) {
                                Function1<Integer, Unit> function7 = goToEpisode;
                                int it2 = previousEpisode.intValue();
                                function7.invoke(Integer.valueOf(it2));
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (Key.equals-impl0(j, Key.Companion.getN-EK5gGoQ())) {
                            Integer nextEpisode = state.getNextEpisode();
                            if (nextEpisode != null) {
                                Function1<Integer, Unit> function8 = goToEpisode;
                                int it3 = nextEpisode.intValue();
                                function8.invoke(Integer.valueOf(it3));
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                            function0.invoke();
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }

                    /* JADX WARN: Code duplicated, block: B:123:0x037a  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z;
                        Object obj24 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj24, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj24), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            z = false;
                        } else {
                            if (unlockOpen) {
                                return (Boolean) handleUnlockKey.invoke(KeyEvent.box-impl(obj24));
                            }
                            AnimeLanguage animeLanguage = (AnimeLanguage) CollectionsKt.getOrNull(languages, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate));
                            boolean z2 = DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) != -1;
                            boolean z3 = DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) != -1;
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj24);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                if (z3) {
                                    neighbourFocus$delegate.setIntValue(-1);
                                } else if (!z2) {
                                    topFocus$delegate.setIntValue(0);
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                if (z2) {
                                    topFocus$delegate.setIntValue(-1);
                                } else if (!z3) {
                                    if (!neighbourTargets.isEmpty()) {
                                        neighbourFocus$delegate.setIntValue(0);
                                    }
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                if (z2) {
                                    topFocus$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) - 1, 0));
                                } else if (z3) {
                                    neighbourFocus$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) - 1, 0));
                                } else {
                                    focusedIndex$delegate.setIntValue(RangesKt.coerceAtLeast(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate) - 1, 0));
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                                if (z2) {
                                    topFocus$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) + 1, CollectionsKt.getLastIndex(topActions)));
                                } else if (z3) {
                                    neighbourFocus$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) + 1, CollectionsKt.getLastIndex(neighbourTargets)));
                                } else {
                                    focusedIndex$delegate.setIntValue(RangesKt.coerceAtMost(DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate) + 1, RangesKt.coerceAtLeast(languages.size() - 1, 0)));
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                                if (z2) {
                                    Function0 function6 = (Function0) CollectionsKt.getOrNull(topActions, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate));
                                    if (function6 != null) {
                                        function6.invoke();
                                    }
                                } else if (z3) {
                                    Integer num = (Integer) CollectionsKt.getOrNull(neighbourTargets, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate));
                                    if (num != null) {
                                        goToEpisode.invoke(num);
                                    }
                                } else if (animeLanguage != null) {
                                    requestPlay.invoke(animeLanguage);
                                }
                                z = z2 || z3 || animeLanguage != null;
                            } else if (Key.equals-impl0(j, Key.Companion.getA-EK5gGoQ())) {
                                function3.invoke();
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getM-EK5gGoQ())) {
                                if (state.isPremium()) {
                                    function4.invoke();
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (Key.equals-impl0(j, Key.Companion.getD-EK5gGoQ())) {
                                if (animeLanguage == null) {
                                    z = false;
                                } else {
                                    AnimeLanguage animeLanguage2 = state.isPremium() ? animeLanguage : null;
                                    if (animeLanguage2 != null) {
                                        startDownload.invoke(animeLanguage2);
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                }
                            } else if (Key.equals-impl0(j, Key.Companion.getP-EK5gGoQ())) {
                                Integer previousEpisode = state.getPreviousEpisode();
                                if (previousEpisode != null) {
                                    goToEpisode.invoke(Integer.valueOf(previousEpisode.intValue()));
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (Key.equals-impl0(j, Key.Companion.getN-EK5gGoQ())) {
                                Integer nextEpisode = state.getNextEpisode();
                                if (nextEpisode != null) {
                                    goToEpisode.invoke(Integer.valueOf(nextEpisode.intValue()));
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                                function0.invoke();
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv17);
                obj17 = value$iv17;
            } else {
                obj17 = it$iv17;
            }
            Modifier modifier$iv = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj17), null, false, $composer2, 0, 3);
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
            BoxScope $this$DesktopLanguageScreen_u24lambda_u2432 = BoxScopeInstance.INSTANCE;
            Object it$iv18 = $composer2.rememberedValue();
            if (it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv18);
                obj18 = value$iv18;
            } else {
                obj18 = it$iv18;
            }
            Animatable entrance = (Animatable) obj18;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv10 = $composer2.changedInstance(entrance);
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv19 = (Function2) new DesktopLanguageScreenKt$DesktopLanguageScreen$5$1$1(entrance, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv19);
                obj19 = value$iv19;
            } else {
                obj19 = it$iv19;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj19, $composer2, 6);
            String animeBanner = state.getAnimeBanner();
            if (animeBanner == null) {
                animeBanner = state.getAnimePoster();
            }
            long j = pageColor;
            Modifier modifier2 = Modifier.Companion;
            boolean invalid$iv11 = $composer2.changedInstance(entrance);
            Object it$iv20 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv20 == Composer.Companion.getEmpty()) {
                String str = animeBanner;
                Object value$iv20 = (v1) -> {
                    return DesktopLanguageScreen$lambda$32$2$0(r0, v1);
                };
                animeBanner = str;
                j = j;
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv20);
                obj20 = value$iv20;
            } else {
                obj20 = it$iv20;
            }
            LanguageBackdropKt.m1190Backdrop3IgeMak(animeBanner, j, GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj20), $composer2, 0, 0);
            if (state.isLoading()) {
                $composer2.startReplaceGroup(-1998708766);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$DesktopLanguageScreen_u24lambda_u2432.align(Modifier.Companion, Alignment.Companion.getCenter()), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer2, 48, 60);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1998471182);
                boolean zIsPremium = state.isPremium();
                int iDesktopLanguageScreen$lambda$15 = DesktopLanguageScreen$lambda$15(topFocus$delegate);
                Function0<Unit> function6 = function0;
                Function0<Unit> function7 = function3;
                Function0<Unit> function8 = function4;
                Modifier modifierAlign = $this$DesktopLanguageScreen_u24lambda_u2432.align(Modifier.Companion, Alignment.Companion.getTopStart());
                boolean invalid$iv12 = $composer2.changedInstance(entrance);
                Object it$iv21 = $composer2.rememberedValue();
                if (invalid$iv12 || it$iv21 == Composer.Companion.getEmpty()) {
                    Object value$iv21 = (v1) -> {
                        return DesktopLanguageScreen$lambda$32$3$0(r0, v1);
                    };
                    zIsPremium = zIsPremium;
                    iDesktopLanguageScreen$lambda$15 = iDesktopLanguageScreen$lambda$15;
                    function6 = function6;
                    function7 = function7;
                    function8 = function8;
                    modifierAlign = modifierAlign;
                    $composer2.updateRememberedValue(value$iv21);
                    obj21 = value$iv21;
                } else {
                    obj21 = it$iv21;
                }
                LanguageChromeKt.TopBar(zIsPremium, iDesktopLanguageScreen$lambda$15, function6, function7, function8, GraphicsLayerModifierKt.graphicsLayer(modifierAlign, (Function1) obj21), $composer2, (896 & ($dirty >> 3)) | (7168 & ($dirty >> 3)) | (57344 & ($dirty >> 3)), 0);
                Modifier modifierAlign2 = $this$DesktopLanguageScreen_u24lambda_u2432.align(Modifier.Companion, Alignment.Companion.getCenter());
                boolean invalid$iv13 = $composer2.changedInstance(entrance);
                Object it$iv22 = $composer2.rememberedValue();
                if (invalid$iv13 || it$iv22 == Composer.Companion.getEmpty()) {
                    Object value$iv22 = (v1) -> {
                        return DesktopLanguageScreen$lambda$32$4$0(r0, v1);
                    };
                    modifierAlign2 = modifierAlign2;
                    $composer2.updateRememberedValue(value$iv22);
                    obj22 = value$iv22;
                } else {
                    obj22 = it$iv22;
                }
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(GraphicsLayerModifierKt.graphicsLayer(modifierAlign2, (Function1) obj22), Dp.constructor-impl(64.0f), 0.0f, Dp.constructor-impl(64.0f), Dp.constructor-impl(40.0f), 2, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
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
                TextKt.Text-Nvy7gAk("EPISODIO " + state.getEpisodeNumber(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(2), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 102236544, 0, 130746);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                String animeName = state.getAnimeName();
                if (animeName == null) {
                    animeName = "";
                }
                TextKt.Text-Nvy7gAk(animeName, SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(900.0f), 1, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getDisplaySmall(), 0L, TextUnitKt.getSp(48), FontWeight.Companion.getExtraBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TitleShadow, (DrawStyle) null, 0, 0, TextUnitKt.getSp(54), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (Object) null), $composer2, 432, 24576, 113656);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                LanguageControlsKt.ResumeBanner(state.getResumePositionMs(), state.getResumeDurationMs(), null, $composer2, 0, 4);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                if (languages.isEmpty()) {
                    $composer2.startReplaceGroup(-740637603);
                    TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, TextShade, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 384, 0, 131066);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-740320039);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20.0f));
                    Modifier modifier$iv3 = Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
                    $composer2.startReplaceGroup(2027897078);
                    List $this$forEachIndexed$iv = languages;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index = index$iv;
                        index$iv++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        AnimeLanguage language = (AnimeLanguage) item$iv;
                        CompositionLocalKt.CompositionLocalProvider(CardFocusKt.getLocalCardFocused().provides(Boolean.valueOf(index == DesktopLanguageScreen$lambda$12(focusedIndex$delegate) && DesktopLanguageScreen$lambda$15(topFocus$delegate) == -1 && DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) == -1)), ComposableLambdaKt.rememberComposableLambda(1243461986, true, (v8, v9) -> {
                            return DesktopLanguageScreen$lambda$32$5$0$0$0(r3, r4, r5, r6, r7, r8, r9, r10, v8, v9);
                        }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), $composer2, 6);
                LanguageChromeKt.EpisodeNeighbours(state.getPreviousEpisode(), state.getNextEpisode(), DesktopLanguageScreen$lambda$18(neighbourFocus$delegate), goToEpisode, null, $composer2, 0, 16);
                $composer2.endNode();
                boolean zIsPremium2 = state.isPremium();
                boolean z = state.getPreviousEpisode() != null;
                boolean z2 = state.getNextEpisode() != null;
                Modifier modifier3 = PaddingKt.padding-qDBjuR0$default($this$DesktopLanguageScreen_u24lambda_u2432.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(28.0f), 7, (Object) null);
                boolean invalid$iv14 = $composer2.changedInstance(entrance);
                Object it$iv23 = $composer2.rememberedValue();
                if (invalid$iv14 || it$iv23 == Composer.Companion.getEmpty()) {
                    Object value$iv23 = (v1) -> {
                        return DesktopLanguageScreen$lambda$32$6$0(r0, v1);
                    };
                    zIsPremium2 = zIsPremium2;
                    z = z;
                    z2 = z2;
                    modifier3 = modifier3;
                    $composer2.updateRememberedValue(value$iv23);
                    obj23 = value$iv23;
                } else {
                    obj23 = it$iv23;
                }
                LanguageChromeKt.ShortcutBar(zIsPremium2, z, z2, GraphicsLayerModifierKt.graphicsLayer(modifier3, (Function1) obj23), $composer2, 0, 0);
                $composer2.endReplaceGroup();
            }
            int iDesktopLanguageScreen$lambda$9 = DesktopLanguageScreen$lambda$9(unlockFocus$delegate);
            int i = LanguageSelectionViewModel.LanguageUiState.$stable;
            UnlockModalKt.UnlockModal(unlockOpen, state, iDesktopLanguageScreen$lambda$9, performUnlock, $composer2, 0 | (112 & ($dirty << 3)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DesktopLanguageScreen$lambda$33(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit DesktopLanguageScreen$lambda$0$0(AppNavigator $navigator, LanguageSelectionViewModel.LanguageUiState $state, int number) {
        $navigator.replaceTop(new LanguageSelectionKey($state.getAnimeId(), number));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$1$0(Function1 $onDownload, Function0 $onNavigateToDownloads, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        $onDownload.invoke(language);
        $onNavigateToDownloads.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopLanguageScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final AnimeLanguage DesktopLanguageScreen$lambda$6(MutableState<AnimeLanguage> mutableState) {
        return (AnimeLanguage) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopLanguageScreen$lambda$9(MutableIntState $unlockFocus$delegate) {
        return ((IntState) $unlockFocus$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopLanguageScreen$lambda$12(MutableIntState $focusedIndex$delegate) {
        return ((IntState) $focusedIndex$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopLanguageScreen$lambda$15(MutableIntState $topFocus$delegate) {
        return ((IntState) $topFocus$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopLanguageScreen$lambda$18(MutableIntState $neighbourFocus$delegate) {
        return ((IntState) $neighbourFocus$delegate).getIntValue();
    }

    private static final void DesktopLanguageScreen$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit DesktopLanguageScreen$lambda$26$0(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, MutableState $pendingLanguage$delegate, MutableState $showBlockDialog$delegate, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        if ($state.getCanPlayWithoutPoints()) {
            $onLanguageSelected.invoke(language);
        } else {
            $pendingLanguage$delegate.setValue(language);
            DesktopLanguageScreen$lambda$4($showBlockDialog$delegate, $state.getCanSpendPoints());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopLanguageScreen$lambda$29$0(Function0 $onSpendPoint, AppNavigator $navigator, MutableState $showBlockDialog$delegate, MutableState $pendingLanguage$delegate, UnlockAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1:
                DesktopLanguageScreen$lambda$4($showBlockDialog$delegate, false);
                $onSpendPoint.invoke();
                break;
            case 2:
                DesktopLanguageScreen$lambda$4($showBlockDialog$delegate, false);
                $pendingLanguage$delegate.setValue(null);
                $navigator.navigateTo(KawaiiPointsKey.INSTANCE);
                break;
            case 3:
                DesktopLanguageScreen$lambda$4($showBlockDialog$delegate, false);
                $pendingLanguage$delegate.setValue(null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$2$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$3$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$4$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY((1.0f - ((Number) $entrance.getValue()).floatValue()) * 28.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1243461986, startOffset = 13602, endOffset = 14573)
    @Composable
    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0(int $index, LanguageSelectionViewModel.LanguageUiState $state, AnimeLanguage $language, Function1 $requestPlay, Function1 $startDownload, MutableIntState $focusedIndex$delegate, MutableIntState $topFocus$delegate, MutableIntState $neighbourFocus$delegate, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1243461986, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopLanguageScreen.kt:300)");
            }
            boolean z = $index == DesktopLanguageScreen$lambda$12($focusedIndex$delegate) && DesktopLanguageScreen$lambda$15($topFocus$delegate) == -1 && DesktopLanguageScreen$lambda$18($neighbourFocus$delegate) == -1;
            boolean zIsPremium = $state.isPremium();
            boolean zContains = $state.getDownloadedLanguages().contains($language);
            boolean z2 = $language == $state.getPreferredLanguage();
            AnimeLanguage animeLanguage = $language;
            boolean z3 = z;
            boolean z4 = zIsPremium;
            boolean z5 = zContains;
            boolean invalid$iv = $composer.changed($index);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return DesktopLanguageScreen$lambda$32$5$0$0$0$0$0(r0, r1, r2, r3);
                };
                animeLanguage = animeLanguage;
                z3 = z3;
                z4 = z4;
                z5 = z5;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function0 = (Function0) obj;
            boolean invalid$iv2 = $composer.changed($requestPlay) | $composer.changed($language.ordinal());
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                AnimeLanguage animeLanguage2 = animeLanguage;
                Object value$iv2 = () -> {
                    return DesktopLanguageScreen$lambda$32$5$0$0$0$1$0(r0, r1);
                };
                animeLanguage = animeLanguage2;
                z3 = z3;
                z4 = z4;
                z5 = z5;
                function0 = function0;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function1 = (Function0) obj2;
            boolean invalid$iv3 = $composer.changed($startDownload) | $composer.changed($language.ordinal());
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                AnimeLanguage animeLanguage3 = animeLanguage;
                Object value$iv3 = () -> {
                    return DesktopLanguageScreen$lambda$32$5$0$0$0$2$0(r0, r1);
                };
                animeLanguage = animeLanguage3;
                z3 = z3;
                z4 = z4;
                z5 = z5;
                function0 = function0;
                function1 = function1;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            LanguageControlsKt.LanguageOption(animeLanguage, z3, z4, z5, function0, function1, (Function0) obj3, z2, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$0$0(int $index, MutableIntState $topFocus$delegate, MutableIntState $neighbourFocus$delegate, MutableIntState $focusedIndex$delegate) {
        $topFocus$delegate.setIntValue(-1);
        $neighbourFocus$delegate.setIntValue(-1);
        $focusedIndex$delegate.setIntValue($index);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$1$0(Function1 $requestPlay, AnimeLanguage $language) {
        $requestPlay.invoke($language);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$2$0(Function1 $startDownload, AnimeLanguage $language) {
        $startDownload.invoke($language);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLanguageScreen$lambda$32$6$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AnimeLanguage access$DesktopLanguageScreen$lambda$6(MutableState $pendingLanguage$delegate) {
        return (AnimeLanguage) ((State) $pendingLanguage$delegate).getValue();
    }
}
