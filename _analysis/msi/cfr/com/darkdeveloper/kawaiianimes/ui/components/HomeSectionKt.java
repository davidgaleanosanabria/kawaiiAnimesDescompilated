/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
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
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.FocusableKt;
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
import com.darkdeveloper.kawaiianimes.ui.components.SectionHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.Collection;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u007f\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2&\u0010\u000b\u001a\"\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\f\u00a2\u0006\u0002\b\u0010H\u0007b\u0002\b\u0010b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0015"}, d2={"HomeSection", "", "T", "title", "", "items", "", "modifier", "Landroidx/compose/ui/Modifier;", "onViewAll", "Lkotlin/Function0;", "itemContent", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nHomeSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HomeSectionKt\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n205#2,13:65\n87#3:78\n84#3,9:79\n94#3:120\n81#4,6:88\n88#4,6:103\n96#4:119\n402#5,9:94\n411#5:109\n412#5,2:117\n142#6:110\n1047#7,6:111\n*S KotlinDebug\n*F\n+ 1 HomeSection.kt\ncom/darkdeveloper/kawaiianimes/ui/components/HomeSectionKt\n*L\n52#1:65,13\n44#1:78\n44#1:79,9\n44#1:120\n44#1:88,6\n44#1:103,6\n44#1:119\n44#1:94,9\n44#1:109\n44#1:117,2\n50#1:110\n51#1:111,6\n*E\n"})
public final class HomeSectionKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-18035484, startOffset=1320, endOffset=2331)
    private static <T> void HomeSection(String title, List<? extends T> items2, Modifier modifier, Function0<Unit> onViewAll, Function3<? super T, ? super Composer, ? super Integer, Unit> itemContent, Composer $composer, int $changed, int n) {
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    block20: {
                        int n4;
                        int n5;
                        block19: {
                            block18: {
                                Intrinsics.checkNotNullParameter((Object)title, (String)"title");
                                Intrinsics.checkNotNullParameter(items2, (String)"items");
                                Intrinsics.checkNotNullParameter(itemContent, (String)"itemContent");
                                $composer = $composer.startRestartGroup(-18035484);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)title) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= (($changed & 0x40) == 0 ? $composer.changed(items2) : $composer.changedInstance(items2)) ? 32 : 16;
                                }
                                if ((n & 4) == 0) break block18;
                                n5 = $dirty;
                                n4 = 384;
                                break block19;
                            }
                            if (($changed & 0x180) != 0) break block20;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block21;
                    n3 = $dirty;
                    n2 = 3072;
                    break block22;
                }
                if (($changed & 0xC00) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changedInstance(onViewAll) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(itemContent) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                onViewAll = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-18035484, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
            }
            AnimatedVisibilityKt.AnimatedVisibility((!((Collection)items2).isEmpty() ? 1 : 0) != 0, null, (EnterTransition)EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), null, (boolean)false, null, (int)14, null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)500, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null)), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-344674036, (boolean)true, (arg_0, arg_1, arg_2) -> HomeSectionKt.HomeSection$lambda$0(modifier, title, onViewAll, items2, itemContent, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196992, (int)26);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeSectionKt.HomeSection$lambda$1(string2, (List)var1_1, (Modifier)var2_2, (Function0)var3_3, itemContent, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final Object HomeSection$lambda$0$0$0$0$0(int index, Object item) {
        Object object = item;
        return object != null ? object.hashCode() : 0;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeSection$lambda$0$0$0$0(List $items, Function3 $itemContent, LazyListScope $this$LazyRow) {
        void var1_1;
        List list;
        void var3_3;
        List items$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function2 key$iv = HomeSectionKt::HomeSection$lambda$0$0$0$0$0;
        var2_2.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>((Function2)var3_3, items$iv){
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
        } : null, (Function1)new Function1<Integer, Object>(items$iv){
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
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (Function3)var1_1){
            private /* synthetic */ List $items;
            private /* synthetic */ Function3 $itemContent$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$itemContent$inlined = function3;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items2, int it, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer $composer2 = $composer;
                    E item = this.$items.get(it);
                    $composer2.startReplaceGroup(721212021);
                    this.$itemContent$inlined.invoke((Object)var3_5, (Object)$composer2, (Object)(0xE & var1_2 >> 6));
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
    @FunctionKeyMeta(key=-344674036, startOffset=1671, endOffset=2329)
    private static final Unit HomeSection$lambda$0(Modifier $modifier, String $title, Function0 $onViewAll, List $items, Function3 $itemContent, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Modifier modifier;
            Object object;
            Function1 function1;
            void $this$cache$iv;
            Modifier $composer2;
            PaddingValues measurePolicy$iv$iv;
            Modifier modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-344674036, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.HomeSection.<anonymous> (HomeSection.kt:43)");
            }
            Composer $composer$iv = $composer;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Modifier $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            SectionHeaderKt.SectionHeader($title, (Function0<Unit>)$onViewAll, null, (Composer)$composer2, 0, 4);
            $title = FocusableKt.focusable$default((Modifier)((Modifier)Modifier.Companion), (boolean)false, null, (int)3, null);
            $onViewAll = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.itemSpacing-chRvn1I((Composer)$composer2, 6));
            measurePolicy$iv$iv = PaddingKt.PaddingValues-YgX7TsA$default((float)Dp.constructor-impl((float)4.0f), (float)0.0f, (int)2, null);
            String string2 = $title;
            Object v1 = null;
            Object object2 = measurePolicy$iv$iv;
            boolean bl = false;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)$onViewAll;
            Object v5 = null;
            Object v6 = null;
            boolean bl2 = false;
            Object v8 = null;
            Object v9 = null;
            $title = $composer2;
            boolean invalid$iv2 = $composer2.changedInstance((Object)$items) | $composer2.changed((Object)$itemContent);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                void var2_4;
                Function1 function12;
                Arrangement.Horizontal invalid$iv2 = horizontal;
                it$iv = object2;
                String string3 = string2;
                function12 = arg_0 -> HomeSectionKt.HomeSection$lambda$0$0$0$0((List)function12, $itemContent, arg_0);
                string2 = string3;
                v1 = null;
                object2 = it$iv;
                bl = false;
                horizontal = invalid$iv2;
                v5 = null;
                v6 = null;
                bl2 = false;
                v8 = null;
                v9 = null;
                Function1 value$iv = function12;
                function1.updateRememberedValue((Object)value$iv);
                object = var2_4;
            } else {
                object = it$iv;
            }
            function1 = (Function1)object;
            LazyDslKt.LazyRow((Modifier)string2, v1, (PaddingValues)object2, (boolean)bl, (Arrangement.Horizontal)horizontal, v5, v6, (boolean)bl2, v8, v9, (Function1)function1, (Composer)$composer2, (int)390, (int)0, (int)1002);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.sectionSpacing-chRvn1I((Composer)$composer2, 6)), (Composer)modifier, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var6_8;
            var6_8.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit HomeSection$lambda$1(String $title, List $items, Modifier $modifier, Function0 $onViewAll, Function3 $itemContent, int $$changed, int $$default, Composer $composer, int $force) {
        block23: {
            Function0 function0;
            Modifier modifier;
            int n;
            void var1_1;
            String string2;
            Function3 function3;
            Composer composer;
            int n2;
            int n3;
            block22: {
                int n4;
                int n5;
                block21: {
                    block20: {
                        block19: {
                            int n6;
                            int n7;
                            block18: {
                                block17: {
                                    n3 = $$default;
                                    n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                    composer = $composer;
                                    function3 = $itemContent;
                                    string2 = $title;
                                    Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
                                    Intrinsics.checkNotNullParameter((Object)var1_1, (String)"items");
                                    Intrinsics.checkNotNullParameter((Object)function3, (String)"itemContent");
                                    composer = composer.startRestartGroup(-18035484);
                                    n = n2;
                                    if ((n2 & 6) == 0) {
                                        n |= composer.changed((Object)string2) ? 4 : 2;
                                    }
                                    if ((n2 & 0x30) == 0) {
                                        n |= ((n2 & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                                    }
                                    if ((n3 & 4) == 0) break block17;
                                    n7 = n;
                                    n6 = 384;
                                    break block18;
                                }
                                if ((n2 & 0x180) != 0) break block19;
                                n7 = n;
                                n6 = composer.changed((Object)modifier) ? 256 : 128;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 8) == 0) break block20;
                        n5 = n;
                        n4 = 3072;
                        break block21;
                    }
                    if ((n2 & 0xC00) != 0) break block22;
                    n5 = n;
                    n4 = composer.changedInstance((Object)function0) ? 2048 : 1024;
                }
                n = n5 | n4;
            }
            if ((n2 & 0x6000) == 0) {
                n |= composer.changedInstance((Object)function3) ? 16384 : 8192;
            }
            if (composer.shouldExecute((n & 0x2493) != 9362, n & 1)) {
                if ((n3 & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n3 & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-18035484, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.HomeSection (HomeSection.kt:38)");
                }
                AnimatedVisibilityKt.AnimatedVisibility((!((Collection)var1_1).isEmpty() ? 1 : 0) != 0, null, (EnterTransition)EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), null, (boolean)false, null, (int)14, null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)500, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null)), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-344674036, (boolean)true, (arg_0, arg_1, arg_2) -> HomeSectionKt.HomeSection$lambda$0(modifier, string2, function0, (List)var1_1, function3, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), (Composer)composer, (int)196992, (int)26);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block23;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeSectionKt.HomeSection$lambda$1(string2, (List)var1_1, modifier, function0, function3, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

