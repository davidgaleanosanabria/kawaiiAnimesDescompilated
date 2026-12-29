/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsAdProblem;", "", "<init>", "(Ljava/lang/String;I)V", "NO_INTERNET", "CONNECTION_BLOCKED", "LOAD_FAILED", "KawaiiAnimesKMP:composeApp"})
public final class PointsAdProblem
extends Enum<PointsAdProblem> {
    public static final /* enum */ PointsAdProblem NO_INTERNET = new PointsAdProblem();
    public static final /* enum */ PointsAdProblem CONNECTION_BLOCKED = new PointsAdProblem();
    public static final /* enum */ PointsAdProblem LOAD_FAILED = new PointsAdProblem();
    private static final /* synthetic */ PointsAdProblem[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private PointsAdProblem() {
        void var2_2;
        void var1_1;
    }

    public static PointsAdProblem[] values() {
        return (PointsAdProblem[])$VALUES.clone();
    }

    public static PointsAdProblem valueOf(String value) {
        String string2;
        return Enum.valueOf(PointsAdProblem.class, string2);
    }

    private static EnumEntries<PointsAdProblem> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ PointsAdProblem[] $values() {
        PointsAdProblem[] pointsAdProblemArray = new PointsAdProblem[3];
        PointsAdProblem[] pointsAdProblemArray2 = pointsAdProblemArray;
        pointsAdProblemArray[0] = NO_INTERNET;
        pointsAdProblemArray2[1] = CONNECTION_BLOCKED;
        pointsAdProblemArray2[2] = LOAD_FAILED;
        return pointsAdProblemArray2;
    }

    static {
        PointsAdProblem[] pointsAdProblemArray = new PointsAdProblem[3];
        PointsAdProblem[] pointsAdProblemArray2 = pointsAdProblemArray;
        pointsAdProblemArray[0] = NO_INTERNET;
        pointsAdProblemArray2[1] = CONNECTION_BLOCKED;
        pointsAdProblemArray2[2] = LOAD_FAILED;
        $VALUES = pointsAdProblemArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])pointsAdProblemArray2);
    }
}

