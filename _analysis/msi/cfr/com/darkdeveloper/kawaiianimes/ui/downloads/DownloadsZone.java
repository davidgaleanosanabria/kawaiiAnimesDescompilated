/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsZone;", "", "<init>", "(Ljava/lang/String;I)V", "Filters", "List", "KawaiiAnimesKMP:composeApp"})
public final class DownloadsZone
extends Enum<DownloadsZone> {
    public static final /* enum */ DownloadsZone Filters = new DownloadsZone();
    public static final /* enum */ DownloadsZone List = new DownloadsZone();
    private static final /* synthetic */ DownloadsZone[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private DownloadsZone() {
        void var2_2;
        void var1_1;
    }

    public static DownloadsZone[] values() {
        return (DownloadsZone[])$VALUES.clone();
    }

    public static DownloadsZone valueOf(String value) {
        String string2;
        return Enum.valueOf(DownloadsZone.class, string2);
    }

    private static EnumEntries<DownloadsZone> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DownloadsZone[] $values() {
        DownloadsZone[] downloadsZoneArray = new DownloadsZone[2];
        DownloadsZone[] downloadsZoneArray2 = downloadsZoneArray;
        downloadsZoneArray[0] = Filters;
        downloadsZoneArray2[1] = List;
        return downloadsZoneArray2;
    }

    static {
        DownloadsZone[] downloadsZoneArray = new DownloadsZone[2];
        DownloadsZone[] downloadsZoneArray2 = downloadsZoneArray;
        downloadsZoneArray[0] = Filters;
        downloadsZoneArray2[1] = List;
        $VALUES = downloadsZoneArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])downloadsZoneArray2);
    }
}

