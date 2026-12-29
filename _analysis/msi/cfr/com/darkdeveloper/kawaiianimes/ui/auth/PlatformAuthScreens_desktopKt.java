/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001aQ\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0011\u001a5\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2={"LoginScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToRegister", "Lkotlin/Function0;", "onNavigateToRecovery", "onLoginSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RegisterScreen", "onNavigateToLogin", "onRegisterSuccess", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PasswordRecoveryScreen", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
public final class PlatformAuthScreens_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1925374745, startOffset=111, endOffset=391)
    public static final void LoginScreen(AuthViewModel viewModel, Function0<Unit> onNavigateToRegister, Function0<Unit> onNavigateToRecovery, Function0<Unit> onLoginSuccess, Function0<Unit> onBack, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onNavigateToRegister, (String)"onNavigateToRegister");
        Intrinsics.checkNotNullParameter(onNavigateToRecovery, (String)"onNavigateToRecovery");
        Intrinsics.checkNotNullParameter(onLoginSuccess, (String)"onLoginSuccess");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-1925374745);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onNavigateToRegister) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onNavigateToRecovery) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onLoginSuccess) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1925374745, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.LoginScreen (PlatformAuthScreens.desktop.kt:11)");
            }
            DesktopLoginScreenKt.DesktopLoginScreen(viewModel, onNavigateToRegister, onNavigateToRecovery, onLoginSuccess, onBack, $composer, AuthViewModel.$stable | 0xE & $dirty | 0x70 & $dirty | 0x380 & $dirty | 0x1C00 & $dirty | 0xE000 & $dirty);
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
            AuthViewModel authViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformAuthScreens_desktopKt.LoginScreen$lambda$0(authViewModel, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, onBack, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-929311119, startOffset=412, endOffset=638)
    public static final void RegisterScreen(AuthViewModel viewModel, Function0<Unit> onNavigateToLogin, Function0<Unit> onRegisterSuccess, Function0<Unit> onBack, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onNavigateToLogin, (String)"onNavigateToLogin");
        Intrinsics.checkNotNullParameter(onRegisterSuccess, (String)"onRegisterSuccess");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-929311119);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onNavigateToLogin) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onRegisterSuccess) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-929311119, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.RegisterScreen (PlatformAuthScreens.desktop.kt:19)");
            }
            DesktopRegisterScreenKt.DesktopRegisterScreen(viewModel, onNavigateToLogin, onRegisterSuccess, onBack, $composer, AuthViewModel.$stable | 0xE & $dirty | 0x70 & $dirty | 0x380 & $dirty | 0x1C00 & $dirty);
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
            AuthViewModel authViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformAuthScreens_desktopKt.RegisterScreen$lambda$0(authViewModel, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-996484538, startOffset=659, endOffset=785)
    public static final void PasswordRecoveryScreen(AuthViewModel viewModel, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-996484538);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-996484538, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.PasswordRecoveryScreen (PlatformAuthScreens.desktop.kt:25)");
            }
            DesktopRecoveryScreenKt.DesktopRecoveryScreen(viewModel, onBack, $composer, AuthViewModel.$stable | 0xE & $dirty | 0x70 & $dirty);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformAuthScreens_desktopKt.PasswordRecoveryScreen$lambda$0(authViewModel, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LoginScreen$lambda$0(AuthViewModel $viewModel, Function0 $onNavigateToRegister, Function0 $onNavigateToRecovery, Function0 $onLoginSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformAuthScreens_desktopKt.LoginScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onBack, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RegisterScreen$lambda$0(AuthViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onRegisterSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformAuthScreens_desktopKt.RegisterScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PasswordRecoveryScreen$lambda$0(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        PlatformAuthScreens_desktopKt.PasswordRecoveryScreen($viewModel, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

