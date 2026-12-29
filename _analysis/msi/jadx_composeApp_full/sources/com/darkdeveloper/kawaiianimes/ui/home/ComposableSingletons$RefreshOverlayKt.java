package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RefreshOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nRefreshOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,154:1\n142#2:155\n142#2:187\n142#2:188\n142#2:189\n142#2:190\n70#3:156\n68#3,8:157\n77#3:194\n81#4,6:165\n88#4,6:180\n96#4:193\n402#5,9:171\n411#5:186\n412#5,2:191\n*S KotlinDebug\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt\n*L\n121#1:155\n124#1:187\n127#1:188\n129#1:189\n130#1:190\n121#1:156\n121#1:157,8\n121#1:194\n121#1:165,6\n121#1:180,6\n121#1:193\n121#1:171,9\n121#1:186\n121#1:191,2\n*E\n"})
public final class ComposableSingletons$RefreshOverlayKt {
    public static final ComposableSingletons$RefreshOverlayKt INSTANCE = new ComposableSingletons$RefreshOverlayKt();
    private static Function4<AnimatedContentScope, OverlayPhase, Composer, Integer, Unit> lambda$276133938 = ComposableLambdaKt.composableLambdaInstance(276133938, false, (v0, v1, v2, v3) -> {
        return lambda_276133938$lambda$0(v0, v1, v2, v3);
    });

    /* JADX INFO: compiled from: RefreshOverlay.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverlayPhase.values().length];
            try {
                iArr[OverlayPhase.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlayPhase.Success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OverlayPhase.Failure.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 276133938, startOffset = 4800, endOffset = 5560)
    @Composable
    private static final Unit lambda_276133938$lambda$0(AnimatedContentScope $this$AnimatedContent, OverlayPhase phase, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(phase, "phase");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(phase.ordinal()) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(276133938, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$RefreshOverlayKt.lambda$276133938.<anonymous> (RefreshOverlay.kt:120)");
            }
            Modifier modifier$iv = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44.0f));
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
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case 1:
                    $composer.startReplaceGroup(1195791502);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(3.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0, 0.0f, $composer, 3510, 48);
                    $composer.endReplaceGroup();
                    break;
                case 2:
                    $composer.startReplaceGroup(1196115824);
                    IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), ColorKt.Color(4283215696L), $composer, 3504, 0);
                    $composer.endReplaceGroup();
                    break;
                case 3:
                    $composer.startReplaceGroup(731325448);
                    StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl(44.0f), $composer, 390, 2);
                    $composer.endReplaceGroup();
                    break;
                default:
                    $composer.startReplaceGroup(731308885);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
