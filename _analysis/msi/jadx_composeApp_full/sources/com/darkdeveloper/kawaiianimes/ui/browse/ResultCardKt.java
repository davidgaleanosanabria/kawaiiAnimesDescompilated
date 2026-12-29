package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ResultCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/ResultCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\u001ay\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00012&\b\u0002\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001j\u0004\u0018\u0001`\u000f¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u0005H\u0001b\u0002\b\u0004b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000*8\b\u0000\u0010\u0000\"\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u00052\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u0005¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"CardBadge", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ResultCard", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "focused", "", "onFocus", "Lkotlin/Function0;", "onClick", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "FOCUS_SCALE", "", "KawaiiAnimesKMP:composeApp", "scale"})
@SourceDebugExtension({"SMAP\nResultCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultCard.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultCardKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,53:1\n85#2:54\n1047#3,6:55\n1047#3,6:93\n70#4:61\n67#4,9:62\n77#4:102\n81#5,6:71\n88#5,6:86\n96#5:101\n402#6,9:77\n411#6:92\n412#6,2:99\n*S KotlinDebug\n*F\n+ 1 ResultCard.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultCardKt\n*L\n28#1:54\n35#1:55,6\n43#1:93,6\n34#1:61\n34#1:62,9\n34#1:102\n34#1:71,6\n34#1:86,6\n34#1:101\n34#1:77,9\n34#1:92\n34#1:99,2\n*E\n"})
public final class ResultCardKt {
    private static final float FOCUS_SCALE = 1.04f;

    private static final Unit ResultCard$lambda$2(Anime $anime, boolean $focused, Function0 $onFocus, Function1 $onClick, Function3 $badge, int $$changed, int $$default, Composer $composer, int $force) {
        ResultCard($anime, $focused, $onFocus, $onClick, $badge, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0181  */
    /* JADX WARN: Code duplicated, block: B:65:0x0193  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9 A[RETURN] */
    @FunctionKeyMeta(key = -195501011, startOffset = 877, endOffset = 1686)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void ResultCard(Anime anime, boolean focused, Function0<Unit> function0, Function1<? super Anime, Unit> function1, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Intrinsics.checkNotNullParameter(function0, "onFocus");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-195501011);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function3) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    function3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-195501011, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.ResultCard (ResultCard.kt:26)");
                }
                if (focused) {
                    f = FOCUS_SCALE;
                } else {
                    f = 1.0f;
                }
                State scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resultScale", (Function1) null, $composer2, 3072, 20);
                Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                CompositionLocalKt.CompositionLocalProvider(CardFocusKt.getLocalCardFocused().provides(Boolean.valueOf(focused)), ComposableLambdaKt.rememberComposableLambda(411588845, true, (v5, v6) -> {
                    return ResultCard$lambda$1(r3, r4, r5, r6, r7, v5, v6);
                }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return ResultCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                function3 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-195501011, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.browse.ResultCard (ResultCard.kt:26)");
            }
            if (focused) {
                f = FOCUS_SCALE;
            } else {
                f = 1.0f;
            }
            State scale$delegate2 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resultScale", (Function1) null, $composer2, 3072, 20);
            Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function6 = function3;
            CompositionLocalKt.CompositionLocalProvider(CardFocusKt.getLocalCardFocused().provides(Boolean.valueOf(focused)), ComposableLambdaKt.rememberComposableLambda(411588845, true, (v5, v6) -> {
                return ResultCard$lambda$1(r3, r4, r5, r6, r7, v5, v6);
            }, $composer2, 54), $composer2, 48 | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function7 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return ResultCard$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final float ResultCard$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 411588845, startOffset = 1302, endOffset = 1684)
    @Composable
    private static final Unit ResultCard$lambda$1(State $scale$delegate, Anime $anime, Function0 $onFocus, Function1 $onClick, Function3 $badge, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(411588845, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.browse.ResultCard.<anonymous> (ResultCard.kt:33)");
            }
            Modifier modifier = Modifier.Companion;
            boolean invalid$iv = $composer.changed($scale$delegate);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return ResultCard$lambda$1$0$0(r0, v1);
                };
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            Anime anime = $anime;
            boolean invalid$iv2 = $composer.changed($onFocus) | $composer.changed($onClick);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return ResultCard$lambda$1$1$0$0(r0, r1, v2);
                };
                anime = anime;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            AnimeCardKt.AnimeCard(anime, (Function1) obj2, null, 0.0f, $badge, $composer, Anime.$stable, 12);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ResultCard$lambda$1$0$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ResultCard$lambda$0($scale$delegate));
        $this$graphicsLayer.setScaleY(ResultCard$lambda$0($scale$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit ResultCard$lambda$1$1$0$0(Function0 $onFocus, Function1 $onClick, Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onFocus.invoke();
        $onClick.invoke(it);
        return Unit.INSTANCE;
    }
}
