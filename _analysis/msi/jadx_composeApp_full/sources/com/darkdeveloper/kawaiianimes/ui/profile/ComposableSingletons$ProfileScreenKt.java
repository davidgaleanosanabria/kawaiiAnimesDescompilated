package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt;
import androidx.compose.material.icons.filled.FavoriteKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1824:1\n142#2:1825\n142#2:1826\n142#2:1859\n142#2:1860\n87#3:1827\n84#3,9:1828\n94#3:1864\n81#4,6:1837\n88#4,6:1852\n96#4:1863\n402#5,9:1843\n411#5:1858\n412#5,2:1861\n*S KotlinDebug\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileScreenKt\n*L\n170#1:1825\n1104#1:1826\n1111#1:1859\n1113#1:1860\n1103#1:1827\n1103#1:1828,9\n1103#1:1864\n1103#1:1837,6\n1103#1:1852,6\n1103#1:1863\n1103#1:1843,9\n1103#1:1858\n1103#1:1861,2\n*E\n"})
public final class ComposableSingletons$ProfileScreenKt {
    public static final ComposableSingletons$ProfileScreenKt INSTANCE = new ComposableSingletons$ProfileScreenKt();

    /* JADX INFO: renamed from: lambda$-956439474, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f90lambda$956439474 = ComposableLambdaKt.composableLambdaInstance(-956439474, false, (v0, v1, v2) -> {
        return lambda__956439474$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1872574344 = ComposableLambdaKt.composableLambdaInstance(1872574344, false, (v0, v1) -> {
        return lambda_1872574344$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1387629095 = ComposableLambdaKt.composableLambdaInstance(1387629095, false, (v0, v1) -> {
        return lambda_1387629095$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$902683846 = ComposableLambdaKt.composableLambdaInstance(902683846, false, (v0, v1) -> {
        return lambda_902683846$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$677503618 = ComposableLambdaKt.composableLambdaInstance(677503618, false, (v0, v1) -> {
        return lambda_677503618$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-136304773, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f91lambda$136304773 = ComposableLambdaKt.composableLambdaInstance(-136304773, false, (v0, v1) -> {
        return lambda__136304773$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-205475214, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f92lambda$205475214 = ComposableLambdaKt.composableLambdaInstance(-205475214, false, (v0, v1, v2) -> {
        return lambda__205475214$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-179329420, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f93lambda$179329420 = ComposableLambdaKt.composableLambdaInstance(-179329420, false, (v0, v1, v2) -> {
        return lambda__179329420$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$666989817 = ComposableLambdaKt.composableLambdaInstance(666989817, false, (v0, v1) -> {
        return lambda_666989817$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1467420934, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f94lambda$1467420934 = ComposableLambdaKt.composableLambdaInstance(-1467420934, false, (v0, v1) -> {
        return lambda__1467420934$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-75060322, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f95lambda$75060322 = ComposableLambdaKt.composableLambdaInstance(-75060322, false, (v0, v1, v2) -> {
        return lambda__75060322$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$398710519 = ComposableLambdaKt.composableLambdaInstance(398710519, false, (v0, v1) -> {
        return lambda_398710519$lambda$0(v0, v1);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1364455666 = ComposableLambdaKt.composableLambdaInstance(1364455666, false, (v0, v1, v2) -> {
        return lambda_1364455666$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$820780429 = ComposableLambdaKt.composableLambdaInstance(820780429, false, (v0, v1) -> {
        return lambda_820780429$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1089978268 = ComposableLambdaKt.composableLambdaInstance(1089978268, false, (v0, v1) -> {
        return lambda_1089978268$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$458301701 = ComposableLambdaKt.composableLambdaInstance(458301701, false, (v0, v1) -> {
        return lambda_458301701$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1699276150, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f96lambda$1699276150 = ComposableLambdaKt.composableLambdaInstance(-1699276150, false, (v0, v1) -> {
        return lambda__1699276150$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$496964375 = ComposableLambdaKt.composableLambdaInstance(496964375, false, (v0, v1) -> {
        return lambda_496964375$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-556870048, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f97lambda$556870048 = ComposableLambdaKt.composableLambdaInstance(-556870048, false, (v0, v1, v2) -> {
        return lambda__556870048$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-656237751, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f98lambda$656237751 = ComposableLambdaKt.composableLambdaInstance(-656237751, false, (v0, v1, v2) -> {
        return lambda__656237751$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1872574344, startOffset = 8209, endOffset = 8261)
    @Composable
    private static final Unit lambda_1872574344$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1872574344, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1872574344.<anonymous> (ProfileScreen.kt:169)");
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
    @FunctionKeyMeta(key = 1387629095, startOffset = 8283, endOffset = 8327)
    @Composable
    private static final Unit lambda_1387629095$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1387629095, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1387629095.<anonymous> (ProfileScreen.kt:170)");
            }
            TextKt.Text-Nvy7gAk("No se pudo seleccionar la imagen", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 902683846, startOffset = 8348, endOffset = 8404)
    @Composable
    private static final Unit lambda_902683846$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(902683846, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$902683846.<anonymous> (ProfileScreen.kt:171)");
            }
            TextKt.Text-Nvy7gAk("Inténtalo de nuevo o selecciona otra imagen.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -956439474, startOffset = 8508, endOffset = 8563)
    @Composable
    private static final Unit lambda__956439474$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-956439474, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-956439474.<anonymous> (ProfileScreen.kt:174)");
            }
            TextKt.Text-Nvy7gAk("Aceptar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = 677503618, startOffset = 12219, endOffset = 12221)
    @Composable
    private static final Unit lambda_677503618$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(677503618, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$677503618.<anonymous> (ProfileScreen.kt:273)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -136304773, startOffset = 14667, endOffset = 14770)
    @Composable
    private static final Unit lambda__136304773$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-136304773, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-136304773.<anonymous> (ProfileScreen.kt:338)");
            }
            IconKt.Icon-ww6aTOc(ExitToAppKt.getExitToApp(Icons.AutoMirrored.Filled.INSTANCE), "Cerrar sesión", (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 666989817, startOffset = 17501, endOffset = 17547)
    @Composable
    private static final Unit lambda_666989817$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(666989817, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$666989817.<anonymous> (ProfileScreen.kt:423)");
            }
            TextKt.Text-Nvy7gAk("Cerrar Sesión", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1467420934, startOffset = 17568, endOffset = 17747)
    @Composable
    private static final Unit lambda__1467420934$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1467420934, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-1467420934.<anonymous> (ProfileScreen.kt:425)");
            }
            TextKt.Text-Nvy7gAk("¿Estás seguro que quieres cerrar sesión?", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -205475214, startOffset = 17858, endOffset = 17933)
    @Composable
    private static final Unit lambda__205475214$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-205475214, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-205475214.<anonymous> (ProfileScreen.kt:432)");
            }
            TextKt.Text-Nvy7gAk("Cerrar Sesión", (Modifier) null, ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -179329420, startOffset = 18046, endOffset = 18142)
    @Composable
    private static final Unit lambda__179329420$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-179329420, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-179329420.<anonymous> (ProfileScreen.kt:437)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -75060322, startOffset = 43202, endOffset = 44172)
    @Composable
    private static final Unit lambda__75060322$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-75060322, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-75060322.<anonymous> (ProfileScreen.kt:1102)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(32.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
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
            IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34.0f)), Color.copy-wmQWz5c$default(ColorKt.getRed8(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Tus animes aparecerán aquí", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 1573254, 0, 131002);
            TextKt.Text-Nvy7gAk("Agrega favoritos o empieza a ver una serie para construir tu biblioteca.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 390, 0, 130042);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = 398710519, startOffset = 58339, endOffset = 58341)
    @Composable
    private static final Unit lambda_398710519$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(398710519, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$398710519.<anonymous> (ProfileScreen.kt:1564)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 820780429, startOffset = 59277, endOffset = 59323)
    @Composable
    private static final Unit lambda_820780429$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(820780429, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$820780429.<anonymous> (ProfileScreen.kt:1589)");
            }
            TextKt.Text-Nvy7gAk("Editar Perfil", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1089978268, startOffset = 59658, endOffset = 59687)
    @Composable
    private static final Unit lambda_1089978268$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1089978268, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1089978268.<anonymous> (ProfileScreen.kt:1596)");
            }
            TextKt.Text-Nvy7gAk("Nombre de usuario", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 458301701, startOffset = 60065, endOffset = 60095)
    @Composable
    private static final Unit lambda_458301701$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(458301701, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$458301701.<anonymous> (ProfileScreen.kt:1606)");
            }
            TextKt.Text-Nvy7gAk("Correo electrónico", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1699276150, startOffset = 60850, endOffset = 60879)
    @Composable
    private static final Unit lambda__1699276150$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1699276150, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-1699276150.<anonymous> (ProfileScreen.kt:1624)");
            }
            TextKt.Text-Nvy7gAk("Contraseña actual", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 496964375, startOffset = 61488, endOffset = 61527)
    @Composable
    private static final Unit lambda_496964375$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(496964375, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$496964375.<anonymous> (ProfileScreen.kt:1638)");
            }
            TextKt.Text-Nvy7gAk("Nueva contraseña (opcional)", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1364455666, startOffset = 64298, endOffset = 64386)
    @Composable
    private static final Unit lambda_1364455666$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1364455666, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1364455666.<anonymous> (ProfileScreen.kt:1702)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -556870048, startOffset = 67459, endOffset = 67660)
    @Composable
    private static final Unit lambda__556870048$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-556870048, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-556870048.<anonymous> (ProfileScreen.kt:1797)");
            }
            TextKt.Text-Nvy7gAk("Iniciar Sesión", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -656237751, startOffset = 68117, endOffset = 68316)
    @Composable
    private static final Unit lambda__656237751$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-656237751, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-656237751.<anonymous> (ProfileScreen.kt:1815)");
            }
            TextKt.Text-Nvy7gAk("Crear Cuenta", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
