/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$AuthFeedbackKt {
    public static final ComposableSingletons$AuthFeedbackKt INSTANCE = new ComposableSingletons$AuthFeedbackKt();
    private static Function3<Boolean, Composer, Integer, Unit> lambda$-1580155785 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1580155785, (boolean)false, ComposableSingletons$AuthFeedbackKt::lambda__1580155785$lambda$0);

    public static Function3<Boolean, Composer, Integer, Unit> getLambda$-1580155785$KawaiiAnimesKMP_composeApp() {
        return lambda$-1580155785;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1580155785, startOffset=4399, endOffset=4483)
    private static final Unit lambda__1580155785$lambda$0(boolean done, Composer $composer, int $changed) {
        void var2_2;
        int $dirty = $changed;
        if ((var2_2 & 6) == 0) {
            $dirty |= $composer.changed(done) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1580155785, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$AuthFeedbackKt.lambda$-1580155785.<anonymous> (AuthFeedback.kt:103)");
            }
            if (bl) {
                $composer.startReplaceGroup(1888714565);
                AuthFeedbackKt.access$SuccessBadge($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1888715205);
                AuthFeedbackKt.access$WorkingBadge($composer, 0);
                $composer.endReplaceGroup();
            }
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

