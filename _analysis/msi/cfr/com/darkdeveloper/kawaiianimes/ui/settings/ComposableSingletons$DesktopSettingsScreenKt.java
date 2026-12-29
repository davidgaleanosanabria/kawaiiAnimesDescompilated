/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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

@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nDesktopSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$DesktopSettingsScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,237:1\n142#2:238\n*S KotlinDebug\n*F\n+ 1 DesktopSettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$DesktopSettingsScreenKt\n*L\n177#1:238\n*E\n"})
public final class ComposableSingletons$DesktopSettingsScreenKt {
    public static final ComposableSingletons$DesktopSettingsScreenKt INSTANCE = new ComposableSingletons$DesktopSettingsScreenKt();
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$180064495 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)180064495, (boolean)false, ComposableSingletons$DesktopSettingsScreenKt::lambda_180064495$lambda$0);

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$180064495$KawaiiAnimesKMP_composeApp() {
        return lambda$180064495;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=180064495, startOffset=8419, endOffset=8453)
    private static final Unit lambda_180064495$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)180064495, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$DesktopSettingsScreenKt.lambda$180064495.<anonymous> (DesktopSettingsScreen.kt:176)");
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer, (int)6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

