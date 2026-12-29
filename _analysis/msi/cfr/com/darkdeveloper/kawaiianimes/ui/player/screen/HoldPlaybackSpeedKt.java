/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.gestures.PressGestureScope
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekFeedbackKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001al\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nH\u0000\u001a)\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0001H\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0014\u00b2\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002\u00b2\u0006\u0018\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nX\u008a\u0084\u0002"}, d2={"playerTapAndHold", "Landroidx/compose/ui/Modifier;", "enabled", "", "onTap", "Lkotlin/Function0;", "", "onHold", "onRelease", "onSideSeek", "Lkotlin/Function1;", "", "canChainSideSeek", "PlaybackSpeedBoostIndicator", "modifier", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "tap", "hold", "release", "sideSeek", "canChain"})
@SourceDebugExtension(value={"SMAP\nHoldPlaybackSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoldPlaybackSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n142#2:65\n99#3:66\n97#3,8:67\n106#3:100\n81#4,6:75\n88#4,6:90\n96#4:99\n402#5,9:81\n411#5,3:96\n85#6:101\n85#6:102\n85#6:103\n85#6:104\n85#6:105\n237#7,5:106\n1047#8,6:111\n1047#8,6:117\n*S KotlinDebug\n*F\n+ 1 HoldPlaybackSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt\n*L\n59#1:65\n58#1:66\n58#1:67,8\n58#1:100\n58#1:75,6\n58#1:90,6\n58#1:99\n58#1:81,9\n58#1:96,3\n29#1:101\n30#1:102\n31#1:103\n32#1:104\n33#1:105\n35#1:106,5\n35#1:111,6\n36#1:117,6\n*E\n"})
public final class HoldPlaybackSpeedKt {
    /*
     * WARNING - void declaration
     */
    public static final Modifier playerTapAndHold(Modifier $this$playerTapAndHold, boolean enabled, Function0<Unit> onTap, Function0<Unit> onHold, Function0<Unit> onRelease, Function1<? super Long, Unit> onSideSeek, Function1<? super Long, Boolean> canChainSideSeek) {
        void var1_1;
        void var3_3;
        void var2_2;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$playerTapAndHold, (String)"<this>");
        Intrinsics.checkNotNullParameter(onTap, (String)"onTap");
        Intrinsics.checkNotNullParameter(onHold, (String)"onHold");
        Intrinsics.checkNotNullParameter(onRelease, (String)"onRelease");
        Intrinsics.checkNotNullParameter(canChainSideSeek, (String)"canChainSideSeek");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> HoldPlaybackSpeedKt.playerTapAndHold$lambda$1((Function0)var2_2, (Function0)var3_3, onRelease, onSideSeek, canChainSideSeek, (boolean)var1_1, arg_0, arg_1, arg_2), (int)1, null);
    }

    private static /* synthetic */ Modifier playerTapAndHold$default$44163f69(Modifier modifier, boolean bl, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function1 function12, int n) {
        if ((n & 0x10) != 0) {
            function1 = null;
        }
        if ((n & 0x20) != 0) {
            function12 = HoldPlaybackSpeedKt::playerTapAndHold$lambda$0;
        }
        return HoldPlaybackSpeedKt.playerTapAndHold(modifier, bl, (Function0<Unit>)function0, (Function0<Unit>)function02, (Function0<Unit>)function03, (Function1<? super Long, Unit>)function1, (Function1<? super Long, Boolean>)function12);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1084434395, startOffset=2342, endOffset=2722)
    private static void PlaybackSpeedBoostIndicator(Modifier modifier, Composer $composer, int $changed, int n) {
        void var1_1;
        int $dirty2;
        block15: {
            int n2;
            int n3;
            block14: {
                block13: {
                    $composer = $composer.startRestartGroup(1084434395);
                    $dirty2 = $changed;
                    if ((n & 1) == 0) break block13;
                    n3 = $dirty2;
                    n2 = 6;
                    break block14;
                }
                if (($changed & 6) != 0) break block15;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 4 : 2;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1084434395, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
            }
            Modifier $dirty2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)modifier, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)9.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Composer $composer$iv = $composer;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"2\u00d7", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1573254, (int)0, (int)262074);
            TextKt.Text-Nvy7gAk((String)"Suelta para volver", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)390, (int)0, (int)262138);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Modifier modifier2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HoldPlaybackSpeedKt.PlaybackSpeedBoostIndicator$lambda$1(modifier2, (int)var2_2, n, arg_0, arg_1));
            return;
        }
    }

    private static final Function0<Unit> playerTapAndHold$lambda$1$0(State<? extends Function0<Unit>> $tap$delegate) {
        State<? extends Function0<Unit>> state2 = $tap$delegate;
        return (Function0)state2.getValue();
    }

    private static final Function0<Unit> playerTapAndHold$lambda$1$1(State<? extends Function0<Unit>> $hold$delegate) {
        State<? extends Function0<Unit>> state2 = $hold$delegate;
        return (Function0)state2.getValue();
    }

    private static final Function0<Unit> playerTapAndHold$lambda$1$2(State<? extends Function0<Unit>> $release$delegate) {
        State<? extends Function0<Unit>> state2 = $release$delegate;
        return (Function0)state2.getValue();
    }

    private static final Function1<Long, Unit> playerTapAndHold$lambda$1$3(State<? extends Function1<? super Long, Unit>> $sideSeek$delegate) {
        State<? extends Function1<? super Long, Unit>> state2 = $sideSeek$delegate;
        return (Function1)state2.getValue();
    }

    private static final Function1<Long, Boolean> playerTapAndHold$lambda$1$4(State<? extends Function1<? super Long, Boolean>> $canChain$delegate) {
        State<? extends Function1<? super Long, Boolean>> state2 = $canChain$delegate;
        return (Function1)state2.getValue();
    }

    private static final DisposableEffectResult playerTapAndHold$lambda$1$5$0(State $release$delegate, DisposableEffectScope $this$DisposableEffect) {
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(state2){
            private /* synthetic */ State $release$delegate$inlined;
            {
                this.$release$delegate$inlined = state2;
            }

            public final void dispose() {
                HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$2(this.$release$delegate$inlined).invoke();
            }
        };
    }

    private static final boolean playerTapAndHold$lambda$1$6$0$0(State $tap$delegate) {
        HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$0((State<? extends Function0<Unit>>)$tap$delegate).invoke();
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit playerTapAndHold$lambda$1$6$0(State $tap$delegate, SemanticsPropertyReceiver $this$semantics) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.onClick$default((SemanticsPropertyReceiver)var1_1, null, () -> HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$6$0$0(state2), (int)1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-151170608, startOffset=1135, endOffset=2328)
    private static final Modifier playerTapAndHold$lambda$1(Function0 $onTap, Function0 $onHold, Function0 $onRelease, Function1 $onSideSeek, Function1 $canChainSideSeek, boolean $enabled, Modifier $this$composed, Composer $composer, int $changed) {
        Object object;
        Object object2;
        Modifier modifier;
        Composer $this$cache$iv;
        Object object3;
        Function1 $this$cache$iv2;
        Intrinsics.checkNotNullParameter((Object)$this$composed, (String)"$this$composed");
        $composer.startReplaceGroup(-151170608);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-151170608, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.playerTapAndHold.<anonymous> (HoldPlaybackSpeed.kt:28)");
        }
        Function0 tap$delegate = SnapshotStateKt.rememberUpdatedState((Object)$onTap, (Composer)$composer, (int)0);
        State hold$delegate = SnapshotStateKt.rememberUpdatedState((Object)$onHold, (Composer)$composer, (int)0);
        State release$delegate = SnapshotStateKt.rememberUpdatedState((Object)$onRelease, (Composer)$composer, (int)0);
        State sideSeek$delegate = SnapshotStateKt.rememberUpdatedState((Object)$onSideSeek, (Composer)$composer, (int)0);
        State canChain$delegate = SnapshotStateKt.rememberUpdatedState((Object)$canChainSideSeek, (Composer)$composer, (int)0);
        boolean doubleTapEnabled = $onSideSeek != null;
        Object object4 = Unit.INSTANCE;
        Composer composer = $composer;
        boolean invalid$iv = $composer.changed((Object)release$delegate);
        Object it$iv = $this$cache$iv2.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            it$iv = object4;
            object4 = it$iv;
            Function1 value$iv = arg_0 -> HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$5$0(release$delegate, arg_0);
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            object3 = value$iv;
        } else {
            object3 = it$iv;
        }
        $this$cache$iv2 = (Function1)object3;
        EffectsKt.DisposableEffect((Object)object4, (Function1)$this$cache$iv2, (Composer)$composer, (int)6);
        Modifier modifier2 = $this$composed;
        boolean bl = false;
        Composer value$iv = $composer;
        boolean invalid$iv2 = $composer.changed((Object)tap$delegate);
        Object it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            modifier = modifier2;
            it$iv2 = arg_0 -> HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$6$0((State)tap$delegate, arg_0);
            modifier2 = modifier;
            bl = false;
            Object value$iv2 = it$iv2;
            $this$cache$iv.updateRememberedValue(value$iv2);
            object2 = value$iv2;
        } else {
            object2 = it$iv2;
        }
        it$iv2 = (Function1)object2;
        Modifier modifier3 = SemanticsModifierKt.semantics$default((Modifier)modifier2, (boolean)bl, (Function1)it$iv2, (int)1, null);
        Boolean bl2 = $enabled;
        Object object5 = doubleTapEnabled;
        $this$cache$iv = $composer;
        invalid$iv3 = $composer.changed(doubleTapEnabled) | $composer.changed((Object)sideSeek$delegate) | $composer.changed((Object)tap$delegate) | $composer.changed($enabled) | $composer.changed((Object)hold$delegate) | $composer.changed((Object)release$delegate) | $composer.changed((Object)canChain$delegate);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
            void var2_2;
            void var1_1;
            Function0 function0;
            void var3_4;
            it$iv2 = object5;
            Boolean invalid$iv3 = bl2;
            modifier = modifier3;
            function0 = new PointerInputEventHandler((boolean)var3_4, $enabled, (State<? extends Function1<? super Long, Unit>>)sideSeek$delegate, (State<? extends Function0<Unit>>)function0, (State<? extends Function0<Unit>>)var1_1, (State<? extends Function0<Unit>>)var2_2, (State<? extends Function1<? super Long, Boolean>>)canChain$delegate){
                private /* synthetic */ boolean $doubleTapEnabled;
                private /* synthetic */ boolean $enabled;
                private /* synthetic */ State<Function1<Long, Unit>> $sideSeek$delegate;
                private /* synthetic */ State<Function0<Unit>> $tap$delegate;
                private /* synthetic */ State<Function0<Unit>> $hold$delegate;
                private /* synthetic */ State<Function0<Unit>> $release$delegate;
                private /* synthetic */ State<Function1<Long, Boolean>> $canChain$delegate;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$doubleTapEnabled = var1_1;
                    this.$enabled = var2_2;
                    this.$sideSeek$delegate = var3_3;
                    this.$tap$delegate = $tap$delegate;
                    this.$hold$delegate = $hold$delegate;
                    this.$release$delegate = $release$delegate;
                    this.$canChain$delegate = $canChain$delegate;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                    void var2_2;
                    void var1_1;
                    Function1 function1 = this.$doubleTapEnabled ? arg_0 -> playerTapAndHold.2.3.1.invoke$lambda$0($this$invoke, this.$sideSeek$delegate, this.$tap$delegate, arg_0) : null;
                    Function1 function12 = this.$enabled ? arg_0 -> playerTapAndHold.2.3.1.invoke$lambda$1(this.$hold$delegate, arg_0) : null;
                    Object object = TapGestureDetectorKt.detectTapGestures((PointerInputScope)$this$invoke, (Function1)function1, (Function1)function12, (Function3)((Function3)new Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object>(this.$release$delegate, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ State<Function0<Unit>> $release$delegate;
                        {
                            void var2_2;
                            void var1_1;
                            this.$release$delegate = var1_1;
                            super(3, (Continuation)var2_2);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_3 = (PressGestureScope)this.L$0;
                            var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                                    this.label = 1;
                                    v0 = $this$detectTapGestures.tryAwaitRelease((Continuation)this);
                                    ** if (v0 != var3_4) goto lbl12
lbl11:
                                    // 1 sources

                                    return var3_4;
lbl12:
                                    // 1 sources

                                    ** GOTO lbl17
                                }
                                case 1: {
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = var1_1;
lbl17:
                                        // 2 sources

                                        ((Boolean)v0).booleanValue();
                                    }
                                    catch (Throwable var1_2) {
                                        throw var1_2;
                                    }
                                    finally {
                                        HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$2(this.$release$delegate).invoke();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke-d-4ec7I$41215bfe(PressGestureScope p1, Continuation<? super Unit> p3) {
                            void var1_1;
                            var var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return var2_2.invokeSuspend(Unit.INSTANCE);
                        }
                    }), arg_0 -> playerTapAndHold.2.3.1.invoke$lambda$2((PointerInputScope)var1_1, this.$sideSeek$delegate, this.$canChain$delegate, this.$tap$delegate, arg_0), (Continuation)var2_2);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Unit.INSTANCE;
                }

                /*
                 * WARNING - void declaration
                 */
                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, State $sideSeek$delegate, State $tap$delegate, Offset position) {
                    void var1_1;
                    long l;
                    long l2 = l = position.unbox-impl();
                    int n = (int)(l >> 32);
                    l2 = l = $this_pointerInput.getSize-YbymL2g();
                    Object delta = TouchSeekFeedbackKt.lateralTouchSeekDelta(Float.intBitsToFloat(n), (int)(l >> 32));
                    Function1 seek = HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$3((State)var1_1);
                    if (seek != null && delta != null) {
                        Object object;
                        seek.invoke(object);
                    } else {
                        void var2_2;
                        HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$0((State)var2_2).invoke();
                    }
                    return Unit.INSTANCE;
                }

                private static final Unit invoke$lambda$1(State $hold$delegate, Offset it) {
                    HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$1($hold$delegate).invoke();
                    return Unit.INSTANCE;
                }

                /*
                 * WARNING - void declaration
                 */
                private static final Unit invoke$lambda$2(PointerInputScope $this_pointerInput, State $sideSeek$delegate, State $canChain$delegate, State $tap$delegate, Offset position) {
                    void var2_2;
                    void var1_1;
                    long l;
                    long l2 = l = position.unbox-impl();
                    int n = (int)(l >> 32);
                    l2 = l = $this_pointerInput.getSize-YbymL2g();
                    Object delta = TouchSeekFeedbackKt.lateralTouchSeekDelta(Float.intBitsToFloat(n), (int)(l >> 32));
                    Function1 seek = HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$3((State)var1_1);
                    if (seek != null && delta != null && ((Boolean)HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$4((State)var2_2).invoke(delta)).booleanValue()) {
                        Object object;
                        seek.invoke(object);
                    } else {
                        void var3_3;
                        HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$0((State)var3_3).invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            modifier3 = modifier;
            bl2 = invalid$iv3;
            object5 = it$iv2;
            Function0 value$iv3 = function0;
            $this$cache$iv.updateRememberedValue((Object)value$iv3);
            object = value$iv3;
        } else {
            object = it$iv2;
        }
        composer = (PointerInputEventHandler)object;
        composer = SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier3, (Object)bl2, (Object)object5, (PointerInputEventHandler)composer);
        $composer.endReplaceGroup();
        return composer;
    }

    private static final boolean playerTapAndHold$lambda$0(long it) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlaybackSpeedBoostIndicator$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block15: {
            int n;
            Modifier modifier;
            Composer composer;
            void var3_5;
            int n2;
            block14: {
                int n3;
                int n4;
                block13: {
                    block12: {
                        void var3_4;
                        void var1_1;
                        var3_5 = n2;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1));
                        composer = var3_4;
                        modifier = $modifier;
                        composer = composer.startRestartGroup(1084434395);
                        n = n2;
                        if ((var3_5 & 1) == 0) break block12;
                        n4 = n;
                        n3 = 6;
                        break block13;
                    }
                    if ((n2 & 6) != 0) break block14;
                    n4 = n;
                    n3 = composer.changed((Object)modifier) ? 4 : 2;
                }
                n = n4 | n3;
            }
            if (composer.shouldExecute((n & 3) != 2, n & 1)) {
                if ((var3_5 & 1) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1084434395, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
                }
                Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)modifier, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)9.0f));
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                Composer composer2 = composer;
                Alignment.Vertical vertical = Alignment.Companion.getTop();
                horizontal = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)vertical, (Composer)composer2, (int)6);
                vertical = composer2;
                int n5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)vertical, (int)0));
                CompositionLocalMap compositionLocalMap = vertical.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)vertical, (Modifier)modifier2);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(vertical.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                vertical.startReusableNode();
                if (vertical.getInserting()) {
                    vertical.createNode(function0);
                } else {
                    vertical.useNode();
                }
                function0 = Updater.constructor-impl((Composer)vertical);
                Updater.set-impl((Composer)function0, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = vertical;
                RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)"2\u00d7", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier2, (int)1573254, (int)0, (int)262074);
                TextKt.Text-Nvy7gAk((String)"Suelta para volver", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier2, (int)390, (int)0, (int)262138);
                vertical.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block15;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HoldPlaybackSpeedKt.PlaybackSpeedBoostIndicator$lambda$1(modifier, n2, (int)var3_5, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function0 access$playerTapAndHold$lambda$1$2(State $release$delegate) {
        State state2 = $release$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function0)state2.getValue();
    }

    public static final /* synthetic */ Function1 access$playerTapAndHold$lambda$1$3(State $sideSeek$delegate) {
        State state2 = $sideSeek$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function1)state2.getValue();
    }

    public static final /* synthetic */ Function0 access$playerTapAndHold$lambda$1$0(State $tap$delegate) {
        return HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$0((State<? extends Function0<Unit>>)$tap$delegate);
    }

    public static final /* synthetic */ Function0 access$playerTapAndHold$lambda$1$1(State $hold$delegate) {
        State state2 = $hold$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function0)state2.getValue();
    }

    public static final /* synthetic */ Function1 access$playerTapAndHold$lambda$1$4(State $canChain$delegate) {
        State state2 = $canChain$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function1)state2.getValue();
    }
}

