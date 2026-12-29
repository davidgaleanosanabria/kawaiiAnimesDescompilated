/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$AdBlockDetectOverlayKt {
    public static final ComposableSingletons$AdBlockDetectOverlayKt INSTANCE = new ComposableSingletons$AdBlockDetectOverlayKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-1640776740 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1640776740, (boolean)false, ComposableSingletons$AdBlockDetectOverlayKt::lambda__1640776740$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1640776740$KawaiiAnimesKMP_composeApp() {
        return lambda$-1640776740;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1640776740, startOffset=2690, endOffset=2749)
    private static final Unit lambda__1640776740$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1640776740, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$AdBlockDetectOverlayKt.lambda$-1640776740.<anonymous> (AdBlockDetectOverlay.kt:68)");
            }
            TextKt.Text-Nvy7gAk((String)"Volver Atr\u00e1s", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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

