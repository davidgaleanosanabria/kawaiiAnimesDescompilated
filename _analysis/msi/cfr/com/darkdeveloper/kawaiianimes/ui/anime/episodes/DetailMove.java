/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailMove;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "Up", "Down", "KawaiiAnimesKMP:composeApp"})
public final class DetailMove
extends Enum<DetailMove> {
    public static final /* enum */ DetailMove Left = new DetailMove();
    public static final /* enum */ DetailMove Right = new DetailMove();
    public static final /* enum */ DetailMove Up = new DetailMove();
    public static final /* enum */ DetailMove Down = new DetailMove();
    private static final /* synthetic */ DetailMove[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private DetailMove() {
        void var2_2;
        void var1_1;
    }

    public static DetailMove[] values() {
        return (DetailMove[])$VALUES.clone();
    }

    public static DetailMove valueOf(String value) {
        String string2;
        return Enum.valueOf(DetailMove.class, string2);
    }

    private static EnumEntries<DetailMove> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DetailMove[] $values() {
        DetailMove[] detailMoveArray = new DetailMove[4];
        DetailMove[] detailMoveArray2 = detailMoveArray;
        detailMoveArray[0] = Left;
        detailMoveArray2[1] = Right;
        detailMoveArray2[2] = Up;
        detailMoveArray2[3] = Down;
        return detailMoveArray2;
    }

    static {
        DetailMove[] detailMoveArray = new DetailMove[4];
        DetailMove[] detailMoveArray2 = detailMoveArray;
        detailMoveArray[0] = Left;
        detailMoveArray2[1] = Right;
        detailMoveArray2[2] = Up;
        detailMoveArray2[3] = Down;
        $VALUES = detailMoveArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])detailMoveArray2);
    }
}

