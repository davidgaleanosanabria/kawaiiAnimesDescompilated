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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "", "<init>", "(Ljava/lang/String;I)V", "Verified", "Decoy", "KawaiiAnimesKMP:composeApp"})
public final class CatalogStartupDecision
extends Enum<CatalogStartupDecision> {
    public static final /* enum */ CatalogStartupDecision Verified = new CatalogStartupDecision();
    private static /* enum */ CatalogStartupDecision Decoy = new CatalogStartupDecision();
    private static final /* synthetic */ CatalogStartupDecision[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private CatalogStartupDecision() {
        void var2_2;
        void var1_1;
    }

    public static CatalogStartupDecision[] values() {
        return (CatalogStartupDecision[])$VALUES.clone();
    }

    public static CatalogStartupDecision valueOf(String value) {
        String string2;
        return Enum.valueOf(CatalogStartupDecision.class, string2);
    }

    private static EnumEntries<CatalogStartupDecision> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ CatalogStartupDecision[] $values() {
        CatalogStartupDecision[] catalogStartupDecisionArray = new CatalogStartupDecision[2];
        CatalogStartupDecision[] catalogStartupDecisionArray2 = catalogStartupDecisionArray;
        catalogStartupDecisionArray[0] = Verified;
        catalogStartupDecisionArray2[1] = Decoy;
        return catalogStartupDecisionArray2;
    }

    static {
        CatalogStartupDecision[] catalogStartupDecisionArray = new CatalogStartupDecision[2];
        CatalogStartupDecision[] catalogStartupDecisionArray2 = catalogStartupDecisionArray;
        catalogStartupDecisionArray[0] = Verified;
        catalogStartupDecisionArray2[1] = Decoy;
        $VALUES = catalogStartupDecisionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])catalogStartupDecisionArray2);
    }
}

