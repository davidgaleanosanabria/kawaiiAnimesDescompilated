package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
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

/* JADX INFO: compiled from: RegisterScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$RegisterScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$RegisterScreenKt {
    public static final ComposableSingletons$RegisterScreenKt INSTANCE = new ComposableSingletons$RegisterScreenKt();

    /* JADX INFO: renamed from: lambda$-1884712307, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f19lambda$1884712307 = ComposableLambdaKt.composableLambdaInstance(-1884712307, false, (v0, v1) -> {
        return lambda__1884712307$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1445163702 = ComposableLambdaKt.composableLambdaInstance(1445163702, false, (v0, v1) -> {
        return lambda_1445163702$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1843122347, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f20lambda$1843122347 = ComposableLambdaKt.composableLambdaInstance(-1843122347, false, (v0, v1) -> {
        return lambda__1843122347$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1249079109 = ComposableLambdaKt.composableLambdaInstance(1249079109, false, (v0, v1, v2) -> {
        return lambda_1249079109$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1751178630, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f21lambda$1751178630 = ComposableLambdaKt.composableLambdaInstance(-1751178630, false, (v0, v1) -> {
        return lambda__1751178630$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1884712307, startOffset = 6645, endOffset = 6695)
    @Composable
    private static final Unit lambda__1884712307$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1884712307, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$RegisterScreenKt.lambda$-1884712307.<anonymous> (RegisterScreen.kt:163)");
            }
            IconKt.Icon-ww6aTOc(PersonKt.getPerson(Icons.Filled.INSTANCE), "Name", (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1445163702, startOffset = 7366, endOffset = 7416)
    @Composable
    private static final Unit lambda_1445163702$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1445163702, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$RegisterScreenKt.lambda$1445163702.<anonymous> (RegisterScreen.kt:181)");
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
    @FunctionKeyMeta(key = -1843122347, startOffset = 8225, endOffset = 8277)
    @Composable
    private static final Unit lambda__1843122347$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1843122347, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$RegisterScreenKt.lambda$-1843122347.<anonymous> (RegisterScreen.kt:202)");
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
    @FunctionKeyMeta(key = 1249079109, startOffset = 10741, endOffset = 11008)
    @Composable
    private static final Unit lambda_1249079109$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1249079109, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$RegisterScreenKt.lambda$1249079109.<anonymous> (RegisterScreen.kt:258)");
            }
            TextKt.Text-Nvy7gAk("¿Ya tienes cuenta? Inicia sesión", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 390, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1751178630, startOffset = 11321, endOffset = 11568)
    @Composable
    private static final Unit lambda__1751178630$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1751178630, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$RegisterScreenKt.lambda$-1751178630.<anonymous> (RegisterScreen.kt:274)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
