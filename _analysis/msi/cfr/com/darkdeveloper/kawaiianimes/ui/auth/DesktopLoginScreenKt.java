/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusDirection
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KFunction
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthControlsKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFormValidation;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthNavEvent;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthShellKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthUiState;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthViewModel;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailFieldKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreenKt;
import com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialogKt;
import com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialogKt;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001ay\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0017H\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u0019X\u008a\u008e\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u0019X\u008a\u008e\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010$\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010%\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002"}, d2={"DesktopLoginScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;", "onNavigateToRegister", "Lkotlin/Function0;", "onNavigateToRecovery", "onLoginSuccess", "onBack", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SavedAccountsRow", "accounts", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "enabled", "", "firstFocus", "Landroidx/compose/ui/focus/FocusRequester;", "onFirstFocusChange", "Lkotlin/Function1;", "onPick", "", "onRemove", "(Ljava/util/List;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "saved", "email", "password", "validated", "emailFocused", "accountFocused", "arrived", "focused", "ring", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension(value={"SMAP\nDesktopLoginScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopLoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n1047#2,6:201\n1047#2,6:207\n1047#2,6:213\n1047#2,6:219\n1047#2,6:225\n1047#2,6:231\n1047#2,6:237\n1047#2,6:243\n1047#2,6:249\n1047#2,6:255\n1047#2,6:261\n1047#2,6:267\n1047#2,6:309\n1047#2,6:316\n1047#2,6:322\n1047#2,6:328\n1047#2,6:400\n1047#2,6:440\n1047#2,6:446\n1047#2,6:452\n1047#2,6:458\n1047#2,6:464\n1047#2,6:470\n1047#2,6:476\n1047#2,6:482\n1047#2,6:488\n75#3:273\n142#4:274\n142#4:275\n142#4:315\n142#4:334\n142#4:335\n142#4:406\n87#5:276\n85#5,8:277\n87#5:364\n84#5,9:365\n94#5:399\n94#5:415\n81#6,6:285\n88#6,6:300\n81#6,6:342\n88#6,6:357\n81#6,6:374\n88#6,6:389\n96#6:398\n96#6:409\n96#6:414\n402#7,9:291\n411#7:306\n402#7,9:348\n411#7:363\n402#7,9:380\n411#7,3:395\n412#7,2:407\n412#7,2:412\n2208#8,2:307\n2210#8:411\n99#9,6:336\n106#9:410\n85#10:416\n85#10:417\n85#10:418\n117#10,2:419\n85#10:421\n117#10,2:422\n85#10:424\n117#10,2:425\n85#10:427\n117#10,2:428\n85#10:430\n117#10,2:431\n85#10:433\n117#10,2:434\n85#10:436\n117#10,2:437\n85#10:439\n*S KotlinDebug\n*F\n+ 1 DesktopLoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt\n*L\n56#1:201,6\n57#1:207,6\n58#1:213,6\n59#1:219,6\n60#1:225,6\n61#1:231,6\n62#1:237,6\n70#1:243,6\n71#1:249,6\n73#1:255,6\n76#1:261,6\n77#1:267,6\n147#1:309,6\n156#1:316,6\n160#1:322,6\n178#1:328,6\n192#1:400,6\n96#1:440,6\n97#1:446,6\n98#1:452,6\n103#1:458,6\n110#1:464,6\n111#1:470,6\n116#1:476,6\n123#1:482,6\n126#1:488,6\n141#1:273\n142#1:274\n143#1:275\n154#1:315\n179#1:334\n180#1:335\n193#1:406\n143#1:276\n143#1:277,8\n183#1:364\n183#1:365,9\n183#1:399\n143#1:415\n143#1:285,6\n143#1:300,6\n149#1:342,6\n149#1:357,6\n183#1:374,6\n183#1:389,6\n183#1:398\n149#1:409\n143#1:414\n143#1:291,9\n143#1:306\n149#1:348,9\n149#1:363\n183#1:380,9\n183#1:395,3\n149#1:407,2\n143#1:412,2\n145#1:307,2\n145#1:411\n149#1:336,6\n149#1:410\n54#1:416\n55#1:417\n56#1:418\n56#1:419,2\n57#1:421\n57#1:422,2\n58#1:424\n58#1:425,2\n61#1:427\n61#1:428,2\n62#1:430\n62#1:431,2\n76#1:433\n76#1:434,2\n147#1:436\n147#1:437,2\n148#1:439\n*E\n"})
public final class DesktopLoginScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1380699564, startOffset=2098, endOffset=5607)
    public static final void DesktopLoginScreen(AuthViewModel viewModel, Function0<Unit> onNavigateToRegister, Function0<Unit> onNavigateToRecovery, Function0<Unit> onLoginSuccess, Function0<Unit> onBack, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onNavigateToRegister, (String)"onNavigateToRegister");
        Intrinsics.checkNotNullParameter(onNavigateToRecovery, (String)"onNavigateToRecovery");
        Intrinsics.checkNotNullParameter(onLoginSuccess, (String)"onLoginSuccess");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(-1380699564);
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
            Object object;
            Object object2;
            MutableState mutableState;
            MutableState mutableState2;
            MutableState mutableState3;
            MutableState mutableState4;
            MutableState mutableState5;
            KFunction kFunction;
            MutableState mutableState6;
            MutableState mutableState7;
            Composer $this$cache$iv;
            Object object3;
            Object value$iv;
            Object object4;
            MutableState mutableState8;
            Object object5;
            Object object6;
            MutableState value$iv2;
            Object object7;
            MutableState value$iv3;
            MutableState mutableState9;
            Object object8;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1380699564, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreen (DesktopLoginScreen.kt:52)");
            }
            State state$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiState(), null, null, null, (Composer)$composer, (int)0, (int)7);
            State saved$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSavedAccounts(), null, null, null, (Composer)$composer, (int)0, (int)7);
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object8 = value$iv4;
            } else {
                object8 = it$iv;
            }
            MutableState email$delegate = mutableState9 = (MutableState)object8;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv2;
            }
            $this$cache$iv2 = (MutableState)object7;
            MutableState password$delegate = $this$cache$iv2;
            Composer $this$cache$iv4 = $composer;
            Object it$iv3 = $this$cache$iv4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv3;
            }
            $this$cache$iv3 = (MutableState)object6;
            MutableState validated$delegate = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            Object it$iv4 = $this$cache$iv5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                FocusRequester value$iv5 = new FocusRequester();
                $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                object5 = value$iv5;
            } else {
                object5 = it$iv4;
            }
            $this$cache$iv4 = (FocusRequester)object5;
            FocusRequester emailFocus = $this$cache$iv4;
            Composer $this$cache$iv6 = $composer;
            Object it$iv5 = $this$cache$iv6.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv2 = new FocusRequester();
                $this$cache$iv6.updateRememberedValue((Object)value$iv2);
                mutableState8 = value$iv2;
            } else {
                mutableState8 = value$iv2;
            }
            $this$cache$iv5 = (FocusRequester)mutableState8;
            FocusRequester accountFocus = $this$cache$iv5;
            Composer $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv6;
            }
            $this$cache$iv6 = (MutableState)object4;
            MutableState emailFocused$delegate = $this$cache$iv6;
            Composer $this$cache$iv8 = $composer;
            it$iv5 = $this$cache$iv8.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv8.updateRememberedValue(value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv5;
            }
            $this$cache$iv7 = (MutableState)object3;
            MutableState accountFocused$delegate = $this$cache$iv7;
            boolean valid = AuthFormValidation.INSTANCE.isLoginValid(DesktopLoginScreenKt.DesktopLoginScreen$lambda$3((MutableState<String>)email$delegate), DesktopLoginScreenKt.DesktopLoginScreen$lambda$6((MutableState<String>)password$delegate));
            AuthUiState authUiState = DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)state$delegate);
            it$iv5 = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = authUiState;
                authUiState = value$iv;
                value$iv3 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).transferPremiumAfterLogin();
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState7 = value$iv3;
            } else {
                mutableState7 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState7;
            Object object9 = (Function0)value$iv3;
            $this$cache$iv = $composer;
            invalid$iv = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                it$iv4 = object9;
                value$iv = authUiState;
                KFunction invalid$iv2 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).continueWithoutPremiumTransfer();
                    }
                };
                authUiState = value$iv;
                object9 = it$iv4;
                value$iv3 = invalid$iv2;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState6 = value$iv3;
            } else {
                mutableState6 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState6;
            Function0 function0 = (Function0)value$iv3;
            $this$cache$iv = $composer;
            boolean invalid$iv32 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv32 || it$iv4 == Composer.Companion.getEmpty()) {
                Function0 invalid$iv32 = function0;
                it$iv4 = object9;
                value$iv = authUiState;
                kFunction = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).retryPremiumLoginCheck();
                    }
                };
                authUiState = value$iv;
                object9 = it$iv4;
                function0 = invalid$iv32;
                value$iv3 = kFunction;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState5 = value$iv3;
            } else {
                mutableState5 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState5;
            PremiumLoginDialogKt.PremiumLoginDialog(authUiState, (Function0<Unit>)object9, (Function0<Unit>)function0, (Function0<Unit>)((Function0)value$iv3), $composer, AuthUiState.$stable);
            AuthUiState authUiState2 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)state$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv4 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = authUiState2;
                authUiState2 = value$iv;
                value$iv3 = (KFunction)new Function1<String, Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(String p0) {
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).toggleLoginDevice((String)var1_1);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState4 = value$iv3;
            } else {
                mutableState4 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState4;
            Object object10 = (Function1)value$iv3;
            $this$cache$iv = $composer;
            invalid$iv4 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                it$iv4 = object10;
                value$iv = authUiState2;
                KFunction invalid$iv5 = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).confirmDeviceReplacement();
                    }
                };
                authUiState2 = value$iv;
                object10 = it$iv4;
                value$iv3 = invalid$iv5;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState3 = value$iv3;
            } else {
                mutableState3 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState3;
            Function0 function02 = (Function0)value$iv3;
            $this$cache$iv = $composer;
            boolean invalid$iv62 = ($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv62 || it$iv4 == Composer.Companion.getEmpty()) {
                Function0 invalid$iv62 = function02;
                it$iv4 = object10;
                value$iv = authUiState2;
                kFunction = (KFunction)new Function0<Unit>(viewModel){
                    {
                        void var1_1;
                    }

                    private void invoke() {
                        ((AuthViewModel)((Object)((CallableReference)this).receiver)).cancelDeviceReplacement();
                    }
                };
                authUiState2 = value$iv;
                object10 = it$iv4;
                function02 = invalid$iv62;
                value$iv3 = kFunction;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState2 = value$iv3;
            } else {
                mutableState2 = value$iv3;
            }
            value$iv3 = (KFunction)mutableState2;
            PremiumDeviceLimitDialogKt.PremiumDeviceLimitDialog(authUiState2, (Function1<? super String, Unit>)object10, (Function0<Unit>)function02, (Function0<Unit>)((Function0)value$iv3), $composer, AuthUiState.$stable);
            Boolean bl = !((Collection)DesktopLoginScreenKt.DesktopLoginScreen$lambda$1((State<? extends List<SavedAccount>>)saved$delegate)).isEmpty();
            $this$cache$iv = $composer;
            boolean invalid$iv7 = $composer.changed((Object)saved$delegate);
            it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv7 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = bl;
                bl = value$iv;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(accountFocus, emailFocus, (State<? extends List<SavedAccount>>)saved$delegate, (MutableState<String>)email$delegate, (MutableState<Boolean>)accountFocused$delegate, (MutableState<Boolean>)emailFocused$delegate, null){
                    private int label;
                    private /* synthetic */ FocusRequester $accountFocus;
                    private /* synthetic */ FocusRequester $emailFocus;
                    private /* synthetic */ State<List<SavedAccount>> $saved$delegate;
                    private /* synthetic */ MutableState<String> $email$delegate;
                    private /* synthetic */ MutableState<Boolean> $accountFocused$delegate;
                    private /* synthetic */ MutableState<Boolean> $emailFocused$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$accountFocus = var1_1;
                        this.$emailFocus = var2_2;
                        this.$saved$delegate = var3_3;
                        this.$email$delegate = $email$delegate;
                        this.$accountFocused$delegate = $accountFocused$delegate;
                        this.$emailFocused$delegate = $emailFocused$delegate;
                        super(2, $completion);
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
                                if (!(!((Collection)DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$1(this.$saved$delegate)).isEmpty()) || !(((CharSequence)DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$3(this.$email$delegate)).length() == 0)) break;
                                this.label = 1;
                                if (AutoFocusKt.requestWhenReady(this.$accountFocus, (Function0<Boolean>)((Function0)() -> DesktopLoginScreen.7.1.invokeSuspend$lambda$0(this.$accountFocused$delegate)), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                return Unit.INSTANCE;
                            }
                        }
                        this.label = 2;
                        if (AutoFocusKt.requestWhenReady(this.$emailFocus, (Function0<Boolean>)((Function0)() -> DesktopLoginScreen.7.1.invokeSuspend$lambda$1(this.$emailFocused$delegate)), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                        {
                            case 2: {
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

                    private static final boolean invokeSuspend$lambda$0(MutableState $accountFocused$delegate) {
                        return DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$17($accountFocused$delegate);
                    }

                    private static final boolean invokeSuspend$lambda$1(MutableState $emailFocused$delegate) {
                        return DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$14($emailFocused$delegate);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                mutableState = value$iv3;
            } else {
                mutableState = value$iv3;
            }
            value$iv3 = (Function2)mutableState;
            EffectsKt.LaunchedEffect((Object)bl, (Function2)value$iv3, (Composer)$composer, (int)0);
            Composer $this$cache$iv9 = $composer;
            Object it$iv7 = $this$cache$iv9.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv9.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv7;
            }
            $this$cache$iv = (MutableState)object2;
            MutableState arrived$delegate = $this$cache$iv;
            Object object11 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)state$delegate).getNavigationTarget();
            $this$cache$iv9 = $composer;
            boolean invalid$iv8 = $composer.changed((Object)state$delegate) | ($dirty & 0x1C00) == 2048 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)viewModel));
            it$iv7 = $this$cache$iv9.rememberedValue();
            if (invalid$iv8 || it$iv7 == Composer.Companion.getEmpty()) {
                object11 = it$iv7 = object11;
                Function2 value$iv6 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onLoginSuccess, viewModel, (State<AuthUiState>)state$delegate, (MutableState<Boolean>)arrived$delegate, null){
                    private int label;
                    private /* synthetic */ Function0<Unit> $onLoginSuccess;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
                    private /* synthetic */ MutableState<Boolean> $arrived$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onLoginSuccess = var1_1;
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
                        if (Intrinsics.areEqual((Object)DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$0(this.$state$delegate).getNavigationTarget(), (Object)AuthNavEvent.LoginSuccess.INSTANCE)) {
                            DesktopLoginScreenKt.access$DesktopLoginScreen$lambda$28(this.$arrived$delegate, true);
                            this.$onLoginSuccess.invoke();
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
                $this$cache$iv9.updateRememberedValue((Object)value$iv6);
                object = value$iv6;
            } else {
                object = it$iv7;
            }
            Function2 value$iv6 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)object11, (Function2)value$iv6, (Composer)$composer, (int)0);
            MutableState mutableState10 = arrived$delegate;
            mutableState10 = (State)mutableState10;
            AuthFeedback feedback = (Boolean)mutableState10.getValue() != false ? (AuthFeedback)new AuthFeedback.Done("\u00a1Bienvenido de vuelta!", "Preparando tu inicio", null, 4) : (DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)state$delegate).isLoading() ? (AuthFeedback)new AuthFeedback.Working("Iniciando sesi\u00f3n", "Verificando tus datos") : null);
            AuthShellKt.AuthShell("Bienvenido de vuelta", "Inicia sesi\u00f3n para sincronizar tus listas", onBack, feedback, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)870058621, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$30(accountFocus, viewModel, emailFocus, valid, state$delegate, onNavigateToRecovery, onNavigateToRegister, saved$delegate, accountFocused$delegate, email$delegate, validated$delegate, password$delegate, emailFocused$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x380 & $dirty >> 6, 0);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$31(authViewModel, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, onBack, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1631783281, startOffset=5629, endOffset=9153)
    private static final void SavedAccountsRow(List<SavedAccount> accounts, boolean enabled, FocusRequester firstFocus, Function1<? super Boolean, Unit> onFirstFocusChange, Function1<? super String, Unit> onPick, Function1<? super String, Unit> onRemove, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1631783281);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed(accounts) : $composer.changedInstance(accounts)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(enabled) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)firstFocus) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onFirstFocusChange) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onPick) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onRemove) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            void this_$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1631783281, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SavedAccountsRow (DesktopLoginScreen.kt:139)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            Composer composer = $composer;
            Object object = composer.consume((CompositionLocal)this_$iv);
            FocusManager focusManager = (FocusManager)object;
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
            composer = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            TextKt.Text-Nvy7gAk((String)"Continuar como", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            $composer2.startReplaceGroup(292552732);
            Iterable $this$forEachIndexed$iv = accounts;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object2;
                Object object3;
                Modifier modifier;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void modifier$iv;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv3;
                void modifier$iv2;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                Object object4;
                Modifier value$iv;
                Object object5;
                MutableState mutableState;
                MutableState mutableState2;
                void $this$cache$iv;
                State state2;
                Object object6;
                MutableState value$iv2;
                void account;
                if (($this$Layout_u24lambda_u240$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (SavedAccount)item$iv;
                int index22 = $this$Layout_u24lambda_u240$iv$iv;
                $composer2.startMovableGroup(1658875604, (Object)account.getEmail());
                MutableState $this$cache$iv2 = $composer2;
                Object it$iv = $this$cache$iv2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                    object6 = value$iv2;
                } else {
                    object6 = it$iv;
                }
                MutableState focused$delegate = $this$cache$iv2 = (MutableState)object6;
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(DesktopLoginScreenKt.SavedAccountsRow$lambda$0$0$1((MutableState<Boolean>)$this$cache$iv2) ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"accountRing", null, (Composer)$composer2, (int)432, (int)8);
                State state3 = state2 = ring$delegate;
                Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(DesktopLoginScreenKt.SavedAccountsRow$lambda$0$0$1((MutableState<Boolean>)focused$delegate) ? 0.12f : 0.07f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)shape)).then(index22 == 0 ? FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)firstFocus) : (Modifier)Modifier.Companion);
                void var18_40 = $composer2;
                boolean invalid$iv = $composer.changed(index22) | ($dirty & 0x1C00) == 2048;
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    ring$delegate = modifier2;
                    modifier2 = ring$delegate;
                    value$iv2 = arg_0 -> DesktopLoginScreenKt.SavedAccountsRow$lambda$0$0$4$0(index22, onFirstFocusChange, focused$delegate, arg_0);
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    mutableState2 = value$iv2;
                } else {
                    mutableState2 = value$iv2;
                }
                Function1 index22 = (Function1)mutableState2;
                Modifier modifier3 = FocusChangedModifierKt.onFocusChanged((Modifier)modifier2, (Function1)index22);
                $this$cache$iv = $composer2;
                invalid$iv = $composer.changedInstance((Object)focusManager) | ($dirty & 0x70000) == 131072 | $composer.changedInstance((Object)account);
                it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    ring$delegate = modifier3;
                    modifier3 = ring$delegate;
                    value$iv2 = (Function1)new Function1<KeyEvent, Boolean>(focusManager, onRemove, (SavedAccount)account){
                        private /* synthetic */ FocusManager $focusManager;
                        private /* synthetic */ Function1<String, Unit> $onRemove;
                        private /* synthetic */ SavedAccount $account;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$focusManager = var1_1;
                            this.$onRemove = var2_2;
                            this.$account = var3_3;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Boolean invoke-ZmokQxo(Object event) {
                            boolean bl;
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                            if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                                return Boolean.FALSE;
                            }
                            long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                                this.$focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
                                bl = true;
                            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                                this.$focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getUp-dhqQ-8s());
                                bl = true;
                            } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDelete-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getBackspace-EK5gGoQ())) {
                                this.$onRemove.invoke((Object)this.$account.getEmail());
                                bl = true;
                            } else {
                                bl = false;
                            }
                            return bl;
                        }
                    };
                    $this$cache$iv.updateRememberedValue((Object)value$iv2);
                    mutableState = value$iv2;
                } else {
                    mutableState = value$iv2;
                }
                index22 = (Function1)mutableState;
                ring$delegate = KeyInputModifierKt.onPreviewKeyEvent((Modifier)modifier3, (Function1)index22);
                void $this$cache$iv3 = $composer2;
                Object it$iv3 = $this$cache$iv3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                    object5 = value$iv2;
                } else {
                    object5 = it$iv3;
                }
                it$iv3 = (MutableInteractionSource)object5;
                index22 = it$iv3;
                State state4 = ring$delegate;
                Object object7 = index22;
                Object v8 = null;
                boolean bl = enabled;
                Object v10 = null;
                Object v11 = null;
                $this$cache$iv3 = $composer2;
                boolean invalid$iv22 = ($dirty & 0xE000) == 16384 | $composer.changedInstance((Object)account);
                it$iv3 = $this$cache$iv3.rememberedValue();
                if (invalid$iv22 || it$iv3 == Composer.Companion.getEmpty()) {
                    invalid$iv22 = bl;
                    it$iv3 = object7;
                    ring$delegate = state4;
                    value$iv2 = () -> DesktopLoginScreenKt.SavedAccountsRow$lambda$0$0$7$0(onPick, (SavedAccount)account);
                    state4 = ring$delegate;
                    object7 = it$iv3;
                    v8 = null;
                    bl = invalid$iv22;
                    v10 = null;
                    v11 = null;
                    value$iv = value$iv2;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv3;
                }
                it$iv3 = (Function0)object4;
                value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)state4, (MutableInteractionSource)object7, v8, (boolean)bl, v10, v11, (Function0)it$iv3, (int)24, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)11.0f));
                Arrangement.Horizontal invalid$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                it$iv3 = Alignment.Companion.getCenterVertically();
                void $composer$iv3 = $composer2;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
                horizontalArrangement$iv = modifier$iv2;
                value$iv2 = measurePolicy$iv2;
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
                focused$delegate = ComposeUiNode.Companion.getConstructor();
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                materialized$iv$iv2 = (RowScope)RowScopeInstance.INSTANCE;
                materialized$iv$iv2 = RowScope.weight$default((RowScope)materialized$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
                void $composer$iv4 = $composer2;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv4, (int)0);
                void var64_22 = modifier$iv;
                MeasurePolicy measurePolicy = measurePolicy$iv3;
                void $composer$iv$iv3 = $composer$iv4;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)account.getDisplayName(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)24576, (int)245674);
                TextKt.Text-Nvy7gAk((String)account.getEmail(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)24960, (int)24576, (int)245738);
                $composer$iv$iv$iv3.endNode();
                long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                long l2 = TextUnitKt.getSp((int)12);
                Modifier modifier4 = (Modifier)Modifier.Companion;
                $this$cache$iv3 = $composer2;
                Object it$iv4 = $this$cache$iv3.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    modifier4 = modifier = modifier4;
                    MutableInteractionSource value$iv3 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object3 = value$iv3;
                } else {
                    object3 = it$iv4;
                }
                function0 = (MutableInteractionSource)object3;
                MutableInteractionSource mutableInteractionSource = function0;
                Object v16 = null;
                boolean bl2 = false;
                Object v18 = null;
                Object v19 = null;
                $this$cache$iv3 = $composer2;
                boolean invalid$iv3 = ($dirty & 0x70000) == 131072 | $composer.changedInstance((Object)account);
                it$iv4 = $this$cache$iv3.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                    modifier = modifier4;
                    Function0 function03 = () -> DesktopLoginScreenKt.SavedAccountsRow$lambda$0$0$8$2$0(onRemove, (SavedAccount)account);
                    modifier4 = modifier;
                    mutableInteractionSource = mutableInteractionSource2;
                    v16 = null;
                    bl2 = false;
                    v18 = null;
                    v19 = null;
                    Function0 value$iv4 = function03;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                    object2 = value$iv4;
                } else {
                    object2 = it$iv4;
                }
                function0 = (Function0)object2;
                Modifier modifier5 = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier4, (MutableInteractionSource)mutableInteractionSource, v16, (boolean)bl2, v18, v19, (Function0)function0, (int)28, null), (float)Dp.constructor-impl((float)4.0f));
                TextKt.Text-Nvy7gAk((String)"Quitar", (Modifier)modifier5, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262120);
                $composer$iv$iv$iv2.endNode();
                $composer2.endMovableGroup();
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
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
            List<SavedAccount> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopLoginScreenKt.SavedAccountsRow$lambda$1(list, (boolean)var1_1, (FocusRequester)var2_2, (Function1)var3_3, onPick, onRemove, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final AuthUiState DesktopLoginScreen$lambda$0(State<AuthUiState> $state$delegate) {
        State<AuthUiState> state2 = $state$delegate;
        return (AuthUiState)state2.getValue();
    }

    private static final List<SavedAccount> DesktopLoginScreen$lambda$1(State<? extends List<SavedAccount>> $saved$delegate) {
        State<? extends List<SavedAccount>> state2 = $saved$delegate;
        return (List)state2.getValue();
    }

    private static final String DesktopLoginScreen$lambda$3(MutableState<String> $email$delegate) {
        State state2 = (State)$email$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$4(MutableState<String> $email$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final String DesktopLoginScreen$lambda$6(MutableState<String> $password$delegate) {
        State state2 = (State)$password$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$7(MutableState<String> $password$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final boolean DesktopLoginScreen$lambda$9(MutableState<Boolean> $validated$delegate) {
        State state2 = (State)$validated$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$10(MutableState<Boolean> $validated$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = Boolean.TRUE;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopLoginScreen$lambda$14(MutableState<Boolean> $emailFocused$delegate) {
        State state2 = (State)$emailFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$15(MutableState<Boolean> $emailFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopLoginScreen$lambda$17(MutableState<Boolean> $accountFocused$delegate) {
        State state2 = (State)$accountFocused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$18(MutableState<Boolean> $accountFocused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState<Boolean> validated$delegate, State<AuthUiState> state$delegate, MutableState<String> email$delegate, MutableState<String> password$delegate) {
        void var3_5;
        boolean bl;
        boolean bl2 = true;
        MutableState<Boolean> mutableState = validated$delegate;
        Boolean bl3 = Boolean.TRUE;
        mutableState.setValue((Object)bl3);
        if (bl && !DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)var3_5).isLoading()) {
            void var1_1;
            var1_1.login(DesktopLoginScreenKt.DesktopLoginScreen$lambda$3(email$delegate), DesktopLoginScreenKt.DesktopLoginScreen$lambda$6(password$delegate));
        }
    }

    private static final boolean DesktopLoginScreen$lambda$27(MutableState<Boolean> $arrived$delegate) {
        State state2 = (State)$arrived$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopLoginScreen$lambda$28(MutableState<Boolean> $arrived$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean SavedAccountsRow$lambda$0$0$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SavedAccountsRow$lambda$0$0$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final long SavedAccountsRow$lambda$0$0$3(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLoginScreen$lambda$30$0$0(MutableState $accountFocused$delegate, boolean it) {
        void var1_1;
        MutableState mutableState = $accountFocused$delegate;
        Boolean bl = (boolean)var1_1;
        mutableState.setValue((Object)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLoginScreen$lambda$30$3$0(AuthViewModel $viewModel, MutableState $email$delegate, String it) {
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
    private static final Unit DesktopLoginScreen$lambda$30$5$0(MutableState $emailFocused$delegate, boolean it) {
        void var1_1;
        MutableState mutableState = $emailFocused$delegate;
        Boolean bl = (boolean)var1_1;
        mutableState.setValue((Object)bl);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopLoginScreen$lambda$30$6$0(AuthViewModel $viewModel, MutableState $password$delegate, String it) {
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
    @FunctionKeyMeta(key=870058621, startOffset=4131, endOffset=5605)
    private static final Unit DesktopLoginScreen$lambda$30(FocusRequester $accountFocus, AuthViewModel $viewModel, FocusRequester $emailFocus, boolean $valid, State $state$delegate, Function0 $onNavigateToRecovery, Function0 $onNavigateToRegister, State $saved$delegate, MutableState $accountFocused$delegate, MutableState $email$delegate, MutableState $validated$delegate, MutableState $password$delegate, MutableState $emailFocused$delegate, ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AuthShell, (String)"$this$AuthShell");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            FocusRequester focusRequester;
            Object object2;
            Object object3;
            Object object4;
            Function1 function1;
            Object object5;
            void var2_2;
            Object object6;
            Object object7;
            Function1 function12;
            FocusRequester $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)870058621, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreen.<anonymous> (DesktopLoginScreen.kt:90)");
            }
            if (!((Collection)DesktopLoginScreenKt.DesktopLoginScreen$lambda$1((State<? extends List<SavedAccount>>)$saved$delegate)).isEmpty()) {
                Object object8;
                Object object9;
                Object object10;
                $composer.startReplaceGroup(-211208755);
                Object object11 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$1((State<? extends List<SavedAccount>>)$saved$delegate);
                boolean bl = !DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
                FocusRequester focusRequester2 = $accountFocus;
                $this$cache$iv = $composer;
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    FocusRequester focusRequester3 = focusRequester2;
                    boolean it$iv2 = bl;
                    $saved$delegate = object11;
                    function12 = arg_0 -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$30$0$0($accountFocused$delegate, arg_0);
                    object11 = $saved$delegate;
                    bl = it$iv2;
                    focusRequester2 = focusRequester3;
                    Function1 value$iv = function12;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object10 = value$iv;
                } else {
                    object10 = it$iv2;
                }
                $this$cache$iv = (Function1)object10;
                Function1 function13 = $this$cache$iv;
                $this$cache$iv = $composer;
                boolean invalid$iv2 = $composer.changedInstance((Object)$viewModel);
                Object it$iv32 = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv32 == Composer.Companion.getEmpty()) {
                    function12 = function13;
                    FocusRequester focusRequester4 = focusRequester2;
                    boolean it$iv32 = bl;
                    Object invalid$iv2 = object11;
                    object7 = (KFunction)new Function1<String, Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private void invoke(String p0) {
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                            ((AuthViewModel)((Object)((CallableReference)this).receiver)).quickLogin((String)var1_1);
                        }
                    };
                    object11 = invalid$iv2;
                    bl = it$iv32;
                    focusRequester2 = focusRequester4;
                    function13 = function12;
                    KFunction value$iv = object7;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object9 = value$iv;
                } else {
                    object9 = it$iv32;
                }
                $this$cache$iv = (KFunction)object9;
                Function1 function14 = (Function1)$this$cache$iv;
                $this$cache$iv = $composer;
                boolean invalid$iv32 = $composer.changedInstance((Object)$viewModel);
                Object it$iv42 = $this$cache$iv.rememberedValue();
                if (invalid$iv32 || it$iv42 == Composer.Companion.getEmpty()) {
                    object7 = function14;
                    function12 = function13;
                    FocusRequester focusRequester5 = focusRequester2;
                    boolean it$iv42 = bl;
                    Object invalid$iv32 = object11;
                    KFunction kFunction = (KFunction)new Function1<String, Unit>($viewModel){
                        {
                            void var1_1;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private void invoke(String p0) {
                            void var1_1;
                            Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                            ((AuthViewModel)((Object)((CallableReference)this).receiver)).removeSavedAccount((String)var1_1);
                        }
                    };
                    object11 = invalid$iv32;
                    bl = it$iv42;
                    focusRequester2 = focusRequester5;
                    function13 = function12;
                    function14 = object7;
                    KFunction value$iv = kFunction;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object8 = value$iv;
                } else {
                    object8 = it$iv42;
                }
                $this$cache$iv = (KFunction)object8;
                DesktopLoginScreenKt.SavedAccountsRow((List<SavedAccount>)object11, bl, focusRequester2, (Function1<? super Boolean, Unit>)function13, (Function1<? super String, Unit>)function14, (Function1<? super String, Unit>)((Function1)$this$cache$iv), $composer, 3456);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-210878171);
                $composer.endReplaceGroup();
            }
            String string2 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$3((MutableState<String>)$email$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$viewModel);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                string2 = invalid$iv = string2;
                Function1 value$iv = arg_0 -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$30$3$0($viewModel, $email$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv;
            }
            $this$cache$iv = (Function1)object6;
            Object object12 = $this$cache$iv;
            Object v11 = null;
            Object v12 = null;
            String string3 = AuthFormValidation.INSTANCE.emailError(DesktopLoginScreenKt.DesktopLoginScreen$lambda$3((MutableState<String>)$email$delegate), DesktopLoginScreenKt.DesktopLoginScreen$lambda$9((MutableState<Boolean>)$validated$delegate));
            boolean bl = !DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            void v15 = var2_2;
            $this$cache$iv = $composer;
            invalid$iv4 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                var2_2 = v15;
                boolean bl2 = bl;
                object7 = string3;
                it$iv = object12;
                String invalid$iv4 = string2;
                function12 = (KFunction)new Function0<Unit>($valid, $viewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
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
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopLoginScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopLoginScreenKt.access$DesktopLoginScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string2 = invalid$iv4;
                object12 = it$iv;
                v11 = null;
                v12 = null;
                string3 = object7;
                bl = bl2;
                v15 = var2_2;
                Function1 value$iv = function12;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object5 = value$iv;
            } else {
                object5 = it$iv;
            }
            $this$cache$iv = (KFunction)object5;
            Function0 function0 = (Function0)$this$cache$iv;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function12 = function0;
                var2_2 = v15;
                boolean bl3 = bl;
                object7 = string3;
                it$iv = object12;
                String value$iv = string2;
                function1 = arg_0 -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$30$5$0($emailFocused$delegate, arg_0);
                string2 = value$iv;
                object12 = it$iv;
                v11 = null;
                v12 = null;
                string3 = object7;
                bl = bl3;
                v15 = var2_2;
                function0 = function12;
                value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv = (Function1)object4;
            DesktopEmailFieldKt.DesktopEmailField(string2, (Function1<? super String, Unit>)object12, v11, v12, string3, bl, (FocusRequester)v15, (Function0<Unit>)function0, (Function1<? super Boolean, Unit>)$this$cache$iv, $composer, 102236160, 12);
            String string4 = "Contrase\u00f1a";
            Object object13 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$6((MutableState<String>)$password$delegate);
            $this$cache$iv = $composer;
            boolean invalid$iv52 = $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv52 || it$iv == Composer.Companion.getEmpty()) {
                it$iv = object13;
                String invalid$iv52 = string4;
                Function1 function15 = arg_0 -> DesktopLoginScreenKt.DesktopLoginScreen$lambda$30$6$0($viewModel, $password$delegate, arg_0);
                string4 = invalid$iv52;
                object13 = it$iv;
                Function1 value$iv = function15;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv = (Function1)object3;
            Function1 function16 = $this$cache$iv;
            Object v23 = null;
            boolean bl4 = true;
            String string5 = AuthFormValidation.loginPasswordError(DesktopLoginScreenKt.DesktopLoginScreen$lambda$6((MutableState<String>)$password$delegate), DesktopLoginScreenKt.DesktopLoginScreen$lambda$9((MutableState<Boolean>)$validated$delegate));
            boolean bl5 = !DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            Object v27 = null;
            $this$cache$iv = $composer;
            boolean invalid$iv62 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv62 || it$iv == Composer.Companion.getEmpty()) {
                boolean bl6 = bl5;
                String string6 = string5;
                Function1 function17 = function16;
                it$iv = object13;
                String invalid$iv62 = string4;
                function1 = (KFunction)new Function0<Unit>($valid, $viewModel, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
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
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopLoginScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopLoginScreenKt.access$DesktopLoginScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string4 = invalid$iv62;
                object13 = it$iv;
                function16 = function17;
                v23 = null;
                bl4 = true;
                string5 = string6;
                bl5 = bl6;
                v27 = null;
                Function1 value$iv = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (KFunction)object2;
            DesktopTextFieldKt.DesktopTextField(string4, (String)object13, (Function1<? super String, Unit>)function16, v23, bl4, string5, bl5, v27, (Function0<Unit>)((Function0)$this$cache$iv), null, $composer, 24582, 648);
            AuthControlsKt.AuthError(DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate).getError(), $composer, 0);
            String string7 = "Iniciar sesi\u00f3n";
            boolean bl7 = DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate).isLoading();
            boolean bl8 = true;
            $this$cache$iv = $composer;
            boolean invalid$iv72 = $composer.changed($valid) | $composer.changed((Object)$state$delegate) | $composer.changedInstance((Object)$viewModel);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv72 || it$iv == Composer.Companion.getEmpty()) {
                void var1_1;
                void var3_4;
                boolean it$iv5 = bl7;
                String invalid$iv72 = string7;
                function12 = (KFunction)new Function0<Unit>((boolean)var3_4, (AuthViewModel)var1_1, (MutableState<Boolean>)$validated$delegate, (State<AuthUiState>)$state$delegate, (MutableState<String>)$email$delegate, (MutableState<String>)$password$delegate){
                    private /* synthetic */ boolean $valid;
                    private /* synthetic */ AuthViewModel $viewModel;
                    private /* synthetic */ MutableState<Boolean> $validated$delegate;
                    private /* synthetic */ State<AuthUiState> $state$delegate;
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
                        this.$email$delegate = $email$delegate;
                        this.$password$delegate = $password$delegate;
                        super(0, Intrinsics.Kotlin.class, "submit", "DesktopLoginScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                    }

                    private void invoke() {
                        DesktopLoginScreenKt.access$DesktopLoginScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$email$delegate, this.$password$delegate);
                    }
                };
                string7 = invalid$iv72;
                bl7 = it$iv5;
                bl8 = true;
                Function1 value$iv = function12;
                focusRequester.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            focusRequester = (KFunction)object;
            AuthControlsKt.AuthPrimaryButton(string7, bl7, bl8, (Function0<Unit>)((Function0)focusRequester), $composer, 390);
            AuthControlsKt.AuthLink("", "\u00bfOlvidaste tu contrase\u00f1a?", (Function0<Unit>)$onNavigateToRecovery, $composer, 54);
            AuthControlsKt.AuthLink("\u00bfNo tienes cuenta?", "Crear cuenta", (Function0<Unit>)$onNavigateToRegister, $composer, 54);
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
    private static final Unit DesktopLoginScreen$lambda$31(AuthViewModel $viewModel, Function0 $onNavigateToRegister, Function0 $onNavigateToRecovery, Function0 $onLoginSuccess, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopLoginScreenKt.DesktopLoginScreen($viewModel, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onBack, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SavedAccountsRow$lambda$0$0$4$0(int $index, Function1 $onFirstFocusChange, MutableState $focused$delegate, FocusState it) {
        int n;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = it.isFocused();
        Boolean bl2 = bl;
        var2_2.setValue((Object)bl2);
        if (n == 0) {
            void var3_3;
            void var1_1;
            var1_1.invoke((Object)var3_3.isFocused());
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SavedAccountsRow$lambda$0$0$7$0(Function1 $onPick, SavedAccount $account) {
        void var1_1;
        $onPick.invoke((Object)var1_1.getEmail());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SavedAccountsRow$lambda$0$0$8$2$0(Function1 $onRemove, SavedAccount $account) {
        void var1_1;
        $onRemove.invoke((Object)var1_1.getEmail());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SavedAccountsRow$lambda$1(List $accounts, boolean $enabled, FocusRequester $firstFocus, Function1 $onFirstFocusChange, Function1 $onPick, Function1 $onRemove, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopLoginScreenKt.SavedAccountsRow($accounts, (boolean)var1_1, (FocusRequester)var2_2, (Function1<? super Boolean, Unit>)var3_3, (Function1<? super String, Unit>)$onPick, (Function1<? super String, Unit>)$onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$DesktopLoginScreen$lambda$1(State $saved$delegate) {
        return DesktopLoginScreenKt.DesktopLoginScreen$lambda$1((State<? extends List<SavedAccount>>)$saved$delegate);
    }

    public static final /* synthetic */ String access$DesktopLoginScreen$lambda$3(MutableState $email$delegate) {
        return DesktopLoginScreenKt.DesktopLoginScreen$lambda$3((MutableState<String>)$email$delegate);
    }

    public static final /* synthetic */ boolean access$DesktopLoginScreen$lambda$17(MutableState $accountFocused$delegate) {
        MutableState mutableState = $accountFocused$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ boolean access$DesktopLoginScreen$lambda$14(MutableState $emailFocused$delegate) {
        MutableState mutableState = $emailFocused$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ AuthUiState access$DesktopLoginScreen$lambda$0(State $state$delegate) {
        return DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)$state$delegate);
    }

    public static final /* synthetic */ void access$DesktopLoginScreen$lambda$28(MutableState $arrived$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $arrived$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopLoginScreen$submit(boolean valid, AuthViewModel $viewModel, MutableState validated$delegate, State state$delegate, MutableState email$delegate, MutableState password$delegate) {
        void var3_5;
        void var2_2;
        MutableState mutableState = password$delegate;
        MutableState mutableState2 = email$delegate;
        boolean bl = valid;
        boolean bl2 = true;
        void var2_4 = var2_2;
        Boolean bl3 = Boolean.TRUE;
        var2_4.setValue((Object)bl3);
        if (bl && !DesktopLoginScreenKt.DesktopLoginScreen$lambda$0((State<AuthUiState>)var3_5).isLoading()) {
            void var1_1;
            var1_1.login(DesktopLoginScreenKt.DesktopLoginScreen$lambda$3((MutableState<String>)mutableState2), DesktopLoginScreenKt.DesktopLoginScreen$lambda$6((MutableState<String>)mutableState));
        }
    }
}

