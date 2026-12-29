/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.LanguageKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nUpdateScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$UpdateScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,222:1\n142#2:223\n142#2:224\n*S KotlinDebug\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$UpdateScreenKt\n*L\n213#1:223\n215#1:224\n*E\n"})
public final class ComposableSingletons$UpdateScreenKt {
    public static final ComposableSingletons$UpdateScreenKt INSTANCE = new ComposableSingletons$UpdateScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1632941084 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1632941084, (boolean)false, ComposableSingletons$UpdateScreenKt::lambda_1632941084$lambda$0);

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1632941084$KawaiiAnimesKMP_composeApp() {
        return lambda$1632941084;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1632941084, startOffset=9388, endOffset=9854)
    private static final Unit lambda_1632941084$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$OutlinedButton, (String)"$this$OutlinedButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1632941084, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$UpdateScreenKt.lambda$1632941084.<anonymous> (UpdateScreen.kt:209)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)LanguageKt.getLanguage((Icons.Filled)Icons.INSTANCE.getDefault()), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            UpdatePlatform[] updatePlatformArray = new UpdatePlatform[3];
            UpdatePlatform[] updatePlatformArray2 = updatePlatformArray;
            updatePlatformArray[0] = UpdatePlatform.WINDOWS;
            updatePlatformArray2[1] = UpdatePlatform.MACOS;
            updatePlatformArray2[2] = UpdatePlatform.LINUX;
            TextKt.Text-Nvy7gAk((String)(SetsKt.setOf((Object[])updatePlatformArray2).contains((Object)UpdateInstaller_desktopKt.getUpdatePlatform()) ? "Abrir p\u00e1gina de descarga" : "Ir a la Web"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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

