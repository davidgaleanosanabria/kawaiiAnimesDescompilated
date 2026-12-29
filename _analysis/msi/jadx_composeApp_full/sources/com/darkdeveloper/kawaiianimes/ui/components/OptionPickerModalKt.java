package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OptionPickerModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aK\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0012\u001aM\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0003b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006 ²\u0006\n\u0010!\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2 = {"RowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "Accent", "Landroidx/compose/ui/graphics/Color;", "J", "PanelWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ListMaxHeight", "OptionPickerModal", "", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;", "onPick", "Lkotlin/Function1;", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "OptionRow", "label", "", "on", "", "multi", "focused", "onClick", "(Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "background"})
@SourceDebugExtension({"SMAP\nOptionPickerModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,134:1\n142#2:135\n142#2:142\n142#2:143\n142#2:172\n142#2:173\n142#2:205\n142#2:235\n142#2:236\n142#2:243\n142#2:244\n142#2:276\n142#2:283\n142#2:325\n142#2:326\n142#2:327\n1047#3,6:136\n1047#3,6:229\n1047#3,6:237\n1047#3,6:277\n99#4,6:144\n106#4:213\n99#4:284\n95#4,10:285\n106#4:320\n81#5,6:150\n88#5,6:165\n81#5,6:183\n88#5,6:198\n96#5:208\n96#5:212\n81#5,6:254\n88#5,6:269\n81#5,6:295\n88#5,6:310\n96#5:319\n96#5:323\n402#6,9:156\n411#6:171\n402#6,9:189\n411#6:204\n412#6,2:206\n412#6,2:210\n402#6,9:260\n411#6:275\n402#6,9:301\n411#6,3:316\n412#6,2:321\n70#7:174\n68#7,8:175\n77#7:209\n85#8:214\n85#8:215\n205#9,13:216\n87#10:245\n85#10,8:246\n94#10:324\n*S KotlinDebug\n*F\n+ 1 OptionPickerModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt\n*L\n118#1:135\n120#1:142\n121#1:143\n127#1:172\n128#1:173\n131#1:205\n74#1:235\n77#1:236\n79#1:243\n80#1:244\n83#1:276\n88#1:283\n51#1:325\n53#1:326\n54#1:327\n119#1:136,6\n65#1:229,6\n78#1:237,6\n83#1:277,6\n113#1:144,6\n113#1:213\n88#1:284\n88#1:285,10\n88#1:320\n113#1:150,6\n113#1:165,6\n125#1:183,6\n125#1:198,6\n125#1:208\n113#1:212\n71#1:254,6\n71#1:269,6\n88#1:295,6\n88#1:310,6\n88#1:319\n71#1:323\n113#1:156,9\n113#1:171\n125#1:189,9\n125#1:204\n125#1:206,2\n113#1:210,2\n71#1:260,9\n71#1:275\n88#1:301,9\n88#1:316,3\n71#1:321,2\n125#1:174\n125#1:175,8\n125#1:209\n103#1:214\n104#1:215\n84#1:216,13\n71#1:245\n71#1:246,8\n71#1:324\n*E\n"})
public final class OptionPickerModalKt {
    private static final RoundedCornerShape RowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
    private static final long Accent = ColorKt.Color(4286352639L);
    private static final float PanelWidth = Dp.constructor-impl(400.0f);
    private static final float ListMaxHeight = Dp.constructor-impl(420.0f);

    private static final Unit OptionPickerModal$lambda$1(OptionPickerContent $content, Function1 $onPick, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        OptionPickerModal($content, $onPick, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit OptionRow$lambda$4(String $label, boolean $on, boolean $multi, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        OptionRow($label, $on, $multi, $focused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -595055907, startOffset = 2229, endOffset = 4722)
    @Composable
    public static final void OptionPickerModal(OptionPickerContent content, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function1, "onPick");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-595055907);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(content) : $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-595055907, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModal (OptionPickerModal.kt:60)");
            }
            DesktopScreenModalKt.ModalScrim(content != null, function0, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(1617387462, true, (v2, v3) -> {
                return OptionPickerModal$lambda$0(r5, r6, v2, v3);
            }, $composer2, 54), $composer2, 3456 | (112 & ($dirty >> 3)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return OptionPickerModal$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1617387462, startOffset = 2445, endOffset = 4720)
    @Composable
    private static final Unit OptionPickerModal$lambda$0(OptionPickerContent $content, Function1 $onPick, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1617387462, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModal.<anonymous> (OptionPickerModal.kt:62)");
            }
            if ($content == null) {
                return Unit.INSTANCE;
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
            Object it$iv = Integer.valueOf($content.getCursor());
            boolean invalid$iv = $composer.changed(listState) | $composer.changedInstance($content);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new OptionPickerModalKt$OptionPickerModal$1$1$1(listState, $content, null);
                it$iv = it$iv;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv2;
            }
            EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer, 0);
            Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, PanelWidth);
            float f = Dp.constructor-impl(36.0f);
            DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
            Modifier modifier2 = ShadowKt.shadow-s4CzXII$default(modifier, f, DesktopShapes.getModal(), false, Color.Companion.getBlack-0d7_KjU(), Accent, 4, (Object) null);
            DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
            Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifier2, DesktopShapes.getModal()), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280098087L)), Color.box-impl(ColorKt.Color(4279308568L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            float f2 = Dp.constructor-impl(1.0f);
            long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifierBackground$default, f2, j, DesktopShapes.getModal());
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
            Indication indication = null;
            boolean z = false;
            String str = null;
            Role role = null;
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Modifier modifier4 = modifier3;
                Object value$iv3 = OptionPickerModalKt::OptionPickerModal$lambda$0$2$0;
                modifier3 = modifier4;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str = null;
                role = null;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv4;
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier3, mutableInteractionSource, indication, z, str, role, (Function0) obj3, 28, (Object) null), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            TextKt.Text-Nvy7gAk($content.getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 0, 262058);
            Modifier modifier5 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, ListMaxHeight, 1, (Object) null);
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = null;
            boolean z2 = false;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Horizontal horizontal = null;
            FlingBehavior flingBehavior = null;
            boolean z3 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv2 = $composer.changedInstance($content) | $composer.changed($onPick);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v2) -> {
                    return OptionPickerModal$lambda$0$3$0$0(r0, r1, v2);
                };
                modifier5 = modifier5;
                lazyListState = lazyListState;
                paddingValues = null;
                z2 = false;
                vertical = vertical;
                horizontal = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv5;
            }
            LazyDslKt.LazyColumn(modifier5, lazyListState, paddingValues, z2, vertical, horizontal, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj4, $composer, 24582, 0, 1004);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope $this$OptionPickerModal_u24lambda_u240_u243_u241 = RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("Enter", null, 10.0f, $composer, 390, 2);
            TextKt.Text-Nvy7gAk("/", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24966, 0, 262122);
            KeyCapKt.KeyCap("Espacio", null, 10.0f, $composer, 390, 2);
            TextKt.Text-Nvy7gAk($content.getMulti() ? "Marcar / quitar" : "Elegir", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            SpacerKt.Spacer(RowScope.weight$default($this$OptionPickerModal_u24lambda_u240_u243_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
            KeyCapKt.KeyCap("Esc", null, 10.0f, $composer, 390, 2);
            TextKt.Text-Nvy7gAk("Cerrar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24966, 0, 262122);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit OptionPickerModal$lambda$0$2$0() {
        return Unit.INSTANCE;
    }

    private static final Object OptionPickerModal$lambda$0$3$0$0$0(int index, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Integer.valueOf(index);
    }

    private static final Unit OptionPickerModal$lambda$0$3$0$0(final OptionPickerContent $shown, final Function1 $onPick, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<String> options = $shown.getOptions();
        final Function2 key$iv = (v0, v1) -> {
            return OptionPickerModal$lambda$0$3$0$0$0(v0, v1);
        };
        $this$LazyColumn.items(options.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt$OptionPickerModal$lambda$0$3$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), options.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), options.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt$OptionPickerModal$lambda$0$3$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                options.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                options.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt$OptionPickerModal$lambda$0$3$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                }
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                String label = (String) options.get(it);
                $composer.startReplaceGroup(1456327766);
                String str = label;
                boolean zContains = $shown.getSelected().contains(Integer.valueOf(it));
                boolean multi = $shown.getMulti();
                boolean z = it == $shown.getCursor();
                boolean invalid$iv = $composer.changed($onPick) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(it)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1($onPick, it);
                    str = str;
                    zContains = zContains;
                    multi = multi;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                OptionPickerModalKt.OptionRow(str, zContains, multi, z, (Function0) obj, $composer, 14 & ($changed2 >> 6));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int i2 = (14 & i) | (112 & i);
                    String str = (String) options.get(iIntValue);
                    composer.startReplaceGroup(1456327766);
                    String str2 = str;
                    boolean zContains = $shown.getSelected().contains(Integer.valueOf(iIntValue));
                    boolean multi = $shown.getMulti();
                    boolean z = iIntValue == $shown.getCursor();
                    boolean zChanged = composer.changed($onPick) | ((((i2 & 112) ^ 48) > 32 && composer.changed(iIntValue)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1 optionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1 = new OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1($onPick, iIntValue);
                        str2 = str2;
                        zContains = zContains;
                        multi = multi;
                        z = z;
                        composer.updateRememberedValue(optionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1);
                        obj = optionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    OptionPickerModalKt.OptionRow(str2, zContains, multi, z, (Function0) obj, composer, 14 & (i2 >> 6));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2041467140, startOffset = 4744, endOffset = 6337)
    @Composable
    public static final void OptionRow(String label, boolean on, boolean multi, boolean focused, Function0<Unit> function0, Composer $composer, int $changed) {
        long j;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-2041467140);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(on) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(multi) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2041467140, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.OptionRow (OptionPickerModal.kt:101)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "optionRing", (Function1) null, $composer2, 432, 8);
            if (focused) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = on ? Color.copy-wmQWz5c$default(Accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "optionBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RowShape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), RowShape);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
            RowScope $this$OptionRow_u24lambda_u243 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(label, RowScope.weight$default($this$OptionRow_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, on ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262056);
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), (Shape) (multi ? RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(7.0f)) : RoundedCornerShapeKt.getCircleShape())), on ? Accent : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            if (on) {
                $composer2.startReplaceGroup(-966279332);
                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-966198608);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return OptionRow$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }
}
