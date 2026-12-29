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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKING_CONNECTION", "PREPARING", "LOADING", "READY", "OPENING", "SHOWING", "KawaiiAnimesKMP:composeApp"})
public final class AdLoadStage
extends Enum<AdLoadStage> {
    public static final /* enum */ AdLoadStage CHECKING_CONNECTION = new AdLoadStage();
    public static final /* enum */ AdLoadStage PREPARING = new AdLoadStage();
    public static final /* enum */ AdLoadStage LOADING = new AdLoadStage();
    public static final /* enum */ AdLoadStage READY = new AdLoadStage();
    public static final /* enum */ AdLoadStage OPENING = new AdLoadStage();
    public static final /* enum */ AdLoadStage SHOWING = new AdLoadStage();
    private static final /* synthetic */ AdLoadStage[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AdLoadStage() {
        void var2_2;
        void var1_1;
    }

    public static AdLoadStage[] values() {
        return (AdLoadStage[])$VALUES.clone();
    }

    public static AdLoadStage valueOf(String value) {
        String string2;
        return Enum.valueOf(AdLoadStage.class, string2);
    }

    private static EnumEntries<AdLoadStage> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AdLoadStage[] $values() {
        AdLoadStage[] adLoadStageArray = new AdLoadStage[6];
        AdLoadStage[] adLoadStageArray2 = adLoadStageArray;
        adLoadStageArray[0] = CHECKING_CONNECTION;
        adLoadStageArray2[1] = PREPARING;
        adLoadStageArray2[2] = LOADING;
        adLoadStageArray2[3] = READY;
        adLoadStageArray2[4] = OPENING;
        adLoadStageArray2[5] = SHOWING;
        return adLoadStageArray2;
    }

    static {
        AdLoadStage[] adLoadStageArray = new AdLoadStage[6];
        AdLoadStage[] adLoadStageArray2 = adLoadStageArray;
        adLoadStageArray[0] = CHECKING_CONNECTION;
        adLoadStageArray2[1] = PREPARING;
        adLoadStageArray2[2] = LOADING;
        adLoadStageArray2[3] = READY;
        adLoadStageArray2[4] = OPENING;
        adLoadStageArray2[5] = SHOWING;
        $VALUES = adLoadStageArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])adLoadStageArray2);
    }
}

