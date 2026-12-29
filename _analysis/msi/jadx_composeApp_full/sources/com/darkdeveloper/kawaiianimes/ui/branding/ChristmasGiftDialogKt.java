package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftStatus;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ChristmasGiftDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0007b\u0002\b\t¢\u0006\u0002\u0010\b\u001aO\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062&\b\u0002\u0010\r\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000eH\u0007b\u0002\b\tb\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a5\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#H\u0001b\u0002\b\tb\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010$\u001a'\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0003b\u0002\b\tb\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010(\u001aE\u0010)\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010*\u001a\u00020+2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\u0006\u0010&\u001a\u00020'H\u0003b\u0002\b\tb\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010,\u001a'\u0010-\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0003b\u0002\b\tb\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010(\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u0010\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006.²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u0002X\u008a\u008e\u0002"}, d2 = {"LocalChristmasGiftActive", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalChristmasGiftActive", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "rememberChristmasGiftStatus", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "enabled", "(ZLandroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "Landroidx/compose/runtime/Composable;", "ChristmasGiftHost", "", "status", "onReminder", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "Gold", "Landroidx/compose/ui/graphics/Color;", "J", "Night", "Crown", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "utcHour", "epochMs", "", "ChristmasGiftCelebration", "window", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "onContinue", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GiftArt", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "GiftCopy", "buttonFocus", "Landroidx/compose/ui/focus/FocusRequester;", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "GiftConfetti", "KawaiiAnimesKMP:composeApp", "visible"})
@SourceDebugExtension({"SMAP\nChristmasGiftDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGiftDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 16 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 17 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,235:1\n90#2:236\n88#2,4:237\n92#2:244\n90#2:261\n88#2,4:262\n92#2:269\n90#2:273\n88#2,4:274\n92#2:281\n1128#3,3:241\n1131#3,3:245\n1047#3,6:249\n1047#3,6:255\n1128#3,3:266\n1131#3,3:270\n1128#3,3:278\n1131#3,3:282\n1047#3,6:285\n1047#3,6:291\n1047#3,6:297\n1047#3,6:303\n1047#3,6:309\n1047#3,6:387\n1047#3,6:393\n1047#3,6:399\n1047#3,6:405\n75#4:248\n75#4:347\n70#5:315\n67#5,9:316\n77#5:352\n81#6,6:325\n88#6,6:340\n96#6:351\n81#6,6:361\n88#6,6:376\n96#6:385\n81#6,6:429\n88#6,6:444\n96#6:454\n81#6,6:467\n88#6,6:482\n96#6:492\n402#7,9:331\n411#7:346\n412#7,2:349\n402#7,9:367\n411#7,3:382\n402#7,9:435\n411#7:450\n412#7,2:452\n402#7,9:473\n411#7:488\n412#7,2:490\n142#8:348\n142#8:353\n142#8:354\n142#8:415\n142#8:416\n142#8:417\n142#8:418\n142#8:451\n142#8:456\n142#8:489\n142#8:504\n142#8:527\n87#9,6:355\n94#9:386\n87#9:457\n84#9,9:458\n94#9:493\n85#10:411\n85#10:412\n117#10,2:413\n99#11:419\n96#11,9:420\n106#11:455\n57#12:494\n61#12:497\n60#13:495\n70#13:498\n53#13,3:501\n53#13,3:516\n53#13,3:520\n23#14:496\n23#14:499\n30#15:500\n30#15:515\n145#16:505\n260#16,9:506\n270#16,4:523\n33#17:519\n*S KotlinDebug\n*F\n+ 1 ChristmasGiftDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGiftDialogKt\n*L\n75#1:236\n75#1:237,4\n75#1:244\n94#1:261\n94#1:262,4\n94#1:269\n95#1:273\n95#1:274,4\n95#1:281\n75#1:241,3\n75#1:245,3\n77#1:249,6\n85#1:255,6\n94#1:266,3\n94#1:270,3\n95#1:278,3\n95#1:282,3\n97#1:285,6\n98#1:291,6\n108#1:297,6\n126#1:303,6\n127#1:309,6\n206#1:387,6\n207#1:393,6\n215#1:399,6\n216#1:405,6\n76#1:248\n131#1:347\n128#1:315\n128#1:316,9\n128#1:352\n128#1:325,6\n128#1:340,6\n128#1:351\n177#1:361,6\n177#1:376,6\n177#1:385\n146#1:429,6\n146#1:444,6\n146#1:454\n151#1:467,6\n151#1:482,6\n151#1:492\n128#1:331,9\n128#1:346\n128#1:349,2\n177#1:367,9\n177#1:382,3\n146#1:435,9\n146#1:450\n146#1:452,2\n151#1:473,9\n151#1:488\n151#1:490,2\n135#1:348\n165#1:353\n177#1:354\n138#1:415\n139#1:416\n143#1:417\n146#1:418\n148#1:451\n151#1:456\n153#1:489\n224#1:504\n121#1:527\n177#1:355,6\n177#1:386\n151#1:457\n151#1:458,9\n151#1:493\n85#1:411\n97#1:412\n97#1:413,2\n146#1:419\n146#1:420,9\n146#1:455\n221#1:494\n222#1:497\n221#1:495\n222#1:498\n223#1:501,3\n228#1:516,3\n229#1:520,3\n221#1:496\n222#1:499\n223#1:500\n228#1:515\n225#1:505\n225#1:506,9\n225#1:523,4\n229#1:519\n*E\n"})
public final class ChristmasGiftDialogKt {
    private static final ProvidableCompositionLocal<Boolean> LocalChristmasGiftActive = CompositionLocalKt.staticCompositionLocalOf(ChristmasGiftDialogKt::LocalChristmasGiftActive$lambda$0);
    private static final long Gold = ColorKt.Color(4294956419L);
    private static final long Night = ColorKt.Color(4278783002L);
    private static final RoundedCornerShape Crown = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28.0f));

    private static final Unit ChristmasGiftHost$lambda$0(ChristmasGiftStatus $status, Function2 $onReminder, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGiftHost($status, $onReminder, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGiftHost$lambda$1(ChristmasGiftStatus $status, Function2 $onReminder, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGiftHost($status, $onReminder, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGiftHost$lambda$8(ChristmasGiftStatus $status, Function2 $onReminder, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGiftHost($status, $onReminder, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGiftCelebration$lambda$3(ChristmasGiftWindow $window, Function0 $onContinue, int $$changed, Composer $composer, int $force) {
        ChristmasGiftCelebration($window, $onContinue, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GiftArt$lambda$0(Modifier $modifier, int $$changed, Composer $composer, int $force) {
        GiftArt($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GiftCopy$lambda$1(ChristmasGiftWindow $window, FocusRequester $buttonFocus, Function0 $onContinue, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        GiftCopy($window, $buttonFocus, $onContinue, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GiftConfetti$lambda$4(Modifier $modifier, int $$changed, Composer $composer, int $force) {
        GiftConfetti($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalChristmasGiftActive() {
        return LocalChristmasGiftActive;
    }

    private static final boolean LocalChristmasGiftActive$lambda$0() {
        return false;
    }

    private static final ChristmasGiftStatus rememberChristmasGiftStatus$lambda$2(State<ChristmasGiftStatus> state) {
        return (ChristmasGiftStatus) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChristmasGiftHost$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit ChristmasGiftHost$lambda$6$0(ApplicationScope $applicationScope, MutableState $visible$delegate, AppSettingsRepository $settings, String $key) {
        ChristmasGiftHost$lambda$4($visible$delegate, false);
        BuildersKt.launch$default($applicationScope, (CoroutineContext) null, (CoroutineStart) null, new ChristmasGiftDialogKt$ChristmasGiftHost$close$1$1$1($settings, $key, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1228285945, startOffset = 5075, endOffset = 5138)
    @Composable
    private static final Unit ChristmasGiftHost$lambda$7(ChristmasGiftWindow $window, Function0 $close, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1228285945, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftHost.<anonymous> (ChristmasGiftDialog.kt:113)");
            }
            ChristmasGiftCelebration($window, $close, $composer, ChristmasGiftWindow.$stable);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String utcHour(long epochMs) {
        String strSubstring = TimeProviderKt.formatUtcMillis(epochMs).substring(11, 16);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1380054363, startOffset = 5379, endOffset = 7035)
    @Composable
    private static void ChristmasGiftCelebration(ChristmasGiftWindow window, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(function0, "onContinue");
        Composer $composer2 = $composer.startRestartGroup(1380054363);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(window) : $composer2.changedInstance(window) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380054363, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftCelebration (ChristmasGiftDialog.kt:124)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new FocusRequester();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            FocusRequester buttonFocus = (FocusRequester) obj;
            Object it$iv2 = Unit.INSTANCE;
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new ChristmasGiftDialogKt$ChristmasGiftCelebration$1$1(buttonFocus, null);
                it$iv2 = it$iv2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = objRememberedValue;
            }
            EffectsKt.LaunchedEffect(it$iv2, (Function2) obj2, $composer2, 6);
            Modifier modifier$iv = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280291629L)), Color.box-impl(Night), Color.box-impl(ColorKt.Color(4279442229L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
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
            BoxScope $this$ChristmasGiftCelebration_u24lambda_u242 = BoxScopeInstance.INSTANCE;
            CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (!((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                $composer2.startReplaceGroup(1628685197);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1628591980);
                GiftConfetti(TestTagKt.testTag($this$ChristmasGiftCelebration_u24lambda_u242.matchParentSize(Modifier.Companion), "ChristmasGiftConfetti"), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.safeDrawingPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(16.0f)), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(-278400257, true, (v3, v4, v5) -> {
                return ChristmasGiftCelebration$lambda$2$0(r5, r6, r7, v3, v4, v5);
            }, $composer2, 54), $composer2, 3120, 4);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ChristmasGiftCelebration$lambda$3(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -278400257, startOffset = 6020, endOffset = 7027)
    @Composable
    private static final Unit ChristmasGiftCelebration$lambda$2$0(ChristmasGiftWindow $window, FocusRequester $buttonFocus, Function0 $onContinue, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-278400257, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftCelebration.<anonymous>.<anonymous> (ChristmasGiftDialog.kt:137)");
            }
            boolean wide = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), Dp.constructor-impl(720.0f)) >= 0 && Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxHeight-D9Ej5fM(), Dp.constructor-impl(300.0f)) >= 0;
            Modifier card = ScrollKt.verticalScroll$default(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, wide ? Dp.constructor-impl(1000.0f) : Dp.constructor-impl(460.0f), 1, (Object) null), 0.0f, 1, (Object) null), Crown), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280295479L)), Color.box-impl(Night)}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Gold, 0.48f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Crown), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            if (wide) {
                $composer.startReplaceGroup(-239771663);
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(card, Dp.constructor-impl(20.0f));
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
                RowScope $this$ChristmasGiftCelebration_u24lambda_u242_u240_u240 = RowScopeInstance.INSTANCE;
                GiftArt(RowScope.weight$default($this$ChristmasGiftCelebration_u24lambda_u242_u240_u240, Modifier.Companion, 1.15f, false, 2, (Object) null), $composer, 0);
                Modifier modifier = PaddingKt.padding-3ABfNKs(RowScope.weight$default($this$ChristmasGiftCelebration_u24lambda_u242_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(16.0f));
                int i = ChristmasGiftWindow.$stable;
                GiftCopy($window, $buttonFocus, $onContinue, modifier, $composer, 48);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-239493531);
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(card, Dp.constructor-impl(14.0f));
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
                GiftArt(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer, 6);
                Modifier modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f));
                int i2 = ChristmasGiftWindow.$stable;
                GiftCopy($window, $buttonFocus, $onContinue, modifier2, $composer, 3120);
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1402446441, startOffset = 7057, endOffset = 7313)
    @Composable
    private static final void GiftArt(Modifier modifier, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1402446441);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1402446441, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.GiftArt (ChristmasGiftDialog.kt:160)");
            }
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getChristmas_gift_reward(Res.drawable.INSTANCE), $composer2, 0), (String) null, ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f))), (Alignment) null, ContentScale.Companion.getFillWidth(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return GiftArt$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 979681123, startOffset = 7335, endOffset = 8576)
    @Composable
    private static final void GiftCopy(ChristmasGiftWindow window, FocusRequester buttonFocus, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(979681123);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(window) : $composer2.changedInstance(window) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(buttonFocus) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(979681123, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.GiftCopy (ChristmasGiftDialog.kt:175)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            int $changed$iv = 432 | (14 & ($dirty >> 9));
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier);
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
            TextKt.Text-Nvy7gAk("Tu regalo de Navidad", (Modifier) null, Gold, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 390, 0, 131066);
            TextKt.Text-Nvy7gAk(window.getDurationHours() + " horas\nsin anuncios", (Modifier) null, ColorKt.Color(4294964447L), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineLarge(), $composer2, 1573248, 0, 129978);
            TextKt.Text-Nvy7gAk("El regalo ya está activo. Disfruta tus capítulos sin anuncios ni gastar puntos hasta las " + utcHour(window.getEndsAtMs()) + " UTC.", (Modifier) null, ColorKt.Color(4292467178L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), $composer2, 384, 0, 130042);
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, buttonFocus);
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(Gold, ColorKt.Color(4280816934L), 0L, 0L, $composer2, 24630, 12);
            ComposableSingletons$ChristmasGiftDialogKt composableSingletons$ChristmasGiftDialogKt = ComposableSingletons$ChristmasGiftDialogKt.INSTANCE;
            ButtonKt.Button(function0, modifierFocusRequester, false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ChristmasGiftDialogKt.lambda$1220484285, $composer2, 805306368 | (14 & ($dirty >> 6)), 492);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return GiftCopy$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 209487528, startOffset = 8716, endOffset = 9997)
    @Composable
    private static final void GiftConfetti(Modifier modifier, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Composer $composer2 = $composer.startRestartGroup(209487528);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(209487528, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.GiftConfetti (ChristmasGiftDialog.kt:204)");
            }
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Animatable progress = (Animatable) obj;
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Random random = RandomKt.Random(25);
                List colors = CollectionsKt.listOf(new Color[]{Color.box-impl(Gold), Color.box-impl(ColorKt.Color(4294930065L)), Color.box-impl(ColorKt.Color(4293783551L)), Color.box-impl(ColorKt.Color(4286635007L))});
                ArrayList arrayList = new ArrayList(78);
                for (int i = 0; i < 78; i++) {
                    int it = i;
                    arrayList.add(new GiftParticle(random.nextFloat(), 0.8f + random.nextFloat(), random.nextFloat(), 0.7f + random.nextFloat(), ((Color) colors.get(it % colors.size())).unbox-impl(), (byte) 0));
                }
                ArrayList value$iv2 = arrayList;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            List particles = (List) obj2;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = $composer2.changedInstance(progress);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new ChristmasGiftDialogKt$GiftConfetti$1$1(progress, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv2;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj3, $composer2, 6);
            Modifier modifier2 = modifier;
            boolean invalid$iv2 = $composer2.changedInstance(progress) | $composer2.changedInstance(particles);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v2) -> {
                    return GiftConfetti$lambda$3$0(r0, r1, v2);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv3;
            }
            CanvasKt.Canvas(modifier2, (Function1) obj4, $composer2, 14 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return GiftConfetti$lambda$4(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit GiftConfetti$lambda$3$0(Animatable $progress, List $particles, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float t = ((Number) $progress.getValue()).floatValue();
        if (t >= 1.0f) {
            return Unit.INSTANCE;
        }
        float opacity = RangesKt.coerceIn((1.0f - t) * 3.0f, 0.0f, 1.0f);
        Iterator it = $particles.iterator();
        while (it.hasNext()) {
            GiftParticle particle = (GiftParticle) it.next();
            float x = Float.intBitsToFloat((int) ($this$Canvas.getSize-NH-jbRc() >> 32)) * (particle.getX() + (0.055f * ((float) Math.sin(11.0f * (t + particle.getPhase())))));
            float y = Float.intBitsToFloat((int) $this$Canvas.getSize-NH-jbRc()) * ((t * particle.getSpeed()) - (particle.getPhase() * 0.55f));
            long v1$iv$iv = Float.floatToRawIntBits(x);
            long v2$iv$iv = Float.floatToRawIntBits(y);
            long center = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float radius = $this$Canvas.toPx-0680j_4(Dp.constructor-impl(5.0f)) * particle.getSize();
            float degrees$iv = (730.0f * t) + (360.0f * particle.getPhase());
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$Canvas.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(degrees$iv, center);
                long j = Color.copy-wmQWz5c$default(particle.m922getColor0d7_KjU(), opacity, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                float y$iv = radius / 2.0f;
                long v1$iv$iv2 = Float.floatToRawIntBits(radius);
                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
                long j2 = Offset.minus-MK-Hz9U(center, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
                float width$iv = radius * 2.0f;
                long v1$iv$iv3 = Float.floatToRawIntBits(width$iv);
                long v2$iv$iv3 = Float.floatToRawIntBits(radius);
                DrawScope.drawRect-n-J9OG0$default($this$Canvas, j, j2, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            } catch (Throwable th) {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -774775528, startOffset = 3311, endOffset = 3883)
    @Composable
    public static final ChristmasGiftStatus rememberChristmasGiftStatus(boolean enabled, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        $composer.startReplaceGroup(-774775528);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-774775528, 0, -1, "com.darkdeveloper.kawaiianimes.ui.branding.rememberChristmasGiftStatus (ChristmasGiftDialog.kt:72)");
        }
        if (!enabled) {
            ChristmasGiftStatus christmasGiftStatus = new ChristmasGiftStatus(null, null, 3);
            $composer.endReplaceGroup();
            return christmasGiftStatus;
        }
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(ChristmasGiftGate.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        ChristmasGiftGate gate = (ChristmasGiftGate) obj;
        CompositionLocal this_$iv = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        Lifecycle lifecycle = ((LifecycleOwner) $composer.consume(this_$iv)).getLifecycle();
        ChristmasGiftGate christmasGiftGate = gate;
        Object it$iv = lifecycle;
        boolean invalid$iv = $composer.changedInstance(lifecycle) | $composer.changedInstance(gate);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv = (Function2) new ChristmasGiftDialogKt$rememberChristmasGiftStatus$1$1(lifecycle, gate, null);
            christmasGiftGate = christmasGiftGate;
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv);
            obj2 = value$iv;
        } else {
            obj2 = it$iv2;
        }
        EffectsKt.LaunchedEffect(christmasGiftGate, it$iv, (Function2) obj2, $composer, ChristmasGiftGate.$stable);
        boolean invalid$iv2 = $composer.changed(gate);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv2 = gate.observe();
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv3;
        }
        ChristmasGiftStatus christmasGiftStatus2 = new ChristmasGiftStatus(null, null, 3);
        int i = ChristmasGiftStatus.$stable;
        ChristmasGiftStatus christmasGiftStatus3 = (ChristmasGiftStatus) FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, christmasGiftStatus2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 14).getValue();
        $composer.endReplaceGroup();
        return christmasGiftStatus3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0346  */
    /* JADX WARN: Code duplicated, block: B:106:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x021b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0279  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fd  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1352118960, startOffset = 3897, endOffset = 5146)
    @Composable
    public static final void ChristmasGiftHost(ChristmasGiftStatus status, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ChristmasGiftWindow active;
        ChristmasGiftWindow window;
        boolean z2;
        boolean isReminder;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj;
        AppSettingsRepository settings;
        Scope scope$iv2;
        boolean invalid$iv$iv2;
        Object obj2;
        ApplicationScope applicationScope;
        String str;
        String key;
        boolean invalid$iv;
        Object obj3;
        State state;
        String str2;
        boolean z3;
        boolean invalid$iv2;
        Object obj4;
        boolean invalid$iv3;
        Object obj5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(-1352118960);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(status) : $composer2.changedInstance(status) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = ($changed & 64) == 0 ? $composer2.changed(function2) : $composer2.changedInstance(function2) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    function2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1352118960, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftHost (ChristmasGiftDialog.kt:89)");
                }
                active = status.getActive();
                if (active == null) {
                    active = status.getUpcoming();
                    if (active == null) {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function3 = function2;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                                return ChristmasGiftHost$lambda$0(r1, r2, r3, r4, v4, v5);
                            });
                            return;
                        }
                        return;
                    }
                }
                window = active;
                if (status.getActive() == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                isReminder = z2;
                if (!z2 && function2 == null) {
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup3 != null) {
                        Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function4 = function2;
                        scopeUpdateScopeEndRestartGroup3.updateScope((v4, v5) -> {
                            return ChristmasGiftHost$lambda$1(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv = $composer2.rememberedValue();
                if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv);
                    obj = value$iv$iv;
                } else {
                    obj = it$iv$iv;
                }
                settings = (AppSettingsRepository) obj;
                scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
                Object it$iv$iv2 = $composer2.rememberedValue();
                if (!invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv2);
                    obj2 = value$iv$iv2;
                } else {
                    obj2 = it$iv$iv2;
                }
                applicationScope = (ApplicationScope) obj2;
                String id = window.getId();
                if (isReminder) {
                    str = "reminder";
                } else {
                    str = "reward";
                }
                key = id + ":" + str;
                invalid$iv = $composer2.changed(key);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj3 = value$iv;
                } else {
                    obj3 = it$iv;
                }
                state = (MutableState) obj3;
                str2 = key;
                boolean zChangedInstance = $composer2.changedInstance(settings) | $composer2.changed(key) | $composer2.changed(isReminder);
                if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(function2))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = zChangedInstance | z3 | $composer2.changedInstance(window) | $composer2.changed(state);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new ChristmasGiftDialogKt$ChristmasGiftHost$2$1(settings, key, isReminder, function2, window, state, null);
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj4 = value$iv2;
                } else {
                    obj4 = it$iv2;
                }
                EffectsKt.LaunchedEffect(str2, (Function2) obj4, $composer2, 0);
                if (((Boolean) state.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(1523246915);
                    invalid$iv3 = $composer2.changed(state) | $composer2.changedInstance(applicationScope) | $composer2.changedInstance(settings) | $composer2.changed(key);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return ChristmasGiftHost$lambda$6$0(r0, r1, r2, r3);
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        obj5 = value$iv3;
                    } else {
                        obj5 = it$iv3;
                    }
                    Function0 close = (Function0) obj5;
                    Dialog_skikoKt.Dialog(close, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1228285945, true, (v2, v3) -> {
                        return ChristmasGiftHost$lambda$7(r4, r5, v2, v3);
                    }, $composer2, 54), $composer2, 432, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1523568850);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function5 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ChristmasGiftHost$lambda$8(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                function2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1352118960, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGiftHost (ChristmasGiftDialog.kt:89)");
            }
            active = status.getActive();
            if (active == null) {
                active = status.getUpcoming();
                if (active == null) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function6 = function2;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                            return ChristmasGiftHost$lambda$0(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
            }
            window = active;
            if (status.getActive() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            isReminder = z2;
            if (!z2) {
            }
            scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv3 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv3);
                obj = value$iv$iv3;
            } else {
                Object value$iv$iv4 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv4);
                obj = value$iv$iv4;
            }
            settings = (AppSettingsRepository) obj;
            scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv4 = $composer2.rememberedValue();
            if (invalid$iv$iv2) {
                Object value$iv$iv5 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv5);
                obj2 = value$iv$iv5;
            } else {
                Object value$iv$iv6 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv6);
                obj2 = value$iv$iv6;
            }
            applicationScope = (ApplicationScope) obj2;
            String id2 = window.getId();
            if (isReminder) {
                str = "reminder";
            } else {
                str = "reward";
            }
            key = id2 + ":" + str;
            invalid$iv = $composer2.changed(key);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj3 = value$iv4;
            } else {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj3 = value$iv5;
            }
            state = (MutableState) obj3;
            str2 = key;
            boolean zChangedInstance2 = $composer2.changedInstance(settings) | $composer2.changed(key) | $composer2.changed(isReminder);
            if (($dirty & 112) != 32) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv2 = zChangedInstance2 | z3 | $composer2.changedInstance(window) | $composer2.changed(state);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv6 = (Function2) new ChristmasGiftDialogKt$ChristmasGiftHost$2$1(settings, key, isReminder, function2, window, state, null);
                str2 = str2;
                $composer2.updateRememberedValue(value$iv6);
                obj4 = value$iv6;
            } else {
                Object value$iv7 = (Function2) new ChristmasGiftDialogKt$ChristmasGiftHost$2$1(settings, key, isReminder, function2, window, state, null);
                str2 = str2;
                $composer2.updateRememberedValue(value$iv7);
                obj4 = value$iv7;
            }
            EffectsKt.LaunchedEffect(str2, (Function2) obj4, $composer2, 0);
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(1523246915);
                invalid$iv3 = $composer2.changed(state) | $composer2.changedInstance(applicationScope) | $composer2.changedInstance(settings) | $composer2.changed(key);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv8 = () -> {
                        return ChristmasGiftHost$lambda$6$0(r0, r1, r2, r3);
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    obj5 = value$iv8;
                } else {
                    Object value$iv9 = () -> {
                        return ChristmasGiftHost$lambda$6$0(r0, r1, r2, r3);
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    obj5 = value$iv9;
                }
                Function0 close2 = (Function0) obj5;
                Dialog_skikoKt.Dialog(close2, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1228285945, true, (v2, v3) -> {
                    return ChristmasGiftHost$lambda$7(r4, r5, v2, v3);
                }, $composer2, 54), $composer2, 432, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1523568850);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function7 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ChristmasGiftHost$lambda$8(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
