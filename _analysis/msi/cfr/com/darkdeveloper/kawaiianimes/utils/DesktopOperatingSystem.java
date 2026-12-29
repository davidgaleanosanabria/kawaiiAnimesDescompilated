/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "", "<init>", "(Ljava/lang/String;I)V", "WINDOWS", "MACOS", "LINUX", "UNKNOWN", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class DesktopOperatingSystem
extends Enum<DesktopOperatingSystem> {
    public static final Companion Companion;
    public static final /* enum */ DesktopOperatingSystem WINDOWS;
    public static final /* enum */ DesktopOperatingSystem MACOS;
    public static final /* enum */ DesktopOperatingSystem LINUX;
    public static final /* enum */ DesktopOperatingSystem UNKNOWN;
    private static final /* synthetic */ DesktopOperatingSystem[] $VALUES;

    /*
     * WARNING - void declaration
     */
    private DesktopOperatingSystem() {
        void var2_2;
        void var1_1;
    }

    public static DesktopOperatingSystem[] values() {
        return (DesktopOperatingSystem[])$VALUES.clone();
    }

    public static DesktopOperatingSystem valueOf(String value) {
        String string2;
        return Enum.valueOf(DesktopOperatingSystem.class, string2);
    }

    static {
        WINDOWS = new DesktopOperatingSystem();
        MACOS = new DesktopOperatingSystem();
        LINUX = new DesktopOperatingSystem();
        UNKNOWN = new DesktopOperatingSystem();
        DesktopOperatingSystem[] desktopOperatingSystemArray = new DesktopOperatingSystem[4];
        DesktopOperatingSystem[] desktopOperatingSystemArray2 = desktopOperatingSystemArray;
        desktopOperatingSystemArray[0] = WINDOWS;
        desktopOperatingSystemArray2[1] = MACOS;
        desktopOperatingSystemArray2[2] = LINUX;
        desktopOperatingSystemArray2[3] = UNKNOWN;
        $VALUES = desktopOperatingSystemArray2;
        EnumEntriesKt.enumEntries((Enum[])desktopOperatingSystemArray2);
        Companion = new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem$Companion;", "", "<init>", "()V", "fromOsName", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "osName", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

