package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KawaiiToast.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/KawaiiToastKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001aK\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002"}, d2 = {"KawaiiToast", "", "message", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "durationMs", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "visible", "", "currentMessage"})
@SourceDebugExtension({"SMAP\nKawaiiToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KawaiiToastKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,93:1\n1047#2,6:94\n1047#2,6:100\n1047#2,6:106\n1047#2,6:143\n1047#2,6:149\n70#3:112\n68#3,8:113\n77#3:158\n81#4,6:121\n88#4,6:136\n96#4:157\n402#5,9:127\n411#5:142\n412#5,2:155\n85#6:159\n117#6,2:160\n85#6:162\n117#6,2:163\n142#7:165\n142#7:166\n142#7:167\n142#7:168\n*S KotlinDebug\n*F\n+ 1 KawaiiToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/KawaiiToastKt\n*L\n48#1:94,6\n49#1:100,6\n51#1:106,6\n70#1:143,6\n71#1:149,6\n64#1:112\n64#1:113,8\n64#1:158\n64#1:121,6\n64#1:136,6\n64#1:157\n64#1:127,9\n64#1:142\n64#1:155,2\n48#1:159\n48#1:160,2\n49#1:162\n49#1:163,2\n87#1:165\n76#1:166\n77#1:167\n80#1:168\n*E\n"})
public final class KawaiiToastKt {
    /* JADX WARN: Code duplicated, block: B:101:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:104:0x03da  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:0x017b  */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190  */
    /* JADX WARN: Code duplicated, block: B:69:0x019c  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x0253  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:83:0x0273  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0311  */
    /* JADX WARN: Code duplicated, block: B:93:0x0330  */
    /* JADX WARN: Code duplicated, block: B:96:0x035f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0383  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1223519954, startOffset = 1526, endOffset = 3241)
    @Composable
    private static void KawaiiToast(String message, Function0<Unit> function0, Modifier modifier, long durationMs, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state;
        Object it$iv2;
        Object obj2;
        MutableState currentMessage$delegate;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj3;
        Function0 factory$iv$iv$iv;
        boolean z5;
        Modifier modifier2;
        FiniteAnimationSpec finiteAnimationSpec;
        Object objRememberedValue;
        Object obj4;
        EnterTransition enterTransitionPlus;
        FiniteAnimationSpec finiteAnimationSpec2;
        Object objRememberedValue2;
        Object obj5;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1223519954);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(durationMs)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($dirty & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2500;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1223519954, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    currentMessage$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z6 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z6 | z4;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = it$iv3;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue() || KawaiiToast$lambda$4(currentMessage$delegate) == null) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    modifier2 = null;
                    finiteAnimationSpec = null;
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z7 = z5;
                        Object it$iv4 = (v0) -> {
                            return KawaiiToast$lambda$7$0$0(v0);
                        };
                        z5 = z7;
                        modifier2 = null;
                        finiteAnimationSpec = null;
                        $composer2.updateRememberedValue(it$iv4);
                        obj4 = it$iv4;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                    finiteAnimationSpec2 = null;
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z8 = z5;
                        Object value$iv4 = (v0) -> {
                            return KawaiiToast$lambda$7$1$0(v0);
                        };
                        z5 = z8;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        finiteAnimationSpec2 = null;
                        $composer2.updateRememberedValue(value$iv4);
                        obj5 = value$iv4;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                        return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                    }, $composer2, 54), $composer2, 200064, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    long j = durationMs;
                    scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                        return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2500;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223519954, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                } else {
                    obj2 = it$iv2;
                }
                currentMessage$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z9 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z9 | z4;
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv7 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv7);
                    obj3 = value$iv7;
                } else {
                    Object value$iv8 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv8);
                    obj3 = value$iv8;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                finiteAnimationSpec = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z10 = z5;
                    Object it$iv6 = (v0) -> {
                        return KawaiiToast$lambda$7$0$0(v0);
                    };
                    z5 = z10;
                    modifier2 = null;
                    finiteAnimationSpec = null;
                    $composer2.updateRememberedValue(it$iv6);
                    obj4 = it$iv6;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                finiteAnimationSpec2 = null;
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z11 = z5;
                    Object value$iv9 = (v0) -> {
                        return KawaiiToast$lambda$7$1$0(v0);
                    };
                    z5 = z11;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    finiteAnimationSpec2 = null;
                    $composer2.updateRememberedValue(value$iv9);
                    obj5 = value$iv9;
                } else {
                    obj5 = objRememberedValue2;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                    return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                }, $composer2, 54), $composer2, 200064, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                long j2 = durationMs;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(durationMs)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2500;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223519954, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11);
                    obj2 = value$iv11;
                } else {
                    obj2 = it$iv2;
                }
                currentMessage$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z12 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z12 | z4;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv12 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv12);
                    obj3 = value$iv12;
                } else {
                    Object value$iv13 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv13);
                    obj3 = value$iv13;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv3 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv3 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                finiteAnimationSpec = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z13 = z5;
                    Object it$iv8 = (v0) -> {
                        return KawaiiToast$lambda$7$0$0(v0);
                    };
                    z5 = z13;
                    modifier2 = null;
                    finiteAnimationSpec = null;
                    $composer2.updateRememberedValue(it$iv8);
                    obj4 = it$iv8;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                finiteAnimationSpec2 = null;
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z14 = z5;
                    Object value$iv14 = (v0) -> {
                        return KawaiiToast$lambda$7$1$0(v0);
                    };
                    z5 = z14;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    finiteAnimationSpec2 = null;
                    $composer2.updateRememberedValue(value$iv14);
                    obj5 = value$iv14;
                } else {
                    obj5 = objRememberedValue2;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                    return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                }, $composer2, 54), $composer2, 200064, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                long j3 = durationMs;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                durationMs = 2500;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1223519954, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv15);
                obj = value$iv15;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv16 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv16);
                obj2 = value$iv16;
            } else {
                obj2 = it$iv2;
            }
            currentMessage$delegate = (MutableState) obj2;
            str = message;
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z15 = z2 | z3;
            if (($dirty & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv = z15 | z4;
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv17 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                str = str;
                $composer2.updateRememberedValue(value$iv17);
                obj3 = value$iv17;
            } else {
                Object value$iv18 = (Function2) new KawaiiToastKt$KawaiiToast$1$1(message, durationMs, function0, currentMessage$delegate, state, null);
                str = str;
                $composer2.updateRememberedValue(value$iv18);
                obj3 = value$iv18;
            }
            EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
            Modifier modifier$iv4 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv4 = Alignment.Companion.getBottomCenter();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            if (((Boolean) state.getValue()).booleanValue()) {
                z5 = false;
            } else {
                z5 = false;
            }
            modifier2 = null;
            finiteAnimationSpec = null;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                boolean z16 = z5;
                Object it$iv10 = (v0) -> {
                    return KawaiiToast$lambda$7$0$0(v0);
                };
                z5 = z16;
                modifier2 = null;
                finiteAnimationSpec = null;
                $composer2.updateRememberedValue(it$iv10);
                obj4 = it$iv10;
            } else {
                obj4 = objRememberedValue;
            }
            enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
            finiteAnimationSpec2 = null;
            objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                boolean z17 = z5;
                Object value$iv19 = (v0) -> {
                    return KawaiiToast$lambda$7$1$0(v0);
                };
                z5 = z17;
                modifier2 = null;
                enterTransitionPlus = enterTransitionPlus;
                finiteAnimationSpec2 = null;
                $composer2.updateRememberedValue(value$iv19);
                obj5 = value$iv19;
            } else {
                obj5 = objRememberedValue2;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
            }, $composer2, 54), $composer2, 200064, 18);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            long j4 = durationMs;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final void KawaiiToast$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String KawaiiToast$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final int KawaiiToast$lambda$7$0$0(int it) {
        return it;
    }

    private static final int KawaiiToast$lambda$7$1$0(int it) {
        return it;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1029474928, startOffset = 2464, endOffset = 3233)
    @Composable
    private static final Unit KawaiiToast$lambda$7$2(MutableState $currentMessage$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1029474928, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast.<anonymous>.<anonymous> (KawaiiToast.kt:72)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(WindowInsetsPadding_skikoKt.navigationBarsPadding(Modifier.Companion), Dp.constructor-impl(24.0f), Dp.constructor-impl(32.0f)), 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0.0f, Dp.constructor-impl(6.0f), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1184743211, true, (v1, v2) -> {
                return KawaiiToast$lambda$7$2$0(r9, v1, v2);
            }, $composer, 54), $composer, 12779520, 80);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1184743211, startOffset = 2917, endOffset = 3223)
    @Composable
    private static final Unit KawaiiToast$lambda$7$2$0(MutableState $currentMessage$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1184743211, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast.<anonymous>.<anonymous>.<anonymous> (KawaiiToast.kt:82)");
            }
            String strKawaiiToast$lambda$4 = KawaiiToast$lambda$4($currentMessage$delegate);
            if (strKawaiiToast$lambda$4 == null) {
                strKawaiiToast$lambda$4 = "";
            }
            TextKt.Text-Nvy7gAk(strKawaiiToast$lambda$4, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20.0f), Dp.constructor-impl(14.0f)), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 48, 0, 130044);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:104:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x013f  */
    /* JADX WARN: Code duplicated, block: B:57:0x015e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0190  */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x0263  */
    /* JADX WARN: Code duplicated, block: B:82:0x0277  */
    /* JADX WARN: Code duplicated, block: B:83:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0306  */
    /* JADX WARN: Code duplicated, block: B:92:0x0321  */
    /* JADX WARN: Code duplicated, block: B:93:0x0340  */
    /* JADX WARN: Code duplicated, block: B:96:0x036f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0393  */
    private static final Unit KawaiiToast$lambda$8(String $message, Function0 $onDismiss, Modifier $modifier, long $durationMs, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state;
        Object objRememberedValue2;
        Object obj2;
        MutableState mutableState;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj3;
        Function0 constructor;
        boolean z6;
        Modifier modifier;
        FiniteAnimationSpec finiteAnimationSpec;
        Object objRememberedValue3;
        Object obj4;
        EnterTransition enterTransitionPlus;
        FiniteAnimationSpec finiteAnimationSpec2;
        Object objRememberedValue4;
        Object obj5;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        long j = $durationMs;
        Modifier modifier2 = $modifier;
        Intrinsics.checkNotNullParameter($onDismiss, "onDismiss");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-1223519954);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= composerStartRestartGroup.changed($message) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onDismiss) ? 32 : 16;
        }
        if (($$default & 4) == 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if (($$default & 8) != 0) {
                if ((iUpdateChangedFlags & 3072) == 0) {
                    i3 = i5;
                    if (composerStartRestartGroup.changed(j)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                }
                if ((i5 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (($$default & 4) != 0) {
                        modifier2 = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 8) != 0) {
                        j = 2500;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1223519954, i5, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        obj = mutableStateMutableStateOf$default;
                    } else {
                        obj = objRememberedValue;
                    }
                    state = (MutableState) obj;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                        obj2 = mutableStateMutableStateOf$default2;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    mutableState = (MutableState) obj2;
                    str = $message;
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i5 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z7 = z2 | z3;
                    if ((i5 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z7 | z4;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$1 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                        str = str;
                        composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$1);
                        obj3 = kawaiiToastKt$KawaiiToast$1$1;
                    } else {
                        obj3 = objRememberedValue5;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, composerStartRestartGroup, 14 & i5);
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, (Object) null);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getBottomCenter(), false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue() || KawaiiToast$lambda$4(mutableState) == null) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    modifier = null;
                    finiteAnimationSpec = null;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        boolean z8 = z6;
                        Function1 function1 = (v0) -> {
                            return KawaiiToast$lambda$7$0$0(v0);
                        };
                        z6 = z8;
                        modifier = null;
                        finiteAnimationSpec = null;
                        composerStartRestartGroup.updateRememberedValue(function1);
                        obj4 = function1;
                    } else {
                        obj4 = objRememberedValue3;
                    }
                    enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                    finiteAnimationSpec2 = null;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        boolean z9 = z6;
                        Function1 function2 = (v0) -> {
                            return KawaiiToast$lambda$7$1$0(v0);
                        };
                        z6 = z9;
                        modifier = null;
                        enterTransitionPlus = enterTransitionPlus;
                        finiteAnimationSpec2 = null;
                        composerStartRestartGroup.updateRememberedValue(function2);
                        obj5 = function2;
                    } else {
                        obj5 = objRememberedValue4;
                    }
                    AnimatedVisibilityKt.AnimatedVisibility(z6, modifier, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                        return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
                    composerStartRestartGroup.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier2;
                    long j2 = j;
                    scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                        return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i5;
            i4 = 3072;
            i5 = i3 | i4;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 4) != 0) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    j = 2500;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223519954, i5, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    obj = mutableStateMutableStateOf$default3;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                    obj2 = mutableStateMutableStateOf$default4;
                } else {
                    obj2 = objRememberedValue2;
                }
                mutableState = (MutableState) obj2;
                str = $message;
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i5 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z10 = z2 | z3;
                if ((i5 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z10 | z4;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$2 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                    str = str;
                    composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$2);
                    obj3 = kawaiiToastKt$KawaiiToast$1$2;
                } else {
                    KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$3 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                    str = str;
                    composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$3);
                    obj3 = kawaiiToastKt$KawaiiToast$1$3;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, composerStartRestartGroup, 14 & i5);
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getBottomCenter(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                modifier = null;
                finiteAnimationSpec = null;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    boolean z11 = z6;
                    Function1 function3 = (v0) -> {
                        return KawaiiToast$lambda$7$0$0(v0);
                    };
                    z6 = z11;
                    modifier = null;
                    finiteAnimationSpec = null;
                    composerStartRestartGroup.updateRememberedValue(function3);
                    obj4 = function3;
                } else {
                    obj4 = objRememberedValue3;
                }
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                finiteAnimationSpec2 = null;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    boolean z12 = z6;
                    Function1 function4 = (v0) -> {
                        return KawaiiToast$lambda$7$1$0(v0);
                    };
                    z6 = z12;
                    modifier = null;
                    enterTransitionPlus = enterTransitionPlus;
                    finiteAnimationSpec2 = null;
                    composerStartRestartGroup.updateRememberedValue(function4);
                    obj5 = function4;
                } else {
                    obj5 = objRememberedValue4;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z6, modifier, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                    return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier2;
                long j3 = j;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = 384;
        i5 = i | i2;
        if (($$default & 8) != 0) {
            if ((iUpdateChangedFlags & 3072) == 0) {
                i3 = i5;
                if (composerStartRestartGroup.changed(j)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 4) != 0) {
                    modifier2 = (Modifier) Modifier.Companion;
                }
                if (($$default & 8) != 0) {
                    j = 2500;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1223519954, i5, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                    obj = mutableStateMutableStateOf$default5;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                    obj2 = mutableStateMutableStateOf$default6;
                } else {
                    obj2 = objRememberedValue2;
                }
                mutableState = (MutableState) obj2;
                str = $message;
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i5 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z13 = z2 | z3;
                if ((i5 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z13 | z4;
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$4 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                    str = str;
                    composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$4);
                    obj3 = kawaiiToastKt$KawaiiToast$1$4;
                } else {
                    KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$5 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                    str = str;
                    composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$5);
                    obj3 = kawaiiToastKt$KawaiiToast$1$5;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, composerStartRestartGroup, 14 & i5);
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getBottomCenter(), false);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default3);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                modifier = null;
                finiteAnimationSpec = null;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    boolean z14 = z6;
                    Function1 function5 = (v0) -> {
                        return KawaiiToast$lambda$7$0$0(v0);
                    };
                    z6 = z14;
                    modifier = null;
                    finiteAnimationSpec = null;
                    composerStartRestartGroup.updateRememberedValue(function5);
                    obj4 = function5;
                } else {
                    obj4 = objRememberedValue3;
                }
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
                finiteAnimationSpec2 = null;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    boolean z15 = z6;
                    Function1 function6 = (v0) -> {
                        return KawaiiToast$lambda$7$1$0(v0);
                    };
                    z6 = z15;
                    modifier = null;
                    enterTransitionPlus = enterTransitionPlus;
                    finiteAnimationSpec2 = null;
                    composerStartRestartGroup.updateRememberedValue(function6);
                    obj5 = function6;
                } else {
                    obj5 = objRememberedValue4;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z6, modifier, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                    return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier2;
                long j4 = j;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i5;
        i4 = 3072;
        i5 = i3 | i4;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 4) != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (($$default & 8) != 0) {
                j = 2500;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1223519954, i5, -1, "com.darkdeveloper.kawaiianimes.ui.components.KawaiiToast (KawaiiToast.kt:46)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                obj = mutableStateMutableStateOf$default7;
            } else {
                obj = objRememberedValue;
            }
            state = (MutableState) obj;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default8);
                obj2 = mutableStateMutableStateOf$default8;
            } else {
                obj2 = objRememberedValue2;
            }
            mutableState = (MutableState) obj2;
            str = $message;
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i5 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z16 = z2 | z3;
            if ((i5 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z16 | z4;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$6 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                str = str;
                composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$6);
                obj3 = kawaiiToastKt$KawaiiToast$1$6;
            } else {
                KawaiiToastKt$KawaiiToast$1$1 kawaiiToastKt$KawaiiToast$1$7 = new KawaiiToastKt$KawaiiToast$1$1($message, j, $onDismiss, mutableState, state, null);
                str = str;
                composerStartRestartGroup.updateRememberedValue(kawaiiToastKt$KawaiiToast$1$7);
                obj3 = kawaiiToastKt$KawaiiToast$1$7;
            }
            EffectsKt.LaunchedEffect(str, (Function2) obj3, composerStartRestartGroup, 14 & i5);
            Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getBottomCenter(), false);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default4);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            if (((Boolean) state.getValue()).booleanValue()) {
                z6 = false;
            } else {
                z6 = false;
            }
            modifier = null;
            finiteAnimationSpec = null;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                boolean z17 = z6;
                Function1 function7 = (v0) -> {
                    return KawaiiToast$lambda$7$0$0(v0);
                };
                z6 = z17;
                modifier = null;
                finiteAnimationSpec = null;
                composerStartRestartGroup.updateRememberedValue(function7);
                obj4 = function7;
            } else {
                obj4 = objRememberedValue3;
            }
            enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj4, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null));
            finiteAnimationSpec2 = null;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                boolean z18 = z6;
                Function1 function8 = (v0) -> {
                    return KawaiiToast$lambda$7$1$0(v0);
                };
                z6 = z18;
                modifier = null;
                enterTransitionPlus = enterTransitionPlus;
                finiteAnimationSpec2 = null;
                composerStartRestartGroup.updateRememberedValue(function8);
                obj5 = function8;
            } else {
                obj5 = objRememberedValue4;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z6, modifier, enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj5, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1029474928, true, (v1, v2, v3) -> {
                return KawaiiToast$lambda$7$2(r7, v1, v2, v3);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 18);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier2;
            long j5 = j;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return KawaiiToast$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
        return Unit.INSTANCE;
    }
}
