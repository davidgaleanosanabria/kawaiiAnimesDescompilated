/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.koin.mp.KoinPlatformTools
 *  org.koin.mp.KoinPlatformTools_jvmKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.mp.KoinPlatformTools;
import org.koin.mp.KoinPlatformTools_jvmKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007b\u0002\b\u0004\u00a2\u0006\u0002\u0010\u0003\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a8\u0006\u0006"}, d2={"rememberNavigationScopeId", "", "prefix", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/runtime/Composable;", "createNavigationScopeId", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nNavigationScopeId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationScopeId.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/NavigationScopeIdKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,19:1\n1047#2,6:20\n*S KotlinDebug\n*F\n+ 1 NavigationScopeId.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/NavigationScopeIdKt\n*L\n15#1:20,6\n*E\n"})
public final class NavigationScopeIdKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=565154131, startOffset=465, endOffset=577)
    public static final String rememberNavigationScopeId(String prefix, Composer $composer, int $changed) {
        String string2;
        String string3;
        Composer $this$cache$iv;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)prefix, (String)"prefix");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)565154131, (int)6, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.rememberNavigationScopeId (NavigationScopeId.kt:14)");
        }
        if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            void var1_1;
            String value$iv = NavigationScopeIdKt.createNavigationScopeId(prefix);
            var1_1.updateRememberedValue((Object)value$iv);
            string2 = string3;
        } else {
            void var2_3;
            string2 = var2_3;
        }
        String string4 = string2;
        string3 = string4;
        string3 = string4;
        return string4;
    }

    public static final String createNavigationScopeId(String prefix) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)prefix, (String)"prefix");
        return string2 + "-" + KoinPlatformTools_jvmKt.generateId((KoinPlatformTools)KoinPlatformTools.INSTANCE);
    }
}

