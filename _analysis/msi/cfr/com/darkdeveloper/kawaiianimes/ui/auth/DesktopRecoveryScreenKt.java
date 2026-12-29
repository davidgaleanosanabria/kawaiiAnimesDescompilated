/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.focus.FocusRequester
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
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.focus.FocusRequester;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthAction;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthControlsKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFormValidation;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthShellKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$DesktopRecoveryScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailFieldKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.RecoveryStep;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import java.lang.invoke.LambdaMetafactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000D\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r\u00b2\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002\u00b2\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002"}, d2={"NOTICE_MS", "", "DesktopRecoveryScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "email", "", "code", "newPassword", "fieldFocused", "", "previous", "Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "notice", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;"})
@SourceDebugExtension(value={"SMAP\nDesktopRecoveryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,109:1\n1047#2,6:110\n1047#2,6:116\n1047#2,6:122\n1047#2,6:128\n1047#2,6:134\n1047#2,6:140\n1047#2,6:146\n1047#2,6:152\n1047#2,6:158\n1047#2,6:164\n1047#2,6:189\n1047#2,6:195\n1047#2,6:201\n1047#2,6:207\n1047#2,6:213\n1047#2,6:219\n1047#2,6:225\n1047#2,6:231\n1047#2,6:237\n85#3:170\n85#3:171\n117#3,2:172\n85#3:174\n117#3,2:175\n85#3:177\n117#3,2:178\n85#3:180\n117#3,2:181\n85#3:183\n117#3,2:184\n85#3:186\n117#3,2:187\n*S KotlinDebug\n*F\n+ 1 DesktopRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt\n*L\n20#1:110,6\n21#1:116,6\n22#1:122,6\n23#1:128,6\n25#1:134,6\n27#1:140,6\n28#1:146,6\n29#1:152,6\n30#1:158,6\n48#1:164,6\n56#1:189,6\n62#1:195,6\n63#1:201,6\n66#1:207,6\n72#1:213,6\n78#1:219,6\n83#1:225,6\n90#1:231,6\n93#1:237,6\n19#1:170\n20#1:171\n20#1:172,2\n21#1:174\n21#1:175,2\n22#1:177\n22#1:178,2\n25#1:180\n25#1:181,2\n28#1:183\n28#1:184,2\n29#1:186\n29#1:187,2\n*E\n"})
public final class DesktopRecoveryScreenKt {
    private static final long NOTICE_MS = 1000L;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1331712232, startOffset=647, endOffset=4550)
    public static final void DesktopRecoveryScreen(AuthViewModel viewModel, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(1331712232);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function0 function0;
            Object object;
            Object object2;
            Object object3;
            Object object4;
            MutableState value$iv;
            Object object5;
            Function2 value$iv2;
            Object object6;
            Composer $this$cache$iv;
            Object object7;
            MutableState $this$cache$iv2;
            Object object8;
            Object object9;
            MutableState mutableState;
            Object object10;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1331712232, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen (DesktopRecoveryScreen.kt:17)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $this$cache$iv3 = $composer;
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object10 = value$iv3;
            } else {
                object10 = it$iv;
            }
            MutableState email$delegate = mutableState = (MutableState)object10;
            Composer $this$cache$iv4 = $composer;
            Object it$iv2 = $this$cache$iv4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object9 = value$iv4;
            } else {
                object9 = it$iv2;
            }
            $this$cache$iv3 = (MutableState)object9;
            MutableState code$delegate = $this$cache$iv3;
            Object $this$cache$iv5 = $composer;
            Object it$iv3 = $this$cache$iv5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                object8 = value$iv5;
            } else {
                object8 = it$iv3;
            }
            $this$cache$iv4 = (MutableState)object8;
            MutableState newPassword$delegate = $this$cache$iv4;
            $this$cache$iv5 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)state$delegate).getRecoveryStep();
            it$iv2 = $composer;
            boolean invalid$iv = $composer.changed(((Enum)$this$cache$iv5).ordinal());
            Object it$iv4 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                FocusRequester value$iv6 = new FocusRequester();
                $this$cache$iv2.updateRememberedValue((Object)value$iv6);
                object7 = value$iv6;
            } else {
                object7 = it$iv4;
            }
            it$iv = (FocusRequester)object7;
            FocusRequester focus = it$iv;
            RecoveryStep step = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)state$delegate).getRecoveryStep();
            Composer value$iv6 = $composer;
            boolean invalid$iv2 = $composer.changed(((Enum)step).ordinal());
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                MutableState value$iv7 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv7);
                object6 = value$iv7;
            } else {
                object6 = it$iv5;
            }
            MutableState fieldFocused$delegate = $this$cache$iv2 = (MutableState)object6;
            RecoveryStep recoveryStep = step;
            $this$cache$iv = $composer;
            invalid$iv2 = $composer.changed((Object)focus) | $composer.changed((Object)fieldFocused$delegate);
            it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                recoveryStep = invalid$iv = recoveryStep;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focus, (MutableState<Boolean>)fieldFocused$delegate, null){
                    private int label;
                    private /* synthetic */ FocusRequester $focus;
                    private /* synthetic */ MutableState<Boolean> $fieldFocused$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focus = var1_1;
                        this.$fieldFocused$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (AutoFocusKt.requestWhenReady(this.$focus, (Function0<Boolean>)((Function0)() -> DesktopRecoveryScreen.1.1.invokeSuspend$lambda$0(this.$fieldFocused$delegate)), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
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

                    private static final boolean invokeSuspend$lambda$0(MutableState $fieldFocused$delegate) {
                        return DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$12($fieldFocused$delegate);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv5;
            }
            value$iv2 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)((Object)recoveryStep), (Function2)value$iv2, (Composer)$composer, (int)0);
            Object $this$cache$iv6 = $composer;
            it$iv = $this$cache$iv6.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)((Object)step), null, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            it$iv = (MutableState)object4;
            MutableState previous$delegate = it$iv;
            Composer $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv6;
            }
            $this$cache$iv6 = (MutableState)object3;
            MutableState notice$delegate = $this$cache$iv6;
            RecoveryStep recoveryStep2 = step;
            $this$cache$iv7 = $composer;
            boolean invalid$iv3 = $composer.changed(((Enum)step).ordinal());
            it$iv6 = $this$cache$iv7.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                $this$cache$iv6 = recoveryStep2;
                recoveryStep2 = $this$cache$iv6;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(step, (MutableState<RecoveryStep>)previous$delegate, (MutableState<String>)email$delegate, (MutableState<AuthFeedback>)notice$delegate, null){
                    private int label;
                    private /* synthetic */ RecoveryStep $step;
                    private /* synthetic */ MutableState<RecoveryStep> $previous$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<AuthFeedback> $notice$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$step = var1_1;
                        this.$previous$delegate = var2_2;
                        this.$email$delegate = var3_3;
                        this.$notice$delegate = $notice$delegate;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$16(this.$previous$delegate) != RecoveryStep.EMAIL || this.$step != RecoveryStep.CODE) ** GOTO lbl14
                                DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$20(this.$notice$delegate, new AuthFeedback.Done("C\u00f3digo enviado", "Revisa la bandeja de " + StringsKt.trim((CharSequence)DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$2(this.$email$delegate)).toString(), null, 4));
                                this.label = 1;
                                if (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl13:
                                // 2 sources

                                DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$20(this.$notice$delegate, null);
lbl14:
                                // 2 sources

                                DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$17(this.$previous$delegate, this.$step);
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
                $this$cache$iv7.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv6;
            }
            $this$cache$iv6 = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)((Object)recoveryStep2), (Function2)$this$cache$iv6, (Composer)$composer, (int)0);
            value$iv2 = notice$delegate;
            value$iv2 = (State)value$iv2;
            AuthFeedback authFeedback = (AuthFeedback)value$iv2.getValue();
            if (authFeedback == null) {
                authFeedback = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)state$delegate).isLoading() ? (step == RecoveryStep.EMAIL ? new AuthFeedback.Working("Enviando c\u00f3digo", "Revisa tu correo en unos segundos") : new AuthFeedback.Working("Actualizando tu contrase\u00f1a", "Un momento")) : null;
            }
            AuthFeedback feedback = authFeedback;
            notice$delegate = $composer;
            boolean invalid$iv4 = $composer.changed(((Enum)step).ordinal()) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel)) | ($dirty & 0x70) == 32;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                value$iv2 = () -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$22$0(step, viewModel, onBack);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            Function0 back = function0 = (Function0)object;
            switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
                case 1: {
                    $composer.startReplaceGroup(-124753337);
                    AuthShellKt.AuthShell("Recuperar contrase\u00f1a", "Te enviaremos un c\u00f3digo a tu correo", (Function0<Unit>)back, feedback, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-2065979383, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$23(viewModel, focus, fieldFocused$delegate, email$delegate, state$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24630, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 2: {
                    $composer.startReplaceGroup(-124728273);
                    AuthShellKt.AuthShell("Nueva contrase\u00f1a", "Escribe el c\u00f3digo que enviamos a " + DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)email$delegate), (Function0<Unit>)back, feedback, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)111986034, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$24(viewModel, focus, fieldFocused$delegate, code$delegate, state$delegate, newPassword$delegate, email$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 24582, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 3: {
                    $composer.startReplaceGroup(-124685962);
                    AuthShellKt.AuthShell("Contrase\u00f1a actualizada", "Ya puedes iniciar sesi\u00f3n con tu nueva contrase\u00f1a", onBack, new AuthFeedback.Done("\u00a1Contrase\u00f1a actualizada!", "Ya puedes iniciar sesi\u00f3n con tu nueva contrase\u00f1a", new AuthAction("Volver a iniciar sesi\u00f3n", onBack)), ComposableSingletons$DesktopRecoveryScreenKt.INSTANCE.getLambda$1450749457$KawaiiAnimesKMP_composeApp(), $composer, 0x6036 | 0x380 & $dirty << 3, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                default: {
                    $composer.startReplaceGroup(-124752947);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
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
            AuthViewModel authViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$25(authViewModel, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final AuthUiState DesktopRecoveryScreen$lambda$0(State<AuthUiState> $state$delegate) {
        State<AuthUiState> state2 = $state$delegate;
        return (AuthUiState)state2.getValue();
    }

    private static final String DesktopRecoveryScreen$lambda$2(MutableState<String> $email$delegate) {
        State state2 = (State)$email$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$3(MutableState<String> $email$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopRecoveryScreen$lambda$5(MutableState<String> $code$delegate) {
        State state2 = (State)$code$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$6(MutableState<String> $code$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopRecoveryScreen$lambda$8(MutableState<String> $newPassword$delegate) {
        State state2 = (State)$newPassword$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$9(MutableState<String> $newPassword$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopRecoveryScreen$lambda$12(MutableState<Boolean> $fieldFocused$delegate) {
        State state2 = (State)$fieldFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$13(MutableState<Boolean> $fieldFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final RecoveryStep DesktopRecoveryScreen$lambda$16(MutableState<RecoveryStep> $previous$delegate) {
        State state2 = (State)$previous$delegate;
        return (RecoveryStep)((Object)state2.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$17(MutableState<RecoveryStep> $previous$delegate, RecoveryStep recoveryStep) {
        void var1_1;
        MutableState<RecoveryStep> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final AuthFeedback DesktopRecoveryScreen$lambda$19(MutableState<AuthFeedback> $notice$delegate) {
        State state2 = (State)$notice$delegate;
        return (AuthFeedback)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRecoveryScreen$lambda$20(MutableState<AuthFeedback> $notice$delegate, AuthFeedback authFeedback) {
        void var1_1;
        MutableState<AuthFeedback> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$22$0(RecoveryStep $step, AuthViewModel $viewModel, Function0 $onBack) {
        if ($step == RecoveryStep.CODE) {
            void var1_1;
            var1_1.resetRecovery();
        } else {
            void var2_2;
            var2_2.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$23$0$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        AuthViewModel authViewModel;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        var1_1.setValue((Object)var2_2);
        authViewModel.clearError();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$23$1$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        if (AuthFormValidation.isValidEmail(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)$email$delegate))) {
            void var1_1;
            AuthViewModel authViewModel;
            authViewModel.requestPasswordCode(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)var1_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$23$2$0(MutableState $fieldFocused$delegate, boolean it) {
        void var1_1;
        DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$13((MutableState<Boolean>)$fieldFocused$delegate, (boolean)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$23$3$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        void var1_1;
        $viewModel.requestPasswordCode(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2065979383, startOffset=2148, endOffset=2794)
    private static final Unit DesktopRecoveryScreen$lambda$23(AuthViewModel $viewModel, FocusRequester $focus, MutableState $fieldFocused$delegate, MutableState $email$delegate, State $state$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AuthShell, (String)"$this$AuthShell");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            Object object2;
            Object object3;
            Function0 function0;
            void var9_22;
            Function1 function1;
            Object object4;
            Function1 $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2065979383, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen.<anonymous> (DesktopRecoveryScreen.kt:53)");
            }
            String string2 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)$email$delegate);
            $this$AuthShell = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                string2 = invalid$iv = string2;
                Function1 value$iv = arg_0 -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$23$0$0($viewModel, $email$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            Function1 function12 = $this$cache$iv = (Function1)object4;
            Object v3 = null;
            Object v4 = null;
            Object v5 = null;
            boolean bl = !DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            void v7 = function1;
            $this$cache$iv = $composer;
            invalid$iv2 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                var9_22 = v7;
                boolean it$iv2 = bl;
                function1 = function12;
                String invalid$iv2 = string2;
                function0 = () -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$23$1$0($viewModel, $email$delegate);
                string2 = invalid$iv2;
                function12 = function1;
                v3 = null;
                v4 = null;
                v5 = null;
                bl = it$iv2;
                v7 = var9_22;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function0)object3;
            Function0 function02 = $this$cache$iv;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changed((Object)$fieldFocused$delegate);
            Object it$iv32 = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv32 == Composer.Companion.getEmpty()) {
                Function1 function13;
                function0 = function02;
                var9_22 = v7;
                boolean it$iv32 = bl;
                function1 = function12;
                String invalid$iv32 = string2;
                function13 = arg_0 -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$23$2$0((MutableState)function13, arg_0);
                string2 = invalid$iv32;
                function12 = function1;
                v3 = null;
                v4 = null;
                v5 = null;
                bl = it$iv32;
                v7 = var9_22;
                function02 = function0;
                Function1 value$iv = function13;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv32;
            }
            $this$cache$iv = (Function1)object2;
            DesktopEmailFieldKt.DesktopEmailField(string2, (Function1<? super String, Unit>)function12, v3, v4, v5, bl, (FocusRequester)v7, (Function0<Unit>)function02, (Function1<? super Boolean, Unit>)$this$cache$iv, $composer, 0, 28);
            AuthControlsKt.AuthError(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).getError(), $composer, 0);
            String string3 = "Enviar c\u00f3digo";
            boolean bl2 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            boolean bl3 = AuthFormValidation.isValidEmail(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)$email$delegate));
            $this$cache$iv = $composer;
            boolean invalid$iv42 = $composer.changedInstance((Object)$viewModel);
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv4 == Composer.Companion.getEmpty()) {
                void var3_5;
                AuthViewModel authViewModel;
                boolean bl4 = bl3;
                boolean bl5 = bl2;
                String invalid$iv42 = string3;
                authViewModel = () -> DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$23$3$0(authViewModel, (MutableState)var3_5);
                string3 = invalid$iv42;
                bl2 = bl5;
                bl3 = bl4;
                AuthViewModel value$iv = authViewModel;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv4;
            }
            Function0 function03 = (Function0)object;
            AuthControlsKt.AuthPrimaryButton(string3, bl2, bl3, (Function0<Unit>)function03, $composer, 6);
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
    private static final Unit DesktopRecoveryScreen$lambda$24$0$0(AuthViewModel $viewModel, MutableState $code$delegate, String it) {
        AuthViewModel authViewModel;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        var1_1.setValue((Object)var2_2);
        authViewModel.clearError();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$24$1$0(MutableState $fieldFocused$delegate, boolean it) {
        void var1_1;
        DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$13((MutableState<Boolean>)$fieldFocused$delegate, (boolean)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$24$2$0(AuthViewModel $viewModel, MutableState $newPassword$delegate, String it) {
        AuthViewModel authViewModel;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        var1_1.setValue((Object)var2_2);
        authViewModel.clearError();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$24$3$0(AuthViewModel $viewModel, MutableState $code$delegate, MutableState $newPassword$delegate, MutableState $email$delegate) {
        if (!StringsKt.isBlank((CharSequence)DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$5((MutableState<String>)$code$delegate))) {
            if (AuthFormValidation.isValidPassword(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate))) {
                void var2_2;
                void var1_1;
                void var3_3;
                AuthViewModel authViewModel;
                authViewModel.restorePassword(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)var3_3), DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$5((MutableState<String>)var1_1), DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)var2_2));
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$24$4$0(AuthViewModel $viewModel, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate) {
        void var3_3;
        void var2_2;
        void var1_1;
        $viewModel.restorePassword(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)var1_1), DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$5((MutableState<String>)var2_2), DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)var3_3));
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=111986034, startOffset=2913, endOffset=4143)
    private static final Unit DesktopRecoveryScreen$lambda$24(AuthViewModel $viewModel, FocusRequester $focus, MutableState $fieldFocused$delegate, MutableState $code$delegate, State $state$delegate, MutableState $newPassword$delegate, MutableState $email$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        block15: {
            block14: {
                Intrinsics.checkNotNullParameter((Object)$this$AuthShell, (String)"$this$AuthShell");
                if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) break block14;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)111986034, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen.<anonymous> (DesktopRecoveryScreen.kt:68)");
                }
                v0 = "C\u00f3digo";
                v1 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$5((MutableState<String>)$code$delegate);
                $this$AuthShell = $composer;
                invalid$iv = $composer.changedInstance((Object)$viewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v1;
                    invalid$iv = v0;
                    var11_21 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopRecoveryScreen$lambda$24$0$0(com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((AuthViewModel)$viewModel, (MutableState)$code$delegate);
                    v0 = invalid$iv;
                    v1 = it$iv;
                    value$iv = var11_21;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v2 = value$iv;
                } else {
                    v2 = it$iv;
                }
                v3 = $this$cache$iv = (Function1)v2;
                v4 = null;
                v5 = false;
                v6 = null;
                v7 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading() == false;
                v8 = var1_1;
                v9 = null;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changed((Object)$fieldFocused$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var1_1 = v8;
                    var12_23 = v7;
                    var11_21 = v3;
                    it$iv = v1;
                    invalid$iv = v0;
                    var2_2 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopRecoveryScreen$lambda$24$1$0(androidx.compose.runtime.MutableState boolean ), (Ljava/lang/Boolean;)Lkotlin/Unit;)((MutableState)var2_2);
                    v0 = invalid$iv;
                    v1 = it$iv;
                    v3 = var11_21;
                    v4 = null;
                    v5 = false;
                    v6 = null;
                    v7 = var12_23;
                    v8 = var1_1;
                    v9 = null;
                    value$iv = var2_2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v10 = value$iv;
                } else {
                    v10 = it$iv;
                }
                $this$cache$iv = (Function1)v10;
                DesktopTextFieldKt.DesktopTextField(v0, (String)v1, (Function1<? super String, Unit>)v3, v4, v5, v6, v7, (FocusRequester)v8, v9, (Function1<? super Boolean, Unit>)$this$cache$iv, $composer, 6, 312);
                v11 = "Contrase\u00f1a nueva";
                v12 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate);
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)$viewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v12;
                    invalid$iv = v11;
                    var11_21 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, DesktopRecoveryScreen$lambda$24$2$0(com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel androidx.compose.runtime.MutableState java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((AuthViewModel)$viewModel, (MutableState)$newPassword$delegate);
                    v11 = invalid$iv;
                    v12 = it$iv;
                    value$iv = var11_21;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v13 = value$iv;
                } else {
                    v13 = it$iv;
                }
                v14 = $this$cache$iv = (Function1)v13;
                v15 = null;
                v16 = true;
                v17 = AuthFormValidation.INSTANCE.passwordError(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate), ((CharSequence)DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate)).length() > 0);
                v18 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading() == false;
                v19 = null;
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)$viewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var12_23 = v18;
                    var1_1 = v17;
                    var11_21 = v14;
                    it$iv = v12;
                    invalid$iv = v11;
                    var2_2 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopRecoveryScreen$lambda$24$3$0(com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((AuthViewModel)$viewModel, (MutableState)$code$delegate, (MutableState)$newPassword$delegate, (MutableState)$email$delegate);
                    v11 = invalid$iv;
                    v12 = it$iv;
                    v14 = var11_21;
                    v15 = null;
                    v16 = true;
                    v17 = var1_1;
                    v18 = var12_23;
                    v19 = null;
                    value$iv = var2_2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v20 = value$iv;
                } else {
                    v20 = it$iv;
                }
                $this$cache$iv = (Function0)v20;
                DesktopTextFieldKt.DesktopTextField(v11, (String)v12, (Function1<? super String, Unit>)v14, v15, v16, v17, v18, v19, (Function0<Unit>)$this$cache$iv, null, $composer, 24582, 648);
                AuthControlsKt.AuthError(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).getError(), $composer, 0);
                v21 = "Cambiar contrase\u00f1a";
                v22 = DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
                if (!(StringsKt.isBlank((CharSequence)DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$5((MutableState<String>)$code$delegate)) == false)) ** GOTO lbl-1000
                if (AuthFormValidation.isValidPassword(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate))) {
                    v23 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v23 = false;
                }
                $this$cache$iv = $composer;
                invalid$iv = $composer.changedInstance((Object)$viewModel);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    var11_22 = v23;
                    it$iv = v22;
                    invalid$iv = v21;
                    var0 = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, DesktopRecoveryScreen$lambda$24$4$0(com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState androidx.compose.runtime.MutableState ), ()Lkotlin/Unit;)((AuthViewModel)var0, (MutableState)$email$delegate, (MutableState)var3_3, (MutableState)$newPassword$delegate);
                    v21 = invalid$iv;
                    v22 = it$iv;
                    v23 = var11_22;
                    value$iv = var0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v24 /* !! */  = value$iv;
                } else {
                    v24 /* !! */  = it$iv;
                }
                var7_7 = (Function0)v24 /* !! */ ;
                AuthControlsKt.AuthPrimaryButton(v21, v22, v23, (Function0<Unit>)var7_7, $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block15;
            }
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRecoveryScreen$lambda$25(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopRecoveryScreenKt.DesktopRecoveryScreen($viewModel, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$DesktopRecoveryScreen$lambda$12(MutableState $fieldFocused$delegate) {
        MutableState mutableState = $fieldFocused$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ RecoveryStep access$DesktopRecoveryScreen$lambda$16(MutableState $previous$delegate) {
        MutableState mutableState = $previous$delegate;
        mutableState = (State)mutableState;
        return (RecoveryStep)((Object)mutableState.getValue());
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopRecoveryScreen$lambda$20(MutableState $notice$delegate, AuthFeedback authFeedback) {
        void var1_1;
        MutableState mutableState = $notice$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ String access$DesktopRecoveryScreen$lambda$2(MutableState $email$delegate) {
        return DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2((MutableState<String>)$email$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopRecoveryScreen$lambda$17(MutableState $previous$delegate, RecoveryStep recoveryStep) {
        void var1_1;
        MutableState mutableState = $previous$delegate;
        mutableState.setValue((Object)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[RecoveryStep.values().length];
            try {
                nArray[RecoveryStep.EMAIL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RecoveryStep.CODE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[RecoveryStep.SUCCESS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

