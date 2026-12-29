package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardDismissKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a¥\u0001\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007b\u0002\b\nb\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u0010\u001f\u001a1\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010%\u001a{\u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00010\u00122!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010/\u001a\u000200H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u00101\u001aK\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020)2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u00105\u001a\u000200H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u00106¨\u00067²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020)0(X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u000200X\u008a\u008e\u0002"}, d2 = {"SharedLoginScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToRegister", "Lkotlin/Function0;", "onNavigateToRecovery", "onLoginSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AuthTextField", "value", "", "onValueChange", "Lkotlin/Function1;", "label", "modifier", "Landroidx/compose/ui/Modifier;", "errorMessage", "leadingIcon", "trailingIcon", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]", "AuthServerError", "message", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "QuickLoginSection", "accounts", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "onQuickLogin", "Lkotlin/ParameterName;", "name", "email", "onRemove", "isLoading", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;I)V", "SavedAccountChip", "account", "onClick", "enabled", "(Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "savedAccounts", "password", "passwordVisible", "validationRequested"})
@SourceDebugExtension({"SMAP\nLoginScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,554:1\n1047#2,6:555\n1047#2,6:561\n1047#2,6:567\n1047#2,6:573\n1047#2,6:579\n1047#2,6:585\n1047#2,6:591\n1047#2,6:597\n1047#2,6:604\n1047#2,6:610\n1047#2,6:654\n1047#2,6:718\n1047#2,6:724\n1047#2,6:730\n1047#2,6:805\n1047#2,6:811\n1047#2,6:818\n1047#2,6:824\n1047#2,6:832\n75#3:603\n142#4:616\n142#4:617\n142#4:618\n142#4:651\n142#4:652\n142#4:653\n142#4:660\n142#4:697\n142#4:702\n142#4:703\n142#4:736\n142#4:737\n142#4:769\n142#4:770\n142#4:803\n142#4:804\n142#4:817\n142#4:830\n142#4:831\n142#4:838\n142#4:839\n142#4:840\n142#4:845\n142#4:850\n142#4:851\n142#4:880\n142#4:898\n142#4:931\n142#4:963\n142#4:968\n142#4:1006\n142#4:1007\n87#5:619\n84#5,9:620\n94#5:701\n87#5:771\n84#5,9:772\n94#5:844\n87#5:969\n83#5,10:970\n94#5:1005\n81#6,6:629\n88#6,6:644\n81#6,6:671\n88#6,6:686\n96#6:695\n96#6:700\n81#6,6:747\n88#6,6:762\n81#6,6:781\n88#6,6:796\n96#6:843\n96#6:848\n81#6,6:858\n88#6,6:873\n96#6:883\n81#6,6:909\n88#6,6:924\n81#6,6:941\n88#6,6:956\n96#6:966\n81#6,6:980\n88#6,6:995\n96#6:1004\n96#6:1010\n402#7,9:635\n411#7:650\n402#7,9:677\n411#7,3:692\n412#7,2:698\n402#7,9:753\n411#7:768\n402#7,9:787\n411#7:802\n412#7,2:841\n412#7,2:846\n402#7,9:864\n411#7:879\n412#7,2:881\n402#7,9:915\n411#7:930\n402#7,9:947\n411#7:962\n412#7,2:964\n402#7,9:986\n411#7,3:1001\n412#7,2:1008\n99#8:661\n96#8,9:662\n106#8:696\n99#8,6:852\n106#8:884\n99#8:899\n96#8,9:900\n106#8:1011\n85#9:704\n85#9:705\n85#9:706\n117#9,2:707\n85#9:709\n117#9,2:710\n85#9:712\n117#9,2:713\n85#9:715\n117#9,2:716\n70#10:738\n68#10,8:739\n77#10:849\n70#10:932\n68#10,8:933\n77#10:967\n169#11,13:885\n*S KotlinDebug\n*F\n+ 1 LoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt\n*L\n103#1:555,6\n104#1:561,6\n105#1:567,6\n106#1:573,6\n107#1:579,6\n108#1:585,6\n109#1:591,6\n110#1:597,6\n115#1:604,6\n123#1:610,6\n436#1:654,6\n193#1:718,6\n194#1:724,6\n231#1:730,6\n202#1:805,6\n214#1:811,6\n223#1:818,6\n245#1:824,6\n270#1:832,6\n111#1:603\n360#1:616\n383#1:617\n384#1:618\n425#1:651\n434#1:652\n435#1:653\n447#1:660\n469#1:697\n489#1:702\n493#1:703\n282#1:736\n284#1:737\n159#1:769\n160#1:770\n175#1:803\n183#1:804\n218#1:817\n261#1:830\n265#1:831\n271#1:838\n273#1:839\n294#1:840\n312#1:845\n387#1:850\n389#1:851\n391#1:880\n498#1:898\n504#1:931\n512#1:963\n517#1:968\n537#1:1006\n542#1:1007\n415#1:619\n415#1:620,9\n415#1:701\n155#1:771\n155#1:772,9\n155#1:844\n520#1:969\n520#1:970,10\n520#1:1005\n415#1:629,6\n415#1:644,6\n450#1:671,6\n450#1:686,6\n450#1:695\n415#1:700\n137#1:747,6\n137#1:762,6\n155#1:781,6\n155#1:796,6\n155#1:843\n137#1:848\n386#1:858,6\n386#1:873,6\n386#1:883\n497#1:909,6\n497#1:924,6\n502#1:941,6\n502#1:956,6\n502#1:966\n520#1:980,6\n520#1:995,6\n520#1:1004\n497#1:1010\n415#1:635,9\n415#1:650\n450#1:677,9\n450#1:692,3\n415#1:698,2\n137#1:753,9\n137#1:768\n155#1:787,9\n155#1:802\n155#1:841,2\n137#1:846,2\n386#1:864,9\n386#1:879\n386#1:881,2\n497#1:915,9\n497#1:930\n502#1:947,9\n502#1:962\n502#1:964,2\n520#1:986,9\n520#1:1001,3\n497#1:1008,2\n450#1:661\n450#1:662,9\n450#1:696\n386#1:852,6\n386#1:884\n497#1:899\n497#1:900,9\n497#1:1011\n101#1:704\n102#1:705\n107#1:706\n107#1:707,2\n108#1:709\n108#1:710,2\n109#1:712\n109#1:713,2\n110#1:715\n110#1:716,2\n137#1:738\n137#1:739,8\n137#1:849\n502#1:932\n502#1:933,8\n502#1:967\n437#1:885,13\n*E\n"})
public final class LoginScreenKt {
    private static final Unit AuthTextField$lambda$2(String $value, Function1 $onValueChange, String $label, Modifier $modifier, String $errorMessage, Function2 $leadingIcon, Function2 $trailingIcon, VisualTransformation $visualTransformation, KeyboardOptions $keyboardOptions, KeyboardActions $keyboardActions, int $$changed, int $$default, Composer $composer, int $force) {
        AuthTextField($value, $onValueChange, $label, $modifier, $errorMessage, $leadingIcon, $trailingIcon, $visualTransformation, $keyboardOptions, $keyboardActions, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit AuthServerError$lambda$1(String $message, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        AuthServerError($message, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit QuickLoginSection$lambda$1(List $accounts, Function1 $onQuickLogin, Function1 $onRemove, boolean $isLoading, int $$changed, Composer $composer, int $force) {
        QuickLoginSection($accounts, $onQuickLogin, $onRemove, $isLoading, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SavedAccountChip$lambda$1(SavedAccount $account, Function0 $onClick, Function0 $onRemove, boolean $enabled, int $$changed, Composer $composer, int $force) {
        SavedAccountChip($account, $onClick, $onRemove, $enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1439176551, startOffset = 4452, endOffset = 13654)
    @Composable
    private static void SharedLoginScreen(AuthViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, int $changed) {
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
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToRegister");
        Intrinsics.checkNotNullParameter(function1, "onNavigateToRecovery");
        Intrinsics.checkNotNullParameter(function2, "onLoginSuccess");
        Intrinsics.checkNotNullParameter(function3, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1439176551);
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
                ComposerKt.traceEventStart(1439176551, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen (LoginScreen.kt:99)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State savedAccounts$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSavedAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            AuthUiState authUiStateSharedLoginScreen$lambda$0 = SharedLoginScreen$lambda$0(uiState$delegate);
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new LoginScreenKt$SharedLoginScreen$1$1(viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiStateSharedLoginScreen$lambda$0;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function0 function4 = (KFunction) obj;
            boolean invalid$iv2 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState = authUiStateSharedLoginScreen$lambda$0;
                Object value$iv2 = (KFunction) new LoginScreenKt$SharedLoginScreen$2$1(viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiState;
                function4 = function4;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Function0 function5 = (KFunction) obj2;
            boolean invalid$iv3 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState2 = authUiStateSharedLoginScreen$lambda$0;
                Object it$iv4 = (KFunction) new LoginScreenKt$SharedLoginScreen$3$1(viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiState2;
                function4 = function4;
                function5 = function5;
                $composer2.updateRememberedValue(it$iv4);
                obj3 = it$iv4;
            } else {
                obj3 = it$iv3;
            }
            PremiumLoginDialogKt.PremiumLoginDialog(authUiStateSharedLoginScreen$lambda$0, function4, function5, (KFunction) obj3, $composer2, AuthUiState.$stable);
            AuthUiState authUiStateSharedLoginScreen$lambda$1 = SharedLoginScreen$lambda$0(uiState$delegate);
            boolean invalid$iv4 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new LoginScreenKt$SharedLoginScreen$4$1(viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiStateSharedLoginScreen$lambda$1;
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv5;
            }
            Function1 function6 = (KFunction) obj4;
            boolean invalid$iv5 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState3 = authUiStateSharedLoginScreen$lambda$1;
                Object value$iv4 = (KFunction) new LoginScreenKt$SharedLoginScreen$5$1(viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiState3;
                function6 = function6;
                $composer2.updateRememberedValue(value$iv4);
                obj5 = value$iv4;
            } else {
                obj5 = it$iv6;
            }
            Function0 function7 = (KFunction) obj5;
            boolean invalid$iv6 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState4 = authUiStateSharedLoginScreen$lambda$1;
                Object it$iv8 = (KFunction) new LoginScreenKt$SharedLoginScreen$6$1(viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiState4;
                function6 = function6;
                function7 = function7;
                $composer2.updateRememberedValue(it$iv8);
                obj6 = it$iv8;
            } else {
                obj6 = it$iv7;
            }
            PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog(authUiStateSharedLoginScreen$lambda$1, function6, function7, (KFunction) obj6, $composer2, AuthUiState.$stable);
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj7 = value$iv5;
            } else {
                obj7 = it$iv9;
            }
            MutableState email$delegate = (MutableState) obj7;
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                obj8 = value$iv6;
            } else {
                obj8 = it$iv10;
            }
            MutableState password$delegate = (MutableState) obj8;
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj9 = value$iv7;
            } else {
                obj9 = it$iv11;
            }
            MutableState passwordVisible$delegate = (MutableState) obj9;
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                obj10 = value$iv8;
            } else {
                obj10 = it$iv12;
            }
            MutableState validationRequested$delegate = (MutableState) obj10;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            FocusManager focusManager = (FocusManager) $composer2.consume(this_$iv);
            String emailError = AuthFormValidation.INSTANCE.emailError(SharedLoginScreen$lambda$9(email$delegate), SharedLoginScreen$lambda$18(validationRequested$delegate));
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String passwordError = AuthFormValidation.loginPasswordError(SharedLoginScreen$lambda$12(password$delegate), SharedLoginScreen$lambda$18(validationRequested$delegate));
            boolean isFormValid = AuthFormValidation.INSTANCE.isLoginValid(SharedLoginScreen$lambda$9(email$delegate), SharedLoginScreen$lambda$12(password$delegate));
            boolean invalid$iv7 = $composer2.changedInstance(focusManager) | $composer2.changed(isFormValid) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv9 = () -> {
                    return SharedLoginScreen$lambda$20$0(r0, r1, r2, r3, r4, r5);
                };
                $composer2.updateRememberedValue(value$iv9);
                obj11 = value$iv9;
            } else {
                obj11 = it$iv13;
            }
            Function0 submitLogin = (Function0) obj11;
            AuthNavEvent navTarget = SharedLoginScreen$lambda$0(uiState$delegate).getNavigationTarget();
            boolean invalid$iv8 = $composer2.changedInstance(navTarget) | (($dirty & 7168) == 2048) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (Function2) new LoginScreenKt$SharedLoginScreen$7$1(navTarget, function2, viewModel, null);
                navTarget = navTarget;
                $composer2.updateRememberedValue(value$iv10);
                obj12 = value$iv10;
            } else {
                obj12 = it$iv14;
            }
            EffectsKt.LaunchedEffect(navTarget, (Function2) obj12, $composer2, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(544761014, true, (v13, v14, v15) -> {
                return SharedLoginScreen$lambda$22(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, v13, v14, v15);
            }, $composer2, 54), $composer2, 806879232, 191);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SharedLoginScreen$lambda$23(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final AuthUiState SharedLoginScreen$lambda$0(State<AuthUiState> state) {
        return (AuthUiState) state.getValue();
    }

    private static final List<SavedAccount> SharedLoginScreen$lambda$1(State<? extends List<SavedAccount>> state) {
        return (List) state.getValue();
    }

    private static final String SharedLoginScreen$lambda$9(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SharedLoginScreen$lambda$12(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean SharedLoginScreen$lambda$15(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SharedLoginScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean SharedLoginScreen$lambda$18(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SharedLoginScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.TRUE;
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 544761014, startOffset = 6308, endOffset = 13652)
    @Composable
    private static final Unit SharedLoginScreen$lambda$22(Function0 $onBack, AuthViewModel $viewModel, String $emailError, FocusManager $focusManager, String $passwordError, Function0 $submitLogin, Function0 $onNavigateToRecovery, Function0 $onNavigateToRegister, State $savedAccounts$delegate, State $uiState$delegate, MutableState $email$delegate, MutableState $password$delegate, MutableState $passwordVisible$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(544761014, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen.<anonymous> (LoginScreen.kt:136)");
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
            BoxScope $this$SharedLoginScreen_u24lambda_u2422_u240 = BoxScopeInstance.INSTANCE;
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
            ColumnScope $this$SharedLoginScreen_u24lambda_u2422_u240_u240 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Kawaii\nAnimes", (Modifier) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineLarge(), 0L, TextUnitKt.getSp(36), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(40), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (Object) null), $composer, 6, 0, 130042);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Inicia sesión en tu cuenta", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyLarge(), $composer, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), $composer, 6);
            AnimatedVisibilityKt.AnimatedVisibility($this$SharedLoginScreen_u24lambda_u2422_u240_u240, !SharedLoginScreen$lambda$1($savedAccounts$delegate).isEmpty(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(114179682, true, (v3, v4, v5) -> {
                return SharedLoginScreen$lambda$22$0$0$0(r8, r9, r10, v3, v4, v5);
            }, $composer, 54), $composer, 1600518, 18);
            String strSharedLoginScreen$lambda$9 = SharedLoginScreen$lambda$9($email$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v2) -> {
                    return SharedLoginScreen$lambda$22$0$0$1$0(r0, r1, v2);
                };
                strSharedLoginScreen$lambda$9 = strSharedLoginScreen$lambda$9;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            String str = "Email";
            Modifier modifier = null;
            String str2 = $emailError;
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt = ComposableSingletons$LoginScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function2 = ComposableSingletons$LoginScreenKt.f7lambda$1165638363;
            Function2 function3 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getEmail-PjHm6EE(), ImeAction.Companion.getNext-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv2 = $composer.changedInstance($focusManager);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                String str3 = strSharedLoginScreen$lambda$9;
                Object value$iv2 = (v1) -> {
                    return SharedLoginScreen$lambda$22$0$0$2$0(r0, v1);
                };
                strSharedLoginScreen$lambda$9 = str3;
                function1 = function1;
                str = "Email";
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
            AuthTextField(strSharedLoginScreen$lambda$9, function1, str, modifier, str2, function2, function3, visualTransformation, keyboardOptions, new KeyboardActions((Function1) null, (Function1) null, (Function1) obj2, (Function1) null, (Function1) null, (Function1) null, 59, (DefaultConstructorMarker) null), $composer, 100860288, 200);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            String strSharedLoginScreen$lambda$12 = SharedLoginScreen$lambda$12($password$delegate);
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v2) -> {
                    return SharedLoginScreen$lambda$22$0$0$3$0(r0, r1, v2);
                };
                strSharedLoginScreen$lambda$12 = strSharedLoginScreen$lambda$12;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function4 = (Function1) obj3;
            String str4 = "Contraseña";
            Modifier modifier2 = null;
            String str5 = $passwordError;
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt2 = ComposableSingletons$LoginScreenKt.INSTANCE;
            Function2<Composer, Integer, Unit> function5 = ComposableSingletons$LoginScreenKt.f8lambda$212768562;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-162083569, true, (v1, v2) -> {
                return SharedLoginScreen$lambda$22$0$0$4(r8, v1, v2);
            }, $composer, 54);
            VisualTransformation none = SharedLoginScreen$lambda$15($passwordVisible$delegate) ? VisualTransformation.Companion.getNone() : new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getPassword-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            boolean invalid$iv4 = $composer.changed($submitLogin);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                String str6 = strSharedLoginScreen$lambda$12;
                Object value$iv4 = (v1) -> {
                    return SharedLoginScreen$lambda$22$0$0$5$0(r0, v1);
                };
                strSharedLoginScreen$lambda$12 = str6;
                function4 = function4;
                str4 = "Contraseña";
                modifier2 = null;
                str5 = str5;
                function5 = function5;
                function2RememberComposableLambda = function2RememberComposableLambda;
                none = none;
                keyboardOptions2 = keyboardOptions2;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            AuthTextField(strSharedLoginScreen$lambda$12, function4, str4, modifier2, str5, function5, function2RememberComposableLambda, none, keyboardOptions2, new KeyboardActions((Function1) obj4, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62, (DefaultConstructorMarker) null), $composer, 102433152, 8);
            Modifier modifierAlign = $this$SharedLoginScreen_u24lambda_u2422_u240_u240.align(Modifier.Companion, Alignment.Companion.getEnd());
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt3 = ComposableSingletons$LoginScreenKt.INSTANCE;
            ButtonKt.TextButton($onNavigateToRecovery, modifierAlign, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LoginScreenKt.lambda$253920733, $composer, 805306368, 508);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            String error = SharedLoginScreen$lambda$0($uiState$delegate).getError();
            if (error == null) {
                $composer.startReplaceGroup(-1102301601);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1102301600);
                AuthServerError(error, null, $composer, 0, 2);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            boolean invalid$iv5 = $composer.changed($submitLogin);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return SharedLoginScreen$lambda$22$0$0$7$0(r0);
                };
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            ButtonKt.Button((Function0) obj5, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f)), !SharedLoginScreen$lambda$0($uiState$delegate).isLoading(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, $composer, 24624, 8), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1226948534, true, (v1, v2, v3) -> {
                return SharedLoginScreen$lambda$22$0$0$8(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306416, 480);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt4 = ComposableSingletons$LoginScreenKt.INSTANCE;
            ButtonKt.TextButton($onNavigateToRegister, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LoginScreenKt.f9lambda$1816077434, $composer, 805306368, 510);
            $composer.endNode();
            Modifier modifier3 = PaddingKt.padding-3ABfNKs(WindowInsetsPadding_skikoKt.statusBarsPadding($this$SharedLoginScreen_u24lambda_u2422_u240.align(Modifier.Companion, Alignment.Companion.getTopStart())), Dp.constructor-impl(8.0f));
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt5 = ComposableSingletons$LoginScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, modifier3, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$LoginScreenKt.f10lambda$1406691694, $composer, 1572864, 60);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 114179682, startOffset = 8273, endOffset = 8600)
    @Composable
    private static final Unit SharedLoginScreen$lambda$22$0$0$0(AuthViewModel $viewModel, State $savedAccounts$delegate, State $uiState$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(114179682, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:190)");
            }
            List<SavedAccount> listSharedLoginScreen$lambda$1 = SharedLoginScreen$lambda$1($savedAccounts$delegate);
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return SharedLoginScreen$lambda$22$0$0$0$0$0(r0, v1);
                };
                listSharedLoginScreen$lambda$1 = listSharedLoginScreen$lambda$1;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Function1 function1 = (Function1) obj;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                List<SavedAccount> list = listSharedLoginScreen$lambda$1;
                Object value$iv2 = (v1) -> {
                    return SharedLoginScreen$lambda$22$0$0$0$1$0(r0, v1);
                };
                listSharedLoginScreen$lambda$1 = list;
                function1 = function1;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            QuickLoginSection(listSharedLoginScreen$lambda$1, function1, (Function1) obj2, SharedLoginScreen$lambda$0($uiState$delegate).isLoading(), $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$0$0$0(AuthViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.quickLogin(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$0$1$0(AuthViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.removeSavedAccount(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$2$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -162083569, startOffset = 9899, endOffset = 10398)
    @Composable
    private static final Unit SharedLoginScreen$lambda$22$0$0$4(MutableState $passwordVisible$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162083569, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:230)");
            }
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return SharedLoginScreen$lambda$22$0$0$4$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            IconButtonKt.IconButton((Function0) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1129823533, true, (v1, v2) -> {
                return SharedLoginScreen$lambda$22$0$0$4$1(r8, v1, v2);
            }, $composer, 54), $composer, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1129823533, startOffset = 9986, endOffset = 10376)
    @Composable
    private static final Unit SharedLoginScreen$lambda$22$0$0$4$1(MutableState $passwordVisible$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1129823533, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:231)");
            }
            IconKt.Icon-ww6aTOc(SharedLoginScreen$lambda$15($passwordVisible$delegate) ? VisibilityOffKt.getVisibilityOff(Icons.Filled.INSTANCE) : VisibilityKt.getVisibility(Icons.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_toggle_password(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$5$0(Function0 $submitLogin, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $submitLogin.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$7$0(Function0 $submitLogin) {
        $submitLogin.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1226948534, startOffset = 12086, endOffset = 12654)
    @Composable
    private static final Unit SharedLoginScreen$lambda$22$0$0$8(State $uiState$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1226948534, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:279)");
            }
            if (SharedLoginScreen$lambda$0($uiState$delegate).isLoading()) {
                $composer.startReplaceGroup(-1852034794);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), Color.Companion.getBlack-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1851773433);
                TextKt.Text-Nvy7gAk("Iniciar Sesión", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:104:0x0206  */
    /* JADX WARN: Code duplicated, block: B:107:0x0211  */
    /* JADX WARN: Code duplicated, block: B:110:0x021c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0228  */
    /* JADX WARN: Code duplicated, block: B:116:0x0239  */
    /* JADX WARN: Code duplicated, block: B:119:0x024a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0258  */
    /* JADX WARN: Code duplicated, block: B:125:0x0267  */
    /* JADX WARN: Code duplicated, block: B:126:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0276  */
    /* JADX WARN: Code duplicated, block: B:130:0x028a  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:137:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:140:0x0417 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Code duplicated, block: B:78:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0198  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ef  */
    @FunctionKeyMeta(key = 599148517, startOffset = 13747, endOffset = 15337)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void AuthTextField(String value, Function1<? super String, Unit> function1, String label, Modifier modifier, String errorMessage, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        String message;
        Function2 function4;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer2 = $composer.startRestartGroup(599148517);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(label) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(errorMessage)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i8 = $dirty;
                            if ($composer2.changedInstance(function3)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                        }
                        if ((i & 128) != 0) {
                            if (($changed & User32.WS_CAPTION) == 0) {
                                i10 = $dirty;
                                if ($composer2.changed(visualTransformation)) {
                                    i11 = 8388608;
                                } else {
                                    i11 = 4194304;
                                }
                            }
                            if ((i & 256) != 0) {
                                if (($changed & 100663296) == 0) {
                                    i12 = $dirty;
                                    if ($composer2.changed(keyboardOptions)) {
                                        i13 = 67108864;
                                    } else {
                                        i13 = 33554432;
                                    }
                                }
                                if ((i & 512) != 0) {
                                    if (($changed & 805306368) == 0) {
                                        i14 = $dirty;
                                        if ($composer2.changed(keyboardActions)) {
                                            i15 = 536870912;
                                        } else {
                                            i15 = 268435456;
                                        }
                                    }
                                    if (($dirty & 306783379) != 306783378) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                                        if ((i & 8) != 0) {
                                            modifier = (Modifier) Modifier.Companion;
                                        }
                                        if ((i & 16) != 0) {
                                            errorMessage = null;
                                        }
                                        if ((i & 32) != 0) {
                                            function2 = null;
                                        }
                                        if ((i & 64) != 0) {
                                            function3 = null;
                                        }
                                        if ((i & 128) != 0) {
                                            visualTransformation = VisualTransformation.Companion.getNone();
                                        }
                                        if ((i & 256) != 0) {
                                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                                        }
                                        if ((i & 512) != 0) {
                                            keyboardActions = KeyboardActions.Companion.getDefault();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                        }
                                        if (errorMessage != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        boolean z3 = z2;
                                        message = errorMessage;
                                        if (message == null) {
                                            $composer2.startReplaceGroup(-649731363);
                                            $composer2.endReplaceGroup();
                                            function4 = null;
                                        } else {
                                            $composer2.startReplaceGroup(-649731362);
                                            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                                return AuthTextField$lambda$0$0(r2, v1, v2);
                                            }, $composer2, 54);
                                            $composer2.endReplaceGroup();
                                            function4 = function2RememberComposableLambda;
                                        }
                                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                            return AuthTextField$lambda$1(r8, v1, v2);
                                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z3, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                    } else {
                                        $composer2.skipToGroupEnd();
                                    }
                                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                        Modifier modifier2 = modifier;
                                        String str = errorMessage;
                                        Function2<? super Composer, ? super Integer, Unit> function5 = function2;
                                        Function2<? super Composer, ? super Integer, Unit> function6 = function3;
                                        VisualTransformation visualTransformation2 = visualTransformation;
                                        KeyboardOptions keyboardOptions2 = keyboardOptions;
                                        KeyboardActions keyboardActions2 = keyboardActions;
                                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                        });
                                    }
                                }
                                i14 = $dirty;
                                i15 = 805306368;
                                $dirty = i14 | i15;
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z4 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda2;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z4, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier3 = modifier;
                                    String str2 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function7 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function8 = function3;
                                    VisualTransformation visualTransformation3 = visualTransformation;
                                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                                    KeyboardActions keyboardActions3 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i12 = $dirty;
                            i13 = 100663296;
                            $dirty = i12 | i13;
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z5 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda3;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z5, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier4 = modifier;
                                    String str3 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function9 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function10 = function3;
                                    VisualTransformation visualTransformation4 = visualTransformation;
                                    KeyboardOptions keyboardOptions4 = keyboardOptions;
                                    KeyboardActions keyboardActions4 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z6 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda4;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z6, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier5 = modifier;
                                String str4 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function12 = function3;
                                VisualTransformation visualTransformation5 = visualTransformation;
                                KeyboardOptions keyboardOptions5 = keyboardOptions;
                                KeyboardActions keyboardActions5 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i10 = $dirty;
                        i11 = User32.WS_CAPTION;
                        $dirty = i10 | i11;
                        if ((i & 256) != 0) {
                            if (($changed & 100663296) == 0) {
                                i12 = $dirty;
                                if ($composer2.changed(keyboardOptions)) {
                                    i13 = 67108864;
                                } else {
                                    i13 = 33554432;
                                }
                            }
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z7 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda5;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z7, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier6 = modifier;
                                    String str5 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function13 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function14 = function3;
                                    VisualTransformation visualTransformation6 = visualTransformation;
                                    KeyboardOptions keyboardOptions6 = keyboardOptions;
                                    KeyboardActions keyboardActions6 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z8 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda6;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z8, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier7 = modifier;
                                String str6 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function16 = function3;
                                VisualTransformation visualTransformation7 = visualTransformation;
                                KeyboardOptions keyboardOptions7 = keyboardOptions;
                                KeyboardActions keyboardActions7 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i12 = $dirty;
                        i13 = 100663296;
                        $dirty = i12 | i13;
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z9 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda7;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z9, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier8 = modifier;
                                String str7 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function17 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function18 = function3;
                                VisualTransformation visualTransformation8 = visualTransformation;
                                KeyboardOptions keyboardOptions8 = keyboardOptions;
                                KeyboardActions keyboardActions8 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z10 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda8;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z10, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier9 = modifier;
                            String str8 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function19 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function110 = function3;
                            VisualTransformation visualTransformation9 = visualTransformation;
                            KeyboardOptions keyboardOptions9 = keyboardOptions;
                            KeyboardActions keyboardActions9 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 1572864;
                    $dirty = i8 | i9;
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(visualTransformation)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if ((i & 256) != 0) {
                            if (($changed & 100663296) == 0) {
                                i12 = $dirty;
                                if ($composer2.changed(keyboardOptions)) {
                                    i13 = 67108864;
                                } else {
                                    i13 = 33554432;
                                }
                            }
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z11 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda9;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier10 = modifier;
                                    String str9 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function111 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function112 = function3;
                                    VisualTransformation visualTransformation10 = visualTransformation;
                                    KeyboardOptions keyboardOptions10 = keyboardOptions;
                                    KeyboardActions keyboardActions10 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z12 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda10;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z12, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier11 = modifier;
                                String str10 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function113 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function114 = function3;
                                VisualTransformation visualTransformation11 = visualTransformation;
                                KeyboardOptions keyboardOptions11 = keyboardOptions;
                                KeyboardActions keyboardActions11 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i12 = $dirty;
                        i13 = 100663296;
                        $dirty = i12 | i13;
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z13 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda11;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z13, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier12 = modifier;
                                String str11 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function115 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function116 = function3;
                                VisualTransformation visualTransformation12 = visualTransformation;
                                KeyboardOptions keyboardOptions12 = keyboardOptions;
                                KeyboardActions keyboardActions12 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z14 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda12;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z14, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier13 = modifier;
                            String str12 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function118 = function3;
                            VisualTransformation visualTransformation13 = visualTransformation;
                            KeyboardOptions keyboardOptions13 = keyboardOptions;
                            KeyboardActions keyboardActions13 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z15 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda13;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z15, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier14 = modifier;
                                String str13 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function119 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function1110 = function3;
                                VisualTransformation visualTransformation14 = visualTransformation;
                                KeyboardOptions keyboardOptions14 = keyboardOptions;
                                KeyboardActions keyboardActions14 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z16 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda14;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z16, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier15 = modifier;
                            String str14 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1112 = function3;
                            VisualTransformation visualTransformation15 = visualTransformation;
                            KeyboardOptions keyboardOptions15 = keyboardOptions;
                            KeyboardActions keyboardActions15 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z17 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda15;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z17, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier16 = modifier;
                            String str15 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1114 = function3;
                            VisualTransformation visualTransformation16 = visualTransformation;
                            KeyboardOptions keyboardOptions16 = keyboardOptions;
                            KeyboardActions keyboardActions16 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z18 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda16 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda16;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z18, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier17 = modifier;
                        String str16 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1116 = function3;
                        VisualTransformation visualTransformation17 = visualTransformation;
                        KeyboardOptions keyboardOptions17 = keyboardOptions;
                        KeyboardActions keyboardActions17 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(visualTransformation)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if ((i & 256) != 0) {
                            if (($changed & 100663296) == 0) {
                                i12 = $dirty;
                                if ($composer2.changed(keyboardOptions)) {
                                    i13 = 67108864;
                                } else {
                                    i13 = 33554432;
                                }
                            }
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z19 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda17 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda17;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z19, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier18 = modifier;
                                    String str17 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function1117 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function1118 = function3;
                                    VisualTransformation visualTransformation18 = visualTransformation;
                                    KeyboardOptions keyboardOptions18 = keyboardOptions;
                                    KeyboardActions keyboardActions18 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z110 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda18 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda18;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier19 = modifier;
                                String str18 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function1119 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11110 = function3;
                                VisualTransformation visualTransformation19 = visualTransformation;
                                KeyboardOptions keyboardOptions19 = keyboardOptions;
                                KeyboardActions keyboardActions19 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i12 = $dirty;
                        i13 = 100663296;
                        $dirty = i12 | i13;
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z111 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda19 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda19;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier110 = modifier;
                                String str19 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11112 = function3;
                                VisualTransformation visualTransformation110 = visualTransformation;
                                KeyboardOptions keyboardOptions110 = keyboardOptions;
                                KeyboardActions keyboardActions110 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z112 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda110;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111 = modifier;
                            String str110 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11114 = function3;
                            VisualTransformation visualTransformation111 = visualTransformation;
                            KeyboardOptions keyboardOptions111 = keyboardOptions;
                            KeyboardActions keyboardActions111 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z113 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda111;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier112 = modifier;
                                String str111 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11115 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11116 = function3;
                                VisualTransformation visualTransformation112 = visualTransformation;
                                KeyboardOptions keyboardOptions112 = keyboardOptions;
                                KeyboardActions keyboardActions112 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z114 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda112;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier113 = modifier;
                            String str112 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11118 = function3;
                            VisualTransformation visualTransformation113 = visualTransformation;
                            KeyboardOptions keyboardOptions113 = keyboardOptions;
                            KeyboardActions keyboardActions113 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z115 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda113;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier114 = modifier;
                            String str113 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111110 = function3;
                            VisualTransformation visualTransformation114 = visualTransformation;
                            KeyboardOptions keyboardOptions114 = keyboardOptions;
                            KeyboardActions keyboardActions114 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z116 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda114;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier115 = modifier;
                        String str114 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111112 = function3;
                        VisualTransformation visualTransformation115 = visualTransformation;
                        KeyboardOptions keyboardOptions115 = keyboardOptions;
                        KeyboardActions keyboardActions115 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z117 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda115;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier116 = modifier;
                                String str115 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function111113 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function111114 = function3;
                                VisualTransformation visualTransformation116 = visualTransformation;
                                KeyboardOptions keyboardOptions116 = keyboardOptions;
                                KeyboardActions keyboardActions116 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z118 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda116;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier117 = modifier;
                            String str116 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111115 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111116 = function3;
                            VisualTransformation visualTransformation117 = visualTransformation;
                            KeyboardOptions keyboardOptions117 = keyboardOptions;
                            KeyboardActions keyboardActions117 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z119 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda117;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier118 = modifier;
                            String str117 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111118 = function3;
                            VisualTransformation visualTransformation118 = visualTransformation;
                            KeyboardOptions keyboardOptions118 = keyboardOptions;
                            KeyboardActions keyboardActions118 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1110 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda118;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier119 = modifier;
                        String str118 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111119 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111110 = function3;
                        VisualTransformation visualTransformation119 = visualTransformation;
                        KeyboardOptions keyboardOptions119 = keyboardOptions;
                        KeyboardActions keyboardActions119 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z1111 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda119;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1110 = modifier;
                            String str119 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111112 = function3;
                            VisualTransformation visualTransformation1110 = visualTransformation;
                            KeyboardOptions keyboardOptions1110 = keyboardOptions;
                            KeyboardActions keyboardActions1110 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1112 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1110;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111 = modifier;
                        String str1110 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111114 = function3;
                        VisualTransformation visualTransformation1111 = visualTransformation;
                        KeyboardOptions keyboardOptions1111 = keyboardOptions;
                        KeyboardActions keyboardActions1111 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1113 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1112 = modifier;
                        String str1111 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111116 = function3;
                        VisualTransformation visualTransformation1112 = visualTransformation;
                        KeyboardOptions keyboardOptions1112 = keyboardOptions;
                        KeyboardActions keyboardActions1112 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1114 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1112;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1113 = modifier;
                    String str1112 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111117 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111118 = function3;
                    VisualTransformation visualTransformation1113 = visualTransformation;
                    KeyboardOptions keyboardOptions1113 = keyboardOptions;
                    KeyboardActions keyboardActions1113 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(visualTransformation)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if ((i & 256) != 0) {
                            if (($changed & 100663296) == 0) {
                                i12 = $dirty;
                                if ($composer2.changed(keyboardOptions)) {
                                    i13 = 67108864;
                                } else {
                                    i13 = 33554432;
                                }
                            }
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z1115 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda1113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda1113;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier1114 = modifier;
                                    String str1113 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function1111119 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function11111110 = function3;
                                    VisualTransformation visualTransformation1114 = visualTransformation;
                                    KeyboardOptions keyboardOptions1114 = keyboardOptions;
                                    KeyboardActions keyboardActions1114 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1116 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1114;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1115 = modifier;
                                String str1114 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111112 = function3;
                                VisualTransformation visualTransformation1115 = visualTransformation;
                                KeyboardOptions keyboardOptions1115 = keyboardOptions;
                                KeyboardActions keyboardActions1115 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i12 = $dirty;
                        i13 = 100663296;
                        $dirty = i12 | i13;
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1117 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1115;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1116 = modifier;
                                String str1115 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111113 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111114 = function3;
                                VisualTransformation visualTransformation1116 = visualTransformation;
                                KeyboardOptions keyboardOptions1116 = keyboardOptions;
                                KeyboardActions keyboardActions1116 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z1118 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1116;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1117 = modifier;
                            String str1116 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111115 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11111116 = function3;
                            VisualTransformation visualTransformation1117 = visualTransformation;
                            KeyboardOptions keyboardOptions1117 = keyboardOptions;
                            KeyboardActions keyboardActions1117 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1119 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1117;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1118 = modifier;
                                String str1117 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111117 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111118 = function3;
                                VisualTransformation visualTransformation1118 = visualTransformation;
                                KeyboardOptions keyboardOptions1118 = keyboardOptions;
                                KeyboardActions keyboardActions1118 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11110 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1118;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1119 = modifier;
                            String str1118 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111110 = function3;
                            VisualTransformation visualTransformation1119 = visualTransformation;
                            KeyboardOptions keyboardOptions1119 = keyboardOptions;
                            KeyboardActions keyboardActions1119 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1119;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11110 = modifier;
                            String str1119 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111112 = function3;
                            VisualTransformation visualTransformation11110 = visualTransformation;
                            KeyboardOptions keyboardOptions11110 = keyboardOptions;
                            KeyboardActions keyboardActions11110 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11112 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11110;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111 = modifier;
                        String str11110 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111114 = function3;
                        VisualTransformation visualTransformation11111 = visualTransformation;
                        KeyboardOptions keyboardOptions11111 = keyboardOptions;
                        KeyboardActions keyboardActions11111 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z11113 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda11111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda11111;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier11112 = modifier;
                                String str11111 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function111111115 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function111111116 = function3;
                                VisualTransformation visualTransformation11112 = visualTransformation;
                                KeyboardOptions keyboardOptions11112 = keyboardOptions;
                                KeyboardActions keyboardActions11112 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11114 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11112;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11113 = modifier;
                            String str11112 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111118 = function3;
                            VisualTransformation visualTransformation11113 = visualTransformation;
                            KeyboardOptions keyboardOptions11113 = keyboardOptions;
                            KeyboardActions keyboardActions11113 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11115 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11113;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11114 = modifier;
                            String str11113 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111110 = function3;
                            VisualTransformation visualTransformation11114 = visualTransformation;
                            KeyboardOptions keyboardOptions11114 = keyboardOptions;
                            KeyboardActions keyboardActions11114 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11116 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11114;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11115 = modifier;
                        String str11114 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111112 = function3;
                        VisualTransformation visualTransformation11115 = visualTransformation;
                        KeyboardOptions keyboardOptions11115 = keyboardOptions;
                        KeyboardActions keyboardActions11115 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11117 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11115;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11116 = modifier;
                            String str11115 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111114 = function3;
                            VisualTransformation visualTransformation11116 = visualTransformation;
                            KeyboardOptions keyboardOptions11116 = keyboardOptions;
                            KeyboardActions keyboardActions11116 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11118 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11116;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11117 = modifier;
                        String str11116 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111116 = function3;
                        VisualTransformation visualTransformation11117 = visualTransformation;
                        KeyboardOptions keyboardOptions11117 = keyboardOptions;
                        KeyboardActions keyboardActions11117 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11119 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11117;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11118 = modifier;
                        String str11117 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111118 = function3;
                        VisualTransformation visualTransformation11118 = visualTransformation;
                        KeyboardOptions keyboardOptions11118 = keyboardOptions;
                        KeyboardActions keyboardActions11118 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111110 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda11118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda11118;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11119 = modifier;
                    String str11118 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111110 = function3;
                    VisualTransformation visualTransformation11119 = visualTransformation;
                    KeyboardOptions keyboardOptions11119 = keyboardOptions;
                    KeyboardActions keyboardActions11119 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z111111 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda11119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda11119;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier111110 = modifier;
                                String str11119 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111111112 = function3;
                                VisualTransformation visualTransformation111110 = visualTransformation;
                                KeyboardOptions keyboardOptions111110 = keyboardOptions;
                                KeyboardActions keyboardActions111110 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111112 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111110;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111111 = modifier;
                            String str111110 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11111111114 = function3;
                            VisualTransformation visualTransformation111111 = visualTransformation;
                            KeyboardOptions keyboardOptions111111 = keyboardOptions;
                            KeyboardActions keyboardActions111111 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111113 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111112 = modifier;
                            String str111111 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111115 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11111111116 = function3;
                            VisualTransformation visualTransformation111112 = visualTransformation;
                            KeyboardOptions keyboardOptions111112 = keyboardOptions;
                            KeyboardActions keyboardActions111112 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111114 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111112;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111113 = modifier;
                        String str111112 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function11111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111118 = function3;
                        VisualTransformation visualTransformation111113 = visualTransformation;
                        KeyboardOptions keyboardOptions111113 = keyboardOptions;
                        KeyboardActions keyboardActions111113 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111115 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111113;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111114 = modifier;
                            String str111113 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111110 = function3;
                            VisualTransformation visualTransformation111114 = visualTransformation;
                            KeyboardOptions keyboardOptions111114 = keyboardOptions;
                            KeyboardActions keyboardActions111114 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111116 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111114;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111115 = modifier;
                        String str111114 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111112 = function3;
                        VisualTransformation visualTransformation111115 = visualTransformation;
                        KeyboardOptions keyboardOptions111115 = keyboardOptions;
                        KeyboardActions keyboardActions111115 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111117 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111115;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111116 = modifier;
                        String str111115 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111114 = function3;
                        VisualTransformation visualTransformation111116 = visualTransformation;
                        KeyboardOptions keyboardOptions111116 = keyboardOptions;
                        KeyboardActions keyboardActions111116 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111118 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111116;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111117 = modifier;
                    String str111116 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function111111111115 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function111111111116 = function3;
                    VisualTransformation visualTransformation111117 = visualTransformation;
                    KeyboardOptions keyboardOptions111117 = keyboardOptions;
                    KeyboardActions keyboardActions111117 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(visualTransformation)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111119 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111117;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111118 = modifier;
                            String str111117 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111118 = function3;
                            VisualTransformation visualTransformation111118 = visualTransformation;
                            KeyboardOptions keyboardOptions111118 = keyboardOptions;
                            KeyboardActions keyboardActions111118 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111110 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111118;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111119 = modifier;
                        String str111118 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111119 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111110 = function3;
                        VisualTransformation visualTransformation111119 = visualTransformation;
                        KeyboardOptions keyboardOptions111119 = keyboardOptions;
                        KeyboardActions keyboardActions111119 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111111 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111119;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111110 = modifier;
                        String str111119 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111112 = function3;
                        VisualTransformation visualTransformation1111110 = visualTransformation;
                        KeyboardOptions keyboardOptions1111110 = keyboardOptions;
                        KeyboardActions keyboardActions1111110 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111112 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111110;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111 = modifier;
                    String str1111110 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111113 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111114 = function3;
                    VisualTransformation visualTransformation1111111 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111 = keyboardOptions;
                    KeyboardActions keyboardActions1111111 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i12 = $dirty;
                    if ($composer2.changed(keyboardOptions)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111113 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111111;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111112 = modifier;
                        String str1111111 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111116 = function3;
                        VisualTransformation visualTransformation1111112 = visualTransformation;
                        KeyboardOptions keyboardOptions1111112 = keyboardOptions;
                        KeyboardActions keyboardActions1111112 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111114 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111112;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111113 = modifier;
                    String str1111112 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111117 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111118 = function3;
                    VisualTransformation visualTransformation1111113 = visualTransformation;
                    KeyboardOptions keyboardOptions1111113 = keyboardOptions;
                    KeyboardActions keyboardActions1111113 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i12 = $dirty;
            i13 = 100663296;
            $dirty = i12 | i13;
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111115 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111113;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111114 = modifier;
                    String str1111113 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111110 = function3;
                    VisualTransformation visualTransformation1111114 = visualTransformation;
                    KeyboardOptions keyboardOptions1111114 = keyboardOptions;
                    KeyboardActions keyboardActions1111114 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111116 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111114;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111115 = modifier;
                String str1111114 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111112 = function3;
                VisualTransformation visualTransformation1111115 = visualTransformation;
                KeyboardOptions keyboardOptions1111115 = keyboardOptions;
                KeyboardActions keyboardActions1111115 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(errorMessage)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(visualTransformation)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if ((i & 256) != 0) {
                            if (($changed & 100663296) == 0) {
                                i12 = $dirty;
                                if ($composer2.changed(keyboardOptions)) {
                                    i13 = 67108864;
                                } else {
                                    i13 = 33554432;
                                }
                            }
                            if ((i & 512) != 0) {
                                if (($changed & 805306368) == 0) {
                                    i14 = $dirty;
                                    if ($composer2.changed(keyboardActions)) {
                                        i15 = 536870912;
                                    } else {
                                        i15 = 268435456;
                                    }
                                }
                                if (($dirty & 306783379) != 306783378) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ($composer2.shouldExecute(z, $dirty & 1)) {
                                    if ((i & 8) != 0) {
                                        modifier = (Modifier) Modifier.Companion;
                                    }
                                    if ((i & 16) != 0) {
                                        errorMessage = null;
                                    }
                                    if ((i & 32) != 0) {
                                        function2 = null;
                                    }
                                    if ((i & 64) != 0) {
                                        function3 = null;
                                    }
                                    if ((i & 128) != 0) {
                                        visualTransformation = VisualTransformation.Companion.getNone();
                                    }
                                    if ((i & 256) != 0) {
                                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                                    }
                                    if ((i & 512) != 0) {
                                        keyboardActions = KeyboardActions.Companion.getDefault();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                    }
                                    if (errorMessage != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z1111117 = z2;
                                    message = errorMessage;
                                    if (message == null) {
                                        $composer2.startReplaceGroup(-649731363);
                                        $composer2.endReplaceGroup();
                                        function4 = null;
                                    } else {
                                        $composer2.startReplaceGroup(-649731362);
                                        Function2 function2RememberComposableLambda1111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                            return AuthTextField$lambda$0$0(r2, v1, v2);
                                        }, $composer2, 54);
                                        $composer2.endReplaceGroup();
                                        function4 = function2RememberComposableLambda1111115;
                                    }
                                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                        return AuthTextField$lambda$1(r8, v1, v2);
                                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    Modifier modifier1111116 = modifier;
                                    String str1111115 = errorMessage;
                                    Function2<? super Composer, ? super Integer, Unit> function11111111111113 = function2;
                                    Function2<? super Composer, ? super Integer, Unit> function11111111111114 = function3;
                                    VisualTransformation visualTransformation1111116 = visualTransformation;
                                    KeyboardOptions keyboardOptions1111116 = keyboardOptions;
                                    KeyboardActions keyboardActions1111116 = keyboardActions;
                                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                    });
                                }
                            }
                            i14 = $dirty;
                            i15 = 805306368;
                            $dirty = i14 | i15;
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1111118 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1111116;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1111117 = modifier;
                                String str1111116 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111115 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111116 = function3;
                                VisualTransformation visualTransformation1111117 = visualTransformation;
                                KeyboardOptions keyboardOptions1111117 = keyboardOptions;
                                KeyboardActions keyboardActions1111117 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i12 = $dirty;
                        i13 = 100663296;
                        $dirty = i12 | i13;
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1111119 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1111117;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1111118 = modifier;
                                String str1111117 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111117 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111118 = function3;
                                VisualTransformation visualTransformation1111118 = visualTransformation;
                                KeyboardOptions keyboardOptions1111118 = keyboardOptions;
                                KeyboardActions keyboardActions1111118 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111110 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1111118;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1111119 = modifier;
                            String str1111118 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111110 = function3;
                            VisualTransformation visualTransformation1111119 = visualTransformation;
                            KeyboardOptions keyboardOptions1111119 = keyboardOptions;
                            KeyboardActions keyboardActions1111119 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z11111111 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1111119;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier11111110 = modifier;
                                String str1111119 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function111111111111111 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function111111111111112 = function3;
                                VisualTransformation visualTransformation11111110 = visualTransformation;
                                KeyboardOptions keyboardOptions11111110 = keyboardOptions;
                                KeyboardActions keyboardActions11111110 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111112 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111110;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111111 = modifier;
                            String str11111110 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111114 = function3;
                            VisualTransformation visualTransformation11111111 = visualTransformation;
                            KeyboardOptions keyboardOptions11111111 = keyboardOptions;
                            KeyboardActions keyboardActions11111111 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111113 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111111;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111112 = modifier;
                            String str11111111 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111115 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111116 = function3;
                            VisualTransformation visualTransformation11111112 = visualTransformation;
                            KeyboardOptions keyboardOptions11111112 = keyboardOptions;
                            KeyboardActions keyboardActions11111112 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111114 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111112;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111113 = modifier;
                        String str11111112 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111118 = function3;
                        VisualTransformation visualTransformation11111113 = visualTransformation;
                        KeyboardOptions keyboardOptions11111113 = keyboardOptions;
                        KeyboardActions keyboardActions11111113 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z11111115 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda11111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda11111113;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier11111114 = modifier;
                                String str11111113 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function111111111111119 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function1111111111111110 = function3;
                                VisualTransformation visualTransformation11111114 = visualTransformation;
                                KeyboardOptions keyboardOptions11111114 = keyboardOptions;
                                KeyboardActions keyboardActions11111114 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111116 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111114;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111115 = modifier;
                            String str11111114 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111112 = function3;
                            VisualTransformation visualTransformation11111115 = visualTransformation;
                            KeyboardOptions keyboardOptions11111115 = keyboardOptions;
                            KeyboardActions keyboardActions11111115 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111117 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111115;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111116 = modifier;
                            String str11111115 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111114 = function3;
                            VisualTransformation visualTransformation11111116 = visualTransformation;
                            KeyboardOptions keyboardOptions11111116 = keyboardOptions;
                            KeyboardActions keyboardActions11111116 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111118 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111116;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111117 = modifier;
                        String str11111116 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111116 = function3;
                        VisualTransformation visualTransformation11111117 = visualTransformation;
                        KeyboardOptions keyboardOptions11111117 = keyboardOptions;
                        KeyboardActions keyboardActions11111117 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111119 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111117;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111118 = modifier;
                            String str11111117 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111118 = function3;
                            VisualTransformation visualTransformation11111118 = visualTransformation;
                            KeyboardOptions keyboardOptions11111118 = keyboardOptions;
                            KeyboardActions keyboardActions11111118 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111110 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111118;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111119 = modifier;
                        String str11111118 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111119 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111110 = function3;
                        VisualTransformation visualTransformation11111119 = visualTransformation;
                        KeyboardOptions keyboardOptions11111119 = keyboardOptions;
                        KeyboardActions keyboardActions11111119 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111111 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111119;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111110 = modifier;
                        String str11111119 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111112 = function3;
                        VisualTransformation visualTransformation111111110 = visualTransformation;
                        KeyboardOptions keyboardOptions111111110 = keyboardOptions;
                        KeyboardActions keyboardActions111111110 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111111112 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111110;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111111 = modifier;
                    String str111111110 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111113 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111114 = function3;
                    VisualTransformation visualTransformation111111111 = visualTransformation;
                    KeyboardOptions keyboardOptions111111111 = keyboardOptions;
                    KeyboardActions keyboardActions111111111 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z111111113 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda111111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda111111111;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier111111112 = modifier;
                                String str111111111 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111111115 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111111116 = function3;
                                VisualTransformation visualTransformation111111112 = visualTransformation;
                                KeyboardOptions keyboardOptions111111112 = keyboardOptions;
                                KeyboardActions keyboardActions111111112 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111111114 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111112;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111111113 = modifier;
                            String str111111112 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111111117 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111111118 = function3;
                            VisualTransformation visualTransformation111111113 = visualTransformation;
                            KeyboardOptions keyboardOptions111111113 = keyboardOptions;
                            KeyboardActions keyboardActions111111113 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111111115 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111113;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111111114 = modifier;
                            String str111111113 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111110 = function3;
                            VisualTransformation visualTransformation111111114 = visualTransformation;
                            KeyboardOptions keyboardOptions111111114 = keyboardOptions;
                            KeyboardActions keyboardActions111111114 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111116 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111114;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111115 = modifier;
                        String str111111114 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111112 = function3;
                        VisualTransformation visualTransformation111111115 = visualTransformation;
                        KeyboardOptions keyboardOptions111111115 = keyboardOptions;
                        KeyboardActions keyboardActions111111115 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111111117 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111115;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111111116 = modifier;
                            String str111111115 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111114 = function3;
                            VisualTransformation visualTransformation111111116 = visualTransformation;
                            KeyboardOptions keyboardOptions111111116 = keyboardOptions;
                            KeyboardActions keyboardActions111111116 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111118 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111116;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111117 = modifier;
                        String str111111116 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111116 = function3;
                        VisualTransformation visualTransformation111111117 = visualTransformation;
                        KeyboardOptions keyboardOptions111111117 = keyboardOptions;
                        KeyboardActions keyboardActions111111117 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111119 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111117;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111118 = modifier;
                        String str111111117 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111118 = function3;
                        VisualTransformation visualTransformation111111118 = visualTransformation;
                        KeyboardOptions keyboardOptions111111118 = keyboardOptions;
                        KeyboardActions keyboardActions111111118 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111110 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111118;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111119 = modifier;
                    String str111111118 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function111111111111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111110 = function3;
                    VisualTransformation visualTransformation111111119 = visualTransformation;
                    KeyboardOptions keyboardOptions111111119 = keyboardOptions;
                    KeyboardActions keyboardActions111111119 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(visualTransformation)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z1111111111 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111119;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1111111110 = modifier;
                            String str111111119 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111111111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111111112 = function3;
                            VisualTransformation visualTransformation1111111110 = visualTransformation;
                            KeyboardOptions keyboardOptions1111111110 = keyboardOptions;
                            KeyboardActions keyboardActions1111111110 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111111112 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111111110;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111111111 = modifier;
                        String str1111111110 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111114 = function3;
                        VisualTransformation visualTransformation1111111111 = visualTransformation;
                        KeyboardOptions keyboardOptions1111111111 = keyboardOptions;
                        KeyboardActions keyboardActions1111111111 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111111113 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111111111;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111111112 = modifier;
                        String str1111111111 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111116 = function3;
                        VisualTransformation visualTransformation1111111112 = visualTransformation;
                        KeyboardOptions keyboardOptions1111111112 = keyboardOptions;
                        KeyboardActions keyboardActions1111111112 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111114 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111112;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111113 = modifier;
                    String str1111111112 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111117 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111118 = function3;
                    VisualTransformation visualTransformation1111111113 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111113 = keyboardOptions;
                    KeyboardActions keyboardActions1111111113 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i12 = $dirty;
                    if ($composer2.changed(keyboardOptions)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111111115 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111111113;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111111114 = modifier;
                        String str1111111113 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111119 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111111110 = function3;
                        VisualTransformation visualTransformation1111111114 = visualTransformation;
                        KeyboardOptions keyboardOptions1111111114 = keyboardOptions;
                        KeyboardActions keyboardActions1111111114 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111116 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111114;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111115 = modifier;
                    String str1111111114 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111112 = function3;
                    VisualTransformation visualTransformation1111111115 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111115 = keyboardOptions;
                    KeyboardActions keyboardActions1111111115 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i12 = $dirty;
            i13 = 100663296;
            $dirty = i12 | i13;
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111117 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111115;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111116 = modifier;
                    String str1111111115 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111113 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111114 = function3;
                    VisualTransformation visualTransformation1111111116 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111116 = keyboardOptions;
                    KeyboardActions keyboardActions1111111116 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111111118 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111111116;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111111117 = modifier;
                String str1111111116 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111115 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111116 = function3;
                VisualTransformation visualTransformation1111111117 = visualTransformation;
                KeyboardOptions keyboardOptions1111111117 = keyboardOptions;
                KeyboardActions keyboardActions1111111117 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(visualTransformation)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i12 = $dirty;
                            if ($composer2.changed(keyboardOptions)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                        }
                        if ((i & 512) != 0) {
                            if (($changed & 805306368) == 0) {
                                i14 = $dirty;
                                if ($composer2.changed(keyboardActions)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                            }
                            if (($dirty & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    errorMessage = null;
                                }
                                if ((i & 32) != 0) {
                                    function2 = null;
                                }
                                if ((i & 64) != 0) {
                                    function3 = null;
                                }
                                if ((i & 128) != 0) {
                                    visualTransformation = VisualTransformation.Companion.getNone();
                                }
                                if ((i & 256) != 0) {
                                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                                }
                                if ((i & 512) != 0) {
                                    keyboardActions = KeyboardActions.Companion.getDefault();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                                }
                                if (errorMessage != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                boolean z1111111119 = z2;
                                message = errorMessage;
                                if (message == null) {
                                    $composer2.startReplaceGroup(-649731363);
                                    $composer2.endReplaceGroup();
                                    function4 = null;
                                } else {
                                    $composer2.startReplaceGroup(-649731362);
                                    Function2 function2RememberComposableLambda1111111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                        return AuthTextField$lambda$0$0(r2, v1, v2);
                                    }, $composer2, 54);
                                    $composer2.endReplaceGroup();
                                    function4 = function2RememberComposableLambda1111111117;
                                }
                                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                    return AuthTextField$lambda$1(r8, v1, v2);
                                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier1111111118 = modifier;
                                String str1111111117 = errorMessage;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111111111117 = function2;
                                Function2<? super Composer, ? super Integer, Unit> function11111111111111111118 = function3;
                                VisualTransformation visualTransformation1111111118 = visualTransformation;
                                KeyboardOptions keyboardOptions1111111118 = keyboardOptions;
                                KeyboardActions keyboardActions1111111118 = keyboardActions;
                                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                                });
                            }
                        }
                        i14 = $dirty;
                        i15 = 805306368;
                        $dirty = i14 | i15;
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111111110 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1111111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1111111118;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier1111111119 = modifier;
                            String str1111111118 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111110 = function3;
                            VisualTransformation visualTransformation1111111119 = visualTransformation;
                            KeyboardOptions keyboardOptions1111111119 = keyboardOptions;
                            KeyboardActions keyboardActions1111111119 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i12 = $dirty;
                    i13 = 100663296;
                    $dirty = i12 | i13;
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111111111 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda1111111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda1111111119;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111111110 = modifier;
                            String str1111111119 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111111 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111112 = function3;
                            VisualTransformation visualTransformation11111111110 = visualTransformation;
                            KeyboardOptions keyboardOptions11111111110 = keyboardOptions;
                            KeyboardActions keyboardActions11111111110 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111111112 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111110;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111111111 = modifier;
                        String str11111111110 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111114 = function3;
                        VisualTransformation visualTransformation11111111111 = visualTransformation;
                        KeyboardOptions keyboardOptions11111111111 = keyboardOptions;
                        KeyboardActions keyboardActions11111111111 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111111113 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111111111;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111111112 = modifier;
                            String str11111111111 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111115 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111116 = function3;
                            VisualTransformation visualTransformation11111111112 = visualTransformation;
                            KeyboardOptions keyboardOptions11111111112 = keyboardOptions;
                            KeyboardActions keyboardActions11111111112 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111111114 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111112;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111111113 = modifier;
                        String str11111111112 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111118 = function3;
                        VisualTransformation visualTransformation11111111113 = visualTransformation;
                        KeyboardOptions keyboardOptions11111111113 = keyboardOptions;
                        KeyboardActions keyboardActions11111111113 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111111115 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111113;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111111114 = modifier;
                        String str11111111113 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111119 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111110 = function3;
                        VisualTransformation visualTransformation11111111114 = visualTransformation;
                        KeyboardOptions keyboardOptions11111111114 = keyboardOptions;
                        KeyboardActions keyboardActions11111111114 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z11111111116 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda11111111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda11111111114;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11111111115 = modifier;
                    String str11111111114 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111112 = function3;
                    VisualTransformation visualTransformation11111111115 = visualTransformation;
                    KeyboardOptions keyboardOptions11111111115 = keyboardOptions;
                    KeyboardActions keyboardActions11111111115 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(visualTransformation)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z11111111117 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda11111111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda11111111115;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11111111116 = modifier;
                            String str11111111115 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111111111113 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function1111111111111111111114 = function3;
                            VisualTransformation visualTransformation11111111116 = visualTransformation;
                            KeyboardOptions keyboardOptions11111111116 = keyboardOptions;
                            KeyboardActions keyboardActions11111111116 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111111118 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111116;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111111117 = modifier;
                        String str11111111116 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111116 = function3;
                        VisualTransformation visualTransformation11111111117 = visualTransformation;
                        KeyboardOptions keyboardOptions11111111117 = keyboardOptions;
                        KeyboardActions keyboardActions11111111117 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z11111111119 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111117;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11111111118 = modifier;
                        String str11111111117 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111118 = function3;
                        VisualTransformation visualTransformation11111111118 = visualTransformation;
                        KeyboardOptions keyboardOptions11111111118 = keyboardOptions;
                        KeyboardActions keyboardActions11111111118 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111111111110 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda11111111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda11111111118;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11111111119 = modifier;
                    String str11111111118 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111110 = function3;
                    VisualTransformation visualTransformation11111111119 = visualTransformation;
                    KeyboardOptions keyboardOptions11111111119 = keyboardOptions;
                    KeyboardActions keyboardActions11111111119 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i12 = $dirty;
                    if ($composer2.changed(keyboardOptions)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111111111 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda11111111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda11111111119;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111111110 = modifier;
                        String str11111111119 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function11111111111111111111112 = function3;
                        VisualTransformation visualTransformation111111111110 = visualTransformation;
                        KeyboardOptions keyboardOptions111111111110 = keyboardOptions;
                        KeyboardActions keyboardActions111111111110 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111111111112 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111111110;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111111111 = modifier;
                    String str111111111110 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111113 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111114 = function3;
                    VisualTransformation visualTransformation111111111111 = visualTransformation;
                    KeyboardOptions keyboardOptions111111111111 = keyboardOptions;
                    KeyboardActions keyboardActions111111111111 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i12 = $dirty;
            i13 = 100663296;
            $dirty = i12 | i13;
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111111111113 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111111111;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111111112 = modifier;
                    String str111111111111 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111115 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111116 = function3;
                    VisualTransformation visualTransformation111111111112 = visualTransformation;
                    KeyboardOptions keyboardOptions111111111112 = keyboardOptions;
                    KeyboardActions keyboardActions111111111112 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z111111111114 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda111111111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda111111111112;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier111111111113 = modifier;
                String str111111111112 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111117 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111118 = function3;
                VisualTransformation visualTransformation111111111113 = visualTransformation;
                KeyboardOptions keyboardOptions111111111113 = keyboardOptions;
                KeyboardActions keyboardActions111111111113 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i8 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(visualTransformation)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i12 = $dirty;
                        if ($composer2.changed(keyboardOptions)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                    }
                    if ((i & 512) != 0) {
                        if (($changed & 805306368) == 0) {
                            i14 = $dirty;
                            if ($composer2.changed(keyboardActions)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                        }
                        if (($dirty & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                errorMessage = null;
                            }
                            if ((i & 32) != 0) {
                                function2 = null;
                            }
                            if ((i & 64) != 0) {
                                function3 = null;
                            }
                            if ((i & 128) != 0) {
                                visualTransformation = VisualTransformation.Companion.getNone();
                            }
                            if ((i & 256) != 0) {
                                keyboardOptions = KeyboardOptions.Companion.getDefault();
                            }
                            if ((i & 512) != 0) {
                                keyboardActions = KeyboardActions.Companion.getDefault();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                            }
                            if (errorMessage != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z111111111115 = z2;
                            message = errorMessage;
                            if (message == null) {
                                $composer2.startReplaceGroup(-649731363);
                                $composer2.endReplaceGroup();
                                function4 = null;
                            } else {
                                $composer2.startReplaceGroup(-649731362);
                                Function2 function2RememberComposableLambda111111111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                    return AuthTextField$lambda$0$0(r2, v1, v2);
                                }, $composer2, 54);
                                $composer2.endReplaceGroup();
                                function4 = function2RememberComposableLambda111111111113;
                            }
                            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                                return AuthTextField$lambda$1(r8, v1, v2);
                            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier111111111114 = modifier;
                            String str111111111113 = errorMessage;
                            Function2<? super Composer, ? super Integer, Unit> function11111111111111111111119 = function2;
                            Function2<? super Composer, ? super Integer, Unit> function111111111111111111111110 = function3;
                            VisualTransformation visualTransformation111111111114 = visualTransformation;
                            KeyboardOptions keyboardOptions111111111114 = keyboardOptions;
                            KeyboardActions keyboardActions111111111114 = keyboardActions;
                            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                            });
                        }
                    }
                    i14 = $dirty;
                    i15 = 805306368;
                    $dirty = i14 | i15;
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111111116 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111111114;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111111115 = modifier;
                        String str111111111114 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111112 = function3;
                        VisualTransformation visualTransformation111111111115 = visualTransformation;
                        KeyboardOptions keyboardOptions111111111115 = keyboardOptions;
                        KeyboardActions keyboardActions111111111115 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i12 = $dirty;
                i13 = 100663296;
                $dirty = i12 | i13;
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111111117 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111111115;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111111116 = modifier;
                        String str111111111115 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111113 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111114 = function3;
                        VisualTransformation visualTransformation111111111116 = visualTransformation;
                        KeyboardOptions keyboardOptions111111111116 = keyboardOptions;
                        KeyboardActions keyboardActions111111111116 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111111111118 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111111116;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111111117 = modifier;
                    String str111111111116 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function111111111111111111111115 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function111111111111111111111116 = function3;
                    VisualTransformation visualTransformation111111111117 = visualTransformation;
                    KeyboardOptions keyboardOptions111111111117 = keyboardOptions;
                    KeyboardActions keyboardActions111111111117 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i12 = $dirty;
                    if ($composer2.changed(keyboardOptions)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z111111111119 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda111111111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda111111111117;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z111111111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111111111118 = modifier;
                        String str111111111117 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111117 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function111111111111111111111118 = function3;
                        VisualTransformation visualTransformation111111111118 = visualTransformation;
                        KeyboardOptions keyboardOptions111111111118 = keyboardOptions;
                        KeyboardActions keyboardActions111111111118 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111111110 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111111118;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier111111111119 = modifier;
                    String str111111111118 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function111111111111111111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111110 = function3;
                    VisualTransformation visualTransformation111111111119 = visualTransformation;
                    KeyboardOptions keyboardOptions111111111119 = keyboardOptions;
                    KeyboardActions keyboardActions111111111119 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i12 = $dirty;
            i13 = 100663296;
            $dirty = i12 | i13;
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111111111 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda111111111119 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda111111111119;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111111, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111111110 = modifier;
                    String str111111111119 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111111 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111112 = function3;
                    VisualTransformation visualTransformation1111111111110 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111111110 = keyboardOptions;
                    KeyboardActions keyboardActions1111111111110 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111111111112 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111111111110 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111111111110;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111112, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111111111111 = modifier;
                String str1111111111110 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111113 = function2;
                Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111114 = function3;
                VisualTransformation visualTransformation1111111111111 = visualTransformation;
                KeyboardOptions keyboardOptions1111111111111 = keyboardOptions;
                KeyboardActions keyboardActions1111111111111 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i8 = $dirty;
        i9 = 1572864;
        $dirty = i8 | i9;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i10 = $dirty;
                if ($composer2.changed(visualTransformation)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
            }
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i12 = $dirty;
                    if ($composer2.changed(keyboardOptions)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i & 512) != 0) {
                    if (($changed & 805306368) == 0) {
                        i14 = $dirty;
                        if ($composer2.changed(keyboardActions)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                    }
                    if (($dirty & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            errorMessage = null;
                        }
                        if ((i & 32) != 0) {
                            function2 = null;
                        }
                        if ((i & 64) != 0) {
                            function3 = null;
                        }
                        if ((i & 128) != 0) {
                            visualTransformation = VisualTransformation.Companion.getNone();
                        }
                        if ((i & 256) != 0) {
                            keyboardOptions = KeyboardOptions.Companion.getDefault();
                        }
                        if ((i & 512) != 0) {
                            keyboardActions = KeyboardActions.Companion.getDefault();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                        }
                        if (errorMessage != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z1111111111113 = z2;
                        message = errorMessage;
                        if (message == null) {
                            $composer2.startReplaceGroup(-649731363);
                            $composer2.endReplaceGroup();
                            function4 = null;
                        } else {
                            $composer2.startReplaceGroup(-649731362);
                            Function2 function2RememberComposableLambda1111111111111 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                                return AuthTextField$lambda$0$0(r2, v1, v2);
                            }, $composer2, 54);
                            $composer2.endReplaceGroup();
                            function4 = function2RememberComposableLambda1111111111111;
                        }
                        OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                            return AuthTextField$lambda$1(r8, v1, v2);
                        }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111113, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier1111111111112 = modifier;
                        String str1111111111111 = errorMessage;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111115 = function2;
                        Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111116 = function3;
                        VisualTransformation visualTransformation1111111111112 = visualTransformation;
                        KeyboardOptions keyboardOptions1111111111112 = keyboardOptions;
                        KeyboardActions keyboardActions1111111111112 = keyboardActions;
                        scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                            return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                        });
                    }
                }
                i14 = $dirty;
                i15 = 805306368;
                $dirty = i14 | i15;
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111111114 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111111112 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111111112;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111114, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111111113 = modifier;
                    String str1111111111112 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111117 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111118 = function3;
                    VisualTransformation visualTransformation1111111111113 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111111113 = keyboardOptions;
                    KeyboardActions keyboardActions1111111111113 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i12 = $dirty;
            i13 = 100663296;
            $dirty = i12 | i13;
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111111115 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111111113 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111111113;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111115, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111111114 = modifier;
                    String str1111111111113 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111119 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111110 = function3;
                    VisualTransformation visualTransformation1111111111114 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111111114 = keyboardOptions;
                    KeyboardActions keyboardActions1111111111114 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111111111116 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111111111114 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111111111114;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111116, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111111111115 = modifier;
                String str1111111111114 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111111 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111112 = function3;
                VisualTransformation visualTransformation1111111111115 = visualTransformation;
                KeyboardOptions keyboardOptions1111111111115 = keyboardOptions;
                KeyboardActions keyboardActions1111111111115 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i10 = $dirty;
        i11 = User32.WS_CAPTION;
        $dirty = i10 | i11;
        if ((i & 256) != 0) {
            if (($changed & 100663296) == 0) {
                i12 = $dirty;
                if ($composer2.changed(keyboardOptions)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
            }
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i14 = $dirty;
                    if ($composer2.changed(keyboardActions)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        errorMessage = null;
                    }
                    if ((i & 32) != 0) {
                        function2 = null;
                    }
                    if ((i & 64) != 0) {
                        function3 = null;
                    }
                    if ((i & 128) != 0) {
                        visualTransformation = VisualTransformation.Companion.getNone();
                    }
                    if ((i & 256) != 0) {
                        keyboardOptions = KeyboardOptions.Companion.getDefault();
                    }
                    if ((i & 512) != 0) {
                        keyboardActions = KeyboardActions.Companion.getDefault();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                    }
                    if (errorMessage != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z1111111111117 = z2;
                    message = errorMessage;
                    if (message == null) {
                        $composer2.startReplaceGroup(-649731363);
                        $composer2.endReplaceGroup();
                        function4 = null;
                    } else {
                        $composer2.startReplaceGroup(-649731362);
                        Function2 function2RememberComposableLambda1111111111115 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                            return AuthTextField$lambda$0$0(r2, v1, v2);
                        }, $composer2, 54);
                        $composer2.endReplaceGroup();
                        function4 = function2RememberComposableLambda1111111111115;
                    }
                    OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                        return AuthTextField$lambda$1(r8, v1, v2);
                    }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111117, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111111111116 = modifier;
                    String str1111111111115 = errorMessage;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111113 = function2;
                    Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111114 = function3;
                    VisualTransformation visualTransformation1111111111116 = visualTransformation;
                    KeyboardOptions keyboardOptions1111111111116 = keyboardOptions;
                    KeyboardActions keyboardActions1111111111116 = keyboardActions;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i14 = $dirty;
            i15 = 805306368;
            $dirty = i14 | i15;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111111111118 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111111111116 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111111111116;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111118, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111111111117 = modifier;
                String str1111111111116 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111115 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111116 = function3;
                VisualTransformation visualTransformation1111111111117 = visualTransformation;
                KeyboardOptions keyboardOptions1111111111117 = keyboardOptions;
                KeyboardActions keyboardActions1111111111117 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i12 = $dirty;
        i13 = 100663296;
        $dirty = i12 | i13;
        if ((i & 512) != 0) {
            if (($changed & 805306368) == 0) {
                i14 = $dirty;
                if ($composer2.changed(keyboardActions)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
            }
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    errorMessage = null;
                }
                if ((i & 32) != 0) {
                    function2 = null;
                }
                if ((i & 64) != 0) {
                    function3 = null;
                }
                if ((i & 128) != 0) {
                    visualTransformation = VisualTransformation.Companion.getNone();
                }
                if ((i & 256) != 0) {
                    keyboardOptions = KeyboardOptions.Companion.getDefault();
                }
                if ((i & 512) != 0) {
                    keyboardActions = KeyboardActions.Companion.getDefault();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
                }
                if (errorMessage != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z1111111111119 = z2;
                message = errorMessage;
                if (message == null) {
                    $composer2.startReplaceGroup(-649731363);
                    $composer2.endReplaceGroup();
                    function4 = null;
                } else {
                    $composer2.startReplaceGroup(-649731362);
                    Function2 function2RememberComposableLambda1111111111117 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                        return AuthTextField$lambda$0$0(r2, v1, v2);
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    function4 = function2RememberComposableLambda1111111111117;
                }
                OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                    return AuthTextField$lambda$1(r8, v1, v2);
                }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z1111111111119, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1111111111118 = modifier;
                String str1111111111117 = errorMessage;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111117 = function2;
                Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111118 = function3;
                VisualTransformation visualTransformation1111111111118 = visualTransformation;
                KeyboardOptions keyboardOptions1111111111118 = keyboardOptions;
                KeyboardActions keyboardActions1111111111118 = keyboardActions;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i14 = $dirty;
        i15 = 805306368;
        $dirty = i14 | i15;
        if (($dirty & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                errorMessage = null;
            }
            if ((i & 32) != 0) {
                function2 = null;
            }
            if ((i & 64) != 0) {
                function3 = null;
            }
            if ((i & 128) != 0) {
                visualTransformation = VisualTransformation.Companion.getNone();
            }
            if ((i & 256) != 0) {
                keyboardOptions = KeyboardOptions.Companion.getDefault();
            }
            if ((i & 512) != 0) {
                keyboardActions = KeyboardActions.Companion.getDefault();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(599148517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField (LoginScreen.kt:338)");
            }
            if (errorMessage != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z11111111111110 = z2;
            message = errorMessage;
            if (message == null) {
                $composer2.startReplaceGroup(-649731363);
                $composer2.endReplaceGroup();
                function4 = null;
            } else {
                $composer2.startReplaceGroup(-649731362);
                Function2 function2RememberComposableLambda1111111111118 = ComposableLambdaKt.rememberComposableLambda(-719540329, true, (v1, v2) -> {
                    return AuthTextField$lambda$0$0(r2, v1, v2);
                }, $composer2, 54);
                $composer2.endReplaceGroup();
                function4 = function2RememberComposableLambda1111111111118;
            }
            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(-1065815797, true, (v1, v2) -> {
                return AuthTextField$lambda$1(r8, v1, v2);
            }, $composer2, 54), (Function2) null, function2, function3, (Function2) null, (Function2) null, function4, z11111111111110, visualTransformation, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0L, (TextSelectionColors) null, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 54, 384, 24576, 0, 3072, 2122311420, 4095), $composer2, 1572864 | (14 & $dirty) | (112 & $dirty) | (234881024 & ($dirty << 9)) | (1879048192 & ($dirty << 9)), 12582912 | (57344 & ($dirty >> 9)) | (458752 & ($dirty >> 9)) | (3670016 & ($dirty >> 9)), 0, 1838264);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier1111111111119 = modifier;
            String str1111111111118 = errorMessage;
            Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111119 = function2;
            Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111110 = function3;
            VisualTransformation visualTransformation1111111111119 = visualTransformation;
            KeyboardOptions keyboardOptions1111111111119 = keyboardOptions;
            KeyboardActions keyboardActions1111111111119 = keyboardActions;
            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                return AuthTextField$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1065815797, startOffset = 14322, endOffset = 14337)
    @Composable
    private static final Unit AuthTextField$lambda$1(String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1065815797, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField.<anonymous> (LoginScreen.kt:342)");
            }
            TextKt.Text-Nvy7gAk($label, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -719540329, startOffset = 14658, endOffset = 14810)
    @Composable
    private static final Unit AuthTextField$lambda$0$0(String $message, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-719540329, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthTextField.<anonymous>.<anonymous> (LoginScreen.kt:351)");
            }
            TextKt.Text-Nvy7gAk($message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:37:0x012e  */
    /* JADX WARN: Code duplicated, block: B:40:0x013f A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -497784486, startOffset = 15444, endOffset = 16347)
    @Composable
    public static final void AuthServerError(String message, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer2 = $composer.startRestartGroup(-497784486);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-497784486, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthServerError (LoginScreen.kt:377)");
                }
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getErrorContainer-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnErrorContainer-0d7_KjU(), 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1447254219, true, (v1, v2) -> {
                    return AuthServerError$lambda$0(r9, v1, v2);
                }, $composer2, 54), $composer2, User32.WS_CAPTION, 48);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AuthServerError$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497784486, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthServerError (LoginScreen.kt:377)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getErrorContainer-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnErrorContainer-0d7_KjU(), 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1447254219, true, (v1, v2) -> {
                return AuthServerError$lambda$0(r9, v1, v2);
            }, $composer2, 54), $composer2, User32.WS_CAPTION, 48);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AuthServerError$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1447254219, startOffset = 15865, endOffset = 16345)
    @Composable
    private static final Unit AuthServerError$lambda$0(String $message, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1447254219, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthServerError.<anonymous> (LoginScreen.kt:385)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14.0f), Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope $this$AuthServerError_u24lambda_u240_u240 = RowScopeInstance.INSTANCE;
            StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl(32.0f), $composer, 390, 2);
            TextKt.Text-Nvy7gAk($message, RowScope.weight$default($this$AuthServerError_u24lambda_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 0, 131068);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -959535934, startOffset = 16589, endOffset = 18625)
    @Composable
    private static final void QuickLoginSection(List<SavedAccount> list, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, boolean isLoading, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-959535934);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isLoading) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-959535934, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.QuickLoginSection (LoginScreen.kt:412)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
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
            TextKt.Text-Nvy7gAk("Inicio rápido", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelLarge(), $composer2, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
            Modifier modifierDesktopKeyboardScroll$default$73df9cb3 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState, list.size(), true, false, 8);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier = modifierDesktopKeyboardScroll$default$73df9cb3;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) | (($dirty & 112) == 32) | (($dirty & 896) == 256) | (($dirty & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v4) -> {
                    return QuickLoginSection$lambda$0$0$0(r0, r1, r2, r3, v4);
                };
                modifier = modifier;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 24960, 0, 1000);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
            RowScope $this$QuickLoginSection_u24lambda_u240_u241 = RowScopeInstance.INSTANCE;
            DividerKt.HorizontalDivider-9IZ8Weo(RowScope.weight$default($this$QuickLoginSection_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 2);
            TextKt.Text-Nvy7gAk("  O ingresa manualmente  ", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 390, 0, 131066);
            DividerKt.HorizontalDivider-9IZ8Weo(RowScope.weight$default($this$QuickLoginSection_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 2);
            $composer2.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return QuickLoginSection$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Object QuickLoginSection$lambda$0$0$0$0(SavedAccount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEmail();
    }

    private static final Unit QuickLoginSection$lambda$0$0$0(final List $accounts, final Function1 $onQuickLogin, final Function1 $onRemove, final boolean $isLoading, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 key$iv = LoginScreenKt::QuickLoginSection$lambda$0$0$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt$QuickLoginSection$lambda$0$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($accounts.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt$QuickLoginSection$lambda$0$0$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke($accounts.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke($accounts.get(((Number) p1).intValue()));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt$QuickLoginSection$lambda$0$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($accounts.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($accounts.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt$QuickLoginSection$lambda$0$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Object obj2;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                int $changed2 = 14 & $dirty;
                SavedAccount account = (SavedAccount) $accounts.get(it);
                $composer.startReplaceGroup(-915359431);
                SavedAccount savedAccount = account;
                boolean invalid$iv = $composer.changed($onQuickLogin) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(account)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new LoginScreenKt$QuickLoginSection$1$1$1$2$1$1($onQuickLogin, account);
                    savedAccount = savedAccount;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                boolean invalid$iv2 = $composer.changed($onRemove) | (((($changed2 & 112) ^ 48) > 32 && $composer.changedInstance(account)) || ($changed2 & 48) == 32);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    SavedAccount savedAccount2 = savedAccount;
                    Object value$iv2 = (Function0) new LoginScreenKt$QuickLoginSection$1$1$1$2$2$1($onRemove, account);
                    savedAccount = savedAccount2;
                    function0 = function0;
                    $composer.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                LoginScreenKt.SavedAccountChip(savedAccount, function0, (Function0) obj2, !$isLoading, $composer, SavedAccount.$stable | (14 & ($changed2 >> 3)));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                Object obj2;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Object obj3 = $accounts.get(iIntValue);
                    int i2 = 14 & i;
                    SavedAccount savedAccount = (SavedAccount) obj3;
                    composer.startReplaceGroup(-915359431);
                    SavedAccount savedAccount2 = savedAccount;
                    boolean zChanged = composer.changed($onQuickLogin) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(savedAccount)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        LoginScreenKt$QuickLoginSection$1$1$1$2$1$1 loginScreenKt$QuickLoginSection$1$1$1$2$1$1 = new LoginScreenKt$QuickLoginSection$1$1$1$2$1$1($onQuickLogin, savedAccount);
                        savedAccount2 = savedAccount2;
                        composer.updateRememberedValue(loginScreenKt$QuickLoginSection$1$1$1$2$1$1);
                        obj = loginScreenKt$QuickLoginSection$1$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    boolean zChanged2 = composer.changed($onRemove) | ((((i2 & 112) ^ 48) > 32 && composer.changedInstance(savedAccount)) || (i2 & 48) == 32);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        SavedAccount savedAccount3 = savedAccount2;
                        LoginScreenKt$QuickLoginSection$1$1$1$2$2$1 loginScreenKt$QuickLoginSection$1$1$1$2$2$1 = new LoginScreenKt$QuickLoginSection$1$1$1$2$2$1($onRemove, savedAccount);
                        savedAccount2 = savedAccount3;
                        function0 = function0;
                        composer.updateRememberedValue(loginScreenKt$QuickLoginSection$1$1$1$2$2$1);
                        obj2 = loginScreenKt$QuickLoginSection$1$1$1$2$2$1;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    LoginScreenKt.SavedAccountChip(savedAccount2, function0, (Function0) obj2, !$isLoading, composer, SavedAccount.$stable | (14 & (i2 >> 3)));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 974153795, startOffset = 18835, endOffset = 21195)
    @Composable
    public static final void SavedAccountChip(SavedAccount account, Function0<Unit> function0, Function0<Unit> function1, boolean enabled, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(974153795);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(account) : $composer2.changedInstance(account) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(enabled) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974153795, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SavedAccountChip (LoginScreen.kt:484)");
            }
            SurfaceKt.Surface-o_FOJdg(function0, (Modifier) null, enabled, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-300871666, true, (v2, v3) -> {
                return SavedAccountChip$lambda$0(r12, r13, v2, v3);
            }, $composer2, 54), $composer2, 221184 | (14 & ($dirty >> 3)) | (896 & ($dirty >> 3)), 6, 706);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SavedAccountChip$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -300871666, startOffset = 19275, endOffset = 21193)
    @Composable
    private static final Unit SavedAccountChip$lambda$0(Function0 $onRemove, SavedAccount $account, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300871666, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SavedAccountChip.<anonymous> (LoginScreen.kt:496)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(6.0f), Dp.constructor-impl(4.0f), Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(PersonKt.getPerson(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), $composer, 432, 0);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($account.getDisplayName(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 1572864, 24960, 110526);
            TextKt.Text-Nvy7gAk($account.getEmail(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 384, 24960, 110586);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f));
            ComposableSingletons$LoginScreenKt composableSingletons$LoginScreenKt = ComposableSingletons$LoginScreenKt.INSTANCE;
            IconButtonKt.IconButton($onRemove, modifier, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$LoginScreenKt.f11lambda$4524144, $composer, 1572912, 60);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$20$0(FocusManager $focusManager, boolean $isFormValid, AuthViewModel $viewModel, MutableState $validationRequested$delegate, MutableState $email$delegate, MutableState $password$delegate) {
        $validationRequested$delegate.setValue(Boolean.TRUE);
        FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
        if ($isFormValid) {
            $viewModel.login(SharedLoginScreen$lambda$9($email$delegate), SharedLoginScreen$lambda$12($password$delegate));
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$1$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(StringsKt.trim(it).toString());
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$3$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        $viewModel.clearError();
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$22$0$0$4$0$0(MutableState $passwordVisible$delegate) {
        $passwordVisible$delegate.setValue(Boolean.valueOf(!SharedLoginScreen$lambda$15($passwordVisible$delegate)));
        return Unit.INSTANCE;
    }

    private static final Unit SharedLoginScreen$lambda$23(AuthViewModel $viewModel, Function0 $onNavigateToRegister, Function0 $onNavigateToRecovery, Function0 $onLoginSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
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
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Intrinsics.checkNotNullParameter($onNavigateToRegister, "onNavigateToRegister");
        Intrinsics.checkNotNullParameter($onNavigateToRecovery, "onNavigateToRecovery");
        Intrinsics.checkNotNullParameter($onLoginSuccess, "onLoginSuccess");
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1439176551);
        int i = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i |= composerStartRestartGroup.changedInstance($onNavigateToRegister) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i |= composerStartRestartGroup.changedInstance($onNavigateToRecovery) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i |= composerStartRestartGroup.changedInstance($onLoginSuccess) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i |= composerStartRestartGroup.changedInstance($onBack) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i & 9363) != 9362, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1439176551, i, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SharedLoginScreen (LoginScreen.kt:99)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getSavedAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            AuthUiState authUiStateSharedLoginScreen$lambda$0 = SharedLoginScreen$lambda$0(stateCollectAsStateWithLifecycle);
            boolean z = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                KFunction loginScreenKt$SharedLoginScreen$1$1 = new LoginScreenKt$SharedLoginScreen$1$1($viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiStateSharedLoginScreen$lambda$0;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$1$1);
                obj = loginScreenKt$SharedLoginScreen$1$1;
            } else {
                obj = objRememberedValue;
            }
            Function0 function0 = (KFunction) obj;
            boolean z2 = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState = authUiStateSharedLoginScreen$lambda$0;
                KFunction loginScreenKt$SharedLoginScreen$2$1 = new LoginScreenKt$SharedLoginScreen$2$1($viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiState;
                function0 = function0;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$2$1);
                obj2 = loginScreenKt$SharedLoginScreen$2$1;
            } else {
                obj2 = objRememberedValue2;
            }
            Function0 function1 = (KFunction) obj2;
            boolean z3 = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState2 = authUiStateSharedLoginScreen$lambda$0;
                KFunction loginScreenKt$SharedLoginScreen$3$1 = new LoginScreenKt$SharedLoginScreen$3$1($viewModel);
                authUiStateSharedLoginScreen$lambda$0 = authUiState2;
                function0 = function0;
                function1 = function1;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$3$1);
                obj3 = loginScreenKt$SharedLoginScreen$3$1;
            } else {
                obj3 = objRememberedValue3;
            }
            PremiumLoginDialogKt.PremiumLoginDialog(authUiStateSharedLoginScreen$lambda$0, function0, function1, (KFunction) obj3, composerStartRestartGroup, AuthUiState.$stable);
            AuthUiState authUiStateSharedLoginScreen$lambda$1 = SharedLoginScreen$lambda$0(stateCollectAsStateWithLifecycle);
            boolean z4 = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                KFunction loginScreenKt$SharedLoginScreen$4$1 = new LoginScreenKt$SharedLoginScreen$4$1($viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiStateSharedLoginScreen$lambda$1;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$4$1);
                obj4 = loginScreenKt$SharedLoginScreen$4$1;
            } else {
                obj4 = objRememberedValue4;
            }
            Function1 function2 = (KFunction) obj4;
            boolean z5 = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState3 = authUiStateSharedLoginScreen$lambda$1;
                KFunction loginScreenKt$SharedLoginScreen$5$1 = new LoginScreenKt$SharedLoginScreen$5$1($viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiState3;
                function2 = function2;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$5$1);
                obj5 = loginScreenKt$SharedLoginScreen$5$1;
            } else {
                obj5 = objRememberedValue5;
            }
            Function0 function3 = (KFunction) obj5;
            boolean z6 = (i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel));
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z6 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                AuthUiState authUiState4 = authUiStateSharedLoginScreen$lambda$1;
                KFunction loginScreenKt$SharedLoginScreen$6$1 = new LoginScreenKt$SharedLoginScreen$6$1($viewModel);
                authUiStateSharedLoginScreen$lambda$1 = authUiState4;
                function2 = function2;
                function3 = function3;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$6$1);
                obj6 = loginScreenKt$SharedLoginScreen$6$1;
            } else {
                obj6 = objRememberedValue6;
            }
            PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog(authUiStateSharedLoginScreen$lambda$1, function2, function3, (KFunction) obj6, composerStartRestartGroup, AuthUiState.$stable);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                obj7 = mutableStateMutableStateOf$default;
            } else {
                obj7 = objRememberedValue7;
            }
            MutableState mutableState = (MutableState) obj7;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj8 = mutableStateMutableStateOf$default2;
            } else {
                obj8 = objRememberedValue8;
            }
            MutableState mutableState2 = (MutableState) obj8;
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                obj9 = mutableStateMutableStateOf$default3;
            } else {
                obj9 = objRememberedValue9;
            }
            MutableState mutableState3 = (MutableState) obj9;
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                obj10 = mutableStateMutableStateOf$default4;
            } else {
                obj10 = objRememberedValue10;
            }
            MutableState mutableState4 = (MutableState) obj10;
            FocusManager focusManager = (FocusManager) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalFocusManager());
            String strEmailError = AuthFormValidation.INSTANCE.emailError(SharedLoginScreen$lambda$9(mutableState), SharedLoginScreen$lambda$18(mutableState4));
            AuthFormValidation authFormValidation = AuthFormValidation.INSTANCE;
            String strLoginPasswordError = AuthFormValidation.loginPasswordError(SharedLoginScreen$lambda$12(mutableState2), SharedLoginScreen$lambda$18(mutableState4));
            boolean zIsLoginValid = AuthFormValidation.INSTANCE.isLoginValid(SharedLoginScreen$lambda$9(mutableState), SharedLoginScreen$lambda$12(mutableState2));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(zIsLoginValid) | ((i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel)));
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue11 == Composer.Companion.getEmpty()) {
                Function0 function4 = () -> {
                    return SharedLoginScreen$lambda$20$0(r0, r1, r2, r3, r4, r5);
                };
                composerStartRestartGroup.updateRememberedValue(function4);
                obj11 = function4;
            } else {
                obj11 = objRememberedValue11;
            }
            Function0 function5 = (Function0) obj11;
            AuthNavEvent navigationTarget = SharedLoginScreen$lambda$0(stateCollectAsStateWithLifecycle).getNavigationTarget();
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(navigationTarget) | ((i & 7168) == 2048) | ((i & 14) == 4 || ((i & 8) != 0 && composerStartRestartGroup.changedInstance($viewModel)));
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue12 == Composer.Companion.getEmpty()) {
                LoginScreenKt$SharedLoginScreen$7$1 loginScreenKt$SharedLoginScreen$7$1 = new LoginScreenKt$SharedLoginScreen$7$1(navigationTarget, $onLoginSuccess, $viewModel, null);
                navigationTarget = navigationTarget;
                composerStartRestartGroup.updateRememberedValue(loginScreenKt$SharedLoginScreen$7$1);
                obj12 = loginScreenKt$SharedLoginScreen$7$1;
            } else {
                obj12 = objRememberedValue12;
            }
            EffectsKt.LaunchedEffect(navigationTarget, (Function2) obj12, composerStartRestartGroup, 0);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, WindowInsetsKt.WindowInsets(0, 0, 0, 0), ComposableLambdaKt.rememberComposableLambda(544761014, true, (v13, v14, v15) -> {
                return SharedLoginScreen$lambda$22(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, v13, v14, v15);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879232, 191);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SharedLoginScreen$lambda$23(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
        return Unit.INSTANCE;
    }
}
