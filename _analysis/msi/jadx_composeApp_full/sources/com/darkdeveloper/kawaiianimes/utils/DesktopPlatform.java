package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopPlatform.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DesktopPlatform.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DesktopPlatform;", "", "<init>", "()V", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "getOperatingSystem", "()Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "isWindows", "", "()Z", "isMacOS", "isLinux", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPlatform {
    public static final DesktopPlatform INSTANCE = new DesktopPlatform();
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
        DesktopOperatingSystem desktopOperatingSystem;
        DesktopOperatingSystem.Companion companion = DesktopOperatingSystem.INSTANCE;
        String property = System.getProperty("os.name");
        if (property == null) {
            property = "";
        }
        String str = property;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase, "mac", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "darwin", false, 2, (Object) null)) {
            desktopOperatingSystem = DesktopOperatingSystem.MACOS;
        } else if (StringsKt.contains$default(lowerCase, "win", false, 2, (Object) null)) {
            desktopOperatingSystem = DesktopOperatingSystem.WINDOWS;
        } else {
            desktopOperatingSystem = (StringsKt.contains$default(lowerCase, "linux", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "nux", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "nix", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "aix", false, 2, (Object) null)) ? DesktopOperatingSystem.LINUX : DesktopOperatingSystem.UNKNOWN;
        }
        operatingSystem = desktopOperatingSystem;
    }
}
