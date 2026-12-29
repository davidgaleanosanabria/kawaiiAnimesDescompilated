/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.automirrored.filled.ArrowBackKt
 *  androidx.compose.material.icons.filled.EmailKt
 *  androidx.compose.material.icons.filled.KeyKt
 *  androidx.compose.material.icons.filled.LockKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SnackbarData
 *  androidx.compose.material3.SnackbarKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.KeyKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$PasswordRecoveryScreenKt {
    public static final ComposableSingletons$PasswordRecoveryScreenKt INSTANCE = new ComposableSingletons$PasswordRecoveryScreenKt();
    private static Function3<SnackbarData, Composer, Integer, Unit> lambda$-1919853280 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1919853280, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda__1919853280$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1086849656 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1086849656, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda_1086849656$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-426219526 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-426219526, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda__426219526$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$901957418 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)901957418, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda_901957418$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-1026937375 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1026937375, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda__1026937375$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-314026085 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-314026085, (boolean)false, ComposableSingletons$PasswordRecoveryScreenKt::lambda__314026085$lambda$0);

    public static Function3<SnackbarData, Composer, Integer, Unit> getLambda$-1919853280$KawaiiAnimesKMP_composeApp() {
        return lambda$-1919853280;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1086849656$KawaiiAnimesKMP_composeApp() {
        return lambda$1086849656;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-426219526$KawaiiAnimesKMP_composeApp() {
        return lambda$-426219526;
    }

    public static Function2<Composer, Integer, Unit> getLambda$901957418$KawaiiAnimesKMP_composeApp() {
        return lambda$901957418;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-1026937375$KawaiiAnimesKMP_composeApp() {
        return lambda$-1026937375;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-314026085$KawaiiAnimesKMP_composeApp() {
        return lambda$-314026085;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1919853280, startOffset=3987, endOffset=4213)
    private static final Unit lambda__1919853280$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        int $dirty = $changed;
        if ((var2_2 & 6) == 0) {
            $dirty |= $composer.changed((Object)data) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var3_3;
            SnackbarData snackbarData;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1919853280, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-1919853280.<anonymous> (PasswordRecoveryScreen.kt:95)");
            }
            SnackbarKt.Snackbar-sDKtq54((SnackbarData)snackbarData, null, (boolean)false, null, (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (long)Color.Companion.getWhite-0d7_KjU(), (long)0L, (long)0L, (long)0L, (Composer)$composer, (int)(0x30000 | 0xE & var3_3), (int)462);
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
    @FunctionKeyMeta(key=1086849656, startOffset=7279, endOffset=7526)
    private static final Unit lambda_1086849656$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1086849656, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$1086849656.<anonymous> (PasswordRecoveryScreen.kt:177)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowBackKt.getArrowBack((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_back(Res.string.INSTANCE), (Composer)$composer, (int)0), null, (long)Color.Companion.getWhite-0d7_KjU(), (Composer)$composer, (int)3072, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-426219526, startOffset=8416, endOffset=8466)
    private static final Unit lambda__426219526$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-426219526, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-426219526.<anonymous> (PasswordRecoveryScreen.kt:220)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)EmailKt.getEmail((Icons.Filled)Icons.Filled.INSTANCE), (String)"Email", null, (long)ColorKt.getRed8(), (Composer)$composer, (int)48, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=901957418, startOffset=10304, endOffset=10351)
    private static final Unit lambda_901957418$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)901957418, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$901957418.<anonymous> (PasswordRecoveryScreen.kt:289)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)KeyKt.getKey((Icons.Filled)Icons.Filled.INSTANCE), (String)"Code", null, (long)ColorKt.getRed8(), (Composer)$composer, (int)48, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1026937375, startOffset=10761, endOffset=10813)
    private static final Unit lambda__1026937375$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1026937375, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-1026937375.<anonymous> (PasswordRecoveryScreen.kt:302)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)LockKt.getLock((Icons.Filled)Icons.Filled.INSTANCE), (String)"Password", null, (long)ColorKt.getRed8(), (Composer)$composer, (int)48, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-314026085, startOffset=12845, endOffset=12960)
    private static final Unit lambda__314026085$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-314026085, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-314026085.<anonymous> (PasswordRecoveryScreen.kt:373)");
            }
            TextKt.Text-Nvy7gAk((String)"Ir a Login", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)6, (int)0, (int)131070);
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

