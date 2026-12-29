/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SurfaceKt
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
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001aK\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000f\u00b2\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002"}, d2={"KawaiiToast", "", "message", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "durationMs", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "visible", "", "currentMessage"})
@SourceDebugExtension(value={"SMAP\nKawaiiToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KawaiiToastKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,93:1\n1047#2,6:94\n1047#2,6:100\n1047#2,6:106\n1047#2,6:143\n1047#2,6:149\n70#3:112\n68#3,8:113\n77#3:158\n81#4,6:121\n88#4,6:136\n96#4:157\n402#5,9:127\n411#5:142\n412#5,2:155\n85#6:159\n117#6,2:160\n85#6:162\n117#6,2:163\n142#7:165\n142#7:166\n142#7:167\n142#7:168\n*S KotlinDebug\n*F\n+ 1 KawaiiToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KawaiiToastKt\n*L\n48#1:94,6\n49#1:100,6\n51#1:106,6\n70#1:143,6\n71#1:149,6\n64#1:112\n64#1:113,8\n64#1:158\n64#1:121,6\n64#1:136,6\n64#1:157\n64#1:127,9\n64#1:142\n64#1:155,2\n48#1:159\n48#1:160,2\n49#1:162\n49#1:163,2\n87#1:165\n76#1:166\n77#1:167\n80#1:168\n*E\n"})
public final class KawaiiToastKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1223519954, startOffset=1526, endOffset=3241)
    private static void KawaiiToast(String message, Function0<Unit> onDismiss, Modifier modifier, long durationMs, Composer $composer, int $changed, int n) {
        int $dirty2;
        block35: {
            int n2;
            int n3;
            block34: {
                block33: {
                    block32: {
                        int n4;
                        int n5;
                        block31: {
                            block30: {
                                Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                $composer = $composer.startRestartGroup(-1223519954);
                                $dirty2 = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty2 |= $composer.changed((Object)message) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty2 |= $composer.changedInstance(onDismiss) ? 32 : 16;
                                }
                                if ((n & 4) == 0) break block30;
                                n5 = $dirty2;
                                n4 = 384;
                                break block31;
                            }
                            if (($changed & 0x180) != 0) break block32;
                            n5 = $dirty2;
                            n4 = $composer.changed((Object)modifier) ? 256 : 128;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 8) == 0) break block33;
                    n3 = $dirty2;
                    n2 = 3072;
                    break block34;
                }
                if (($changed & 0xC00) != 0) break block35;
                n3 = $dirty2;
                n2 = $composer.changed(durationMs) ? 2048 : 1024;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            Object object;
            Function2 function2;
            boolean bl;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object2;
            Object object3;
            MutableState mutableState;
            Object object4;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                durationMs = 2500L;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1223519954, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            MutableState visible$delegate = mutableState = (MutableState)object4;
            Composer $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (MutableState)object3;
            MutableState currentMessage$delegate = $this$cache$iv;
            String string2 = message;
            $this$cache$iv2 = $composer;
            boolean invalid$iv = ($dirty2 & 0xE) == 4 | ($dirty2 & 0x1C00) == 2048 | ($dirty2 & 0x70) == 32;
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                string2 = invalid$iv = string2;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(message, durationMs, onDismiss, (MutableState<String>)currentMessage$delegate, (MutableState<Boolean>)visible$delegate, null){
                    private int label;
                    private /* synthetic */ String $message;
                    private /* synthetic */ long $durationMs;
                    private /* synthetic */ Function0<Unit> $onDismiss;
                    private /* synthetic */ MutableState<String> $currentMessage$delegate;
                    private /* synthetic */ MutableState<Boolean> $visible$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$message = var1_1;
                        this.$durationMs = var2_2;
                        this.$onDismiss = $onDismiss;
                        this.$currentMessage$delegate = $currentMessage$delegate;
                        this.$visible$delegate = $visible$delegate;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        block7: {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (this.$message == null) break;
                                    KawaiiToastKt.access$KawaiiToast$lambda$5(this.$currentMessage$delegate, this.$message);
                                    KawaiiToastKt.access$KawaiiToast$lambda$2(this.$visible$delegate, true);
                                    this.label = 1;
                                    if (DelayKt.delay((long)this.$durationMs, (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl14
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
lbl14:
                                    // 2 sources

                                    KawaiiToastKt.access$KawaiiToast$lambda$2(this.$visible$delegate, false);
                                    this.label = 2;
                                    if (DelayKt.delay((long)300L, (Continuation)((Continuation)this)) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl21
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)var1_1);
lbl21:
                                    // 2 sources

                                    this.$onDismiss.invoke();
                                    break block7;
                                }
                            }
                            KawaiiToastKt.access$KawaiiToast$lambda$2(this.$visible$delegate, false);
                        }
                        return Unit.INSTANCE;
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Object value$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)string2, (Function2)value$iv, (Composer)$composer, (int)(0xE & $dirty2));
            value$iv = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            $this$cache$iv2 = Alignment.Companion.getBottomCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy $dirty2 = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            visible$delegate = (State)visible$delegate;
            boolean bl2 = (Boolean)visible$delegate.getValue() != false && KawaiiToastKt.KawaiiToast$lambda$4((MutableState<String>)currentMessage$delegate) != null;
            Modifier modifier2 = null;
            Object v10 = null;
            Function1 $this$cache$iv3 = $composer2;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                bl = bl2;
                it$iv2 = KawaiiToastKt::KawaiiToast$lambda$7$0$0;
                bl2 = bl;
                modifier2 = null;
                v10 = null;
                value$iv = it$iv2;
                $this$cache$iv3.updateRememberedValue(value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            $this$cache$iv3 = (Function1)function2;
            Object object5 = EnterExitTransitionKt.slideInVertically$default(v10, (Function1)$this$cache$iv3, (int)1, null).plus(EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null));
            Object v13 = null;
            $this$cache$iv3 = $composer2;
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object5;
                bl = bl2;
                Function1 function1 = KawaiiToastKt::KawaiiToast$lambda$7$1$0;
                bl2 = bl;
                modifier2 = null;
                object5 = it$iv2;
                v13 = null;
                value$iv = function1;
                $this$cache$iv3.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                void var11_12;
                object = var11_12;
            }
            Function1 function1 = (Function1)object;
            AnimatedVisibilityKt.AnimatedVisibility((boolean)bl2, modifier2, (EnterTransition)object5, (ExitTransition)EnterExitTransitionKt.slideOutVertically$default(v13, (Function1)function1, (int)1, null).plus(EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1029474928, (boolean)true, (arg_0, arg_1, arg_2) -> KawaiiToastKt.KawaiiToast$lambda$7$2(currentMessage$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)200064, (int)18);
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
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KawaiiToastKt.KawaiiToast$lambda$8(string3, (Function0)var1_1, (Modifier)var2_2, (long)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean KawaiiToast$lambda$1(MutableState<Boolean> $visible$delegate) {
        State state2 = (State)$visible$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void KawaiiToast$lambda$2(MutableState<Boolean> $visible$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final String KawaiiToast$lambda$4(MutableState<String> $currentMessage$delegate) {
        State state2 = (State)$currentMessage$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void KawaiiToast$lambda$5(MutableState<String> $currentMessage$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final int KawaiiToast$lambda$7$0$0(int it) {
        return it;
    }

    private static final int KawaiiToast$lambda$7$1$0(int it) {
        return it;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1184743211, startOffset=2917, endOffset=3223)
    private static final Unit KawaiiToast$lambda$7$2$0(MutableState $currentMessage$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1184743211, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast.<anonymous>.<anonymous>.<anonymous> (KawaiiToast.kt:82)");
            }
            if ((string2 = KawaiiToastKt.KawaiiToast$lambda$4((MutableState<String>)object)) == null) {
                string2 = "";
            }
            object = string2;
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f), (float)Dp.constructor-impl((float)14.0f));
            TextKt.Text-Nvy7gAk((String)object, (Modifier)modifier, (long)0L, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)48, (int)0, (int)130044);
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
    @FunctionKeyMeta(key=-1029474928, startOffset=2464, endOffset=3233)
    private static final Unit KawaiiToast$lambda$7$2(MutableState $currentMessage$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            MutableState mutableState;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1029474928, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast.<anonymous>.<anonymous> (KawaiiToast.kt:72)");
            }
            long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU();
            long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU();
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f));
            float f = Dp.constructor-impl((float)6.0f);
            SurfaceKt.Surface-T9BRK9s((Modifier)SizeKt.fillMaxWidth$default((Modifier)PaddingKt.padding-VpY3zN4((Modifier)WindowInsetsPadding_skikoKt.navigationBarsPadding((Modifier)((Modifier)Modifier.Companion)), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)32.0f)), (float)0.0f, (int)1, null), (Shape)((Shape)roundedCornerShape), (long)l, (long)l2, (float)0.0f, (float)f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1184743211, (boolean)true, (arg_0, arg_1) -> KawaiiToastKt.KawaiiToast$lambda$7$2$0(mutableState, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC30000, (int)80);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KawaiiToast$lambda$8(String $message, Function0 $onDismiss, Modifier $modifier, long $durationMs, int $$changed, int $$default, Composer $composer, int $force) {
        block35: {
            Modifier modifier;
            int n;
            void var1_1;
            String string2;
            long l;
            Composer composer;
            int n2;
            int n3;
            block34: {
                int n4;
                int n5;
                block33: {
                    block32: {
                        block31: {
                            int n6;
                            int n7;
                            block30: {
                                block29: {
                                    void var3_3;
                                    n3 = $$default;
                                    n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                    composer = $composer;
                                    l = var3_3;
                                    string2 = $message;
                                    Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onDismiss");
                                    composer = composer.startRestartGroup(-1223519954);
                                    n = n2;
                                    if ((n2 & 6) == 0) {
                                        n |= composer.changed((Object)string2) ? 4 : 2;
                                    }
                                    if ((n2 & 0x30) == 0) {
                                        n |= composer.changedInstance((Object)var1_1) ? 32 : 16;
                                    }
                                    if ((n3 & 4) == 0) break block29;
                                    n7 = n;
                                    n6 = 384;
                                    break block30;
                                }
                                if ((n2 & 0x180) != 0) break block31;
                                n7 = n;
                                n6 = composer.changed((Object)modifier) ? 256 : 128;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 8) == 0) break block32;
                        n5 = n;
                        n4 = 3072;
                        break block33;
                    }
                    if ((n2 & 0xC00) != 0) break block34;
                    n5 = n;
                    n4 = composer.changed(l) ? 2048 : 1024;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x493) != 1170, n & 1)) {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                MutableState mutableState;
                MutableState mutableState2;
                Object object5;
                MutableState mutableState3;
                Composer composer2;
                Object object6;
                if ((n3 & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n3 & 8) != 0) {
                    l = 2500L;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1223519954, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                }
                if ((object6 = (composer2 = composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                    mutableState3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    composer2.updateRememberedValue((Object)mutableState3);
                    object5 = mutableState3;
                } else {
                    object5 = object6;
                }
                mutableState3 = mutableState2 = (MutableState)object5;
                Composer composer3 = composer;
                Object bl2 = composer3.rememberedValue();
                if (bl2 == Composer.Companion.getEmpty()) {
                    mutableState = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    composer3.updateRememberedValue((Object)mutableState);
                    object4 = mutableState;
                } else {
                    object4 = bl2;
                }
                composer2 = (MutableState)object4;
                mutableState2 = composer2;
                String string3 = string2;
                composer3 = composer;
                boolean bl = (n & 0xE) == 4 | (n & 0x1C00) == 2048 | (n & 0x70) == 32;
                Object object7 = composer3.rememberedValue();
                if (bl || object7 == Composer.Companion.getEmpty()) {
                    String string4;
                    string3 = string4 = string3;
                    string4 = (Function2)new /* invalid duplicate definition of identical inner class */;
                    composer3.updateRememberedValue((Object)string4);
                    object3 = string4;
                } else {
                    object3 = object7;
                }
                Object object8 = (Function2)object3;
                EffectsKt.LaunchedEffect((Object)string3, (Function2)object8, (Composer)composer, (int)(0xE & n));
                object8 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
                composer3 = Alignment.Companion.getBottomCenter();
                Composer composer4 = composer;
                MutableState mutableState4 = mutableState = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)composer3, (boolean)false);
                composer3 = composer4;
                int n8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer3, (int)0));
                mutableState = composer3.getCurrentCompositionLocalMap();
                object8 = ComposedModifierKt.materializeModifier((Composer)composer3, (Modifier)object8);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(function0);
                } else {
                    composer3.useNode();
                }
                function0 = Updater.constructor-impl((Composer)composer3);
                Updater.set-impl((Composer)function0, (Object)mutableState4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)mutableState, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n8, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)object8, (Function2)ComposeUiNode.Companion.getSetModifier());
                mutableState4 = composer3;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                mutableState3 = (State)mutableState3;
                boolean bl3 = (Boolean)mutableState3.getValue() != false && KawaiiToastKt.KawaiiToast$lambda$4((MutableState<String>)mutableState2) != null;
                Modifier modifier2 = null;
                Object v10 = null;
                mutableState3 = mutableState4;
                object8 = mutableState3.rememberedValue();
                if (object8 == Composer.Companion.getEmpty()) {
                    boolean bl4 = bl3;
                    object8 = KawaiiToastKt::KawaiiToast$lambda$7$0$0;
                    bl3 = bl4;
                    modifier2 = null;
                    v10 = null;
                    mutableState3.updateRememberedValue(object8);
                    object2 = object8;
                } else {
                    object2 = object8;
                }
                mutableState3 = (Function1)object2;
                EnterTransition enterTransition = EnterExitTransitionKt.slideInVertically$default(v10, (Function1)mutableState3, (int)1, null).plus(EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null));
                Object v13 = null;
                mutableState3 = mutableState4;
                object8 = mutableState3.rememberedValue();
                if (object8 == Composer.Companion.getEmpty()) {
                    object8 = enterTransition;
                    boolean bl5 = bl3;
                    mutableState = KawaiiToastKt::KawaiiToast$lambda$7$1$0;
                    bl3 = bl5;
                    modifier2 = null;
                    enterTransition = object8;
                    v13 = null;
                    object8 = mutableState;
                    mutableState3.updateRememberedValue(object8);
                    object = object8;
                } else {
                    object = object8;
                }
                mutableState3 = (Function1)object;
                AnimatedVisibilityKt.AnimatedVisibility((boolean)bl3, modifier2, (EnterTransition)enterTransition, (ExitTransition)EnterExitTransitionKt.slideOutVertically$default(v13, (Function1)mutableState3, (int)1, null).plus(EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1029474928, (boolean)true, (arg_0, arg_1, arg_2) -> KawaiiToastKt.KawaiiToast$lambda$7$2(mutableState2, arg_0, arg_1, arg_2), (Composer)mutableState4, (int)54)), (Composer)mutableState4, (int)200064, (int)18);
                composer3.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block35;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KawaiiToastKt.KawaiiToast$lambda$8(string2, (Function0)var1_1, modifier, l, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$KawaiiToast$lambda$5(MutableState $currentMessage$delegate, String string2) {
        void var1_1;
        MutableState mutableState = $currentMessage$delegate;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$KawaiiToast$lambda$2(MutableState $visible$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $visible$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }
}

