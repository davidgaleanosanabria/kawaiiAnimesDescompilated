package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: DesktopLoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001ay\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0017H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002"}, d2 = {"DesktopLoginScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToRegister", "Lkotlin/Function0;", "onNavigateToRecovery", "onLoginSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SavedAccountsRow", "accounts", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "enabled", "", "firstFocus", "Landroidx/compose/ui/focus/FocusRequester;", "onFirstFocusChange", "Lkotlin/Function1;", "onPick", "", "onRemove", "(Ljava/util/List;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "saved", "email", "password", "validated", "emailFocused", "accountFocused", "arrived", "focused", "ring", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension({"SMAP\nDesktopLoginScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n1047#2,6:201\n1047#2,6:207\n1047#2,6:213\n1047#2,6:219\n1047#2,6:225\n1047#2,6:231\n1047#2,6:237\n1047#2,6:243\n1047#2,6:249\n1047#2,6:255\n1047#2,6:261\n1047#2,6:267\n1047#2,6:309\n1047#2,6:316\n1047#2,6:322\n1047#2,6:328\n1047#2,6:400\n1047#2,6:440\n1047#2,6:446\n1047#2,6:452\n1047#2,6:458\n1047#2,6:464\n1047#2,6:470\n1047#2,6:476\n1047#2,6:482\n1047#2,6:488\n75#3:273\n142#4:274\n142#4:275\n142#4:315\n142#4:334\n142#4:335\n142#4:406\n87#5:276\n85#5,8:277\n87#5:364\n84#5,9:365\n94#5:399\n94#5:415\n81#6,6:285\n88#6,6:300\n81#6,6:342\n88#6,6:357\n81#6,6:374\n88#6,6:389\n96#6:398\n96#6:409\n96#6:414\n402#7,9:291\n411#7:306\n402#7,9:348\n411#7:363\n402#7,9:380\n411#7,3:395\n412#7,2:407\n412#7,2:412\n2208#8,2:307\n2210#8:411\n99#9,6:336\n106#9:410\n85#10:416\n85#10:417\n85#10:418\n117#10,2:419\n85#10:421\n117#10,2:422\n85#10:424\n117#10,2:425\n85#10:427\n117#10,2:428\n85#10:430\n117#10,2:431\n85#10:433\n117#10,2:434\n85#10:436\n117#10,2:437\n85#10:439\n*S KotlinDebug\n*F\n+ 1 DesktopLoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt\n*L\n56#1:201,6\n57#1:207,6\n58#1:213,6\n59#1:219,6\n60#1:225,6\n61#1:231,6\n62#1:237,6\n70#1:243,6\n71#1:249,6\n73#1:255,6\n76#1:261,6\n77#1:267,6\n147#1:309,6\n156#1:316,6\n160#1:322,6\n178#1:328,6\n192#1:400,6\n96#1:440,6\n97#1:446,6\n98#1:452,6\n103#1:458,6\n110#1:464,6\n111#1:470,6\n116#1:476,6\n123#1:482,6\n126#1:488,6\n141#1:273\n142#1:274\n143#1:275\n154#1:315\n179#1:334\n180#1:335\n193#1:406\n143#1:276\n143#1:277,8\n183#1:364\n183#1:365,9\n183#1:399\n143#1:415\n143#1:285,6\n143#1:300,6\n149#1:342,6\n149#1:357,6\n183#1:374,6\n183#1:389,6\n183#1:398\n149#1:409\n143#1:414\n143#1:291,9\n143#1:306\n149#1:348,9\n149#1:363\n183#1:380,9\n183#1:395,3\n149#1:407,2\n143#1:412,2\n145#1:307,2\n145#1:411\n149#1:336,6\n149#1:410\n54#1:416\n55#1:417\n56#1:418\n56#1:419,2\n57#1:421\n57#1:422,2\n58#1:424\n58#1:425,2\n61#1:427\n61#1:428,2\n62#1:430\n62#1:431,2\n76#1:433\n76#1:434,2\n147#1:436\n147#1:437,2\n148#1:439\n*E\n"})
public final class DesktopLoginScreenKt {
    private static final Unit DesktopLoginScreen$lambda$31(AuthViewModel $viewModel, Function0 $onNavigateToRegister, Function0 $onNavigateToRecovery, Function0 $onLoginSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        DesktopLoginScreen($viewModel, $onNavigateToRegister, $onNavigateToRecovery, $onLoginSuccess, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SavedAccountsRow$lambda$1(List $accounts, boolean $enabled, FocusRequester $firstFocus, Function1 $onFirstFocusChange, Function1 $onPick, Function1 $onRemove, int $$changed, Composer $composer, int $force) {
        SavedAccountsRow($accounts, $enabled, $firstFocus, $onFirstFocusChange, $onPick, $onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthUiState DesktopLoginScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SavedAccount> DesktopLoginScreen$lambda$1(State<? extends List<SavedAccount>> state) {
        return (List) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1380699564, startOffset = 2098, endOffset = 5607)
    @Composable
    public static final void DesktopLoginScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, int $changed) {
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
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        AuthFeedback.Working working;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToRegister");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToRecovery");
        Intrinsics.checkNotNullParameter(function2, "onLoginSuccess");
        Intrinsics.checkNotNullParameter(function3, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-1380699564);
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
                ComposerKt.traceEventStart(-1380699564, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreen (DesktopLoginScreen.kt:52)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State saved$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSavedAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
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
            MutableState password$delegate = (MutableState) obj2;
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState validated$delegate = (MutableState) obj3;
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            FocusRequester emailFocus = (FocusRequester) obj4;
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv5 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = objRememberedValue;
            }
            FocusRequester accountFocus = (FocusRequester) obj5;
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv5;
            }
            MutableState emailFocused$delegate = (MutableState) obj6;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv6;
            }
            MutableState accountFocused$delegate = (MutableState) obj7;
            boolean valid = AuthFormValidation.INSTANCE.isLoginValid(DesktopLoginScreen$lambda$3(email$delegate), DesktopLoginScreen$lambda$6(password$delegate));
            AuthUiState authUiStateDesktopLoginScreen$lambda$0 = DesktopLoginScreen$lambda$0(state$delegate);
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$1$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$0 = authUiStateDesktopLoginScreen$lambda$0;
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv7;
            }
            Function0 function4 = (KFunction) obj8;
            boolean invalid$iv2 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState = authUiStateDesktopLoginScreen$lambda$0;
                Object value$iv9 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$2$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$0 = authUiState;
                function4 = function4;
                $composer2.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            Function0 function5 = (KFunction) obj9;
            boolean invalid$iv3 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv9 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState2 = authUiStateDesktopLoginScreen$lambda$0;
                Object value$iv10 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$3$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$0 = authUiState2;
                function4 = function4;
                function5 = function5;
                $composer2.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv9;
            }
            PremiumLoginDialogKt.PremiumLoginDialog(authUiStateDesktopLoginScreen$lambda$0, function4, function5, (KFunction) obj10, $composer2, AuthUiState.$stable);
            AuthUiState authUiStateDesktopLoginScreen$lambda$1 = DesktopLoginScreen$lambda$0(state$delegate);
            boolean invalid$iv4 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv11 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$4$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$1 = authUiStateDesktopLoginScreen$lambda$1;
                $composer2.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv10;
            }
            Function1 function6 = (KFunction) obj11;
            boolean invalid$iv5 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv11 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState3 = authUiStateDesktopLoginScreen$lambda$1;
                Object value$iv12 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$5$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$1 = authUiState3;
                function6 = function6;
                $composer2.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = it$iv11;
            }
            Function0 function7 = (KFunction) obj12;
            boolean invalid$iv6 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv12 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState4 = authUiStateDesktopLoginScreen$lambda$1;
                Object value$iv13 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$6$1(viewModel);
                authUiStateDesktopLoginScreen$lambda$1 = authUiState4;
                function6 = function6;
                function7 = function7;
                $composer2.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = it$iv12;
            }
            PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog(authUiStateDesktopLoginScreen$lambda$1, function6, function7, (KFunction) obj13, $composer2, AuthUiState.$stable);
            Boolean boolValueOf = Boolean.valueOf(!DesktopLoginScreen$lambda$1(saved$delegate).isEmpty());
            boolean invalid$iv7 = $composer2.changed(saved$delegate);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv14 = (Function2) new DesktopLoginScreenKt$DesktopLoginScreen$7$1(accountFocus, emailFocus, saved$delegate, email$delegate, accountFocused$delegate, emailFocused$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = it$iv13;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 0);
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv15);
                obj15 = value$iv15;
            } else {
                obj15 = it$iv14;
            }
            State state = (MutableState) obj15;
            Object it$iv15 = DesktopLoginScreen$lambda$0(state$delegate).getNavigationTarget();
            boolean invalid$iv8 = $composer2.changed(state$delegate) | (($dirty & 7168) == 2048) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = (Function2) new DesktopLoginScreenKt$DesktopLoginScreen$8$1(function2, viewModel, state$delegate, state, null);
                it$iv15 = it$iv15;
                $composer2.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = it$iv16;
            }
            EffectsKt.LaunchedEffect(it$iv15, (Function2) obj16, $composer2, 0);
            if (((Boolean) state.getValue()).booleanValue()) {
                working = new AuthFeedback.Done("¡Bienvenido de vuelta!", "Preparando tu inicio", null, 4);
            } else {
                working = DesktopLoginScreen$lambda$0(state$delegate).isLoading() ? new AuthFeedback.Working("Iniciando sesión", "Verificando tus datos") : null;
            }
            AuthFeedback feedback = working;
            AuthShellKt.AuthShell("Bienvenido de vuelta", "Inicia sesión para sincronizar tus listas", function3, feedback, ComposableLambdaKt.rememberComposableLambda(870058621, true, (v13, v14, v15) -> {
                return DesktopLoginScreen$lambda$30(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, v13, v14, v15);
            }, $composer2, 54), $composer2, 24630 | (896 & ($dirty >> 6)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return DesktopLoginScreen$lambda$31(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DesktopLoginScreen$lambda$3(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DesktopLoginScreen$lambda$6(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean DesktopLoginScreen$lambda$9(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DesktopLoginScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.TRUE;
        mutableState.setValue(value$iv);
    }

    private static final void DesktopLoginScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void DesktopLoginScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void DesktopLoginScreen$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 870058621, startOffset = 4131, endOffset = 5605)
    @Composable
    private static final Unit DesktopLoginScreen$lambda$30(FocusRequester $accountFocus, AuthViewModel $viewModel, FocusRequester $emailFocus, boolean $valid, State $state$delegate, Function0 $onNavigateToRecovery, Function0 $onNavigateToRegister, State $saved$delegate, MutableState $accountFocused$delegate, MutableState $email$delegate, MutableState $validated$delegate, MutableState $password$delegate, MutableState $emailFocused$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Intrinsics.checkNotNullParameter($this$AuthShell, "$this$AuthShell");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(870058621, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreen.<anonymous> (DesktopLoginScreen.kt:90)");
            }
            if (!DesktopLoginScreen$lambda$1($saved$delegate).isEmpty()) {
                $composer.startReplaceGroup(-211208755);
                List<SavedAccount> listDesktopLoginScreen$lambda$1 = DesktopLoginScreen$lambda$1($saved$delegate);
                boolean z = !DesktopLoginScreen$lambda$0($state$delegate).isLoading();
                FocusRequester focusRequester = $accountFocus;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return DesktopLoginScreen$lambda$30$0$0(r0, v1);
                    };
                    listDesktopLoginScreen$lambda$1 = listDesktopLoginScreen$lambda$1;
                    z = z;
                    focusRequester = focusRequester;
                    $composer.updateRememberedValue(value$iv);
                    obj7 = value$iv;
                } else {
                    obj7 = it$iv;
                }
                Function1 function1 = (Function1) obj7;
                boolean invalid$iv = $composer.changedInstance($viewModel);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    List<SavedAccount> list = listDesktopLoginScreen$lambda$1;
                    Object value$iv2 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$9$2$1($viewModel);
                    listDesktopLoginScreen$lambda$1 = list;
                    z = z;
                    focusRequester = focusRequester;
                    function1 = function1;
                    $composer.updateRememberedValue(value$iv2);
                    obj8 = value$iv2;
                } else {
                    obj8 = it$iv2;
                }
                Function1 function2 = (KFunction) obj8;
                boolean invalid$iv2 = $composer.changedInstance($viewModel);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    List<SavedAccount> list2 = listDesktopLoginScreen$lambda$1;
                    Object value$iv3 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$9$3$1($viewModel);
                    listDesktopLoginScreen$lambda$1 = list2;
                    z = z;
                    focusRequester = focusRequester;
                    function1 = function1;
                    function2 = function2;
                    $composer.updateRememberedValue(value$iv3);
                    obj9 = value$iv3;
                } else {
                    obj9 = it$iv3;
                }
                SavedAccountsRow(listDesktopLoginScreen$lambda$1, z, focusRequester, function1, function2, (KFunction) obj9, $composer, 3456);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-210878171);
                $composer.endReplaceGroup();
            }
            String strDesktopLoginScreen$lambda$3 = DesktopLoginScreen$lambda$3($email$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v2) -> {
                    return DesktopLoginScreen$lambda$30$3$0(r0, r1, v2);
                };
                strDesktopLoginScreen$lambda$3 = strDesktopLoginScreen$lambda$3;
                $composer.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv4;
            }
            Function1 function3 = (Function1) obj;
            Modifier modifier = null;
            String str = null;
            String strEmailError = AuthFormValidation.INSTANCE.emailError(DesktopLoginScreen$lambda$3($email$delegate), DesktopLoginScreen$lambda$9($validated$delegate));
            boolean z2 = !DesktopLoginScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester2 = $emailFocus;
            boolean invalid$iv4 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                String str2 = strDesktopLoginScreen$lambda$3;
                Object value$iv5 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$9$5$1($valid, $viewModel, $validated$delegate, $state$delegate, $email$delegate, $password$delegate);
                strDesktopLoginScreen$lambda$3 = str2;
                function3 = function3;
                modifier = null;
                str = null;
                strEmailError = strEmailError;
                z2 = z2;
                focusRequester2 = focusRequester2;
                $composer.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv5;
            }
            Function0 function0 = (KFunction) obj2;
            Object it$iv6 = $composer.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                String str3 = strDesktopLoginScreen$lambda$3;
                Object value$iv6 = (v1) -> {
                    return DesktopLoginScreen$lambda$30$5$0(r0, v1);
                };
                strDesktopLoginScreen$lambda$3 = str3;
                function3 = function3;
                modifier = null;
                str = null;
                strEmailError = strEmailError;
                z2 = z2;
                focusRequester2 = focusRequester2;
                function0 = function0;
                $composer.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            } else {
                obj3 = it$iv6;
            }
            DesktopEmailFieldKt.DesktopEmailField(strDesktopLoginScreen$lambda$3, function3, modifier, str, strEmailError, z2, focusRequester2, function0, (Function1) obj3, $composer, 102236160, 12);
            String str4 = "Contraseña";
            String strDesktopLoginScreen$lambda$6 = DesktopLoginScreen$lambda$6($password$delegate);
            boolean invalid$iv5 = $composer.changedInstance($viewModel);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = (v2) -> {
                    return DesktopLoginScreen$lambda$30$6$0(r0, r1, v2);
                };
                str4 = "Contraseña";
                strDesktopLoginScreen$lambda$6 = strDesktopLoginScreen$lambda$6;
                $composer.updateRememberedValue(value$iv7);
                obj4 = value$iv7;
            } else {
                obj4 = it$iv7;
            }
            Function1 function4 = (Function1) obj4;
            Modifier modifier2 = null;
            boolean z3 = true;
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String strLoginPasswordError = AuthFormValidation.loginPasswordError(DesktopLoginScreen$lambda$6($password$delegate), DesktopLoginScreen$lambda$9($validated$delegate));
            boolean z4 = !DesktopLoginScreen$lambda$0($state$delegate).isLoading();
            FocusRequester focusRequester3 = null;
            boolean invalid$iv6 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                String str5 = str4;
                Object value$iv8 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$9$8$1($valid, $viewModel, $validated$delegate, $state$delegate, $email$delegate, $password$delegate);
                str4 = str5;
                strDesktopLoginScreen$lambda$6 = strDesktopLoginScreen$lambda$6;
                function4 = function4;
                modifier2 = null;
                z3 = true;
                strLoginPasswordError = strLoginPasswordError;
                z4 = z4;
                focusRequester3 = null;
                $composer.updateRememberedValue(value$iv8);
                obj5 = value$iv8;
            } else {
                obj5 = it$iv8;
            }
            DesktopTextFieldKt.DesktopTextField(str4, strDesktopLoginScreen$lambda$6, function4, modifier2, z3, strLoginPasswordError, z4, focusRequester3, (KFunction) obj5, null, $composer, 24582, 648);
            AuthControlsKt.AuthError(DesktopLoginScreen$lambda$0($state$delegate).getError(), $composer, 0);
            String str6 = "Iniciar sesión";
            boolean zIsLoading = DesktopLoginScreen$lambda$0($state$delegate).isLoading();
            boolean z5 = true;
            boolean invalid$iv7 = $composer.changed($valid) | $composer.changed($state$delegate) | $composer.changedInstance($viewModel);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (KFunction) new DesktopLoginScreenKt$DesktopLoginScreen$9$9$1($valid, $viewModel, $validated$delegate, $state$delegate, $email$delegate, $password$delegate);
                str6 = "Iniciar sesión";
                zIsLoading = zIsLoading;
                z5 = true;
                $composer.updateRememberedValue(value$iv9);
                obj6 = value$iv9;
            } else {
                obj6 = it$iv9;
            }
            AuthControlsKt.AuthPrimaryButton(str6, zIsLoading, z5, (KFunction) obj6, $composer, 390);
            AuthControlsKt.AuthLink("", "¿Olvidaste tu contraseña?", $onNavigateToRecovery, $composer, 54);
            AuthControlsKt.AuthLink("¿No tienes cuenta?", "Crear cuenta", $onNavigateToRegister, $composer, 54);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean SavedAccountsRow$lambda$0$0$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SavedAccountsRow$lambda$0$0$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit SavedAccountsRow$lambda$0$0$7$0(Function1 $onPick, SavedAccount $account) {
        $onPick.invoke($account.getEmail());
        return Unit.INSTANCE;
    }

    private static final Unit SavedAccountsRow$lambda$0$0$8$2$0(Function1 $onRemove, SavedAccount $account) {
        $onRemove.invoke($account.getEmail());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1631783281, startOffset = 5629, endOffset = 9153)
    @Composable
    private static final void SavedAccountsRow(List<SavedAccount> list, boolean enabled, FocusRequester firstFocus, Function1<? super Boolean, Unit> function1, Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Composer $composer2 = $composer.startRestartGroup(-1631783281);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(firstFocus) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        if ($composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1631783281, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SavedAccountsRow (DesktopLoginScreen.kt:139)");
            }
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            final FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Continuar como", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            $composer2.startReplaceGroup(292552732);
            List<SavedAccount> $this$forEachIndexed$iv = list;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SavedAccount account = (SavedAccount) item$iv;
                $composer2.startMovableGroup(1658875604, account.getEmail());
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableState focused$delegate = (MutableState) obj;
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(SavedAccountsRow$lambda$0$0$1(focused$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "accountRing", (Function1) null, $composer2, 432, 8);
                Modifier modifierThen = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), shape), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), SavedAccountsRow$lambda$0$0$1(focused$delegate) ? 0.12f : 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), shape).then(index == 0 ? FocusRequesterModifierKt.focusRequester(Modifier.Companion, firstFocus) : Modifier.Companion);
                boolean invalid$iv = $composer2.changed(index) | (($dirty & 7168) == 2048);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v3) -> {
                        return SavedAccountsRow$lambda$0$0$4$0(r0, r1, r2, v3);
                    };
                    modifierThen = modifierThen;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierThen, (Function1) obj2);
                boolean invalid$iv2 = $composer2.changedInstance(focusManager) | (($dirty & 458752) == 131072) | $composer2.changedInstance(account);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreenKt$SavedAccountsRow$1$1$2$1
                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        private Boolean m869invokeZmokQxo(Object event) {
                            boolean z;
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                return Boolean.FALSE;
                            }
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getUp-dhqQ-8s());
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                                function3.invoke(account.getEmail());
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        /* JADX WARN: Code duplicated, block: B:15:0x009a  */
                        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            boolean z;
                            Object obj8 = ((KeyEvent) p1).unbox-impl();
                            Intrinsics.checkNotNullParameter(obj8, "event");
                            if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj8), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj8);
                                if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                    focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
                                    z = true;
                                } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                    focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getUp-dhqQ-8s());
                                    z = true;
                                } else if (Key.equals-impl0(j, Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                                    function3.invoke(account.getEmail());
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    };
                    modifierOnFocusChanged = modifierOnFocusChanged;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifierOnPreviewKeyEvent = KeyInputModifierKt.onPreviewKeyEvent(modifierOnFocusChanged, (Function1) obj3);
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj4;
                Modifier modifier = modifierOnPreviewKeyEvent;
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                Indication indication = null;
                boolean z = enabled;
                String str = null;
                Role role = null;
                boolean invalid$iv3 = (($dirty & 57344) == 16384) | $composer2.changedInstance(account);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = () -> {
                        return SavedAccountsRow$lambda$0$0$7$0(r0, r1);
                    };
                    modifier = modifier;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    indication = null;
                    z = z;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv5;
                }
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource2, indication, z, str, role, (Function0) obj5, 24, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(11.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(account.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 24576, 245674);
                TextKt.Text-Nvy7gAk(account.getEmail(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 24576, 245738);
                $composer2.endNode();
                long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long sp = TextUnitKt.getSp(12);
                Modifier modifier2 = Modifier.Companion;
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv6;
                }
                MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) obj6;
                Indication indication2 = null;
                boolean z2 = false;
                String str2 = null;
                Role role2 = null;
                boolean invalid$iv4 = (($dirty & 458752) == 131072) | $composer2.changedInstance(account);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                    Modifier modifier3 = modifier2;
                    Object value$iv7 = () -> {
                        return SavedAccountsRow$lambda$0$0$8$2$0(r0, r1);
                    };
                    modifier2 = modifier3;
                    mutableInteractionSource3 = mutableInteractionSource3;
                    indication2 = null;
                    z2 = false;
                    str2 = null;
                    role2 = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj7 = value$iv7;
                } else {
                    obj7 = it$iv7;
                }
                TextKt.Text-Nvy7gAk("Quitar", PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource3, indication2, z2, str2, role2, (Function0) obj7, 28, (Object) null), Dp.constructor-impl(4.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262120);
                $composer2.endNode();
                $composer2.endMovableGroup();
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return SavedAccountsRow$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final void DesktopLoginScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState<Boolean> mutableState, State<AuthUiState> state, MutableState<String> mutableState2, MutableState<String> mutableState3) {
        mutableState.setValue(Boolean.TRUE);
        if (!valid || DesktopLoginScreen$lambda$0(state).isLoading()) {
            return;
        }
        $viewModel.login(DesktopLoginScreen$lambda$3(mutableState2), DesktopLoginScreen$lambda$6(mutableState3));
    }

    private static final Unit DesktopLoginScreen$lambda$30$0$0(MutableState $accountFocused$delegate, boolean it) {
        $accountFocused$delegate.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLoginScreen$lambda$30$3$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLoginScreen$lambda$30$5$0(MutableState $emailFocused$delegate, boolean it) {
        $emailFocused$delegate.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopLoginScreen$lambda$30$6$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SavedAccountsRow$lambda$0$0$4$0(int $index, Function1 $onFirstFocusChange, MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.isFocused()));
        if ($index == 0) {
            $onFirstFocusChange.invoke(Boolean.valueOf(it.isFocused()));
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$DesktopLoginScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState validated$delegate, State state$delegate, MutableState email$delegate, MutableState password$delegate) {
        validated$delegate.setValue(Boolean.TRUE);
        if (!valid || DesktopLoginScreen$lambda$0(state$delegate).isLoading()) {
            return;
        }
        $viewModel.login(DesktopLoginScreen$lambda$3(email$delegate), DesktopLoginScreen$lambda$6(password$delegate));
    }
}
