/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.ProvidedValue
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
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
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
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageBackdropKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageChromeKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageControlsKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockAction;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockLogic;
import com.darkdeveloper.kawaiianimes.ui.episodes.UnlockModalKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0087\u0001\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\"H\u0007b\u0002\b'b\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u00a2\u0006\u0002\u0010&\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u000e\u0010\n\u001a\u00020\u000bX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\rX\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u000bX\u0080T\u00a2\u0006\u0002\n\u0000\"\u0016\u0010\u0012\u001a\u00020\u0013X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\"\u0016\u0010\u0017\u001a\u00020\u0013X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015\u00a8\u0006+\u00b2\u0006\n\u0010,\u001a\u00020-X\u008a\u008e\u0002\u00b2\u0006\f\u0010.\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002\u00b2\u0006\n\u0010/\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u00100\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u00101\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u00102\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u00103\u001a\u00020-X\u008a\u008e\u0002"}, d2={"TitleShadow", "Landroidx/compose/ui/graphics/Shadow;", "getTitleShadow", "()Landroidx/compose/ui/graphics/Shadow;", "TextShade", "getTextShade", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "PREWARM_DWELL_MS", "", "NO_TOP_FOCUS", "", "ENTRANCE_MS", "ENTRANCE_RISE_PX", "", "RESUME_BUCKET_MS", "RESUME_BANNER_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getRESUME_BANNER_HEIGHT", "()F", "F", "RESUME_BAR_WIDTH", "getRESUME_BAR_WIDTH", "DesktopLanguageScreen", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "onLanguageSelected", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "onDownload", "onBack", "Lkotlin/Function0;", "onNavigateToAnime", "onNavigateToDownloads", "onSpendPoint", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "showBlockDialog", "", "pendingLanguage", "unlockFocus", "focusedIndex", "topFocus", "neighbourFocus", "appliedPreferredFocus"})
@SourceDebugExtension(value={"SMAP\nDesktopLanguageScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLanguageScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,337:1\n75#2:338\n1047#3,6:339\n1047#3,6:345\n1047#3,6:351\n1047#3,6:357\n1047#3,6:363\n1047#3,6:369\n1047#3,6:375\n1047#3,6:381\n1047#3,3:388\n1050#3,3:392\n1047#3,6:395\n1047#3,6:401\n1047#3,6:407\n1047#3,6:413\n1047#3,6:419\n1047#3,6:425\n1047#3,6:431\n1047#3,6:437\n1047#3,6:475\n1047#3,6:481\n1047#3,6:487\n1047#3,6:493\n1047#3,6:499\n1047#3,6:589\n1047#3,6:620\n1047#3,6:626\n1047#3,6:632\n1#4:387\n1227#5:391\n2208#5,3:576\n70#6:443\n67#6,9:444\n77#6:598\n81#7,6:453\n88#7,6:468\n81#7,6:516\n88#7,6:531\n81#7,6:554\n88#7,6:569\n96#7:581\n96#7:586\n96#7:597\n402#8,9:459\n411#8:474\n402#8,9:522\n411#8:537\n402#8,9:560\n411#8:575\n412#8,2:579\n412#8,2:584\n412#8,2:595\n142#9:505\n142#9:538\n142#9:539\n142#9:540\n142#9:541\n142#9:542\n142#9:583\n142#9:588\n142#9:646\n142#9:647\n142#9:648\n87#10:506\n84#10,9:507\n94#10:587\n99#11:543\n95#11,10:544\n106#11:582\n85#12:599\n117#12,2:600\n85#12:602\n117#12,2:603\n85#12:617\n117#12,2:618\n78#13:605\n111#13,2:606\n78#13:608\n111#13,2:609\n78#13:611\n111#13,2:612\n78#13:614\n111#13,2:615\n30#14:638\n30#14:642\n53#15,3:639\n53#15,3:643\n*S KotlinDebug\n*F\n+ 1 DesktopLanguageScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/DesktopLanguageScreenKt\n*L\n94#1:338\n95#1:339,6\n96#1:345,6\n100#1:351,6\n101#1:357,6\n102#1:363,6\n104#1:369,6\n105#1:375,6\n106#1:381,6\n113#1:388,3\n113#1:392,3\n116#1:395,6\n117#1:401,6\n128#1:407,6\n137#1:413,6\n148#1:419,6\n149#1:425,6\n166#1:431,6\n181#1:437,6\n242#1:475,6\n243#1:481,6\n244#1:487,6\n255#1:493,6\n260#1:499,6\n331#1:589,6\n307#1:620,6\n312#1:626,6\n313#1:632,6\n114#1:391\n299#1:576,3\n177#1:443\n177#1:444,9\n177#1:598\n177#1:453,6\n177#1:468,6\n257#1:516,6\n257#1:531,6\n298#1:554,6\n298#1:569,6\n298#1:581\n257#1:586\n177#1:597\n177#1:459,9\n177#1:474\n257#1:522,9\n257#1:537\n298#1:560,9\n298#1:575\n298#1:579,2\n257#1:584,2\n177#1:595,2\n264#1:505\n274#1:538\n286#1:539\n288#1:540\n290#1:541\n298#1:542\n319#1:583\n331#1:588\n67#1:646\n79#1:647\n81#1:648\n257#1:506\n257#1:507,9\n257#1:587\n298#1:543\n298#1:544,10\n298#1:582\n100#1:599\n100#1:600,2\n101#1:602\n101#1:603,2\n116#1:617\n116#1:618,2\n102#1:605\n102#1:606,2\n104#1:608\n104#1:609,2\n105#1:611\n105#1:612,2\n106#1:614\n106#1:615,2\n63#1:638\n65#1:642\n63#1:639,3\n65#1:643,3\n*E\n"})
public final class DesktopLanguageScreenKt {
    private static final Shadow TitleShadow;
    private static final Shadow TextShade;
    private static final RoundedCornerShape CardShape;
    private static long PREWARM_DWELL_MS = 600L;
    private static int NO_TOP_FOCUS = -1;
    private static int ENTRANCE_MS = 450;
    private static float ENTRANCE_RISE_PX = 28.0f;
    private static long RESUME_BUCKET_MS = 30000L;
    private static final float RESUME_BANNER_HEIGHT;
    private static final float RESUME_BAR_WIDTH;

    private static Shadow getTitleShadow() {
        return TitleShadow;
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

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1848459487, startOffset=3587, endOffset=15405)
    public static final void DesktopLanguageScreen(LanguageSelectionViewModel.LanguageUiState state2, Function1<? super AnimeLanguage, Unit> onLanguageSelected, Function1<? super AnimeLanguage, Unit> onDownload2, Function0<Unit> onBack, Function0<Unit> onNavigateToAnime, Function0<Unit> onNavigateToDownloads, Function0<Unit> onSpendPoint, Composer $composer, int $changed) {
        ScopeUpdateScope scopeUpdateScope;
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onLanguageSelected, (String)"onLanguageSelected");
        Intrinsics.checkNotNullParameter(onDownload2, (String)"onDownload");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        Intrinsics.checkNotNullParameter(onNavigateToAnime, (String)"onNavigateToAnime");
        Intrinsics.checkNotNullParameter((Object)onNavigateToDownloads, (String)"onNavigateToDownloads");
        Intrinsics.checkNotNullParameter(onSpendPoint, (String)"onSpendPoint");
        $composer = $composer.startRestartGroup(1848459487);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onLanguageSelected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onDownload2) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onNavigateToAnime) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance((Object)onNavigateToDownloads) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onSpendPoint) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            Function2 function2;
            Function1 function1;
            Function2 function22;
            Function2 value$iv;
            Arrangement.Vertical $this$cache$iv;
            Object object;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            Object object2;
            Object value$iv2;
            Object object3;
            Function2 $this$cache$iv2;
            Object object4;
            Function1 $this$cache$iv22;
            Object object5;
            Object object6;
            Object value$iv3;
            Function2 $this$cache$iv3;
            Object object7;
            Function1 value$iv32;
            Function2 $this$cache$iv32;
            Function2 function23;
            Object object8;
            void $this$cache$iv4;
            Object object9;
            Object object10;
            Iterable iterable;
            void $this$cache$iv42;
            MutableState mutableState;
            Function2 value$iv4;
            List<AnimeLanguage> list;
            Object value$iv5;
            Object[] objectArray;
            Object object11;
            Object object12;
            Object object13;
            Object object14;
            MutableState $this$cache$iv5;
            Object object15;
            Function1 $this$cache$iv6;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1848459487, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreen (DesktopLanguageScreen.kt:92)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)AppNavigatorKt.getLocalNavigator();
            Function2 function25 = $composer;
            Object object152 = function25.consume((CompositionLocal)this_$iv);
            AppNavigator navigator = (AppNavigator)object152;
            Function2 function26 = $composer;
            boolean invalid$iv232 = $composer.changedInstance((Object)navigator) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2));
            Object it$iv = $this$cache$iv6.rememberedValue();
            if (invalid$iv232 || it$iv == Composer.Companion.getEmpty()) {
                Function1 value$iv8 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$0$0(navigator, state2, arg_0);
                $this$cache$iv6.updateRememberedValue((Object)value$iv8);
                object15 = value$iv8;
            } else {
                object15 = it$iv;
            }
            function25 = (Function1)object15;
            Function1 goToEpisode = function25;
            Function2 invalid$iv232 = $composer;
            boolean invalid$iv = ($dirty & 0x380) == 256 | ($dirty & 0x70000) == 131072;
            Object it$iv2 = $this$cache$iv5.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Function1 value$iv7 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$1$0(onDownload2, (Function0)onNavigateToDownloads, arg_0);
                $this$cache$iv5.updateRememberedValue((Object)value$iv7);
                object14 = value$iv7;
            } else {
                object14 = it$iv2;
            }
            Function1 startDownload2 = $this$cache$iv6 = (Function1)object14;
            Function2 $this$cache$iv7 = $composer;
            Object it$iv3 = $this$cache$iv7.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                MutableState value$iv6 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv6);
                object13 = value$iv6;
            } else {
                object13 = it$iv3;
            }
            MutableState showBlockDialog$delegate = $this$cache$iv5 = (MutableState)object13;
            Function2 $this$cache$iv8 = $composer;
            Object it$iv4 = $this$cache$iv8.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableState value$iv6 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue((Object)value$iv6);
                object12 = value$iv6;
            } else {
                object12 = it$iv4;
            }
            $this$cache$iv7 = (MutableState)object12;
            MutableState pendingLanguage$delegate = $this$cache$iv7;
            Function2 $this$cache$iv9 = $composer;
            Object it$iv5 = $this$cache$iv9.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableIntState value$iv9 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv9.updateRememberedValue((Object)value$iv9);
                object11 = value$iv9;
            } else {
                object11 = it$iv5;
            }
            $this$cache$iv8 = (MutableIntState)object11;
            MutableIntState unlockFocus$delegate = $this$cache$iv8;
            MutableState mutableState2 = showBlockDialog$delegate;
            State state3 = (State)mutableState2;
            boolean unlockOpen = (Boolean)state3.getValue() != false && state2.getCanSpendPoints();
            Function2 $this$cache$iv10 = $composer;
            Object[] it$iv6 = $this$cache$iv10.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableIntState value$iv10 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv10.updateRememberedValue((Object)value$iv10);
                objectArray = value$iv10;
            } else {
                objectArray = it$iv6;
            }
            it$iv3 = (MutableIntState)objectArray;
            MutableIntState focusedIndex$delegate = it$iv3;
            Function2 $this$cache$iv11 = $composer;
            List<AnimeLanguage> it$iv7 = $this$cache$iv11.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotIntStateKt.mutableIntStateOf((int)-1);
                $this$cache$iv11.updateRememberedValue(value$iv5);
                list = value$iv5;
            } else {
                list = it$iv7;
            }
            $this$cache$iv10 = (MutableIntState)list;
            MutableIntState topFocus$delegate = $this$cache$iv10;
            Function2 $this$cache$iv12 = $composer;
            MutableState it$iv8 = $this$cache$iv12.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotIntStateKt.mutableIntStateOf((int)-1);
                $this$cache$iv12.updateRememberedValue((Object)value$iv4);
                mutableState = value$iv4;
            } else {
                mutableState = it$iv8;
            }
            $this$cache$iv11 = (MutableIntState)mutableState;
            MutableIntState neighbourFocus$delegate = $this$cache$iv11;
            Function2 function24 = new Integer[2];
            $this$cache$iv12 = function24;
            function24[0] = state2.getPreviousEpisode();
            $this$cache$iv12[1] = state2.getNextEpisode();
            List neighbourTargets = CollectionsKt.listOfNotNull((Object[])$this$cache$iv12);
            Object[] objectArray2 = new Function0[3];
            it$iv6 = objectArray2;
            objectArray2[0] = onBack;
            it$iv6[1] = onNavigateToAnime;
            it$iv7 = onNavigateToDownloads;
            Modifier modifier = it$iv6;
            boolean bl = state2.isPremium();
            modifier[2] = bl ? it$iv7 : null;
            List topActions = CollectionsKt.listOfNotNull((Object[])it$iv6);
            it$iv7 = state2.getAvailableLanguages();
            it$iv8 = state2.getDownloadedLanguages();
            value$iv4 = $composer;
            boolean invalid$iv3 = $composer.changed(it$iv7) | $composer.changed(it$iv8);
            Object it$iv9 = $this$cache$iv42.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                iterable = CollectionsKt.distinct((Iterable)CollectionsKt.plus((Collection)state2.getAvailableLanguages(), (Iterable)state2.getDownloadedLanguages()));
                List value$iv11 = CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (AnimeLanguage)((Object)a);
                        AnimeLanguage it = (AnimeLanguage)((Object)comparable);
                        comparable = Integer.valueOf(((Enum)a).ordinal());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.ordinal()));
                    }
                });
                $this$cache$iv42.updateRememberedValue((Object)value$iv11);
                object10 = value$iv11;
            } else {
                object10 = it$iv9;
            }
            value$iv5 = (List)object10;
            List languages = value$iv5;
            Function2 $this$cache$iv13 = $composer;
            Object it$iv10 = $this$cache$iv13.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                MutableState value$iv12 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv13.updateRememberedValue((Object)value$iv12);
                object9 = value$iv12;
            } else {
                object9 = it$iv10;
            }
            MutableState appliedPreferredFocus$delegate = it$iv8 = (MutableState)object9;
            Object object16 = languages;
            AnimeLanguage animeLanguage = state2.getPreferredLanguage();
            $this$cache$iv13 = $composer;
            boolean invalid$iv4 = $composer.changedInstance((Object)languages) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2));
            Object it$iv11 = $this$cache$iv4.rememberedValue();
            if (invalid$iv4 || it$iv11 == Composer.Companion.getEmpty()) {
                object8 = animeLanguage;
                modifier = object16;
                Function2 function28 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<? extends AnimeLanguage>)languages, state2, (MutableState<Boolean>)appliedPreferredFocus$delegate, focusedIndex$delegate, null){
                    private int label;
                    private /* synthetic */ List<AnimeLanguage> $languages;
                    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
                    private /* synthetic */ MutableState<Boolean> $appliedPreferredFocus$delegate;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$languages = var1_1;
                        this.$state = var2_2;
                        this.$appliedPreferredFocus$delegate = var3_3;
                        this.$focusedIndex$delegate = $focusedIndex$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        int idx;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        if (!DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$23(this.$appliedPreferredFocus$delegate) && !((Collection)this.$languages).isEmpty() && this.$state.getPreferredLanguage() != null && (idx = this.$languages.indexOf((Object)((Object)this.$state.getPreferredLanguage()))) >= 0) {
                            void var1_2;
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$13(this.$focusedIndex$delegate, (int)var1_2);
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$24(this.$appliedPreferredFocus$delegate, true);
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                object16 = modifier;
                animeLanguage = object8;
                Function2 value$iv13 = function28;
                $this$cache$iv4.updateRememberedValue((Object)value$iv13);
                function23 = value$iv13;
            } else {
                function23 = it$iv11;
            }
            it$iv8 = function23;
            EffectsKt.LaunchedEffect((Object)object16, (Object)((Object)animeLanguage), (Function2)it$iv8, (Composer)$composer, (int)0);
            long pageColor22 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer, 6).getBackground-0d7_KjU();
            it$iv11 = $composer;
            boolean invalid$iv5 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x70) == 32;
            Object it$iv112 = $this$cache$iv32.rememberedValue();
            if (invalid$iv5 || it$iv112 == Composer.Companion.getEmpty()) {
                value$iv32 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$26$0(state2, onLanguageSelected, pendingLanguage$delegate, showBlockDialog$delegate, arg_0);
                $this$cache$iv32.updateRememberedValue((Object)value$iv32);
                object7 = value$iv32;
            } else {
                object7 = it$iv112;
            }
            Function1 requestPlay = value$iv32 = (Function1)object7;
            Object object18 = state2.getCanPlayWithoutPoints();
            object18 = state2.getCanSpendPoints();
            $this$cache$iv32 = $composer;
            boolean invalid$iv332 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x70) == 32;
            Object it$iv12 = $this$cache$iv3.rememberedValue();
            if (invalid$iv332 || it$iv12 == Composer.Companion.getEmpty()) {
                object8 = object18;
                modifier = object17;
                Function2 function29 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(state2, onLanguageSelected, (MutableState<AnimeLanguage>)pendingLanguage$delegate, (MutableState<Boolean>)showBlockDialog$delegate, null){
                    private int label;
                    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
                    private /* synthetic */ Function1<AnimeLanguage, Unit> $onLanguageSelected;
                    private /* synthetic */ MutableState<AnimeLanguage> $pendingLanguage$delegate;
                    private /* synthetic */ MutableState<Boolean> $showBlockDialog$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$state = var1_1;
                        this.$onLanguageSelected = var2_2;
                        this.$pendingLanguage$delegate = var3_3;
                        this.$showBlockDialog$delegate = $showBlockDialog$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        AnimeLanguage pending = DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$6(this.$pendingLanguage$delegate);
                        if (this.$state.getCanPlayWithoutPoints() && pending != null) {
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$4(this.$showBlockDialog$delegate, false);
                            this.$onLanguageSelected.invoke((Object)((Object)pending));
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$7(this.$pendingLanguage$delegate, null);
                        } else if (var1_1 != null) {
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$4(this.$showBlockDialog$delegate, this.$state.getCanSpendPoints());
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                Object object18 = modifier;
                object18 = object8;
                value$iv3 = function29;
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv12;
            }
            value$iv3 = (Function2)object6;
            EffectsKt.LaunchedEffect((Object)object17, (Object)object18, (Function2)value$iv3, (Composer)$composer, (int)0);
            Object object19 = unlockOpen;
            $this$cache$iv3 = $composer;
            it$iv12 = $this$cache$iv3.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                modifier = object19;
                object8 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(unlockFocus$delegate, null){
                    private int label;
                    private /* synthetic */ MutableIntState $unlockFocus$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$unlockFocus$delegate = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$10(this.$unlockFocus$delegate, 0);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                object19 = modifier;
                value$iv3 = object8;
                $this$cache$iv3.updateRememberedValue(value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv12;
            }
            value$iv3 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)object19, (Function2)value$iv3, (Composer)$composer, (int)0);
            Function2 invalid$iv332 = $composer;
            boolean invalid$iv4232 = ($dirty & 0x380000) == 0x100000 | $composer.changedInstance((Object)navigator);
            it$iv11 = $this$cache$iv22.rememberedValue();
            if (invalid$iv4232 || it$iv11 == Composer.Companion.getEmpty()) {
                Function1 value$iv14 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$29$0(onSpendPoint, navigator, showBlockDialog$delegate, pendingLanguage$delegate, arg_0);
                $this$cache$iv22.updateRememberedValue((Object)value$iv14);
                object4 = value$iv14;
            } else {
                object4 = it$iv11;
            }
            it$iv11 = (Function1)object4;
            Function1 performUnlock = it$iv11;
            Function2 invalid$iv4232 = $composer;
            boolean invalid$iv6 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | $composer.changed((Object)performUnlock);
            Object it$iv122 = $this$cache$iv2.rememberedValue();
            if (invalid$iv6 || it$iv122 == Composer.Companion.getEmpty()) {
                Function1 value$iv22 = (Function1)new Function1<KeyEvent, Boolean>(state2, (Function1<? super UnlockAction, Unit>)performUnlock, unlockFocus$delegate){
                    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
                    private /* synthetic */ Function1<UnlockAction, Unit> $performUnlock;
                    private /* synthetic */ MutableIntState $unlockFocus$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$state = var1_1;
                        this.$performUnlock = var2_2;
                        this.$unlockFocus$delegate = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        UnlockAction unlockAction;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        List<UnlockAction> actions2 = UnlockLogic.actions(this.$state.getPointKawaii());
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)((Object)unlockAction));
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$10(this.$unlockFocus$delegate, UnlockLogic.step(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$9(this.$unlockFocus$delegate), -1, actions2.size()));
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                            DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$10(this.$unlockFocus$delegate, UnlockLogic.step(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$9(this.$unlockFocus$delegate), 1, actions2.size()));
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            void var2_2;
                            UnlockAction unlockAction2 = (UnlockAction)((Object)CollectionsKt.getOrNull((List)var2_2, (int)DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$9(this.$unlockFocus$delegate)));
                            if (unlockAction2 != null) {
                                unlockAction = unlockAction2;
                                this.$performUnlock.invoke((Object)((Object)unlockAction));
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                            this.$performUnlock.invoke((Object)((Object)UnlockAction.Dismiss));
                        }
                        return Boolean.TRUE;
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv22);
                object3 = value$iv22;
            } else {
                object3 = it$iv122;
            }
            Function1 handleUnlockKey2 = $this$cache$iv22 = (Function1)object3;
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)pageColor22, null, (int)2, null);
            $this$cache$iv2 = $composer;
            boolean invalid$iv2 = $composer.changed(unlockOpen) | $composer.changed((Object)handleUnlockKey2) | $composer.changedInstance((Object)languages) | $composer.changed((Object)neighbourTargets) | $composer.changed((Object)topActions) | $composer.changed((Object)goToEpisode) | $composer.changed((Object)requestPlay) | ($dirty & 0xE000) == 16384 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x70000) == 131072 | $composer.changed((Object)startDownload2) | ($dirty & 0x1C00) == 2048;
            Object it$iv13 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv13 == Composer.Companion.getEmpty()) {
                modifier = modifier2;
                object8 = (Function1)new Function1<KeyEvent, Boolean>(unlockOpen, (Function1<? super KeyEvent, Boolean>)handleUnlockKey2, (List<? extends AnimeLanguage>)languages, (List<Integer>)neighbourTargets, (List<? extends Function0<Unit>>)topActions, (Function1<? super Integer, Unit>)goToEpisode, onNavigateToAnime, state2, (Function0<Unit>)onNavigateToDownloads, onBack, focusedIndex$delegate, topFocus$delegate, neighbourFocus$delegate, (Function1<? super AnimeLanguage, Unit>)requestPlay, (Function1<? super AnimeLanguage, Unit>)startDownload2){
                    private /* synthetic */ boolean $unlockOpen;
                    private /* synthetic */ Function1<KeyEvent, Boolean> $handleUnlockKey;
                    private /* synthetic */ List<AnimeLanguage> $languages;
                    private /* synthetic */ List<Integer> $neighbourTargets;
                    private /* synthetic */ List<Function0<Unit>> $topActions;
                    private /* synthetic */ Function1<Integer, Unit> $goToEpisode;
                    private /* synthetic */ Function0<Unit> $onNavigateToAnime;
                    private /* synthetic */ LanguageSelectionViewModel.LanguageUiState $state;
                    private /* synthetic */ Function0<Unit> $onNavigateToDownloads;
                    private /* synthetic */ Function0<Unit> $onBack;
                    private /* synthetic */ MutableIntState $focusedIndex$delegate;
                    private /* synthetic */ MutableIntState $topFocus$delegate;
                    private /* synthetic */ MutableIntState $neighbourFocus$delegate;
                    private /* synthetic */ Function1<AnimeLanguage, Unit> $requestPlay;
                    private /* synthetic */ Function1<AnimeLanguage, Unit> $startDownload;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$unlockOpen = var1_1;
                        this.$handleUnlockKey = var2_2;
                        this.$languages = var3_3;
                        this.$neighbourTargets = $neighbourTargets;
                        this.$topActions = $topActions;
                        this.$goToEpisode = $goToEpisode;
                        this.$onNavigateToAnime = $onNavigateToAnime;
                        this.$state = $state;
                        this.$onNavigateToDownloads = $onNavigateToDownloads;
                        this.$onBack = $onBack;
                        this.$focusedIndex$delegate = $focusedIndex$delegate;
                        this.$topFocus$delegate = $topFocus$delegate;
                        this.$neighbourFocus$delegate = $neighbourFocus$delegate;
                        this.$requestPlay = $requestPlay;
                        this.$startDownload = $startDownload;
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled aggressive block sorting
                     */
                    private Boolean invoke-ZmokQxo(Object event2) {
                        boolean bl;
                        Intrinsics.checkNotNullParameter((Object)event2, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event2), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (this.$unlockOpen) {
                            return (Boolean)this.$handleUnlockKey.invoke((Object)KeyEvent.box-impl((Object)event2));
                        }
                        AnimeLanguage animeLanguage = (AnimeLanguage)((Object)CollectionsKt.getOrNull(this.$languages, (int)DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$12(this.$focusedIndex$delegate)));
                        boolean inTopBar = DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$15(this.$topFocus$delegate) != -1;
                        boolean inNeighbours = DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$18(this.$neighbourFocus$delegate) != -1;
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event2);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                            if (inNeighbours) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$19(this.$neighbourFocus$delegate, -1);
                            } else if (!inTopBar) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$16(this.$topFocus$delegate, 0);
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                            if (inTopBar) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$16(this.$topFocus$delegate, -1);
                            } else if (!inNeighbours && !((Collection)this.$neighbourTargets).isEmpty()) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$19(this.$neighbourFocus$delegate, 0);
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                            if (inTopBar) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$16(this.$topFocus$delegate, RangesKt.coerceAtLeast((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$15(this.$topFocus$delegate) - 1), (int)0));
                            } else if (inNeighbours) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$19(this.$neighbourFocus$delegate, RangesKt.coerceAtLeast((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$18(this.$neighbourFocus$delegate) - 1), (int)0));
                            } else {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$13(this.$focusedIndex$delegate, RangesKt.coerceAtLeast((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$12(this.$focusedIndex$delegate) - 1), (int)0));
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                            if (inTopBar) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$16(this.$topFocus$delegate, RangesKt.coerceAtMost((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$15(this.$topFocus$delegate) + 1), (int)CollectionsKt.getLastIndex(this.$topActions)));
                            } else if (inNeighbours) {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$19(this.$neighbourFocus$delegate, RangesKt.coerceAtMost((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$18(this.$neighbourFocus$delegate) + 1), (int)CollectionsKt.getLastIndex(this.$neighbourTargets)));
                            } else {
                                DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$13(this.$focusedIndex$delegate, RangesKt.coerceAtMost((int)(DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$12(this.$focusedIndex$delegate) + 1), (int)RangesKt.coerceAtLeast((int)(this.$languages.size() - 1), (int)0)));
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            void var3_15;
                            if (inTopBar) {
                                Function0 function0 = (Function0)CollectionsKt.getOrNull(this.$topActions, (int)DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$15(this.$topFocus$delegate));
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            } else if (inNeighbours) {
                                Integer n = (Integer)CollectionsKt.getOrNull(this.$neighbourTargets, (int)DesktopLanguageScreenKt.access$DesktopLanguageScreen$lambda$18(this.$neighbourFocus$delegate));
                                if (n != null) {
                                    Integer n2 = n;
                                    this.$goToEpisode.invoke((Object)n2);
                                }
                            } else {
                                AnimeLanguage animeLanguage2 = animeLanguage;
                                if (animeLanguage2 != null) {
                                    void it2;
                                    AnimeLanguage event2 = animeLanguage2;
                                    Function1<AnimeLanguage, Unit> function1 = this.$requestPlay;
                                    it2 = it2;
                                    function1.invoke((Object)it2);
                                }
                            }
                            if (var3_15 == false && !inNeighbours && animeLanguage == null) {
                                bl = false;
                                return bl;
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getA-EK5gGoQ())) {
                            this.$onNavigateToAnime.invoke();
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getM-EK5gGoQ())) {
                            if (this.$state.isPremium()) {
                                this.$onNavigateToDownloads.invoke();
                                bl = true;
                                return bl;
                            }
                            bl = false;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getD-EK5gGoQ())) {
                            AnimeLanguage animeLanguage3 = animeLanguage;
                            if (animeLanguage3 != null) {
                                AnimeLanguage animeLanguage4 = animeLanguage3;
                                LanguageSelectionViewModel.LanguageUiState it2 = this.$state;
                                animeLanguage3 = it2.isPremium() ? animeLanguage4 : null;
                                if (animeLanguage3 != null) {
                                    AnimeLanguage it2 = animeLanguage3;
                                    Function1<AnimeLanguage, Unit> function1 = this.$startDownload;
                                    it = it2;
                                    function1.invoke((Object)((Object)it));
                                    bl = true;
                                    return bl;
                                }
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getP-EK5gGoQ())) {
                            Integer n = this.$state.getPreviousEpisode();
                            if (n != null) {
                                Integer it = n;
                                Function1<Integer, Unit> function1 = this.$goToEpisode;
                                int it2 = ((Number)it).intValue();
                                function1.invoke((Object)it2);
                                bl = true;
                                return bl;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getN-EK5gGoQ())) {
                            Integer n = this.$state.getNextEpisode();
                            if (n != null) {
                                void var1_10;
                                Integer it2 = n;
                                Function1<Integer, Unit> function1 = this.$goToEpisode;
                                int it = ((Number)it2).intValue();
                                function1.invoke((Object)((int)var1_10));
                                bl = true;
                                return bl;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                            this.$onBack.invoke();
                            bl = true;
                            return bl;
                        }
                        bl = false;
                        return bl;
                    }
                };
                modifier2 = modifier;
                value$iv2 = object8;
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv13;
            }
            $this$cache$iv22 = (Function1)object2;
            $this$cache$iv22 = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent((Modifier)modifier2, (Function1)$this$cache$iv22), null, false, (Composer)$composer, 0, 3);
            Function2 $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
            value$iv2 = modifier$iv;
            Function2 $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $composer$iv = ComposeUiNode.Companion.getConstructor();
            Function2 $composer$iv$iv$iv = $composer$iv$iv;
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
            Function2 $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$DesktopLanguageScreen_u24lambda_u2432 = (BoxScope)BoxScopeInstance.INSTANCE;
            void $this$cache$iv222 = $composer2;
            it$iv11 = $this$cache$iv222.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Animatable value$iv7 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv222.updateRememberedValue((Object)value$iv7);
                object = value$iv7;
            } else {
                object = it$iv11;
            }
            it$iv11 = (Animatable)object;
            Animatable entrance = it$iv11;
            Unit unit = Unit.INSTANCE;
            $this$cache$iv222 = $composer2;
            boolean invalid$iv7 = $composer2.changedInstance((Object)entrance);
            it$iv11 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 || it$iv11 == Composer.Companion.getEmpty()) {
                unit = invalid$iv7 = unit;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)entrance, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $entrance;
                    {
                        void var2_2;
                        void var1_1;
                        this.$entrance = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (Animatable.animateTo$default(this.$entrance, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)450, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function22 = value$iv;
            } else {
                function22 = value$iv;
            }
            value$iv = function22;
            EffectsKt.LaunchedEffect((Object)unit, (Function2)value$iv, (Composer)$composer2, (int)6);
            String string2 = state2.getAnimeBanner();
            if (string2 == null) {
                string2 = state2.getAnimePoster();
            }
            long l = pageColor22;
            Modifier modifier3 = (Modifier)Modifier.Companion;
            $this$cache$iv = $composer2;
            boolean invalid$iv82 = $composer2.changedInstance((Object)entrance);
            it$iv11 = $this$cache$iv.rememberedValue();
            if (invalid$iv82 || it$iv11 == Composer.Companion.getEmpty()) {
                Modifier pageColor22 = modifier3;
                long l2 = l;
                String invalid$iv82 = string2;
                function1 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$2$0(entrance, arg_0);
                string2 = invalid$iv82;
                l = l2;
                modifier3 = pageColor22;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = (Function1)function2;
            LanguageBackdropKt.Backdrop-3IgeMak(string2, l, GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier3, (Function1)value$iv), (Composer)$composer2, 0, 0);
            if (state2.isLoading()) {
                $composer2.startReplaceGroup(-1998708766);
                long l3 = Color.Companion.getWhite-0d7_KjU();
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)$this$DesktopLanguageScreen_u24lambda_u2432.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (long)l3, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)48, (int)60);
                $composer2.endReplaceGroup();
            } else {
                Iterable iterable2;
                void $composer3;
                void $composer$iv3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void horizontalAlignment$iv;
                MeasurePolicy measurePolicy$iv2;
                Function2 function27;
                Function2 function28;
                boolean bl2;
                $composer2.startReplaceGroup(-1998471182);
                boolean bl4 = state2.isPremium();
                bl4 = DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate);
                Function0<Unit> function02 = onBack;
                function02 = onNavigateToAnime;
                Function1 function12 = onNavigateToDownloads;
                Modifier modifier4 = $this$DesktopLanguageScreen_u24lambda_u2432.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart());
                $this$cache$iv = $composer2;
                boolean invalid$iv9 = $composer2.changedInstance((Object)entrance);
                it$iv11 = $this$cache$iv.rememberedValue();
                if (invalid$iv9 || it$iv11 == Composer.Companion.getEmpty()) {
                    it$iv11 = modifier4;
                    function1 = function12;
                    Function0<Unit> pageColor22 = function02;
                    Function0<Unit> function03 = function0;
                    bl2 = bl4;
                    invalid$iv9 = bl3;
                    Function1 function14 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$3$0(entrance, arg_0);
                    boolean bl4 = invalid$iv9;
                    bl4 = bl2;
                    Function0<Unit> function02 = function03;
                    function02 = pageColor22;
                    function12 = function1;
                    modifier4 = it$iv11;
                    value$iv = function14;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function28 = value$iv;
                } else {
                    function28 = value$iv;
                }
                value$iv = (Function1)function28;
                LanguageChromeKt.TopBar(bl3, bl4 ? 1 : 0, function0, function02, (Function0<Unit>)function12, GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier4, (Function1)value$iv), (Composer)$composer2, 0x380 & $dirty >> 3 | 0x1C00 & $dirty >> 3 | 0xE000 & $dirty >> 3, 0);
                Modifier modifier5 = $this$DesktopLanguageScreen_u24lambda_u2432.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter());
                $this$cache$iv = $composer2;
                boolean invalid$iv532 = $composer2.changedInstance((Object)entrance);
                it$iv11 = $this$cache$iv.rememberedValue();
                if (invalid$iv532 || it$iv11 == Composer.Companion.getEmpty()) {
                    modifier5 = invalid$iv532 = modifier5;
                    value$iv = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$4$0(entrance, arg_0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function27 = value$iv;
                } else {
                    function27 = value$iv;
                }
                value$iv = (Function1)function27;
                value$iv = PaddingKt.padding-qDBjuR0$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier5, (Function1)value$iv), (float)Dp.constructor-impl((float)64.0f), (float)0.0f, (float)Dp.constructor-impl((float)64.0f), (float)Dp.constructor-impl((float)40.0f), (int)2, null);
                Alignment.Horizontal invalid$iv532 = Alignment.Companion.getCenterHorizontally();
                void $composer$iv4 = $composer2;
                $this$cache$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy = measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$this$cache$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv4, (int)48);
                void $composer$iv$iv2 = $composer$iv4;
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var76_81 = $composer$iv3 = $composer$iv$iv$iv2;
                ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                String string3 = "EPISODIO " + state2.getEpisodeNumber();
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getLabelLarge(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                long l4 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.75f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                FontWeight fontWeight = FontWeight.Companion.getBold();
                long l5 = TextUnitKt.getSp((int)2);
                TextKt.Text-Nvy7gAk((String)string3, null, (long)l4, null, (long)0L, null, (FontWeight)fontWeight, null, (long)l5, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer3, (int)102236544, (int)0, (int)130746);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
                String string4 = state2.getAnimeName();
                if (string4 == null) {
                    string4 = "";
                }
                String $this$dp$iv = string4;
                TextStyle textStyle2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getDisplaySmall();
                long l6 = TextUnitKt.getSp((int)48);
                l5 = TextUnitKt.getSp((int)54);
                FontWeight fontWeight2 = FontWeight.Companion.getExtraBold();
                Shadow shadow = TitleShadow;
                TextStyle $i$f$getDp = TextStyle.copy-p1EtxEg$default((TextStyle)textStyle2, (long)0L, (long)l6, (FontWeight)fontWeight2, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)shadow, null, (int)0, (int)0, (long)l5, null, null, null, (int)0, (int)0, null, (int)0xFDDFF9, null);
                l4 = Color.Companion.getWhite-0d7_KjU();
                int n = TextAlign.Companion.getCenter-e0LSkKk();
                Modifier modifier6 = SizeKt.widthIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)900.0f), (int)1, null);
                TextKt.Text-Nvy7gAk((String)$this$dp$iv, (Modifier)modifier6, (long)l4, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)2, (int)0, null, (TextStyle)$i$f$getDp, (Composer)$composer3, (int)432, (int)24576, (int)113656);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
                LanguageControlsKt.ResumeBanner(state2.getResumePositionMs(), state2.getResumeDurationMs(), null, (Composer)$composer3, 0, 4);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer3, (int)6);
                if (languages.isEmpty()) {
                    $composer3.startReplaceGroup(-740637603);
                    $this$dp$iv = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getState_no_languages(Res.string.INSTANCE), (Composer)$composer3, (int)0);
                    $i$f$getDp = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getBodyLarge(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TextShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
                    l4 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    TextKt.Text-Nvy7gAk((String)$this$dp$iv, null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp, (Composer)$composer3, (int)384, (int)0, (int)131066);
                    $composer3.endReplaceGroup();
                } else {
                    void $composer4;
                    void $composer$iv5;
                    void measurePolicy$iv$iv3;
                    void modifier$iv$iv3;
                    void horizontalArrangement$iv;
                    $composer3.startReplaceGroup(-740320039);
                    Arrangement.Horizontal $this$dp$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20.0f));
                    void $composer$iv6 = $composer3;
                    Modifier modifier$iv2 = (Modifier)Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv6, (int)6);
                    Modifier $i$f$getDp2 = modifier$iv2;
                    shadow = measurePolicy$iv3;
                    void $composer$iv$iv3 = $composer$iv6;
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                    CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                    Function0 function05 = ComposeUiNode.Companion.getConstructor();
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
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void var100_103 = $composer$iv5 = $composer$iv$iv$iv3;
                    RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
                    $composer4.startReplaceGroup(2027897078);
                    Iterable $this$forEachIndexed$iv = languages;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        void language;
                        int n2;
                        if ((n2 = index$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        AnimeLanguage animeLanguage2 = (AnimeLanguage)((Object)item$iv);
                        int index = n2;
                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue)CardFocusKt.getLocalCardFocused().provides((Object)(index == DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12(focusedIndex$delegate) && DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15(topFocus$delegate) == -1 && DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate) == -1 ? 1 : 0)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1243461986, (boolean)true, (arg_0, arg_1) -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$5$0$0$0(index, state2, (AnimeLanguage)language, requestPlay, startDownload2, focusedIndex$delegate, topFocus$delegate, neighbourFocus$delegate, arg_0, arg_1), (Composer)$composer4, (int)54)), (Composer)$composer4, (int)(0x30 | ProvidedValue.$stable));
                    }
                    $composer4.endReplaceGroup();
                    $composer$iv$iv$iv3.endNode();
                    $composer3.endReplaceGroup();
                }
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)30.0f)), (Composer)$composer3, (int)6);
                LanguageChromeKt.EpisodeNeighbours(state2.getPreviousEpisode(), state2.getNextEpisode(), DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18(neighbourFocus$delegate), (Function1<? super Integer, Unit>)goToEpisode, null, (Composer)$composer3, 0, 16);
                $composer$iv$iv$iv2.endNode();
                boolean bl7 = state2.isPremium();
                bl7 = state2.getPreviousEpisode() != null;
                bl7 = state2.getNextEpisode() != null;
                Modifier modifier7 = PaddingKt.padding-qDBjuR0$default((Modifier)$this$DesktopLanguageScreen_u24lambda_u2432.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter()), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)28.0f), (int)7, null);
                $this$cache$iv = $composer2;
                boolean invalid$iv10 = $composer2.changedInstance((Object)entrance);
                it$iv11 = $this$cache$iv.rememberedValue();
                if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                    Modifier modifier8 = modifier7;
                    boolean bl8 = bl7;
                    bl2 = bl6;
                    boolean bl9 = bl5;
                    function1 = arg_0 -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$6$0(entrance, arg_0);
                    boolean bl7 = bl9;
                    bl7 = bl2;
                    bl7 = bl8;
                    modifier7 = modifier8;
                    value$iv = function1;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    iterable2 = value$iv;
                } else {
                    iterable2 = iterable;
                }
                iterable = (Function1)iterable2;
                LanguageChromeKt.ShortcutBar(bl5, bl6, bl7, GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier7, (Function1)iterable), (Composer)$composer2, 0, 0);
                $composer2.endReplaceGroup();
            }
            UnlockModalKt.UnlockModal(unlockOpen, state2, DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9(unlockFocus$delegate), (Function1<? super UnlockAction, Unit>)performUnlock, (Composer)$composer2, 0 | 0x70 & $dirty << 3);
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
            LanguageSelectionViewModel.LanguageUiState languageUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$33(languageUiState, (Function1)var1_1, (Function1)var2_2, (Function0)var3_3, onNavigateToAnime, (Function0)onNavigateToDownloads, onSpendPoint, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopLanguageScreen$lambda$3(MutableState<Boolean> $showBlockDialog$delegate) {
        State state2 = (State)$showBlockDialog$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$4(MutableState<Boolean> $showBlockDialog$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final AnimeLanguage DesktopLanguageScreen$lambda$6(MutableState<AnimeLanguage> $pendingLanguage$delegate) {
        State state2 = (State)$pendingLanguage$delegate;
        return (AnimeLanguage)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$7(MutableState<AnimeLanguage> $pendingLanguage$delegate, AnimeLanguage animeLanguage) {
        void var1_1;
        MutableState<AnimeLanguage> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int DesktopLanguageScreen$lambda$9(MutableIntState $unlockFocus$delegate) {
        MutableIntState mutableIntState = (IntState)$unlockFocus$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$10(MutableIntState $unlockFocus$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final int DesktopLanguageScreen$lambda$12(MutableIntState $focusedIndex$delegate) {
        MutableIntState mutableIntState = (IntState)$focusedIndex$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$13(MutableIntState $focusedIndex$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final int DesktopLanguageScreen$lambda$15(MutableIntState $topFocus$delegate) {
        MutableIntState mutableIntState = (IntState)$topFocus$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$16(MutableIntState $topFocus$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final int DesktopLanguageScreen$lambda$18(MutableIntState $neighbourFocus$delegate) {
        MutableIntState mutableIntState = (IntState)$neighbourFocus$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$19(MutableIntState $neighbourFocus$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final boolean DesktopLanguageScreen$lambda$23(MutableState<Boolean> $appliedPreferredFocus$delegate) {
        State state2 = (State)$appliedPreferredFocus$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLanguageScreen$lambda$24(MutableState<Boolean> $appliedPreferredFocus$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$0$0(AppNavigator $navigator, LanguageSelectionViewModel.LanguageUiState $state, int number) {
        void var2_2;
        void var1_1;
        $navigator.replaceTop(new LanguageSelectionKey(var1_1.getAnimeId(), (int)var2_2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$1$0(Function1 $onDownload, Function0 $onNavigateToDownloads, AnimeLanguage language) {
        void var1_1;
        void var2_2;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        function1.invoke((Object)var2_2);
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$26$0(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, MutableState $pendingLanguage$delegate, MutableState $showBlockDialog$delegate, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        if (!$state.getCanPlayWithoutPoints()) {
            LanguageSelectionViewModel.LanguageUiState languageUiState;
            void var3_3;
            void var2_2;
            DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$7((MutableState<AnimeLanguage>)var2_2, language);
            DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$4((MutableState<Boolean>)var3_3, languageUiState.getCanSpendPoints());
        } else {
            void var1_1;
            var1_1.invoke((Object)language);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$29$0(Function0 $onSpendPoint, AppNavigator $navigator, MutableState $showBlockDialog$delegate, MutableState $pendingLanguage$delegate, UnlockAction action) {
        Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1: {
                Function0 function0;
                DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$4((MutableState<Boolean>)$showBlockDialog$delegate, false);
                function0.invoke();
                break;
            }
            case 2: {
                void var1_1;
                DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$4((MutableState<Boolean>)$showBlockDialog$delegate, false);
                DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$7((MutableState<AnimeLanguage>)$pendingLanguage$delegate, null);
                var1_1.navigateTo(KawaiiPointsKey.INSTANCE);
                break;
            }
            case 3: {
                void var3_3;
                void var2_2;
                DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$4((MutableState<Boolean>)var2_2, false);
                DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$7((MutableState<AnimeLanguage>)var3_3, null);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$2$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$3$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$4$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number)$entrance.getValue()).floatValue());
        var1_1.setTranslationY((1.0f - ((Number)animatable.getValue()).floatValue()) * 28.0f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$0$0(int $index, MutableIntState $topFocus$delegate, MutableIntState $neighbourFocus$delegate, MutableIntState $focusedIndex$delegate) {
        int n;
        void var3_3;
        void var2_2;
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$16($topFocus$delegate, -1);
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$19((MutableIntState)var2_2, -1);
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$13((MutableIntState)var3_3, n);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$1$0(Function1 $requestPlay, AnimeLanguage $language) {
        void var1_1;
        $requestPlay.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0$2$0(Function1 $startDownload, AnimeLanguage $language) {
        void var1_1;
        $startDownload.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1243461986, startOffset=13602, endOffset=14573)
    private static final Unit DesktopLanguageScreen$lambda$32$5$0$0$0(int $index22, LanguageSelectionViewModel.LanguageUiState $state, AnimeLanguage $language, Function1 $requestPlay, Function1 $startDownload, MutableIntState $focusedIndex$delegate, MutableIntState $topFocus$delegate, MutableIntState $neighbourFocus$delegate, Composer $composer, int $changed22) {
        if ($composer.shouldExecute(($changed22 & 3) != 2, $changed22 & 1)) {
            Object object;
            Function0 function0;
            Object object2;
            Function0 value$iv;
            Function0 function02;
            Function0 value$iv22;
            Object object3;
            boolean bl;
            boolean bl2;
            Composer $this$cache$iv;
            void var1_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1243461986, (int)$changed22, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopLanguageScreen.kt:300)");
            }
            $changed22 = $index22 == DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12($focusedIndex$delegate) && DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15($topFocus$delegate) == -1 && DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18($neighbourFocus$delegate) == -1 ? 1 : 0;
            boolean bl3 = $state.isPremium();
            boolean bl4 = $state.getDownloadedLanguages().contains((Object)$language);
            boolean bl5 = $language == var1_3.getPreferredLanguage();
            AnimeLanguage animeLanguage = $language;
            boolean bl8 = $changed22;
            bl8 = bl3;
            bl8 = bl4;
            Composer $changed22 = $composer;
            boolean invalid$iv22 = $composer.changed($index22);
            Object it$iv22 = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv22 == Composer.Companion.getEmpty()) {
                void value$iv22;
                bl2 = bl8;
                bl = bl7;
                boolean it$iv22 = bl6;
                AnimeLanguage invalid$iv22 = animeLanguage;
                Function0 $index22 = () -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$5$0$0$0$0$0($index22, $topFocus$delegate, $neighbourFocus$delegate, $focusedIndex$delegate);
                animeLanguage = invalid$iv22;
                boolean bl8 = it$iv22;
                bl8 = bl;
                bl8 = bl2;
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object3 = value$iv22;
            } else {
                object3 = it$iv22;
            }
            Function0 function03 = value$iv22 = (Function0)object3;
            $this$cache$iv = $composer;
            boolean invalid$iv322 = $composer.changed((Object)$requestPlay) | $composer.changed(((Enum)$language).ordinal());
            Object it$iv322 = $this$cache$iv.rememberedValue();
            if (invalid$iv322 || it$iv322 == Composer.Companion.getEmpty()) {
                value$iv22 = function03;
                bl2 = bl8;
                bl = bl7;
                boolean it$iv322 = bl6;
                AnimeLanguage invalid$iv322 = animeLanguage;
                function02 = () -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$5$0$0$0$1$0((Function1)function02, $language);
                animeLanguage = invalid$iv322;
                boolean bl8 = it$iv322;
                bl8 = bl;
                bl8 = bl2;
                function03 = value$iv22;
                value$iv = function02;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv322;
            }
            Function0 function04 = value$iv = (Function0)object2;
            $this$cache$iv = $composer;
            boolean invalid$iv4 = $composer.changed((Object)$startDownload) | $composer.changed(((Enum)$language).ordinal());
            Object it$iv422 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv422 == Composer.Companion.getEmpty()) {
                Function0 function05;
                function02 = function04;
                value$iv = function03;
                bl2 = bl8;
                bl = bl7;
                boolean it$iv422 = bl6;
                AnimeLanguage animeLanguage2 = animeLanguage;
                function05 = () -> DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$32$5$0$0$0$2$0($startDownload, (AnimeLanguage)function05);
                animeLanguage = animeLanguage2;
                boolean bl8 = it$iv422;
                bl8 = bl;
                bl8 = bl2;
                Function0 function04 = value$iv;
                function04 = function02;
                value$iv = function05;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = function0;
            } else {
                object = it$iv422;
            }
            function0 = (Function0)object;
            LanguageControlsKt.LanguageOption(animeLanguage, bl6, bl7, bl8, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function0<Unit>)function0, bl5, $composer, 0, 0);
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
    private static final Unit DesktopLanguageScreen$lambda$32$6$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLanguageScreen$lambda$33(LanguageSelectionViewModel.LanguageUiState $state, Function1 $onLanguageSelected, Function1 $onDownload, Function0 $onBack, Function0 $onNavigateToAnime, Function0 $onNavigateToDownloads, Function0 $onSpendPoint, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopLanguageScreenKt.DesktopLanguageScreen($state, (Function1<? super AnimeLanguage, Unit>)var1_1, (Function1<? super AnimeLanguage, Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onNavigateToAnime, (Function0<Unit>)$onNavigateToDownloads, (Function0<Unit>)$onSpendPoint, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$DesktopLanguageScreen$lambda$23(MutableState $appliedPreferredFocus$delegate) {
        MutableState mutableState = $appliedPreferredFocus$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$13(MutableIntState $focusedIndex$delegate, int n) {
        void var1_1;
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$13($focusedIndex$delegate, (int)var1_1);
    }

    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$24(MutableState $appliedPreferredFocus$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $appliedPreferredFocus$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    public static final /* synthetic */ AnimeLanguage access$DesktopLanguageScreen$lambda$6(MutableState $pendingLanguage$delegate) {
        MutableState mutableState = $pendingLanguage$delegate;
        mutableState = (State)mutableState;
        return (AnimeLanguage)((Object)mutableState.getValue());
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$4(MutableState $showBlockDialog$delegate, boolean bl) {
        void var1_1;
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$4((MutableState<Boolean>)$showBlockDialog$delegate, (boolean)var1_1);
    }

    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$7(MutableState $pendingLanguage$delegate, AnimeLanguage animeLanguage) {
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$7((MutableState<AnimeLanguage>)$pendingLanguage$delegate, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$10(MutableIntState $unlockFocus$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState = $unlockFocus$delegate;
        mutableIntState.setIntValue((int)var1_1);
    }

    public static final /* synthetic */ int access$DesktopLanguageScreen$lambda$9(MutableIntState $unlockFocus$delegate) {
        return DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$9($unlockFocus$delegate);
    }

    public static final /* synthetic */ int access$DesktopLanguageScreen$lambda$12(MutableIntState $focusedIndex$delegate) {
        return DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$12($focusedIndex$delegate);
    }

    public static final /* synthetic */ int access$DesktopLanguageScreen$lambda$15(MutableIntState $topFocus$delegate) {
        return DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$15($topFocus$delegate);
    }

    public static final /* synthetic */ int access$DesktopLanguageScreen$lambda$18(MutableIntState $neighbourFocus$delegate) {
        return DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$18($neighbourFocus$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$19(MutableIntState $neighbourFocus$delegate, int n) {
        void var1_1;
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$19($neighbourFocus$delegate, (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLanguageScreen$lambda$16(MutableIntState $topFocus$delegate, int n) {
        void var1_1;
        DesktopLanguageScreenKt.DesktopLanguageScreen$lambda$16($topFocus$delegate, (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var2_1;
        void var0;
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(4.0f);
        TitleShadow = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 26.0f, null);
        v1$iv$iv = Float.floatToRawIntBits(0.0f);
        v2$iv$iv = Float.floatToRawIntBits(2.0f);
        TextShade = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(var0 << 32 | var2_1 & 0xFFFFFFFFL)), 14.0f, null);
        CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f));
        RESUME_BANNER_HEIGHT = Dp.constructor-impl((float)46.0f);
        RESUME_BAR_WIDTH = Dp.constructor-impl((float)280.0f);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[UnlockAction.values().length];
            try {
                nArray[UnlockAction.SpendPoint.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UnlockAction.OpenPoints.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UnlockAction.Dismiss.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

