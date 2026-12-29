/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/LinuxSecureStorageStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLICABLE", "CHECKING", "KEYRING_AVAILABLE", "TOOL_MISSING", "USING_LOCAL_FALLBACK", "KawaiiAnimesKMP:composeApp"})
public final class LinuxSecureStorageStatus
extends Enum<LinuxSecureStorageStatus> {
    public static final /* enum */ LinuxSecureStorageStatus NOT_APPLICABLE = new LinuxSecureStorageStatus();
    public static final /* enum */ LinuxSecureStorageStatus CHECKING = new LinuxSecureStorageStatus();
    public static final /* enum */ LinuxSecureStorageStatus KEYRING_AVAILABLE = new LinuxSecureStorageStatus();
    public static final /* enum */ LinuxSecureStorageStatus TOOL_MISSING = new LinuxSecureStorageStatus();
    public static final /* enum */ LinuxSecureStorageStatus USING_LOCAL_FALLBACK = new LinuxSecureStorageStatus();
    private static final /* synthetic */ LinuxSecureStorageStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private LinuxSecureStorageStatus() {
        void var2_2;
        void var1_1;
    }

    public static LinuxSecureStorageStatus[] values() {
        return (LinuxSecureStorageStatus[])$VALUES.clone();
    }

    public static LinuxSecureStorageStatus valueOf(String value) {
        String string2;
        return Enum.valueOf(LinuxSecureStorageStatus.class, string2);
    }

    private static EnumEntries<LinuxSecureStorageStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LinuxSecureStorageStatus[] $values() {
        LinuxSecureStorageStatus[] linuxSecureStorageStatusArray = new LinuxSecureStorageStatus[5];
        LinuxSecureStorageStatus[] linuxSecureStorageStatusArray2 = linuxSecureStorageStatusArray;
        linuxSecureStorageStatusArray[0] = NOT_APPLICABLE;
        linuxSecureStorageStatusArray2[1] = CHECKING;
        linuxSecureStorageStatusArray2[2] = KEYRING_AVAILABLE;
        linuxSecureStorageStatusArray2[3] = TOOL_MISSING;
        linuxSecureStorageStatusArray2[4] = USING_LOCAL_FALLBACK;
        return linuxSecureStorageStatusArray2;
    }

    static {
        LinuxSecureStorageStatus[] linuxSecureStorageStatusArray = new LinuxSecureStorageStatus[5];
        LinuxSecureStorageStatus[] linuxSecureStorageStatusArray2 = linuxSecureStorageStatusArray;
        linuxSecureStorageStatusArray[0] = NOT_APPLICABLE;
        linuxSecureStorageStatusArray2[1] = CHECKING;
        linuxSecureStorageStatusArray2[2] = KEYRING_AVAILABLE;
        linuxSecureStorageStatusArray2[3] = TOOL_MISSING;
        linuxSecureStorageStatusArray2[4] = USING_LOCAL_FALLBACK;
        $VALUES = linuxSecureStorageStatusArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])linuxSecureStorageStatusArray2);
    }
}

