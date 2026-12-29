package com.darkdeveloper.kawaiianimes.ui.profile;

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
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$DesktopProfileScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nDesktopProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$DesktopProfileScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,359:1\n142#2:360\n*S KotlinDebug\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$DesktopProfileScreenKt\n*L\n303#1:360\n*E\n"})
public final class ComposableSingletons$DesktopProfileScreenKt {
    public static final ComposableSingletons$DesktopProfileScreenKt INSTANCE = new ComposableSingletons$DesktopProfileScreenKt();
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1206982617 = ComposableLambdaKt.composableLambdaInstance(1206982617, false, (v0, v1, v2) -> {
        return lambda_1206982617$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1845741348, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f84lambda$1845741348 = ComposableLambdaKt.composableLambdaInstance(-1845741348, false, (v0, v1, v2) -> {
        return lambda__1845741348$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1406845655, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f85lambda$1406845655 = ComposableLambdaKt.composableLambdaInstance(-1406845655, false, (v0, v1) -> {
        return lambda__1406845655$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1206982617, startOffset = 13979, endOffset = 14004)
    @Composable
    private static final Unit lambda_1206982617$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1206982617, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$1206982617.<anonymous> (DesktopProfileScreen.kt:290)");
            }
            ProfileLibraryKt.ProfileEmptyLibrary($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1845741348, startOffset = 14592, endOffset = 14626)
    @Composable
    private static final Unit lambda__1845741348$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1845741348, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$-1845741348.<anonymous> (DesktopProfileScreen.kt:302)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1406845655, startOffset = 14980, endOffset = 14982)
    @Composable
    private static final Unit lambda__1406845655$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1406845655, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$-1406845655.<anonymous> (DesktopProfileScreen.kt:313)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
