/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedContentKt
 *  androidx.compose.animation.AnimatedContentScope
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.layout.WindowInsets
 *  androidx.compose.foundation.layout.WindowInsetsKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.KeyboardActionScope
 *  androidx.compose.foundation.text.KeyboardActions
 *  androidx.compose.foundation.text.KeyboardOptions
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CheckCircleKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.ScaffoldKt
 *  androidx.compose.material3.SnackbarHostKt
 *  androidx.compose.material3.SnackbarHostState
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusDirection
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.input.ImeAction
 *  androidx.compose.ui.text.input.KeyboardType
 *  androidx.compose.ui.text.input.PasswordVisualTransformation
 *  androidx.compose.ui.text.input.VisualTransformation
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.RecoveryStep;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001aY\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0015\u001a}\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\r2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u001d\u00a8\u0006\u001e\u00b2\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0017\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\rX\u008a\u008e\u0002"}, d2={"SharedPasswordRecoveryScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EmailStep", "email", "", "onEmailChange", "Lkotlin/Function1;", "isLoading", "", "onSubmit", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "CodeStep", "code", "onCodeChange", "newPassword", "onPasswordChange", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "SuccessStep", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "uiState", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;"})
@SourceDebugExtension(value={"SMAP\nPasswordRecoveryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,377:1\n1047#2,6:378\n1047#2,6:384\n1047#2,6:390\n1047#2,6:396\n1047#2,6:403\n1047#2,6:411\n1047#2,6:422\n1047#2,6:429\n1047#2,6:486\n1047#2,6:492\n1047#2,6:498\n1047#2,6:504\n1047#2,6:510\n1047#2,6:589\n75#3:402\n142#4:409\n142#4:410\n142#4:417\n142#4:418\n142#4:419\n142#4:420\n142#4:421\n142#4:428\n142#4:435\n142#4:436\n142#4:437\n142#4:438\n142#4:439\n142#4:440\n142#4:441\n142#4:442\n142#4:443\n142#4:551\n142#4:552\n142#4:595\n142#4:600\n142#4:601\n85#5:444\n85#5:445\n117#5,2:446\n85#5:448\n117#5,2:449\n85#5:451\n117#5,2:452\n87#6:454\n84#6,9:455\n94#6:519\n87#6:553\n84#6,9:554\n94#6:588\n81#7,6:464\n88#7,6:479\n96#7:518\n81#7,6:529\n88#7,6:544\n81#7,6:563\n88#7,6:578\n96#7:587\n96#7:598\n402#8,9:470\n411#8:485\n412#8,2:516\n402#8,9:535\n411#8:550\n402#8,9:569\n411#8,3:584\n412#8,2:596\n70#9:520\n68#9,8:521\n77#9:599\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt\n*L\n77#1:378,6\n78#1:384,6\n79#1:390,6\n80#1:396,6\n83#1:403,6\n227#1:411,6\n293#1:422,6\n310#1:429,6\n141#1:486,6\n143#1:492,6\n150#1:498,6\n152#1:504,6\n154#1:510,6\n166#1:589,6\n81#1:402\n206#1:409\n215#1:410\n234#1:417\n238#1:418\n240#1:419\n275#1:420\n284#1:421\n297#1:428\n317#1:435\n321#1:436\n323#1:437\n343#1:438\n346#1:439\n354#1:440\n363#1:441\n367#1:442\n368#1:443\n126#1:551\n127#1:552\n176#1:595\n247#1:600\n330#1:601\n76#1:444\n77#1:445\n77#1:446,2\n78#1:448\n78#1:449,2\n79#1:451\n79#1:452,2\n134#1:454\n134#1:455,9\n134#1:519\n122#1:553\n122#1:554,9\n122#1:588\n134#1:464,6\n134#1:479,6\n134#1:518\n106#1:529,6\n106#1:544,6\n122#1:563,6\n122#1:578,6\n122#1:587\n106#1:598\n134#1:470,9\n134#1:485\n134#1:516,2\n106#1:535,9\n106#1:550\n122#1:569,9\n122#1:584,3\n106#1:596,2\n106#1:520\n106#1:521,8\n106#1:599\n*E\n"})
public final class PasswordRecoveryScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=510470221, startOffset=3214, endOffset=7544)
    private static void SharedPasswordRecoveryScreen(AuthViewModel viewModel, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(510470221);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void this_$iv;
            Object object2;
            Object object3;
            Object value$iv;
            Object object4;
            MutableState mutableState;
            MutableState mutableState2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)510470221, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen (PasswordRecoveryScreen.kt:74)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                mutableState2 = value$iv;
            } else {
                mutableState2 = value$iv;
            }
            MutableState email$delegate = mutableState = (MutableState)mutableState2;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv2;
            }
            $this$cache$iv2 = (MutableState)object4;
            MutableState code$delegate = $this$cache$iv2;
            Composer $this$cache$iv4 = $composer;
            it$iv = $this$cache$iv4.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv4.updateRememberedValue(value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv3 = (MutableState)object3;
            MutableState newPassword$delegate = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            Object it$iv3 = $this$cache$iv5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                SnackbarHostState value$iv3 = new SnackbarHostState();
                $this$cache$iv5.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv3;
            }
            it$iv3 = (SnackbarHostState)object2;
            SnackbarHostState snackbarHostState = it$iv3;
            $this$cache$iv5 = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            it$iv2 = $composer;
            value$iv = it$iv2.consume((CompositionLocal)this_$iv);
            FocusManager focusManager = (FocusManager)value$iv;
            String string2 = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)uiState$delegate).getError();
            it$iv2 = $composer;
            boolean invalid$iv = $composer.changed((Object)uiState$delegate) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                string2 = $dirty = string2;
                Function2 value$iv4 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((State<AuthUiState>)uiState$delegate, snackbarHostState, viewModel, null){
                    private AuthViewModel L$0$5f790d9c;
                    private Object L$1;
                    private int label;
                    private /* synthetic */ State<AuthUiState> $uiState$delegate;
                    private /* synthetic */ SnackbarHostState $snackbarHostState;
                    private /* synthetic */ AuthViewModel $viewModel;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$uiState$delegate = var1_1;
                        this.$snackbarHostState = var2_2;
                        this.$viewModel = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = PasswordRecoveryScreenKt.access$SharedPasswordRecoveryScreen$lambda$0(this.$uiState$delegate).getError();
                                if (v0 == null) break;
                                $result = v0;
                                var2_3 = this.$snackbarHostState;
                                this.L$0$5f790d9c = var3_4 = this.$viewModel;
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                this.label = 1;
                                if (SnackbarHostState.showSnackbar$default((SnackbarHostState)var2_3, (String)it, null, (boolean)false, null, (Continuation)this, (int)14, null) == var4_2) {
                                    return var4_2;
                                }
                                ** GOTO lbl20
                            }
                            case 1: {
                                (String)this.L$1;
                                var3_4 = this.L$0$5f790d9c;
                                ResultKt.throwOnFailure((Object)var1_1);
lbl20:
                                // 2 sources

                                var3_4.clearError();
                                break;
                            }
                        }
                        return Unit.INSTANCE;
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
                $this$cache$iv.updateRememberedValue((Object)value$iv4);
                object = value$iv4;
            } else {
                object = it$iv4;
            }
            Function2 function2 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)string2, (Function2)function2, (Composer)$composer, (int)0);
            ScaffoldKt.Scaffold-TvnljyQ(null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-133763949, (boolean)true, (arg_0, arg_1) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$12(snackbarHostState, arg_0, arg_1), (Composer)$composer, (int)54)), null, (int)0, (long)Color.Companion.getTransparent-0d7_KjU(), (long)0L, (WindowInsets)WindowInsetsKt.WindowInsets((int)0, (int)0, (int)0, (int)0), (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)818623644, (boolean)true, (arg_0, arg_1, arg_2) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13(uiState$delegate, viewModel, onBack, focusManager, email$delegate, code$delegate, newPassword$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)806882304, (int)183);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$14(authViewModel, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-359982449, startOffset=7566, endOffset=9391)
    private static final void EmailStep(String email, Function1<? super String, Unit> onEmailChange, boolean isLoading, Function0<Unit> onSubmit, FocusManager focusManager, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-359982449);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)email) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onEmailChange) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(isLoading) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onSubmit) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (($changed & 0x8000) == 0 ? $composer.changed((Object)focusManager) : $composer.changedInstance((Object)focusManager)) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Function1 function1;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-359982449, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.EmailStep (PasswordRecoveryScreen.kt:194)");
            }
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = TextUnitKt.getSp((int)28);
            Object object = TextStyle.copy-p1EtxEg$default((TextStyle)textStyle, (long)0L, (long)l, (FontWeight)fontWeight, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFF9, null);
            long l2 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Recuperar Contrase\u00f1a", null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object, (Composer)$composer, (int)6, (int)0, (int)130042);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            object = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
            l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Ingresa tu email y te enviaremos un c\u00f3digo de verificaci\u00f3n", null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object, (Composer)$composer, (int)390, (int)0, (int)130042);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), (Composer)$composer, (int)6);
            String string2 = email;
            Function1<? super String, Unit> function12 = onEmailChange;
            String string3 = "Email";
            Modifier modifier = null;
            String string4 = null;
            Function1 function13 = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$-426219526$KawaiiAnimesKMP_composeApp();
            Function2<? super Composer, ? super Integer, Unit> function2 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, KeyboardType.Companion.getEmail-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), null, null, null, 115, null);
            Composer composer = $composer;
            boolean invalid$iv = (($dirty & 0xE000) == 16384 || ($dirty & 0x8000) != 0 && $composer.changedInstance((Object)focusManager)) | ($dirty & 0x1C00) == 2048;
            Function1 it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                KeyboardOptions keyboardOptions2 = keyboardOptions;
                it$iv = function13;
                String string5 = string3;
                Function1<? super String, Unit> function14 = function12;
                object = string2;
                Function1 function15 = arg_0 -> PasswordRecoveryScreenKt.EmailStep$lambda$0$0(focusManager, onSubmit, arg_0);
                string2 = object;
                function12 = function14;
                string3 = string5;
                modifier = null;
                string4 = null;
                function13 = it$iv;
                function2 = null;
                visualTransformation = null;
                keyboardOptions = keyboardOptions2;
                Function1 value$iv = function15;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = it$iv;
            }
            object = function1;
            LoginScreenKt.AuthTextField(string2, function12, string3, modifier, string4, (Function2<? super Composer, ? super Integer, Unit>)function13, function2, visualTransformation, keyboardOptions, new KeyboardActions((Function1)object, null, null, null, null, null, 62, null), $composer, 0x6030180 | 0xE & $dirty | 0x70 & $dirty, 216);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer, (int)6);
            ButtonKt.Button(onSubmit, (Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)52.0f)), (!isLoading ? 1 : 0) != 0, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))), (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer, 24624, 12), null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1110961311, (boolean)true, (arg_0, arg_1, arg_2) -> PasswordRecoveryScreenKt.EmailStep$lambda$1(isLoading, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30000030 | 0xE & $dirty >> 9), (int)480);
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
            String string6;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PasswordRecoveryScreenKt.EmailStep$lambda$2(string6, (Function1)var1_1, (boolean)var2_2, (Function0)var3_3, focusManager, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1546650379, startOffset=9413, endOffset=11811)
    private static final void CodeStep(String email, String code, Function1<? super String, Unit> onCodeChange, String newPassword, Function1<? super String, Unit> onPasswordChange, boolean isLoading, Function0<Unit> onSubmit, FocusManager focusManager, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1546650379);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)email) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)code) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onCodeChange) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed((Object)newPassword) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onPasswordChange) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed(isLoading) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onSubmit) ? 0x100000 : 524288;
        }
        if (($changed & 0xC00000) == 0) {
            $dirty |= (($changed & 0x1000000) == 0 ? $composer.changed((Object)focusManager) : $composer.changedInstance((Object)focusManager)) ? 0x800000 : 0x400000;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            Function1 function1;
            Object value$iv;
            Function1 function12;
            KeyboardOptions keyboardOptions;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1546650379, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.CodeStep (PasswordRecoveryScreen.kt:263)");
            }
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = TextUnitKt.getSp((int)28);
            Object object2 = TextStyle.copy-p1EtxEg$default((TextStyle)textStyle, (long)0L, (long)l, (FontWeight)fontWeight, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFF9, null);
            long l2 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Verificar C\u00f3digo", null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object2, (Composer)$composer, (int)6, (int)0, (int)130042);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            object2 = "C\u00f3digo enviado a " + email;
            TextStyle textStyle2 = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
            long l3 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            int n2 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)object2, null, (long)l3, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n2), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer, (int)384, (int)0, (int)130042);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), (Composer)$composer, (int)6);
            String string2 = code;
            Function1<? super String, Unit> function13 = onCodeChange;
            String string3 = "C\u00f3digo";
            Modifier modifier = null;
            String string4 = null;
            Function1 function14 = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$901957418$KawaiiAnimesKMP_composeApp();
            Function2<? super Composer, ? super Integer, Unit> function2 = null;
            VisualTransformation visualTransformation = null;
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, 0, ImeAction.Companion.getNext-eUduSuo(), null, null, null, 119, null);
            textStyle2 = $composer;
            boolean invalid$iv2 = ($dirty & 0x1C00000) == 0x800000 || ($dirty & 0x1000000) != 0 && $composer.changedInstance((Object)focusManager);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                keyboardOptions = keyboardOptions2;
                it$iv = function14;
                String string5 = string3;
                Function1<? super String, Unit> invalid$iv2 = function13;
                object2 = string2;
                function12 = arg_0 -> PasswordRecoveryScreenKt.CodeStep$lambda$0$0(focusManager, arg_0);
                string2 = object2;
                function13 = invalid$iv2;
                string3 = string5;
                modifier = null;
                string4 = null;
                function14 = it$iv;
                function2 = null;
                visualTransformation = null;
                keyboardOptions2 = keyboardOptions;
                value$iv = function12;
                $this$cache$iv.updateRememberedValue(value$iv);
                function1 = value$iv;
            } else {
                function1 = it$iv;
            }
            value$iv = function1;
            LoginScreenKt.AuthTextField(string2, function13, string3, modifier, string4, (Function2<? super Composer, ? super Integer, Unit>)function14, function2, visualTransformation, keyboardOptions2, new KeyboardActions(null, null, value$iv, null, null, null, 59, null), $composer, 0x6030180 | 0xE & $dirty >> 3 | 0x70 & $dirty >> 3, 216);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer, (int)6);
            String string6 = newPassword;
            Function1<? super String, Unit> function15 = onPasswordChange;
            String string7 = "Nueva contrase\u00f1a (m\u00ednimo 7 caracteres)";
            Modifier modifier2 = null;
            String string8 = null;
            Object object3 = ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$-1026937375$KawaiiAnimesKMP_composeApp();
            Function2<? super Composer, ? super Integer, Unit> function22 = null;
            VisualTransformation visualTransformation2 = (VisualTransformation)new PasswordVisualTransformation('\u0000', 1, null);
            KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, null, KeyboardType.Companion.getPassword-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), null, null, null, 115, null);
            $this$cache$iv = $composer;
            boolean invalid$iv3 = (($dirty & 0x1C00000) == 0x800000 || ($dirty & 0x1000000) != 0 && $composer.changedInstance((Object)focusManager)) | ($dirty & 0x380000) == 0x100000;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                keyboardOptions = keyboardOptions3;
                function12 = visualTransformation2;
                it$iv = object3;
                String string9 = string7;
                Function1<? super String, Unit> function16 = function15;
                value$iv = string6;
                Function1 function17 = arg_0 -> PasswordRecoveryScreenKt.CodeStep$lambda$1$0(focusManager, onSubmit, arg_0);
                string6 = value$iv;
                function15 = function16;
                string7 = string9;
                modifier2 = null;
                string8 = null;
                object3 = it$iv;
                function22 = null;
                visualTransformation2 = function12;
                keyboardOptions3 = keyboardOptions;
                value$iv = function17;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            object2 = object;
            LoginScreenKt.AuthTextField(string6, function15, string7, modifier2, string8, (Function2<? super Composer, ? super Integer, Unit>)object3, function22, visualTransformation2, keyboardOptions3, new KeyboardActions((Function1)object2, null, null, null, null, null, 62, null), $composer, 0x6030180 | 0xE & $dirty >> 9 | 0x70 & $dirty >> 9, 88);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer, (int)6);
            ButtonKt.Button(onSubmit, (Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)52.0f)), (!isLoading ? 1 : 0) != 0, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))), (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer, 24624, 12), null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1911544037, (boolean)true, (arg_0, arg_1, arg_2) -> PasswordRecoveryScreenKt.CodeStep$lambda$2(isLoading, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30000030 | 0xE & $dirty >> 18), (int)480);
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
            String string10;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PasswordRecoveryScreenKt.CodeStep$lambda$3(string10, (String)var1_1, (Function1)var2_2, (String)var3_3, onPasswordChange, isLoading, onSubmit, focusManager, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-615268981, startOffset=11833, endOffset=12962)
    private static final void SuccessStep(Function0<Unit> onBack, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-615268981);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-615268981, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SuccessStep (PasswordRecoveryScreen.kt:337)");
            }
            ImageVector imageVector = CheckCircleKt.getCheckCircle((Icons.Filled)Icons.Filled.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_success(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)64.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)384, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer, (int)6);
            imageVector = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getHeadlineSmall(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null);
            long l2 = com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8();
            TextKt.Text-Nvy7gAk((String)"\u00a1Contrase\u00f1a restaurada!", null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)imageVector, (Composer)$composer, (int)6, (int)0, (int)131066);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            imageVector = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
            l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Ya puedes iniciar sesi\u00f3n con tu nueva contrase\u00f1a", null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)imageVector, (Composer)$composer, (int)390, (int)0, (int)130042);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer, (int)6);
            ButtonKt.Button(onBack, (Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)52.0f)), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))), (ButtonColors)ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.darkdeveloper.kawaiianimes.ui.theme.ColorKt.getRed8(), Color.Companion.getBlack-0d7_KjU(), 0L, 0L, $composer, 24624, 12), null, null, null, null, ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$-314026085$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)(0x30000030 | 0xE & var3_3), (int)484);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PasswordRecoveryScreenKt.SuccessStep$lambda$0(function0, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static final AuthUiState SharedPasswordRecoveryScreen$lambda$0(State<AuthUiState> $uiState$delegate) {
        State<AuthUiState> state2 = $uiState$delegate;
        return (AuthUiState)state2.getValue();
    }

    private static final String SharedPasswordRecoveryScreen$lambda$2(MutableState<String> $email$delegate) {
        State state2 = (State)$email$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SharedPasswordRecoveryScreen$lambda$3(MutableState<String> $email$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String SharedPasswordRecoveryScreen$lambda$5(MutableState<String> $code$delegate) {
        State state2 = (State)$code$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SharedPasswordRecoveryScreen$lambda$6(MutableState<String> $code$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String SharedPasswordRecoveryScreen$lambda$8(MutableState<String> $newPassword$delegate) {
        State state2 = (State)$newPassword$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SharedPasswordRecoveryScreen$lambda$9(MutableState<String> $newPassword$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-133763949, startOffset=3837, endOffset=4223)
    private static final Unit SharedPasswordRecoveryScreen$lambda$12(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            SnackbarHostState snackbarHostState;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-133763949, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous> (PasswordRecoveryScreen.kt:91)");
            }
            SnackbarHostKt.SnackbarHost((SnackbarHostState)snackbarHostState, (Modifier)WindowInsetsPadding_skikoKt.navigationBarsPadding((Modifier)((Modifier)Modifier.Companion)), ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$-1919853280$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)390, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$0$0(MutableState $email$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$1$0(AuthViewModel $viewModel, MutableState $email$delegate) {
        void var1_1;
        $viewModel.requestPasswordCode(PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$2((MutableState<String>)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$2$0(MutableState $code$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$3$0(MutableState $newPassword$delegate, String it) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        mutableState.setValue((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$4$0(AuthViewModel $viewModel, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate) {
        void var3_3;
        void var2_2;
        void var1_1;
        $viewModel.restorePassword(PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$2((MutableState<String>)var1_1), PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$5((MutableState<String>)var2_2), PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$8((MutableState<String>)var3_3));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=475422470, startOffset=5355, endOffset=6749)
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$0$0(AuthViewModel $viewModel, FocusManager $focusManager, Function0 $onBack, MutableState $email$delegate, State $uiState$delegate, MutableState $code$delegate, MutableState $newPassword$delegate, AnimatedContentScope $this$AnimatedContent, RecoveryStep step, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedContent, (String)"$this$AnimatedContent");
        Intrinsics.checkNotNullParameter((Object)((Object)step), (String)"step");
        int $dirty2 = $changed2;
        if (($changed2 & 0x30) == 0) {
            $dirty2 |= $composer.changed(((Enum)step).ordinal()) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty2 & 0x91) != 144, $dirty2 & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)475422470, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PasswordRecoveryScreen.kt:133)");
            }
            Alignment.Horizontal $dirty2 = Alignment.Companion.getCenterHorizontally();
            Modifier $changed2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment.Horizontal horizontal = $dirty2;
            Composer $composer$iv = $composer;
            $dirty2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$dirty2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
                case 1: {
                    Function1 function1;
                    String string2;
                    Function1 function12;
                    Object value$iv;
                    void $composer2;
                    $composer2.startReplaceGroup(1045151480);
                    Object object = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$2((MutableState<String>)$email$delegate);
                    Function1 $this$cache$iv = $composer2;
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        object = it$iv = object;
                        value$iv = arg_0 -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$0$0($email$delegate, arg_0);
                        $this$cache$iv.updateRememberedValue(value$iv);
                        function12 = value$iv;
                    } else {
                        function12 = value$iv;
                    }
                    Function1 function13 = $this$cache$iv = (Function1)function12;
                    boolean bl = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)$uiState$delegate).isLoading();
                    $this$cache$iv = $composer2;
                    boolean invalid$iv = $composer2.changedInstance((Object)$viewModel);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        boolean bl2 = bl;
                        Function1 function14 = function13;
                        it$iv = object;
                        string2 = () -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$1$0($viewModel, $email$delegate);
                        object = it$iv;
                        function13 = function14;
                        bl = bl2;
                        value$iv = string2;
                        $this$cache$iv.updateRememberedValue(value$iv);
                        function1 = value$iv;
                    } else {
                        function1 = value$iv;
                    }
                    $this$cache$iv = (Function0)function1;
                    PasswordRecoveryScreenKt.EmailStep((String)object, (Function1<? super String, Unit>)function13, bl, (Function0<Unit>)$this$cache$iv, $focusManager, (Composer)$composer2, 48);
                    $composer2.endReplaceGroup();
                    break;
                }
                case 2: {
                    void var1_1;
                    Object object;
                    Function0 function02;
                    void invalid$iv;
                    Function1 function1;
                    Function1 function15;
                    Function1 function16;
                    String string2;
                    Object value$iv;
                    void $composer2;
                    $composer2.startReplaceGroup(1045164821);
                    Object object2 = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$2((MutableState<String>)$email$delegate);
                    String string3 = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$5((MutableState<String>)$code$delegate);
                    Function1 $this$cache$iv = $composer2;
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        String string4 = string3;
                        it$iv = object2;
                        function16 = arg_0 -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$2$0($code$delegate, arg_0);
                        object2 = it$iv;
                        string3 = string4;
                        value$iv = function16;
                        $this$cache$iv.updateRememberedValue(value$iv);
                        function15 = value$iv;
                    } else {
                        function15 = value$iv;
                    }
                    Function1 function17 = $this$cache$iv = (Function1)function15;
                    String string5 = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$8((MutableState<String>)$newPassword$delegate);
                    $this$cache$iv = $composer2;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        string2 = string5;
                        function16 = function17;
                        String string6 = string3;
                        it$iv = object2;
                        function0 = arg_0 -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$3$0($newPassword$delegate, arg_0);
                        object2 = it$iv;
                        string3 = string6;
                        function17 = function16;
                        string5 = string2;
                        value$iv = function0;
                        $this$cache$iv.updateRememberedValue(value$iv);
                        function1 = value$iv;
                    } else {
                        function1 = value$iv;
                    }
                    Function1 function18 = $this$cache$iv = function1;
                    boolean bl = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)invalid$iv).isLoading();
                    $this$cache$iv = $composer2;
                    boolean invalid$iv2 = $composer2.changedInstance((Object)$viewModel);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                        void var3_3;
                        AuthViewModel authViewModel;
                        boolean bl3 = bl;
                        function0 = function18;
                        string2 = string5;
                        function16 = function17;
                        String string7 = string3;
                        it$iv = object2;
                        authViewModel = () -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0$0$4$0(authViewModel, (MutableState)var3_3, $code$delegate, $newPassword$delegate);
                        object2 = it$iv;
                        string3 = string7;
                        function17 = function16;
                        string5 = string2;
                        function18 = function0;
                        bl = bl3;
                        value$iv = authViewModel;
                        function02.updateRememberedValue(value$iv);
                        object = value$iv;
                    } else {
                        void var8_12;
                        object = var8_12;
                    }
                    function02 = (Function0)object;
                    PasswordRecoveryScreenKt.CodeStep((String)object2, string3, (Function1<? super String, Unit>)function17, string5, (Function1<? super String, Unit>)function18, bl, (Function0<Unit>)function02, (FocusManager)var1_1, (Composer)$composer2, 24960);
                    $composer2.endReplaceGroup();
                    break;
                }
                case 3: {
                    Function0 function02;
                    void $composer2;
                    $composer2.startReplaceGroup(1045183596);
                    PasswordRecoveryScreenKt.SuccessStep((Function0<Unit>)function02, (Composer)$composer2, 0);
                    $composer2.endReplaceGroup();
                    break;
                }
                default: {
                    void $composer2;
                    $composer2.startReplaceGroup(1045150204);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var9_13;
            var9_13.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$13$0$1$0(AuthViewModel $viewModel, Function0 $onBack, State $uiState$delegate) {
        if (PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)$uiState$delegate).getRecoveryStep() != RecoveryStep.EMAIL) {
            AuthViewModel authViewModel;
            authViewModel.resetRecovery();
        } else {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=818623644, startOffset=4331, endOffset=7542)
    private static final Unit SharedPasswordRecoveryScreen$lambda$13(State $uiState$delegate, AuthViewModel $viewModel, Function0 $onBack, FocusManager $focusManager, MutableState $email$delegate, MutableState $code$delegate, MutableState $newPassword$delegate, PaddingValues padding, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)padding, (String)"padding");
        int $dirty = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty |= $composer.changed((Object)padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function0 function0;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)818623644, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen.<anonymous> (PasswordRecoveryScreen.kt:105)");
            }
            Modifier modifier = new Color[3];
            Modifier $changed2 = modifier;
            modifier[0] = Color.box-impl((long)ColorKt.Color((long)0xFF0D0D0DL));
            $changed2[1] = Color.box-impl((long)ColorKt.Color((long)4279894016L));
            $changed2[2] = Color.box-impl((long)ColorKt.Color((long)0xFF0D0D0DL));
            $changed2 = WindowInsetsPadding_skikoKt.navigationBarsPadding((Modifier)PaddingKt.padding((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$changed2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (PaddingValues)padding));
            padding = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$SharedPasswordRecoveryScreen_u24lambda_u2413_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = PaddingKt.padding-VpY3zN4$default((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), false, null, false, (Composer)$composer3, 6, 7), (float)Dp.constructor-impl((float)32.0f), (float)0.0f, (int)2, null), (float)0.0f, (float)Dp.constructor-impl((float)24.0f), (int)1, null);
            $this$Layout_u24lambda_u240$iv$iv = Alignment.Companion.getCenterHorizontally();
            void $composer$iv3 = $composer3;
            localMap$iv$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)localMap$iv$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)48);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            AnimatedContentKt.AnimatedContent((Object)((Object)PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)$uiState$delegate).getRecoveryStep()), null, null, null, (String)"recovery_step", null, (Function4)((Function4)ComposableLambdaKt.rememberComposableLambda((int)475422470, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$0$0($viewModel, $focusManager, $onBack, $email$delegate, $uiState$delegate, $code$delegate, $newPassword$delegate, arg_0, arg_1, arg_2, arg_3), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)1597440, (int)46);
            $composer$iv$iv$iv2.endNode();
            measurePolicy$iv$iv = $composer3;
            boolean invalid$iv = $composer3.changed((Object)$uiState$delegate) | $composer3.changedInstance((Object)$viewModel) | $composer3.changed((Object)$onBack);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                State state2;
                void var2_2;
                void var1_1;
                Function0 value$iv = () -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13$0$1$0((AuthViewModel)var1_1, (Function0)var2_2, state2);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function0 = value$iv;
            } else {
                void var3_3;
                function0 = var3_3;
            }
            Function0 function04 = function0;
            IconButtonKt.IconButton((Function0)function04, (Modifier)PaddingKt.padding-3ABfNKs((Modifier)WindowInsetsPadding_skikoKt.statusBarsPadding((Modifier)$this$SharedPasswordRecoveryScreen_u24lambda_u2413_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart())), (float)Dp.constructor-impl((float)8.0f)), (boolean)false, null, null, null, ComposableSingletons$PasswordRecoveryScreenKt.INSTANCE.getLambda$1086849656$KawaiiAnimesKMP_composeApp(), (Composer)$composer3, (int)0x180000, (int)60);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var8_8;
            var8_8.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedPasswordRecoveryScreen$lambda$14(AuthViewModel $viewModel, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        block16: {
            void var1_1;
            void var3_4;
            void var2_2;
            int n = RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1));
            Composer composer = var3_4;
            AuthViewModel authViewModel = $viewModel;
            Intrinsics.checkNotNullParameter((Object)((Object)authViewModel), (String)"viewModel");
            Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onBack");
            composer = composer.startRestartGroup(510470221);
            int n2 = n;
            if ((n & 6) == 0) {
                n2 |= ((n & 8) == 0 ? composer.changed((Object)authViewModel) : composer.changedInstance((Object)authViewModel)) ? 4 : 2;
            }
            if ((n & 0x30) == 0) {
                n2 |= composer.changedInstance((Object)var1_1) ? 32 : 16;
            }
            if (composer.shouldExecute((n2 & 0x13) != 18, n2 & 1)) {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                MutableState mutableState;
                Object object7;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)510470221, (int)n2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SharedPasswordRecoveryScreen (PasswordRecoveryScreen.kt:74)");
                }
                State state2 = FlowExtKt.collectAsStateWithLifecycle(authViewModel.getUiState(), null, null, null, (Composer)composer, (int)0, (int)7);
                Composer composer2 = composer;
                Object object8 = composer2.rememberedValue();
                if (object8 == Composer.Companion.getEmpty()) {
                    object8 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    composer2.updateRememberedValue(object8);
                    object7 = object8;
                } else {
                    object7 = object8;
                }
                MutableState mutableState2 = mutableState = (MutableState)object7;
                Composer composer3 = composer;
                Object object9 = composer3.rememberedValue();
                if (object9 == Composer.Companion.getEmpty()) {
                    object6 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    composer3.updateRememberedValue(object6);
                    object5 = object6;
                } else {
                    object5 = object9;
                }
                composer2 = (MutableState)object5;
                mutableState = composer2;
                object6 = composer;
                object8 = object6.rememberedValue();
                if (object8 == Composer.Companion.getEmpty()) {
                    object4 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                    object6.updateRememberedValue(object4);
                    object3 = object4;
                } else {
                    object3 = object8;
                }
                composer2 = composer3 = (MutableState)object3;
                object8 = composer;
                object6 = object8.rememberedValue();
                if (object6 == Composer.Companion.getEmpty()) {
                    composer3 = new SnackbarHostState();
                    object8.updateRememberedValue((Object)composer3);
                    object2 = composer3;
                } else {
                    object2 = object6;
                }
                object6 = (SnackbarHostState)object2;
                composer3 = object6;
                object8 = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
                object9 = composer;
                object4 = object9.consume((CompositionLocal)object8);
                object6 = (FocusManager)object4;
                String string2 = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)state2).getError();
                object9 = composer;
                boolean bl = composer.changed((Object)state2) | ((n2 & 0xE) == 4 || (n2 & 8) != 0 && composer.changedInstance((Object)authViewModel));
                object4 = object9.rememberedValue();
                if (bl || object4 == Composer.Companion.getEmpty()) {
                    String string3;
                    string2 = string3 = string2;
                    string3 = (Function2)new /* invalid duplicate definition of identical inner class */;
                    object9.updateRememberedValue((Object)string3);
                    object = string3;
                } else {
                    object = object4;
                }
                Function2 function2 = (Function2)object;
                EffectsKt.LaunchedEffect((Object)string2, (Function2)function2, (Composer)composer, (int)0);
                ScaffoldKt.Scaffold-TvnljyQ(null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-133763949, (boolean)true, (arg_0, arg_1) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$12((SnackbarHostState)composer3, arg_0, arg_1), (Composer)composer, (int)54)), null, (int)0, (long)Color.Companion.getTransparent-0d7_KjU(), (long)0L, (WindowInsets)WindowInsetsKt.WindowInsets((int)0, (int)0, (int)0, (int)0), (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)818623644, (boolean)true, (arg_0, arg_1, arg_2) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$13(state2, authViewModel, (Function0)var1_1, (FocusManager)object6, mutableState2, mutableState, (MutableState)composer2, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), (Composer)composer, (int)806882304, (int)183);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block16;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$14(authViewModel, (Function0)var1_1, n, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmailStep$lambda$0$0(FocusManager $focusManager, Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
        void var1_1;
        FocusManager focusManager;
        Intrinsics.checkNotNullParameter((Object)$this$KeyboardActions, (String)"$this$KeyboardActions");
        FocusManager.clearFocus$default((FocusManager)focusManager, (boolean)false, (int)1, null);
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1110961311, startOffset=9122, endOffset=9389)
    private static final Unit EmailStep$lambda$1(boolean $isLoading, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1110961311, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.EmailStep.<anonymous> (PasswordRecoveryScreen.kt:245)");
            }
            if (bl) {
                $composer.startReplaceGroup(-369538949);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (long)Color.Companion.getBlack-0d7_KjU(), (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)438, (int)56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-369429147);
                TextKt.Text-Nvy7gAk((String)"Enviar C\u00f3digo", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)6, (int)0, (int)131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmailStep$lambda$2(String $email, Function1 $onEmailChange, boolean $isLoading, Function0 $onSubmit, FocusManager $focusManager, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PasswordRecoveryScreenKt.EmailStep($email, (Function1<? super String, Unit>)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $focusManager, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit CodeStep$lambda$0$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
        FocusManager focusManager;
        Intrinsics.checkNotNullParameter((Object)$this$KeyboardActions, (String)"$this$KeyboardActions");
        focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CodeStep$lambda$1$0(FocusManager $focusManager, Function0 $onSubmit, KeyboardActionScope $this$KeyboardActions) {
        void var1_1;
        FocusManager focusManager;
        Intrinsics.checkNotNullParameter((Object)$this$KeyboardActions, (String)"$this$KeyboardActions");
        FocusManager.clearFocus$default((FocusManager)focusManager, (boolean)false, (int)1, null);
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1911544037, startOffset=11535, endOffset=11809)
    private static final Unit CodeStep$lambda$2(boolean $isLoading, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1911544037, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.CodeStep.<anonymous> (PasswordRecoveryScreen.kt:328)");
            }
            if (bl) {
                $composer.startReplaceGroup(-162943371);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (long)Color.Companion.getBlack-0d7_KjU(), (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer, (int)438, (int)56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-162833352);
                TextKt.Text-Nvy7gAk((String)"Restaurar Contrase\u00f1a", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)6, (int)0, (int)131070);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CodeStep$lambda$3(String $email, String $code, Function1 $onCodeChange, String $newPassword, Function1 $onPasswordChange, boolean $isLoading, Function0 $onSubmit, FocusManager $focusManager, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PasswordRecoveryScreenKt.CodeStep($email, (String)var1_1, (Function1<? super String, Unit>)var2_2, (String)var3_3, (Function1<? super String, Unit>)$onPasswordChange, $isLoading, (Function0<Unit>)$onSubmit, $focusManager, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SuccessStep$lambda$0(Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        PasswordRecoveryScreenKt.SuccessStep((Function0<Unit>)$onBack, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AuthUiState access$SharedPasswordRecoveryScreen$lambda$0(State $uiState$delegate) {
        return PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0((State<AuthUiState>)$uiState$delegate);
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

