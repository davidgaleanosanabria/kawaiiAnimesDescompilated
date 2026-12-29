package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PlayerFooter.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerFooterKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¢\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0013\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062&\u0010\u0007\u001a\"\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0014H\u0007b\u0002\b\u0006b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"PlayerFooter", "", "controlsVisible", "", "countdown", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "skipButton", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "enabled", "modifier", "Landroidx/compose/ui/Modifier;", "controlsExit", "Landroidx/compose/animation/ExitTransition;", "actionSpacing", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "PlayerFooter-PfoAEA0", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/ExitTransition;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlayerFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerFooter.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerFooterKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,67:1\n142#2:68\n1047#3,6:69\n1047#3,6:80\n169#4,5:75\n81#4,6:86\n88#4,6:101\n96#4:110\n175#4:111\n81#4,6:123\n88#4,6:138\n81#4,6:154\n88#4,6:169\n96#4:178\n96#4:182\n81#4,6:195\n88#4,6:210\n96#4:219\n402#5,9:92\n411#5,3:107\n402#5,9:129\n411#5:144\n402#5,9:160\n411#5,3:175\n412#5,2:180\n402#5,9:201\n411#5,3:216\n87#6:112\n83#6,10:113\n94#6:183\n87#6:184\n83#6,10:185\n94#6:220\n70#7:145\n68#7,8:146\n77#7:179\n*S KotlinDebug\n*F\n+ 1 PlayerFooter.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerFooterKt\n*L\n28#1:68\n48#1:69,6\n45#1:80,6\n45#1:75,5\n45#1:86,6\n45#1:101,6\n45#1:110\n45#1:111\n33#1:123,6\n33#1:138,6\n34#1:154,6\n34#1:169,6\n34#1:178\n33#1:182\n47#1:195,6\n47#1:210,6\n47#1:219\n45#1:92,9\n45#1:107,3\n33#1:129,9\n33#1:144\n34#1:160,9\n34#1:175,3\n33#1:180,2\n47#1:201,9\n47#1:216,3\n33#1:112\n33#1:113,10\n33#1:183\n47#1:184\n47#1:185,10\n47#1:220\n34#1:145\n34#1:146,8\n34#1:179\n*E\n"})
public final class PlayerFooterKt {
    private static final Unit PlayerFooter_PfoAEA0$lambda$1(boolean $controlsVisible, Function2 $countdown, Function3 $skipButton, Modifier $modifier, ExitTransition $controlsExit, float $actionSpacing, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m1511PlayerFooterPfoAEA0($controlsVisible, $countdown, $skipButton, $modifier, $controlsExit, $actionSpacing, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PlayerFooter_PfoAEA0$lambda$5(boolean $controlsVisible, Function2 $countdown, Function3 $skipButton, Modifier $modifier, ExitTransition $controlsExit, float $actionSpacing, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m1511PlayerFooterPfoAEA0($controlsVisible, $countdown, $skipButton, $modifier, $controlsExit, $actionSpacing, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:106:0x0303  */
    /* JADX WARN: Code duplicated, block: B:108:0x030e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0365  */
    /* JADX WARN: Code duplicated, block: B:115:0x0379  */
    /* JADX WARN: Code duplicated, block: B:116:0x0385  */
    /* JADX WARN: Code duplicated, block: B:120:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:123:0x0404  */
    /* JADX WARN: Code duplicated, block: B:126:0x041e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:62:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:80:0x018e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x020b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x026d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0271  */
    /* JADX WARN: Code duplicated, block: B:92:0x027b  */
    /* JADX WARN: Code duplicated, block: B:93:0x027f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0291  */
    /* JADX WARN: Code duplicated, block: B:98:0x029c  */
    @FunctionKeyMeta(key = 845086376, startOffset = 832, endOffset = 2867)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: PlayerFooter-PfoAEA0, reason: not valid java name */
    public static final void m1511PlayerFooterPfoAEA0(final boolean controlsVisible, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, ExitTransition controlsExit, float actionSpacing, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        MultiContentMeasurePolicy measurePolicy$iv;
        boolean z4;
        boolean invalid$iv$iv;
        Object obj2;
        Function0 factory$iv$iv$iv;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        int i8;
        Intrinsics.checkNotNullParameter(function3, "skipButton");
        Intrinsics.checkNotNullParameter(function4, "content");
        Composer $composer2 = $composer.startRestartGroup(845086376);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(controlsVisible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(controlsExit)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(actionSpacing)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if (($changed & 1572864) == 0) {
                        int i9 = $dirty;
                        if ($composer2.changedInstance(function4)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        $dirty = i9 | i8;
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                        }
                        if ((i & 32) != 0) {
                            actionSpacing = Dp.constructor-impl(8.0f);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                        }
                        if (function2 == null) {
                            $composer2.startReplaceGroup(-1129713790);
                            float f = actionSpacing;
                            AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                                return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                            }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                            $composer2.endReplaceGroup();
                            scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                Modifier modifier2 = modifier;
                                ExitTransition exitTransition = controlsExit;
                                float f2 = actionSpacing;
                                scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                                    return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                                });
                                return;
                            }
                            return;
                        }
                        $composer2.startReplaceGroup(-1129290950);
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        List contents$iv = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                            return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                        }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                            return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                        }, $composer2, 54)});
                        if (($dirty & 458752) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv = z2 | z3;
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final float f3 = actionSpacing;
                            Object value$iv = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                                public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                    return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                                }

                                public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                    return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                                }

                                public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                    return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                                }

                                public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                    return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                                }

                                /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                                public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                    Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                    Intrinsics.checkNotNullParameter(list, "<destruct>");
                                    List<? extends Measurable> list2 = list.get(0);
                                    List<? extends Measurable> list3 = list.get(1);
                                    List<? extends Measurable> list4 = list.get(2);
                                    long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                    Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                    Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                    Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                    int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f3);
                                    int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                    int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                    int width = Constraints.getMaxWidth-impl(constraints);
                                    boolean z5 = controlsVisible;
                                    return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                        return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                    }, 4, (Object) null);
                                }

                                private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                    Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                    int controlsY = $height - $controls.getHeight();
                                    int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                    if ($controlsVisible) {
                                        Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                    }
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                        Function2 content$iv$iv = LayoutKt.combineAsVirtualLayouts(contents$iv);
                        if ($composer2.changed(measurePolicy$iv)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv$iv = z4;
                        Object it$iv$iv = $composer2.rememberedValue();
                        if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                            Object value$iv$iv = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                            $composer2.updateRememberedValue(value$iv$iv);
                            obj2 = value$iv$iv;
                        } else {
                            obj2 = it$iv$iv;
                        }
                        MeasurePolicy measurePolicy$iv$iv = (MeasurePolicy) obj2;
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
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        content$iv$iv.invoke($composer2, 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier3 = modifier;
                        ExitTransition exitTransition2 = controlsExit;
                        float f4 = actionSpacing;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if (($changed & 1572864) == 0) {
                    int i10 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    $dirty = i10 | i8;
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                    }
                    if ((i & 32) != 0) {
                        actionSpacing = Dp.constructor-impl(8.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                    }
                    if (function2 == null) {
                        $composer2.startReplaceGroup(-1129713790);
                        float f5 = actionSpacing;
                        AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                            return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                        }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                        $composer2.endReplaceGroup();
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier4 = modifier;
                            ExitTransition exitTransition3 = controlsExit;
                            float f6 = actionSpacing;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                                return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                            return;
                        }
                        return;
                    }
                    $composer2.startReplaceGroup(-1129290950);
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    List contents$iv2 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                    }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                    }, $composer2, 54)});
                    if (($dirty & 458752) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        final float f7 = actionSpacing;
                        Object value$iv2 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f7);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        final float f8 = actionSpacing;
                        Object value$iv3 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f8);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    }
                    measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                    Function2 content$iv$iv2 = LayoutKt.combineAsVirtualLayouts(contents$iv2);
                    if ($composer2.changed(measurePolicy$iv)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv$iv = z4;
                    Object it$iv$iv2 = $composer2.rememberedValue();
                    if (invalid$iv$iv) {
                        Object value$iv$iv2 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv2);
                        obj2 = value$iv$iv2;
                    } else {
                        Object value$iv$iv3 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv3);
                        obj2 = value$iv$iv3;
                    }
                    MeasurePolicy measurePolicy$iv$iv2 = (MeasurePolicy) obj2;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    content$iv$iv2.invoke($composer2, 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    ExitTransition exitTransition4 = controlsExit;
                    float f9 = actionSpacing;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(actionSpacing)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i11 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    $dirty = i11 | i8;
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                    }
                    if ((i & 32) != 0) {
                        actionSpacing = Dp.constructor-impl(8.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                    }
                    if (function2 == null) {
                        $composer2.startReplaceGroup(-1129713790);
                        float f10 = actionSpacing;
                        AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                            return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                        }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                        $composer2.endReplaceGroup();
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier6 = modifier;
                            ExitTransition exitTransition5 = controlsExit;
                            float f11 = actionSpacing;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                                return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                            return;
                        }
                        return;
                    }
                    $composer2.startReplaceGroup(-1129290950);
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    List contents$iv3 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                    }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                    }, $composer2, 54)});
                    if (($dirty & 458752) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        final float f12 = actionSpacing;
                        Object value$iv4 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f12);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        final float f13 = actionSpacing;
                        Object value$iv5 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f13);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                    Function2 content$iv$iv3 = LayoutKt.combineAsVirtualLayouts(contents$iv3);
                    if ($composer2.changed(measurePolicy$iv)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv$iv = z4;
                    Object it$iv$iv3 = $composer2.rememberedValue();
                    if (invalid$iv$iv) {
                        Object value$iv$iv4 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv4);
                        obj2 = value$iv$iv4;
                    } else {
                        Object value$iv$iv5 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv5);
                        obj2 = value$iv$iv5;
                    }
                    MeasurePolicy measurePolicy$iv$iv3 = (MeasurePolicy) obj2;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    content$iv$iv3.invoke($composer2, 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier7 = modifier;
                    ExitTransition exitTransition6 = controlsExit;
                    float f14 = actionSpacing;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($changed & 1572864) == 0) {
                int i12 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                $dirty = i12 | i8;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                }
                if ((i & 32) != 0) {
                    actionSpacing = Dp.constructor-impl(8.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                }
                if (function2 == null) {
                    $composer2.startReplaceGroup(-1129713790);
                    float f15 = actionSpacing;
                    AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                        return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                    }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                    $composer2.endReplaceGroup();
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier8 = modifier;
                        ExitTransition exitTransition7 = controlsExit;
                        float f16 = actionSpacing;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                            return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                        return;
                    }
                    return;
                }
                $composer2.startReplaceGroup(-1129290950);
                $composer2.endReplaceGroup();
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                List contents$iv4 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                }, $composer2, 54)});
                if (($dirty & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv) {
                    final float f17 = actionSpacing;
                    Object value$iv6 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f17);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    obj = value$iv6;
                } else {
                    final float f18 = actionSpacing;
                    Object value$iv7 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f18);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                }
                measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                Function2 content$iv$iv4 = LayoutKt.combineAsVirtualLayouts(contents$iv4);
                if ($composer2.changed(measurePolicy$iv)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv$iv = z4;
                Object it$iv$iv4 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv6 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv6);
                    obj2 = value$iv$iv6;
                } else {
                    Object value$iv$iv7 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv7);
                    obj2 = value$iv$iv7;
                }
                MeasurePolicy measurePolicy$iv$iv4 = (MeasurePolicy) obj2;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                content$iv$iv4.invoke($composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                ExitTransition exitTransition8 = controlsExit;
                float f19 = actionSpacing;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(controlsExit)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(actionSpacing)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if (($changed & 1572864) == 0) {
                    int i13 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    $dirty = i13 | i8;
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                    }
                    if ((i & 32) != 0) {
                        actionSpacing = Dp.constructor-impl(8.0f);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                    }
                    if (function2 == null) {
                        $composer2.startReplaceGroup(-1129713790);
                        float f110 = actionSpacing;
                        AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                            return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                        }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                        $composer2.endReplaceGroup();
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier10 = modifier;
                            ExitTransition exitTransition9 = controlsExit;
                            float f111 = actionSpacing;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                                return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                            return;
                        }
                        return;
                    }
                    $composer2.startReplaceGroup(-1129290950);
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    List contents$iv5 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                    }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                        return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                    }, $composer2, 54)});
                    if (($dirty & 458752) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z2 | z3;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        final float f112 = actionSpacing;
                        Object value$iv8 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f112);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    } else {
                        final float f113 = actionSpacing;
                        Object value$iv9 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                            public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                            }

                            public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                                return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                            }

                            public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                                return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                            }

                            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                            public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                                Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                                Intrinsics.checkNotNullParameter(list, "<destruct>");
                                List<? extends Measurable> list2 = list.get(0);
                                List<? extends Measurable> list3 = list.get(1);
                                List<? extends Measurable> list4 = list.get(2);
                                long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                                Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                                Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                                Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                                int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f113);
                                int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                                int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                                int width = Constraints.getMaxWidth-impl(constraints);
                                boolean z5 = controlsVisible;
                                return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                    return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                                }, 4, (Object) null);
                            }

                            private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                                Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                                int controlsY = $height - $controls.getHeight();
                                int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                                if ($controlsVisible) {
                                    Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                                }
                                Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                                return Unit.INSTANCE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        obj = value$iv9;
                    }
                    measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                    Function2 content$iv$iv5 = LayoutKt.combineAsVirtualLayouts(contents$iv5);
                    if ($composer2.changed(measurePolicy$iv)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv$iv = z4;
                    Object it$iv$iv5 = $composer2.rememberedValue();
                    if (invalid$iv$iv) {
                        Object value$iv$iv8 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv8);
                        obj2 = value$iv$iv8;
                    } else {
                        Object value$iv$iv9 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                        $composer2.updateRememberedValue(value$iv$iv9);
                        obj2 = value$iv$iv9;
                    }
                    MeasurePolicy measurePolicy$iv$iv5 = (MeasurePolicy) obj2;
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    content$iv$iv5.invoke($composer2, 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11 = modifier;
                    ExitTransition exitTransition10 = controlsExit;
                    float f114 = actionSpacing;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if (($changed & 1572864) == 0) {
                int i14 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                $dirty = i14 | i8;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                }
                if ((i & 32) != 0) {
                    actionSpacing = Dp.constructor-impl(8.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                }
                if (function2 == null) {
                    $composer2.startReplaceGroup(-1129713790);
                    float f115 = actionSpacing;
                    AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                        return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                    }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                    $composer2.endReplaceGroup();
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier12 = modifier;
                        ExitTransition exitTransition11 = controlsExit;
                        float f116 = actionSpacing;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                            return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                        return;
                    }
                    return;
                }
                $composer2.startReplaceGroup(-1129290950);
                $composer2.endReplaceGroup();
                Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                List contents$iv6 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                }, $composer2, 54)});
                if (($dirty & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv) {
                    final float f117 = actionSpacing;
                    Object value$iv10 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f117);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                } else {
                    final float f118 = actionSpacing;
                    Object value$iv11 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f118);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    obj = value$iv11;
                }
                measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                Function2 content$iv$iv6 = LayoutKt.combineAsVirtualLayouts(contents$iv6);
                if ($composer2.changed(measurePolicy$iv)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv$iv = z4;
                Object it$iv$iv6 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv10 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv10);
                    obj2 = value$iv$iv10;
                } else {
                    Object value$iv$iv11 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv11);
                    obj2 = value$iv$iv11;
                }
                MeasurePolicy measurePolicy$iv$iv6 = (MeasurePolicy) obj2;
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                content$iv$iv6.invoke($composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier13 = modifier;
                ExitTransition exitTransition12 = controlsExit;
                float f119 = actionSpacing;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changed(actionSpacing)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if (($changed & 1572864) == 0) {
                int i15 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                $dirty = i15 | i8;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                }
                if ((i & 32) != 0) {
                    actionSpacing = Dp.constructor-impl(8.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
                }
                if (function2 == null) {
                    $composer2.startReplaceGroup(-1129713790);
                    float f1110 = actionSpacing;
                    AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                        return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                    }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                    $composer2.endReplaceGroup();
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier14 = modifier;
                        ExitTransition exitTransition13 = controlsExit;
                        float f1111 = actionSpacing;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                            return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                        return;
                    }
                    return;
                }
                $composer2.startReplaceGroup(-1129290950);
                $composer2.endReplaceGroup();
                Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                List contents$iv7 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
                }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                    return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
                }, $composer2, 54)});
                if (($dirty & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv) {
                    final float f1112 = actionSpacing;
                    Object value$iv12 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f1112);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    obj = value$iv12;
                } else {
                    final float f1113 = actionSpacing;
                    Object value$iv13 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                        public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                        }

                        public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                            return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                        }

                        public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                            return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                        }

                        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                        public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                            Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                            Intrinsics.checkNotNullParameter(list, "<destruct>");
                            List<? extends Measurable> list2 = list.get(0);
                            List<? extends Measurable> list3 = list.get(1);
                            List<? extends Measurable> list4 = list.get(2);
                            long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                            Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                            Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                            Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                            int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f1113);
                            int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                            int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                            int width = Constraints.getMaxWidth-impl(constraints);
                            boolean z5 = controlsVisible;
                            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                                return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                            }, 4, (Object) null);
                        }

                        private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                            Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                            int controlsY = $height - $controls.getHeight();
                            int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                            if ($controlsVisible) {
                                Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                            }
                            Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    obj = value$iv13;
                }
                measurePolicy$iv = (MultiContentMeasurePolicy) obj;
                Function2 content$iv$iv7 = LayoutKt.combineAsVirtualLayouts(contents$iv7);
                if ($composer2.changed(measurePolicy$iv)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv$iv = z4;
                Object it$iv$iv7 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv12 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv12);
                    obj2 = value$iv$iv12;
                } else {
                    Object value$iv$iv13 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                    $composer2.updateRememberedValue(value$iv$iv13);
                    obj2 = value$iv$iv13;
                }
                MeasurePolicy measurePolicy$iv$iv7 = (MeasurePolicy) obj2;
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                content$iv$iv7.invoke($composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier15 = modifier;
                ExitTransition exitTransition14 = controlsExit;
                float f1114 = actionSpacing;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if (($changed & 1572864) == 0) {
            int i16 = $dirty;
            if ($composer2.changedInstance(function4)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            $dirty = i16 | i8;
        }
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                controlsExit = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            }
            if ((i & 32) != 0) {
                actionSpacing = Dp.constructor-impl(8.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(845086376, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
            }
            if (function2 == null) {
                $composer2.startReplaceGroup(-1129713790);
                float f1115 = actionSpacing;
                AnimatedVisibilityKt.AnimatedVisibility(controlsVisible, modifier, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), controlsExit, (String) null, ComposableLambdaKt.rememberComposableLambda(-2016928037, true, (v3, v4, v5) -> {
                    return PlayerFooter_PfoAEA0$lambda$0(r7, r8, r9, v3, v4, v5);
                }, $composer2, 54), $composer2, 196992 | (14 & $dirty) | (112 & ($dirty >> 6)) | (7168 & ($dirty >> 3)), 16);
                $composer2.endReplaceGroup();
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier16 = modifier;
                    ExitTransition exitTransition15 = controlsExit;
                    float f1116 = actionSpacing;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v9, v10) -> {
                        return PlayerFooter_PfoAEA0$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1129290950);
            $composer2.endReplaceGroup();
            Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            List contents$iv8 = CollectionsKt.listOf(new Function2[]{ComposableLambdaKt.rememberComposableLambda(728259238, true, (v1, v2) -> {
                return PlayerFooter_PfoAEA0$lambda$2(r4, v1, v2);
            }, $composer2, 54), function2, ComposableLambdaKt.rememberComposableLambda(-1663044380, true, (v1, v2) -> {
                return PlayerFooter_PfoAEA0$lambda$3(r4, v1, v2);
            }, $composer2, 54)});
            if (($dirty & 458752) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z2 | z3;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv) {
                final float f1117 = actionSpacing;
                Object value$iv14 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                    public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                        return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                        return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                    }

                    public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                        return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                        return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                    }

                    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                    public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                        Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                        Intrinsics.checkNotNullParameter(list, "<destruct>");
                        List<? extends Measurable> list2 = list.get(0);
                        List<? extends Measurable> list3 = list.get(1);
                        List<? extends Measurable> list4 = list.get(2);
                        long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                        Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                        Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                        Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                        int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f1117);
                        int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                        int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                        int width = Constraints.getMaxWidth-impl(constraints);
                        boolean z5 = controlsVisible;
                        return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                            return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                        }, 4, (Object) null);
                    }

                    private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                        Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                        int controlsY = $height - $controls.getHeight();
                        int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                        if ($controlsVisible) {
                            Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                        }
                        Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv14);
                obj = value$iv14;
            } else {
                final float f1118 = actionSpacing;
                Object value$iv15 = (MultiContentMeasurePolicy) new MultiContentMeasurePolicy() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt$PlayerFooter$5$1
                    public final /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                        return super.minIntrinsicWidth($this$minIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                        return super.minIntrinsicHeight($this$minIntrinsicHeight, list, width);
                    }

                    public final /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
                        return super.maxIntrinsicWidth($this$maxIntrinsicWidth, list, height);
                    }

                    public final /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
                        return super.maxIntrinsicHeight($this$maxIntrinsicHeight, list, width);
                    }

                    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
                    public final MeasureResult m1512measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                        Intrinsics.checkNotNullParameter($this$measure_u2d3p2s80s, "$this$Layout");
                        Intrinsics.checkNotNullParameter(list, "<destruct>");
                        List<? extends Measurable> list2 = list.get(0);
                        List<? extends Measurable> list3 = list.get(1);
                        List<? extends Measurable> list4 = list.get(2);
                        long looseConstraints = Constraints.copy-Zbe2FdA$default(constraints, 0, 0, 0, 0, 10, (Object) null);
                        Placeable skip = ((Measurable) CollectionsKt.single(list2)).measure-BRTryo0(looseConstraints);
                        Placeable card = ((Measurable) CollectionsKt.single(list3)).measure-BRTryo0(looseConstraints);
                        Placeable controls = ((Measurable) CollectionsKt.single(list4)).measure-BRTryo0(looseConstraints);
                        int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(f1118);
                        int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast(((card.getHeight() - skip.getHeight()) + 1) / 2, 0);
                        int height = ConstraintsKt.constrainHeight-K40F9xA(constraints, rowHeight + gap + controls.getHeight());
                        int width = Constraints.getMaxWidth-impl(constraints);
                        boolean z5 = controlsVisible;
                        return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, height, (Map) null, (v7) -> {
                            return measure_3p2s80s$lambda$0(r4, r5, r6, r7, r8, r9, r10, v7);
                        }, 4, (Object) null);
                    }

                    private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                        Intrinsics.checkNotNullParameter($this$layout, "$this$layout");
                        int controlsY = $height - $controls.getHeight();
                        int cardY = (controlsY - $gap) - (($skip.getHeight() + $card.getHeight()) / 2);
                        if ($controlsVisible) {
                            Placeable.PlacementScope.placeRelative$default($this$layout, $controls, 0, controlsY, 0.0f, 4, (Object) null);
                        }
                        Placeable.PlacementScope.placeRelative$default($this$layout, $card, $width - $card.getWidth(), RangesKt.coerceAtLeast(cardY, 0), 0.0f, 4, (Object) null);
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv15);
                obj = value$iv15;
            }
            measurePolicy$iv = (MultiContentMeasurePolicy) obj;
            Function2 content$iv$iv8 = LayoutKt.combineAsVirtualLayouts(contents$iv8);
            if ($composer2.changed(measurePolicy$iv)) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv$iv = z4;
            Object it$iv$iv8 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv14 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                $composer2.updateRememberedValue(value$iv$iv14);
                obj2 = value$iv$iv14;
            } else {
                Object value$iv$iv15 = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                $composer2.updateRememberedValue(value$iv$iv15);
                obj2 = value$iv$iv15;
            }
            MeasurePolicy measurePolicy$iv$iv8 = (MeasurePolicy) obj2;
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            content$iv$iv8.invoke($composer2, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier17 = modifier;
            ExitTransition exitTransition16 = controlsExit;
            float f1119 = actionSpacing;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return PlayerFooter_PfoAEA0$lambda$5(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 728259238, startOffset = 1693, endOffset = 1714)
    @Composable
    private static final Unit PlayerFooter_PfoAEA0$lambda$2(Function3 $skipButton, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728259238, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:46)");
            }
            $skipButton.invoke(Boolean.FALSE, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2016928037, startOffset = 1285, endOffset = 1588)
    @Composable
    private static final Unit PlayerFooter_PfoAEA0$lambda$0(float $actionSpacing, Function3 $content, Function3 $skipButton, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016928037, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:32)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope $this$PlayerFooter_PfoAEA0_u24lambda_u240_u240 = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenterEnd();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            $skipButton.invoke(Boolean.TRUE, $composer, 6);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, $actionSpacing), $composer, 0);
            $content.invoke($this$PlayerFooter_PfoAEA0_u24lambda_u240_u240, $composer, 6);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1663044380, startOffset = 1727, endOffset = 1756)
    @Composable
    private static final Unit PlayerFooter_PfoAEA0$lambda$3(Function3 $content, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1663044380, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:46)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            $content.invoke(ColumnScopeInstance.INSTANCE, $composer, 6);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
