/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.ColorKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.ColorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\t"}, d2={"SessionExpiredDialog", "", "onLogin", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSessionExpiredDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionExpiredDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/SessionExpiredDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,26:1\n1047#2,6:27\n*S KotlinDebug\n*F\n+ 1 SessionExpiredDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/SessionExpiredDialogKt\n*L\n12#1:27,6\n*E\n"})
public final class SessionExpiredDialogKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=70217792, startOffset=282, endOffset=818)
    public static final void SessionExpiredDialog(Function0<Unit> onLogin, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(onLogin, (String)"onLogin");
        $composer = $composer.startRestartGroup(70217792);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onLogin) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            Function0 function0;
            Function0 function02;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)70217792, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.SessionExpiredDialog (SessionExpiredDialog.kt:9)");
            }
            long l = ColorKt.Color((long)0xFF1A1A1AL);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Function0 value$iv = SessionExpiredDialogKt::SessionExpiredDialog$lambda$0$0;
                function02.updateRememberedValue((Object)value$iv);
                function0 = value$iv;
            } else {
                void var6_6;
                function0 = var6_6;
            }
            function02 = function0;
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function02, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1255956232, (boolean)true, (arg_0, arg_1) -> SessionExpiredDialogKt.SessionExpiredDialog$lambda$1(onLogin, arg_0, arg_1), (Composer)$composer, (int)54)), null, null, null, ComposableSingletons$SessionExpiredDialogKt.INSTANCE.getLambda$-420178828$KawaiiAnimesKMP_composeApp(), ComposableSingletons$SessionExpiredDialogKt.INSTANCE.getLambda$1936249171$KawaiiAnimesKMP_composeApp(), null, (long)l, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)102432822, (int)0, (int)16028);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SessionExpiredDialogKt.SessionExpiredDialog$lambda$2(function0, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static final Unit SessionExpiredDialog$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1255956232, startOffset=630, endOffset=765)
    private static final Unit SessionExpiredDialog$lambda$1(Function0 $onLogin, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1255956232, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.SessionExpiredDialog.<anonymous> (SessionExpiredDialog.kt:18)");
            }
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$SessionExpiredDialogKt.INSTANCE.getLambda$1764845275$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000000, (int)510);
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
    private static final Unit SessionExpiredDialog$lambda$2(Function0 $onLogin, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        SessionExpiredDialogKt.SessionExpiredDialog((Function0<Unit>)$onLogin, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }
}

