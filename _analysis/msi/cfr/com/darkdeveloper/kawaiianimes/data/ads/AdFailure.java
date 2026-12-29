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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/AdFailure;", "", "<init>", "(Ljava/lang/String;I)V", "LOAD", "SHOW", "SKIPPED", "BUSY", "KawaiiAnimesKMP:composeApp"})
public final class AdFailure
extends Enum<AdFailure> {
    public static final /* enum */ AdFailure LOAD = new AdFailure();
    public static final /* enum */ AdFailure SHOW = new AdFailure();
    public static final /* enum */ AdFailure SKIPPED = new AdFailure();
    private static /* enum */ AdFailure BUSY = new AdFailure();
    private static final /* synthetic */ AdFailure[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AdFailure() {
        void var2_2;
        void var1_1;
    }

    public static AdFailure[] values() {
        return (AdFailure[])$VALUES.clone();
    }

    public static AdFailure valueOf(String value) {
        String string2;
        return Enum.valueOf(AdFailure.class, string2);
    }

    private static EnumEntries<AdFailure> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AdFailure[] $values() {
        AdFailure[] adFailureArray = new AdFailure[4];
        AdFailure[] adFailureArray2 = adFailureArray;
        adFailureArray[0] = LOAD;
        adFailureArray2[1] = SHOW;
        adFailureArray2[2] = SKIPPED;
        adFailureArray2[3] = BUSY;
        return adFailureArray2;
    }

    static {
        AdFailure[] adFailureArray = new AdFailure[4];
        AdFailure[] adFailureArray2 = adFailureArray;
        adFailureArray[0] = LOAD;
        adFailureArray2[1] = SHOW;
        adFailureArray2[2] = SKIPPED;
        adFailureArray2[3] = BUSY;
        $VALUES = adFailureArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])adFailureArray2);
    }
}

