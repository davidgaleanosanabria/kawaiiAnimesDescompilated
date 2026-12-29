/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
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
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PremiumDeviceLimitDialogKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000f"}, d2={"PremiumDeviceLimitDialog", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "onToggle", "Lkotlin/Function1;", "", "onConfirm", "Lkotlin/Function0;", "onCancel", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPremiumDeviceLimitDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumDeviceLimitDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceLimitDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1047#2,6:50\n1047#2,6:56\n1047#2,6:62\n1047#2,6:139\n87#3:68\n83#3,10:69\n94#3:105\n87#3:107\n85#3,8:108\n94#3:149\n81#4,6:79\n88#4,6:94\n96#4:104\n81#4,6:116\n88#4,6:131\n96#4:148\n402#5,9:85\n411#5:100\n412#5,2:102\n402#5,9:122\n411#5:137\n412#5,2:146\n1#6:101\n142#7:106\n2199#8:138\n2200#8:145\n*S KotlinDebug\n*F\n+ 1 PremiumDeviceLimitDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceLimitDialogKt\n*L\n17#1:50,6\n18#1:56,6\n20#1:62,6\n28#1:139,6\n29#1:68\n29#1:69,10\n29#1:105\n23#1:107\n23#1:108,8\n23#1:149\n29#1:79,6\n29#1:94,6\n29#1:104\n23#1:116,6\n23#1:131,6\n23#1:148\n29#1:85,9\n29#1:100\n29#1:102,2\n23#1:122,9\n23#1:137\n23#1:146,2\n23#1:106\n27#1:138\n27#1:145\n*E\n"})
public final class PremiumDeviceLimitDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-665646836, startOffset=506, endOffset=2705)
    public static final void PremiumDeviceLimitDialog(AuthUiState state2, Function1<? super String, Unit> onToggle, Function0<Unit> onConfirm, Function0<Unit> onCancel, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onToggle, (String)"onToggle");
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        Intrinsics.checkNotNullParameter(onCancel, (String)"onCancel");
        $composer = $composer.startRestartGroup(-665646836);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onToggle) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onCancel) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Function2 function2;
            Function2 function22;
            Function2 value$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-665646836, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog (PremiumDeviceLimitDialog.kt:14)");
            }
            if (state2.getLoginDevices().isEmpty()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$0(state2, onToggle, onConfirm, onCancel, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                FocusRequester value$iv2 = new FocusRequester();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (FocusRequester)object;
            FocusRequester cancelFocus = $this$cache$iv;
            Object object2 = Unit.INSTANCE;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(cancelFocus, null){
                    private int label;
                    private /* synthetic */ FocusRequester $cancelFocus;
                    {
                        void var2_2;
                        void var1_1;
                        this.$cancelFocus = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$cancelFocus, (int)0, (int)1, null);
                        return Unit.INSTANCE;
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
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function22 = value$iv;
            } else {
                function22 = value$iv;
            }
            $this$cache$iv = function22;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)$this$cache$iv, (Composer)$composer, (int)6);
            $this$cache$iv = $composer;
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x1C00) == 2048;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = () -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$3$0(state2, onCancel);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                void var9_8;
                function2 = var9_8;
            }
            Function0 function0 = (Function0)function2;
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function0, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-603649084, (boolean)true, (arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$4(state2, onConfirm, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-2106747390, (boolean)true, (arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$5(cancelFocus, state2, onCancel, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)685121600, (boolean)true, (arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$6(state2, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-66427553, (boolean)true, (arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$7(state2, onToggle, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772592, (int)0, (int)16276);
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
            AuthUiState authUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$8(authUiState, (Function1)var1_1, (Function0)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceLimitDialog$lambda$0(AuthUiState $state, Function1 $onToggle, Function0 $onConfirm, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog($state, (Function1<? super String, Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceLimitDialog$lambda$3$0(AuthUiState $state, Function0 $onCancel) {
        if (!$state.isLoading()) {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1251186919, startOffset=2404, endOffset=2492)
    private static final Unit PremiumDeviceLimitDialog$lambda$4$0(AuthUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            AuthUiState authUiState;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1251186919, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous>.<anonymous> (PremiumDeviceLimitDialog.kt:40)");
            }
            TextKt.Text-Nvy7gAk((String)(authUiState.getRequiredReplacements() == 0 ? "Entrar aqu\u00ed" : "Cerrar y entrar aqu\u00ed"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-603649084, startOffset=2249, endOffset=2502)
    private static final Unit PremiumDeviceLimitDialog$lambda$4(AuthUiState $state, Function0 $onConfirm, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            AuthUiState authUiState;
            void var1_1;
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-603649084, (int)(bl ? 1 : 0), (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:39)");
            }
            bl = !$state.isLoading() && $state.getSelectedLoginDevices().size() == $state.getRequiredReplacements();
            ButtonKt.TextButton((Function0)var1_1, null, (boolean)bl, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1251186919, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$4$0(authUiState, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)506);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2106747390, startOffset=2528, endOffset=2696)
    private static final Unit PremiumDeviceLimitDialog$lambda$5(FocusRequester $cancelFocus, AuthUiState $state, Function0 $onCancel, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_3;
            void var1_1;
            FocusRequester focusRequester;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2106747390, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:43)");
            }
            focusRequester = FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)focusRequester);
            boolean bl = !var1_1.isLoading();
            ButtonKt.TextButton((Function0)var2_3, (Modifier)focusRequester, (boolean)bl, null, null, null, null, null, null, ComposableSingletons$PremiumDeviceLimitDialogKt.INSTANCE.getLambda$-251911387$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)504);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_4;
            var3_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=685121600, startOffset=881, endOffset=994)
    private static final Unit PremiumDeviceLimitDialog$lambda$6(AuthUiState $state, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            AuthUiState authUiState;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)685121600, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:20)");
            }
            TextKt.Text-Nvy7gAk((String)(authUiState.getRequiredReplacements() == 0 ? "Hay un cupo disponible" : "Ya tienes sesi\u00f3n en 2 dispositivos"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    private static final Unit PremiumDeviceLimitDialog$lambda$7$0$0$0$0(Function1 $onToggle, PremiumDevice $device) {
        void var1_1;
        $onToggle.invoke((Object)var1_1.getDeviceId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=370043862, startOffset=1672, endOffset=1998)
    private static final Unit PremiumDeviceLimitDialog$lambda$7$0$0$1(AuthUiState $state, PremiumDevice $device, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var1_1;
            void $composer2;
            String string2;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)370043862, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PremiumDeviceLimitDialog.kt:28)");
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var3_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)((((AuthUiState)((Object)string2)).getSelectedLoginDevices().contains($device.getDeviceId()) ? "\u2713 " : "") + $device.getDescription()), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0, (int)0, (int)262142);
            string2 = var1_1.getLastActiveAt();
            if (string2 == null) {
                $composer2.startReplaceGroup(1328574799);
                $composer2.endReplaceGroup();
            } else {
                void var2_2;
                $composer2.startReplaceGroup(1328574800);
                TextKt.Text-Nvy7gAk((String)("\u00daltima actividad: " + StringsKt.replace$default((String)StringsKt.take((String)string2, (int)19), (char)'T', (char)' ', (boolean)false, (int)4, null) + " UTC"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0, (int)0, (int)262142);
                var2_2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-66427553, startOffset=1011, endOffset=2223)
    private static final Unit PremiumDeviceLimitDialog$lambda$7(AuthUiState $state, Function1 $onToggle, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            AuthUiState authUiState;
            Object object;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-66427553, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:22)");
            }
            Modifier $changed2 = ScrollKt.verticalScroll$default((Modifier)((Modifier)Modifier.Companion), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)object, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)($state.getRequiredReplacements() == 0 ? "La lista cambi\u00f3. Puedes entrar sin cerrar otra sesi\u00f3n." : ($state.getRequiredReplacements() == 1 ? "Elige cu\u00e1l cerrar para entrar aqu\u00ed." : "Tienes sesiones de una versi\u00f3n anterior. Elige " + $state.getRequiredReplacements() + " para mantener el l\u00edmite de 2.")), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            $composer.startReplaceGroup(948423227);
            object = $state.getLoginDevices();
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                Object compositeKeyHash$iv$iv2 = object.next();
                PremiumDevice device = (PremiumDevice)compositeKeyHash$iv$iv2;
                boolean bl = !$state.isLoading() && $state.getRequiredReplacements() > 0;
                $this$Layout_u24lambda_u240$iv$iv = $composer;
                boolean invalid$iv = $composer.changed((Object)$onToggle) | $composer.changedInstance((Object)device);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv = () -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$7$0$0$0$0($onToggle, device);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                function0 = (Function0)object2;
                ButtonKt.TextButton((Function0)function0, null, (boolean)bl, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)370043862, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog$lambda$7$0$0$1($state, device, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)506);
            }
            $composer.endReplaceGroup();
            if ($state.isLoading()) {
                $composer.startReplaceGroup(948439939);
                TextKt.Text-Nvy7gAk((String)"Cerrando las sesiones elegidas e iniciando sesi\u00f3n\u2026", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-663077223);
                $composer.endReplaceGroup();
            }
            object = authUiState.getError();
            if (object == null) {
                $composer.startReplaceGroup(-663045697);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-663045696);
                TextKt.Text-Nvy7gAk((String)object, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
                var2_2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDeviceLimitDialog$lambda$8(AuthUiState $state, Function1 $onToggle, Function0 $onConfirm, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog($state, (Function1<? super String, Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

