package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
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
import androidx.compose.material.icons.filled.CheckCircleKt;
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
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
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
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: PasswordRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001aY\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0015\u001a}\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\r2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"SharedPasswordRecoveryScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EmailStep", "email", "", "onEmailChange", "Lkotlin/Function1;", "isLoading", "", "onSubmit", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "CodeStep", "code", "onCodeChange", "newPassword", "onPasswordChange", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "SuccessStep", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;"})
@SourceDebugExtension({"SMAP\nPasswordRecoveryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,377:1\n1047#2,6:378\n1047#2,6:384\n1047#2,6:390\n1047#2,6:396\n1047#2,6:403\n1047#2,6:411\n1047#2,6:422\n1047#2,6:429\n1047#2,6:486\n1047#2,6:492\n1047#2,6:498\n1047#2,6:504\n1047#2,6:510\n1047#2,6:589\n75#3:402\n142#4:409\n142#4:410\n142#4:417\n142#4:418\n142#4:419\n142#4:420\n142#4:421\n142#4:428\n142#4:435\n142#4:436\n142#4:437\n142#4:438\n142#4:439\n142#4:440\n142#4:441\n142#4:442\n142#4:443\n142#4:551\n142#4:552\n142#4:595\n142#4:600\n142#4:601\n85#5:444\n85#5:445\n117#5,2:446\n85#5:448\n117#5,2:449\n85#5:451\n117#5,2:452\n87#6:454\n84#6,9:455\n94#6:519\n87#6:553\n84#6,9:554\n94#6:588\n81#7,6:464\n88#7,6:479\n96#7:518\n81#7,6:529\n88#7,6:544\n81#7,6:563\n88#7,6:578\n96#7:587\n96#7:598\n402#8,9:470\n411#8:485\n412#8,2:516\n402#8,9:535\n411#8:550\n402#8,9:569\n411#8,3:584\n412#8,2:596\n70#9:520\n68#9,8:521\n77#9:599\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt\n*L\n77#1:378,6\n78#1:384,6\n79#1:390,6\n80#1:396,6\n83#1:403,6\n227#1:411,6\n293#1:422,6\n310#1:429,6\n141#1:486,6\n143#1:492,6\n150#1:498,6\n152#1:504,6\n154#1:510,6\n166#1:589,6\n81#1:402\n206#1:409\n215#1:410\n234#1:417\n238#1:418\n240#1:419\n275#1:420\n284#1:421\n297#1:428\n317#1:435\n321#1:436\n323#1:437\n343#1:438\n346#1:439\n354#1:440\n363#1:441\n367#1:442\n368#1:443\n126#1:551\n127#1:552\n176#1:595\n247#1:600\n330#1:601\n76#1:444\n77#1:445\n77#1:446,2\n78#1:448\n78#1:449,2\n79#1:451\n79#1:452,2\n134#1:454\n134#1:455,9\n134#1:519\n122#1:553\n122#1:554,9\n122#1:588\n134#1:464,6\n134#1:479,6\n134#1:518\n106#1:529,6\n106#1:544,6\n122#1:563,6\n122#1:578,6\n122#1:587\n106#1:598\n134#1:470,9\n134#1:485\n134#1:516,2\n106#1:535,9\n106#1:550\n122#1:569,9\n122#1:584,3\n106#1:596,2\n106#1:520\n106#1:521,8\n106#1:599\n*E\n"})
public final class PasswordRecoveryScreenKt {

    /* JADX INFO: compiled from: PasswordRecoveryScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt$WhenMappings.class */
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

    private static final Unit EmailStep$lambda$2(String $email, Function1 $onEmailChange, boolean $isLoading, Function0 $onSubmit, FocusManager $focusManager, int $$changed, Composer $composer, int $force) {
        EmailStep($email, $onEmailChange, $isLoading, $onSubmit, $focusManager, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CodeStep$lambda$3(String $email, String $code, Function1 $onCodeChange, String $newPassword, Function1 $onPasswordChange, boolean $isLoading, Function0 $onSubmit, FocusManager $focusManager, int $$changed, Composer $composer, int $force) {
        CodeStep($email, $code, $onCodeChange, $newPassword, $onPasswordChange, $isLoading, $onSubmit, $focusManager, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SuccessStep$lambda$0(Function0 $onBack, int $$changed, Composer $composer, int $force) {
        SuccessStep($onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 510470221, startOffset = 3214, endOffset = 7544)
    @Composable
    private static void SharedPasswordRecoveryScreen(AuthViewModel viewModel, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(510470221);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510470221, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen (PasswordRecoveryScreen.kt:74)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            MutableState email$delegate = (MutableState) obj;
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            MutableState code$delegate = (MutableState) obj2;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv2;
            }
            MutableState newPassword$delegate = (MutableState) obj3;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new SnackbarHostState();
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv3;
            }
            SnackbarHostState snackbarHostState = (SnackbarHostState) obj4;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            String error = SharedPasswordRecoveryScreen$lambda$0(uiState$delegate).getError();
            boolean invalid$iv = $composer2.changed(uiState$delegate) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function2) new PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1(uiState$delegate, snackbarHostState, viewModel, null);
                error = error;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv4;
            }
            EffectsKt.LaunchedEffect(error, (Function2) obj5, $composer2, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-133763949, true, (v1, v2) -> {
                return SharedPasswordRecoveryScreen$lambda$12(r5, v1, v2);
            }, $composer2, 54), (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(818623644, true, (v7, v8, v9) -> {
                return SharedPasswordRecoveryScreen$lambda$13(r11, r12, r13, r14, r15, r16, r17, v7, v8, v9);
            }, $composer2, 54), $composer2, 806882304, 183);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return SharedPasswordRecoveryScreen$lambda$14(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthUiState SharedPasswordRecoveryScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    private static final String SharedPasswordRecoveryScreen$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SharedPasswordRecoveryScreen$lambda$5(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SharedPasswordRecoveryScreen$lambda$8(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -133763949, startOffset = 3837, endOffset = 4223)
    @Composable
    private static final Unit SharedPasswordRecoveryScreen$lambda$12(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-133763949, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous> (PasswordRecoveryScreen.kt:91)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_skikoKt.navigationBarsPadding(Modifier.Companion);
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            SnackbarHostKt.SnackbarHost($snackbarHostState, modifierNavigationBarsPadding, ComposableSingletons$PasswordRecoveryScreenKt.f12lambda$1919853280, $composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 818623644, startOffset = 4331, endOffset = 7542)
    @Composable
    private static final Unit SharedPasswordRecoveryScreen$lambda$13(State $uiState$delegate, AuthViewModel $viewModel, Function0 $onBack, FocusManager $focusManager, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(818623644, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous> (PasswordRecoveryScreen.kt:105)");
            }
            Modifier modifier$iv = WindowInsetsPadding_skikoKt.navigationBarsPadding(PaddingKt.padding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279045389L)), Color.box-impl(ColorKt.Color(4279894016L)), Color.box-impl(ColorKt.Color(4279045389L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), padding));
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
            BoxScope $this$SharedPasswordRecoveryScreen_u24lambda_u2413_u240 = BoxScopeInstance.INSTANCE;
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
            AnimatedContentKt.AnimatedContent(SharedPasswordRecoveryScreen$lambda$0($uiState$delegate).getRecoveryStep(), (Modifier) null, (Function1) null, (Alignment) null, "recovery_step", (Function1) null, ComposableLambdaKt.rememberComposableLambda(475422470, true, (v7, v8, v9, v10) -> {
                return SharedPasswordRecoveryScreen$lambda$13$0$0$0(r8, r9, r10, r11, r12, r13, r14, v7, v8, v9, v10);
            }, $composer, 54), $composer, 1597440, 46);
            $composer.endNode();
            boolean invalid$iv = $composer.changed($uiState$delegate) | $composer.changedInstance($viewModel) | $composer.changed($onBack);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedPasswordRecoveryScreen$lambda$13$0$1$0(r0, r1, r2);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding($this$SharedPasswordRecoveryScreen_u24lambda_u2413_u240.align(Modifier.Companion, Alignment.Companion.getTopStart())), Dp.constructor-impl(8.0f));
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            IconButtonKt.IconButton((Function0) obj, modifier, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$PasswordRecoveryScreenKt.lambda$1086849656, $composer, 1572864, 60);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 475422470, startOffset = 5355, endOffset = 6749)
    @Composable
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0(AuthViewModel $viewModel, FocusManager $focusManager, Function0 $onBack, MutableState $email$delegate, State $uiState$delegate, MutableState $code$delegate, MutableState $newPassword$delegate, AnimatedContentScope $this$AnimatedContent, RecoveryStep step, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(step, "step");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(step.ordinal()) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(475422470, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PasswordRecoveryScreen.kt:133)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
                case 1:
                    $composer.startReplaceGroup(1045151480);
                    String strSharedPasswordRecoveryScreen$lambda$2 = SharedPasswordRecoveryScreen$lambda$2($email$delegate);
                    Object objRememberedValue = $composer.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv = (v1) -> {
                            return SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$0$0(r0, v1);
                        };
                        strSharedPasswordRecoveryScreen$lambda$2 = strSharedPasswordRecoveryScreen$lambda$2;
                        $composer.updateRememberedValue(value$iv);
                        obj4 = value$iv;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    Function1 function1 = (Function1) obj4;
                    boolean zIsLoading = SharedPasswordRecoveryScreen$lambda$0($uiState$delegate).isLoading();
                    boolean invalid$iv = $composer.changedInstance($viewModel);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        String str = strSharedPasswordRecoveryScreen$lambda$2;
                        Object value$iv2 = () -> {
                            return SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$1$0(r0, r1);
                        };
                        strSharedPasswordRecoveryScreen$lambda$2 = str;
                        function1 = function1;
                        zIsLoading = zIsLoading;
                        $composer.updateRememberedValue(value$iv2);
                        obj5 = value$iv2;
                    } else {
                        obj5 = it$iv;
                    }
                    EmailStep(strSharedPasswordRecoveryScreen$lambda$2, function1, zIsLoading, (Function0) obj5, $focusManager, $composer, 48);
                    $composer.endReplaceGroup();
                    break;
                case 2:
                    $composer.startReplaceGroup(1045164821);
                    String strSharedPasswordRecoveryScreen$lambda$3 = SharedPasswordRecoveryScreen$lambda$2($email$delegate);
                    String strSharedPasswordRecoveryScreen$lambda$5 = SharedPasswordRecoveryScreen$lambda$5($code$delegate);
                    Object objRememberedValue2 = $composer.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (v1) -> {
                            return SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$2$0(r0, v1);
                        };
                        strSharedPasswordRecoveryScreen$lambda$3 = strSharedPasswordRecoveryScreen$lambda$3;
                        strSharedPasswordRecoveryScreen$lambda$5 = strSharedPasswordRecoveryScreen$lambda$5;
                        $composer.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = objRememberedValue2;
                    }
                    Function1 function2 = (Function1) obj;
                    String strSharedPasswordRecoveryScreen$lambda$8 = SharedPasswordRecoveryScreen$lambda$8($newPassword$delegate);
                    Object objRememberedValue3 = $composer.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        String str2 = strSharedPasswordRecoveryScreen$lambda$3;
                        Object value$iv4 = (v1) -> {
                            return SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$3$0(r0, v1);
                        };
                        strSharedPasswordRecoveryScreen$lambda$3 = str2;
                        strSharedPasswordRecoveryScreen$lambda$5 = strSharedPasswordRecoveryScreen$lambda$5;
                        function2 = function2;
                        strSharedPasswordRecoveryScreen$lambda$8 = strSharedPasswordRecoveryScreen$lambda$8;
                        $composer.updateRememberedValue(value$iv4);
                        obj2 = value$iv4;
                    } else {
                        obj2 = objRememberedValue3;
                    }
                    Function1 function3 = (Function1) obj2;
                    boolean zIsLoading2 = SharedPasswordRecoveryScreen$lambda$0($uiState$delegate).isLoading();
                    boolean invalid$iv2 = $composer.changedInstance($viewModel);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        String str3 = strSharedPasswordRecoveryScreen$lambda$3;
                        Object value$iv5 = () -> {
                            return SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$4$0(r0, r1, r2, r3);
                        };
                        strSharedPasswordRecoveryScreen$lambda$3 = str3;
                        strSharedPasswordRecoveryScreen$lambda$5 = strSharedPasswordRecoveryScreen$lambda$5;
                        function2 = function2;
                        strSharedPasswordRecoveryScreen$lambda$8 = strSharedPasswordRecoveryScreen$lambda$8;
                        function3 = function3;
                        zIsLoading2 = zIsLoading2;
                        $composer.updateRememberedValue(value$iv5);
                        obj3 = value$iv5;
                    } else {
                        obj3 = it$iv2;
                    }
                    CodeStep(strSharedPasswordRecoveryScreen$lambda$3, strSharedPasswordRecoveryScreen$lambda$5, function2, strSharedPasswordRecoveryScreen$lambda$8, function3, zIsLoading2, (Function0) obj3, $focusManager, $composer, 24960);
                    $composer.endReplaceGroup();
                    break;
                case 3:
                    $composer.startReplaceGroup(1045183596);
                    SuccessStep($onBack, $composer, 0);
                    $composer.endReplaceGroup();
                    break;
                default:
                    $composer.startReplaceGroup(1045150204);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$1$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        $viewModel.requestPasswordCode(SharedPasswordRecoveryScreen$lambda$2($email$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$4$0(AuthViewModel $viewModel, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate) {
        $viewModel.restorePassword(SharedPasswordRecoveryScreen$lambda$2($email$delegate), SharedPasswordRecoveryScreen$lambda$5($code$delegate), SharedPasswordRecoveryScreen$lambda$8($newPassword$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$1$0(AuthViewModel $viewModel, Function0 $onBack, State $uiState$delegate) {
        if (SharedPasswordRecoveryScreen$lambda$0($uiState$delegate).getRecoveryStep() != RecoveryStep.EMAIL) {
            $viewModel.resetRecovery();
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -359982449, startOffset = 7566, endOffset = 9391)
    @Composable
    private static final void EmailStep(String email, Function1<? super String, Unit> function1, boolean isLoading, Function0<Unit> function0, FocusManager focusManager, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-359982449);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(email) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isLoading) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(focusManager) : $composer2.changedInstance(focusManager) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-359982449, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.EmailStep (PasswordRecoveryScreen.kt:194)");
            }
            TextKt.Text-Nvy7gAk("Recuperar Contraseña", (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, TextUnitKt.getSp(28), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 6, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Ingresa tu email y te enviaremos un código de verificación", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 390, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
            String str = email;
            Function1<? super String, Unit> function2 = function1;
            String str2 = "Email";
            Modifier modifier = null;
            String str3 = null;
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function3 = ComposableSingletons$PasswordRecoveryScreenKt.f13lambda$426219526;
            Function2 function4 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getEmail-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv = (($dirty & 57344) == 16384 || (($dirty & 32768) != 0 && $composer2.changedInstance(focusManager))) | (($dirty & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return EmailStep$lambda$0$0(r0, r1, v2);
                };
                str = str;
                function2 = function2;
                str2 = "Email";
                modifier = null;
                str3 = null;
                function3 = function3;
                function4 = null;
                visualTransformation = null;
                keyboardOptions = keyboardOptions;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LoginScreenKt.AuthTextField(str, function2, str2, modifier, str3, function3, function4, visualTransformation, keyboardOptions, new KeyboardActions((Function1) obj, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62, (DefaultConstructorMarker) null), $composer2, 100860288 | (14 & $dirty) | (112 & $dirty), 216);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            ButtonKt.Button(function0, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f)), !isLoading, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24624, 12), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1110961311, true, (v1, v2, v3) -> {
                return EmailStep$lambda$1(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 805306416 | (14 & ($dirty >> 9)), 480);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return EmailStep$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Unit EmailStep$lambda$0$0(FocusManager $focusManager, Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
        $onSubmit.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1110961311, startOffset = 9122, endOffset = 9389)
    @Composable
    private static final Unit EmailStep$lambda$1(boolean $isLoading, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1110961311, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.EmailStep.<anonymous> (PasswordRecoveryScreen.kt:245)");
            }
            if ($isLoading) {
                $composer.startReplaceGroup(-369538949);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.Companion.getBlack-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-369429147);
                TextKt.Text-Nvy7gAk("Enviar Código", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1546650379, startOffset = 9413, endOffset = 11811)
    @Composable
    private static final void CodeStep(String email, String code, Function1<? super String, Unit> function1, String newPassword, Function1<? super String, Unit> function2, boolean isLoading, Function0<Unit> function0, FocusManager focusManager, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(-1546650379);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(email) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(code) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(newPassword) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(isLoading) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= ($changed & 16777216) == 0 ? $composer2.changed(focusManager) : $composer2.changedInstance(focusManager) ? 8388608 : 4194304;
        }
        if ($composer2.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1546650379, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.CodeStep (PasswordRecoveryScreen.kt:263)");
            }
            TextKt.Text-Nvy7gAk("Verificar Código", (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, TextUnitKt.getSp(28), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 6, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Código enviado a " + email, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 384, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
            String str = code;
            Function1<? super String, Unit> function3 = function1;
            String str2 = "Código";
            Modifier modifier = null;
            String str3 = null;
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function4 = ComposableSingletons$PasswordRecoveryScreenKt.lambda$901957418;
            Function2 function5 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getNext-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            boolean invalid$iv = ($dirty & 29360128) == 8388608 || (($dirty & 16777216) != 0 && $composer2.changedInstance(focusManager));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return CodeStep$lambda$0$0(r0, v1);
                };
                str = str;
                function3 = function3;
                str2 = "Código";
                modifier = null;
                str3 = null;
                function4 = function4;
                function5 = null;
                visualTransformation = null;
                keyboardOptions = keyboardOptions;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LoginScreenKt.AuthTextField(str, function3, str2, modifier, str3, function4, function5, visualTransformation, keyboardOptions, new KeyboardActions((Function1) null, (Function1) null, (Function1) obj, (Function1) null, (Function1) null, (Function1) null, 59, (DefaultConstructorMarker) null), $composer2, 100860288 | (14 & ($dirty >> 3)) | (112 & ($dirty >> 3)), 216);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
            String str4 = newPassword;
            Function1<? super String, Unit> function6 = function2;
            String str5 = "Nueva contraseña (mínimo 7 caracteres)";
            Modifier modifier2 = null;
            String str6 = null;
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt2 = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function7 = ComposableSingletons$PasswordRecoveryScreenKt.f14lambda$1026937375;
            Function2 function8 = null;
            VisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv2 = (($dirty & 29360128) == 8388608 || (($dirty & 16777216) != 0 && $composer2.changedInstance(focusManager))) | (($dirty & 3670016) == 1048576);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return CodeStep$lambda$1$0(r0, r1, v2);
                };
                str4 = str4;
                function6 = function6;
                str5 = "Nueva contraseña (mínimo 7 caracteres)";
                modifier2 = null;
                str6 = null;
                function7 = function7;
                function8 = null;
                passwordVisualTransformation = passwordVisualTransformation;
                keyboardOptions2 = keyboardOptions2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            LoginScreenKt.AuthTextField(str4, function6, str5, modifier2, str6, function7, function8, passwordVisualTransformation, keyboardOptions2, new KeyboardActions((Function1) obj2, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62, (DefaultConstructorMarker) null), $composer2, 100860288 | (14 & ($dirty >> 9)) | (112 & ($dirty >> 9)), 88);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            ButtonKt.Button(function0, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f)), !isLoading, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24624, 12), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1911544037, true, (v1, v2, v3) -> {
                return CodeStep$lambda$2(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 805306416 | (14 & ($dirty >> 18)), 480);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return CodeStep$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final Unit CodeStep$lambda$0$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
        return Unit.INSTANCE;
    }

    private static final Unit CodeStep$lambda$1$0(FocusManager $focusManager, Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
        $onSubmit.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1911544037, startOffset = 11535, endOffset = 11809)
    @Composable
    private static final Unit CodeStep$lambda$2(boolean $isLoading, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1911544037, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.CodeStep.<anonymous> (PasswordRecoveryScreen.kt:328)");
            }
            if ($isLoading) {
                $composer.startReplaceGroup(-162943371);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.Companion.getBlack-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-162833352);
                TextKt.Text-Nvy7gAk("Restaurar Contraseña", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -615268981, startOffset = 11833, endOffset = 12962)
    @Composable
    private static final void SuccessStep(Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-615268981);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-615268981, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SuccessStep (PasswordRecoveryScreen.kt:337)");
            }
            IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getCd_success(Res.string.INSTANCE), $composer2, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), $composer2, 384, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("¡Contraseña restaurada!", (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk("Ya puedes iniciar sesión con tu nueva contraseña", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 390, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer2, 6);
            Modifier modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f));
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer2, 24624, 12);
            ComposableSingletons$PasswordRecoveryScreenKt composableSingletons$PasswordRecoveryScreenKt = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE;
            ButtonKt.Button(function0, modifier, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PasswordRecoveryScreenKt.f15lambda$314026085, $composer2, 805306416 | (14 & $dirty), 484);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return SuccessStep$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$0$0(MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$2$0(MutableState $code$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $code$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$3$0(MutableState $newPassword$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $newPassword$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedPasswordRecoveryScreen$lambda$14(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(510470221);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changedInstance($onBack) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510470221, i, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen (PasswordRecoveryScreen.kt:74)");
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
                SnackbarHostState snackbarHostState = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(snackbarHostState);
                obj4 = snackbarHostState;
            } else {
                obj4 = objRememberedValue4;
            }
            SnackbarHostState snackbarHostState2 = (SnackbarHostState) obj4;
            FocusManager focusManager = (FocusManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFocusManager());
            String error = SharedPasswordRecoveryScreen$lambda$0(stateCollectAsStateWithLifecycle).getError();
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | ((i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel)));
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.Companion.getEmpty()) {
                PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1 passwordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1 = new PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState2, $viewModel, null);
                error = error;
                composerStartRestartGroup.updateRememberedValue(passwordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1);
                obj5 = passwordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1;
            } else {
                obj5 = objRememberedValue5;
            }
            EffectsKt.LaunchedEffect(error, (Function2) obj5, composerStartRestartGroup, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-133763949, true, (v1, v2) -> {
                return SharedPasswordRecoveryScreen$lambda$12(r5, v1, v2);
            }, composerStartRestartGroup, 54), (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(818623644, true, (v7, v8, v9) -> {
                return SharedPasswordRecoveryScreen$lambda$13(r11, r12, r13, r14, r15, r16, r17, v7, v8, v9);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 806882304, 183);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return SharedPasswordRecoveryScreen$lambda$14(r1, r2, r3, v3, v4);
            });
        }
        return Unit.INSTANCE;
    }
}
