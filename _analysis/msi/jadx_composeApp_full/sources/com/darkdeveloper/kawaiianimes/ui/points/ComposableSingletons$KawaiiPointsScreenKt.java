package com.darkdeveloper.kawaiianimes.ui.points;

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
import androidx.compose.material.icons.automirrored.filled.HelpOutlineKt;
import androidx.compose.material.icons.filled.DesktopWindowsKt;
import androidx.compose.material.icons.filled.PhoneAndroidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: KawaiiPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/ComposableSingletons$KawaiiPointsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nKawaiiPointsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KawaiiPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/ComposableSingletons$KawaiiPointsScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,678:1\n142#2:679\n142#2:713\n142#2:718\n142#2:756\n142#2:789\n142#2:790\n99#3:680\n95#3,10:681\n106#3:717\n81#4,6:691\n88#4,6:706\n96#4:716\n81#4,6:730\n88#4,6:745\n96#4:754\n81#4,6:767\n88#4,6:782\n96#4:793\n402#5,9:697\n411#5:712\n412#5,2:714\n402#5,9:736\n411#5,3:751\n402#5,9:773\n411#5:788\n412#5,2:791\n87#6:719\n83#6,10:720\n94#6:755\n87#6:757\n84#6,9:758\n94#6:794\n*S KotlinDebug\n*F\n+ 1 KawaiiPointsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/points/ComposableSingletons$KawaiiPointsScreenKt\n*L\n254#1:679\n297#1:713\n302#1:718\n621#1:756\n629#1:789\n636#1:790\n295#1:680\n295#1:681,10\n295#1:717\n295#1:691,6\n295#1:706,6\n295#1:716\n302#1:730,6\n302#1:745,6\n302#1:754\n618#1:767,6\n618#1:782,6\n618#1:793\n295#1:697,9\n295#1:712\n295#1:714,2\n302#1:736,9\n302#1:751,3\n618#1:773,9\n618#1:788\n618#1:791,2\n302#1:719\n302#1:720,10\n302#1:755\n618#1:757\n618#1:758,9\n618#1:794\n*E\n"})
public final class ComposableSingletons$KawaiiPointsScreenKt {
    public static final ComposableSingletons$KawaiiPointsScreenKt INSTANCE = new ComposableSingletons$KawaiiPointsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$620901185 = ComposableLambdaKt.composableLambdaInstance(620901185, false, (v0, v1) -> {
        return lambda_620901185$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$733038241 = ComposableLambdaKt.composableLambdaInstance(733038241, false, (v0, v1) -> {
        return lambda_733038241$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1982671724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f77lambda$1982671724 = ComposableLambdaKt.composableLambdaInstance(-1982671724, false, (v0, v1) -> {
        return lambda__1982671724$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1828058826 = ComposableLambdaKt.composableLambdaInstance(1828058826, false, (v0, v1, v2) -> {
        return lambda_1828058826$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$121929224 = ComposableLambdaKt.composableLambdaInstance(121929224, false, (v0, v1, v2) -> {
        return lambda_121929224$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-837586940, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f78lambda$837586940 = ComposableLambdaKt.composableLambdaInstance(-837586940, false, (v0, v1) -> {
        return lambda__837586940$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-2090288655, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f79lambda$2090288655 = ComposableLambdaKt.composableLambdaInstance(-2090288655, false, (v0, v1, v2) -> {
        return lambda__2090288655$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1638613322 = ComposableLambdaKt.composableLambdaInstance(1638613322, false, (v0, v1) -> {
        return lambda_1638613322$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$887064169 = ComposableLambdaKt.composableLambdaInstance(887064169, false, (v0, v1) -> {
        return lambda_887064169$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1757657261, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f80lambda$1757657261 = ComposableLambdaKt.composableLambdaInstance(-1757657261, false, (v0, v1, v2) -> {
        return lambda__1757657261$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 620901185, startOffset = 5300, endOffset = 5325)
    @Composable
    private static final Unit lambda_620901185$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(620901185, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$620901185.<anonymous> (KawaiiPointsScreen.kt:120)");
            }
            TextKt.Text-Nvy7gAk("Puntos Kawaii", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 733038241, startOffset = 5419, endOffset = 5672)
    @Composable
    private static final Unit lambda_733038241$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(733038241, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$733038241.<anonymous> (KawaiiPointsScreen.kt:123)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1982671724, startOffset = 5798, endOffset = 6057)
    @Composable
    private static final Unit lambda__1982671724$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1982671724, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$-1982671724.<anonymous> (KawaiiPointsScreen.kt:131)");
            }
            IconKt.Icon-ww6aTOc(HelpOutlineKt.getHelpOutline(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_tutorial(Res.string.INSTANCE), $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -837586940, startOffset = 11148, endOffset = 11200)
    @Composable
    private static final Unit lambda__837586940$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-837586940, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$-837586940.<anonymous> (KawaiiPointsScreen.kt:253)");
            }
            StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl(72.0f), $composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1828058826, startOffset = 12507, endOffset = 12529)
    @Composable
    private static final Unit lambda_1828058826$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1828058826, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$1828058826.<anonymous> (KawaiiPointsScreen.kt:281)");
            }
            TextKt.Text-Nvy7gAk("Reintentar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 121929224, startOffset = 12641, endOffset = 12659)
    @Composable
    private static final Unit lambda_121929224$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(121929224, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$121929224.<anonymous> (KawaiiPointsScreen.kt:284)");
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
    @FunctionKeyMeta(key = 1638613322, startOffset = 12845, endOffset = 13193)
    @Composable
    private static final Unit lambda_1638613322$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1638613322, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$1638613322.<anonymous> (KawaiiPointsScreen.kt:294)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(HelpOutlineKt.getHelpOutline(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, KawaiiPointsScreenKt.KawaiiGold, $composer, 3120, 4);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("¿Qué son los Puntos Kawaii?", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572870, 0, 262078);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 887064169, startOffset = 13214, endOffset = 14345)
    @Composable
    private static final Unit lambda_887064169$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(887064169, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$887064169.<anonymous> (KawaiiPointsScreen.kt:301)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            TextKt.Text-Nvy7gAk("El sistema te permite disfrutar de beneficios exclusivos sin ser usuario Premium.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            TextKt.Text-Nvy7gAk("• ¿Cómo ganar?: Cada anuncio que veas desde tu móvil Android te da 1 punto. Puedes ver hasta 2 anuncios seguidos; después debes esperar 10 minutos. El máximo es de 20 anuncios por día.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            TextKt.Text-Nvy7gAk("• ¿Para qué sirven?: En Móvil y TV usas 1 punto para saltarte el anuncio de video de un capítulo. En PC, usas 1 punto para desbloquear un capítulo bloqueado.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            TextKt.Text-Nvy7gAk("• Sincronización: Tu saldo de puntos es global para tu cuenta, pero el canje es por dispositivo. Si desbloqueas en PC, en tu móvil aún tendrá anuncio (y viceversa).", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            TextKt.Text-Nvy7gAk("• Duración: El capítulo canjeado se queda libre de anuncio (o desbloqueado) en ese dispositivo permanentemente, a menos que borres los datos de la app o instales una actualización importante.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2090288655, startOffset = 14440, endOffset = 14549)
    @Composable
    private static final Unit lambda__2090288655$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2090288655, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$-2090288655.<anonymous> (KawaiiPointsScreen.kt:311)");
            }
            TextKt.Text-Nvy7gAk("¡Entendido!", (Modifier) null, KawaiiPointsScreenKt.KawaiiGold, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573254, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1757657261, startOffset = 24940, endOffset = 25808)
    @Composable
    private static final Unit lambda__1757657261$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1757657261, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.points.ComposableSingletons$KawaiiPointsScreenKt.lambda$-1757657261.<anonymous> (KawaiiPointsScreen.kt:617)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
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
            TextKt.Text-Nvy7gAk("¿Cómo usar los puntos?", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 1573254, 0, 131002);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer, 6);
            KawaiiPointsScreenKt.UsageRow(PhoneAndroidKt.getPhoneAndroid(Icons.INSTANCE.getDefault()), "📱 Móvil / TV", "Usa 1 punto para saltar el anuncio de un capítulo", $composer, 432);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            KawaiiPointsScreenKt.UsageRow(DesktopWindowsKt.getDesktopWindows(Icons.INSTANCE.getDefault()), "🖥️ Desktop", "Usa 1 punto para desbloquear un capítulo", $composer, 432);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
