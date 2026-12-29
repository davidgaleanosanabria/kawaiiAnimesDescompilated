/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/cast/ChromecastDiscoveryStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZING", "READY", "UNAVAILABLE", "KawaiiAnimesKMP:composeApp"})
public final class ChromecastDiscoveryStatus
extends Enum<ChromecastDiscoveryStatus> {
    public static final /* enum */ ChromecastDiscoveryStatus IDLE = new ChromecastDiscoveryStatus();
    public static final /* enum */ ChromecastDiscoveryStatus INITIALIZING = new ChromecastDiscoveryStatus();
    private static /* enum */ ChromecastDiscoveryStatus READY = new ChromecastDiscoveryStatus();
    public static final /* enum */ ChromecastDiscoveryStatus UNAVAILABLE = new ChromecastDiscoveryStatus();
    private static final /* synthetic */ ChromecastDiscoveryStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ChromecastDiscoveryStatus() {
        void var2_2;
        void var1_1;
    }

    public static ChromecastDiscoveryStatus[] values() {
        return (ChromecastDiscoveryStatus[])$VALUES.clone();
    }

    public static ChromecastDiscoveryStatus valueOf(String value) {
        String string2;
        return Enum.valueOf(ChromecastDiscoveryStatus.class, string2);
    }

    private static EnumEntries<ChromecastDiscoveryStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ChromecastDiscoveryStatus[] $values() {
        ChromecastDiscoveryStatus[] chromecastDiscoveryStatusArray = new ChromecastDiscoveryStatus[4];
        ChromecastDiscoveryStatus[] chromecastDiscoveryStatusArray2 = chromecastDiscoveryStatusArray;
        chromecastDiscoveryStatusArray[0] = IDLE;
        chromecastDiscoveryStatusArray2[1] = INITIALIZING;
        chromecastDiscoveryStatusArray2[2] = READY;
        chromecastDiscoveryStatusArray2[3] = UNAVAILABLE;
        return chromecastDiscoveryStatusArray2;
    }

    static {
        ChromecastDiscoveryStatus[] chromecastDiscoveryStatusArray = new ChromecastDiscoveryStatus[4];
        ChromecastDiscoveryStatus[] chromecastDiscoveryStatusArray2 = chromecastDiscoveryStatusArray;
        chromecastDiscoveryStatusArray[0] = IDLE;
        chromecastDiscoveryStatusArray2[1] = INITIALIZING;
        chromecastDiscoveryStatusArray2[2] = READY;
        chromecastDiscoveryStatusArray2[3] = UNAVAILABLE;
        $VALUES = chromecastDiscoveryStatusArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])chromecastDiscoveryStatusArray2);
    }
}

