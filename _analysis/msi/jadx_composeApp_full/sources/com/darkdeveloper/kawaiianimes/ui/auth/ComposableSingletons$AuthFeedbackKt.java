package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AuthFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$AuthFeedbackKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$AuthFeedbackKt {
    public static final ComposableSingletons$AuthFeedbackKt INSTANCE = new ComposableSingletons$AuthFeedbackKt();

    /* JADX INFO: renamed from: lambda$-1580155785, reason: not valid java name */
    private static Function3<Boolean, Composer, Integer, Unit> f6lambda$1580155785 = ComposableLambdaKt.composableLambdaInstance(-1580155785, false, (v0, v1, v2) -> {
        return lambda__1580155785$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1580155785, startOffset = 4399, endOffset = 4483)
    @Composable
    private static final Unit lambda__1580155785$lambda$0(boolean done, Composer $composer, int $changed) {
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(done) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1580155785, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$AuthFeedbackKt.lambda$-1580155785.<anonymous> (AuthFeedback.kt:103)");
            }
            if (done) {
                $composer.startReplaceGroup(1888714565);
                AuthFeedbackKt.SuccessBadge($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1888715205);
                AuthFeedbackKt.WorkingBadge($composer, 0);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
