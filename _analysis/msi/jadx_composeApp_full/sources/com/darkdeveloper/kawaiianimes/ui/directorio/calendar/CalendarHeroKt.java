package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.StarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CalendarHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a\u0091\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0012\u001aa\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010 ¨\u0006!²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002"}, d2 = {"CalendarHero", "", "days", "", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "counts", "", "", "selected", "focusedByKeys", "", "onlyFollowed", "followedCount", "onToggleFollowed", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "onBack", "(Ljava/util/List;Ljava/util/Map;IZZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DayTab", "day", "count", "focused", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "specialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "(Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;IZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;", "ring", "scale", ""})
@SourceDebugExtension({"SMAP\nCalendarHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarHero.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,161:1\n142#2:162\n142#2:163\n142#2:195\n142#2:229\n142#2:269\n142#2:318\n142#2:319\n142#2:326\n142#2:333\n142#2:334\n142#2:363\n142#2:397\n87#3:164\n85#3,8:165\n87#3:230\n85#3,8:231\n94#3:264\n94#3:317\n87#3,6:335\n94#3:405\n81#4,6:173\n88#4,6:188\n81#4,6:207\n88#4,6:222\n81#4,6:239\n88#4,6:254\n96#4:263\n96#4:267\n81#4,6:279\n88#4,6:294\n96#4:312\n96#4:316\n81#4,6:341\n88#4,6:356\n81#4,6:375\n88#4,6:390\n96#4:400\n96#4:404\n402#5,9:179\n411#5:194\n402#5,9:213\n411#5:228\n402#5,9:245\n411#5,3:260\n412#5,2:265\n402#5,9:285\n411#5:300\n412#5,2:310\n412#5,2:314\n402#5,9:347\n411#5:362\n402#5,9:381\n411#5:396\n412#5,2:398\n412#5,2:402\n99#6:196\n95#6,10:197\n106#6:268\n99#6:270\n97#6,8:271\n106#6:313\n99#6:364\n95#6,10:365\n106#6:401\n75#7:301\n2199#8:302\n2200#8:309\n1047#9,6:303\n1047#9,6:320\n1047#9,6:327\n85#10:406\n85#10:407\n85#10:408\n*S KotlinDebug\n*F\n+ 1 CalendarHero.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarHeroKt\n*L\n58#1:162\n59#1:163\n61#1:195\n63#1:229\n78#1:269\n105#1:318\n120#1:319\n130#1:326\n132#1:333\n134#1:334\n140#1:363\n155#1:397\n54#1:164\n54#1:165,8\n63#1:230\n63#1:231,8\n63#1:264\n54#1:317\n122#1:335,6\n122#1:405\n54#1:173,6\n54#1:188,6\n61#1:207,6\n61#1:222,6\n63#1:239,6\n63#1:254,6\n63#1:263\n61#1:267\n78#1:279,6\n78#1:294,6\n78#1:312\n54#1:316\n122#1:341,6\n122#1:356,6\n140#1:375,6\n140#1:390,6\n140#1:400\n122#1:404\n54#1:179,9\n54#1:194\n61#1:213,9\n61#1:228\n63#1:245,9\n63#1:260,3\n61#1:265,2\n78#1:285,9\n78#1:300\n78#1:310,2\n54#1:314,2\n122#1:347,9\n122#1:362\n140#1:381,9\n140#1:396\n140#1:398,2\n122#1:402,2\n61#1:196\n61#1:197,10\n61#1:268\n78#1:270\n78#1:271,8\n78#1:313\n140#1:364\n140#1:365,10\n140#1:401\n79#1:301\n80#1:302\n80#1:309\n86#1:303,6\n124#1:320,6\n131#1:327,6\n106#1:406\n119#1:407\n121#1:408\n*E\n"})
public final class CalendarHeroKt {
    private static final Unit CalendarHero$lambda$1(List $days, Map $counts, int $selected, boolean $focusedByKeys, boolean $onlyFollowed, int $followedCount, Function0 $onToggleFollowed, Function1 $onSelect, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        CalendarHero($days, $counts, $selected, $focusedByKeys, $onlyFollowed, $followedCount, $onToggleFollowed, $onSelect, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DayTab$lambda$6(CalendarDay $day, int $count, boolean $selected, boolean $focused, Function0 $onClick, Modifier $modifier, ChristmasSpecialDay $specialDay, int $$changed, int $$default, Composer $composer, int $force) {
        DayTab($day, $count, $selected, $focused, $onClick, $modifier, $specialDay, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 68040075, startOffset = 2027, endOffset = 4423)
    @Composable
    public static final void CalendarHero(List<CalendarDay> list, Map<Integer, Integer> map, int selected, boolean focusedByKeys, boolean onlyFollowed, int followedCount, Function0<Unit> function0, Function1<? super Integer, Unit> function1, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "days");
        Intrinsics.checkNotNullParameter(map, "counts");
        Intrinsics.checkNotNullParameter(function0, "onToggleFollowed");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(function2, "onBack");
        Composer $composer2 = $composer.startRestartGroup(68040075);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(map) : $composer2.changedInstance(map) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focusedByKeys) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(onlyFollowed) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(followedCount) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (!$composer2.shouldExecute(($dirty & 38347923) != 38347922, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(68040075, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarHero (CalendarHero.kt:52)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280949565L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(36.0f), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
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
            RowScope $this$CalendarHero_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            DesktopScreenControlsKt.m968ControlChipRFMEUTM("Volver", function2, null, ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Esc", false, 0L, $composer2, 24582 | (112 & ($dirty >> 21)), 100);
            Modifier modifier$iv3 = RowScope.weight$default($this$CalendarHero_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Calendario de emisión", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(36), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("Disponibles en el catálogo y próximos capítulos previstos", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            $composer2.endNode();
            DesktopScreenControlsKt.m968ControlChipRFMEUTM(onlyFollowed ? "Siguiendo (" + followedCount + ") ✓" : "Siguiendo (" + followedCount + ")", function0, null, StarKt.getStar(Icons.Rounded.INSTANCE), "F", false, onlyFollowed ? ColorKt.Color(4294956367L) : Color.Companion.getWhite-0d7_KjU(), $composer2, 24576 | (112 & ($dirty >> 15)), 36);
            KeyCapKt.KeyCap("← →", null, 11.0f, $composer2, 390, 2);
            TextKt.Text-Nvy7gAk("cambiar de día", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            KeyCapKt.KeyCap("1-7", null, 11.0f, $composer2, 390, 2);
            $composer2.endNode();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = horizontal;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
            RowScope $this$CalendarHero_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
            CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            boolean decorations = ((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations();
            $composer2.startReplaceGroup(-859388754);
            for (CalendarDay day : list) {
                Integer num = map.get(Integer.valueOf(day.getNumber()));
                int iIntValue = num != null ? num.intValue() : 0;
                boolean z = day.getNumber() == selected;
                boolean z2 = focusedByKeys && day.getNumber() == selected;
                ChristmasSpecialDay christmasSpecialDay = decorations ? ChristmasDecorKt.christmasSpecialDay(day.getMonth(), day.getDayOfMonth()) : null;
                Modifier modifierWeight$default = RowScope.weight$default($this$CalendarHero_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                CalendarDay calendarDay = day;
                int i = iIntValue;
                boolean z3 = z;
                boolean z4 = z2;
                boolean invalid$iv = (($dirty & 29360128) == 8388608) | $composer2.changedInstance(day);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return CalendarHero$lambda$0$1$0$0$0(r0, r1);
                    };
                    calendarDay = calendarDay;
                    i = i;
                    z3 = z3;
                    z4 = z4;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                DayTab(calendarDay, i, z3, z4, (Function0) obj, modifierWeight$default, christmasSpecialDay, $composer2, CalendarDay.$stable, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return CalendarHero$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final Unit CalendarHero$lambda$0$1$0$0$0(Function1 $onSelect, CalendarDay $day) {
        $onSelect.invoke(Integer.valueOf($day.getNumber()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0258  */
    /* JADX WARN: Code duplicated, block: B:104:0x029e  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:112:0x0386  */
    /* JADX WARN: Code duplicated, block: B:115:0x039a  */
    /* JADX WARN: Code duplicated, block: B:116:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x041f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0424  */
    /* JADX WARN: Code duplicated, block: B:123:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x050a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0516  */
    /* JADX WARN: Code duplicated, block: B:130:0x057a  */
    /* JADX WARN: Code duplicated, block: B:131:0x057f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0591  */
    /* JADX WARN: Code duplicated, block: B:135:0x0596  */
    /* JADX WARN: Code duplicated, block: B:138:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:141:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0609  */
    /* JADX WARN: Code duplicated, block: B:145:0x0612  */
    /* JADX WARN: Code duplicated, block: B:147:0x0658  */
    /* JADX WARN: Code duplicated, block: B:151:0x067f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0691  */
    /* JADX WARN: Code duplicated, block: B:157:0x06ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0209  */
    /* JADX WARN: Code duplicated, block: B:95:0x020e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -41515792, startOffset = 4445, endOffset = 7321)
    @Composable
    private static final void DayTab(CalendarDay day, int count, boolean selected, boolean focused, Function0<Unit> function0, Modifier modifier, ChristmasSpecialDay specialDay, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Shape shape;
        long jM960getBrand0d7_KjU;
        long j;
        long idleBorder;
        long j2;
        State ring$delegate;
        float f;
        float borderWidth;
        float f2;
        State scale$delegate;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj;
        Modifier modifier3;
        Modifier modifierThen;
        Object it$iv;
        Object obj2;
        Function0 factory$iv$iv$iv;
        float f3;
        Function0 factory$iv$iv$iv2;
        String str;
        float f4;
        long jM960getBrand0d7_KjU2;
        long jM960getBrand0d7_KjU3;
        float f5;
        Composer $composer2 = $composer.startRestartGroup(-41515792);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(day) : $composer2.changedInstance(day) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(modifier) ? 131072 : 65536;
        }
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(specialDay) ? 1048576 : 524288;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 64) != 0) {
                    specialDay = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-41515792, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DayTab (CalendarHero.kt:103)");
                }
                shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f));
                if (selected) {
                    DesktopColors desktopColors = DesktopColors.INSTANCE;
                    jM960getBrand0d7_KjU = DesktopColors.m960getBrand0d7_KjU();
                } else {
                    jM960getBrand0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM960getBrand0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "dayBackground", (Function1) null, $composer2, 432, 8);
                if (specialDay != null) {
                    long jColor = ColorKt.Color(4294956367L);
                    if (selected) {
                        f5 = 0.65f;
                    } else {
                        f5 = 0.42f;
                    }
                    j = Color.copy-wmQWz5c$default(jColor, f5, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                idleBorder = j;
                if (focused) {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j2 = idleBorder;
                }
                ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "dayRing", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    if (specialDay != null) {
                        f = Dp.constructor-impl(1.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                } else {
                    f = Dp.constructor-impl(2.0f);
                }
                borderWidth = f;
                if (selected) {
                    f2 = 1.04f;
                } else {
                    f2 = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "dayScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = modifier;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return DayTab$lambda$3$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                Modifier modifier4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj), shape), DayTab$lambda$0(background$delegate), (Shape) null, 2, (Object) null);
                if (Dp.compareTo-0680j_4(borderWidth, Dp.constructor-impl(0.0f)) > 0) {
                    modifier3 = BorderKt.border-xT4_qwU(Modifier.Companion, borderWidth, DayTab$lambda$1(ring$delegate), shape);
                } else {
                    modifier3 = Modifier.Companion;
                }
                modifierThen = modifier4.then(modifier3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    modifierThen = modifierThen;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifierThen, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(12.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                String upperCase = day.getShortName().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                long j3 = Color.Companion.getWhite-0d7_KjU();
                if (selected) {
                    f3 = 0.9f;
                } else {
                    f3 = 0.6f;
                }
                TextKt.Text-Nvy7gAk(upperCase, (Modifier) null, Color.copy-wmQWz5c$default(j3, f3, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.2d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102260736, 0, 261802);
                CalendarDateWithHolidayKt.CalendarDateWithHoliday(specialDay, selected, ComposableLambdaKt.rememberComposableLambda(1692758335, true, (v1, v2) -> {
                    return DayTab$lambda$5$0(r4, v1, v2);
                }, $composer2, 54), $composer2, 384 | (14 & ($dirty >> 18)) | (112 & ($dirty >> 3)));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv2 = Modifier.Companion;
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (count == 1) {
                    str = "anime";
                } else {
                    str = "animes";
                }
                String str2 = count + " " + str;
                long j4 = Color.Companion.getWhite-0d7_KjU();
                if (selected) {
                    f4 = 0.95f;
                } else {
                    f4 = 0.55f;
                }
                TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.copy-wmQWz5c$default(j4, f4, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 0, 262122);
                if (day.isToday()) {
                    $composer2.startReplaceGroup(-979548702);
                    if (selected) {
                        DesktopColors desktopColors2 = DesktopColors.INSTANCE;
                        jM960getBrand0d7_KjU2 = DesktopColors.m960getBrand0d7_KjU();
                    } else {
                        jM960getBrand0d7_KjU2 = Color.Companion.getWhite-0d7_KjU();
                    }
                    long j5 = jM960getBrand0d7_KjU2;
                    long sp = TextUnitKt.getSp(9);
                    FontWeight black = FontWeight.Companion.getBlack();
                    Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50));
                    if (selected) {
                        jM960getBrand0d7_KjU3 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        DesktopColors desktopColors3 = DesktopColors.INSTANCE;
                        jM960getBrand0d7_KjU3 = DesktopColors.m960getBrand0d7_KjU();
                    }
                    TextKt.Text-Nvy7gAk("HOY", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(modifierClip, jM960getBrand0d7_KjU3, (Shape) null, 2, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(1.0f)), j5, (TextAutoSize) null, sp, (FontStyle) null, black, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597446, 0, 262056);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-979083144);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ChristmasSpecialDay christmasSpecialDay = specialDay;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DayTab$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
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
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 64) != 0) {
                specialDay = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-41515792, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DayTab (CalendarHero.kt:103)");
            }
            shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f));
            if (selected) {
                DesktopColors desktopColors4 = DesktopColors.INSTANCE;
                jM960getBrand0d7_KjU = DesktopColors.m960getBrand0d7_KjU();
            } else {
                jM960getBrand0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(jM960getBrand0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "dayBackground", (Function1) null, $composer2, 432, 8);
            if (specialDay != null) {
                long jColor2 = ColorKt.Color(4294956367L);
                if (selected) {
                    f5 = 0.65f;
                } else {
                    f5 = 0.42f;
                }
                j = Color.copy-wmQWz5c$default(jColor2, f5, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            idleBorder = j;
            if (focused) {
                j2 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j2 = idleBorder;
            }
            ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "dayRing", (Function1) null, $composer2, 432, 8);
            if (focused) {
                if (specialDay != null) {
                    f = Dp.constructor-impl(1.0f);
                } else {
                    f = Dp.constructor-impl(0.0f);
                }
            } else {
                f = Dp.constructor-impl(2.0f);
            }
            borderWidth = f;
            if (selected) {
                f2 = 1.04f;
            } else {
                f2 = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f2, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "dayScale", (Function1) null, $composer2, 3072, 20);
            modifier2 = modifier;
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv3 = (v1) -> {
                    return DayTab$lambda$3$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (v1) -> {
                    return DayTab$lambda$3$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            Modifier modifier5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj), shape), DayTab$lambda$0(background$delegate2), (Shape) null, 2, (Object) null);
            if (Dp.compareTo-0680j_4(borderWidth, Dp.constructor-impl(0.0f)) > 0) {
                modifier3 = BorderKt.border-xT4_qwU(Modifier.Companion, borderWidth, DayTab$lambda$1(ring$delegate), shape);
            } else {
                modifier3 = Modifier.Companion;
            }
            modifierThen = modifier5.then(modifier3);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                modifierThen = modifierThen;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv;
            }
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifierThen, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(8.0f), Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            String upperCase2 = day.getShortName().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            long j6 = Color.Companion.getWhite-0d7_KjU();
            if (selected) {
                f3 = 0.9f;
            } else {
                f3 = 0.6f;
            }
            TextKt.Text-Nvy7gAk(upperCase2, (Modifier) null, Color.copy-wmQWz5c$default(j6, f3, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.2d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102260736, 0, 261802);
            CalendarDateWithHolidayKt.CalendarDateWithHoliday(specialDay, selected, ComposableLambdaKt.rememberComposableLambda(1692758335, true, (v1, v2) -> {
                return DayTab$lambda$5$0(r4, v1, v2);
            }, $composer2, 54), $composer2, 384 | (14 & ($dirty >> 18)) | (112 & ($dirty >> 3)));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (count == 1) {
                str = "anime";
            } else {
                str = "animes";
            }
            String str3 = count + " " + str;
            long j7 = Color.Companion.getWhite-0d7_KjU();
            if (selected) {
                f4 = 0.95f;
            } else {
                f4 = 0.55f;
            }
            TextKt.Text-Nvy7gAk(str3, (Modifier) null, Color.copy-wmQWz5c$default(j7, f4, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 0, 262122);
            if (day.isToday()) {
                $composer2.startReplaceGroup(-979548702);
                if (selected) {
                    DesktopColors desktopColors5 = DesktopColors.INSTANCE;
                    jM960getBrand0d7_KjU2 = DesktopColors.m960getBrand0d7_KjU();
                } else {
                    jM960getBrand0d7_KjU2 = Color.Companion.getWhite-0d7_KjU();
                }
                long j8 = jM960getBrand0d7_KjU2;
                long sp2 = TextUnitKt.getSp(9);
                FontWeight black2 = FontWeight.Companion.getBlack();
                Modifier modifierClip2 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50));
                if (selected) {
                    jM960getBrand0d7_KjU3 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    DesktopColors desktopColors6 = DesktopColors.INSTANCE;
                    jM960getBrand0d7_KjU3 = DesktopColors.m960getBrand0d7_KjU();
                }
                TextKt.Text-Nvy7gAk("HOY", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(modifierClip2, jM960getBrand0d7_KjU3, (Shape) null, 2, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(1.0f)), j8, (TextAutoSize) null, sp2, (FontStyle) null, black2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597446, 0, 262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-979083144);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ChristmasSpecialDay christmasSpecialDay2 = specialDay;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DayTab$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final long DayTab$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long DayTab$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float DayTab$lambda$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit DayTab$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(DayTab$lambda$2($scale$delegate));
        $this$graphicsLayer.setScaleY(DayTab$lambda$2($scale$delegate));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1692758335, startOffset = 6317, endOffset = 6442)
    @Composable
    private static final Unit DayTab$lambda$5$0(CalendarDay $day, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1692758335, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DayTab.<anonymous>.<anonymous> (CalendarHero.kt:137)");
            }
            TextKt.Text-Nvy7gAk(String.valueOf($day.getDayOfMonth()), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
