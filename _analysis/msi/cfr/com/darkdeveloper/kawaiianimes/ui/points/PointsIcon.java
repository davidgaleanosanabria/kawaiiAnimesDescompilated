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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsIcon;", "", "<init>", "(Ljava/lang/String;I)V", "Phone", "Desktop", "Premium", "Sync", "Earn", "KawaiiAnimesKMP:composeApp"})
public final class PointsIcon
extends Enum<PointsIcon> {
    public static final /* enum */ PointsIcon Phone = new PointsIcon();
    public static final /* enum */ PointsIcon Desktop = new PointsIcon();
    public static final /* enum */ PointsIcon Premium = new PointsIcon();
    public static final /* enum */ PointsIcon Sync = new PointsIcon();
    public static final /* enum */ PointsIcon Earn = new PointsIcon();
    private static final /* synthetic */ PointsIcon[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private PointsIcon() {
        void var2_2;
        void var1_1;
    }

    public static PointsIcon[] values() {
        return (PointsIcon[])$VALUES.clone();
    }

    public static PointsIcon valueOf(String value) {
        String string2;
        return Enum.valueOf(PointsIcon.class, string2);
    }

    private static EnumEntries<PointsIcon> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ PointsIcon[] $values() {
        PointsIcon[] pointsIconArray = new PointsIcon[5];
        PointsIcon[] pointsIconArray2 = pointsIconArray;
        pointsIconArray[0] = Phone;
        pointsIconArray2[1] = Desktop;
        pointsIconArray2[2] = Premium;
        pointsIconArray2[3] = Sync;
        pointsIconArray2[4] = Earn;
        return pointsIconArray2;
    }

    static {
        PointsIcon[] pointsIconArray = new PointsIcon[5];
        PointsIcon[] pointsIconArray2 = pointsIconArray;
        pointsIconArray[0] = Phone;
        pointsIconArray2[1] = Desktop;
        pointsIconArray2[2] = Premium;
        pointsIconArray2[3] = Sync;
        pointsIconArray2[4] = Earn;
        $VALUES = pointsIconArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])pointsIconArray2);
    }
}

