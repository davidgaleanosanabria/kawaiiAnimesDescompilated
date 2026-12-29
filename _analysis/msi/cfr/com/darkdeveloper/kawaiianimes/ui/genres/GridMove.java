/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GridMove;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "Up", "Down", "Home", "End", "KawaiiAnimesKMP:composeApp"})
public final class GridMove
extends Enum<GridMove> {
    public static final /* enum */ GridMove Left = new GridMove();
    public static final /* enum */ GridMove Right = new GridMove();
    public static final /* enum */ GridMove Up = new GridMove();
    public static final /* enum */ GridMove Down = new GridMove();
    public static final /* enum */ GridMove Home = new GridMove();
    public static final /* enum */ GridMove End = new GridMove();
    private static final /* synthetic */ GridMove[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private GridMove() {
        void var2_2;
        void var1_1;
    }

    public static GridMove[] values() {
        return (GridMove[])$VALUES.clone();
    }

    public static GridMove valueOf(String value) {
        String string2;
        return Enum.valueOf(GridMove.class, string2);
    }

    private static EnumEntries<GridMove> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ GridMove[] $values() {
        GridMove[] gridMoveArray = new GridMove[6];
        GridMove[] gridMoveArray2 = gridMoveArray;
        gridMoveArray[0] = Left;
        gridMoveArray2[1] = Right;
        gridMoveArray2[2] = Up;
        gridMoveArray2[3] = Down;
        gridMoveArray2[4] = Home;
        gridMoveArray2[5] = End;
        return gridMoveArray2;
    }

    static {
        GridMove[] gridMoveArray = new GridMove[6];
        GridMove[] gridMoveArray2 = gridMoveArray;
        gridMoveArray[0] = Left;
        gridMoveArray2[1] = Right;
        gridMoveArray2[2] = Up;
        gridMoveArray2[3] = Down;
        gridMoveArray2[4] = Home;
        gridMoveArray2[5] = End;
        $VALUES = gridMoveArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])gridMoveArray2);
    }
}

