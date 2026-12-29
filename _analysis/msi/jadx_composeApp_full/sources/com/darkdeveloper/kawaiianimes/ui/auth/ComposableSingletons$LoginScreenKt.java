package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LockKt;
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
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$LoginScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nLoginScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$LoginScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,554:1\n142#2:555\n*S KotlinDebug\n*F\n+ 1 LoginScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$LoginScreenKt\n*L\n547#1:555\n*E\n"})
public final class ComposableSingletons$LoginScreenKt {
    public static final ComposableSingletons$LoginScreenKt INSTANCE = new ComposableSingletons$LoginScreenKt();

    /* JADX INFO: renamed from: lambda$-1165638363, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f7lambda$1165638363 = ComposableLambdaKt.composableLambdaInstance(-1165638363, false, (v0, v1) -> {
        return lambda__1165638363$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-212768562, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f8lambda$212768562 = ComposableLambdaKt.composableLambdaInstance(-212768562, false, (v0, v1) -> {
        return lambda__212768562$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$253920733 = ComposableLambdaKt.composableLambdaInstance(253920733, false, (v0, v1, v2) -> {
        return lambda_253920733$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1816077434, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f9lambda$1816077434 = ComposableLambdaKt.composableLambdaInstance(-1816077434, false, (v0, v1, v2) -> {
        return lambda__1816077434$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1406691694, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f10lambda$1406691694 = ComposableLambdaKt.composableLambdaInstance(-1406691694, false, (v0, v1) -> {
        return lambda__1406691694$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-4524144, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f11lambda$4524144 = ComposableLambdaKt.composableLambdaInstance(-4524144, false, (v0, v1) -> {
        return lambda__4524144$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1165638363, startOffset = 8967, endOffset = 9017)
    @Composable
    private static final Unit lambda__1165638363$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1165638363, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$-1165638363.<anonymous> (LoginScreen.kt:207)");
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
    @FunctionKeyMeta(key = -212768562, startOffset = 9810, endOffset = 9862)
    @Composable
    private static final Unit lambda__212768562$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-212768562, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$-212768562.<anonymous> (LoginScreen.kt:228)");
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
    @FunctionKeyMeta(key = 253920733, startOffset = 11063, endOffset = 11315)
    @Composable
    private static final Unit lambda_253920733$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(253920733, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$253920733.<anonymous> (LoginScreen.kt:253)");
            }
            TextKt.Text-Nvy7gAk("¿Olvidaste tu contraseña?", (Modifier) null, Color.copy-wmQWz5c$default(ColorKt.getRed8(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1816077434, startOffset = 12796, endOffset = 13060)
    @Composable
    private static final Unit lambda__1816077434$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1816077434, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$-1816077434.<anonymous> (LoginScreen.kt:297)");
            }
            TextKt.Text-Nvy7gAk("¿No tienes cuenta? Regístrate", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 390, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1406691694, startOffset = 13389, endOffset = 13636)
    @Composable
    private static final Unit lambda__1406691694$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1406691694, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$-1406691694.<anonymous> (LoginScreen.kt:313)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -4524144, startOffset = 20873, endOffset = 21177)
    @Composable
    private static final Unit lambda__4524144$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4524144, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$LoginScreenKt.lambda$-4524144.<anonymous> (LoginScreen.kt:543)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
