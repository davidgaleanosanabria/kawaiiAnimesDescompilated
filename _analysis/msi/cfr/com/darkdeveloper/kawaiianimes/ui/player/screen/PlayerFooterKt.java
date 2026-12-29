/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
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
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.LayoutKt
 *  androidx.compose.ui.layout.Measurable
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.layout.MeasureResult
 *  androidx.compose.ui.layout.MeasureScope
 *  androidx.compose.ui.layout.MultiContentMeasurePolicy
 *  androidx.compose.ui.layout.MultiContentMeasurePolicyKt
 *  androidx.compose.ui.layout.Placeable
 *  androidx.compose.ui.layout.Placeable$PlacementScope
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Constraints
 *  androidx.compose.ui.unit.ConstraintsKt
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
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
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooterKt;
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
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u00a2\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0013\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u00a2\u0006\u0002\b\u00062&\u0010\u0007\u001a\"\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\b\u00a2\u0006\u0002\b\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\b\u00a2\u0006\u0002\b\u0006\u00a2\u0006\u0002\b\u0014H\u0007b\u0002\b\u0006b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001a"}, d2={"PlayerFooter", "", "controlsVisible", "", "countdown", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "skipButton", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "enabled", "modifier", "Landroidx/compose/ui/Modifier;", "controlsExit", "Landroidx/compose/animation/ExitTransition;", "actionSpacing", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "PlayerFooter-PfoAEA0", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/ExitTransition;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlayerFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerFooter.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerFooterKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,67:1\n142#2:68\n1047#3,6:69\n1047#3,6:80\n169#4,5:75\n81#4,6:86\n88#4,6:101\n96#4:110\n175#4:111\n81#4,6:123\n88#4,6:138\n81#4,6:154\n88#4,6:169\n96#4:178\n96#4:182\n81#4,6:195\n88#4,6:210\n96#4:219\n402#5,9:92\n411#5,3:107\n402#5,9:129\n411#5:144\n402#5,9:160\n411#5,3:175\n412#5,2:180\n402#5,9:201\n411#5,3:216\n87#6:112\n83#6,10:113\n94#6:183\n87#6:184\n83#6,10:185\n94#6:220\n70#7:145\n68#7,8:146\n77#7:179\n*S KotlinDebug\n*F\n+ 1 PlayerFooter.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerFooterKt\n*L\n28#1:68\n48#1:69,6\n45#1:80,6\n45#1:75,5\n45#1:86,6\n45#1:101,6\n45#1:110\n45#1:111\n33#1:123,6\n33#1:138,6\n34#1:154,6\n34#1:169,6\n34#1:178\n33#1:182\n47#1:195,6\n47#1:210,6\n47#1:219\n45#1:92,9\n45#1:107,3\n33#1:129,9\n33#1:144\n34#1:160,9\n34#1:175,3\n33#1:180,2\n47#1:201,9\n47#1:216,3\n33#1:112\n33#1:113,10\n33#1:183\n47#1:184\n47#1:185,10\n47#1:220\n34#1:145\n34#1:146,8\n34#1:179\n*E\n"})
public final class PlayerFooterKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=845086376, startOffset=832, endOffset=2867)
    public static final void PlayerFooter-PfoAEA0(boolean controlsVisible, Function2<? super Composer, ? super Integer, Unit> countdown, Function3<? super Boolean, ? super Composer, ? super Integer, Unit> skipButton, Modifier modifier, ExitTransition controlsExit, float actionSpacing, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed, int n) {
        int $dirty;
        block41: {
            int n2;
            int n3;
            block40: {
                block39: {
                    block38: {
                        int n4;
                        int n5;
                        block37: {
                            block36: {
                                block35: {
                                    int n6;
                                    int n7;
                                    block34: {
                                        block33: {
                                            Intrinsics.checkNotNullParameter(skipButton, (String)"skipButton");
                                            Intrinsics.checkNotNullParameter(content, (String)"content");
                                            $composer = $composer.startRestartGroup(845086376);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed(controlsVisible) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changedInstance(countdown) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= $composer.changedInstance(skipButton) ? 256 : 128;
                                            }
                                            if ((n & 8) == 0) break block33;
                                            n7 = $dirty;
                                            n6 = 3072;
                                            break block34;
                                        }
                                        if (($changed & 0xC00) != 0) break block35;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 2048 : 1024;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x10) == 0) break block36;
                                n5 = $dirty;
                                n4 = 24576;
                                break block37;
                            }
                            if (($changed & 0x6000) != 0) break block38;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)controlsExit) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block39;
                    n3 = $dirty;
                    n2 = 196608;
                    break block40;
                }
                if (($changed & 0x30000) != 0) break block41;
                n3 = $dirty;
                n2 = $composer.changed(actionSpacing) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(content) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            void content$iv$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            void $this$cache$iv$iv;
            void measurePolicy$iv;
            void modifier$iv;
            Function2 contents$iv;
            Object object2;
            MultiContentMeasurePolicy value$iv;
            Modifier $this$cache$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                controlsExit = EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null);
            }
            if ((n & 0x20) != 0) {
                actionSpacing = Dp.constructor-impl((float)8.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)845086376, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter (PlayerFooter.kt:29)");
            }
            if (countdown == null) {
                $composer.startReplaceGroup(-1129713790);
                EnterTransition enterTransition = EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null);
                AnimatedVisibilityKt.AnimatedVisibility((boolean)controlsVisible, (Modifier)modifier, (EnterTransition)enterTransition, (ExitTransition)controlsExit, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-2016928037, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerFooterKt.PlayerFooter_PfoAEA0$lambda$0(actionSpacing, content, skipButton, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30180 | 0xE & $dirty | 0x70 & $dirty >> 6 | 0x1C00 & $dirty >> 3), (int)16);
                $composer.endReplaceGroup();
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerFooterKt.PlayerFooter_PfoAEA0$lambda$1(controlsVisible, countdown, skipButton, modifier, controlsExit, actionSpacing, content, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            $composer.startReplaceGroup(-1129290950);
            $composer.endReplaceGroup();
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            Object[] objectArray = new Function2[3];
            Object[] objectArray2 = objectArray;
            objectArray[0] = ComposableLambdaKt.rememberComposableLambda((int)728259238, (boolean)true, (arg_0, arg_1) -> PlayerFooterKt.PlayerFooter_PfoAEA0$lambda$2(skipButton, arg_0, arg_1), (Composer)$composer, (int)54);
            objectArray2[1] = countdown;
            objectArray2[2] = ComposableLambdaKt.rememberComposableLambda((int)-1663044380, (boolean)true, (arg_0, arg_1) -> PlayerFooterKt.PlayerFooter_PfoAEA0$lambda$3(content, arg_0, arg_1), (Composer)$composer, (int)54);
            List list = CollectionsKt.listOf((Object[])objectArray2);
            Composer composer = $composer;
            boolean invalid$iv22 = ($dirty & 0x70000) == 131072 | ($dirty & 0xE) == 4;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                value$iv = new MultiContentMeasurePolicy(actionSpacing, controlsVisible){
                    private /* synthetic */ float $actionSpacing;
                    private /* synthetic */ boolean $controlsVisible;
                    {
                        void var2_2;
                        void var1_1;
                        this.$actionSpacing = var1_1;
                        this.$controlsVisible = var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final MeasureResult measure-3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
                        void var3_4;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)$this$measure_u2d3p2s80s, (String)"$this$Layout");
                        Intrinsics.checkNotNullParameter(list, (String)"<destruct>");
                        List<? extends Measurable> skipItems = list.get(0);
                        List<? extends Measurable> countdownItems = list.get(1);
                        List<? extends Measurable> controlsItems = list.get(2);
                        long looseConstraints = Constraints.copy-Zbe2FdA$default((long)constraints, (int)0, (int)0, (int)0, (int)0, (int)10, null);
                        Placeable skip = ((Measurable)CollectionsKt.single(skipItems)).measure-BRTryo0(looseConstraints);
                        Placeable card = ((Measurable)CollectionsKt.single(countdownItems)).measure-BRTryo0(looseConstraints);
                        Placeable controls = ((Measurable)CollectionsKt.single(controlsItems)).measure-BRTryo0(looseConstraints);
                        int gap = $this$measure_u2d3p2s80s.roundToPx-0680j_4(this.$actionSpacing);
                        int rowHeight = skip.getHeight() + RangesKt.coerceAtLeast((int)((card.getHeight() - skip.getHeight() + 1) / 2), (int)0);
                        int height = ConstraintsKt.constrainHeight-K40F9xA((long)constraints, (int)(rowHeight + gap + controls.getHeight()));
                        int width = Constraints.getMaxWidth-impl((long)constraints);
                        return MeasureScope.layout$default((MeasureScope)var1_1, (int)width, (int)height, null, arg_0 -> PlayerFooter.5.1.measure_3p2s80s$lambda$0(height, list, gap, skip, card, this.$controlsVisible, (int)var3_4, arg_0), (int)4, null);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit measure_3p2s80s$lambda$0(int $height, Placeable $controls, int $gap, Placeable $skip, Placeable $card, boolean $controlsVisible, int $width, Placeable.PlacementScope $this$layout) {
                        void var2_2;
                        void var3_3;
                        Intrinsics.checkNotNullParameter((Object)$this$layout, (String)"$this$layout");
                        int controlsY = $height - $controls.getHeight();
                        int cardY = controlsY - $gap - (var3_3.getHeight() + $card.getHeight()) / 2;
                        if ($controlsVisible) {
                            int n;
                            void var1_1;
                            Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope)$this$layout, (Placeable)var1_1, (int)0, (int)n, (float)0.0f, (int)4, null);
                        }
                        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope)$this$layout, (Placeable)$card, (int)($width - $card.getWidth()), (int)RangesKt.coerceAtLeast((int)var2_2, (int)0), (float)0.0f, (int)4, null);
                        return Unit.INSTANCE;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (MultiContentMeasurePolicy)object2;
            MultiContentMeasurePolicy invalid$iv22 = it$iv;
            it$iv = list;
            $this$cache$iv = modifier2;
            Composer $composer$iv = $composer;
            contents$iv = LayoutKt.combineAsVirtualLayouts((List)contents$iv);
            value$iv = modifier$iv;
            list = $composer$iv;
            boolean invalid$iv$iv = $composer$iv.changed((Object)measurePolicy$iv);
            Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                MeasurePolicy value$iv$iv = MultiContentMeasurePolicyKt.createMeasurePolicy((MultiContentMeasurePolicy)measurePolicy$iv);
                $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
                object = value$iv$iv;
            } else {
                object = it$iv$iv;
            }
            MeasurePolicy measurePolicy = (MeasurePolicy)object;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 value$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            content$iv$iv.invoke((Object)$composer$iv$iv$iv, (Object)0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerFooterKt.PlayerFooter_PfoAEA0$lambda$5(bl, (Function2)var1_1, (Function3)var2_2, (Modifier)var3_3, controlsExit, actionSpacing, content, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2016928037, startOffset=1285, endOffset=1588)
    private static final Unit PlayerFooter_PfoAEA0$lambda$0(float $actionSpacing, Function3 $content, Function3 $skipButton, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_3;
            void var1_1;
            float f;
            void $composer2;
            void var2_2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2016928037, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:32)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope $this$PlayerFooter_PfoAEA0_u24lambda_u240_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            localMap$iv$iv = Alignment.Companion.getCenterEnd();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            var2_2.invoke((Object)Boolean.TRUE, (Object)$composer2, (Object)6);
            $composer$iv$iv$iv2.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)f), (Composer)$composer3, (int)0);
            var1_1.invoke((Object)$this$PlayerFooter_PfoAEA0_u24lambda_u240_u240, (Object)var3_3, (Object)6);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var4_4;
            var4_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerFooter_PfoAEA0$lambda$1(boolean $controlsVisible, Function2 $countdown, Function3 $skipButton, Modifier $modifier, ExitTransition $controlsExit, float $actionSpacing, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerFooterKt.PlayerFooter-PfoAEA0($controlsVisible, (Function2<? super Composer, ? super Integer, Unit>)var1_1, (Function3<? super Boolean, ? super Composer, ? super Integer, Unit>)var2_2, (Modifier)var3_3, $controlsExit, $actionSpacing, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=728259238, startOffset=1693, endOffset=1714)
    private static final Unit PlayerFooter_PfoAEA0$lambda$2(Function3 $skipButton, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function3 function3;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)728259238, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:46)");
            }
            function3.invoke((Object)Boolean.FALSE, (Object)$composer, (Object)6);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1663044380, startOffset=1727, endOffset=1756)
    private static final Unit PlayerFooter_PfoAEA0$lambda$3(Function3 $content, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var3_6;
            Function3 function3;
            void var2_3;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1663044380, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerFooter.<anonymous> (PlayerFooter.kt:46)");
            }
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var2_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            function3.invoke((Object)ColumnScopeInstance.INSTANCE, (Object)var1_1, (Object)6);
            var3_6.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerFooter_PfoAEA0$lambda$5(boolean $controlsVisible, Function2 $countdown, Function3 $skipButton, Modifier $modifier, ExitTransition $controlsExit, float $actionSpacing, Function3 $content, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerFooterKt.PlayerFooter-PfoAEA0($controlsVisible, (Function2<? super Composer, ? super Integer, Unit>)var1_1, (Function3<? super Boolean, ? super Composer, ? super Integer, Unit>)var2_2, (Modifier)var3_3, $controlsExit, $actionSpacing, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

