/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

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
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PremiumLoginDialogKt;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r"}, d2={"PremiumLoginDialog", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "onTransfer", "Lkotlin/Function0;", "onKeepOtherDevice", "onRetry", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPremiumLoginDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumLoginDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumLoginDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1047#2,6:49\n1047#2,6:55\n1047#2,6:61\n142#3:67\n87#4:68\n83#4,10:69\n94#4:105\n81#5,6:79\n88#5,6:94\n96#5:104\n402#6,9:85\n411#6:100\n412#6,2:102\n1#7:101\n*S KotlinDebug\n*F\n+ 1 PremiumLoginDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumLoginDialogKt\n*L\n23#1:49,6\n24#1:55,6\n26#1:61,6\n30#1:67\n30#1:68\n30#1:69,10\n30#1:105\n30#1:79,6\n30#1:94,6\n30#1:104\n30#1:85,9\n30#1:100\n30#1:102,2\n*E\n"})
public final class PremiumLoginDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=955076261, startOffset=594, endOffset=2791)
    public static final void PremiumLoginDialog(AuthUiState state2, Function0<Unit> onTransfer, Function0<Unit> onKeepOtherDevice, Function0<Unit> onRetry, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter(onTransfer, (String)"onTransfer");
        Intrinsics.checkNotNullParameter(onKeepOtherDevice, (String)"onKeepOtherDevice");
        Intrinsics.checkNotNullParameter(onRetry, (String)"onRetry");
        $composer = $composer.startRestartGroup(955076261);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onTransfer) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onKeepOtherDevice) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onRetry) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Function2 function2;
            Function2 function22;
            Function2 value$iv;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)955076261, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog (PremiumLoginDialog.kt:20)");
            }
            if (!state2.getPremiumLoginPrompt()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$0(state2, onTransfer, onKeepOtherDevice, onRetry, $changed, arg_0, arg_1));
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
            FocusRequester keepFocus = $this$cache$iv;
            Object object2 = Unit.INSTANCE;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object2;
                object2 = it$iv;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(keepFocus, null){
                    private int label;
                    private /* synthetic */ FocusRequester $keepFocus;
                    {
                        void var2_2;
                        void var1_1;
                        this.$keepFocus = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$keepFocus, (int)0, (int)1, null);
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
            boolean invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x380) == 256;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = () -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$3$0(state2, onKeepOtherDevice);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                void var9_8;
                function2 = var9_8;
            }
            Function0 function0 = (Function0)function2;
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function0, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1690065571, (boolean)true, (arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$4(state2, keepFocus, onKeepOtherDevice, onTransfer, onRetry, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)409672859, (boolean)true, (arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$5(state2, keepFocus, onKeepOtherDevice, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1785556007, (boolean)true, (arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$6(state2, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-735686792, (boolean)true, (arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$7(state2, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772592, (int)0, (int)16276);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$8(authUiState, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumLoginDialog$lambda$0(AuthUiState $state, Function0 $onTransfer, Function0 $onKeepOtherDevice, Function0 $onRetry, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumLoginDialogKt.PremiumLoginDialog($state, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumLoginDialog$lambda$3$0(AuthUiState $state, Function0 $onKeepOtherDevice) {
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
    @FunctionKeyMeta(key=209358592, startOffset=2381, endOffset=2558)
    private static final Unit PremiumLoginDialog$lambda$4$0(AuthUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)209358592, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous>.<anonymous> (PremiumLoginDialog.kt:40)");
            }
            if ($state.getLoginNetworkNotice()) {
                string2 = "Continuar";
            } else {
                AuthUiState authUiState;
                PremiumSessionStatus premiumSessionStatus = authUiState.getPremiumLoginStatus();
                string2 = (premiumSessionStatus != null ? premiumSessionStatus.getActiveElsewhere() : false) ? "Usar Premium aqu\u00ed" : "Reintentar";
            }
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    @FunctionKeyMeta(key=-1690065571, startOffset=2101, endOffset=2568)
    private static final Unit PremiumLoginDialog$lambda$4(AuthUiState $state, FocusRequester $keepFocus, Function0 $onKeepOtherDevice, Function0 $onTransfer, Function0 $onRetry, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            AuthUiState authUiState;
            Object object;
            boolean bl;
            Modifier modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1690065571, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:39)");
            }
            modifier = $state.getLoginNetworkNotice() ? FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)modifier) : (Modifier)Modifier.Companion;
            boolean bl2 = bl = !$state.isLoading();
            if ($state.getLoginNetworkNotice()) {
                void var2_2;
                object = var2_2;
            } else {
                void var3_3;
                PremiumSessionStatus premiumSessionStatus = $state.getPremiumLoginStatus();
                object = (premiumSessionStatus != null ? premiumSessionStatus.getActiveElsewhere() : false) ? var3_3 : $onRetry;
            }
            ButtonKt.TextButton((Function0)object, (Modifier)modifier, (boolean)bl, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)209358592, (boolean)true, (arg_0, arg_1, arg_2) -> PremiumLoginDialogKt.PremiumLoginDialog$lambda$4$0(authUiState, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000000, (int)504);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=409672859, startOffset=2594, endOffset=2782)
    private static final Unit PremiumLoginDialog$lambda$5(AuthUiState $state, FocusRequester $keepFocus, Function0 $onKeepOtherDevice, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)409672859, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:43)");
            }
            if (!$state.getLoginNetworkNotice()) {
                void var2_3;
                Modifier modifier;
                AuthUiState authUiState;
                $composer.startReplaceGroup(-1732875282);
                boolean bl = !authUiState.isLoading();
                modifier = FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)modifier);
                ButtonKt.TextButton((Function0)var2_3, (Modifier)modifier, (boolean)bl, null, null, null, null, null, null, ComposableSingletons$PremiumLoginDialogKt.INSTANCE.getLambda$-557274045$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)504);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1732728249);
                $composer.endReplaceGroup();
            }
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
    @FunctionKeyMeta(key=-1785556007, startOffset=987, endOffset=1208)
    private static final Unit PremiumLoginDialog$lambda$6(AuthUiState $state, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1785556007, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:26)");
            }
            if ($state.getLoginNetworkNotice()) {
                string2 = "Sesiones anteriores cerradas";
            } else {
                AuthUiState authUiState;
                PremiumSessionStatus premiumSessionStatus = authUiState.getPremiumLoginStatus();
                string2 = (premiumSessionStatus != null ? premiumSessionStatus.getActiveElsewhere() : false) ? "Premium est\u00e1 en otro dispositivo" : "Tus dispositivos Premium";
            }
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    @FunctionKeyMeta(key=-735686792, startOffset=1225, endOffset=2075)
    private static final Unit PremiumLoginDialog$lambda$7(AuthUiState $state, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var3_6;
            String string2;
            String string3;
            void var2_3;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-735686792, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:29)");
            }
            Arrangement.Vertical $changed2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var2_3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if ($state.getLoginNetworkNotice()) {
                string3 = "Entraste desde otra conexi\u00f3n. Cerramos las sesiones anteriores y dejamos abierta esta. Puedes usar hasta dos dispositivos dentro de la misma conexi\u00f3n.";
            } else {
                PremiumSessionStatus premiumSessionStatus = $state.getPremiumLoginStatus();
                string3 = (premiumSessionStatus != null ? premiumSessionStatus.getActiveElsewhere() : false) ? "Ya tienes una sesi\u00f3n usando Premium. \u00bfQuieres trasladar los beneficios a este dispositivo? La otra sesi\u00f3n seguir\u00e1 abierta y tus listas se conservar\u00e1n." : "Iniciaste sesi\u00f3n correctamente, pero no pudimos comprobar d\u00f3nde se est\u00e1 usando Premium. Puedes reintentar o continuar sin cambiar de dispositivo.";
            }
            TextKt.Text-Nvy7gAk((String)string3, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
            if ($state.isLoading()) {
                $composer.startReplaceGroup(1980584470);
                TextKt.Text-Nvy7gAk((String)"Comprobando\u2026", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1268595648);
                $composer.endReplaceGroup();
            }
            string2 = ((AuthUiState)((Object)string2)).getPremiumLoginError();
            if (string2 == null) {
                $composer.startReplaceGroup(1268635017);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1268635018);
                TextKt.Text-Nvy7gAk((String)string2, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262138);
                var1_1.endReplaceGroup();
            }
            var3_6.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumLoginDialog$lambda$8(AuthUiState $state, Function0 $onTransfer, Function0 $onKeepOtherDevice, Function0 $onRetry, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumLoginDialogKt.PremiumLoginDialog($state, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

