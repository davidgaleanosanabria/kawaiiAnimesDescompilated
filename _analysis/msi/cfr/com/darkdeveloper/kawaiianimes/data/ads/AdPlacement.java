/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/AdPlacement;", "", "<init>", "(Ljava/lang/String;I)V", "EPISODE", "POINTS", "KawaiiAnimesKMP:composeApp"})
public final class AdPlacement
extends Enum<AdPlacement> {
    public static final /* enum */ AdPlacement EPISODE = new AdPlacement();
    public static final /* enum */ AdPlacement POINTS = new AdPlacement();
    private static final /* synthetic */ AdPlacement[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AdPlacement() {
        void var2_2;
        void var1_1;
    }

    public static AdPlacement[] values() {
        return (AdPlacement[])$VALUES.clone();
    }

    public static AdPlacement valueOf(String value) {
        String string2;
        return Enum.valueOf(AdPlacement.class, string2);
    }

    private static EnumEntries<AdPlacement> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AdPlacement[] $values() {
        AdPlacement[] adPlacementArray = new AdPlacement[2];
        AdPlacement[] adPlacementArray2 = adPlacementArray;
        adPlacementArray[0] = EPISODE;
        adPlacementArray2[1] = POINTS;
        return adPlacementArray2;
    }

    static {
        AdPlacement[] adPlacementArray = new AdPlacement[2];
        AdPlacement[] adPlacementArray2 = adPlacementArray;
        adPlacementArray[0] = EPISODE;
        adPlacementArray2[1] = POINTS;
        $VALUES = adPlacementArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])adPlacementArray2);
    }
}

