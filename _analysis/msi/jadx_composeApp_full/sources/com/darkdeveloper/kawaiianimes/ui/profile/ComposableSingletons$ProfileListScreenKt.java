package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ProfileListScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileListScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$ProfileListScreenKt {
    public static final ComposableSingletons$ProfileListScreenKt INSTANCE = new ComposableSingletons$ProfileListScreenKt();

    /* JADX INFO: renamed from: lambda$-1899039724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f89lambda$1899039724 = ComposableLambdaKt.composableLambdaInstance(-1899039724, false, (v0, v1) -> {
        return lambda__1899039724$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1899039724, startOffset = 4009, endOffset = 4108)
    @Composable
    private static final Unit lambda__1899039724$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1899039724, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileListScreenKt.lambda$-1899039724.<anonymous> (ProfileListScreen.kt:107)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Volver", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
