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
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopRegisterScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"DesktopRegisterScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToLogin", "Lkotlin/Function0;", "onRegisterSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "name", "", "email", "password", "validated", "", "nameFocused", "arrived"})
@SourceDebugExtension({"SMAP\nDesktopRegisterScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,93:1\n1047#2,6:94\n1047#2,6:100\n1047#2,6:106\n1047#2,6:112\n1047#2,6:118\n1047#2,6:124\n1047#2,6:130\n1047#2,6:136\n1047#2,6:142\n1047#2,6:167\n1047#2,6:173\n1047#2,6:179\n1047#2,6:185\n1047#2,6:191\n1047#2,6:197\n1047#2,6:203\n1047#2,6:209\n85#3:148\n85#3:149\n117#3,2:150\n85#3:152\n117#3,2:153\n85#3:155\n117#3,2:156\n85#3:158\n117#3,2:159\n85#3:161\n117#3,2:162\n85#3:164\n117#3,2:165\n*S KotlinDebug\n*F\n+ 1 DesktopRegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt\n*L\n23#1:94,6\n24#1:100,6\n25#1:106,6\n26#1:112,6\n27#1:118,6\n28#1:124,6\n36#1:130,6\n37#1:136,6\n38#1:142,6\n55#1:167,6\n62#1:173,6\n63#1:179,6\n67#1:185,6\n73#1:191,6\n78#1:197,6\n85#1:203,6\n89#1:209,6\n22#1:148\n23#1:149\n23#1:150,2\n24#1:152\n24#1:153,2\n25#1:155\n25#1:156,2\n26#1:158\n26#1:159,2\n28#1:161\n28#1:162,2\n37#1:164\n37#1:165,2\n*E\n"})
public final class DesktopRegisterScreenKt {
    private static final Unit DesktopRegisterScreen$lambda$23(AuthViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onRegisterSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        DesktopRegisterScreen($viewModel, $onNavigateToLogin, $onRegisterSuccess, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthUiState DesktopRegisterScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -907994304, startOffset = 610, endOffset = 3492)
    @Composable
    public static final void DesktopRegisterScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        AuthFeedback.Working working;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToLogin");
        Intrinsics.checkNotNullParameter(function1, "onRegisterSuccess");
        Intrinsics.checkNotNullParameter(function2, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-907994304);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-907994304, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreen (DesktopRegisterScreen.kt:20)");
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
            MutableState name$delegate = (MutableState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState email$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState password$delegate = (MutableState) obj3;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            MutableState validated$delegate = (MutableState) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            FocusRequester nameFocus = (FocusRequester) obj5;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            MutableState nameFocused$delegate = (MutableState) obj6;
            boolean valid = AuthFormValidation.INSTANCE.isRegisterValid(DesktopRegisterScreen$lambda$2(name$delegate), DesktopRegisterScreen$lambda$5(email$delegate), DesktopRegisterScreen$lambda$8(password$delegate));
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv7 = (Function2) new DesktopRegisterScreenKt$DesktopRegisterScreen$1$1(nameFocus, nameFocused$delegate, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = objRememberedValue;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj7, $composer2, 6);
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv7;
            }
            State state = (MutableState) obj8;
            AuthNavEvent navigationTarget = DesktopRegisterScreen$lambda$0(state$delegate).getNavigationTarget();
            boolean invalid$iv = $composer2.changed(state$delegate) | (($dirty & 896) == 256) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (Function2) new DesktopRegisterScreenKt$DesktopRegisterScreen$2$1(function1, viewModel, state$delegate, state, null);
                navigationTarget = navigationTarget;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            EffectsKt.LaunchedEffect(navigationTarget, (Function2) obj9, $composer2, 0);
            if (((Boolean) state.getValue()).booleanValue()) {
                working = new AuthFeedback.Done("¡Cuenta creada!", "Bienvenido, " + StringsKt.trim(DesktopRegisterScreen$lambda$2(name$delegate)).toString(), null, 4);
            } else {
                working = DesktopRegisterScreen$lambda$0(state$delegate).isLoading() ? new AuthFeedback.Working("Creando tu cuenta", "Configurando tu perfil") : null;
            }
            AuthFeedback feedback = working;
            AuthShellKt.AuthShell("Crea tu cuenta", "Guarda tus favoritos y retoma donde lo dejaste", function2, feedback, ComposableLambdaKt.rememberComposableLambda(-653955095, true, (v10, v11, v12) -> {
                return DesktopRegisterScreen$lambda$22(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, v10, v11, v12);
            }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 3)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DesktopRegisterScreen$lambda$23(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final String DesktopRegisterScreen$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DesktopRegisterScreen$lambda$5(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DesktopRegisterScreen$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean DesktopRegisterScreen$lambda$11(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DesktopRegisterScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.TRUE;
        mutableState.setValue(value$iv);
    }

    private static final void DesktopRegisterScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void DesktopRegisterScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -653955095, startOffset = 2082, endOffset = 3490)
    @Composable
    private static final Unit DesktopRegisterScreen$lambda$22(AuthViewModel $viewModel, FocusRequester $nameFocus, boolean $valid, State $state$delegate, Function0 $onNavigateToLogin, MutableState $name$delegate, MutableState $validated$delegate, MutableState $email$delegate, MutableState $password$delegate, MutableState $nameFocused$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Intrinsics.checkNotNullParameter($this$AuthShell, "$this$AuthShell");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-653955095, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreen.<anonymous> (DesktopRegisterScreen.kt:51)");
            }
            String str = "Nombre de usuario";
            String strDesktopRegisterScreen$lambda$2 = DesktopRegisterScreen$lambda$2($name$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return DesktopRegisterScreen$lambda$22$0$0(r0, r1, v2);
                };
                str = "Nombre de usuario";
                strDesktopRegisterScreen$lambda$2 = strDesktopRegisterScreen$lambda$2;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            Modifier modifier = null;
            boolean z = false;
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String strNameError = AuthFormValidation.nameError(DesktopRegisterScreen$lambda$2($name$delegate), DesktopRegisterScreen$lambda$11($validated$delegate));
            boolean z2 = !DesktopRegisterScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester = $nameFocus;
            boolean invalid$iv2 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                String str2 = str;
                Object value$iv2 = (KFunction) new DesktopRegisterScreenKt$DesktopRegisterScreen$3$2$1($valid, $viewModel, $validated$delegate, $state$delegate, $name$delegate, $email$delegate, $password$delegate);
                str = str2;
                strDesktopRegisterScreen$lambda$2 = strDesktopRegisterScreen$lambda$2;
                function1 = function1;
                modifier = null;
                z = false;
                strNameError = strNameError;
                z2 = z2;
                focusRequester = focusRequester;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function0 = (KFunction) obj2;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                String str3 = str;
                Object value$iv3 = (v1) -> {
                    return DesktopRegisterScreen$lambda$22$2$0(r0, v1);
                };
                str = str3;
                strDesktopRegisterScreen$lambda$2 = strDesktopRegisterScreen$lambda$2;
                function1 = function1;
                modifier = null;
                z = false;
                strNameError = strNameError;
                z2 = z2;
                focusRequester = focusRequester;
                function0 = function0;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            DesktopTextFieldKt.DesktopTextField(str, strDesktopRegisterScreen$lambda$2, function1, modifier, z, strNameError, z2, focusRequester, function0, (Function1) obj3, $composer, 817889286, 24);
            String strDesktopRegisterScreen$lambda$5 = DesktopRegisterScreen$lambda$5($email$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v2) -> {
                    return DesktopRegisterScreen$lambda$22$3$0(r0, r1, v2);
                };
                strDesktopRegisterScreen$lambda$5 = strDesktopRegisterScreen$lambda$5;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Function1 function2 = (Function1) obj4;
            Modifier modifier2 = null;
            String str4 = null;
            String strEmailError = AuthFormValidation.INSTANCE.emailError(DesktopRegisterScreen$lambda$5($email$delegate), DesktopRegisterScreen$lambda$11($validated$delegate));
            boolean z3 = !DesktopRegisterScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester2 = null;
            boolean invalid$iv4 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                String str5 = strDesktopRegisterScreen$lambda$5;
                Object value$iv5 = (KFunction) new DesktopRegisterScreenKt$DesktopRegisterScreen$3$5$1($valid, $viewModel, $validated$delegate, $state$delegate, $name$delegate, $email$delegate, $password$delegate);
                strDesktopRegisterScreen$lambda$5 = str5;
                function2 = function2;
                modifier2 = null;
                str4 = null;
                strEmailError = strEmailError;
                z3 = z3;
                focusRequester2 = null;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            DesktopEmailFieldKt.DesktopEmailField(strDesktopRegisterScreen$lambda$5, function2, modifier2, str4, strEmailError, z3, focusRequester2, (KFunction) obj5, null, $composer, 0, 332);
            String str6 = "Contraseña";
            String strDesktopRegisterScreen$lambda$8 = DesktopRegisterScreen$lambda$8($password$delegate);
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (v2) -> {
                    return DesktopRegisterScreen$lambda$22$5$0(r0, r1, v2);
                };
                str6 = "Contraseña";
                strDesktopRegisterScreen$lambda$8 = strDesktopRegisterScreen$lambda$8;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            Function1 function3 = (Function1) obj6;
            Modifier modifier3 = null;
            boolean z4 = true;
            String strPasswordError = AuthFormValidation.INSTANCE.passwordError(DesktopRegisterScreen$lambda$8($password$delegate), DesktopRegisterScreen$lambda$11($validated$delegate));
            boolean z5 = !DesktopRegisterScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester3 = null;
            boolean invalid$iv6 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                String str7 = str6;
                Object value$iv7 = (KFunction) new DesktopRegisterScreenKt$DesktopRegisterScreen$3$7$1($valid, $viewModel, $validated$delegate, $state$delegate, $name$delegate, $email$delegate, $password$delegate);
                str6 = str7;
                strDesktopRegisterScreen$lambda$8 = strDesktopRegisterScreen$lambda$8;
                function3 = function3;
                modifier3 = null;
                z4 = true;
                strPasswordError = strPasswordError;
                z5 = z5;
                focusRequester3 = null;
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            DesktopTextFieldKt.DesktopTextField(str6, strDesktopRegisterScreen$lambda$8, function3, modifier3, z4, strPasswordError, z5, focusRequester3, (KFunction) obj7, null, $composer, 24582, 648);
            PasswordStrengthMeterKt.PasswordStrengthMeter(DesktopRegisterScreen$lambda$8($password$delegate), null, $composer, 0, 2);
            AuthControlsKt.AuthError(DesktopRegisterScreen$lambda$0($state$delegate).getError(), $composer, 0);
            String str8 = "Crear cuenta";
            boolean zIsLoading = DesktopRegisterScreen$lambda$0($state$delegate).isLoading();
            boolean z6 = true;
            boolean invalid$iv7 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (KFunction) new DesktopRegisterScreenKt$DesktopRegisterScreen$3$8$1($valid, $viewModel, $validated$delegate, $state$delegate, $name$delegate, $email$delegate, $password$delegate);
                str8 = "Crear cuenta";
                zIsLoading = zIsLoading;
                z6 = true;
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv8;
            }
            AuthControlsKt.AuthPrimaryButton(str8, zIsLoading, z6, (KFunction) obj8, $composer, 390);
            AuthControlsKt.AuthLink("¿Ya tienes cuenta?", "Iniciar sesión", $onNavigateToLogin, $composer, 54);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final void DesktopRegisterScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState<Boolean> mutableState, State<AuthUiState> state, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        mutableState.setValue(Boolean.TRUE);
        if (!valid || DesktopRegisterScreen$lambda$0(state).isLoading()) {
            return;
        }
        $viewModel.register(DesktopRegisterScreen$lambda$2(mutableState2), DesktopRegisterScreen$lambda$5(mutableState3), DesktopRegisterScreen$lambda$8(mutableState4));
    }

    private static final Unit DesktopRegisterScreen$lambda$22$0$0(AuthViewModel $viewModel, MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRegisterScreen$lambda$22$2$0(MutableState $nameFocused$delegate, boolean it) {
        $nameFocused$delegate.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRegisterScreen$lambda$22$3$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopRegisterScreen$lambda$22$5$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$DesktopRegisterScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState validated$delegate, State state$delegate, MutableState name$delegate, MutableState email$delegate, MutableState password$delegate) {
        validated$delegate.setValue(Boolean.TRUE);
        if (!valid || DesktopRegisterScreen$lambda$0(state$delegate).isLoading()) {
            return;
        }
        $viewModel.register(DesktopRegisterScreen$lambda$2(name$delegate), DesktopRegisterScreen$lambda$5(email$delegate), DesktopRegisterScreen$lambda$8(password$delegate));
    }
}
