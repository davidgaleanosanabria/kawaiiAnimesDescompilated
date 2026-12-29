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

/* JADX INFO: compiled from: NavigationScopeId.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/NavigationScopeIdKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007b\u0002\b\u0004¢\u0006\u0002\u0010\u0003\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"rememberNavigationScopeId", "", "prefix", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/runtime/Composable;", "createNavigationScopeId", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nNavigationScopeId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationScopeId.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/NavigationScopeIdKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,19:1\n1047#2,6:20\n*S KotlinDebug\n*F\n+ 1 NavigationScopeId.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/NavigationScopeIdKt\n*L\n15#1:20,6\n*E\n"})
public final class NavigationScopeIdKt {
    @FunctionKeyMeta(key = 565154131, startOffset = 465, endOffset = 577)
    @Composable
    public static final String rememberNavigationScopeId(String prefix, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(565154131, 6, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.rememberNavigationScopeId (NavigationScopeId.kt:14)");
        }
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = createNavigationScopeId(prefix);
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        return (String) obj;
    }

    public static final String createNavigationScopeId(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return prefix + "-" + KoinPlatformTools_jvmKt.generateId(KoinPlatformTools.INSTANCE);
    }
}
