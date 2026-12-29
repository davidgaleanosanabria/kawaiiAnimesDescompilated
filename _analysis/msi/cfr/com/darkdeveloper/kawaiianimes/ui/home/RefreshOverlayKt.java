/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedContentKt
 *  androidx.compose.animation.AnimatedContentTransitionScope
 *  androidx.compose.animation.ContentTransform
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$RefreshOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.home.OverlayPhase;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlayKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000R\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000b\u00a2\u0006\u0002\u0010\n\u001a1\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u000bb\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018\u00b2\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u0015X\u008a\u008e\u0002"}, d2={"SUCCESS_VISIBLE_MS", "", "FAILURE_VISIBLE_MS", "RUNNING_TIMEOUT_MS", "BLUR_DP", "", "rememberRefreshBlur", "Landroidx/compose/ui/unit/Dp;", "bus", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/runtime/Composer;I)F", "Landroidx/compose/runtime/Composable;", "RefreshOverlay", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "failureText", "", "outcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "KawaiiAnimesKMP:composeApp", "refreshing", "", "manual", "radius", "alpha", "shown", "Lcom/darkdeveloper/kawaiianimes/ui/home/OverlayPhase;", "detail"})
@SourceDebugExtension(value={"SMAP\nRefreshOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,154:1\n154#2:155\n142#2:256\n1047#3,6:156\n1047#3,6:162\n1047#3,6:168\n1047#3,6:174\n1047#3,6:180\n1047#3,6:250\n70#4:186\n68#4,8:187\n77#4:264\n81#5,6:195\n88#5,6:210\n81#5,6:228\n88#5,6:243\n96#5:259\n96#5:263\n402#6,9:201\n411#6:216\n402#6,9:234\n411#6:249\n412#6,2:257\n412#6,2:261\n87#7:217\n83#7,10:218\n94#7:260\n85#8:265\n85#8:266\n85#8:267\n85#8:268\n85#8:269\n85#8:270\n85#8:271\n85#8:272\n85#8:273\n117#8,2:274\n85#8:276\n117#8,2:277\n*S KotlinDebug\n*F\n+ 1 RefreshOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt\n*L\n60#1:155\n134#1:256\n75#1:156,6\n76#1:162,6\n89#1:168,6\n110#1:174,6\n112#1:180,6\n118#1:250,6\n107#1:186\n107#1:187,8\n107#1:264\n107#1:195,6\n107#1:210,6\n115#1:228,6\n115#1:243,6\n115#1:259\n107#1:263\n107#1:201,9\n107#1:216\n115#1:234,9\n115#1:249\n115#1:257,2\n107#1:261,2\n115#1:217\n115#1:218,10\n115#1:260\n52#1:265\n53#1:266\n54#1:267\n55#1:268\n65#1:269\n66#1:270\n67#1:271\n70#1:272\n75#1:273\n75#1:274,2\n76#1:276\n76#1:277,2\n*E\n"})
public final class RefreshOverlayKt {
    private static final long SUCCESS_VISIBLE_MS = 900L;
    private static final long FAILURE_VISIBLE_MS = 2200L;
    private static final long RUNNING_TIMEOUT_MS = 5000L;
    private static final float BLUR_DP = 14.0f;

    /*
     * Unable to fully structure code
     */
    @Composable
    @FunctionKeyMeta(key=264967567, startOffset=2129, endOffset=2619)
    public static final float rememberRefreshBlur(HomeRefreshBus bus, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)bus, (String)"bus");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)264967567, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.rememberRefreshBlur (RefreshOverlay.kt:50)");
        }
        refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), null, null, null, (Composer)$composer, (int)0, (int)7);
        manual$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getManual(), null, null, null, (Composer)$composer, (int)0, (int)7);
        outcome$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getOutcome(), null, null, null, (Composer)$composer, (int)0, (int)7);
        var3_5 = var3_5;
        var3_5 = var3_5;
        if (!((Boolean)v0.getValue()).booleanValue()) ** GOTO lbl-1000
        v1 = var2_4;
        var3_5 = v1;
        var3_5 = v1;
        if (((Boolean)v1.getValue()).booleanValue()) ** GOTO lbl-1000
        v2 = var0;
        var3_5 = v2;
        var3_5 = v2;
        if ((RefreshOutcome)v2.getValue() != null) lbl-1000:
        // 2 sources

        {
            v3 = 14.0f;
        } else lbl-1000:
        // 2 sources

        {
            v3 = 0.0f;
        }
        var3_5 = var0 = AnimateAsStateKt.animateFloatAsState((float)v3, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)260, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"refreshBlur", null, (Composer)var1_2, (int)3072, (int)20);
        var3_5 = var0;
        var0_1 = ((Number)var0.getValue()).floatValue();
        var0_1 = Dp.constructor-impl((float)(var0_1 + 0.0f));
        return var0_1;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1541916462, startOffset=2633, endOffset=6017)
    public static final void RefreshOverlay(HomeRefreshBus bus, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty2;
        block44: {
            int n2;
            int n3;
            block43: {
                block42: {
                    Intrinsics.checkNotNullParameter((Object)bus, (String)"bus");
                    $composer = $composer.startRestartGroup(-1541916462);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)bus) : $composer.changedInstance((Object)bus)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block42;
                    n3 = $dirty2;
                    n2 = 48;
                    break block43;
                }
                if (($changed & 0x30) != 0) break block44;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            Function1 function1;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Function0 modifier$iv;
            Function0 contentAlignment$iv;
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            MutableState value$iv;
            MutableState mutableState;
            Object object6;
            State state2;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1541916462, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlay (RefreshOverlay.kt:63)");
            }
            State refreshing$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.isRefreshing(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State manual$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getManual(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Object outcome$delegate = FlowExtKt.collectAsStateWithLifecycle(bus.getOutcome(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State state3 = state2 = manual$delegate;
            boolean visible2 = (Boolean)state2.getValue() != false && (RefreshOverlayKt.RefreshOverlay$lambda$0((State<Boolean>)refreshing$delegate) || RefreshOverlayKt.RefreshOverlay$lambda$2((State<RefreshOutcome>)outcome$delegate) != null);
            State alpha$delegate = AnimateAsStateKt.animateFloatAsState((float)(visible2 ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)240, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"refreshOverlay", null, (Composer)$composer, (int)3072, (int)20);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)((Object)OverlayPhase.Running), null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv;
            }
            MutableState shown$delegate = mutableState = (MutableState)object6;
            Object $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv2;
            }
            it$iv2 = (MutableState)object5;
            MutableState detail$delegate = it$iv2;
            if (visible2) {
                OverlayPhase overlayPhase;
                RefreshOutcome current = RefreshOverlayKt.RefreshOverlay$lambda$2((State<RefreshOutcome>)outcome$delegate);
                if (RefreshOverlayKt.RefreshOverlay$lambda$0((State<Boolean>)refreshing$delegate)) {
                    overlayPhase = OverlayPhase.Running;
                } else {
                    RefreshOutcome refreshOutcome = current;
                    overlayPhase = (refreshOutcome != null ? refreshOutcome.getSuccess() : false) ? OverlayPhase.Success : (current != null ? OverlayPhase.Failure : RefreshOverlayKt.RefreshOverlay$lambda$5((MutableState<OverlayPhase>)shown$delegate));
                }
                it$iv = overlayPhase;
                $this$cache$iv2 = shown$delegate;
                refreshing$delegate = $this$cache$iv2;
                outcome$delegate = it$iv;
                refreshing$delegate.setValue(outcome$delegate);
                if (current != null && !current.getSuccess()) {
                    $this$cache$iv2 = current;
                    it$iv = !((RefreshOutcome)$this$cache$iv2).getCatalogOk() && !((RefreshOutcome)$this$cache$iv2).getAccountOk() ? "Sin conexi\u00f3n" : (!((RefreshOutcome)$this$cache$iv2).getCatalogOk() ? "Cat\u00e1logo sin actualizar" : "Cuenta sin sincronizar");
                    $this$cache$iv2 = detail$delegate;
                    refreshing$delegate = $this$cache$iv2;
                    outcome$delegate = it$iv;
                    refreshing$delegate.setValue(outcome$delegate);
                }
            }
            if (RefreshOverlayKt.RefreshOverlay$lambda$3((State<Float>)alpha$delegate) <= 0.01f && !visible2) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> RefreshOverlayKt.RefreshOverlay$lambda$10(bus, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Boolean bl = visible2;
            OverlayPhase overlayPhase = RefreshOverlayKt.RefreshOverlay$lambda$5((MutableState<OverlayPhase>)shown$delegate);
            $this$cache$iv2 = $composer;
            boolean invalid$iv2 = $composer.changed(visible2) | (($dirty2 & 0xE) == 4 || ($dirty2 & 8) != 0 && $composer.changedInstance((Object)bus));
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                outcome$delegate = overlayPhase;
                Boolean invalid$iv2 = bl;
                Function2 visible2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(visible2, bus, (MutableState<OverlayPhase>)shown$delegate, null){
                    private int label;
                    private /* synthetic */ boolean $visible;
                    private /* synthetic */ HomeRefreshBus $bus;
                    private /* synthetic */ MutableState<OverlayPhase> $shown$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$visible = var1_1;
                        this.$bus = var2_2;
                        this.$shown$delegate = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
                     * Unable to fully structure code
                     * Enabled aggressive block sorting
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!this.$visible) {
                                    return Unit.INSTANCE;
                                }
                                switch (RefreshOverlay.2.WhenMappings.$EnumSwitchMapping$0[RefreshOverlayKt.access$RefreshOverlay$lambda$5(this.$shown$delegate).ordinal()]) {
                                    case 1: {
                                        this.label = 1;
                                        if (DelayKt.delay((long)5000L, (Continuation)((Continuation)this)) == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl15
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
lbl15:
                                        // 2 sources

                                        this.$bus.hideOverlay();
                                        return Unit.INSTANCE;
                                    }
                                    case 2: {
                                        this.label = 2;
                                        if (DelayKt.delay((long)900L, (Continuation)((Continuation)this)) == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl24
                                    }
                                    case 2: {
                                        ResultKt.throwOnFailure((Object)$result);
lbl24:
                                        // 2 sources

                                        this.$bus.dismissOutcome();
                                        return Unit.INSTANCE;
                                    }
                                    case 3: {
                                        this.label = 3;
                                        if (DelayKt.delay((long)2200L, (Continuation)((Continuation)this)) == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl35
                                    }
                                    default: {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                            }
                            case 3: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl35:
                                // 2 sources

                                this.$bus.dismissOutcome();
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                bl = invalid$iv2;
                overlayPhase = outcome$delegate;
                Function2 value$iv3 = visible2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv2;
            }
            it$iv2 = (Function2)object4;
            EffectsKt.LaunchedEffect((Object)bl, (Object)((Object)overlayPhase), (Function2)it$iv2, (Composer)$composer, (int)0);
            Modifier modifier2 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            $this$cache$iv2 = $composer;
            boolean invalid$iv3 = $composer.changed((Object)alpha$delegate);
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv3 = modifier2;
                Function1 value$iv4 = arg_0 -> RefreshOverlayKt.RefreshOverlay$lambda$12$0(alpha$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv2;
            }
            it$iv2 = (Function1)object3;
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)it$iv2), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.42f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $this$cache$iv2 = $composer;
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Modifier value$iv4;
                modifier3 = value$iv4 = modifier3;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            it$iv2 = (MutableInteractionSource)object2;
            Object object7 = it$iv2;
            Object v15 = null;
            boolean bl2 = false;
            Object v17 = null;
            Object v18 = null;
            $this$cache$iv2 = $composer;
            invalid$iv4 = ($dirty2 & 0xE) == 4 || ($dirty2 & 8) != 0 && $composer.changedInstance((Object)bus);
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv4 || it$iv2 == Composer.Companion.getEmpty()) {
                outcome$delegate = object7;
                Modifier invalid$iv4 = modifier3;
                Function0 $dirty2 = () -> RefreshOverlayKt.RefreshOverlay$lambda$14$0(bus);
                modifier3 = invalid$iv4;
                object7 = outcome$delegate;
                v15 = null;
                bl2 = false;
                v17 = null;
                v18 = null;
                Function0 value$iv5 = $dirty2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv2;
            }
            it$iv2 = (Function0)object;
            it$iv2 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)object7, v15, (boolean)bl2, v17, v18, (Function0)it$iv2, (int)28, null);
            $this$cache$iv2 = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void value$iv5 = modifier$iv;
            MeasurePolicy $dirty2 = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            modifier$iv = ComposeUiNode.Companion.getConstructor();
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            materialized$iv$iv = Alignment.Companion.getCenterHorizontally();
            $composer$iv2 = $composer3;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            localMap$iv$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)localMap$iv$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)48);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            contentAlignment$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Object object8 = RefreshOverlayKt.RefreshOverlay$lambda$5((MutableState<OverlayPhase>)shown$delegate);
            Modifier modifier4 = null;
            void $this$cache$iv3 = $composer2;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object8;
                Function1 function12 = RefreshOverlayKt::RefreshOverlay$lambda$15$0$0$0;
                object8 = it$iv3;
                modifier4 = null;
                Function1 value$iv6 = function12;
                $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                function1 = value$iv6;
            } else {
                void var9_28;
                function1 = var9_28;
            }
            Function1 function13 = function1;
            AnimatedContentKt.AnimatedContent((Object)object8, modifier4, (Function1)function13, null, (String)"refreshIcon", null, ComposableSingletons$RefreshOverlayKt.INSTANCE.getLambda$276133938$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)1597824, (int)42);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)(switch (WhenMappings.$EnumSwitchMapping$0[RefreshOverlayKt.RefreshOverlay$lambda$5((MutableState<OverlayPhase>)shown$delegate).ordinal()]) {
                case 1 -> "Actualizando";
                case 2 -> "Todo al d\u00eda";
                case 3 -> {
                    state2 = detail$delegate;
                    state3 = state2;
                    yield (String)state3.getValue();
                }
                default -> throw new NoWhenBranchMatchedException();
            }), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            HomeRefreshBus homeRefreshBus;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> RefreshOverlayKt.RefreshOverlay$lambda$16(homeRefreshBus, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final String failureText(RefreshOutcome outcome) {
        RefreshOutcome refreshOutcome;
        if (!outcome.getCatalogOk() && !outcome.getAccountOk()) {
            return "Sin conexi\u00f3n";
        }
        if (!refreshOutcome.getCatalogOk()) {
            return "Cat\u00e1logo sin actualizar";
        }
        return "Cuenta sin sincronizar";
    }

    private static final boolean rememberRefreshBlur$lambda$0(State<Boolean> $refreshing$delegate) {
        State<Boolean> state2 = $refreshing$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean rememberRefreshBlur$lambda$1(State<Boolean> $manual$delegate) {
        State<Boolean> state2 = $manual$delegate;
        return (Boolean)state2.getValue();
    }

    private static final RefreshOutcome rememberRefreshBlur$lambda$2(State<RefreshOutcome> $outcome$delegate) {
        State<RefreshOutcome> state2 = $outcome$delegate;
        return (RefreshOutcome)state2.getValue();
    }

    private static final float rememberRefreshBlur$lambda$3(State<Float> $radius$delegate) {
        State<Float> state2 = $radius$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean RefreshOverlay$lambda$0(State<Boolean> $refreshing$delegate) {
        State<Boolean> state2 = $refreshing$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean RefreshOverlay$lambda$1(State<Boolean> $manual$delegate) {
        State<Boolean> state2 = $manual$delegate;
        return (Boolean)state2.getValue();
    }

    private static final RefreshOutcome RefreshOverlay$lambda$2(State<RefreshOutcome> $outcome$delegate) {
        State<RefreshOutcome> state2 = $outcome$delegate;
        return (RefreshOutcome)state2.getValue();
    }

    private static final float RefreshOverlay$lambda$3(State<Float> $alpha$delegate) {
        State<Float> state2 = $alpha$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final OverlayPhase RefreshOverlay$lambda$5(MutableState<OverlayPhase> $shown$delegate) {
        State state2 = (State)$shown$delegate;
        return (OverlayPhase)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void RefreshOverlay$lambda$6(MutableState<OverlayPhase> $shown$delegate, OverlayPhase overlayPhase) {
        void var1_1;
        MutableState<OverlayPhase> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String RefreshOverlay$lambda$8(MutableState<String> $detail$delegate) {
        State state2 = (State)$detail$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RefreshOverlay$lambda$9(MutableState<String> $detail$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RefreshOverlay$lambda$10(HomeRefreshBus $bus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        RefreshOverlayKt.RefreshOverlay($bus, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RefreshOverlay$lambda$12$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        var1_1.setAlpha(RefreshOverlayKt.RefreshOverlay$lambda$3((State<Float>)state2));
        return Unit.INSTANCE;
    }

    private static final Unit RefreshOverlay$lambda$14$0(HomeRefreshBus $bus) {
        $bus.hideOverlay();
        return Unit.INSTANCE;
    }

    private static final ContentTransform RefreshOverlay$lambda$15$0$0$0(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedContent, (String)"$this$AnimatedContent");
        return AnimatedContentKt.togetherWith((EnterTransition)EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null), (ExitTransition)EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)120, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RefreshOverlay$lambda$16(HomeRefreshBus $bus, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        RefreshOverlayKt.RefreshOverlay($bus, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ OverlayPhase access$RefreshOverlay$lambda$5(MutableState $shown$delegate) {
        return RefreshOverlayKt.RefreshOverlay$lambda$5((MutableState<OverlayPhase>)$shown$delegate);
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

