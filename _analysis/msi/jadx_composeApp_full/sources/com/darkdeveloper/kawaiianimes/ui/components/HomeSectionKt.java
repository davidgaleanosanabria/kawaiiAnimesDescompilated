package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HomeSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/HomeSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u007f\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2&\u0010\u000b\u001a\"\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0010H\u0007b\u0002\b\u0010b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0011¨\u0006\u0015"}, d2 = {"HomeSection", "", "T", "title", "", "items", "", "modifier", "Landroidx/compose/ui/Modifier;", "onViewAll", "Lkotlin/Function0;", "itemContent", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nHomeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HomeSectionKt\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n205#2,13:65\n87#3:78\n84#3,9:79\n94#3:120\n81#4,6:88\n88#4,6:103\n96#4:119\n402#5,9:94\n411#5:109\n412#5,2:117\n142#6:110\n1047#7,6:111\n*S KotlinDebug\n*F\n+ 1 HomeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HomeSectionKt\n*L\n52#1:65,13\n44#1:78\n44#1:79,9\n44#1:120\n44#1:88,6\n44#1:103,6\n44#1:119\n44#1:94,9\n44#1:109\n44#1:117,2\n50#1:110\n51#1:111,6\n*E\n"})
public final class HomeSectionKt {
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:57:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2 A[RETURN] */
    @FunctionKeyMeta(key = -18035484, startOffset = 1320, endOffset = 2331)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static <T> void HomeSection(String title, List<? extends T> list, Modifier modifier, Function0<Unit> function0, Function3<? super T, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        int i6;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function3, "itemContent");
        Composer $composer2 = $composer.startRestartGroup(-18035484);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i7 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    $dirty = i7 | i6;
                }
                if (($dirty & 9363) != 9362) {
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
                    if ((i & 8) != 0) {
                        function0 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-18035484, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                    }
                    if (list.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Modifier modifier2 = modifier;
                    Function0<Unit> function1 = function0;
                    AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                        return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 196992, 26);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    Function0<Unit> function2 = function0;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($changed & 24576) == 0) {
                int i8 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                $dirty = i8 | i6;
            }
            if (($dirty & 9363) != 9362) {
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
                if ((i & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-18035484, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                }
                if (list.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifier4 = modifier;
                Function0<Unit> function4 = function0;
                AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                    return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 196992, 26);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                Function0<Unit> function5 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i9 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                $dirty = i9 | i6;
            }
            if (($dirty & 9363) != 9362) {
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
                if ((i & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-18035484, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                }
                if (list.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifier6 = modifier;
                Function0<Unit> function6 = function0;
                AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                    return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 196992, 26);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                Function0<Unit> function7 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($changed & 24576) == 0) {
            int i10 = $dirty;
            if ($composer2.changedInstance(function3)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            $dirty = i10 | i6;
        }
        if (($dirty & 9363) != 9362) {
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
            if ((i & 8) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-18035484, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
            }
            if (list.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Modifier modifier8 = modifier;
            Function0<Unit> function8 = function0;
            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
            }, $composer2, 54), $composer2, 196992, 26);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            Function0<Unit> function9 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -344674036, startOffset = 1671, endOffset = 2329)
    @Composable
    private static final Unit HomeSection$lambda$0(Modifier $modifier, String $title, Function0 $onViewAll, List $items, Function3 $itemContent, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-344674036, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection.<anonymous> (HomeSection.kt:43)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $modifier);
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
            SectionHeaderKt.SectionHeader($title, $onViewAll, null, $composer, 0, 4);
            Modifier modifierFocusable$default = FocusableKt.focusable$default(Modifier.Companion, false, (MutableInteractionSource) null, 3, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer, 6));
            Modifier modifier = modifierFocusable$default;
            LazyListState lazyListState = null;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance($items) | $composer.changed($itemContent);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return HomeSection$lambda$0$0$0$0(r0, r1, v2);
                };
                modifier = modifier;
                lazyListState = null;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 390, 0, 1002);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1854sectionSpacingchRvn1I($composer, 6)), $composer, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeSection$lambda$0$0$0$0(final List $items, final Function3 $itemContent, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function2 key$iv = (v0, v1) -> {
            return HomeSection$lambda$0$0$0$0$0(v0, v1);
        };
        $this$LazyRow.items($items.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.HomeSectionKt$HomeSection$lambda$0$0$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $items.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $items.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.HomeSectionKt$HomeSection$lambda$0$0$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                $items.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $items.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.HomeSectionKt$HomeSection$lambda$0$0$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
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
                Object item = $items.get(it);
                $composer.startReplaceGroup(721212021);
                $itemContent.invoke(item, $composer, Integer.valueOf(14 & (((14 & $dirty) | (112 & $dirty)) >> 6)));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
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
                    Object obj = $items.get(iIntValue);
                    composer.startReplaceGroup(721212021);
                    $itemContent.invoke(obj, composer, Integer.valueOf(14 & (((14 & i) | (112 & i)) >> 6)));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Object HomeSection$lambda$0$0$0$0$0(int index, Object item) {
        return Integer.valueOf(item != null ? item.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0122  */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    private static final Unit HomeSection$lambda$1(String $title, List $items, Modifier $modifier, Function0 $onViewAll, Function3 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        int i5;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function0 function0 = $onViewAll;
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($title, "title");
        Intrinsics.checkNotNullParameter($items, "items");
        Intrinsics.checkNotNullParameter($itemContent, "itemContent");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-18035484);
        int i6 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i6 |= composerStartRestartGroup.changed($title) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i6 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($items) : composerStartRestartGroup.changedInstance($items) ? 32 : 16;
        }
        if (($$default & 4) == 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i = i6;
                i2 = composerStartRestartGroup.changed(modifier) ? 256 : 128;
            }
            if (($$default & 8) != 0) {
                if ((iUpdateChangedFlags & 3072) == 0) {
                    i3 = i6;
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                }
                if ((iUpdateChangedFlags & 24576) == 0) {
                    int i7 = i6;
                    if (composerStartRestartGroup.changedInstance($itemContent)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i6 = i7 | i5;
                }
                if ((i6 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                    if (($$default & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 8) != 0) {
                        function0 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-18035484, i6, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                    }
                    if ($items.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Modifier modifier2 = modifier;
                    Function0 function1 = function0;
                    AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                        return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 196992, 26);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    Function0 function2 = function0;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i6;
            i4 = 3072;
            i6 = i3 | i4;
            if ((iUpdateChangedFlags & 24576) == 0) {
                int i8 = i6;
                if (composerStartRestartGroup.changedInstance($itemContent)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 = i8 | i5;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                if (($$default & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-18035484, i6, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                }
                if ($items.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifier4 = modifier;
                Function0 function3 = function0;
                AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                    return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196992, 26);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                Function0 function4 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
            return Unit.INSTANCE;
        }
        i = i6;
        i2 = 384;
        i6 = i | i2;
        if (($$default & 8) != 0) {
            if ((iUpdateChangedFlags & 3072) == 0) {
                i3 = i6;
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
            }
            if ((iUpdateChangedFlags & 24576) == 0) {
                int i9 = i6;
                if (composerStartRestartGroup.changedInstance($itemContent)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 = i9 | i5;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                if (($$default & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-18035484, i6, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                }
                if ($items.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Modifier modifier6 = modifier;
                Function0 function5 = function0;
                AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                    return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196992, 26);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                Function0 function6 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i6;
        i4 = 3072;
        i6 = i3 | i4;
        if ((iUpdateChangedFlags & 24576) == 0) {
            int i10 = i6;
            if (composerStartRestartGroup.changedInstance($itemContent)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i10 | i5;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            if (($$default & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (($$default & 8) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-18035484, i6, -1, "com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
            }
            if ($items.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Modifier modifier8 = modifier;
            Function0 function7 = function0;
            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), (Alignment.Vertical) null, false, (Function1) null, 14, (Object) null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-344674036, true, (v5, v6, v7) -> {
                return HomeSection$lambda$0(r7, r8, r9, r10, r11, v5, v6, v7);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196992, 26);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            Function0 function8 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return HomeSection$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
        return Unit.INSTANCE;
    }
}
