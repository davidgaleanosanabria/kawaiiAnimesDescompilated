package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CalendarDateWithHoliday.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDateWithHolidayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007b\u0002\b\bb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\t¨\u0006\r"}, d2 = {"CalendarDateWithHoliday", "", "specialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "selected", "", "date", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCalendarDateWithHoliday.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarDateWithHoliday.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDateWithHolidayKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,72:1\n1047#2,6:73\n81#3:79\n79#3,8:80\n88#3,6:97\n81#3,6:115\n88#3,6:130\n96#3:139\n81#3,6:152\n88#3,6:167\n96#3:176\n96#3:180\n402#4,9:88\n411#4:103\n402#4,9:121\n411#4,3:136\n402#4,9:158\n411#4,3:173\n412#4,2:178\n70#5:104\n66#5,10:105\n77#5:140\n87#6:141\n83#6,10:142\n94#6:177\n*S KotlinDebug\n*F\n+ 1 CalendarDateWithHoliday.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDateWithHolidayKt\n*L\n52#1:73,6\n29#1:79\n29#1:80,8\n29#1:97,6\n31#1:115,6\n31#1:130,6\n31#1:139\n32#1:152,6\n32#1:167,6\n32#1:176\n29#1:180\n29#1:88,9\n29#1:103\n31#1:121,9\n31#1:136,3\n32#1:158,9\n32#1:173,3\n29#1:178,2\n31#1:104\n31#1:105,10\n31#1:140\n32#1:141\n32#1:142,10\n32#1:177\n*E\n"})
public final class CalendarDateWithHolidayKt {
    private static final Unit CalendarDateWithHoliday$lambda$0(ChristmasSpecialDay $specialDay, boolean $selected, Function2 $date, int $$changed, Composer $composer, int $force) {
        CalendarDateWithHoliday($specialDay, $selected, $date, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CalendarDateWithHoliday$lambda$3(ChristmasSpecialDay $specialDay, boolean $selected, Function2 $date, int $$changed, Composer $composer, int $force) {
        CalendarDateWithHoliday($specialDay, $selected, $date, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -1246362744, startOffset = 798, endOffset = 2799)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void CalendarDateWithHoliday(ChristmasSpecialDay specialDay, boolean selected, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(function2, "date");
        Composer $composer2 = $composer.startRestartGroup(-1246362744);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(specialDay) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1246362744, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarDateWithHoliday (CalendarDateWithHoliday.kt:23)");
            }
            if (specialDay == null) {
                $composer2.startReplaceGroup(-400076683);
                function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 6)));
                $composer2.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return CalendarDateWithHoliday$lambda$0(r1, r2, r3, r4, v4, v5);
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-400041126);
            $composer2.endReplaceGroup();
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (MeasurePolicy) new MeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarDateWithHolidayKt$CalendarDateWithHoliday$3$1
                    public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends IntrinsicMeasurable> list, int height) {
                        return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends IntrinsicMeasurable> list, int width) {
                        return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                    }

                    public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends IntrinsicMeasurable> list, int height) {
                        return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends IntrinsicMeasurable> list, int width) {
                        return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                    }

                    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                    public final MeasureResult m1041measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends Measurable> list, long constraints) {
                        int iCoerceAtLeast;
                        Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                        Intrinsics.checkNotNullParameter(list, "measurables");
                        long loose = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                        Placeable number = list.get(0).measure-BRTryo0(loose);
                        int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(Dp.constructor-impl(6.0f));
                        if (Constraints.getHasBoundedWidth-impl(loose)) {
                            iCoerceAtLeast = RangesKt.coerceAtLeast((Constraints.getMaxWidth-impl(loose) - number.getWidth()) - gap, 0);
                        } else {
                            iCoerceAtLeast = Integer.MAX_VALUE;
                        }
                        int captionWidth = iCoerceAtLeast;
                        Placeable caption = list.get(1).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(loose, 0, captionWidth, 0, number.getHeight(), 5, (Object) null));
                        int contentWidth = number.getWidth() + (caption.getWidth() > 0 ? gap + caption.getWidth() : 0);
                        int width = ConstraintsKt.constrainWidth-K40F9xA(constraints, contentWidth);
                        int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, number.getHeight());
                        return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v6) -> {
                            return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, v6);
                        }, 4, (Object) null);
                    }

                    private static final Unit measure_3p2s80s$lambda$0(int $width, int $contentWidth, Placeable $number, int $height, Placeable $caption, int $gap, Placeable.PlacementScope $this$layout) {
                        Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                        int start = ($width - $contentWidth) / 2;
                        Placeable.PlacementScope.placeRelative$default($this$layout, $number, start, ($height - $number.getHeight()) / 2, 0.0f, 4, (Object) null);
                        Placeable.PlacementScope.placeRelative$default($this$layout, $caption, start + $number.getWidth() + $gap, ($height - $caption.getHeight()) / 2, 0.0f, 4, (Object) null);
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MeasurePolicy measurePolicy$iv = (MeasurePolicy) obj;
            Modifier modifier$iv = Modifier.Companion;
            int compositeKeyHash$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv, localMap$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv, Integer.valueOf(compositeKeyHash$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv, materialized$iv, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 6)));
            $composer2.endNode();
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("✦ " + specialDay.getTitle(), (Modifier) null, selected ? Color.Companion.getWhite-0d7_KjU() : ColorKt.Color(4294956367L), (TextAutoSize) null, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 25008, 239530);
            TextKt.Text-Nvy7gAk(specialDay.getSubtitle(), (Modifier) null, selected ? Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(ColorKt.Color(4294959234L), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(9), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(10), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 25008, 239594);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                return CalendarDateWithHoliday$lambda$3(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
