package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VipDiscordNotice.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$VipDiscordNoticeKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$VipDiscordNoticeKt {
    public static final ComposableSingletons$VipDiscordNoticeKt INSTANCE = new ComposableSingletons$VipDiscordNoticeKt();

    /* JADX INFO: renamed from: lambda$-1246686801, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f24lambda$1246686801 = ComposableLambdaKt.composableLambdaInstance(-1246686801, false, (v0, v1) -> {
        return lambda__1246686801$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1338518551 = ComposableLambdaKt.composableLambdaInstance(1338518551, false, (v0, v1, v2) -> {
        return lambda_1338518551$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$300174494 = ComposableLambdaKt.composableLambdaInstance(300174494, false, (v0, v1) -> {
        return lambda_300174494$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1002109087 = ComposableLambdaKt.composableLambdaInstance(1002109087, false, (v0, v1) -> {
        return lambda_1002109087$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1246686801, startOffset = 4704, endOffset = 4810)
    @Composable
    private static final Unit lambda__1246686801$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1246686801, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$VipDiscordNoticeKt.lambda$-1246686801.<anonymous> (VipDiscordNotice.kt:109)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar aviso VIP", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 300174494, startOffset = 4976, endOffset = 5023)
    @Composable
    private static final Unit lambda_300174494$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(300174494, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$VipDiscordNoticeKt.lambda$300174494.<anonymous> (VipDiscordNotice.kt:118)");
            }
            TextKt.Text-Nvy7gAk("Abre Discord desde otro dispositivo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1002109087, startOffset = 5044, endOffset = 5097)
    @Composable
    private static final Unit lambda_1002109087$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1002109087, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$VipDiscordNoticeKt.lambda$1002109087.<anonymous> (VipDiscordNotice.kt:119)");
            }
            TextKt.Text-Nvy7gAk(StringsKt.removePrefix("https://discord.gg/kawaiianimes", "https://"), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1338518551, startOffset = 5198, endOffset = 5216)
    @Composable
    private static final Unit lambda_1338518551$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338518551, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$VipDiscordNoticeKt.lambda$1338518551.<anonymous> (VipDiscordNotice.kt:121)");
            }
            TextKt.Text-Nvy7gAk("Cerrar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
