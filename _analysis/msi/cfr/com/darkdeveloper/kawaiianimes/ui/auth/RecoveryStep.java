/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL", "CODE", "SUCCESS", "KawaiiAnimesKMP:composeApp"})
public final class RecoveryStep
extends Enum<RecoveryStep> {
    public static final /* enum */ RecoveryStep EMAIL = new RecoveryStep();
    public static final /* enum */ RecoveryStep CODE = new RecoveryStep();
    public static final /* enum */ RecoveryStep SUCCESS = new RecoveryStep();
    private static final /* synthetic */ RecoveryStep[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private RecoveryStep() {
        void var2_2;
        void var1_1;
    }

    public static RecoveryStep[] values() {
        return (RecoveryStep[])$VALUES.clone();
    }

    public static RecoveryStep valueOf(String value) {
        String string2;
        return Enum.valueOf(RecoveryStep.class, string2);
    }

    private static EnumEntries<RecoveryStep> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ RecoveryStep[] $values() {
        RecoveryStep[] recoveryStepArray = new RecoveryStep[3];
        RecoveryStep[] recoveryStepArray2 = recoveryStepArray;
        recoveryStepArray[0] = EMAIL;
        recoveryStepArray2[1] = CODE;
        recoveryStepArray2[2] = SUCCESS;
        return recoveryStepArray2;
    }

    static {
        RecoveryStep[] recoveryStepArray = new RecoveryStep[3];
        RecoveryStep[] recoveryStepArray2 = recoveryStepArray;
        recoveryStepArray[0] = EMAIL;
        recoveryStepArray2[1] = CODE;
        recoveryStepArray2[2] = SUCCESS;
        $VALUES = recoveryStepArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])recoveryStepArray2);
    }
}

