/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "", "<init>", "(Ljava/lang/String;I)V", "SpendPoint", "OpenPoints", "Dismiss", "KawaiiAnimesKMP:composeApp"})
public final class UnlockAction
extends Enum<UnlockAction> {
    public static final /* enum */ UnlockAction SpendPoint = new UnlockAction();
    public static final /* enum */ UnlockAction OpenPoints = new UnlockAction();
    public static final /* enum */ UnlockAction Dismiss = new UnlockAction();
    private static final /* synthetic */ UnlockAction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private UnlockAction() {
        void var2_2;
        void var1_1;
    }

    public static UnlockAction[] values() {
        return (UnlockAction[])$VALUES.clone();
    }

    public static UnlockAction valueOf(String value) {
        String string2;
        return Enum.valueOf(UnlockAction.class, string2);
    }

    private static EnumEntries<UnlockAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ UnlockAction[] $values() {
        UnlockAction[] unlockActionArray = new UnlockAction[3];
        UnlockAction[] unlockActionArray2 = unlockActionArray;
        unlockActionArray[0] = SpendPoint;
        unlockActionArray2[1] = OpenPoints;
        unlockActionArray2[2] = Dismiss;
        return unlockActionArray2;
    }

    static {
        UnlockAction[] unlockActionArray = new UnlockAction[3];
        UnlockAction[] unlockActionArray2 = unlockActionArray;
        unlockActionArray[0] = SpendPoint;
        unlockActionArray2[1] = OpenPoints;
        unlockActionArray2[2] = Dismiss;
        $VALUES = unlockActionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])unlockActionArray2);
    }
}

