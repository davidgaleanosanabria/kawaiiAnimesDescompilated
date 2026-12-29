/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMove;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "Up", "Down", "Home", "End", "KawaiiAnimesKMP:composeApp"})
public final class SearchMove
extends Enum<SearchMove> {
    public static final /* enum */ SearchMove Left = new SearchMove();
    public static final /* enum */ SearchMove Right = new SearchMove();
    public static final /* enum */ SearchMove Up = new SearchMove();
    public static final /* enum */ SearchMove Down = new SearchMove();
    public static final /* enum */ SearchMove Home = new SearchMove();
    public static final /* enum */ SearchMove End = new SearchMove();
    private static final /* synthetic */ SearchMove[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SearchMove() {
        void var2_2;
        void var1_1;
    }

    public static SearchMove[] values() {
        return (SearchMove[])$VALUES.clone();
    }

    public static SearchMove valueOf(String value) {
        String string2;
        return Enum.valueOf(SearchMove.class, string2);
    }

    private static EnumEntries<SearchMove> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SearchMove[] $values() {
        SearchMove[] searchMoveArray = new SearchMove[6];
        SearchMove[] searchMoveArray2 = searchMoveArray;
        searchMoveArray[0] = Left;
        searchMoveArray2[1] = Right;
        searchMoveArray2[2] = Up;
        searchMoveArray2[3] = Down;
        searchMoveArray2[4] = Home;
        searchMoveArray2[5] = End;
        return searchMoveArray2;
    }

    static {
        SearchMove[] searchMoveArray = new SearchMove[6];
        SearchMove[] searchMoveArray2 = searchMoveArray;
        searchMoveArray[0] = Left;
        searchMoveArray2[1] = Right;
        searchMoveArray2[2] = Up;
        searchMoveArray2[3] = Down;
        searchMoveArray2[4] = Home;
        searchMoveArray2[5] = End;
        $VALUES = searchMoveArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])searchMoveArray2);
    }
}

