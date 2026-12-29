/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  co.touchlab.kermit.Logger
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import co.touchlab.kermit.Logger;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u001f\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007\u00a8\u0006\u000b"}, d2={"navLog", "Lco/touchlab/kermit/Logger;", "LocalHomeNotificationOpened", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function0;", "", "getLocalHomeNotificationOpened", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalNavigator", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "getLocalNavigator", "KawaiiAnimesKMP:composeApp"})
public final class AppNavigatorKt {
    private static final Logger navLog = Logger.Companion.withTag("AppNavigator");
    private static final ProvidableCompositionLocal<Function0<Unit>> LocalHomeNotificationOpened = CompositionLocalKt.compositionLocalOf$default(null, AppNavigatorKt::LocalHomeNotificationOpened$lambda$0, (int)1, null);
    private static final ProvidableCompositionLocal<AppNavigator> LocalNavigator = CompositionLocalKt.compositionLocalOf$default(null, AppNavigatorKt::LocalNavigator$lambda$0, (int)1, null);

    public static final ProvidableCompositionLocal<Function0<Unit>> getLocalHomeNotificationOpened() {
        return LocalHomeNotificationOpened;
    }

    public static final ProvidableCompositionLocal<AppNavigator> getLocalNavigator() {
        return LocalNavigator;
    }

    private static final Function0 LocalHomeNotificationOpened$lambda$0() {
        return null;
    }

    private static final AppNavigator LocalNavigator$lambda$0() {
        throw new IllegalStateException("No AppNavigator provided. Wrap your composable tree with CompositionLocalProvider(LocalNavigator provides navigator)".toString());
    }

    public static final /* synthetic */ Logger access$getNavLog$p() {
        return navLog;
    }
}

