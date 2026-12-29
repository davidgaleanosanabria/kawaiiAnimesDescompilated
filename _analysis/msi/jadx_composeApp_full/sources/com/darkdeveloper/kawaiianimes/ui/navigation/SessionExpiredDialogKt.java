package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SessionExpiredDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/SessionExpiredDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0004¨\u0006\t"}, d2 = {"SessionExpiredDialog", "", "onLogin", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSessionExpiredDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionExpiredDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/SessionExpiredDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,26:1\n1047#2,6:27\n*S KotlinDebug\n*F\n+ 1 SessionExpiredDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/SessionExpiredDialogKt\n*L\n12#1:27,6\n*E\n"})
public final class SessionExpiredDialogKt {
    private static final Unit SessionExpiredDialog$lambda$2(Function0 $onLogin, int $$changed, Composer $composer, int $force) {
        SessionExpiredDialog($onLogin, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 70217792, startOffset = 282, endOffset = 818)
    @Composable
    public static final void SessionExpiredDialog(Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(function0, "onLogin");
        Composer $composer2 = $composer.startRestartGroup(70217792);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(70217792, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.SessionExpiredDialog (SessionExpiredDialog.kt:9)");
            }
            long jColor = ColorKt.Color(4279900698L);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = SessionExpiredDialogKt::SessionExpiredDialog$lambda$0$0;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1255956232, true, (v1, v2) -> {
                return SessionExpiredDialog$lambda$1(r3, v1, v2);
            }, $composer2, 54);
            ComposableSingletons$SessionExpiredDialogKt composableSingletons$SessionExpiredDialogKt = ComposableSingletons$SessionExpiredDialogKt.INSTANCE;
            Function2<Composer, Integer, Unit> function2 = ComposableSingletons$SessionExpiredDialogKt.f63lambda$420178828;
            ComposableSingletons$SessionExpiredDialogKt composableSingletons$SessionExpiredDialogKt2 = ComposableSingletons$SessionExpiredDialogKt.INSTANCE;
            AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj, function2RememberComposableLambda, (Modifier) null, (Function2) null, (Function2) null, function2, ComposableSingletons$SessionExpiredDialogKt.lambda$1936249171, (Shape) null, jColor, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 102432822, 0, 16028);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return SessionExpiredDialog$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    private static final Unit SessionExpiredDialog$lambda$0$0() {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1255956232, startOffset = 630, endOffset = 765)
    @Composable
    private static final Unit SessionExpiredDialog$lambda$1(Function0 $onLogin, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1255956232, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.SessionExpiredDialog.<anonymous> (SessionExpiredDialog.kt:18)");
            }
            ComposableSingletons$SessionExpiredDialogKt composableSingletons$SessionExpiredDialogKt = ComposableSingletons$SessionExpiredDialogKt.INSTANCE;
            ButtonKt.TextButton($onLogin, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SessionExpiredDialogKt.lambda$1764845275, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
