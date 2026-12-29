/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\u001ay\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00012&\b\u0002\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001j\u0004\u0018\u0001`\u000f\u00a2\u0006\u0002\b\u0004\u00a2\u0006\u0002\b\u0005H\u0001b\u0002\b\u0004b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u0010\"\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T\u00a2\u0006\u0002\n\u0000*8\b\u0000\u0010\u0000\"\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a2\u0006\u0002\b\u0004\u00a2\u0006\u0002\b\u00052\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a2\u0006\u0002\b\u0004\u00a2\u0006\u0002\b\u0005\u00a8\u0006\u0016\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2={"CardBadge", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ResultCard", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "focused", "", "onFocus", "Lkotlin/Function0;", "onClick", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "FOCUS_SCALE", "", "KawaiiAnimesKMP:composeApp", "scale"})
@SourceDebugExtension(value={"SMAP\nResultCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultCard.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultCardKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,53:1\n85#2:54\n1047#3,6:55\n1047#3,6:93\n70#4:61\n67#4,9:62\n77#4:102\n81#5,6:71\n88#5,6:86\n96#5:101\n402#6,9:77\n411#6:92\n412#6,2:99\n*S KotlinDebug\n*F\n+ 1 ResultCard.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultCardKt\n*L\n28#1:54\n35#1:55,6\n43#1:93,6\n34#1:61\n34#1:62,9\n34#1:102\n34#1:71,6\n34#1:86,6\n34#1:101\n34#1:77,9\n34#1:92\n34#1:99,2\n*E\n"})
public final class ResultCardKt {
    private static final float FOCUS_SCALE = 1.04f;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=-195501011, startOffset=877, endOffset=1686)
    public static final void ResultCard(Anime anime, boolean focused, Function0<Unit> onFocus, Function1<? super Anime, Unit> onClick, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> badge, Composer $composer, int $changed, int n) {
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                    Intrinsics.checkNotNullParameter(onFocus, (String)"onFocus");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(-195501011);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focused) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onFocus) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block14;
                    n3 = $dirty;
                    n2 = 24576;
                    break block15;
                }
                if (($changed & 0x6000) != 0) break block16;
                n3 = $dirty;
                n2 = $composer.changedInstance(badge) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            if ((n & 0x10) != 0) {
                badge = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-195501011, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.ResultCard (ResultCard.kt:26)");
            }
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.04f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"resultScale", null, (Composer)$composer, (int)3072, (int)20);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue)CardFocusKt.getLocalCardFocused().provides((Object)focused), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)411588845, (boolean)true, (arg_0, arg_1) -> ResultCardKt.ResultCard$lambda$1(scale$delegate, anime, onFocus, onClick, badge, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30 | ProvidedValue.$stable));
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
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ResultCardKt.ResultCard$lambda$2(anime2, (boolean)var1_1, (Function0)var2_2, (Function1)var3_3, badge, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final float ResultCard$lambda$0(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResultCard$lambda$1$0$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ResultCardKt.ResultCard$lambda$0((State<Float>)$scale$delegate));
        var1_1.setScaleY(ResultCardKt.ResultCard$lambda$0((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResultCard$lambda$1$1$0$0(Function0 $onFocus, Function1 $onClick, Anime it) {
        void var2_2;
        void var1_1;
        Function0 function0;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function0.invoke();
        var1_1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=411588845, startOffset=1302, endOffset=1684)
    private static final Unit ResultCard$lambda$1(State $scale$delegate, Anime $anime, Function0 $onFocus, Function1 $onClick, Function3 $badge, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            State state2;
            Object object;
            Function1 function1;
            void $this$cache$iv;
            State $composer2;
            void measurePolicy$iv$iv;
            State modifier$iv$iv;
            Object object2;
            State value$iv;
            Alignment $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)411588845, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.ResultCard.<anonymous> (ResultCard.kt:33)");
            }
            Modifier modifier = (Modifier)Modifier.Companion;
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$scale$delegate);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                value$iv = arg_0 -> ResultCardKt.ResultCard$lambda$1$0$0($scale$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function1)object2;
            value$iv = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv);
            Composer $composer$iv = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            State materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            State $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Anime anime = $anime;
            $anime = $composer2;
            boolean invalid$iv2 = $composer2.changed((Object)$onFocus) | $composer2.changed((Object)$onClick);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                void var2_2;
                void var3_3;
                Anime anime2;
                anime = anime2 = anime;
                Function1 value$iv2 = arg_0 -> ResultCardKt.ResultCard$lambda$1$1$0$0($onFocus, (Function1)var3_3, arg_0);
                function1.updateRememberedValue((Object)value$iv2);
                object = var2_2;
            } else {
                object = it$iv2;
            }
            function1 = (Function1)object;
            AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)function1, null, 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)$badge, (Composer)state2, Anime.$stable, 12);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var5_5;
            var5_5.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResultCard$lambda$2(Anime $anime, boolean $focused, Function0 $onFocus, Function1 $onClick, Function3 $badge, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ResultCardKt.ResultCard($anime, (boolean)var1_1, (Function0<Unit>)var2_2, (Function1<? super Anime, Unit>)var3_3, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)$badge, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

