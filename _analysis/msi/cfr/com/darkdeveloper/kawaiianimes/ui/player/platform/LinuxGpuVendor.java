/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "", "pciId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPciId", "()Ljava/lang/String;", "AMD", "INTEL", "NVIDIA", "KawaiiAnimesKMP:composeApp"})
public final class LinuxGpuVendor
extends Enum<LinuxGpuVendor> {
    private final String pciId;
    public static final /* enum */ LinuxGpuVendor AMD = new LinuxGpuVendor("0x1002");
    public static final /* enum */ LinuxGpuVendor INTEL = new LinuxGpuVendor("0x8086");
    public static final /* enum */ LinuxGpuVendor NVIDIA = new LinuxGpuVendor("0x10de");
    private static final /* synthetic */ LinuxGpuVendor[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private LinuxGpuVendor(String pciId) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.pciId = var3_3;
    }

    private String getPciId() {
        return this.pciId;
    }

    public static LinuxGpuVendor[] values() {
        return (LinuxGpuVendor[])$VALUES.clone();
    }

    public static LinuxGpuVendor valueOf(String value) {
        String string2;
        return Enum.valueOf(LinuxGpuVendor.class, string2);
    }

    private static EnumEntries<LinuxGpuVendor> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LinuxGpuVendor[] $values() {
        LinuxGpuVendor[] linuxGpuVendorArray = new LinuxGpuVendor[3];
        LinuxGpuVendor[] linuxGpuVendorArray2 = linuxGpuVendorArray;
        linuxGpuVendorArray[0] = AMD;
        linuxGpuVendorArray2[1] = INTEL;
        linuxGpuVendorArray2[2] = NVIDIA;
        return linuxGpuVendorArray2;
    }

    static {
        LinuxGpuVendor[] linuxGpuVendorArray = new LinuxGpuVendor[3];
        LinuxGpuVendor[] linuxGpuVendorArray2 = linuxGpuVendorArray;
        linuxGpuVendorArray[0] = AMD;
        linuxGpuVendorArray2[1] = INTEL;
        linuxGpuVendorArray2[2] = NVIDIA;
        $VALUES = linuxGpuVendorArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])linuxGpuVendorArray2);
    }
}

