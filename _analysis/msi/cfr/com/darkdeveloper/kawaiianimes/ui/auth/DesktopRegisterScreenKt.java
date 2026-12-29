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
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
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
import com.darkdeveloper.kawaiianimes.ui.auth.AuthControlsKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFormValidation;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthNavEvent;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthShellKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailFieldKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.PasswordStrengthMeterKt;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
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
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r\u00b2\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2={"DesktopRegisterScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToLogin", "Lkotlin/Function0;", "onRegisterSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "name", "", "email", "password", "validated", "", "nameFocused", "arrived"})
@SourceDebugExtension(value={"SMAP\nDesktopRegisterScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,93:1\n1047#2,6:94\n1047#2,6:100\n1047#2,6:106\n1047#2,6:112\n1047#2,6:118\n1047#2,6:124\n1047#2,6:130\n1047#2,6:136\n1047#2,6:142\n1047#2,6:167\n1047#2,6:173\n1047#2,6:179\n1047#2,6:185\n1047#2,6:191\n1047#2,6:197\n1047#2,6:203\n1047#2,6:209\n85#3:148\n85#3:149\n117#3,2:150\n85#3:152\n117#3,2:153\n85#3:155\n117#3,2:156\n85#3:158\n117#3,2:159\n85#3:161\n117#3,2:162\n85#3:164\n117#3,2:165\n*S KotlinDebug\n*F\n+ 1 DesktopRegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt\n*L\n23#1:94,6\n24#1:100,6\n25#1:106,6\n26#1:112,6\n27#1:118,6\n28#1:124,6\n36#1:130,6\n37#1:136,6\n38#1:142,6\n55#1:167,6\n62#1:173,6\n63#1:179,6\n67#1:185,6\n73#1:191,6\n78#1:197,6\n85#1:203,6\n89#1:209,6\n22#1:148\n23#1:149\n23#1:150,2\n24#1:152\n24#1:153,2\n25#1:155\n25#1:156,2\n26#1:158\n26#1:159,2\n28#1:161\n28#1:162,2\n37#1:164\n37#1:165,2\n*E\n"})
public final class DesktopRegisterScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-907994304, startOffset=610, endOffset=3492)
    public static final void DesktopRegisterScreen(AuthViewModel viewModel, Function0<Unit> onNavigateToLogin, Function0<Unit> onRegisterSuccess, Function0<Unit> onBack, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onNavigateToLogin, (String)"onNavigateToLogin");
        Intrinsics.checkNotNullParameter(onRegisterSuccess, (String)"onRegisterSuccess");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-907994304);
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
            Object object;
            Object object2;
            MutableState mutableState;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            MutableState value$iv;
            MutableState mutableState2;
            Object object8;
            MutableState value$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-907994304, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreen (DesktopRegisterScreen.kt:20)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object8 = value$iv2;
            } else {
                object8 = it$iv;
            }
            MutableState name$delegate = mutableState2 = (MutableState)object8;
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object7 = value$iv;
            } else {
                object7 = it$iv2;
            }
            $this$cache$iv = (MutableState)object7;
            MutableState email$delegate = $this$cache$iv;
            Composer $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv3;
            }
            $this$cache$iv2 = (MutableState)object6;
            MutableState password$delegate = $this$cache$iv2;
            Composer $this$cache$iv4 = $composer;
            Object it$iv4 = $this$cache$iv4.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv4;
            }
            $this$cache$iv3 = (MutableState)object5;
            MutableState validated$delegate = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            it$iv4 = $this$cache$iv5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv2 = new FocusRequester();
                $this$cache$iv5.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv4;
            }
            $this$cache$iv4 = (FocusRequester)object4;
            FocusRequester nameFocus = $this$cache$iv4;
            Composer $this$cache$iv6 = $composer;
            Object it$iv5 = $this$cache$iv6.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv5;
            }
            $this$cache$iv5 = (MutableState)object3;
            MutableState nameFocused$delegate = $this$cache$iv5;
            boolean valid = AuthFormValidation.INSTANCE.isRegisterValid(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2((MutableState<String>)name$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$5((MutableState<String>)email$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8((MutableState<String>)password$delegate));
            Object object9 = Unit.INSTANCE;
            Composer $this$cache$iv7 = $composer;
            it$iv3 = $this$cache$iv7.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                it$iv5 = object9;
                object9 = it$iv5;
                value$iv2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(nameFocus, (MutableState<Boolean>)nameFocused$delegate, null){
                    private int label;
                    private /* synthetic */ FocusRequester $nameFocus;
                    private /* synthetic */ MutableState<Boolean> $nameFocused$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$nameFocus = var1_1;
                        this.$nameFocused$delegate = var2_2;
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
                                if (AutoFocusKt.requestWhenReady(this.$nameFocus, (Function0<Boolean>)((Function0)() -> DesktopRegisterScreen.1.1.invokeSuspend$lambda$0(this.$nameFocused$delegate)), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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

                    private static final boolean invokeSuspend$lambda$0(MutableState $nameFocused$delegate) {
                        return DesktopRegisterScreenKt.access$DesktopRegisterScreen$lambda$15($nameFocused$delegate);
                    }
                };
                $this$cache$iv7.updateRememberedValue((Object)value$iv2);
                mutableState = value$iv2;
            } else {
                mutableState = value$iv2;
            }
            value$iv2 = (Function2)mutableState;
            EffectsKt.LaunchedEffect((Object)object9, (Function2)value$iv2, (Composer)$composer, (int)6);
            $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv6;
            }
            $this$cache$iv7 = (MutableState)object2;
            MutableState arrived$delegate = $this$cache$iv7;
            AuthNavEvent authNavEvent = DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)state$delegate).getNavigationTarget();
            $this$cache$iv7 = $composer;
            boolean invalid$iv = $composer.changed((Object)state$delegate) | ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            it$iv6 = $this$cache$iv7.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                authNavEvent = invalid$iv = authNavEvent;
                Function2 value$iv5 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onRegisterSuccess, viewModel, (State<AuthUiState>)state$delegate, (MutableState<Boolean>)arrived$delegate, null){
                    private int label;
                    private /* synthetic */ Function0<Unit> $onRegisterSuccess;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<Boolean> $arrived$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onRegisterSuccess = var1_1;
                        this.$viewModel = var2_2;
                        this.$state$delegate = var3_3;
                        this.$arrived$delegate = $arrived$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (Intrinsics.areEqual((Object)DesktopRegisterScreenKt.access$DesktopRegisterScreen$lambda$0(this.$state$delegate).getNavigationTarget(), (Object)AuthNavEvent.RegisterSuccess.INSTANCE)) {
                            DesktopRegisterScreenKt.access$DesktopRegisterScreen$lambda$20(this.$arrived$delegate, true);
                            this.$onRegisterSuccess.invoke();
                            this.$viewModel.consumeNavigation();
                        }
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
                $this$cache$iv7.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv6;
            }
            $this$cache$iv7 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)authNavEvent, (Function2)$this$cache$iv7, (Composer)$composer, (int)0);
            MutableState mutableState3 = arrived$delegate;
            mutableState3 = (State)mutableState3;
            AuthFeedback feedback = (Boolean)mutableState3.getValue() != false ? (AuthFeedback)new AuthFeedback.Done("\u00a1Cuenta creada!", "Bienvenido, " + ((Object)StringsKt.trim((CharSequence)DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2((MutableState<String>)name$delegate))).toString(), null, 4) : (DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)state$delegate).isLoading() ? (AuthFeedback)new AuthFeedback.Working("Creando tu cuenta", "Configurando tu perfil") : null);
            AuthShellKt.AuthShell("Crea tu cuenta", "Guarda tus favoritos y retoma donde lo dejaste", onBack, feedback, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-653955095, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$22(viewModel, nameFocus, valid, state$delegate, onNavigateToLogin, name$delegate, validated$delegate, email$delegate, password$delegate, nameFocused$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x380 & $dirty >> 3, 0);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$23(authViewModel, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final AuthUiState DesktopRegisterScreen$lambda$0(State<AuthUiState> $state$delegate) {
        State<AuthUiState> state2 = $state$delegate;
        return (AuthUiState)state2.getValue();
    }

    private static final String DesktopRegisterScreen$lambda$2(MutableState<String> $name$delegate) {
        State state2 = (State)$name$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$3(MutableState<String> $name$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopRegisterScreen$lambda$5(MutableState<String> $email$delegate) {
        State state2 = (State)$email$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$6(MutableState<String> $email$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopRegisterScreen$lambda$8(MutableState<String> $password$delegate) {
        State state2 = (State)$password$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$9(MutableState<String> $password$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopRegisterScreen$lambda$11(MutableState<Boolean> $validated$delegate) {
        State state2 = (State)$validated$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$12(MutableState<Boolean> $validated$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = Boolean.TRUE;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopRegisterScreen$lambda$15(MutableState<Boolean> $nameFocused$delegate) {
        State state2 = (State)$nameFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$16(MutableState<Boolean> $nameFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState<Boolean> validated$delegate, State<AuthUiState> state$delegate, MutableState<String> name$delegate, MutableState<String> email$delegate, MutableState<String> password$delegate) {
        void var3_5;
        boolean bl;
        boolean bl2 = true;
        MutableState<Boolean> mutableState = validated$delegate;
        Boolean bl3 = Boolean.TRUE;
        mutableState.setValue((Object)bl3);
        if (bl && !DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)var3_5).isLoading()) {
            void var1_1;
            var1_1.register(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2(name$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$5(email$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8(password$delegate));
        }
    }

    private static final boolean DesktopRegisterScreen$lambda$19(MutableState<Boolean> $arrived$delegate) {
        State state2 = (State)$arrived$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopRegisterScreen$lambda$20(MutableState<Boolean> $arrived$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRegisterScreen$lambda$22$0$0(AuthViewModel $viewModel, MutableState $name$delegate, String it) {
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
    private static final Unit DesktopRegisterScreen$lambda$22$2$0(MutableState $nameFocused$delegate, boolean it) {
        void var1_1;
        MutableState mutableState = $nameFocused$delegate;
        Boolean bl = (boolean)var1_1;
        mutableState.setValue((Object)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRegisterScreen$lambda$22$3$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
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
    private static final Unit DesktopRegisterScreen$lambda$22$5$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-653955095, startOffset=2082, endOffset=3490)
    private static final Unit DesktopRegisterScreen$lambda$22(AuthViewModel $viewModel, FocusRequester $nameFocus, boolean $valid, State $state$delegate, Function0 $onNavigateToLogin, MutableState $name$delegate, MutableState $validated$delegate, MutableState $email$delegate, MutableState $password$delegate, MutableState $nameFocused$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AuthShell, (String)"$this$AuthShell");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Function0 function0;
            String string2;
            KFunction kFunction;
            void var1_1;
            Object object8;
            Function1 function1;
            Function1 $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-653955095, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreen.<anonymous> (DesktopRegisterScreen.kt:51)");
            }
            String string3 = "Nombre de usuario";
            Object object9 = DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2((MutableState<String>)$name$delegate);
            $this$AuthShell = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object9;
                String invalid$iv2 = string3;
                function1 = arg_0 -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$22$0$0($viewModel, $name$delegate, arg_0);
                string3 = invalid$iv2;
                object9 = it$iv;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object8 = value$iv;
            } else {
                object8 = it$iv;
            }
            Function1 function12 = $this$cache$iv = (Function1)object8;
            Object v4 = null;
            boolean bl = false;
            String string4 = AuthFormValidation.nameError(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2((MutableState<String>)$name$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$11((MutableState<Boolean>)$validated$delegate));
            boolean bl2 = !DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            void v8 = var1_1;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                kFunction = v8;
                boolean bl3 = bl2;
                string2 = string4;
                function1 = function12;
                it$iv = object9;
                String invalid$iv32 = string3;
                function0 = (KFunction)new Function0<Unit>($valid, $viewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$name$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<String> $name$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<String> $password$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$valid = var1_1;
                        this.$viewModel = var2_2;
                        this.$validated$delegate = var3_3;
                        this.$state$delegate = $state$delegate;
                        this.$name$delegate = $name$delegate;
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopRegisterScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopRegisterScreenKt.access$DesktopRegisterScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$name$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string3 = invalid$iv32;
                object9 = it$iv;
                function12 = function1;
                v4 = null;
                bl = false;
                string4 = string2;
                bl2 = bl3;
                v8 = kFunction;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object7 = value$iv;
            } else {
                object7 = it$iv;
            }
            $this$cache$iv = (KFunction)object7;
            Function0 function02 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function0 = function02;
                kFunction = v8;
                boolean bl4 = bl2;
                string2 = string4;
                function1 = function12;
                it$iv = object9;
                String value$iv = string3;
                Function1 function13 = arg_0 -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$22$2$0($nameFocused$delegate, arg_0);
                string3 = value$iv;
                object9 = it$iv;
                function12 = function1;
                v4 = null;
                bl = false;
                string4 = string2;
                bl2 = bl4;
                v8 = kFunction;
                function02 = function0;
                value$iv = function13;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv;
            }
            $this$cache$iv = (Function1)object6;
            DesktopTextFieldKt.DesktopTextField(string3, (String)object9, (Function1<? super String, Unit>)function12, v4, bl, string4, bl2, (FocusRequester)v8, (Function0<Unit>)function02, (Function1<? super Boolean, Unit>)$this$cache$iv, $composer, 817889286, 24);
            String string5 = DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$5((MutableState<String>)$email$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv4 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                string5 = invalid$iv4 = string5;
                Function1 value$iv = arg_0 -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$22$3$0($viewModel, $email$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            Object object10 = $this$cache$iv = (Function1)object5;
            Object v15 = null;
            Object v16 = null;
            String string6 = AuthFormValidation.INSTANCE.emailError(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$5((MutableState<String>)$email$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$11((MutableState<Boolean>)$validated$delegate));
            boolean bl5 = !DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            Object v19 = null;
            $this$cache$iv = $composer;
            invalid$iv5 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv5 || it$iv == Composer.Companion.getEmpty()) {
                boolean bl6 = bl5;
                String string7 = string6;
                it$iv = object10;
                String invalid$iv5 = string5;
                kFunction = (KFunction)new Function0<Unit>($valid, $viewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$name$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<String> $name$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<String> $password$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$valid = var1_1;
                        this.$viewModel = var2_2;
                        this.$validated$delegate = var3_3;
                        this.$state$delegate = $state$delegate;
                        this.$name$delegate = $name$delegate;
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopRegisterScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopRegisterScreenKt.access$DesktopRegisterScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$name$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string5 = invalid$iv5;
                object10 = it$iv;
                v15 = null;
                v16 = null;
                string6 = string7;
                bl5 = bl6;
                v19 = null;
                KFunction value$iv = kFunction;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (KFunction)object4;
            DesktopEmailFieldKt.DesktopEmailField(string5, (Function1<? super String, Unit>)object10, v15, v16, string6, bl5, v19, (Function0<Unit>)((Function0)$this$cache$iv), null, $composer, 0, 332);
            String string8 = "Contrase\u00f1a";
            Object object11 = DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8((MutableState<String>)$password$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv62 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv62 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object11;
                String invalid$iv62 = string8;
                function1 = arg_0 -> DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$22$5$0($viewModel, $password$delegate, arg_0);
                string8 = invalid$iv62;
                object11 = it$iv;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            Function1 function14 = $this$cache$iv = (Function1)object3;
            Object v25 = null;
            boolean bl7 = true;
            String string9 = AuthFormValidation.INSTANCE.passwordError(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8((MutableState<String>)$password$delegate), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$11((MutableState<Boolean>)$validated$delegate));
            boolean bl8 = !DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            Object v29 = null;
            $this$cache$iv = $composer;
            boolean invalid$iv72 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv72 || it$iv == Composer.Companion.getEmpty()) {
                boolean bl9 = bl8;
                String string10 = string9;
                function1 = function14;
                it$iv = object11;
                String invalid$iv72 = string8;
                function0 = (KFunction)new Function0<Unit>($valid, $viewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$name$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<String> $name$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<String> $password$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$valid = var1_1;
                        this.$viewModel = var2_2;
                        this.$validated$delegate = var3_3;
                        this.$state$delegate = $state$delegate;
                        this.$name$delegate = $name$delegate;
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopRegisterScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopRegisterScreenKt.access$DesktopRegisterScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$name$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string8 = invalid$iv72;
                object11 = it$iv;
                function14 = function1;
                v25 = null;
                bl7 = true;
                string9 = string10;
                bl8 = bl9;
                v29 = null;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (KFunction)object2;
            DesktopTextFieldKt.DesktopTextField(string8, (String)object11, (Function1<? super String, Unit>)function14, v25, bl7, string9, bl8, v29, (Function0<Unit>)((Function0)$this$cache$iv), null, $composer, 24582, 648);
            PasswordStrengthMeterKt.PasswordStrengthMeter(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8((MutableState<String>)$password$delegate), null, $composer, 0, 2);
            AuthControlsKt.AuthError(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate).getError(), $composer, 0);
            String string11 = "Crear cuenta";
            boolean bl10 = DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            boolean bl11 = true;
            $this$cache$iv = $composer;
            boolean invalid$iv82 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv82 || it$iv == Composer.Companion.getEmpty()) {
                void var3_7;
                AuthViewModel authViewModel;
                void var2_6;
                boolean it$iv2 = bl10;
                String invalid$iv82 = string11;
                authViewModel = (KFunction)new Function0<Unit>((boolean)var2_6, authViewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)var3_7, (MutableState<String>)$name$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<String> $name$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<String> $password$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$valid = var1_1;
                        this.$viewModel = var2_2;
                        this.$validated$delegate = var3_3;
                        this.$state$delegate = $state$delegate;
                        this.$name$delegate = $name$delegate;
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopRegisterScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopRegisterScreenKt.access$DesktopRegisterScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$name$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string11 = invalid$iv82;
                bl10 = it$iv2;
                bl11 = true;
                AuthViewModel value$iv = authViewModel;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            KFunction kFunction2 = (KFunction)object;
            AuthControlsKt.AuthPrimaryButton(string11, bl10, bl11, (Function0<Unit>)((Function0)kFunction2), $composer, 390);
            AuthControlsKt.AuthLink("\u00bfYa tienes cuenta?", "Iniciar sesi\u00f3n", (Function0<Unit>)$onNavigateToLogin, $composer, 54);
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
    private static final Unit DesktopRegisterScreen$lambda$23(AuthViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onRegisterSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopRegisterScreenKt.DesktopRegisterScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$DesktopRegisterScreen$lambda$15(MutableState $nameFocused$delegate) {
        MutableState mutableState = $nameFocused$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ AuthUiState access$DesktopRegisterScreen$lambda$0(State $state$delegate) {
        return DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)$state$delegate);
    }

    public static final /* synthetic */ void access$DesktopRegisterScreen$lambda$20(MutableState $arrived$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $arrived$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopRegisterScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState validated$delegate, State state$delegate, MutableState name$delegate, MutableState email$delegate, MutableState password$delegate) {
        void var3_5;
        void var2_2;
        MutableState mutableState = password$delegate;
        MutableState mutableState2 = email$delegate;
        MutableState mutableState3 = name$delegate;
        boolean bl = valid;
        boolean bl2 = true;
        void var2_4 = var2_2;
        Boolean bl3 = Boolean.TRUE;
        var2_4.setValue((Object)bl3);
        if (bl && !DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0((State<AuthUiState>)var3_5).isLoading()) {
            void var1_1;
            var1_1.register(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$2((MutableState<String>)mutableState3), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$5((MutableState<String>)mutableState2), DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$8((MutableState<String>)mutableState));
        }
    }
}

