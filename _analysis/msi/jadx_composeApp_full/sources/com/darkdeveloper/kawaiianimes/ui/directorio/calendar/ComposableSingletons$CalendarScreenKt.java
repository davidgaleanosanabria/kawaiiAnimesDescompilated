package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: CalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/ComposableSingletons$CalendarScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$CalendarScreenKt {
    public static final ComposableSingletons$CalendarScreenKt INSTANCE = new ComposableSingletons$CalendarScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1601841677 = ComposableLambdaKt.composableLambdaInstance(1601841677, false, (v0, v1) -> {
        return lambda_1601841677$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1968831149 = ComposableLambdaKt.composableLambdaInstance(1968831149, false, (v0, v1) -> {
        return lambda_1968831149$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1777042322, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f25lambda$1777042322 = ComposableLambdaKt.composableLambdaInstance(-1777042322, false, (v0, v1) -> {
        return lambda__1777042322$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1601841677, startOffset = 3760, endOffset = 3993)
    @Composable
    private static final Unit lambda_1601841677$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1601841677, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$1601841677.<anonymous> (CalendarScreen.kt:93)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getCalendar_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1968831149, startOffset = 4079, endOffset = 4339)
    @Composable
    private static final Unit lambda_1968831149$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1968831149, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$1968831149.<anonymous> (CalendarScreen.kt:101)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1777042322, startOffset = 5071, endOffset = 5088)
    @Composable
    private static final Unit lambda__1777042322$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1777042322, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$-1777042322.<anonymous> (CalendarScreen.kt:126)");
            }
            TextKt.Text-Nvy7gAk("Todos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
