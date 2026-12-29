/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/SortOption;", "", "<init>", "(Ljava/lang/String;I)V", "NAME_ASC", "NAME_DESC", "RECENT_FIRST", "OLDEST_FIRST", "RATING_DESC", "RATING_ASC", "VIEWS_DESC", "VIEWS_ASC", "EPISODES_DESC", "EPISODES_ASC", "KawaiiAnimesKMP:composeApp"})
public final class SortOption
extends Enum<SortOption> {
    public static final /* enum */ SortOption NAME_ASC = new SortOption();
    public static final /* enum */ SortOption NAME_DESC = new SortOption();
    public static final /* enum */ SortOption RECENT_FIRST = new SortOption();
    public static final /* enum */ SortOption OLDEST_FIRST = new SortOption();
    public static final /* enum */ SortOption RATING_DESC = new SortOption();
    public static final /* enum */ SortOption RATING_ASC = new SortOption();
    public static final /* enum */ SortOption VIEWS_DESC = new SortOption();
    public static final /* enum */ SortOption VIEWS_ASC = new SortOption();
    public static final /* enum */ SortOption EPISODES_DESC = new SortOption();
    public static final /* enum */ SortOption EPISODES_ASC = new SortOption();
    private static final /* synthetic */ SortOption[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SortOption() {
        void var2_2;
        void var1_1;
    }

    public static SortOption[] values() {
        return (SortOption[])$VALUES.clone();
    }

    public static SortOption valueOf(String value) {
        String string2;
        return Enum.valueOf(SortOption.class, string2);
    }

    public static EnumEntries<SortOption> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SortOption[] $values() {
        SortOption[] sortOptionArray = new SortOption[10];
        SortOption[] sortOptionArray2 = sortOptionArray;
        sortOptionArray[0] = NAME_ASC;
        sortOptionArray2[1] = NAME_DESC;
        sortOptionArray2[2] = RECENT_FIRST;
        sortOptionArray2[3] = OLDEST_FIRST;
        sortOptionArray2[4] = RATING_DESC;
        sortOptionArray2[5] = RATING_ASC;
        sortOptionArray2[6] = VIEWS_DESC;
        sortOptionArray2[7] = VIEWS_ASC;
        sortOptionArray2[8] = EPISODES_DESC;
        sortOptionArray2[9] = EPISODES_ASC;
        return sortOptionArray2;
    }

    static {
        SortOption[] sortOptionArray = new SortOption[10];
        SortOption[] sortOptionArray2 = sortOptionArray;
        sortOptionArray[0] = NAME_ASC;
        sortOptionArray2[1] = NAME_DESC;
        sortOptionArray2[2] = RECENT_FIRST;
        sortOptionArray2[3] = OLDEST_FIRST;
        sortOptionArray2[4] = RATING_DESC;
        sortOptionArray2[5] = RATING_ASC;
        sortOptionArray2[6] = VIEWS_DESC;
        sortOptionArray2[7] = VIEWS_ASC;
        sortOptionArray2[8] = EPISODES_DESC;
        sortOptionArray2[9] = EPISODES_ASC;
        $VALUES = sortOptionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])sortOptionArray2);
    }
}

