/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/RestoredRowsPolicy;", "", "<init>", "(Ljava/lang/String;I)V", "SOURCE_ROWS_MUST_EXIST", "NOT_APPLICABLE", "KawaiiAnimesKMP:composeApp"})
public final class RestoredRowsPolicy
extends Enum<RestoredRowsPolicy> {
    public static final /* enum */ RestoredRowsPolicy SOURCE_ROWS_MUST_EXIST = new RestoredRowsPolicy();
    public static final /* enum */ RestoredRowsPolicy NOT_APPLICABLE = new RestoredRowsPolicy();
    private static final /* synthetic */ RestoredRowsPolicy[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private RestoredRowsPolicy() {
        void var2_2;
        void var1_1;
    }

    public static RestoredRowsPolicy[] values() {
        return (RestoredRowsPolicy[])$VALUES.clone();
    }

    public static RestoredRowsPolicy valueOf(String value) {
        String string2;
        return Enum.valueOf(RestoredRowsPolicy.class, string2);
    }

    private static EnumEntries<RestoredRowsPolicy> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ RestoredRowsPolicy[] $values() {
        RestoredRowsPolicy[] restoredRowsPolicyArray = new RestoredRowsPolicy[2];
        RestoredRowsPolicy[] restoredRowsPolicyArray2 = restoredRowsPolicyArray;
        restoredRowsPolicyArray[0] = SOURCE_ROWS_MUST_EXIST;
        restoredRowsPolicyArray2[1] = NOT_APPLICABLE;
        return restoredRowsPolicyArray2;
    }

    static {
        RestoredRowsPolicy[] restoredRowsPolicyArray = new RestoredRowsPolicy[2];
        RestoredRowsPolicy[] restoredRowsPolicyArray2 = restoredRowsPolicyArray;
        restoredRowsPolicyArray[0] = SOURCE_ROWS_MUST_EXIST;
        restoredRowsPolicyArray2[1] = NOT_APPLICABLE;
        $VALUES = restoredRowsPolicyArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])restoredRowsPolicyArray2);
    }
}

