/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListItemInfo
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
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
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aK\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0012\u001aM\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006 \u00b2\u0006\n\u0010!\u001a\u00020\u0003X\u008a\u0084\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2={"RowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "Accent", "Landroidx/compose/ui/graphics/Color;", "J", "PanelWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ListMaxHeight", "OptionPickerModal", "", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;", "onPick", "Lkotlin/Function1;", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "OptionRow", "label", "", "on", "", "multi", "focused", "onClick", "(Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "background"})
@SourceDebugExtension(value={"SMAP\nOptionPickerModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,134:1\n142#2:135\n142#2:142\n142#2:143\n142#2:172\n142#2:173\n142#2:205\n142#2:235\n142#2:236\n142#2:243\n142#2:244\n142#2:276\n142#2:283\n142#2:325\n142#2:326\n142#2:327\n1047#3,6:136\n1047#3,6:229\n1047#3,6:237\n1047#3,6:277\n99#4,6:144\n106#4:213\n99#4:284\n95#4,10:285\n106#4:320\n81#5,6:150\n88#5,6:165\n81#5,6:183\n88#5,6:198\n96#5:208\n96#5:212\n81#5,6:254\n88#5,6:269\n81#5,6:295\n88#5,6:310\n96#5:319\n96#5:323\n402#6,9:156\n411#6:171\n402#6,9:189\n411#6:204\n412#6,2:206\n412#6,2:210\n402#6,9:260\n411#6:275\n402#6,9:301\n411#6,3:316\n412#6,2:321\n70#7:174\n68#7,8:175\n77#7:209\n85#8:214\n85#8:215\n205#9,13:216\n87#10:245\n85#10,8:246\n94#10:324\n*S KotlinDebug\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt\n*L\n118#1:135\n120#1:142\n121#1:143\n127#1:172\n128#1:173\n131#1:205\n74#1:235\n77#1:236\n79#1:243\n80#1:244\n83#1:276\n88#1:283\n51#1:325\n53#1:326\n54#1:327\n119#1:136,6\n65#1:229,6\n78#1:237,6\n83#1:277,6\n113#1:144,6\n113#1:213\n88#1:284\n88#1:285,10\n88#1:320\n113#1:150,6\n113#1:165,6\n125#1:183,6\n125#1:198,6\n125#1:208\n113#1:212\n71#1:254,6\n71#1:269,6\n88#1:295,6\n88#1:310,6\n88#1:319\n71#1:323\n113#1:156,9\n113#1:171\n125#1:189,9\n125#1:204\n125#1:206,2\n113#1:210,2\n71#1:260,9\n71#1:275\n88#1:301,9\n88#1:316,3\n71#1:321,2\n125#1:174\n125#1:175,8\n125#1:209\n103#1:214\n104#1:215\n84#1:216,13\n71#1:245\n71#1:246,8\n71#1:324\n*E\n"})
public final class OptionPickerModalKt {
    private static final RoundedCornerShape RowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
    private static final long Accent = ColorKt.Color((long)4286352639L);
    private static final float PanelWidth = Dp.constructor-impl((float)400.0f);
    private static final float ListMaxHeight = Dp.constructor-impl((float)420.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-595055907, startOffset=2229, endOffset=4722)
    public static final void OptionPickerModal(OptionPickerContent content, Function1<? super Integer, Unit> onPick, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter(onPick, (String)"onPick");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-595055907);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)content) : $composer.changedInstance((Object)content)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onPick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-595055907, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModal (OptionPickerModal.kt:60)");
            }
            DesktopScreenModalKt.ModalScrim(content != null, onDismiss, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1617387462, (boolean)true, (arg_0, arg_1) -> OptionPickerModalKt.OptionPickerModal$lambda$0(content, onPick, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0x70 & $dirty >> 3, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            OptionPickerContent optionPickerContent;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> OptionPickerModalKt.OptionPickerModal$lambda$1(optionPickerContent, (Function1)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2041467140, startOffset=4744, endOffset=6337)
    private static final void OptionRow(String label, boolean on, boolean multi, boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-2041467140);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changed(on) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty2 |= $composer.changed(multi) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty2 |= $composer.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty2 |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty2 & 0x2493) != 9362, $dirty2 & 1)) {
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            MutableInteractionSource value$iv;
            State background$delegate;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2041467140, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.OptionRow (OptionPickerModal.kt:101)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"optionRing", null, (Composer)$composer, (int)432, (int)8);
            State state2 = background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (on ? Color.copy-wmQWz5c$default((long)Accent, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.05f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"optionBackground", null, (Composer)$composer, (int)432, (int)8);
            background$delegate = state2;
            background$delegate = state2;
            State state3 = ring$delegate;
            background$delegate = state3;
            background$delegate = state3;
            Object object2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RowShape)), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state3.getValue()).unbox-impl(), (Shape)((Shape)RowShape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)11.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            value$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$OptionRow_u24lambda_u243 = (RowScope)RowScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)15);
            FontWeight compositeKeyHash$iv$iv22 = on ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)label, (Modifier)RowScope.weight$default((RowScope)$this$OptionRow_u24lambda_u243, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (long)l, null, (long)l2, null, (FontWeight)compositeKeyHash$iv$iv22, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty2), (int)0, (int)262056);
            Modifier $dirty2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f)), (Shape)((Shape)(multi ? RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)7.0f)) : RoundedCornerShapeKt.getCircleShape()))), (long)(on ? Accent : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (int)2, null);
            $this$OptionRow_u24lambda_u243 = Alignment.Companion.getCenter();
            $composer$iv2 = $composer2;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (on) {
                $composer.startReplaceGroup(-966279332);
                ImageVector imageVector = CheckKt.getCheck((Icons.Rounded)Icons.Rounded.INSTANCE);
                long l3 = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier, (long)l3, (Composer)$composer, (int)3504, (int)0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-966198608);
                $composer.endReplaceGroup();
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> OptionPickerModalKt.OptionRow$lambda$4(string2, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final long OptionRow$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long OptionRow$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final Unit OptionPickerModal$lambda$0$2$0() {
        return Unit.INSTANCE;
    }

    private static final Object OptionPickerModal$lambda$0$3$0$0$0(int index, String string2) {
        int n;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"<unused var>");
        return n;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit OptionPickerModal$lambda$0$3$0$0(OptionPickerContent $shown, Function1 $onPick, LazyListScope $this$LazyColumn) {
        void var1_1;
        OptionPickerContent optionPickerContent;
        void items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        List<String> list = $shown.getOptions();
        Function2 key$iv = OptionPickerModalKt::OptionPickerModal$lambda$0$3$0$0$0;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, (List)items$iv){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, (Function1)new Function1<Integer, Object>((List)items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, optionPickerContent, (Function1)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ OptionPickerContent $shown$inlined;
            private /* synthetic */ Function1 $onPick$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$shown$inlined = optionPickerContent;
                this.$onPick$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    void label;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    $composer = (String)this.$items.get(it2);
                    int index2 = it2;
                    $composer2.startReplaceGroup(1456327766);
                    void v0 = label;
                    boolean bl = this.$shown$inlined.getSelected().contains(index2);
                    boolean bl2 = this.$shown$inlined.getMulti();
                    boolean bl3 = index2 == this.$shown$inlined.getCursor();
                    label = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onPick$inlined) | (($changed2 & 0x70 ^ 0x30) > 32 && $composer2.changed(index2) || ($changed2 & 0x30) == 32);
                    Object it$iv2 = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        boolean bl4 = bl3;
                        boolean it$iv2 = bl2;
                        boolean bl5 = bl;
                        void var8_12 = v0;
                        Function0 index2 = (Function0)new Function0<Unit>((Function1<? super Integer, Unit>)this.$onPick$inlined, index2){
                            private /* synthetic */ Function1<Integer, Unit> $onPick;
                            private /* synthetic */ int $index;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onPick = var1_1;
                                this.$index = var2_2;
                            }

                            private void invoke() {
                                this.$onPick.invoke((Object)this.$index);
                            }
                        };
                        v0 = var8_12;
                        bl = bl5;
                        bl2 = it$iv2;
                        bl3 = bl4;
                        Function0 value$iv = index2;
                        var3_5.updateRememberedValue((Object)value$iv);
                        object = value$iv;
                    } else {
                        object = it$iv2;
                    }
                    var3_5 = (Function0)object;
                    OptionPickerModalKt.access$OptionRow((String)v0, bl, bl2, bl3, var3_5, (Composer)$composer2, 0xE & var1_2 >> 6);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1617387462, startOffset=2445, endOffset=4720)
    private static final Unit OptionPickerModal$lambda$0(OptionPickerContent $content, Function1 $onPick, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            void var3_4;
            OptionPickerContent optionPickerContent;
            void $composer2;
            void measurePolicy$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Function1 value$iv;
            Arrangement.Horizontal $this$cache$iv;
            Modifier $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv;
            void $composer$iv;
            MeasurePolicy verticalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object2;
            Object object3;
            Object[] objectArray;
            Object[] value$iv2;
            Composer $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1617387462, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModal.<anonymous> (OptionPickerModal.kt:62)");
            }
            OptionPickerContent optionPickerContent2 = $content;
            if (optionPickerContent2 == null) {
                return Unit.INSTANCE;
            }
            OptionPickerContent shown = optionPickerContent2;
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Object object4 = shown.getCursor();
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)listState) | $composer.changedInstance((Object)shown);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object4 = it$iv = object4;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(listState, shown, null){
                    private Object L$0;
                    private Object L$1;
                    private int I$0;
                    private int label;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ OptionPickerContent $shown;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$listState = var1_1;
                        this.$shown = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                visible = this.$listState.getLayoutInfo().getVisibleItemsInfo();
                                var3_3 = visible;
                                var2_5 = this.$shown;
                                var3_3 = var3_3.iterator();
                                while (var3_3.hasNext()) {
                                    element$iv = var3_3.next();
                                    var5_7 = (LazyListItemInfo)element$iv;
                                    if (!(var5_7.getIndex() == var2_5.getCursor())) continue;
                                    v0 = element$iv;
                                    ** GOTO lbl16
                                }
                                v0 = null;
lbl16:
                                // 2 sources

                                current = v0;
                                var3_4 = current != null && current.getOffset() >= 0 && current.getOffset() + current.getSize() <= this.$listState.getLayoutInfo().getViewportEndOffset();
                                if (!var3_4) {
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_5);
                                    this.I$0 = 0;
                                    this.label = 1;
                                    if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)RangesKt.coerceAtLeast((int)(this.$shown.getCursor() - 2), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) == var6_2) {
                                        return var6_2;
                                    }
                                }
                                ** GOTO lbl33
                            }
                            case 1: {
                                (LazyListItemInfo)this.L$1;
                                (List)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl33:
                                // 2 sources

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
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                objectArray = value$iv2;
            } else {
                objectArray = value$iv2;
            }
            value$iv2 = objectArray;
            EffectsKt.LaunchedEffect((Object)object4, (Function2)value$iv2, (Composer)$composer, (int)0);
            Object[] objectArray2 = new Color[2];
            value$iv2 = objectArray2;
            objectArray2[0] = Color.box-impl((long)ColorKt.Color((long)4280098087L));
            value$iv2[1] = Color.box-impl((long)ColorKt.Color((long)0xFF111118L));
            Object object5 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)PanelWidth), (float)Dp.constructor-impl((float)36.0f), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)Accent, (int)4, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal())), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])value$iv2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()));
            $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object5;
                object5 = it$iv;
                MutableInteractionSource value$iv3 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv;
            }
            it$iv = (MutableInteractionSource)object3;
            Object object6 = it$iv;
            Object v7 = null;
            boolean bl = false;
            Object v9 = null;
            Object v10 = null;
            $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv3 = object6;
                it$iv = object5;
                Function0 function0 = OptionPickerModalKt::OptionPickerModal$lambda$0$2$0;
                object5 = it$iv;
                object6 = value$iv3;
                v7 = null;
                bl = false;
                v9 = null;
                v10 = null;
                value$iv3 = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv;
            }
            it$iv = (Function0)object2;
            it$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object5, (MutableInteractionSource)object6, v7, (boolean)bl, v9, v10, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)24.0f));
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            verticalArrangement$iv = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)shown.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)22), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)0, (int)262058);
            Modifier modifier = SizeKt.heightIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)ListMaxHeight, (int)1, null);
            Object object7 = listState;
            Object v14 = null;
            boolean bl2 = false;
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            Object v17 = null;
            Object v18 = null;
            boolean bl3 = false;
            Object v20 = null;
            Object v21 = null;
            listState = $composer3;
            boolean invalid$iv22 = $composer3.changedInstance((Object)shown) | $composer3.changed((Object)$onPick);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                Arrangement.Vertical invalid$iv22 = vertical;
                it$iv2 = object7;
                localMap$iv$iv = modifier;
                $onPick = arg_0 -> OptionPickerModalKt.OptionPickerModal$lambda$0$3$0$0(shown, $onPick, arg_0);
                modifier = localMap$iv$iv;
                object7 = it$iv2;
                v14 = null;
                bl2 = false;
                vertical = invalid$iv22;
                v17 = null;
                v18 = null;
                bl3 = false;
                v20 = null;
                v21 = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            value$iv = (Function1)object;
            LazyDslKt.LazyColumn((Modifier)modifier, (LazyListState)object7, v14, (boolean)bl2, (Arrangement.Vertical)vertical, v17, v18, (boolean)bl3, v20, v21, (Function1)value$iv, (Composer)$composer3, (int)24582, (int)0, (int)1004);
            value$iv = Alignment.Companion.getCenterVertically();
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            it$iv2 = value$iv;
            void $composer$iv3 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            $composer3 = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope $this$OptionPickerModal_u24lambda_u240_u243_u241 = (RowScope)RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("Enter", null, 10.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)"/", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            KeyCapKt.KeyCap("Espacio", null, 10.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)(optionPickerContent.getMulti() ? "Marcar / quitar" : "Elegir"), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$OptionPickerModal_u24lambda_u240_u243_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
            KeyCapKt.KeyCap("Esc", null, 10.0f, (Composer)$composer2, 390, 2);
            TextKt.Text-Nvy7gAk((String)"Cerrar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var3_4, (int)24966, (int)0, (int)262122);
            var1_1.endNode();
            var2_2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit OptionPickerModal$lambda$1(OptionPickerContent $content, Function1 $onPick, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        OptionPickerModalKt.OptionPickerModal($content, (Function1<? super Integer, Unit>)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit OptionRow$lambda$4(String $label, boolean $on, boolean $multi, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        OptionPickerModalKt.OptionRow($label, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$OptionRow(String label, boolean on, boolean multi, boolean focused, Function0 onClick, Composer $composer, int $changed) {
        void var3_3;
        void var2_2;
        void var1_1;
        OptionPickerModalKt.OptionRow(label, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)onClick, $composer, $changed);
    }
}

