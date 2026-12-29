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
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 */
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
import com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$DesktopDownloadsScreenKt {
    public static final ComposableSingletons$DesktopDownloadsScreenKt INSTANCE = new ComposableSingletons$DesktopDownloadsScreenKt();
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$-2000672818 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-2000672818, (boolean)false, ComposableSingletons$DesktopDownloadsScreenKt::lambda__2000672818$lambda$0);

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$-2000672818$KawaiiAnimesKMP_composeApp() {
        return lambda$-2000672818;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2000672818, startOffset=11758, endOffset=11799)
    private static final Unit lambda__2000672818$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-2000672818, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DesktopDownloadsScreenKt.lambda$-2000672818.<anonymous> (DesktopDownloadsScreen.kt:223)");
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)DesktopDownloadsScreenKt.access$getBOTTOM_SPACE$p()), (Composer)$composer, (int)6);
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

