package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PremiumDeviceLimitDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceLimitDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n¨\u0006\u000f"}, d2 = {"PremiumDeviceLimitDialog", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "onToggle", "Lkotlin/Function1;", "", "onConfirm", "Lkotlin/Function0;", "onCancel", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPremiumDeviceLimitDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumDeviceLimitDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceLimitDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1047#2,6:50\n1047#2,6:56\n1047#2,6:62\n1047#2,6:139\n87#3:68\n83#3,10:69\n94#3:105\n87#3:107\n85#3,8:108\n94#3:149\n81#4,6:79\n88#4,6:94\n96#4:104\n81#4,6:116\n88#4,6:131\n96#4:148\n402#5,9:85\n411#5:100\n412#5,2:102\n402#5,9:122\n411#5:137\n412#5,2:146\n1#6:101\n142#7:106\n2199#8:138\n2200#8:145\n*S KotlinDebug\n*F\n+ 1 PremiumDeviceLimitDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceLimitDialogKt\n*L\n17#1:50,6\n18#1:56,6\n20#1:62,6\n28#1:139,6\n29#1:68\n29#1:69,10\n29#1:105\n23#1:107\n23#1:108,8\n23#1:149\n29#1:79,6\n29#1:94,6\n29#1:104\n23#1:116,6\n23#1:131,6\n23#1:148\n29#1:85,9\n29#1:100\n29#1:102,2\n23#1:122,9\n23#1:137\n23#1:146,2\n23#1:106\n27#1:138\n27#1:145\n*E\n"})
public final class PremiumDeviceLimitDialogKt {
    private static final Unit PremiumDeviceLimitDialog$lambda$0(AuthUiState $state, Function1 $onToggle, Function0 $onConfirm, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        PremiumDeviceLimitDialog($state, $onToggle, $onConfirm, $onCancel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceLimitDialog$lambda$8(AuthUiState $state, Function1 $onToggle, Function0 $onConfirm, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        PremiumDeviceLimitDialog($state, $onToggle, $onConfirm, $onCancel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -665646836, startOffset = 506, endOffset = 2705)
    @Composable
    public static final void PremiumDeviceLimitDialog(AuthUiState state, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onToggle");
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function2, "onCancel");
        Composer $composer2 = $composer.startRestartGroup(-665646836);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-665646836, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog (PremiumDeviceLimitDialog.kt:14)");
            }
            if (!state.getLoginDevices().isEmpty()) {
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                FocusRequester cancelFocus = (FocusRequester) obj;
                Object it$iv2 = Unit.INSTANCE;
                Object objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new PremiumDeviceLimitDialogKt$PremiumDeviceLimitDialog$2$1(cancelFocus, null);
                    it$iv2 = it$iv2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = objRememberedValue;
                }
                EffectsKt.LaunchedEffect(it$iv2, (Function2) obj2, $composer2, 6);
                boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | (($dirty & 7168) == 2048);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return PremiumDeviceLimitDialog$lambda$3$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-603649084, true, (v2, v3) -> {
                    return PremiumDeviceLimitDialog$lambda$4(r3, r4, v2, v3);
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2106747390, true, (v3, v4) -> {
                    return PremiumDeviceLimitDialog$lambda$5(r5, r6, r7, v3, v4);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(685121600, true, (v1, v2) -> {
                    return PremiumDeviceLimitDialog$lambda$6(r7, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-66427553, true, (v2, v3) -> {
                    return PremiumDeviceLimitDialog$lambda$7(r8, r9, v2, v3);
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return PremiumDeviceLimitDialog$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v5, v6) -> {
                return PremiumDeviceLimitDialog$lambda$8(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit PremiumDeviceLimitDialog$lambda$3$0(AuthUiState $state, Function0 $onCancel) {
        if (!$state.isLoading()) {
            $onCancel.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 685121600, startOffset = 881, endOffset = 994)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$6(AuthUiState $state, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(685121600, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:20)");
            }
            TextKt.Text-Nvy7gAk($state.getRequiredReplacements() == 0 ? "Hay un cupo disponible" : "Ya tienes sesión en 2 dispositivos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -66427553, startOffset = 1011, endOffset = 2223)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$7(AuthUiState $state, Function1 $onToggle, Composer $composer, int $changed) {
        String str;
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-66427553, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:22)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            if ($state.getRequiredReplacements() == 0) {
                str = "La lista cambió. Puedes entrar sin cerrar otra sesión.";
            } else {
                str = $state.getRequiredReplacements() == 1 ? "Elige cuál cerrar para entrar aquí." : "Tienes sesiones de una versión anterior. Elige " + $state.getRequiredReplacements() + " para mantener el límite de 2.";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            $composer.startReplaceGroup(948423227);
            for (PremiumDevice device : $state.getLoginDevices()) {
                boolean z = !$state.isLoading() && $state.getRequiredReplacements() > 0;
                boolean invalid$iv = $composer.changed($onToggle) | $composer.changedInstance(device);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PremiumDeviceLimitDialog$lambda$7$0$0$0$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ButtonKt.TextButton((Function0) obj, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(370043862, true, (v2, v3, v4) -> {
                    return PremiumDeviceLimitDialog$lambda$7$0$0$1(r11, r12, v2, v3, v4);
                }, $composer, 54), $composer, 805306368, 506);
            }
            $composer.endReplaceGroup();
            if ($state.isLoading()) {
                $composer.startReplaceGroup(948439939);
                TextKt.Text-Nvy7gAk("Cerrando las sesiones elegidas e iniciando sesión…", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-663077223);
                $composer.endReplaceGroup();
            }
            String error = $state.getError();
            if (error == null) {
                $composer.startReplaceGroup(-663045697);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-663045696);
                TextKt.Text-Nvy7gAk(error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDeviceLimitDialog$lambda$7$0$0$0$0(Function1 $onToggle, PremiumDevice $device) {
        $onToggle.invoke($device.getDeviceId());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -603649084, startOffset = 2249, endOffset = 2502)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$4(AuthUiState $state, Function0 $onConfirm, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-603649084, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:39)");
            }
            ButtonKt.TextButton($onConfirm, (Modifier) null, !$state.isLoading() && $state.getSelectedLoginDevices().size() == $state.getRequiredReplacements(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1251186919, true, (v1, v2, v3) -> {
                return PremiumDeviceLimitDialog$lambda$4$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1251186919, startOffset = 2404, endOffset = 2492)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$4$0(AuthUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1251186919, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous>.<anonymous> (PremiumDeviceLimitDialog.kt:40)");
            }
            TextKt.Text-Nvy7gAk($state.getRequiredReplacements() == 0 ? "Entrar aquí" : "Cerrar y entrar aquí", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2106747390, startOffset = 2528, endOffset = 2696)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$5(FocusRequester $cancelFocus, AuthUiState $state, Function0 $onCancel, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2106747390, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous> (PremiumDeviceLimitDialog.kt:43)");
            }
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $cancelFocus);
            boolean z = !$state.isLoading();
            ComposableSingletons$PremiumDeviceLimitDialogKt composableSingletons$PremiumDeviceLimitDialogKt = ComposableSingletons$PremiumDeviceLimitDialogKt.INSTANCE;
            ButtonKt.TextButton($onCancel, modifierFocusRequester, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumDeviceLimitDialogKt.f17lambda$251911387, $composer, 805306368, 504);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 370043862, startOffset = 1672, endOffset = 1998)
    @Composable
    private static final Unit PremiumDeviceLimitDialog$lambda$7$0$0$1(AuthUiState $state, PremiumDevice $device, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370043862, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceLimitDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PremiumDeviceLimitDialog.kt:28)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            TextKt.Text-Nvy7gAk(($state.getSelectedLoginDevices().contains($device.getDeviceId()) ? "✓ " : "") + $device.getDescription(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            String lastActiveAt = $device.getLastActiveAt();
            if (lastActiveAt == null) {
                $composer.startReplaceGroup(1328574799);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1328574800);
                TextKt.Text-Nvy7gAk("Última actividad: " + StringsKt.replace$default(StringsKt.take(lastActiveAt, 19), 'T', ' ', false, 4, (Object) null) + " UTC", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
