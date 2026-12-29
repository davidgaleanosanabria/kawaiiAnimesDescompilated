package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardDismissKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: RegisterScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/RegisterScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"SharedRegisterScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToLogin", "Lkotlin/Function0;", "onRegisterSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "name", "", "email", "password", "passwordVisible", "", "validationRequested"})
@SourceDebugExtension({"SMAP\nRegisterScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/RegisterScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,284:1\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,6:316\n1047#2,6:322\n1047#2,6:344\n1047#2,6:419\n1047#2,6:425\n1047#2,6:432\n1047#2,6:438\n1047#2,6:445\n1047#2,6:451\n1047#2,6:459\n75#3:315\n85#4:328\n85#4:329\n117#4,2:330\n85#4:332\n117#4,2:333\n85#4:335\n117#4,2:336\n85#4:338\n117#4,2:339\n85#4:341\n117#4,2:342\n142#5:350\n142#5:351\n142#5:383\n142#5:384\n142#5:417\n142#5:418\n142#5:431\n142#5:444\n142#5:457\n142#5:458\n142#5:465\n142#5:466\n142#5:467\n142#5:472\n70#6:352\n68#6,8:353\n77#6:476\n81#7,6:361\n88#7,6:376\n81#7,6:395\n88#7,6:410\n96#7:470\n96#7:475\n402#8,9:367\n411#8:382\n402#8,9:401\n411#8:416\n412#8,2:468\n412#8,2:473\n87#9:385\n84#9,9:386\n94#9:471\n*S KotlinDebug\n*F\n+ 1 RegisterScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/RegisterScreenKt\n*L\n77#1:285,6\n78#1:291,6\n79#1:297,6\n80#1:303,6\n81#1:309,6\n87#1:316,6\n95#1:322,6\n205#1:344,6\n158#1:419,6\n167#1:425,6\n176#1:432,6\n188#1:438,6\n197#1:445,6\n219#1:451,6\n232#1:459,6\n82#1:315\n76#1:328\n77#1:329\n77#1:330,2\n78#1:332\n78#1:333,2\n79#1:335\n79#1:336,2\n80#1:338\n80#1:339,2\n81#1:341\n81#1:342,2\n244#1:350\n246#1:351\n131#1:383\n132#1:384\n145#1:417\n153#1:418\n171#1:431\n192#1:444\n223#1:457\n227#1:458\n233#1:465\n235#1:466\n256#1:467\n273#1:472\n109#1:352\n109#1:353,8\n109#1:476\n109#1:361,6\n109#1:376,6\n127#1:395,6\n127#1:410,6\n127#1:470\n109#1:475\n109#1:367,9\n109#1:382\n127#1:401,9\n127#1:416\n127#1:468,2\n109#1:473,2\n127#1:385\n127#1:386,9\n127#1:471\n*E\n"})
public final class RegisterScreenKt {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 803427791, startOffset = 3184, endOffset = 11586)
    @Composable
    private static void SharedRegisterScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToLogin");
        Intrinsics.checkNotNullParameter(function1, "onRegisterSuccess");
        Intrinsics.checkNotNullParameter(function2, "onBack");
        Composer $composer2 = $composer.startRestartGroup(803427791);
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
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803427791, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen (RegisterScreen.kt:74)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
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
            MutableState passwordVisible$delegate = (MutableState) obj4;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            MutableState validationRequested$delegate = (MutableState) obj5;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String nameError = AuthFormValidation.nameError(SharedRegisterScreen$lambda$2(name$delegate), SharedRegisterScreen$lambda$14(validationRequested$delegate));
            String emailError = AuthFormValidation.INSTANCE.emailError(SharedRegisterScreen$lambda$5(email$delegate), SharedRegisterScreen$lambda$14(validationRequested$delegate));
            String passwordError = AuthFormValidation.INSTANCE.passwordError(SharedRegisterScreen$lambda$8(password$delegate), SharedRegisterScreen$lambda$14(validationRequested$delegate));
            boolean isFormValid = AuthFormValidation.INSTANCE.isRegisterValid(SharedRegisterScreen$lambda$2(name$delegate), SharedRegisterScreen$lambda$5(email$delegate), SharedRegisterScreen$lambda$8(password$delegate));
            boolean invalid$iv = $composer2.changedInstance(focusManager) | $composer2.changed(isFormValid) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = () -> {
                    return SharedRegisterScreen$lambda$16$0(r0, r1, r2, r3, r4, r5, r6);
                };
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            Function0 submitRegistration = (Function0) obj6;
            AuthNavEvent navTarget = SharedRegisterScreen$lambda$0(uiState$delegate).getNavigationTarget();
            boolean invalid$iv2 = $composer2.changedInstance(navTarget) | (($dirty & 896) == 256) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (Function2) new RegisterScreenKt$SharedRegisterScreen$1$1(navTarget, function1, viewModel, null);
                navTarget = navTarget;
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            EffectsKt.LaunchedEffect(navTarget, (Function2) obj7, $composer2, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(-1867210082, true, (v13, v14, v15) -> {
                return SharedRegisterScreen$lambda$18(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, v13, v14, v15);
            }, $composer2, 54), $composer2, 806879232, 191);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedRegisterScreen$lambda$19(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final AuthUiState SharedRegisterScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    private static final String SharedRegisterScreen$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SharedRegisterScreen$lambda$5(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SharedRegisterScreen$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean SharedRegisterScreen$lambda$11(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SharedRegisterScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean SharedRegisterScreen$lambda$14(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SharedRegisterScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.TRUE;
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1867210082, startOffset = 4676, endOffset = 11584)
    @Composable
    private static final Unit SharedRegisterScreen$lambda$18(Function0 $onBack, AuthViewModel $viewModel, String $nameError, FocusManager $focusManager, String $emailError, String $passwordError, Function0 $submitRegistration, Function0 $onNavigateToLogin, MutableState $name$delegate, MutableState $email$delegate, MutableState $password$delegate, MutableState $passwordVisible$delegate, State $uiState$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1867210082, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen.<anonymous> (RegisterScreen.kt:108)");
            }
            Modifier modifier$iv = KeyboardDismissKt.dismissKeyboardOnTapOutside(WindowInsetsPadding_skikoKt.imePadding(WindowInsetsPadding_skikoKt.navigationBarsPadding(PaddingKt.padding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), padding))), $composer, 0);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$SharedRegisterScreen_u24lambda_u2418_u240 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(PaddingKt.padding-VpY3zN4$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, null, false, $composer, 6, 7), Dp.constructor-impl(32.0f), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(24.0f), 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Crear Cuenta", (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineLarge(), 0L, TextUnitKt.getSp(32), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer, 6, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Únete a la comunidad", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyLarge(), $composer, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer, 6);
            String strSharedRegisterScreen$lambda$2 = SharedRegisterScreen$lambda$2($name$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return SharedRegisterScreen$lambda$18$0$0$0$0(r0, r1, v2);
                };
                strSharedRegisterScreen$lambda$2 = strSharedRegisterScreen$lambda$2;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            String str = "Nombre";
            Modifier modifier = null;
            String str2 = $nameError;
            ComposableSingletons$RegisterScreenKt composableSingletons$RegisterScreenKt = ComposableSingletons$RegisterScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function2 = ComposableSingletons$RegisterScreenKt.f19lambda$1884712307;
            Function2 function3 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getNext-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            boolean invalid$iv2 = $composer.changedInstance($focusManager);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                String str3 = strSharedRegisterScreen$lambda$2;
                Object value$iv2 = (v1) -> {
                    return SharedRegisterScreen$lambda$18$0$0$1$0(r0, v1);
                };
                strSharedRegisterScreen$lambda$2 = str3;
                function1 = function1;
                str = "Nombre";
                modifier = null;
                str2 = str2;
                function2 = function2;
                function3 = null;
                visualTransformation = null;
                keyboardOptions = keyboardOptions;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            LoginScreenKt.AuthTextField(strSharedRegisterScreen$lambda$2, function1, str, modifier, str2, function2, function3, visualTransformation, keyboardOptions, new KeyboardActions((Function1) null, (Function1) null, (Function1) obj2, (Function1) null, (Function1) null, (Function1) null, 59, (DefaultConstructorMarker) null), $composer, 100860288, 200);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            String strSharedRegisterScreen$lambda$5 = SharedRegisterScreen$lambda$5($email$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v2) -> {
                    return SharedRegisterScreen$lambda$18$0$0$2$0(r0, r1, v2);
                };
                strSharedRegisterScreen$lambda$5 = strSharedRegisterScreen$lambda$5;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function4 = (Function1) obj3;
            String str4 = "Email";
            Modifier modifier2 = null;
            String str5 = $emailError;
            ComposableSingletons$RegisterScreenKt composableSingletons$RegisterScreenKt2 = ComposableSingletons$RegisterScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function5 = ComposableSingletons$RegisterScreenKt.lambda$1445163702;
            Function2 function6 = null;
            VisualTransformation visualTransformation2 = null;
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getEmail-PjHm6EE(), ImeAction.Companion.getNext-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv4 = $composer.changedInstance($focusManager);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                String str6 = strSharedRegisterScreen$lambda$5;
                Object value$iv4 = (v1) -> {
                    return SharedRegisterScreen$lambda$18$0$0$3$0(r0, v1);
                };
                strSharedRegisterScreen$lambda$5 = str6;
                function4 = function4;
                str4 = "Email";
                modifier2 = null;
                str5 = str5;
                function5 = function5;
                function6 = null;
                visualTransformation2 = null;
                keyboardOptions2 = keyboardOptions2;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            LoginScreenKt.AuthTextField(strSharedRegisterScreen$lambda$5, function4, str4, modifier2, str5, function5, function6, visualTransformation2, keyboardOptions2, new KeyboardActions((Function1) null, (Function1) null, (Function1) obj4, (Function1) null, (Function1) null, (Function1) null, 59, (DefaultConstructorMarker) null), $composer, 100860288, 200);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            String strSharedRegisterScreen$lambda$8 = SharedRegisterScreen$lambda$8($password$delegate);
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (v2) -> {
                    return SharedRegisterScreen$lambda$18$0$0$4$0(r0, r1, v2);
                };
                strSharedRegisterScreen$lambda$8 = strSharedRegisterScreen$lambda$8;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            Function1 function7 = (Function1) obj5;
            String str7 = "Contraseña (mínimo 7 caracteres)";
            Modifier modifier3 = null;
            String str8 = $passwordError;
            ComposableSingletons$RegisterScreenKt composableSingletons$RegisterScreenKt3 = ComposableSingletons$RegisterScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function8 = ComposableSingletons$RegisterScreenKt.f20lambda$1843122347;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1740645354, true, (v1, v2) -> {
                return SharedRegisterScreen$lambda$18$0$0$5(r8, v1, v2);
            }, $composer, 54);
            VisualTransformation none = SharedRegisterScreen$lambda$11($passwordVisible$delegate) ? VisualTransformation.Companion.getNone() : new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv6 = $composer.changed($submitRegistration);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                String str9 = strSharedRegisterScreen$lambda$8;
                Object value$iv6 = (v1) -> {
                    return SharedRegisterScreen$lambda$18$0$0$6$0(r0, v1);
                };
                strSharedRegisterScreen$lambda$8 = str9;
                function7 = function7;
                str7 = "Contraseña (mínimo 7 caracteres)";
                modifier3 = null;
                str8 = str8;
                function8 = function8;
                function2RememberComposableLambda = function2RememberComposableLambda;
                none = none;
                keyboardOptions3 = keyboardOptions3;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            LoginScreenKt.AuthTextField(strSharedRegisterScreen$lambda$8, function7, str7, modifier3, str8, function8, function2RememberComposableLambda, none, keyboardOptions3, new KeyboardActions((Function1) obj6, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62, (DefaultConstructorMarker) null), $composer, 102433152, 8);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $composer, 6);
            String error = SharedRegisterScreen$lambda$0($uiState$delegate).getError();
            if (error == null) {
                $composer.startReplaceGroup(-1483361577);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1483361576);
                LoginScreenKt.AuthServerError(error, null, $composer, 0, 2);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            boolean invalid$iv7 = $composer.changed($submitRegistration);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = () -> {
                    return SharedRegisterScreen$lambda$18$0$0$8$0(r0);
                };
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            ButtonKt.Button((Function0) obj7, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f)), !SharedRegisterScreen$lambda$0($uiState$delegate).isLoading(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, $composer, 24624, 8), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-337680334, true, (v1, v2, v3) -> {
                return SharedRegisterScreen$lambda$18$0$0$9(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306416, 480);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            ComposableSingletons$RegisterScreenKt composableSingletons$RegisterScreenKt4 = ComposableSingletons$RegisterScreenKt.INSTANCE;
            ButtonKt.TextButton($onNavigateToLogin, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RegisterScreenKt.lambda$1249079109, $composer, 805306368, 510);
            $composer.endNode();
            Modifier modifier4 = PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding($this$SharedRegisterScreen_u24lambda_u2418_u240.align(Modifier.Companion, Alignment.Companion.getTopStart())), Dp.constructor-impl(8.0f));
            ComposableSingletons$RegisterScreenKt composableSingletons$RegisterScreenKt5 = ComposableSingletons$RegisterScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, modifier4, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$RegisterScreenKt.f21lambda$1751178630, $composer, 1572864, 60);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$1$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$3$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1740645354, startOffset = 8314, endOffset = 8813)
    @Composable
    private static final Unit SharedRegisterScreen$lambda$18$0$0$5(MutableState $passwordVisible$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1740645354, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RegisterScreen.kt:204)");
            }
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedRegisterScreen$lambda$18$0$0$5$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            IconButtonKt.IconButton((Function0) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1309248308, true, (v1, v2) -> {
                return SharedRegisterScreen$lambda$18$0$0$5$1(r8, v1, v2);
            }, $composer, 54), $composer, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1309248308, startOffset = 8401, endOffset = 8791)
    @Composable
    private static final Unit SharedRegisterScreen$lambda$18$0$0$5$1(MutableState $passwordVisible$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1309248308, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RegisterScreen.kt:205)");
            }
            IconKt.Icon-ww6aTOc(SharedRegisterScreen$lambda$11($passwordVisible$delegate) ? VisibilityOffKt.getVisibilityOff(Icons.Filled.INSTANCE) : VisibilityKt.getVisibility(Icons.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_toggle_password(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$6$0(Function0 $submitRegistration, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $submitRegistration.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$8$0(Function0 $submitRegistration) {
        $submitRegistration.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -337680334, startOffset = 10069, endOffset = 10635)
    @Composable
    private static final Unit SharedRegisterScreen$lambda$18$0$0$9(State $uiState$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-337680334, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RegisterScreen.kt:241)");
            }
            if (SharedRegisterScreen$lambda$0($uiState$delegate).isLoading()) {
                $composer.startReplaceGroup(-1021370322);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.Companion.getBlack-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1021109023);
                TextKt.Text-Nvy7gAk("Crear Cuenta", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$16$0(FocusManager $focusManager, boolean $isFormValid, AuthViewModel $viewModel, MutableState $validationRequested$delegate, MutableState $name$delegate, MutableState $email$delegate, MutableState $password$delegate) {
        $validationRequested$delegate.setValue(Boolean.TRUE);
        FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
        if ($isFormValid) {
            $viewModel.register(SharedRegisterScreen$lambda$2($name$delegate), SharedRegisterScreen$lambda$5($email$delegate), SharedRegisterScreen$lambda$8($password$delegate));
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$0$0(AuthViewModel $viewModel, MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$2$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(StringsKt.trim(it).toString());
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$4$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$18$0$0$5$0$0(MutableState $passwordVisible$delegate) {
        $passwordVisible$delegate.setValue(Boolean.valueOf(!SharedRegisterScreen$lambda$11($passwordVisible$delegate)));
        return Unit.INSTANCE;
    }

    private static final Unit SharedRegisterScreen$lambda$19(AuthViewModel $viewModel, Function0 $onNavigateToLogin, Function0 $onRegisterSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Intrinsics.checkNotNullParameter($onNavigateToLogin, "onNavigateToLogin");
        Intrinsics.checkNotNullParameter($onRegisterSuccess, "onRegisterSuccess");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(803427791);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changedInstance($onNavigateToLogin) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i |= composerStartRestartGroup.changedInstance($onRegisterSuccess) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i |= composerStartRestartGroup.changedInstance($onBack) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i & 1171) != 1170, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803427791, i, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedRegisterScreen (RegisterScreen.kt:74)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                obj = mutableStateMutableStateOf$default;
            } else {
                obj = objRememberedValue;
            }
            MutableState mutableState = (MutableState) obj;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj2 = mutableStateMutableStateOf$default2;
            } else {
                obj2 = objRememberedValue2;
            }
            MutableState mutableState2 = (MutableState) obj2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                obj3 = mutableStateMutableStateOf$default3;
            } else {
                obj3 = objRememberedValue3;
            }
            MutableState mutableState3 = (MutableState) obj3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                obj4 = mutableStateMutableStateOf$default4;
            } else {
                obj4 = objRememberedValue4;
            }
            MutableState mutableState4 = (MutableState) obj4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                obj5 = mutableStateMutableStateOf$default5;
            } else {
                obj5 = objRememberedValue5;
            }
            MutableState mutableState5 = (MutableState) obj5;
            FocusManager focusManager = (FocusManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFocusManager());
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String strNameError = AuthFormValidation.nameError(SharedRegisterScreen$lambda$2(mutableState), SharedRegisterScreen$lambda$14(mutableState5));
            String strEmailError = AuthFormValidation.INSTANCE.emailError(SharedRegisterScreen$lambda$5(mutableState2), SharedRegisterScreen$lambda$14(mutableState5));
            String strPasswordError = AuthFormValidation.INSTANCE.passwordError(SharedRegisterScreen$lambda$8(mutableState3), SharedRegisterScreen$lambda$14(mutableState5));
            boolean zIsRegisterValid = AuthFormValidation.INSTANCE.isRegisterValid(SharedRegisterScreen$lambda$2(mutableState), SharedRegisterScreen$lambda$5(mutableState2), SharedRegisterScreen$lambda$8(mutableState3));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(zIsRegisterValid) | ((i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel)));
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.Companion.getEmpty()) {
                Function0 function0 = () -> {
                    return SharedRegisterScreen$lambda$16$0(r0, r1, r2, r3, r4, r5, r6);
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                obj6 = function0;
            } else {
                obj6 = objRememberedValue6;
            }
            Function0 function1 = (Function0) obj6;
            AuthNavEvent navigationTarget = SharedRegisterScreen$lambda$0(stateCollectAsStateWithLifecycle).getNavigationTarget();
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(navigationTarget) | ((i & 896) == 256) | ((i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel)));
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                RegisterScreenKt$SharedRegisterScreen$1$1 registerScreenKt$SharedRegisterScreen$1$1 = new RegisterScreenKt$SharedRegisterScreen$1$1(navigationTarget, $onRegisterSuccess, $viewModel, null);
                navigationTarget = navigationTarget;
                composerStartRestartGroup.updateRememberedValue(registerScreenKt$SharedRegisterScreen$1$1);
                obj7 = registerScreenKt$SharedRegisterScreen$1$1;
            } else {
                obj7 = objRememberedValue7;
            }
            EffectsKt.LaunchedEffect(navigationTarget, (Function2) obj7, composerStartRestartGroup, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(-1867210082, true, (v13, v14, v15) -> {
                return SharedRegisterScreen$lambda$18(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, v13, v14, v15);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879232, 191);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedRegisterScreen$lambda$19(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }
}
