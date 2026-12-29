package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/ComposableSingletons$NotificationInboxButtonKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationInboxButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/ComposableSingletons$NotificationInboxButtonKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,305:1\n75#2:306\n142#3:307\n*S KotlinDebug\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/ComposableSingletons$NotificationInboxButtonKt\n*L\n134#1:306\n249#1:307\n*E\n"})
public final class ComposableSingletons$NotificationInboxButtonKt {
    public static final ComposableSingletons$NotificationInboxButtonKt INSTANCE = new ComposableSingletons$NotificationInboxButtonKt();
    private static Function2<Composer, Integer, Unit> lambda$956112407 = ComposableLambdaKt.composableLambdaInstance(956112407, false, (v0, v1) -> {
        return lambda_956112407$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1877231241, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f64lambda$1877231241 = ComposableLambdaKt.composableLambdaInstance(-1877231241, false, (v0, v1) -> {
        return lambda__1877231241$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1044563556 = ComposableLambdaKt.composableLambdaInstance(1044563556, false, (v0, v1, v2) -> {
        return lambda_1044563556$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$519518463 = ComposableLambdaKt.composableLambdaInstance(519518463, false, (v0, v1) -> {
        return lambda_519518463$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-549706291, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f65lambda$549706291 = ComposableLambdaKt.composableLambdaInstance(-549706291, false, (v0, v1, v2) -> {
        return lambda__549706291$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1303803215 = ComposableLambdaKt.composableLambdaInstance(1303803215, false, (v0, v1, v2) -> {
        return lambda_1303803215$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1333181917 = ComposableLambdaKt.composableLambdaInstance(1333181917, false, (v0, v1, v2) -> {
        return lambda_1333181917$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1700287693 = ComposableLambdaKt.composableLambdaInstance(1700287693, false, (v0, v1, v2) -> {
        return lambda_1700287693$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-265699061, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f66lambda$265699061 = ComposableLambdaKt.composableLambdaInstance(-265699061, false, (v0, v1, v2) -> {
        return lambda__265699061$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-2081524954, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f67lambda$2081524954 = ComposableLambdaKt.composableLambdaInstance(-2081524954, false, (v0, v1) -> {
        return lambda__2081524954$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1230448965 = ComposableLambdaKt.composableLambdaInstance(1230448965, false, (v0, v1) -> {
        return lambda_1230448965$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 956112407, startOffset = 5915, endOffset = 6247)
    @Composable
    private static final Unit lambda_956112407$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(956112407, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$956112407.<anonymous> (NotificationInboxButton.kt:131)");
            }
            TextAutoSize.Companion companion = TextAutoSize.Companion;
            long sp = TextUnitKt.getSp(16);
            CompositionLocal this_$iv = TextKt.getLocalTextStyle();
            TextKt.Text-Nvy7gAk("Notificaciones", (Modifier) null, 0L, TextAutoSize.Companion.StepBased-vU-0ePk$default(companion, sp, ((TextStyle) $composer.consume(this_$iv)).getFontSize-XSAIIZE(), 0L, 4, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 6, 24960, 241654);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1877231241, startOffset = 6799, endOffset = 6898)
    @Composable
    private static final Unit lambda__1877231241$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1877231241, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$-1877231241.<anonymous> (NotificationInboxButton.kt:147)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Volver", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1044563556, startOffset = 7043, endOffset = 7156)
    @Composable
    private static final Unit lambda_1044563556$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1044563556, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$1044563556.<anonymous> (NotificationInboxButton.kt:152)");
            }
            TextKt.Text-Nvy7gAk("Eliminar todas", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 519518463, startOffset = 12809, endOffset = 13265)
    @Composable
    private static final Unit lambda_519518463$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(519518463, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$519518463.<anonymous> (NotificationInboxButton.kt:246)");
            }
            TextKt.Text-Nvy7gAk("Sin leer", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(6.0f), Dp.constructor-impl(2.0f)), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 54, 24576, 114684);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1333181917, startOffset = 14452, endOffset = 14519)
    @Composable
    private static final Unit lambda_1333181917$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1333181917, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$1333181917.<anonymous> (NotificationInboxButton.kt:276)");
            }
            TextKt.Text-Nvy7gAk("Abrir video", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -549706291, startOffset = 14789, endOffset = 14807)
    @Composable
    private static final Unit lambda__549706291$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-549706291, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$-549706291.<anonymous> (NotificationInboxButton.kt:283)");
            }
            TextKt.Text-Nvy7gAk("Cerrar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1303803215, startOffset = 14975, endOffset = 14995)
    @Composable
    private static final Unit lambda_1303803215$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1303803215, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$1303803215.<anonymous> (NotificationInboxButton.kt:287)");
            }
            TextKt.Text-Nvy7gAk("Eliminar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2081524954, startOffset = 15127, endOffset = 15174)
    @Composable
    private static final Unit lambda__2081524954$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081524954, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$-2081524954.<anonymous> (NotificationInboxButton.kt:292)");
            }
            TextKt.Text-Nvy7gAk("¿Eliminar todas las notificaciones?", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1230448965, startOffset = 15191, endOffset = 15271)
    @Composable
    private static final Unit lambda_1230448965$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1230448965, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$1230448965.<anonymous> (NotificationInboxButton.kt:293)");
            }
            TextKt.Text-Nvy7gAk("Se eliminarán de este dispositivo. Esta acción no se puede deshacer.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1700287693, startOffset = 15419, endOffset = 15445)
    @Composable
    private static final Unit lambda_1700287693$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1700287693, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$1700287693.<anonymous> (NotificationInboxButton.kt:297)");
            }
            TextKt.Text-Nvy7gAk("Eliminar todas", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -265699061, startOffset = 15526, endOffset = 15546)
    @Composable
    private static final Unit lambda__265699061$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265699061, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.ComposableSingletons$NotificationInboxButtonKt.lambda$-265699061.<anonymous> (NotificationInboxButton.kt:298)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
