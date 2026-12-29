/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedContentScope
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.home.OverlayPhase;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nRefreshOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,154:1\n142#2:155\n142#2:187\n142#2:188\n142#2:189\n142#2:190\n70#3:156\n68#3,8:157\n77#3:194\n81#4,6:165\n88#4,6:180\n96#4:193\n402#5,9:171\n411#5:186\n412#5,2:191\n*S KotlinDebug\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$RefreshOverlayKt\n*L\n121#1:155\n124#1:187\n127#1:188\n129#1:189\n130#1:190\n121#1:156\n121#1:157,8\n121#1:194\n121#1:165,6\n121#1:180,6\n121#1:193\n121#1:171,9\n121#1:186\n121#1:191,2\n*E\n"})
public final class ComposableSingletons$RefreshOverlayKt {
    public static final ComposableSingletons$RefreshOverlayKt INSTANCE = new ComposableSingletons$RefreshOverlayKt();
    private static Function4<AnimatedContentScope, OverlayPhase, Composer, Integer, Unit> lambda$276133938 = (Function4)ComposableLambdaKt.composableLambdaInstance((int)276133938, (boolean)false, ComposableSingletons$RefreshOverlayKt::lambda_276133938$lambda$0);

    public static Function4<AnimatedContentScope, OverlayPhase, Composer, Integer, Unit> getLambda$276133938$KawaiiAnimesKMP_composeApp() {
        return lambda$276133938;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=276133938, startOffset=4800, endOffset=5560)
    private static final Unit lambda_276133938$lambda$0(AnimatedContentScope $this$AnimatedContent, OverlayPhase phase, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedContent, (String)"$this$AnimatedContent");
        Intrinsics.checkNotNullParameter((Object)((Object)phase), (String)"phase");
        int $dirty2 = $changed2;
        if (($changed2 & 0x30) == 0) {
            $dirty2 |= $composer.changed(((Enum)phase).ordinal()) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty2 & 0x91) != 144, $dirty2 & 1)) {
            ImageVector imageVector;
            Modifier modifier;
            void modifier$iv$iv;
            void $composer$iv;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)276133938, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$RefreshOverlayKt.lambda$276133938.<anonymous> (RefreshOverlay.kt:120)");
            }
            Modifier $dirty2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)44.0f));
            Alignment $changed2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[imageVector.ordinal()]) {
                case 1: {
                    void $composer2;
                    $composer2.startReplaceGroup(1195791502);
                    imageVector = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)40.0f));
                    long l = Color.Companion.getWhite-0d7_KjU();
                    long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.15f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    float f = Dp.constructor-impl((float)3.0f);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)imageVector, (long)l, (float)f, (long)l2, (int)0, (float)0.0f, (Composer)$composer2, (int)3510, (int)48);
                    $composer2.endReplaceGroup();
                    break;
                }
                case 2: {
                    void $composer2;
                    $composer2.startReplaceGroup(1196115824);
                    imageVector = CheckKt.getCheck((Icons.Rounded)Icons.Rounded.INSTANCE);
                    long l = ColorKt.Color((long)4283215696L);
                    modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)40.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)3504, (int)0);
                    $composer2.endReplaceGroup();
                    break;
                }
                case 3: {
                    void $composer2;
                    $composer2.startReplaceGroup(731325448);
                    StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)44.0f), (Composer)$composer2, 390, 2);
                    $composer2.endReplaceGroup();
                    break;
                }
                default: {
                    void var0_2;
                    void $composer2;
                    $composer2.startReplaceGroup(731308885);
                    var0_2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
            var2_4.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[OverlayPhase.values().length];
            try {
                nArray[OverlayPhase.Running.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[OverlayPhase.Success.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[OverlayPhase.Failure.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

