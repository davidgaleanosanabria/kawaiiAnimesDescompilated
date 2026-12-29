package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: PasswordRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$PasswordRecoveryScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$PasswordRecoveryScreenKt {
    public static final ComposableSingletons$PasswordRecoveryScreenKt INSTANCE = new ComposableSingletons$PasswordRecoveryScreenKt();

    /* JADX INFO: renamed from: lambda$-1919853280, reason: not valid java name */
    private static Function3<SnackbarData, Composer, Integer, Unit> f12lambda$1919853280 = ComposableLambdaKt.composableLambdaInstance(-1919853280, false, (v0, v1, v2) -> {
        return lambda__1919853280$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1086849656 = ComposableLambdaKt.composableLambdaInstance(1086849656, false, (v0, v1) -> {
        return lambda_1086849656$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-426219526, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f13lambda$426219526 = ComposableLambdaKt.composableLambdaInstance(-426219526, false, (v0, v1) -> {
        return lambda__426219526$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$901957418 = ComposableLambdaKt.composableLambdaInstance(901957418, false, (v0, v1) -> {
        return lambda_901957418$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1026937375, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f14lambda$1026937375 = ComposableLambdaKt.composableLambdaInstance(-1026937375, false, (v0, v1) -> {
        return lambda__1026937375$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-314026085, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f15lambda$314026085 = ComposableLambdaKt.composableLambdaInstance(-314026085, false, (v0, v1, v2) -> {
        return lambda__314026085$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1919853280, startOffset = 3987, endOffset = 4213)
    @Composable
    private static final Unit lambda__1919853280$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(data, "data");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(data) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1919853280, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-1919853280.<anonymous> (PasswordRecoveryScreen.kt:95)");
            }
            SnackbarKt.Snackbar-sDKtq54(data, (Modifier) null, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, 196608 | (14 & $dirty), 462);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1086849656, startOffset = 7279, endOffset = 7526)
    @Composable
    private static final Unit lambda_1086849656$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1086849656, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$1086849656.<anonymous> (PasswordRecoveryScreen.kt:177)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -426219526, startOffset = 8416, endOffset = 8466)
    @Composable
    private static final Unit lambda__426219526$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426219526, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-426219526.<anonymous> (PasswordRecoveryScreen.kt:220)");
            }
            IconKt.Icon-ww6aTOc(EmailKt.getEmail(Icons.Filled.INSTANCE), "Email", (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 901957418, startOffset = 10304, endOffset = 10351)
    @Composable
    private static final Unit lambda_901957418$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(901957418, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$901957418.<anonymous> (PasswordRecoveryScreen.kt:289)");
            }
            IconKt.Icon-ww6aTOc(KeyKt.getKey(Icons.Filled.INSTANCE), "Code", (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1026937375, startOffset = 10761, endOffset = 10813)
    @Composable
    private static final Unit lambda__1026937375$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026937375, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-1026937375.<anonymous> (PasswordRecoveryScreen.kt:302)");
            }
            IconKt.Icon-ww6aTOc(LockKt.getLock(Icons.Filled.INSTANCE), "Password", (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -314026085, startOffset = 12845, endOffset = 12960)
    @Composable
    private static final Unit lambda__314026085$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-314026085, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PasswordRecoveryScreenKt.lambda$-314026085.<anonymous> (PasswordRecoveryScreen.kt:373)");
            }
            TextKt.Text-Nvy7gAk("Ir a Login", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
