package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.FileDownloadKt;
import androidx.compose.material.icons.filled.SignalCellularAltKt;
import androidx.compose.material.icons.filled.VideoLibraryKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: LanguageSelectionScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/ComposableSingletons$LanguageSelectionScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageSelectionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/ComposableSingletons$LanguageSelectionScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,911:1\n142#2:912\n142#2:913\n142#2:914\n142#2:915\n142#2:981\n142#2:982\n142#2:987\n87#3:916\n84#3,9:917\n94#3:991\n81#4,6:926\n88#4,6:941\n81#4,6:959\n88#4,6:974\n96#4:985\n96#4:990\n402#5,9:932\n411#5:947\n402#5,9:965\n411#5:980\n412#5,2:983\n412#5,2:988\n99#6:948\n95#6,10:949\n106#6:986\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/ComposableSingletons$LanguageSelectionScreenKt\n*L\n270#1:912\n272#1:913\n540#1:914\n812#1:915\n818#1:981\n820#1:982\n827#1:987\n812#1:916\n812#1:917,9\n812#1:991\n812#1:926,6\n812#1:941,6\n813#1:959,6\n813#1:974,6\n813#1:985\n812#1:990\n812#1:932,9\n812#1:947\n813#1:965,9\n813#1:980\n813#1:983,2\n812#1:988,2\n813#1:948\n813#1:949,10\n813#1:986\n*E\n"})
public final class ComposableSingletons$LanguageSelectionScreenKt {
    public static final ComposableSingletons$LanguageSelectionScreenKt INSTANCE = new ComposableSingletons$LanguageSelectionScreenKt();

    /* JADX INFO: renamed from: lambda$-6328513, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f38lambda$6328513 = ComposableLambdaKt.composableLambdaInstance(-6328513, false, (v0, v1, v2) -> {
        return lambda__6328513$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$2029970628 = ComposableLambdaKt.composableLambdaInstance(2029970628, false, (v0, v1) -> {
        return lambda_2029970628$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$77007570 = ComposableLambdaKt.composableLambdaInstance(77007570, false, (v0, v1, v2) -> {
        return lambda_77007570$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-930596079, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f39lambda$930596079 = ComposableLambdaKt.composableLambdaInstance(-930596079, false, (v0, v1) -> {
        return lambda__930596079$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-73945936, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f40lambda$73945936 = ComposableLambdaKt.composableLambdaInstance(-73945936, false, (v0, v1) -> {
        return lambda__73945936$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$167783756 = ComposableLambdaKt.composableLambdaInstance(167783756, false, (v0, v1) -> {
        return lambda_167783756$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$899959211 = ComposableLambdaKt.composableLambdaInstance(899959211, false, (v0, v1) -> {
        return lambda_899959211$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1132849620, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f41lambda$1132849620 = ComposableLambdaKt.composableLambdaInstance(-1132849620, false, (v0, v1, v2) -> {
        return lambda__1132849620$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-426851459, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f42lambda$426851459 = ComposableLambdaKt.composableLambdaInstance(-426851459, false, (v0, v1, v2) -> {
        return lambda__426851459$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$175545209 = ComposableLambdaKt.composableLambdaInstance(175545209, false, (v0, v1) -> {
        return lambda_175545209$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1127377048 = ComposableLambdaKt.composableLambdaInstance(1127377048, false, (v0, v1) -> {
        return lambda_1127377048$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$2079208887 = ComposableLambdaKt.composableLambdaInstance(2079208887, false, (v0, v1) -> {
        return lambda_2079208887$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1118603241 = ComposableLambdaKt.composableLambdaInstance(1118603241, false, (v0, v1) -> {
        return lambda_1118603241$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-709542756, reason: not valid java name */
    private static Function3<SnackbarData, Composer, Integer, Unit> f43lambda$709542756 = ComposableLambdaKt.composableLambdaInstance(-709542756, false, (v0, v1, v2) -> {
        return lambda__709542756$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1298919179, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f44lambda$1298919179 = ComposableLambdaKt.composableLambdaInstance(-1298919179, false, (v0, v1) -> {
        return lambda__1298919179$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-2122729994, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f45lambda$2122729994 = ComposableLambdaKt.composableLambdaInstance(-2122729994, false, (v0, v1) -> {
        return lambda__2122729994$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1694628826 = ComposableLambdaKt.composableLambdaInstance(1694628826, false, (v0, v1) -> {
        return lambda_1694628826$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1813987813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f46lambda$1813987813 = ComposableLambdaKt.composableLambdaInstance(-1813987813, false, (v0, v1) -> {
        return lambda__1813987813$lambda$0(v0, v1);
    });
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$19408198 = ComposableLambdaKt.composableLambdaInstance(19408198, false, (v0, v1, v2) -> {
        return lambda_19408198$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2029970628, startOffset = 6194, endOffset = 6273)
    @Composable
    private static final Unit lambda_2029970628$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029970628, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$2029970628.<anonymous> (LanguageSelectionScreen.kt:147)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_locked_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -6328513, startOffset = 8465, endOffset = 8662)
    @Composable
    private static final Unit lambda__6328513$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6328513, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-6328513.<anonymous> (LanguageSelectionScreen.kt:197)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 77007570, startOffset = 10993, endOffset = 11632)
    @Composable
    private static final Unit lambda_77007570$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77007570, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$77007570.<anonymous> (LanguageSelectionScreen.kt:265)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -73945936, startOffset = 15261, endOffset = 15513)
    @Composable
    private static final Unit lambda__73945936$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-73945936, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-73945936.<anonymous> (LanguageSelectionScreen.kt:371)");
            }
            IconKt.Icon-ww6aTOc(FileDownloadKt.getFileDownload(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -930596079, startOffset = 15542, endOffset = 15659)
    @Composable
    private static final Unit lambda__930596079$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-930596079, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-930596079.<anonymous> (LanguageSelectionScreen.kt:378)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 899959211, startOffset = 15869, endOffset = 16097)
    @Composable
    private static final Unit lambda_899959211$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(899959211, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$899959211.<anonymous> (LanguageSelectionScreen.kt:386)");
            }
            IconKt.Icon-ww6aTOc(VideoLibraryKt.getVideoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 167783756, startOffset = 16122, endOffset = 16236)
    @Composable
    private static final Unit lambda_167783756$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(167783756, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$167783756.<anonymous> (LanguageSelectionScreen.kt:393)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_go_to_anime(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 175545209, startOffset = 21704, endOffset = 21972)
    @Composable
    private static final Unit lambda_175545209$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(175545209, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$175545209.<anonymous> (LanguageSelectionScreen.kt:535)");
            }
            IconKt.Icon-ww6aTOc(SignalCellularAltKt.getSignalCellularAlt(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), ColorKt.Color(4294940672L), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1127377048, startOffset = 21994, endOffset = 22106)
    @Composable
    private static final Unit lambda_1127377048$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1127377048, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$1127377048.<anonymous> (LanguageSelectionScreen.kt:543)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_mobile_data_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2079208887, startOffset = 22127, endOffset = 22319)
    @Composable
    private static final Unit lambda_2079208887$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2079208887, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$2079208887.<anonymous> (LanguageSelectionScreen.kt:546)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_mobile_data_message(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1132849620, startOffset = 22769, endOffset = 22887)
    @Composable
    private static final Unit lambda__1132849620$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132849620, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-1132849620.<anonymous> (LanguageSelectionScreen.kt:562)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getLanguage_continue_anyway(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -426851459, startOffset = 23142, endOffset = 23339)
    @Composable
    private static final Unit lambda__426851459$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426851459, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-426851459.<anonymous> (LanguageSelectionScreen.kt:572)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -709542756, startOffset = 23622, endOffset = 23887)
    @Composable
    private static final Unit lambda__709542756$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(data, "data");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(data) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-709542756, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-709542756.<anonymous> (LanguageSelectionScreen.kt:588)");
            }
            SnackbarKt.Snackbar-sDKtq54(data, (Modifier) null, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0L, 0L, 0L, $composer, 14 & $dirty, 462);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2122729994, startOffset = 24339, endOffset = 24615)
    @Composable
    private static final Unit lambda__2122729994$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2122729994, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-2122729994.<anonymous> (LanguageSelectionScreen.kt:605)");
            }
            IconKt.Icon-ww6aTOc(FileDownloadKt.getFileDownload(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1298919179, startOffset = 24648, endOffset = 24773)
    @Composable
    private static final Unit lambda__1298919179$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1298919179, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-1298919179.<anonymous> (LanguageSelectionScreen.kt:612)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1813987813, startOffset = 25007, endOffset = 25259)
    @Composable
    private static final Unit lambda__1813987813$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1813987813, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$-1813987813.<anonymous> (LanguageSelectionScreen.kt:620)");
            }
            IconKt.Icon-ww6aTOc(VideoLibraryKt.getVideoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1694628826, startOffset = 25288, endOffset = 25410)
    @Composable
    private static final Unit lambda_1694628826$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1694628826, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$1694628826.<anonymous> (LanguageSelectionScreen.kt:627)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getLanguage_go_to_anime(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1118603241, startOffset = 25581, endOffset = 25828)
    @Composable
    private static final Unit lambda_1118603241$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1118603241, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$1118603241.<anonymous> (LanguageSelectionScreen.kt:636)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 19408198, startOffset = 33775, endOffset = 35235)
    @Composable
    private static final Unit lambda_19408198$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(19408198, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ComposableSingletons$LanguageSelectionScreenKt.lambda$19408198.<anonymous> (LanguageSelectionScreen.kt:811)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getLanguage_automatic_features(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573248, 0, 262074);
            $composer.endNode();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("• Preload del siguiente episodio\n• Cambio automático al 90%\n• Fallback a subtitulado si no disponible", (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
