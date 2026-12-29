/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
 *  androidx.compose.material.icons.rounded.StarKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarDateWithHolidayKt;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarDay;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a\u0091\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0012\u001aa\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010 \u00a8\u0006!\u00b2\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002\u00b2\u0006\n\u0010$\u001a\u00020#X\u008a\u0084\u0002\u00b2\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002"}, d2={"CalendarHero", "", "days", "", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "counts", "", "", "selected", "focusedByKeys", "", "onlyFollowed", "followedCount", "onToggleFollowed", "Lkotlin/Function0;", "onSelect", "Lkotlin/Function1;", "onBack", "(Ljava/util/List;Ljava/util/Map;IZZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DayTab", "day", "count", "focused", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "specialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "(Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;IZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "background", "Landroidx/compose/ui/graphics/Color;", "ring", "scale", ""})
@SourceDebugExtension(value={"SMAP\nCalendarHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarHero.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,161:1\n142#2:162\n142#2:163\n142#2:195\n142#2:229\n142#2:269\n142#2:318\n142#2:319\n142#2:326\n142#2:333\n142#2:334\n142#2:363\n142#2:397\n87#3:164\n85#3,8:165\n87#3:230\n85#3,8:231\n94#3:264\n94#3:317\n87#3,6:335\n94#3:405\n81#4,6:173\n88#4,6:188\n81#4,6:207\n88#4,6:222\n81#4,6:239\n88#4,6:254\n96#4:263\n96#4:267\n81#4,6:279\n88#4,6:294\n96#4:312\n96#4:316\n81#4,6:341\n88#4,6:356\n81#4,6:375\n88#4,6:390\n96#4:400\n96#4:404\n402#5,9:179\n411#5:194\n402#5,9:213\n411#5:228\n402#5,9:245\n411#5,3:260\n412#5,2:265\n402#5,9:285\n411#5:300\n412#5,2:310\n412#5,2:314\n402#5,9:347\n411#5:362\n402#5,9:381\n411#5:396\n412#5,2:398\n412#5,2:402\n99#6:196\n95#6,10:197\n106#6:268\n99#6:270\n97#6,8:271\n106#6:313\n99#6:364\n95#6,10:365\n106#6:401\n75#7:301\n2199#8:302\n2200#8:309\n1047#9,6:303\n1047#9,6:320\n1047#9,6:327\n85#10:406\n85#10:407\n85#10:408\n*S KotlinDebug\n*F\n+ 1 CalendarHero.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarHeroKt\n*L\n58#1:162\n59#1:163\n61#1:195\n63#1:229\n78#1:269\n105#1:318\n120#1:319\n130#1:326\n132#1:333\n134#1:334\n140#1:363\n155#1:397\n54#1:164\n54#1:165,8\n63#1:230\n63#1:231,8\n63#1:264\n54#1:317\n122#1:335,6\n122#1:405\n54#1:173,6\n54#1:188,6\n61#1:207,6\n61#1:222,6\n63#1:239,6\n63#1:254,6\n63#1:263\n61#1:267\n78#1:279,6\n78#1:294,6\n78#1:312\n54#1:316\n122#1:341,6\n122#1:356,6\n140#1:375,6\n140#1:390,6\n140#1:400\n122#1:404\n54#1:179,9\n54#1:194\n61#1:213,9\n61#1:228\n63#1:245,9\n63#1:260,3\n61#1:265,2\n78#1:285,9\n78#1:300\n78#1:310,2\n54#1:314,2\n122#1:347,9\n122#1:362\n140#1:381,9\n140#1:396\n140#1:398,2\n122#1:402,2\n61#1:196\n61#1:197,10\n61#1:268\n78#1:270\n78#1:271,8\n78#1:313\n140#1:364\n140#1:365,10\n140#1:401\n79#1:301\n80#1:302\n80#1:309\n86#1:303,6\n124#1:320,6\n131#1:327,6\n106#1:406\n119#1:407\n121#1:408\n*E\n"})
public final class CalendarHeroKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=68040075, startOffset=2027, endOffset=4423)
    public static final void CalendarHero(List<CalendarDay> days, Map<Integer, Integer> counts, int selected, boolean focusedByKeys, boolean onlyFollowed, int followedCount, Function0<Unit> onToggleFollowed, Function1<? super Integer, Unit> onSelect, Function0<Unit> onBack, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(days, (String)"days");
        Intrinsics.checkNotNullParameter(counts, (String)"counts");
        Intrinsics.checkNotNullParameter(onToggleFollowed, (String)"onToggleFollowed");
        Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(68040075);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(days) : $composer.changedInstance(days)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(counts) : $composer.changedInstance(counts)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(selected) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(focusedByKeys) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(onlyFollowed) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed(followedCount) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onToggleFollowed) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= $composer.changedInstance(onSelect) ? 0x800000 : 0x400000;
        }
        if (($changed & 0x6000000) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 0x4000000 : 0x2000000;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            Iterable this_$iv2;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            String factory$iv$iv$iv;
            Function0 modifier$iv$iv;
            void verticalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Arrangement.HorizontalOrVertical $composer3;
            void factory$iv$iv$iv2;
            void modifier$iv$iv2;
            Alignment.Vertical verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object $composer4;
            Alignment.Vertical measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            void verticalArrangement$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)68040075, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarHero (CalendarHero.kt:52)");
            }
            Modifier modifier = new Color[2];
            Modifier modifier2 = modifier;
            modifier[0] = Color.box-impl((long)ColorKt.Color((long)4280949565L));
            modifier2[1] = Color.box-impl((long)ColorKt.Color((long)4278782220L));
            modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)24.0f));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)18.0f));
            Composer $composer$iv2 = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            localMap$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            void $composer$iv4 = $composer4;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Arrangement.Horizontal $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Arrangement.Horizontal $composer$iv5 = $composer$iv$iv$iv2;
            RowScope $this$CalendarHero_u24lambda_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector compositeKeyHash$iv$iv22 = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            DesktopScreenControlsKt.ControlChip-RFMEUTM("Volver", onBack, null, compositeKeyHash$iv$iv22, "Esc", false, 0L, (Composer)$composer3, 0x6006 | 0x70 & $dirty >> 21, 100);
            compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)$this$CalendarHero_u24lambda_u240_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            localMap$iv$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            void $composer$iv6 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv6, (int)6);
            void $composer$iv$iv3 = $composer$iv6;
            int compositeKeyHash$iv$iv33 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
            ImageVector $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv33, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var70_41 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Calendario de emisi\u00f3n", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)36), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"Disponibles en el cat\u00e1logo y pr\u00f3ximos cap\u00edtulos previstos", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            $composer$iv$iv$iv3.endNode();
            factory$iv$iv$iv = onlyFollowed ? "Siguiendo (" + followedCount + ") \u2713" : "Siguiendo (" + followedCount + ")";
            $composer$iv$iv$iv3 = StarKt.getStar((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = onlyFollowed ? ColorKt.Color((long)4294956367L) : Color.Companion.getWhite-0d7_KjU();
            DesktopScreenControlsKt.ControlChip-RFMEUTM(factory$iv$iv$iv, onToggleFollowed, null, $composer$iv$iv$iv3, "F", false, l, (Composer)$composer3, 0x6000 | 0x70 & $dirty >> 15, 36);
            KeyCapKt.KeyCap("\u2190 \u2192", null, 11.0f, (Composer)$composer3, 390, 2);
            TextKt.Text-Nvy7gAk((String)"cambiar de d\u00eda", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24966, (int)0, (int)262122);
            KeyCapKt.KeyCap("1-7", null, 11.0f, (Composer)$composer3, 390, 2);
            $composer$iv$iv$iv2.endNode();
            $composer3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            materialized$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $composer$iv$iv$iv2 = (Arrangement.Horizontal)$composer3;
            $composer$iv = $composer4;
            verticalAlignment$iv = Alignment.Companion.getTop();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
            $composer$iv$iv2 = $composer$iv;
            int compositeKeyHash$iv$iv322 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            horizontalAlignment$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv322, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv5 = $composer$iv$iv$iv2;
            RowScope $this$CalendarHero_u24lambda_u240_u241 = (RowScope)RowScopeInstance.INSTANCE;
            CompositionLocal compositeKeyHash$iv$iv322 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            localMap$iv$iv2 = $composer3;
            $composer4 = localMap$iv$iv2.consume((CompositionLocal)this_$iv2);
            boolean decorations = ((ChristmasEffects)$composer4).getDecorations();
            $composer3.startReplaceGroup(-859388754);
            this_$iv2 = days;
            for (Object e : this_$iv2) {
                Object object;
                void $this$cache$iv;
                CalendarDay day = (CalendarDay)e;
                Integer n = counts.get(day.getNumber());
                int this_$iv2 = n != null ? n : 0;
                boolean bl = day.getNumber() == selected;
                boolean bl2 = focusedByKeys && day.getNumber() == selected;
                ChristmasSpecialDay christmasSpecialDay = decorations ? ChristmasDecorKt.christmasSpecialDay(day.getMonth(), day.getDayOfMonth()) : null;
                Modifier modifier3 = RowScope.weight$default((RowScope)$this$CalendarHero_u24lambda_u240_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                CalendarDay calendarDay = day;
                int n2 = this_$iv2;
                boolean bl3 = bl;
                boolean bl4 = bl2;
                Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv33 = $composer3;
                boolean invalid$iv = ($dirty & 0x1C00000) == 0x800000 | $composer.changedInstance((Object)day);
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    boolean it$iv2 = bl4;
                    boolean bl5 = bl3;
                    int n3 = n2;
                    CalendarDay calendarDay2 = calendarDay;
                    Function0 function03 = () -> CalendarHeroKt.CalendarHero$lambda$0$1$0$0$0(onSelect, day);
                    calendarDay = calendarDay2;
                    n2 = n3;
                    bl3 = bl5;
                    bl4 = it$iv2;
                    Function0 value$iv = function03;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                Function0 function04 = (Function0)object;
                CalendarHeroKt.DayTab(calendarDay, n2, bl3, bl4, (Function0<Unit>)function04, modifier3, christmasSpecialDay, (Composer)$composer3, CalendarDay.$stable, 0);
            }
            $composer3.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            List<CalendarDay> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarHeroKt.CalendarHero$lambda$1(list, (Map)var1_1, (int)var2_2, (boolean)var3_3, onlyFollowed, followedCount, onToggleFollowed, onSelect, onBack, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-41515792, startOffset=4445, endOffset=7321)
    private static final void DayTab(CalendarDay day, int count, boolean selected, boolean focused, Function0<Unit> onClick, Modifier modifier, ChristmasSpecialDay specialDay, Composer $composer, int $changed, int n) {
        int $dirty2;
        block30: {
            int n2;
            int n3;
            block29: {
                block28: {
                    $composer = $composer.startRestartGroup(-41515792);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)day) : $composer.changedInstance((Object)day)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed(count) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changed(selected) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty2 |= $composer.changed(focused) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty2 |= $composer.changedInstance(onClick) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty2 |= $composer.changed((Object)modifier) ? 131072 : 65536;
                    }
                    if ((n & 0x40) == 0) break block28;
                    n3 = $dirty2;
                    n2 = 0x180000;
                    break block29;
                }
                if (($changed & 0x180000) != 0) break block30;
                n3 = $dirty2;
                n2 = $composer.changed((Object)specialDay) ? 0x100000 : 524288;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x92493) != 599186, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            Modifier verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            Object object;
            MutableInteractionSource value$iv;
            Object object2;
            Function1 value$iv2;
            Composer $this$cache$iv;
            if ((n & 0x40) != 0) {
                specialDay = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-41515792, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DayTab (CalendarHero.kt:103)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)18.0f));
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? DesktopColors.INSTANCE.getBrand-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.07f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"dayBackground", null, (Composer)$composer, (int)432, (int)8);
            long idleBorder = specialDay != null ? Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294956367L), (float)(selected ? 0.65f : 0.42f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.Companion.getTransparent-0d7_KjU();
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : idleBorder), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"dayRing", null, (Composer)$composer, (int)432, (int)8);
            float borderWidth = focused ? Dp.constructor-impl((float)2.0f) : (specialDay != null ? Dp.constructor-impl((float)1.0f) : Dp.constructor-impl((float)0.0f));
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(selected ? 1.04f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"dayScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = modifier;
            Composer composer = $composer;
            boolean invalid$iv22 = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv22 = modifier2;
                value$iv2 = arg_0 -> CalendarHeroKt.DayTab$lambda$3$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            value$iv2 = (Function1)object2;
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)value$iv2), (Shape)((Shape)shape)), (long)CalendarHeroKt.DayTab$lambda$0((State<Color>)background$delegate), null, (int)2, null).then(Dp.compareTo-0680j_4((float)borderWidth, (float)Dp.constructor-impl((float)0.0f)) > 0 ? BorderKt.border-xT4_qwU((Modifier)((Modifier)Modifier.Companion), (float)borderWidth, (long)CalendarHeroKt.DayTab$lambda$1((State<Color>)ring$delegate), (Shape)((Shape)shape)) : (Modifier)Modifier.Companion);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv22 = modifier3;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv2 = (MutableInteractionSource)object;
            value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)value$iv2, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)12.0f));
            value$iv2 = Alignment.Companion.getCenterHorizontally();
            $this$cache$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            MutableInteractionSource invalid$iv22 = value$iv;
            value$iv = (Arrangement.Vertical)$this$cache$iv;
            it$iv = value$iv2;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            ring$delegate = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $this$cache$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = day.getShortName().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            TextKt.Text-Nvy7gAk((String)string2, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(selected ? 0.9f : 0.6f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((double)1.2), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)102260736, (int)0, (int)261802);
            CalendarDateWithHolidayKt.CalendarDateWithHoliday(specialDay, selected, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1692758335, (boolean)true, (arg_0, arg_1) -> CalendarHeroKt.DayTab$lambda$5$0(day, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, 0x180 | 0xE & $dirty2 >> 18 | 0x70 & $dirty2 >> 3);
            Arrangement.Horizontal $dirty2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            materialized$iv$iv = Alignment.Companion.getCenterVertically();
            $composer$iv2 = $composer3;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv2, (int)54);
            verticalAlignment$iv = modifier$iv2;
            Composer $composer$iv$iv2 = $composer$iv2;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            int n4 = count;
            TextKt.Text-Nvy7gAk((String)(n4 + " " + (n4 == 1 ? "anime" : "animes")), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(selected ? 0.95f : 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24576, (int)0, (int)262122);
            if (day.isToday()) {
                $composer2.startReplaceGroup(-979548702);
                long l = selected ? DesktopColors.INSTANCE.getBrand-0d7_KjU() : Color.Companion.getWhite-0d7_KjU();
                long l2 = TextUnitKt.getSp((int)9);
                FontWeight fontWeight = FontWeight.Companion.getBlack();
                Modifier modifier4 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)(selected ? Color.Companion.getWhite-0d7_KjU() : DesktopColors.INSTANCE.getBrand-0d7_KjU()), null, (int)2, null), (float)Dp.constructor-impl((float)6.0f), (float)Dp.constructor-impl((float)1.0f));
                TextKt.Text-Nvy7gAk((String)"HOY", (Modifier)modifier4, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597446, (int)0, (int)262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-979083144);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            CalendarDay calendarDay;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CalendarHeroKt.DayTab$lambda$6(calendarDay, (int)var1_1, (boolean)var2_2, (boolean)var3_3, onClick, modifier, specialDay, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final long DayTab$lambda$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long DayTab$lambda$1(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float DayTab$lambda$2(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CalendarHero$lambda$0$1$0$0$0(Function1 $onSelect, CalendarDay $day) {
        void var1_1;
        $onSelect.invoke((Object)var1_1.getNumber());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CalendarHero$lambda$1(List $days, Map $counts, int $selected, boolean $focusedByKeys, boolean $onlyFollowed, int $followedCount, Function0 $onToggleFollowed, Function1 $onSelect, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CalendarHeroKt.CalendarHero($days, (Map<Integer, Integer>)var1_1, (int)var2_2, (boolean)var3_3, $onlyFollowed, $followedCount, (Function0<Unit>)$onToggleFollowed, (Function1<? super Integer, Unit>)$onSelect, (Function0<Unit>)$onBack, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DayTab$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(CalendarHeroKt.DayTab$lambda$2((State<Float>)$scale$delegate));
        var1_1.setScaleY(CalendarHeroKt.DayTab$lambda$2((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1692758335, startOffset=6317, endOffset=6442)
    private static final Unit DayTab$lambda$5$0(CalendarDay $day, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            CalendarDay calendarDay;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1692758335, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DayTab.<anonymous>.<anonymous> (CalendarHero.kt:137)");
            }
            TextKt.Text-Nvy7gAk((String)String.valueOf(calendarDay.getDayOfMonth()), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)26), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597824, (int)0, (int)262058);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DayTab$lambda$6(CalendarDay $day, int $count, boolean $selected, boolean $focused, Function0 $onClick, Modifier $modifier, ChristmasSpecialDay $specialDay, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CalendarHeroKt.DayTab($day, (int)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onClick, $modifier, $specialDay, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

