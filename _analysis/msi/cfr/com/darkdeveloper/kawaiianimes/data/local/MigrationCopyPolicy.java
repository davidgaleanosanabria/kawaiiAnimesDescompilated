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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/MigrationCopyPolicy;", "", "<init>", "(Ljava/lang/String;I)V", "REQUIRED", "IF_PRESENT", "DO_NOT_COPY", "KawaiiAnimesKMP:composeApp"})
public final class MigrationCopyPolicy
extends Enum<MigrationCopyPolicy> {
    public static final /* enum */ MigrationCopyPolicy REQUIRED = new MigrationCopyPolicy();
    public static final /* enum */ MigrationCopyPolicy IF_PRESENT = new MigrationCopyPolicy();
    public static final /* enum */ MigrationCopyPolicy DO_NOT_COPY = new MigrationCopyPolicy();
    private static final /* synthetic */ MigrationCopyPolicy[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private MigrationCopyPolicy() {
        void var2_2;
        void var1_1;
    }

    public static MigrationCopyPolicy[] values() {
        return (MigrationCopyPolicy[])$VALUES.clone();
    }

    public static MigrationCopyPolicy valueOf(String value) {
        String string2;
        return Enum.valueOf(MigrationCopyPolicy.class, string2);
    }

    private static EnumEntries<MigrationCopyPolicy> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ MigrationCopyPolicy[] $values() {
        MigrationCopyPolicy[] migrationCopyPolicyArray = new MigrationCopyPolicy[3];
        MigrationCopyPolicy[] migrationCopyPolicyArray2 = migrationCopyPolicyArray;
        migrationCopyPolicyArray[0] = REQUIRED;
        migrationCopyPolicyArray2[1] = IF_PRESENT;
        migrationCopyPolicyArray2[2] = DO_NOT_COPY;
        return migrationCopyPolicyArray2;
    }

    static {
        MigrationCopyPolicy[] migrationCopyPolicyArray = new MigrationCopyPolicy[3];
        MigrationCopyPolicy[] migrationCopyPolicyArray2 = migrationCopyPolicyArray;
        migrationCopyPolicyArray[0] = REQUIRED;
        migrationCopyPolicyArray2[1] = IF_PRESENT;
        migrationCopyPolicyArray2[2] = DO_NOT_COPY;
        $VALUES = migrationCopyPolicyArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])migrationCopyPolicyArray2);
    }
}

