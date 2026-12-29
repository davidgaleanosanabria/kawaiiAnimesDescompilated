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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchZone;", "", "<init>", "(Ljava/lang/String;I)V", "Field", "Filters", "Results", "KawaiiAnimesKMP:composeApp"})
public final class SearchZone
extends Enum<SearchZone> {
    public static final /* enum */ SearchZone Field = new SearchZone();
    public static final /* enum */ SearchZone Filters = new SearchZone();
    public static final /* enum */ SearchZone Results = new SearchZone();
    private static final /* synthetic */ SearchZone[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SearchZone() {
        void var2_2;
        void var1_1;
    }

    public static SearchZone[] values() {
        return (SearchZone[])$VALUES.clone();
    }

    public static SearchZone valueOf(String value) {
        String string2;
        return Enum.valueOf(SearchZone.class, string2);
    }

    private static EnumEntries<SearchZone> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SearchZone[] $values() {
        SearchZone[] searchZoneArray = new SearchZone[3];
        SearchZone[] searchZoneArray2 = searchZoneArray;
        searchZoneArray[0] = Field;
        searchZoneArray2[1] = Filters;
        searchZoneArray2[2] = Results;
        return searchZoneArray2;
    }

    static {
        SearchZone[] searchZoneArray = new SearchZone[3];
        SearchZone[] searchZoneArray2 = searchZoneArray;
        searchZoneArray[0] = Field;
        searchZoneArray2[1] = Filters;
        searchZoneArray2[2] = Results;
        $VALUES = searchZoneArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])searchZoneArray2);
    }
}

