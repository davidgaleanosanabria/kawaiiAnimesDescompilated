package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.DeleteKt;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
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

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/ComposableSingletons$DownloadsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/ComposableSingletons$DownloadsScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1110:1\n142#2:1111\n142#2:1112\n142#2:1113\n142#2:1114\n142#2:1115\n142#2:1116\n*S KotlinDebug\n*F\n+ 1 DownloadsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/ComposableSingletons$DownloadsScreenKt\n*L\n415#1:1111\n477#1:1112\n641#1:1113\n643#1:1114\n680#1:1115\n682#1:1116\n*E\n"})
public final class ComposableSingletons$DownloadsScreenKt {
    public static final ComposableSingletons$DownloadsScreenKt INSTANCE = new ComposableSingletons$DownloadsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1748406290 = ComposableLambdaKt.composableLambdaInstance(1748406290, false, (v0, v1) -> {
        return lambda_1748406290$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-811640704, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f27lambda$811640704 = ComposableLambdaKt.composableLambdaInstance(-811640704, false, (v0, v1) -> {
        return lambda__811640704$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-789924150, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f28lambda$789924150 = ComposableLambdaKt.composableLambdaInstance(-789924150, false, (v0, v1, v2) -> {
        return lambda__789924150$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1355989469, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f29lambda$1355989469 = ComposableLambdaKt.composableLambdaInstance(-1355989469, false, (v0, v1) -> {
        return lambda__1355989469$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-2107538622, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f30lambda$2107538622 = ComposableLambdaKt.composableLambdaInstance(-2107538622, false, (v0, v1) -> {
        return lambda__2107538622$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$970273921 = ComposableLambdaKt.composableLambdaInstance(970273921, false, (v0, v1, v2) -> {
        return lambda_970273921$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-398186689, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f31lambda$398186689 = ComposableLambdaKt.composableLambdaInstance(-398186689, false, (v0, v1, v2) -> {
        return lambda__398186689$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1852618342, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f32lambda$1852618342 = ComposableLambdaKt.composableLambdaInstance(-1852618342, false, (v0, v1) -> {
        return lambda__1852618342$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-474963984, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f33lambda$474963984 = ComposableLambdaKt.composableLambdaInstance(-474963984, false, (v0, v1, v2) -> {
        return lambda__474963984$lambda$0(v0, v1, v2);
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1688477138 = ComposableLambdaKt.composableLambdaInstance(1688477138, false, (v0, v1, v2) -> {
        return lambda_1688477138$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1362930110 = ComposableLambdaKt.composableLambdaInstance(1362930110, false, (v0, v1, v2) -> {
        return lambda_1362930110$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$311455123 = ComposableLambdaKt.composableLambdaInstance(311455123, false, (v0, v1, v2) -> {
        return lambda_311455123$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1113322010 = ComposableLambdaKt.composableLambdaInstance(1113322010, false, (v0, v1, v2) -> {
        return lambda_1113322010$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1748406290, startOffset = 6862, endOffset = 7133)
    @Composable
    private static final Unit lambda_1748406290$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1748406290, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$1748406290.<anonymous> (DownloadsScreen.kt:144)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -811640704, startOffset = 11582, endOffset = 11724)
    @Composable
    private static final Unit lambda__811640704$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-811640704, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-811640704.<anonymous> (DownloadsScreen.kt:241)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Cerrar", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnErrorContainer-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1355989469, startOffset = 12030, endOffset = 12162)
    @Composable
    private static final Unit lambda__1355989469$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1355989469, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-1355989469.<anonymous> (DownloadsScreen.kt:255)");
            }
            TextKt.Text-Nvy7gAk("Espacio bajo", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2107538622, startOffset = 12183, endOffset = 12390)
    @Composable
    private static final Unit lambda__2107538622$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2107538622, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-2107538622.<anonymous> (DownloadsScreen.kt:261)");
            }
            TextKt.Text-Nvy7gAk("El espacio en disco es bajo. Elimina descargas para liberar espacio.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -789924150, startOffset = 12494, endOffset = 12601)
    @Composable
    private static final Unit lambda__789924150$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-789924150, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-789924150.<anonymous> (DownloadsScreen.kt:268)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_understood(Res.string.INSTANCE), $composer, 0), (Modifier) null, ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1852618342, startOffset = 12868, endOffset = 13051)
    @Composable
    private static final Unit lambda__1852618342$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1852618342, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-1852618342.<anonymous> (DownloadsScreen.kt:279)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_delete_selected_title(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -398186689, startOffset = 13498, endOffset = 13605)
    @Composable
    private static final Unit lambda__398186689$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-398186689, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-398186689.<anonymous> (DownloadsScreen.kt:295)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 970273921, startOffset = 13722, endOffset = 13822)
    @Composable
    private static final Unit lambda_970273921$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(970273921, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$970273921.<anonymous> (DownloadsScreen.kt:300)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_delete(Res.string.INSTANCE), $composer, 0), (Modifier) null, ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -474963984, startOffset = 17581, endOffset = 17863)
    @Composable
    private static final Unit lambda__474963984$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-474963984, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$-474963984.<anonymous> (DownloadsScreen.kt:411)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getDownloads_no_status_results(Res.string.INSTANCE), $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dimens.INSTANCE.m1852screenPaddingchRvn1I($composer, 6), Dp.constructor-impl(24.0f)), Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262136);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1688477138, startOffset = 20988, endOffset = 21033)
    @Composable
    private static final Unit lambda_1688477138$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1688477138, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$1688477138.<anonymous> (DownloadsScreen.kt:476)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1362930110, startOffset = 26185, endOffset = 26541)
    @Composable
    private static final Unit lambda_1362930110$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1362930110, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$1362930110.<anonymous> (DownloadsScreen.kt:636)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), ColorKt.getRed8(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_select_all(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 311455123, startOffset = 27352, endOffset = 27459)
    @Composable
    private static final Unit lambda_311455123$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(311455123, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$311455123.<anonymous> (DownloadsScreen.kt:665)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_cancel(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1113322010, startOffset = 27769, endOffset = 28157)
    @Composable
    private static final Unit lambda_1113322010$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1113322010, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.ComposableSingletons$DownloadsScreenKt.lambda$1113322010.<anonymous> (DownloadsScreen.kt:675)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), ColorKt.getRed8(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_select(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
