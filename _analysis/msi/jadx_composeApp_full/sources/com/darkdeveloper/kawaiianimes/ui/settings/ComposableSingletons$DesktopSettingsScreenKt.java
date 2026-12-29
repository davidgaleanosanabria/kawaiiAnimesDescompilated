package com.darkdeveloper.kawaiianimes.ui.settings;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$DesktopSettingsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nDesktopSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$DesktopSettingsScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,237:1\n142#2:238\n*S KotlinDebug\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$DesktopSettingsScreenKt\n*L\n177#1:238\n*E\n"})
public final class ComposableSingletons$DesktopSettingsScreenKt {
    public static final ComposableSingletons$DesktopSettingsScreenKt INSTANCE = new ComposableSingletons$DesktopSettingsScreenKt();
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$180064495 = ComposableLambdaKt.composableLambdaInstance(180064495, false, (v0, v1, v2) -> {
        return lambda_180064495$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 180064495, startOffset = 8419, endOffset = 8453)
    @Composable
    private static final Unit lambda_180064495$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(180064495, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$DesktopSettingsScreenKt.lambda$180064495.<anonymous> (DesktopSettingsScreen.kt:176)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
