/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/components/SortOrder;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "NEWEST", "OLDEST", "KawaiiAnimesKMP:composeApp"})
final class SortOrder
extends Enum<SortOrder> {
    private final String label;
    public static final /* enum */ SortOrder NEWEST = new SortOrder("M\u00e1s nuevos");
    public static final /* enum */ SortOrder OLDEST = new SortOrder("M\u00e1s antiguos");
    private static final /* synthetic */ SortOrder[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SortOrder(String label) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
    }

    public final String getLabel() {
        return this.label;
    }

    public static SortOrder[] values() {
        return (SortOrder[])$VALUES.clone();
    }

    public static SortOrder valueOf(String value) {
        String string2;
        return Enum.valueOf(SortOrder.class, string2);
    }

    public static EnumEntries<SortOrder> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SortOrder[] $values() {
        SortOrder[] sortOrderArray = new SortOrder[2];
        SortOrder[] sortOrderArray2 = sortOrderArray;
        sortOrderArray[0] = NEWEST;
        sortOrderArray2[1] = OLDEST;
        return sortOrderArray2;
    }

    static {
        SortOrder[] sortOrderArray = new SortOrder[2];
        SortOrder[] sortOrderArray2 = sortOrderArray;
        sortOrderArray[0] = NEWEST;
        sortOrderArray2[1] = OLDEST;
        $VALUES = sortOrderArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])sortOrderArray2);
    }
}

