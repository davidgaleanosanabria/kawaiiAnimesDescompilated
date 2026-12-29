/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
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
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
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
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001aR\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\b\u000bH\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\f\u001as\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016\u00a2\u0006\u0002\b\u000b\u00a2\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b\u0019\u0010\u001a\u001a{\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016\u00a2\u0006\u0002\b\u000b\u00a2\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b\u001c\u0010\u001d\u001ao\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00030\u0016\u00a2\u0006\u0002\b\u000b\u00a2\u0006\u0002\b\u0018H\u0001b\u0002\b\u000bb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b%\u0010&\u001a1\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\"H\u0001b\u0002\b\u000bb\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u00a2\u0006\u0004\b*\u0010+\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u000200X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u000200X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u000200X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00063\u00b2\u0006\n\u00104\u001a\u00020\u0005X\u008a\u0084\u0002\u00b2\u0006\n\u00105\u001a\u00020\"X\u008a\u0084\u0002\u00b2\u0006\n\u00106\u001a\u00020\"X\u008a\u0084\u0002"}, d2={"PanelShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ModalScrim", "", "visible", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ModalPanel", "title", "", "subtitle", "width", "Landroidx/compose/ui/unit/Dp;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "ModalPanel-WH-ejsw", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DesktopModal", "DesktopModal-PfoAEA0", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ModalRow", "selected", "highlighted", "accent", "Landroidx/compose/ui/graphics/Color;", "onClick", "Landroidx/compose/foundation/layout/RowScope;", "ModalRow-FU0evQE", "(ZZJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ModalBadge", "text", "color", "ModalBadge-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SCRIM_IN_MS", "", "SCRIM_OUT_MS", "ROW_MS", "KawaiiAnimesKMP:composeApp", "hovered", "background", "border"})
@SourceDebugExtension(value={"SMAP\nDesktopScreenModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopScreenModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenModalKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,199:1\n142#2:200\n142#2:201\n142#2:202\n142#2:203\n142#2:210\n142#2:308\n142#2:313\n142#2:314\n142#2:319\n142#2:320\n142#2:321\n142#2:361\n142#2:368\n142#2:369\n142#2:370\n142#2:403\n142#2:448\n1047#3,6:204\n1047#3,6:362\n1047#3,6:407\n87#4:211\n84#4,9:212\n87#4:276\n84#4,9:277\n94#4:312\n87#4:322\n85#4,8:323\n94#4:356\n94#4:360\n81#5,6:221\n88#5,6:236\n81#5,6:254\n88#5,6:269\n81#5,6:286\n88#5,6:301\n96#5:311\n96#5:317\n81#5,6:331\n88#5,6:346\n96#5:355\n96#5:359\n81#5,6:377\n88#5,6:392\n96#5:401\n81#5,6:422\n88#5,6:437\n96#5:446\n402#6,9:227\n411#6:242\n402#6,9:260\n411#6:275\n402#6,9:292\n411#6:307\n412#6,2:309\n412#6,2:315\n402#6,9:337\n411#6,3:352\n412#6,2:357\n402#6,9:383\n411#6,3:398\n402#6,9:428\n411#6,3:443\n99#7:243\n95#7,10:244\n106#7:318\n99#7,6:371\n106#7:402\n85#8:404\n85#8:405\n85#8:406\n70#9:413\n68#9,8:414\n77#9:447\n*S KotlinDebug\n*F\n+ 1 DesktopScreenModal.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenModalKt\n*L\n84#1:200\n89#1:201\n92#1:202\n95#1:203\n97#1:210\n103#1:308\n108#1:313\n109#1:314\n111#1:319\n113#1:320\n114#1:321\n127#1:361\n171#1:368\n174#1:369\n176#1:370\n192#1:403\n51#1:448\n96#1:204,6\n144#1:362,6\n70#1:407,6\n87#1:211\n87#1:212,9\n100#1:276\n100#1:277,9\n100#1:312\n112#1:322\n112#1:323,8\n112#1:356\n87#1:360\n87#1:221,6\n87#1:236,6\n99#1:254,6\n99#1:269,6\n100#1:286,6\n100#1:301,6\n100#1:311\n99#1:317\n112#1:331,6\n112#1:346,6\n112#1:355\n87#1:359\n166#1:377,6\n166#1:392,6\n166#1:401\n66#1:422,6\n66#1:437,6\n66#1:446\n87#1:227,9\n87#1:242\n99#1:260,9\n99#1:275\n100#1:292,9\n100#1:307\n100#1:309,2\n99#1:315,2\n112#1:337,9\n112#1:352,3\n87#1:357,2\n166#1:383,9\n166#1:398,3\n66#1:428,9\n66#1:443,3\n99#1:243\n99#1:244,10\n99#1:318\n166#1:371,6\n166#1:402\n145#1:404\n147#1:405\n156#1:406\n66#1:413\n66#1:414,8\n66#1:447\n*E\n"})
public final class DesktopScreenModalKt {
    private static final RoundedCornerShape PanelShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)24.0f));
    private static final int SCRIM_IN_MS = 200;
    private static final int SCRIM_OUT_MS = 150;
    private static final int ROW_MS = 140;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=863694134, startOffset=2376, endOffset=3059)
    public static final void ModalScrim(boolean visible, Function0<Unit> onDismiss, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block15: {
            int n2;
            int n3;
            block14: {
                block13: {
                    Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                    Intrinsics.checkNotNullParameter(content, (String)"content");
                    $composer = $composer.startRestartGroup(863694134);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(visible) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onDismiss) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block13;
                    n3 = $dirty;
                    n2 = 384;
                    break block14;
                }
                if (($changed & 0x180) != 0) break block15;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(content) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)863694134, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalScrim (DesktopScreenModal.kt:58)");
            }
            EnterTransition enterTransition = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            ExitTransition exitTransition = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            AnimatedVisibilityKt.AnimatedVisibility((boolean)visible, (Modifier)modifier, (EnterTransition)enterTransition, (ExitTransition)exitTransition, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)496658270, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopScreenModalKt.ModalScrim$lambda$0(onDismiss, content, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30D80 | 0xE & $dirty | 0x70 & $dirty >> 3), (int)16);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.ModalScrim$lambda$1(bl, (Function0)var1_1, (Modifier)var2_2, (Function2)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-850471717, startOffset=3082, endOffset=4722)
    private static void ModalPanel-WH-ejsw(String title, String subtitle, Function0<Unit> onDismiss, Modifier modifier, float width, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block42: {
            int n2;
            int n3;
            block41: {
                block40: {
                    block39: {
                        int n4;
                        int n5;
                        block38: {
                            block37: {
                                Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                                Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                Intrinsics.checkNotNullParameter(content, (String)"content");
                                $composer = $composer.startRestartGroup(-850471717);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)title) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)subtitle) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changedInstance(onDismiss) ? 256 : 128;
                                }
                                if ((n & 8) == 0) break block37;
                                n5 = $dirty;
                                n4 = 3072;
                                break block38;
                            }
                            if (($changed & 0xC00) != 0) break block39;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block40;
                    n3 = $dirty;
                    n2 = 24576;
                    break block41;
                }
                if (($changed & 0x6000) != 0) break block42;
                n3 = $dirty;
                n2 = $composer.changed(width) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void verticalArrangement$iv;
            Modifier $composer2;
            void measurePolicy$iv$iv;
            void $composer3;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void $composer4;
            Alignment.Vertical measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object;
            Object object2;
            MutableInteractionSource value$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                width = Dp.constructor-impl((float)460.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-850471717, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalPanel (DesktopScreenModal.kt:85)");
            }
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4061862692L));
            objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)4061007379L));
            Object object3 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)PaddingKt.padding-3ABfNKs((Modifier)modifier, (float)Dp.constructor-impl((float)32.0f)), (float)0.0f, (float)width, (int)1, null), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)32.0f), (Shape)((Shape)PanelShape), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)Color.Companion.getBlack-0d7_KjU(), (int)4, null), (Shape)((Shape)PanelShape)), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)PanelShape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object3;
                object3 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (MutableInteractionSource)object2;
            Object object4 = it$iv;
            Object v8 = null;
            boolean bl = false;
            Object v10 = null;
            Object v11 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = object4;
                it$iv = object3;
                Function0 function0 = DesktopScreenModalKt::ModalPanel_WH_ejsw$lambda$1$0;
                object3 = it$iv;
                object4 = value$iv;
                v8 = null;
                bl = false;
                v10 = null;
                v11 = null;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function0)object;
            it$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object3, (MutableInteractionSource)object4, v8, (boolean)bl, v10, v11, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)24.0f));
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            verticalArrangement$iv2 = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            void $composer$iv22 = $composer4;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv22, (int)48);
            void $composer$iv$iv2 = $composer$iv22;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            void $composer$iv3 = $composer$iv$iv$iv2;
            materialized$iv$iv2 = (RowScope)RowScopeInstance.INSTANCE;
            materialized$iv$iv2 = RowScope.weight$default((RowScope)materialized$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv4 = $composer3;
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv3, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv4, (int)0);
            void $composer$iv$iv3 = $composer$iv4;
            int compositeKeyHash$iv$iv222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            Arrangement.Vertical $composer$iv$iv$iv3 = $composer$iv$iv3;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)title, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)22), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            if (subtitle != null) {
                $composer2.startReplaceGroup(487552501);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
                TextKt.Text-Nvy7gAk((String)subtitle, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty >> 3), (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(487708183);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            KeyCapKt.KeyCap("Esc", null, 11.0f, (Composer)$composer3, 390, 2);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
            DesktopScreenControlsKt.ControlIconButton-0DZN8_U(CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE), "Cerrar", onDismiss, null, Dp.constructor-impl((float)40.0f), Dp.constructor-impl((float)20.0f), false, 0L, (Composer)$composer3, 0x36030 | 0x380 & $dirty, 200);
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (Composer)$composer4, (int)6);
            $composer2 = ScrollKt.verticalScroll$default((Modifier)SizeKt.heightIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)460.0f), (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer4, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            $composer$iv$iv$iv3 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv$iv$iv2 = $composer4;
            int $changed$iv = 0x30 | 0x1C00 & $dirty >> 6;
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv3, (Composer)$composer$iv22, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            $composer$iv$iv2 = $composer$iv22;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 compositeKeyHash$iv$iv222 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv3 = $composer$iv$iv$iv2;
            content.invoke((Object)ColumnScopeInstance.INSTANCE, (Object)$composer$iv3, (Object)(6 | 0x70 & $changed$iv >> 6));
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.ModalPanel_WH_ejsw$lambda$3(string2, (String)var1_1, (Function0)var2_2, (Modifier)var3_3, width, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-2008146651, startOffset=4745, endOffset=5165)
    public static final void DesktopModal-PfoAEA0(boolean visible, String title, String subtitle, Function0<Unit> onDismiss, Modifier modifier, float width, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block25: {
            int n2;
            int n3;
            block24: {
                block23: {
                    block22: {
                        int n4;
                        int n5;
                        block21: {
                            block20: {
                                Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                                Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                Intrinsics.checkNotNullParameter(content, (String)"content");
                                $composer = $composer.startRestartGroup(-2008146651);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed(visible) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)title) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changed((Object)subtitle) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block20;
                                n5 = $dirty;
                                n4 = 24576;
                                break block21;
                            }
                            if (($changed & 0x6000) != 0) break block22;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block23;
                    n3 = $dirty;
                    n2 = 196608;
                    break block24;
                }
                if (($changed & 0x30000) != 0) break block25;
                n3 = $dirty;
                n2 = $composer.changed(width) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x20) != 0) {
                width = Dp.constructor-impl((float)460.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2008146651, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DesktopModal (DesktopScreenModal.kt:128)");
            }
            DesktopScreenModalKt.ModalScrim(visible, onDismiss, modifier, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-272448626, (boolean)true, (arg_0, arg_1) -> DesktopScreenModalKt.DesktopModal_PfoAEA0$lambda$0(title, subtitle, onDismiss, width, content, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xC00 | 0xE & $dirty | 0x70 & $dirty >> 6 | 0x380 & $dirty >> 6, 0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.DesktopModal_PfoAEA0$lambda$1(bl, (String)var1_1, (String)var2_2, (Function0)var3_3, modifier, width, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-1465420708, startOffset=5188, endOffset=6800)
    public static final void ModalRow-FU0evQE(boolean selected, boolean highlighted, long accent, Function0<Unit> onClick, Modifier modifier, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    Intrinsics.checkNotNullParameter(content, (String)"content");
                    $composer = $composer.startRestartGroup(-1465420708);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(selected) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(highlighted) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(accent) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block20;
                    n3 = $dirty;
                    n2 = 24576;
                    break block21;
                }
                if (($changed & 0x6000) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            boolean active;
            MutableInteractionSource mutableInteractionSource;
            Object object;
            MutableInteractionSource value$iv;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1465420708, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalRow (DesktopScreenModal.kt:142)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource source = mutableInteractionSource = (MutableInteractionSource)object;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)mutableInteractionSource), (Composer)$composer, (int)6);
            boolean bl = active = DesktopScreenModalKt.ModalRow_FU0evQE$lambda$1((State<Boolean>)hovered$delegate) || highlighted;
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? Color.copy-wmQWz5c$default((long)accent, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (active ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.05f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)140, (int)0, null, (int)6, null)), (String)"modalRowBackground", null, (Composer)$composer, (int)432, (int)8);
            State border$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(highlighted ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (selected ? Color.copy-wmQWz5c$default((long)accent, (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (DesktopScreenModalKt.ModalRow_FU0evQE$lambda$1((State<Boolean>)hovered$delegate) ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)140, (int)0, null, (int)6, null)), (String)"modalRowBorder", null, (Composer)$composer, (int)432, (int)8);
            State state2 = background$delegate;
            background$delegate = state2;
            background$delegate = state2;
            State state3 = border$delegate;
            background$delegate = state3;
            background$delegate = state3;
            source = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)HoverableKt.hoverable$default((Modifier)BorderKt.border((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Shape)((Shape)DesktopShapes.INSTANCE.getRow())), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (BorderStroke)BorderStrokeKt.BorderStroke-cXLIe8U((float)(highlighted || selected ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)((Color)state3.getValue()).unbox-impl()), (Shape)((Shape)DesktopShapes.INSTANCE.getRow())), (MutableInteractionSource)source, (boolean)false, (int)2, null), (MutableInteractionSource)source, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)14.0f));
            border$delegate = Alignment.Companion.getCenterVertically();
            value$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            background$delegate = (Arrangement.Horizontal)value$iv;
            value$iv = $composer;
            int $changed$iv = 0x1B0 | 0x1C00 & $dirty >> 6;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            content.invoke((Object)RowScopeInstance.INSTANCE, (Object)$composer$iv2, (Object)(6 | 0x70 & $changed$iv >> 6));
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.ModalRow_FU0evQE$lambda$4(bl, (boolean)var1_1, (long)var2_2, onClick, modifier, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1079001817, startOffset=6823, endOffset=7205)
    private static void ModalBadge-RPmYEkk(String text, long color, Composer $composer, int $changed) {
        void var3_2;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        $composer = $composer.startRestartGroup(1079001817);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)text) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(color) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1079001817, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalBadge (DesktopScreenModal.kt:181)");
            }
            long l = TextUnitKt.getSp((int)11);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l2 = TextUnitKt.getSp((double)0.6);
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)color, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)4.0f));
            TextKt.Text-Nvy7gAk((String)text, (Modifier)modifier, (long)color, null, (long)l, null, (FontWeight)fontWeight, null, (long)l2, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)(0x6186000 | 0xE & $dirty | 0x380 & $dirty << 3), (int)0, (int)261800);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.ModalBadge_RPmYEkk$lambda$0(string2, (long)var1_1, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean ModalRow_FU0evQE$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long ModalRow_FU0evQE$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ModalRow_FU0evQE$lambda$3(State<Color> $border$delegate) {
        State<Color> state2 = $border$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=496658270, startOffset=2692, endOffset=3057)
    private static final Unit ModalScrim$lambda$0(Function0 $onDismiss, Function2 $content, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Function0 function0;
            void var2_2;
            void var1_1;
            void modifier$iv$iv;
            void contentAlignment$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)496658270, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalScrim.<anonymous> (DesktopScreenModal.kt:65)");
            }
            Object object2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            it$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object2, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, (Function0)$onDismiss, (int)28, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Function0 $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            $composer = measurePolicy$iv;
            Function0 $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Function0 $composer$iv$iv$iv = $composer$iv$iv;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Function0 $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            var1_1.invoke((Object)var2_2, (Object)0);
            function0.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ModalScrim$lambda$1(boolean $visible, Function0 $onDismiss, Modifier $modifier, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopScreenModalKt.ModalScrim($visible, (Function0<Unit>)var1_1, (Modifier)var2_2, (Function2<? super Composer, ? super Integer, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ModalPanel_WH_ejsw$lambda$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ModalPanel_WH_ejsw$lambda$3(String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, float $width, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopScreenModalKt.ModalPanel-WH-ejsw($title, (String)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $width, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-272448626, startOffset=5044, endOffset=5163)
    private static final Unit DesktopModal_PfoAEA0$lambda$0(String $title, String $subtitle, Function0 $onDismiss, float $width, Function3 $content, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-272448626, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DesktopModal.<anonymous> (DesktopScreenModal.kt:130)");
            }
            DesktopScreenModalKt.ModalPanel-WH-ejsw(string2, (String)var1_1, (Function0<Unit>)var2_2, null, (float)var3_3, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, 0, 8);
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
    private static final Unit DesktopModal_PfoAEA0$lambda$1(boolean $visible, String $title, String $subtitle, Function0 $onDismiss, Modifier $modifier, float $width, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopScreenModalKt.DesktopModal-PfoAEA0($visible, (String)var1_1, (String)var2_2, (Function0<Unit>)var3_3, $modifier, $width, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ModalRow_FU0evQE$lambda$4(boolean $selected, boolean $highlighted, long $accent, Function0 $onClick, Modifier $modifier, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        DesktopScreenModalKt.ModalRow-FU0evQE($selected, (boolean)var1_1, (long)var2_2, (Function0<Unit>)$onClick, $modifier, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ModalBadge_RPmYEkk$lambda$0(String $text, long $color, int $$changed, Composer $composer, int $force) {
        block6: {
            void var1_1;
            int n;
            int n2 = RecomposeScopeImplKt.updateChangedFlags((int)(n | 1));
            Composer composer = $composer;
            void var7_8 = var1_1;
            String string2 = $text;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"text");
            composer = composer.startRestartGroup(1079001817);
            n = n2;
            if ((n2 & 6) == 0) {
                n |= composer.changed((Object)string2) ? 4 : 2;
            }
            if ((n2 & 0x30) == 0) {
                n |= composer.changed((long)var7_8) ? 32 : 16;
            }
            if (composer.shouldExecute((n & 0x13) != 18, n & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1079001817, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ModalBadge (DesktopScreenModal.kt:181)");
                }
                long l = TextUnitKt.getSp((int)11);
                FontWeight fontWeight = FontWeight.Companion.getBold();
                long l2 = TextUnitKt.getSp((double)0.6);
                Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)var7_8, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)4.0f));
                TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)var7_8, null, (long)l, null, (FontWeight)fontWeight, null, (long)l2, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)composer, (int)(0x6186000 | 0xE & n | 0x380 & n << 3), (int)0, (int)261800);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block6;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenModalKt.ModalBadge_RPmYEkk$lambda$0(string2, (long)var7_8, n2, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

