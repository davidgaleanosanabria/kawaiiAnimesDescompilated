/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "", "<init>", "(Ljava/lang/String;I)V", "Connecting", "FetchingCatalog", "SavingAnimes", "SavingEpisodes", "SavingPlayers", "SyncingLists", "SyncingProgress", "Done", "KawaiiAnimesKMP:composeApp"})
public final class SyncStep
extends Enum<SyncStep> {
    public static final /* enum */ SyncStep Connecting = new SyncStep();
    public static final /* enum */ SyncStep FetchingCatalog = new SyncStep();
    public static final /* enum */ SyncStep SavingAnimes = new SyncStep();
    public static final /* enum */ SyncStep SavingEpisodes = new SyncStep();
    public static final /* enum */ SyncStep SavingPlayers = new SyncStep();
    public static final /* enum */ SyncStep SyncingLists = new SyncStep();
    public static final /* enum */ SyncStep SyncingProgress = new SyncStep();
    public static final /* enum */ SyncStep Done = new SyncStep();
    private static final /* synthetic */ SyncStep[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SyncStep() {
        void var2_2;
        void var1_1;
    }

    public static SyncStep[] values() {
        return (SyncStep[])$VALUES.clone();
    }

    public static SyncStep valueOf(String value) {
        String string2;
        return Enum.valueOf(SyncStep.class, string2);
    }

    private static EnumEntries<SyncStep> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SyncStep[] $values() {
        SyncStep[] syncStepArray = new SyncStep[8];
        SyncStep[] syncStepArray2 = syncStepArray;
        syncStepArray[0] = Connecting;
        syncStepArray2[1] = FetchingCatalog;
        syncStepArray2[2] = SavingAnimes;
        syncStepArray2[3] = SavingEpisodes;
        syncStepArray2[4] = SavingPlayers;
        syncStepArray2[5] = SyncingLists;
        syncStepArray2[6] = SyncingProgress;
        syncStepArray2[7] = Done;
        return syncStepArray2;
    }

    static {
        SyncStep[] syncStepArray = new SyncStep[8];
        SyncStep[] syncStepArray2 = syncStepArray;
        syncStepArray[0] = Connecting;
        syncStepArray2[1] = FetchingCatalog;
        syncStepArray2[2] = SavingAnimes;
        syncStepArray2[3] = SavingEpisodes;
        syncStepArray2[4] = SavingPlayers;
        syncStepArray2[5] = SyncingLists;
        syncStepArray2[6] = SyncingProgress;
        syncStepArray2[7] = Done;
        $VALUES = syncStepArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])syncStepArray2);
    }
}

