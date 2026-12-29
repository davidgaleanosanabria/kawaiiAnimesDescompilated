package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheClearDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/CacheClearDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\u0007¨\u0006\f"}, d2 = {"CacheClearDialog", "", "episodes", "", "onDismiss", "Lkotlin/Function0;", "onConfirm", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class CacheClearDialogKt {
    private static final Unit CacheClearDialog$lambda$4(boolean $episodes, Function0 $onDismiss, Function0 $onConfirm, int $$changed, Composer $composer, int $force) {
        CacheClearDialog($episodes, $onDismiss, $onConfirm, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2103276145, startOffset = 311, endOffset = 1080)
    @Composable
    public static final void CacheClearDialog(boolean episodes, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onConfirm");
        Composer $composer2 = $composer.startRestartGroup(2103276145);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(episodes) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2103276145, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog (CacheClearDialog.kt:9)");
            }
            AlertDialog_skikoKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1615948585, true, (v1, v2) -> {
                return CacheClearDialog$lambda$0(r3, v1, v2);
            }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1954236135, true, (v1, v2) -> {
                return CacheClearDialog$lambda$1(r5, v1, v2);
            }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-2002443611, true, (v1, v2) -> {
                return CacheClearDialog$lambda$2(r7, v1, v2);
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1833299836, true, (v1, v2) -> {
                return CacheClearDialog$lambda$3(r8, v1, v2);
            }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592 | (14 & ($dirty >> 3)), 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return CacheClearDialog$lambda$4(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2002443611, startOffset = 470, endOffset = 559)
    @Composable
    private static final Unit CacheClearDialog$lambda$2(boolean $episodes, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2002443611, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:12)");
            }
            TextKt.Text-Nvy7gAk($episodes ? "¿Limpiar caché de episodios?" : "¿Limpiar caché de imágenes?", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1833299836, startOffset = 576, endOffset = 908)
    @Composable
    private static final Unit CacheClearDialog$lambda$3(boolean $episodes, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1833299836, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:13)");
            }
            TextKt.Text-Nvy7gAk($episodes ? "Se eliminará el vídeo temporal. Al reproducirlo de nuevo se descargará otra vez. Tu cuenta, historial y descargas se conservan." : "Se eliminarán imágenes y miniaturas temporales; volverán a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1615948585, startOffset = 934, endOffset = 989)
    @Composable
    private static final Unit CacheClearDialog$lambda$0(Function0 $onConfirm, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1615948585, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:17)");
            }
            ComposableSingletons$CacheClearDialogKt composableSingletons$CacheClearDialogKt = ComposableSingletons$CacheClearDialogKt.INSTANCE;
            ButtonKt.TextButton($onConfirm, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CacheClearDialogKt.f110lambda$646406644, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1954236135, startOffset = 1015, endOffset = 1071)
    @Composable
    private static final Unit CacheClearDialog$lambda$1(Function0 $onDismiss, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1954236135, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:18)");
            }
            ComposableSingletons$CacheClearDialogKt composableSingletons$CacheClearDialogKt = ComposableSingletons$CacheClearDialogKt.INSTANCE;
            ButtonKt.TextButton($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CacheClearDialogKt.f111lambda$308119094, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
