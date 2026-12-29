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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002"}, d2 = {"NOTICE_MS", "", "DesktopRecoveryScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "email", "", "code", "newPassword", "fieldFocused", "", "previous", "Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "notice", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;"})
@SourceDebugExtension({"SMAP\nDesktopRecoveryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,109:1\n1047#2,6:110\n1047#2,6:116\n1047#2,6:122\n1047#2,6:128\n1047#2,6:134\n1047#2,6:140\n1047#2,6:146\n1047#2,6:152\n1047#2,6:158\n1047#2,6:164\n1047#2,6:189\n1047#2,6:195\n1047#2,6:201\n1047#2,6:207\n1047#2,6:213\n1047#2,6:219\n1047#2,6:225\n1047#2,6:231\n1047#2,6:237\n85#3:170\n85#3:171\n117#3,2:172\n85#3:174\n117#3,2:175\n85#3:177\n117#3,2:178\n85#3:180\n117#3,2:181\n85#3:183\n117#3,2:184\n85#3:186\n117#3,2:187\n*S KotlinDebug\n*F\n+ 1 DesktopRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt\n*L\n20#1:110,6\n21#1:116,6\n22#1:122,6\n23#1:128,6\n25#1:134,6\n27#1:140,6\n28#1:146,6\n29#1:152,6\n30#1:158,6\n48#1:164,6\n56#1:189,6\n62#1:195,6\n63#1:201,6\n66#1:207,6\n72#1:213,6\n78#1:219,6\n83#1:225,6\n90#1:231,6\n93#1:237,6\n19#1:170\n20#1:171\n20#1:172,2\n21#1:174\n21#1:175,2\n22#1:177\n22#1:178,2\n25#1:180\n25#1:181,2\n28#1:183\n28#1:184,2\n29#1:186\n29#1:187,2\n*E\n"})
public final class DesktopRecoveryScreenKt {
    private static final long NOTICE_MS = 1000;

    /* JADX INFO: compiled from: DesktopRecoveryScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecoveryStep.values().length];
            try {
                iArr[RecoveryStep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecoveryStep.CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecoveryStep.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopRecoveryScreen$lambda$25(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopRecoveryScreen($viewModel, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final AuthUiState DesktopRecoveryScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1331712232, startOffset = 647, endOffset = 4550)
    @Composable
    public static final void DesktopRecoveryScreen(AuthViewModel viewModel, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        AuthFeedback.Working working;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1331712232);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1331712232, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen (DesktopRecoveryScreen.kt:17)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState email$delegate = (MutableState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState code$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState newPassword$delegate = (MutableState) obj3;
            boolean invalid$iv = $composer2.changed(DesktopRecoveryScreen$lambda$0(state$delegate).getRecoveryStep().ordinal());
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            FocusRequester focus = (FocusRequester) obj4;
            RecoveryStep step = DesktopRecoveryScreen$lambda$0(state$delegate).getRecoveryStep();
            boolean invalid$iv2 = $composer2.changed(step.ordinal());
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            MutableState fieldFocused$delegate = (MutableState) obj5;
            RecoveryStep recoveryStep = step;
            boolean invalid$iv3 = $composer2.changed(focus) | $composer2.changed(fieldFocused$delegate);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (Function2) new DesktopRecoveryScreenKt$DesktopRecoveryScreen$1$1(focus, fieldFocused$delegate, null);
                recoveryStep = recoveryStep;
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            EffectsKt.LaunchedEffect(recoveryStep, (Function2) obj6, $composer2, 0);
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(step, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            MutableState previous$delegate = (MutableState) obj7;
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            State state = (MutableState) obj8;
            RecoveryStep recoveryStep2 = step;
            boolean invalid$iv4 = $composer2.changed(step.ordinal());
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1(step, previous$delegate, email$delegate, state, null);
                recoveryStep2 = recoveryStep2;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv9;
            }
            EffectsKt.LaunchedEffect(recoveryStep2, (Function2) obj9, $composer2, 0);
            AuthFeedback.Working working2 = (AuthFeedback) state.getValue();
            if (working2 == null) {
                if (DesktopRecoveryScreen$lambda$0(state$delegate).isLoading()) {
                    working = step == RecoveryStep.EMAIL ? new AuthFeedback.Working("Enviando código", "Revisa tu correo en unos segundos") : new AuthFeedback.Working("Actualizando tu contraseña", "Un momento");
                } else {
                    working = null;
                }
                working2 = working;
            }
            AuthFeedback feedback = working2;
            boolean invalid$iv5 = $composer2.changed(step.ordinal()) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel))) | (($dirty & 112) == 32);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = () -> {
                    return DesktopRecoveryScreen$lambda$22$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv10;
            }
            Function0 back = (Function0) obj10;
            switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-124753337);
                    AuthShellKt.AuthShell("Recuperar contraseña", "Te enviaremos un código a tu correo", back, feedback, ComposableLambdaKt.rememberComposableLambda(-2065979383, true, (v5, v6, v7) -> {
                        return DesktopRecoveryScreen$lambda$23(r6, r7, r8, r9, r10, v5, v6, v7);
                    }, $composer2, 54), $composer2, 24630, 0);
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-124728273);
                    AuthShellKt.AuthShell("Nueva contraseña", "Escribe el código que enviamos a " + DesktopRecoveryScreen$lambda$2(email$delegate), back, feedback, ComposableLambdaKt.rememberComposableLambda(111986034, true, (v7, v8, v9) -> {
                        return DesktopRecoveryScreen$lambda$24(r6, r7, r8, r9, r10, r11, r12, v7, v8, v9);
                    }, $composer2, 54), $composer2, 24582, 0);
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(-124685962);
                    AuthFeedback.Done done = new AuthFeedback.Done("¡Contraseña actualizada!", "Ya puedes iniciar sesión con tu nueva contraseña", new AuthAction("Volver a iniciar sesión", function0));
                    ComposableSingletons$DesktopRecoveryScreenKt composableSingletons$DesktopRecoveryScreenKt = ComposableSingletons$DesktopRecoveryScreenKt.INSTANCE;
                    int i = AuthFeedback.Done.$stable;
                    AuthShellKt.AuthShell("Contraseña actualizada", "Ya puedes iniciar sesión con tu nueva contraseña", function0, done, ComposableSingletons$DesktopRecoveryScreenKt.lambda$1450749457, $composer2, 24630 | (896 & ($dirty << 3)), 0);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(-124752947);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopRecoveryScreen$lambda$25(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DesktopRecoveryScreen$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DesktopRecoveryScreen$lambda$5(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DesktopRecoveryScreen$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final void DesktopRecoveryScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final RecoveryStep DesktopRecoveryScreen$lambda$16(MutableState<RecoveryStep> mutableState) {
        return (RecoveryStep) ((State) mutableState).getValue();
    }

    private static final AuthFeedback DesktopRecoveryScreen$lambda$19(MutableState<AuthFeedback> mutableState) {
        return (AuthFeedback) ((State) mutableState).getValue();
    }

    private static final Unit DesktopRecoveryScreen$lambda$22$0(RecoveryStep $step, AuthViewModel $viewModel, Function0 $onBack) {
        if ($step == RecoveryStep.CODE) {
            $viewModel.resetRecovery();
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2065979383, startOffset = 2148, endOffset = 2794)
    @Composable
    private static final Unit DesktopRecoveryScreen$lambda$23(AuthViewModel $viewModel, FocusRequester $focus, MutableState $fieldFocused$delegate, MutableState $email$delegate, State $state$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$AuthShell, "$this$AuthShell");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2065979383, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen.<anonymous> (DesktopRecoveryScreen.kt:53)");
            }
            String strDesktopRecoveryScreen$lambda$2 = DesktopRecoveryScreen$lambda$2($email$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return DesktopRecoveryScreen$lambda$23$0$0(r0, r1, v2);
                };
                strDesktopRecoveryScreen$lambda$2 = strDesktopRecoveryScreen$lambda$2;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            Modifier modifier = null;
            String str = null;
            String str2 = null;
            boolean z = !DesktopRecoveryScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester = $focus;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                String str3 = strDesktopRecoveryScreen$lambda$2;
                Object value$iv2 = () -> {
                    return DesktopRecoveryScreen$lambda$23$1$0(r0, r1);
                };
                strDesktopRecoveryScreen$lambda$2 = str3;
                function1 = function1;
                modifier = null;
                str = null;
                str2 = null;
                z = z;
                focusRequester = focusRequester;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function0 = (Function0) obj2;
            boolean invalid$iv3 = $composer.changed($fieldFocused$delegate);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                String str4 = strDesktopRecoveryScreen$lambda$2;
                Object value$iv3 = (v1) -> {
                    return DesktopRecoveryScreen$lambda$23$2$0(r0, v1);
                };
                strDesktopRecoveryScreen$lambda$2 = str4;
                function1 = function1;
                modifier = null;
                str = null;
                str2 = null;
                z = z;
                focusRequester = focusRequester;
                function0 = function0;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            DesktopEmailFieldKt.DesktopEmailField(strDesktopRecoveryScreen$lambda$2, function1, modifier, str, str2, z, focusRequester, function0, (Function1) obj3, $composer, 0, 28);
            AuthControlsKt.AuthError(DesktopRecoveryScreen$lambda$0($state$delegate).getError(), $composer, 0);
            String str5 = "Enviar código";
            boolean zIsLoading = DesktopRecoveryScreen$lambda$0($state$delegate).isLoading();
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            boolean zIsValidEmail = AuthFormValidation.isValidEmail(DesktopRecoveryScreen$lambda$2($email$delegate));
            boolean invalid$iv4 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = () -> {
                    return DesktopRecoveryScreen$lambda$23$3$0(r0, r1);
                };
                str5 = "Enviar código";
                zIsLoading = zIsLoading;
                zIsValidEmail = zIsValidEmail;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            AuthControlsKt.AuthPrimaryButton(str5, zIsLoading, zIsValidEmail, (Function0) obj4, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$23$1$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
        if (AuthFormValidation.isValidEmail(DesktopRecoveryScreen$lambda$2($email$delegate))) {
            $viewModel.requestPasswordCode(DesktopRecoveryScreen$lambda$2($email$delegate));
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$23$2$0(MutableState $fieldFocused$delegate, boolean it) {
        DesktopRecoveryScreen$lambda$13($fieldFocused$delegate, it);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$23$3$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        $viewModel.requestPasswordCode(DesktopRecoveryScreen$lambda$2($email$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0249  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 111986034, startOffset = 2913, endOffset = 4143)
    @Composable
    private static final Unit DesktopRecoveryScreen$lambda$24(AuthViewModel $viewModel, FocusRequester $focus, MutableState $fieldFocused$delegate, MutableState $code$delegate, State $state$delegate, MutableState $newPassword$delegate, MutableState $email$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z;
        Object obj5;
        Intrinsics.checkNotNullParameter($this$AuthShell, "$this$AuthShell");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(111986034, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreen.<anonymous> (DesktopRecoveryScreen.kt:68)");
            }
            String str = "Código";
            String strDesktopRecoveryScreen$lambda$5 = DesktopRecoveryScreen$lambda$5($code$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return DesktopRecoveryScreen$lambda$24$0$0(r0, r1, v2);
                };
                str = "Código";
                strDesktopRecoveryScreen$lambda$5 = strDesktopRecoveryScreen$lambda$5;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            Modifier modifier = null;
            boolean z2 = false;
            String str2 = null;
            boolean z3 = !DesktopRecoveryScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester = $focus;
            Function0 function0 = null;
            boolean invalid$iv2 = $composer.changed($fieldFocused$delegate);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                String str3 = str;
                Object value$iv2 = (v1) -> {
                    return DesktopRecoveryScreen$lambda$24$1$0(r0, v1);
                };
                str = str3;
                strDesktopRecoveryScreen$lambda$5 = strDesktopRecoveryScreen$lambda$5;
                function1 = function1;
                modifier = null;
                z2 = false;
                str2 = null;
                z3 = z3;
                focusRequester = focusRequester;
                function0 = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            DesktopTextFieldKt.DesktopTextField(str, strDesktopRecoveryScreen$lambda$5, function1, modifier, z2, str2, z3, focusRequester, function0, (Function1) obj2, $composer, 6, 312);
            String str4 = "Contraseña nueva";
            String strDesktopRecoveryScreen$lambda$8 = DesktopRecoveryScreen$lambda$8($newPassword$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v2) -> {
                    return DesktopRecoveryScreen$lambda$24$2$0(r0, r1, v2);
                };
                str4 = "Contraseña nueva";
                strDesktopRecoveryScreen$lambda$8 = strDesktopRecoveryScreen$lambda$8;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function2 = (Function1) obj3;
            Modifier modifier2 = null;
            boolean z4 = true;
            String strPasswordError = AuthFormValidation.INSTANCE.passwordError(DesktopRecoveryScreen$lambda$8($newPassword$delegate), DesktopRecoveryScreen$lambda$8($newPassword$delegate).length() > 0);
            boolean z5 = !DesktopRecoveryScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester2 = null;
            boolean invalid$iv4 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                String str5 = str4;
                Object value$iv4 = () -> {
                    return DesktopRecoveryScreen$lambda$24$3$0(r0, r1, r2, r3);
                };
                str4 = str5;
                strDesktopRecoveryScreen$lambda$8 = strDesktopRecoveryScreen$lambda$8;
                function2 = function2;
                modifier2 = null;
                z4 = true;
                strPasswordError = strPasswordError;
                z5 = z5;
                focusRequester2 = null;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            DesktopTextFieldKt.DesktopTextField(str4, strDesktopRecoveryScreen$lambda$8, function2, modifier2, z4, strPasswordError, z5, focusRequester2, (Function0) obj4, null, $composer, 24582, 648);
            AuthControlsKt.AuthError(DesktopRecoveryScreen$lambda$0($state$delegate).getError(), $composer, 0);
            String str6 = "Cambiar contraseña";
            boolean zIsLoading = DesktopRecoveryScreen$lambda$0($state$delegate).isLoading();
            if (!StringsKt.isBlank(DesktopRecoveryScreen$lambda$5($code$delegate))) {
                AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
                if (AuthFormValidation.isValidPassword(DesktopRecoveryScreen$lambda$8($newPassword$delegate))) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return DesktopRecoveryScreen$lambda$24$4$0(r0, r1, r2, r3);
                };
                str6 = "Cambiar contraseña";
                zIsLoading = zIsLoading;
                z = z;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            AuthControlsKt.AuthPrimaryButton(str6, zIsLoading, z, (Function0) obj5, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$24$1$0(MutableState $fieldFocused$delegate, boolean it) {
        DesktopRecoveryScreen$lambda$13($fieldFocused$delegate, it);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$24$3$0(AuthViewModel $viewModel, MutableState $code$delegate, MutableState $newPassword$delegate, MutableState $email$delegate) {
        if (!StringsKt.isBlank(DesktopRecoveryScreen$lambda$5($code$delegate))) {
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            if (AuthFormValidation.isValidPassword(DesktopRecoveryScreen$lambda$8($newPassword$delegate))) {
                $viewModel.restorePassword(DesktopRecoveryScreen$lambda$2($email$delegate), DesktopRecoveryScreen$lambda$5($code$delegate), DesktopRecoveryScreen$lambda$8($newPassword$delegate));
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$24$4$0(AuthViewModel $viewModel, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate) {
        $viewModel.restorePassword(DesktopRecoveryScreen$lambda$2($email$delegate), DesktopRecoveryScreen$lambda$5($code$delegate), DesktopRecoveryScreen$lambda$8($newPassword$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$23$0$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$24$0$0(AuthViewModel $viewModel, MutableState $code$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $code$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRecoveryScreen$lambda$24$2$0(AuthViewModel $viewModel, MutableState $newPassword$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $newPassword$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ RecoveryStep access$DesktopRecoveryScreen$lambda$16(MutableState $previous$delegate) {
        return (RecoveryStep) ((State) $previous$delegate).getValue();
    }
}
