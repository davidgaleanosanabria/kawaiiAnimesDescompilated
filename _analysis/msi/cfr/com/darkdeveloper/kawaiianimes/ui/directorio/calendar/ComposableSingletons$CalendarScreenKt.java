/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons$AutoMirrored$Filled
 *  androidx.compose.material.icons.automirrored.filled.ArrowBackKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.text.font.FontWeight
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.font.FontWeight;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
public final class ComposableSingletons$CalendarScreenKt {
    public static final ComposableSingletons$CalendarScreenKt INSTANCE = new ComposableSingletons$CalendarScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1601841677 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1601841677, (boolean)false, ComposableSingletons$CalendarScreenKt::lambda_1601841677$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1968831149 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1968831149, (boolean)false, ComposableSingletons$CalendarScreenKt::lambda_1968831149$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$-1777042322 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-1777042322, (boolean)false, ComposableSingletons$CalendarScreenKt::lambda__1777042322$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$1601841677$KawaiiAnimesKMP_composeApp() {
        return lambda$1601841677;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1968831149$KawaiiAnimesKMP_composeApp() {
        return lambda$1968831149;
    }

    public static Function2<Composer, Integer, Unit> getLambda$-1777042322$KawaiiAnimesKMP_composeApp() {
        return lambda$-1777042322;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1601841677, startOffset=3760, endOffset=3993)
    private static final Unit lambda_1601841677$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1601841677, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$1601841677.<anonymous> (CalendarScreen.kt:93)");
            }
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCalendar_title(Res.string.INSTANCE), (Composer)$composer, (int)0);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = Color.Companion.getWhite-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180180, (int)0, (int)262074);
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
    @FunctionKeyMeta(key=1968831149, startOffset=4079, endOffset=4339)
    private static final Unit lambda_1968831149$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1968831149, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$1968831149.<anonymous> (CalendarScreen.kt:101)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)ArrowBackKt.getArrowBack((Icons.AutoMirrored.Filled)Icons.AutoMirrored.Filled.INSTANCE), (String)StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_back(Res.string.INSTANCE), (Composer)$composer, (int)0), null, (long)Color.Companion.getWhite-0d7_KjU(), (Composer)$composer, (int)3072, (int)4);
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
    @FunctionKeyMeta(key=-1777042322, startOffset=5071, endOffset=5088)
    private static final Unit lambda__1777042322$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)-1777042322, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.directorio.calendar.ComposableSingletons$CalendarScreenKt.lambda$-1777042322.<anonymous> (CalendarScreen.kt:126)");
            }
            TextKt.Text-Nvy7gAk((String)"Todos", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

