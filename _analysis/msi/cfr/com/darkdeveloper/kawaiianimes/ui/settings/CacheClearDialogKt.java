/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.material3.AlertDialog_skikoKt;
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
import com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$CacheClearDialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\bb\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\f"}, d2={"CacheClearDialog", "", "episodes", "", "onDismiss", "Lkotlin/Function0;", "onConfirm", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class CacheClearDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2103276145, startOffset=311, endOffset=1080)
    public static final void CacheClearDialog(boolean episodes, Function0<Unit> onDismiss, Function0<Unit> onConfirm, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        $composer = $composer.startRestartGroup(2103276145);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(episodes) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2103276145, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog (CacheClearDialog.kt:9)");
            }
            AlertDialog_skikoKt.AlertDialog-Oix01E0(onDismiss, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1615948585, (boolean)true, (arg_0, arg_1) -> CacheClearDialogKt.CacheClearDialog$lambda$0(onConfirm, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1954236135, (boolean)true, (arg_0, arg_1) -> CacheClearDialogKt.CacheClearDialog$lambda$1(onDismiss, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-2002443611, (boolean)true, (arg_0, arg_1) -> CacheClearDialogKt.CacheClearDialog$lambda$2(episodes, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1833299836, (boolean)true, (arg_0, arg_1) -> CacheClearDialogKt.CacheClearDialog$lambda$3(episodes, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)(0x1B0C30 | 0xE & $dirty >> 3), (int)0, (int)16276);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CacheClearDialogKt.CacheClearDialog$lambda$4(bl, (Function0)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1615948585, startOffset=934, endOffset=989)
    private static final Unit CacheClearDialog$lambda$0(Function0 $onConfirm, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1615948585, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:17)");
            }
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$CacheClearDialogKt.INSTANCE.getLambda$-646406644$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)510);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1954236135, startOffset=1015, endOffset=1071)
    private static final Unit CacheClearDialog$lambda$1(Function0 $onDismiss, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1954236135, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:18)");
            }
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$CacheClearDialogKt.INSTANCE.getLambda$-308119094$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)510);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2002443611, startOffset=470, endOffset=559)
    private static final Unit CacheClearDialog$lambda$2(boolean $episodes, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-2002443611, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:12)");
            }
            TextKt.Text-Nvy7gAk((String)(bl ? "\u00bfLimpiar cach\u00e9 de episodios?" : "\u00bfLimpiar cach\u00e9 de im\u00e1genes?"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1833299836, startOffset=576, endOffset=908)
    private static final Unit CacheClearDialog$lambda$3(boolean $episodes, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1833299836, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.CacheClearDialog.<anonymous> (CacheClearDialog.kt:13)");
            }
            TextKt.Text-Nvy7gAk((String)(bl ? "Se eliminar\u00e1 el v\u00eddeo temporal. Al reproducirlo de nuevo se descargar\u00e1 otra vez. Tu cuenta, historial y descargas se conservan." : "Se eliminar\u00e1n im\u00e1genes y miniaturas temporales; volver\u00e1n a cargarse cuando las necesites. Tu cuenta, historial y descargas se conservan."), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    private static final Unit CacheClearDialog$lambda$4(boolean $episodes, Function0 $onDismiss, Function0 $onConfirm, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        CacheClearDialogKt.CacheClearDialog($episodes, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

