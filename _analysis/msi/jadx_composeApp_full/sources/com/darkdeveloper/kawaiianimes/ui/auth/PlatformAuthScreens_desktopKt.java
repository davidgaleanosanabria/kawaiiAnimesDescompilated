package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformAuthScreens.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PlatformAuthScreens_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001aQ\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0011\u001a5\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"LoginScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToRegister", "Lkotlin/Function0;", "onNavigateToRecovery", "onLoginSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RegisterScreen", "onNavigateToLogin", "onRegisterSuccess", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PasswordRecoveryScreen", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
public final class PlatformAuthScreens_desktopKt {
    private static final Unit LoginScreen$lambda$0(AuthViewModel $viewModel, Function0 $onNavigateToRegister, Function0 $onNavigateToRecovery, Function0 $onLoginSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        LoginScreen($viewModel, $onNavigateToRegister, $onNavigateToRecovery, $onLoginSuccess, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RegisterScreen$lambda$0(AuthViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onRegisterSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        RegisterScreen($viewModel, $onNavigateToLogin, $onRegisterSuccess, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PasswordRecoveryScreen$lambda$0(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        PasswordRecoveryScreen($viewModel, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1925374745, startOffset = 111, endOffset = 391)
    @Composable
    public static final void LoginScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToRegister");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToRecovery");
        Intrinsics.checkNotNullParameter(function2, "onLoginSuccess");
        Intrinsics.checkNotNullParameter(function3, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1925374745);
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
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1925374745, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.LoginScreen (PlatformAuthScreens.desktop.kt:11)");
            }
            DesktopLoginScreenKt.DesktopLoginScreen(viewModel, function0, function1, function2, function3, $composer2, AuthViewModel.$stable | (14 & $dirty) | (112 & $dirty) | (896 & $dirty) | (7168 & $dirty) | (57344 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return LoginScreen$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -929311119, startOffset = 412, endOffset = 638)
    @Composable
    public static final void RegisterScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToLogin");
        Intrinsics.checkNotNullParameter(function1, "onRegisterSuccess");
        Intrinsics.checkNotNullParameter(function2, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-929311119);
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
                ComposerKt.traceEventStart(-929311119, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.RegisterScreen (PlatformAuthScreens.desktop.kt:19)");
            }
            DesktopRegisterScreenKt.DesktopRegisterScreen(viewModel, function0, function1, function2, $composer2, AuthViewModel.$stable | (14 & $dirty) | (112 & $dirty) | (896 & $dirty) | (7168 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return RegisterScreen$lambda$0(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -996484538, startOffset = 659, endOffset = 785)
    @Composable
    public static final void PasswordRecoveryScreen(AuthViewModel viewModel, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-996484538);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-996484538, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PasswordRecoveryScreen (PlatformAuthScreens.desktop.kt:25)");
            }
            DesktopRecoveryScreenKt.DesktopRecoveryScreen(viewModel, function0, $composer2, AuthViewModel.$stable | (14 & $dirty) | (112 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PasswordRecoveryScreen$lambda$0(r1, r2, r3, v3, v4);
            });
        }
    }
}
