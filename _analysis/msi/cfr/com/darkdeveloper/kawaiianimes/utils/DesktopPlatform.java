/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\n\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/DesktopPlatform;", "", "<init>", "()V", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "getOperatingSystem", "()Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "isWindows", "", "()Z", "isMacOS", "isLinux", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopPlatform {
    public static final DesktopPlatform INSTANCE;
    private static final DesktopOperatingSystem operatingSystem;

    private DesktopPlatform() {
    }

    public static DesktopOperatingSystem getOperatingSystem() {
        return operatingSystem;
    }

    public static boolean isWindows() {
        return operatingSystem == DesktopOperatingSystem.WINDOWS;
    }

    public static boolean isMacOS() {
        return operatingSystem == DesktopOperatingSystem.MACOS;
    }

    public static boolean isLinux() {
        return operatingSystem == DesktopOperatingSystem.LINUX;
    }

    static {
        String string2;
        INSTANCE = new DesktopPlatform();
        String string3 = string2 = System.getProperty("os.name");
        if (string2 == null) {
            string3 = "";
        }
        string2 = string3;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"ROOT");
        String string4 = string2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        string2 = string4;
        operatingSystem = StringsKt.contains$default((CharSequence)string4, (CharSequence)"mac", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"darwin", (boolean)false, (int)2, null) ? DesktopOperatingSystem.MACOS : (StringsKt.contains$default((CharSequence)string2, (CharSequence)"win", (boolean)false, (int)2, null) ? DesktopOperatingSystem.WINDOWS : (StringsKt.contains$default((CharSequence)string2, (CharSequence)"linux", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"nux", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"nix", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"aix", (boolean)false, (int)2, null) ? DesktopOperatingSystem.LINUX : DesktopOperatingSystem.UNKNOWN));
    }
}

