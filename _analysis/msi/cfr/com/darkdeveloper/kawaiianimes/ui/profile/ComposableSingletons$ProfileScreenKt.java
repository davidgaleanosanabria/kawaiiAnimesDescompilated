/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.automirrored.filled.ExitToAppKt
 *  androidx.compose.material.icons.filled.FavoriteKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1824:1\n142#2:1825\n142#2:1826\n142#2:1859\n142#2:1860\n87#3:1827\n84#3,9:1828\n94#3:1864\n81#4,6:1837\n88#4,6:1852\n96#4:1863\n402#5,9:1843\n411#5:1858\n412#5,2:1861\n*S KotlinDebug\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileScreenKt\n*L\n170#1:1825\n1104#1:1826\n1111#1:1859\n1113#1:1860\n1103#1:1827\n1103#1:1828,9\n1103#1:1864\n1103#1:1837,6\n1103#1:1852,6\n1103#1:1863\n1103#1:1843,9\n1103#1:1858\n1103#1:1861,2\n*E\n"})
public final class ComposableSingletons$ProfileScreenKt {
    public static final ComposableSingletons$ProfileScreenKt INSTANCE = new ComposableSingletons$ProfileScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-956439474 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-956439474, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__956439474$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1872574344 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1872574344, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_1872574344$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1387629095 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1387629095, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_1387629095$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$902683846 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)902683846, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_902683846$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$677503618 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)677503618, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_677503618$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-136304773 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-136304773, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__136304773$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-205475214 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-205475214, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__205475214$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-179329420 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-179329420, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__179329420$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$666989817 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)666989817, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_666989817$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-1467420934 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1467420934, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__1467420934$lambda$0);
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$-75060322 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-75060322, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__75060322$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$398710519 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)398710519, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_398710519$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1364455666 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1364455666, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_1364455666$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$820780429 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)820780429, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_820780429$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1089978268 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1089978268, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_1089978268$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$458301701 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)458301701, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_458301701$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-1699276150 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1699276150, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__1699276150$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$496964375 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)496964375, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda_496964375$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-556870048 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-556870048, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__556870048$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-656237751 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-656237751, (boolean)false, ComposableSingletons$ProfileScreenKt::lambda__656237751$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-956439474$KawaiiAnimesKMP_composeApp() {
        return lambda$-956439474;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1872574344$KawaiiAnimesKMP_composeApp() {
        return lambda$1872574344;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1387629095$KawaiiAnimesKMP_composeApp() {
        return lambda$1387629095;
    }

    public static Function2<Composer, Integer, Unit> getLambda$902683846$KawaiiAnimesKMP_composeApp() {
        return lambda$902683846;
    }

    public static Function2<Composer, Integer, Unit> getLambda$677503618$KawaiiAnimesKMP_composeApp() {
        return lambda$677503618;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-136304773$KawaiiAnimesKMP_composeApp() {
        return lambda$-136304773;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-205475214$KawaiiAnimesKMP_composeApp() {
        return lambda$-205475214;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-179329420$KawaiiAnimesKMP_composeApp() {
        return lambda$-179329420;
    }

    public static Function2<Composer, Integer, Unit> getLambda$666989817$KawaiiAnimesKMP_composeApp() {
        return lambda$666989817;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-1467420934$KawaiiAnimesKMP_composeApp() {
        return lambda$-1467420934;
    }

    public static Function3<ColumnScope, Composer, Integer, Unit> getLambda$-75060322$KawaiiAnimesKMP_composeApp() {
        return lambda$-75060322;
    }

    public static Function2<Composer, Integer, Unit> getLambda$398710519$KawaiiAnimesKMP_composeApp() {
        return lambda$398710519;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1364455666$KawaiiAnimesKMP_composeApp() {
        return lambda$1364455666;
    }

    public static Function2<Composer, Integer, Unit> getLambda$820780429$KawaiiAnimesKMP_composeApp() {
        return lambda$820780429;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1089978268$KawaiiAnimesKMP_composeApp() {
        return lambda$1089978268;
    }

    public static Function2<Composer, Integer, Unit> getLambda$458301701$KawaiiAnimesKMP_composeApp() {
        return lambda$458301701;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-1699276150$KawaiiAnimesKMP_composeApp() {
        return lambda$-1699276150;
    }

    public static Function2<Composer, Integer, Unit> getLambda$496964375$KawaiiAnimesKMP_composeApp() {
        return lambda$496964375;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-556870048$KawaiiAnimesKMP_composeApp() {
        return lambda$-556870048;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-656237751$KawaiiAnimesKMP_composeApp() {
        return lambda$-656237751;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-956439474, startOffset=8508, endOffset=8563)
    private static final Unit lambda__956439474$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-956439474, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-956439474.<anonymous> (ProfileScreen.kt:174)");
            }
            TextKt.Text-Nvy7gAk((String)"Aceptar", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1872574344, startOffset=8209, endOffset=8261)
    private static final Unit lambda_1872574344$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1872574344, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1872574344.<anonymous> (ProfileScreen.kt:169)");
            }
            StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)72.0f), $composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1387629095, startOffset=8283, endOffset=8327)
    private static final Unit lambda_1387629095$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1387629095, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1387629095.<anonymous> (ProfileScreen.kt:170)");
            }
            TextKt.Text-Nvy7gAk((String)"No se pudo seleccionar la imagen", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=902683846, startOffset=8348, endOffset=8404)
    private static final Unit lambda_902683846$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)902683846, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$902683846.<anonymous> (ProfileScreen.kt:171)");
            }
            TextKt.Text-Nvy7gAk((String)"Int\u00e9ntalo de nuevo o selecciona otra imagen.", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=677503618, startOffset=12219, endOffset=12221)
    private static final Unit lambda_677503618$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)677503618, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$677503618.<anonymous> (ProfileScreen.kt:273)");
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-136304773, startOffset=14667, endOffset=14770)
    private static final Unit lambda__136304773$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-136304773, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-136304773.<anonymous> (ProfileScreen.kt:338)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ExitToAppKt.getExitToApp((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)"Cerrar sesi\u00f3n", null, (long)ColorKt.getRed8(), (Composer)$composer, (int)48, (int)4);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-205475214, startOffset=17858, endOffset=17933)
    private static final Unit lambda__205475214$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-205475214, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-205475214.<anonymous> (ProfileScreen.kt:432)");
            }
            TextKt.Text-Nvy7gAk((String)"Cerrar Sesi\u00f3n", null, (long)ColorKt.getRed8(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-179329420, startOffset=18046, endOffset=18142)
    private static final Unit lambda__179329420$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-179329420, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-179329420.<anonymous> (ProfileScreen.kt:437)");
            }
            TextKt.Text-Nvy7gAk((String)"Cancelar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=666989817, startOffset=17501, endOffset=17547)
    private static final Unit lambda_666989817$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)666989817, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$666989817.<anonymous> (ProfileScreen.kt:423)");
            }
            TextKt.Text-Nvy7gAk((String)"Cerrar Sesi\u00f3n", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1467420934, startOffset=17568, endOffset=17747)
    private static final Unit lambda__1467420934$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1467420934, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-1467420934.<anonymous> (ProfileScreen.kt:425)");
            }
            TextKt.Text-Nvy7gAk((String)"\u00bfEst\u00e1s seguro que quieres cerrar sesi\u00f3n?", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-75060322, startOffset=43202, endOffset=44172)
    private static final Unit lambda__75060322$lambda$0(ColumnScope $this$Card, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var2_3;
            ColumnScope columnScope;
            ColumnScope $composer2;
            void var3_5;
            ColumnScope modifier$iv$iv;
            void horizontalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-75060322, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-75060322.<anonymous> (ProfileScreen.kt:1102)");
            }
            $this$Card = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)32.0f));
            Alignment.Horizontal $changed2 = Alignment.Companion.getCenterHorizontally();
            Composer $composer$iv = $composer;
            $composer = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$composer, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            ColumnScope materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var1_1, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)((int)var3_5), (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            ColumnScope $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            var1_1 = FavoriteKt.getFavorite((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = Color.copy-wmQWz5c$default((long)ColorKt.getRed8(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)34.0f));
            IconKt.Icon-ww6aTOc((ImageVector)var1_1, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)432, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer2, (int)6);
            var1_1 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            modifier = FontWeight.Companion.getSemiBold();
            long l2 = Color.Companion.getWhite-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"Tus animes aparecer\u00e1n aqu\u00ed", null, (long)l2, null, (long)0L, null, (FontWeight)modifier, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var1_1, (Composer)$composer2, (int)1573254, (int)0, (int)131002);
            var1_1 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Agrega favoritos o empieza a ver una serie para construir tu biblioteca.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)var1_1, (Composer)columnScope, (int)390, (int)0, (int)130042);
            var2_3.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=398710519, startOffset=58339, endOffset=58341)
    private static final Unit lambda_398710519$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)398710519, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$398710519.<anonymous> (ProfileScreen.kt:1564)");
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1364455666, startOffset=64298, endOffset=64386)
    private static final Unit lambda_1364455666$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1364455666, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1364455666.<anonymous> (ProfileScreen.kt:1702)");
            }
            TextKt.Text-Nvy7gAk((String)"Cancelar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=820780429, startOffset=59277, endOffset=59323)
    private static final Unit lambda_820780429$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)820780429, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$820780429.<anonymous> (ProfileScreen.kt:1589)");
            }
            TextKt.Text-Nvy7gAk((String)"Editar Perfil", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)390, (int)0, (int)262138);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1089978268, startOffset=59658, endOffset=59687)
    private static final Unit lambda_1089978268$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1089978268, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$1089978268.<anonymous> (ProfileScreen.kt:1596)");
            }
            TextKt.Text-Nvy7gAk((String)"Nombre de usuario", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=458301701, startOffset=60065, endOffset=60095)
    private static final Unit lambda_458301701$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)458301701, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$458301701.<anonymous> (ProfileScreen.kt:1606)");
            }
            TextKt.Text-Nvy7gAk((String)"Correo electr\u00f3nico", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1699276150, startOffset=60850, endOffset=60879)
    private static final Unit lambda__1699276150$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1699276150, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-1699276150.<anonymous> (ProfileScreen.kt:1624)");
            }
            TextKt.Text-Nvy7gAk((String)"Contrase\u00f1a actual", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=496964375, startOffset=61488, endOffset=61527)
    private static final Unit lambda_496964375$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)496964375, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$496964375.<anonymous> (ProfileScreen.kt:1638)");
            }
            TextKt.Text-Nvy7gAk((String)"Nueva contrase\u00f1a (opcional)", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-556870048, startOffset=67459, endOffset=67660)
    private static final Unit lambda__556870048$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-556870048, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-556870048.<anonymous> (ProfileScreen.kt:1797)");
            }
            TextKt.Text-Nvy7gAk((String)"Iniciar Sesi\u00f3n", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)6, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-656237751, startOffset=68117, endOffset=68316)
    private static final Unit lambda__656237751$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-656237751, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileScreenKt.lambda$-656237751.<anonymous> (ProfileScreen.kt:1815)");
            }
            TextKt.Text-Nvy7gAk((String)"Crear Cuenta", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)6, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

