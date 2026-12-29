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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nDesktopProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$DesktopProfileScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,359:1\n142#2:360\n*S KotlinDebug\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$DesktopProfileScreenKt\n*L\n303#1:360\n*E\n"})
public final class ComposableSingletons$DesktopProfileScreenKt {
    public static final ComposableSingletons$DesktopProfileScreenKt INSTANCE = new ComposableSingletons$DesktopProfileScreenKt();
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1206982617 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1206982617, (boolean)false, ComposableSingletons$DesktopProfileScreenKt::lambda_1206982617$lambda$0);
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$-1845741348 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1845741348, (boolean)false, ComposableSingletons$DesktopProfileScreenKt::lambda__1845741348$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-1406845655 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1406845655, (boolean)false, ComposableSingletons$DesktopProfileScreenKt::lambda__1406845655$lambda$0);

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1206982617$KawaiiAnimesKMP_composeApp() {
        return lambda$1206982617;
    }

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$-1845741348$KawaiiAnimesKMP_composeApp() {
        return lambda$-1845741348;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-1406845655$KawaiiAnimesKMP_composeApp() {
        return lambda$-1406845655;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1206982617, startOffset=13979, endOffset=14004)
    private static final Unit lambda_1206982617$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1206982617, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$1206982617.<anonymous> (DesktopProfileScreen.kt:290)");
            }
            ProfileLibraryKt.ProfileEmptyLibrary($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1845741348, startOffset=14592, endOffset=14626)
    private static final Unit lambda__1845741348$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1845741348, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$-1845741348.<anonymous> (DesktopProfileScreen.kt:302)");
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)40.0f)), (Composer)$composer, (int)6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1406845655, startOffset=14980, endOffset=14982)
    private static final Unit lambda__1406845655$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1406845655, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$DesktopProfileScreenKt.lambda$-1406845655.<anonymous> (DesktopProfileScreen.kt:313)");
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

