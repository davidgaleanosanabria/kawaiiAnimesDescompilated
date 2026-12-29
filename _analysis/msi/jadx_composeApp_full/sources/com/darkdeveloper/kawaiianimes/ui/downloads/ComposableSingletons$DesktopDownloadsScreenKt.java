package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/ComposableSingletons$DesktopDownloadsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopDownloadsScreenKt {
    public static final ComposableSingletons$DesktopDownloadsScreenKt INSTANCE = new ComposableSingletons$DesktopDownloadsScreenKt();

    /* JADX INFO: renamed from: lambda$-2000672818, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f26lambda$2000672818 = ComposableLambdaKt.composableLambdaInstance(-2000672818, false, (v0, v1, v2) -> {
        return lambda__2000672818$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2000672818, startOffset = 11758, endOffset = 11799)
    @Composable
    private static final Unit lambda__2000672818$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000672818, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DesktopDownloadsScreenKt.lambda$-2000672818.<anonymous> (DesktopDownloadsScreen.kt:223)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, DesktopDownloadsScreenKt.BOTTOM_SPACE), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
