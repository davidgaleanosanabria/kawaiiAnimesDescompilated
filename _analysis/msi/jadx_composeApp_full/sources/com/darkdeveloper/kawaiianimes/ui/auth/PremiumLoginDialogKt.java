package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BorderStroke;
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
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PremiumLoginDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PremiumLoginDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"PremiumLoginDialog", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "onTransfer", "Lkotlin/Function0;", "onKeepOtherDevice", "onRetry", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPremiumLoginDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumLoginDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumLoginDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1047#2,6:49\n1047#2,6:55\n1047#2,6:61\n142#3:67\n87#4:68\n83#4,10:69\n94#4:105\n81#5,6:79\n88#5,6:94\n96#5:104\n402#6,9:85\n411#6:100\n412#6,2:102\n1#7:101\n*S KotlinDebug\n*F\n+ 1 PremiumLoginDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/PremiumLoginDialogKt\n*L\n23#1:49,6\n24#1:55,6\n26#1:61,6\n30#1:67\n30#1:68\n30#1:69,10\n30#1:105\n30#1:79,6\n30#1:94,6\n30#1:104\n30#1:85,9\n30#1:100\n30#1:102,2\n*E\n"})
public final class PremiumLoginDialogKt {
    private static final Unit PremiumLoginDialog$lambda$0(AuthUiState $state, Function0 $onTransfer, Function0 $onKeepOtherDevice, Function0 $onRetry, int $$changed, Composer $composer, int $force) {
        PremiumLoginDialog($state, $onTransfer, $onKeepOtherDevice, $onRetry, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PremiumLoginDialog$lambda$8(AuthUiState $state, Function0 $onTransfer, Function0 $onKeepOtherDevice, Function0 $onRetry, int $$changed, Composer $composer, int $force) {
        PremiumLoginDialog($state, $onTransfer, $onKeepOtherDevice, $onRetry, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 955076261, startOffset = 594, endOffset = 2791)
    @Composable
    public static final void PremiumLoginDialog(AuthUiState state, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function0, "onTransfer");
        Intrinsics.checkNotNullParameter(function1, "onKeepOtherDevice");
        Intrinsics.checkNotNullParameter(function2, "onRetry");
        Composer $composer2 = $composer.startRestartGroup(955076261);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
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
                ComposerKt.traceEventStart(955076261, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog (PremiumLoginDialog.kt:20)");
            }
            if (state.getPremiumLoginPrompt()) {
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                FocusRequester keepFocus = (FocusRequester) obj;
                Object it$iv2 = Unit.INSTANCE;
                Object objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new PremiumLoginDialogKt$PremiumLoginDialog$2$1(keepFocus, null);
                    it$iv2 = it$iv2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = objRememberedValue;
                }
                EffectsKt.LaunchedEffect(it$iv2, (Function2) obj2, $composer2, 6);
                boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) | (($dirty & 896) == 256);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return PremiumLoginDialog$lambda$3$0(r0, r1);
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj3, ComposableLambdaKt.rememberComposableLambda(-1690065571, true, (v5, v6) -> {
                    return PremiumLoginDialog$lambda$4(r3, r4, r5, r6, r7, v5, v6);
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(409672859, true, (v3, v4) -> {
                    return PremiumLoginDialog$lambda$5(r5, r6, r7, v3, v4);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1785556007, true, (v1, v2) -> {
                    return PremiumLoginDialog$lambda$6(r7, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-735686792, true, (v1, v2) -> {
                    return PremiumLoginDialog$lambda$7(r8, v1, v2);
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return PremiumLoginDialog$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v5, v6) -> {
                return PremiumLoginDialog$lambda$8(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit PremiumLoginDialog$lambda$3$0(AuthUiState $state, Function0 $onKeepOtherDevice) {
        if (!$state.isLoading()) {
            $onKeepOtherDevice.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1785556007, startOffset = 987, endOffset = 1208)
    @Composable
    private static final Unit PremiumLoginDialog$lambda$6(AuthUiState $state, Composer $composer, int $changed) {
        String str;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1785556007, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:26)");
            }
            if ($state.getLoginNetworkNotice()) {
                str = "Sesiones anteriores cerradas";
            } else {
                PremiumSessionStatus premiumLoginStatus = $state.getPremiumLoginStatus();
                boolean z = premiumLoginStatus != null && premiumLoginStatus.getActiveElsewhere();
                str = z ? "Premium está en otro dispositivo" : "Tus dispositivos Premium";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -735686792, startOffset = 1225, endOffset = 2075)
    @Composable
    private static final Unit PremiumLoginDialog$lambda$7(AuthUiState $state, Composer $composer, int $changed) {
        String str;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-735686792, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:29)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv = Modifier.Companion;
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
            if ($state.getLoginNetworkNotice()) {
                str = "Entraste desde otra conexión. Cerramos las sesiones anteriores y dejamos abierta esta. Puedes usar hasta dos dispositivos dentro de la misma conexión.";
            } else {
                PremiumSessionStatus premiumLoginStatus = $state.getPremiumLoginStatus();
                boolean z = premiumLoginStatus != null && premiumLoginStatus.getActiveElsewhere();
                if (z) {
                    str = "Ya tienes una sesión usando Premium. ¿Quieres trasladar los beneficios a este dispositivo? La otra sesión seguirá abierta y tus listas se conservarán.";
                } else {
                    str = "Iniciaste sesión correctamente, pero no pudimos comprobar dónde se está usando Premium. Puedes reintentar o continuar sin cambiar de dispositivo.";
                }
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if ($state.isLoading()) {
                $composer.startReplaceGroup(1980584470);
                TextKt.Text-Nvy7gAk("Comprobando…", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1268595648);
                $composer.endReplaceGroup();
            }
            String premiumLoginError = $state.getPremiumLoginError();
            if (premiumLoginError == null) {
                $composer.startReplaceGroup(1268635017);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1268635018);
                TextKt.Text-Nvy7gAk(premiumLoginError, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1690065571, startOffset = 2101, endOffset = 2568)
    @Composable
    private static final Unit PremiumLoginDialog$lambda$4(AuthUiState $state, FocusRequester $keepFocus, Function0 $onKeepOtherDevice, Function0 $onTransfer, Function0 $onRetry, Composer $composer, int $changed) {
        Function0 function0;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1690065571, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:39)");
            }
            Modifier modifierFocusRequester = $state.getLoginNetworkNotice() ? FocusRequesterModifierKt.focusRequester(Modifier.Companion, $keepFocus) : Modifier.Companion;
            boolean z = !$state.isLoading();
            if ($state.getLoginNetworkNotice()) {
                function0 = $onKeepOtherDevice;
            } else {
                PremiumSessionStatus premiumLoginStatus = $state.getPremiumLoginStatus();
                boolean z2 = premiumLoginStatus != null && premiumLoginStatus.getActiveElsewhere();
                function0 = z2 ? $onTransfer : $onRetry;
            }
            ButtonKt.TextButton(function0, modifierFocusRequester, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(209358592, true, (v1, v2, v3) -> {
                return PremiumLoginDialog$lambda$4$0(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306368, 504);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 209358592, startOffset = 2381, endOffset = 2558)
    @Composable
    private static final Unit PremiumLoginDialog$lambda$4$0(AuthUiState $state, RowScope $this$TextButton, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(209358592, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous>.<anonymous> (PremiumLoginDialog.kt:40)");
            }
            if ($state.getLoginNetworkNotice()) {
                str = "Continuar";
            } else {
                PremiumSessionStatus premiumLoginStatus = $state.getPremiumLoginStatus();
                boolean z = premiumLoginStatus != null && premiumLoginStatus.getActiveElsewhere();
                str = z ? "Usar Premium aquí" : "Reintentar";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 409672859, startOffset = 2594, endOffset = 2782)
    @Composable
    private static final Unit PremiumLoginDialog$lambda$5(AuthUiState $state, FocusRequester $keepFocus, Function0 $onKeepOtherDevice, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(409672859, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.PremiumLoginDialog.<anonymous> (PremiumLoginDialog.kt:43)");
            }
            if ($state.getLoginNetworkNotice()) {
                $composer.startReplaceGroup(-1732728249);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1732875282);
                boolean z = !$state.isLoading();
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.Companion, $keepFocus);
                ComposableSingletons$PremiumLoginDialogKt composableSingletons$PremiumLoginDialogKt = ComposableSingletons$PremiumLoginDialogKt.INSTANCE;
                ButtonKt.TextButton($onKeepOtherDevice, modifierFocusRequester, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumLoginDialogKt.f18lambda$557274045, $composer, 805306368, 504);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
