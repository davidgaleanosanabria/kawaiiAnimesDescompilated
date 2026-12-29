package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopScreenModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopScreenModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001aR\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u000bH\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\f\u001as\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b\u0019\u0010\u001a\u001a{\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001ao\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b%\u0010&\u001a1\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\"H\u0001b\u0002\b\u000bb\f\b,\u0012\b\b-\u0012\u0004\b\b(.¢\u0006\u0004\b*\u0010+\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u00104\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"PanelShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ModalScrim", "", "visible", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ModalPanel", "title", "", "subtitle", "width", "Landroidx/compose/ui/unit/Dp;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "ModalPanel-WH-ejsw", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DesktopModal", "DesktopModal-PfoAEA0", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ModalRow", "selected", "highlighted", "accent", "Landroidx/compose/ui/graphics/Color;", "onClick", "Landroidx/compose/foundation/layout/RowScope;", "ModalRow-FU0evQE", "(ZZJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ModalBadge", "text", "color", "ModalBadge-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SCRIM_IN_MS", "", "SCRIM_OUT_MS", "ROW_MS", "KawaiiAnimesKMP:composeApp", "hovered", "background", "border"})
@SourceDebugExtension({"SMAP\nDesktopScreenModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopScreenModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,199:1\n142#2:200\n142#2:201\n142#2:202\n142#2:203\n142#2:210\n142#2:308\n142#2:313\n142#2:314\n142#2:319\n142#2:320\n142#2:321\n142#2:361\n142#2:368\n142#2:369\n142#2:370\n142#2:403\n142#2:448\n1047#3,6:204\n1047#3,6:362\n1047#3,6:407\n87#4:211\n84#4,9:212\n87#4:276\n84#4,9:277\n94#4:312\n87#4:322\n85#4,8:323\n94#4:356\n94#4:360\n81#5,6:221\n88#5,6:236\n81#5,6:254\n88#5,6:269\n81#5,6:286\n88#5,6:301\n96#5:311\n96#5:317\n81#5,6:331\n88#5,6:346\n96#5:355\n96#5:359\n81#5,6:377\n88#5,6:392\n96#5:401\n81#5,6:422\n88#5,6:437\n96#5:446\n402#6,9:227\n411#6:242\n402#6,9:260\n411#6:275\n402#6,9:292\n411#6:307\n412#6,2:309\n412#6,2:315\n402#6,9:337\n411#6,3:352\n412#6,2:357\n402#6,9:383\n411#6,3:398\n402#6,9:428\n411#6,3:443\n99#7:243\n95#7,10:244\n106#7:318\n99#7,6:371\n106#7:402\n85#8:404\n85#8:405\n85#8:406\n70#9:413\n68#9,8:414\n77#9:447\n*S KotlinDebug\n*F\n+ 1 DesktopScreenModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenModalKt\n*L\n84#1:200\n89#1:201\n92#1:202\n95#1:203\n97#1:210\n103#1:308\n108#1:313\n109#1:314\n111#1:319\n113#1:320\n114#1:321\n127#1:361\n171#1:368\n174#1:369\n176#1:370\n192#1:403\n51#1:448\n96#1:204,6\n144#1:362,6\n70#1:407,6\n87#1:211\n87#1:212,9\n100#1:276\n100#1:277,9\n100#1:312\n112#1:322\n112#1:323,8\n112#1:356\n87#1:360\n87#1:221,6\n87#1:236,6\n99#1:254,6\n99#1:269,6\n100#1:286,6\n100#1:301,6\n100#1:311\n99#1:317\n112#1:331,6\n112#1:346,6\n112#1:355\n87#1:359\n166#1:377,6\n166#1:392,6\n166#1:401\n66#1:422,6\n66#1:437,6\n66#1:446\n87#1:227,9\n87#1:242\n99#1:260,9\n99#1:275\n100#1:292,9\n100#1:307\n100#1:309,2\n99#1:315,2\n112#1:337,9\n112#1:352,3\n87#1:357,2\n166#1:383,9\n166#1:398,3\n66#1:428,9\n66#1:443,3\n99#1:243\n99#1:244,10\n99#1:318\n166#1:371,6\n166#1:402\n145#1:404\n147#1:405\n156#1:406\n66#1:413\n66#1:414,8\n66#1:447\n*E\n"})
public final class DesktopScreenModalKt {
    private static final RoundedCornerShape PanelShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));
    private static final int SCRIM_IN_MS = 200;
    private static final int SCRIM_OUT_MS = 150;
    private static final int ROW_MS = 140;

    private static final Unit ModalScrim$lambda$1(boolean $visible, Function0 $onDismiss, Modifier $modifier, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        ModalScrim($visible, $onDismiss, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ModalPanel_WH_ejsw$lambda$3(String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, float $width, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m969ModalPanelWHejsw($title, $subtitle, $onDismiss, $modifier, $width, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopModal_PfoAEA0$lambda$1(boolean $visible, String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, float $width, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m970DesktopModalPfoAEA0($visible, $title, $subtitle, $onDismiss, $modifier, $width, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ModalRow_FU0evQE$lambda$4(boolean $selected, boolean $highlighted, long $accent, Function0 $onClick, Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m971ModalRowFU0evQE($selected, $highlighted, $accent, $onClick, $modifier, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174 A[RETURN] */
    @FunctionKeyMeta(key = 863694134, startOffset = 2376, endOffset = 3059)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void ModalScrim(boolean visible, Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(863694134);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(863694134, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalScrim (DesktopScreenModal.kt:58)");
                }
                AnimatedVisibilityKt.AnimatedVisibility(visible, modifier, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(SCRIM_IN_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(SCRIM_OUT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(496658270, true, (v2, v3, v4) -> {
                    return ModalScrim$lambda$0(r7, r8, v2, v3, v4);
                }, $composer2, 54), $composer2, 200064 | (14 & $dirty) | (112 & ($dirty >> 3)), 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ModalScrim$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(863694134, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalScrim (DesktopScreenModal.kt:58)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(visible, modifier, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(SCRIM_IN_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(SCRIM_OUT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(496658270, true, (v2, v3, v4) -> {
                return ModalScrim$lambda$0(r7, r8, v2, v3, v4);
            }, $composer2, 54), $composer2, 200064 | (14 & $dirty) | (112 & ($dirty >> 3)), 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ModalScrim$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 496658270, startOffset = 2692, endOffset = 3057)
    @Composable
    private static final Unit ModalScrim$lambda$0(Function0 $onDismiss, Function2 $content, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(496658270, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalScrim.<anonymous> (DesktopScreenModal.kt:65)");
            }
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, $onDismiss, 28, (Object) null);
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
            $content.invoke($composer, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:103:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:104:0x0701  */
    /* JADX WARN: Code duplicated, block: B:108:0x0786  */
    /* JADX WARN: Code duplicated, block: B:111:0x0798  */
    /* JADX WARN: Code duplicated, block: B:114:0x07b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:68:0x0211  */
    /* JADX WARN: Code duplicated, block: B:71:0x0237  */
    /* JADX WARN: Code duplicated, block: B:72:0x025c  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:85:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:86:0x03da  */
    /* JADX WARN: Code duplicated, block: B:89:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:92:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:96:0x055b  */
    /* JADX WARN: Code duplicated, block: B:97:0x05bc  */
    @FunctionKeyMeta(key = -850471717, startOffset = 3082, endOffset = 4722)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: ModalPanel-WH-ejsw, reason: not valid java name */
    private static void m969ModalPanelWHejsw(String title, String subtitle, Function0<Unit> function0, Modifier modifier, float width, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier2;
        Object it$iv;
        Object obj;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z2;
        String str;
        Role role;
        Object it$iv2;
        Object obj2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        int i6;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(-850471717);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(width)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if (($changed & 196608) == 0) {
                    int i7 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    $dirty = i7 | i6;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        width = Dp.constructor-impl(460.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-850471717, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalPanel (DesktopScreenModal.kt:85)");
                    }
                    modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(32.0f), PanelShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PanelShape), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4061862692L)), Color.box-impl(ColorKt.Color(4061007379L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PanelShape);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = InteractionSourceKt.MutableInteractionSource();
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    mutableInteractionSource = (MutableInteractionSource) obj;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Modifier modifier3 = modifier2;
                        Object value$iv2 = DesktopScreenModalKt::ModalPanel_WH_ejsw$lambda$1$0;
                        modifier2 = modifier3;
                        mutableInteractionSource = mutableInteractionSource;
                        indication = null;
                        z2 = false;
                        str = null;
                        role = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(24.0f));
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv2 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                    Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                    TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                    if (subtitle != null) {
                        $composer2.startReplaceGroup(487552501);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(487708183);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    DesktopScreenControlsKt.m967ControlIconButton0DZN8_U(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", function0, null, Dp.constructor-impl(40.0f), Dp.constructor-impl(20.0f), false, 0L, $composer2, 221232 | (896 & $dirty), SCRIM_IN_MS);
                    $composer2.endNode();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer2, 6);
                    Modifier modifier$iv4 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    int $changed$iv = 48 | (7168 & ($dirty >> 6));
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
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
                    function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv >> 6))));
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    float f = width;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return ModalPanel_WH_ejsw$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if (($changed & 196608) == 0) {
                int i8 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                $dirty = i8 | i6;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    width = Dp.constructor-impl(460.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-850471717, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalPanel (DesktopScreenModal.kt:85)");
                }
                modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(32.0f), PanelShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PanelShape), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4061862692L)), Color.box-impl(ColorKt.Color(4061007379L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PanelShape);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                } else {
                    obj = it$iv;
                }
                mutableInteractionSource = (MutableInteractionSource) obj;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier5 = modifier2;
                    Object value$iv4 = DesktopScreenModalKt::ModalPanel_WH_ejsw$lambda$1$0;
                    modifier2 = modifier5;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv4);
                    obj2 = value$iv4;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifier$iv5 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(24.0f));
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv6 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv7 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, 0);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                if (subtitle != null) {
                    $composer2.startReplaceGroup(487552501);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(487708183);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                DesktopScreenControlsKt.m967ControlIconButton0DZN8_U(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", function0, null, Dp.constructor-impl(40.0f), Dp.constructor-impl(20.0f), false, 0L, $composer2, 221232 | (896 & $dirty), SCRIM_IN_MS);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer2, 6);
                Modifier modifier$iv8 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                int $changed$iv2 = 48 | (7168 & ($dirty >> 6));
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv2 >> 6))));
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier6 = modifier;
                float f2 = width;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return ModalPanel_WH_ejsw$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(width)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if (($changed & 196608) == 0) {
                int i9 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                $dirty = i9 | i6;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    width = Dp.constructor-impl(460.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-850471717, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalPanel (DesktopScreenModal.kt:85)");
                }
                modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(32.0f), PanelShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PanelShape), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4061862692L)), Color.box-impl(ColorKt.Color(4061007379L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PanelShape);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                } else {
                    obj = it$iv;
                }
                mutableInteractionSource = (MutableInteractionSource) obj;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Modifier modifier7 = modifier2;
                    Object value$iv6 = DesktopScreenModalKt::ModalPanel_WH_ejsw$lambda$1$0;
                    modifier2 = modifier7;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifier$iv9 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(24.0f));
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, 0);
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv10 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv11 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, 0);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
                if (subtitle != null) {
                    $composer2.startReplaceGroup(487552501);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(487708183);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                DesktopScreenControlsKt.m967ControlIconButton0DZN8_U(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", function0, null, Dp.constructor-impl(40.0f), Dp.constructor-impl(20.0f), false, 0L, $composer2, 221232 | (896 & $dirty), SCRIM_IN_MS);
                $composer2.endNode();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer2, 6);
                Modifier modifier$iv12 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                int $changed$iv3 = 48 | (7168 & ($dirty >> 6));
                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv3 >> 6))));
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                float f3 = width;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return ModalPanel_WH_ejsw$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if (($changed & 196608) == 0) {
            int i10 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            $dirty = i10 | i6;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                width = Dp.constructor-impl(460.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-850471717, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalPanel (DesktopScreenModal.kt:85)");
            }
            modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-3ABfNKs(modifier, Dp.constructor-impl(32.0f)), 0.0f, width, 1, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(32.0f), PanelShape, false, Color.Companion.getBlack-0d7_KjU(), Color.Companion.getBlack-0d7_KjU(), 4, (Object) null), PanelShape), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4061862692L)), Color.box-impl(ColorKt.Color(4061007379L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), PanelShape);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv7 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            } else {
                obj = it$iv;
            }
            mutableInteractionSource = (MutableInteractionSource) obj;
            indication = null;
            z2 = false;
            str = null;
            role = null;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier9 = modifier2;
                Object value$iv8 = DesktopScreenModalKt::ModalPanel_WH_ejsw$lambda$1$0;
                modifier2 = modifier9;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv8);
                obj2 = value$iv8;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv13 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(24.0f));
            Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, 0);
            int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv14 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer2, 48);
            int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
            Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv15 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, 0);
            int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            if (subtitle != null) {
                $composer2.startReplaceGroup(487552501);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(487708183);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            DesktopScreenControlsKt.m967ControlIconButton0DZN8_U(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", function0, null, Dp.constructor-impl(40.0f), Dp.constructor-impl(20.0f), false, 0L, $composer2, 221232 | (896 & $dirty), SCRIM_IN_MS);
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), $composer2, 6);
            Modifier modifier$iv16 = ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            int $changed$iv4 = 48 | (7168 & ($dirty >> 6));
            Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
            int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv4 >> 6))));
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier10 = modifier;
            float f4 = width;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return ModalPanel_WH_ejsw$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit ModalPanel_WH_ejsw$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4 A[RETURN] */
    @FunctionKeyMeta(key = -2008146651, startOffset = 4745, endOffset = 5165)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: DesktopModal-PfoAEA0, reason: not valid java name */
    public static final void m970DesktopModalPfoAEA0(boolean visible, String title, String subtitle, Function0<Unit> function0, Modifier modifier, float width, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(-2008146651);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(width)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i7 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    $dirty = i7 | i6;
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 16) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 32) != 0) {
                        width = Dp.constructor-impl(460.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2008146651, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopModal (DesktopScreenModal.kt:128)");
                    }
                    float f = width;
                    ModalScrim(visible, function0, modifier, ComposableLambdaKt.rememberComposableLambda(-272448626, true, (v5, v6) -> {
                        return DesktopModal_PfoAEA0$lambda$0(r5, r6, r7, r8, r9, v5, v6);
                    }, $composer2, 54), $composer2, 3072 | (14 & $dirty) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    float f2 = width;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return DesktopModal_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if (($changed & 1572864) == 0) {
                int i8 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                $dirty = i8 | i6;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    width = Dp.constructor-impl(460.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2008146651, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopModal (DesktopScreenModal.kt:128)");
                }
                float f3 = width;
                ModalScrim(visible, function0, modifier, ComposableLambdaKt.rememberComposableLambda(-272448626, true, (v5, v6) -> {
                    return DesktopModal_PfoAEA0$lambda$0(r5, r6, r7, r8, r9, v5, v6);
                }, $composer2, 54), $composer2, 3072 | (14 & $dirty) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                float f4 = width;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopModal_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(width)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if (($changed & 1572864) == 0) {
                int i9 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                $dirty = i9 | i6;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 32) != 0) {
                    width = Dp.constructor-impl(460.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2008146651, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopModal (DesktopScreenModal.kt:128)");
                }
                float f5 = width;
                ModalScrim(visible, function0, modifier, ComposableLambdaKt.rememberComposableLambda(-272448626, true, (v5, v6) -> {
                    return DesktopModal_PfoAEA0$lambda$0(r5, r6, r7, r8, r9, v5, v6);
                }, $composer2, 54), $composer2, 3072 | (14 & $dirty) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                float f6 = width;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return DesktopModal_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if (($changed & 1572864) == 0) {
            int i10 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            $dirty = i10 | i6;
        }
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 32) != 0) {
                width = Dp.constructor-impl(460.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2008146651, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopModal (DesktopScreenModal.kt:128)");
            }
            float f7 = width;
            ModalScrim(visible, function0, modifier, ComposableLambdaKt.rememberComposableLambda(-272448626, true, (v5, v6) -> {
                return DesktopModal_PfoAEA0$lambda$0(r5, r6, r7, r8, r9, v5, v6);
            }, $composer2, 54), $composer2, 3072 | (14 & $dirty) | (112 & ($dirty >> 6)) | (896 & ($dirty >> 6)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            float f8 = width;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return DesktopModal_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -272448626, startOffset = 5044, endOffset = 5163)
    @Composable
    private static final Unit DesktopModal_PfoAEA0$lambda$0(String $title, String $subtitle, Function0 $onDismiss, float $width, Function3 $content, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-272448626, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopModal.<anonymous> (DesktopScreenModal.kt:130)");
            }
            m969ModalPanelWHejsw($title, $subtitle, $onDismiss, null, $width, $content, $composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0407  */
    /* JADX WARN: Code duplicated, block: B:105:0x0419  */
    /* JADX WARN: Code duplicated, block: B:108:0x0432 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x0205  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0221  */
    /* JADX WARN: Code duplicated, block: B:90:0x0285  */
    /* JADX WARN: Code duplicated, block: B:94:0x0369  */
    /* JADX WARN: Code duplicated, block: B:97:0x037d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0389  */
    @FunctionKeyMeta(key = -1465420708, startOffset = 5188, endOffset = 6800)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: ModalRow-FU0evQE, reason: not valid java name */
    public static final void m971ModalRowFU0evQE(boolean selected, boolean highlighted, long accent, Function0<Unit> function0, Modifier modifier, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State hovered$delegate;
        boolean z2;
        boolean active;
        long j;
        long j2;
        float f;
        Function0 factory$iv$iv$iv;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(-1465420708);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(highlighted) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(accent) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($changed & 196608) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1465420708, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalRow (DesktopScreenModal.kt:142)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                if (!ModalRow_FU0evQE$lambda$1(hovered$delegate) || highlighted) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                active = z2;
                if (selected) {
                    j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (active) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(ROW_MS, 0, (Easing) null, 6, (Object) null), "modalRowBackground", (Function1) null, $composer2, 432, 8);
                if (highlighted) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (selected) {
                    j2 = Color.copy-wmQWz5c$default(accent, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else if (ModalRow_FU0evQE$lambda$1(hovered$delegate)) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State border$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(ROW_MS, 0, (Easing) null, 6, (Object) null), "modalRowBorder", (Function1) null, $composer2, 432, 8);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifierFillMaxWidth$default, DesktopShapes.getRow()), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
                if (!highlighted || selected) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(1.0f);
                }
                BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(f, ((Color) border$delegate.getValue()).unbox-impl());
                DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BorderKt.border(modifier2, borderStroke, DesktopShapes.getRow()), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                int $changed$iv = 432 | (7168 & ($dirty >> 6));
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv >> 6))));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return ModalRow_FU0evQE$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($changed & 196608) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1465420708, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalRow (DesktopScreenModal.kt:142)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            InteractionSource interactionSource2 = (MutableInteractionSource) obj;
            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource2, $composer2, 6);
            if (ModalRow_FU0evQE$lambda$1(hovered$delegate)) {
                z2 = true;
            } else {
                z2 = true;
            }
            active = z2;
            if (selected) {
                j = Color.copy-wmQWz5c$default(accent, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (active) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(ROW_MS, 0, (Easing) null, 6, (Object) null), "modalRowBackground", (Function1) null, $composer2, 432, 8);
            if (highlighted) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (selected) {
                j2 = Color.copy-wmQWz5c$default(accent, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else if (ModalRow_FU0evQE$lambda$1(hovered$delegate)) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State border$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(ROW_MS, 0, (Easing) null, 6, (Object) null), "modalRowBorder", (Function1) null, $composer2, 432, 8);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifierFillMaxWidth$default2, DesktopShapes.getRow()), ((Color) background$delegate2.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
            if (highlighted) {
                f = Dp.constructor-impl(2.0f);
            } else {
                f = Dp.constructor-impl(2.0f);
            }
            BorderStroke borderStroke2 = BorderStrokeKt.BorderStroke-cXLIe8U(f, ((Color) border$delegate2.getValue()).unbox-impl());
            DesktopShapes desktopShapes4 = DesktopShapes.INSTANCE;
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BorderKt.border(modifier4, borderStroke2, DesktopShapes.getRow()), interactionSource2, false, 2, (Object) null), interactionSource2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            int $changed$iv2 = 432 | (7168 & ($dirty >> 6));
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
            function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf(6 | (112 & ($changed$iv2 >> 6))));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return ModalRow_FU0evQE$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final boolean ModalRow_FU0evQE$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1079001817, startOffset = 6823, endOffset = 7205)
    @Composable
    /* JADX INFO: renamed from: ModalBadge-RPmYEkk, reason: not valid java name */
    private static void m972ModalBadgeRPmYEkk(String text, long color, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(1079001817);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1079001817, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalBadge (DesktopScreenModal.kt:181)");
            }
            TextKt.Text-Nvy7gAk(text, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(color, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(4.0f)), color, (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(0.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 102260736 | (14 & $dirty) | (896 & ($dirty << 3)), 0, 261800);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ModalBadge_RPmYEkk$lambda$0(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit ModalBadge_RPmYEkk$lambda$0(String $text, long $color, int $$changed, Composer $composer, int $force) {
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($text, "text");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1079001817);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= composerStartRestartGroup.changed($text) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changed($color) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1079001817, i, -1, "com.darkdeveloper.kawaiianimes.ui.components.ModalBadge (DesktopScreenModal.kt:181)");
            }
            TextKt.Text-Nvy7gAk($text, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default($color, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(4.0f)), $color, (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(0.6d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 102260736 | (14 & i) | (896 & (i << 3)), 0, 261800);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ModalBadge_RPmYEkk$lambda$0(r1, r2, r3, v3, v4);
            });
        }
        return Unit.INSTANCE;
    }
}
