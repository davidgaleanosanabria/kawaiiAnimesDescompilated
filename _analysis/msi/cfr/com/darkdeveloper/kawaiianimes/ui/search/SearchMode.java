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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchMode;", "", "<init>", "(Ljava/lang/String;I)V", "Results", "Home", "Empty", "KawaiiAnimesKMP:composeApp"})
public final class SearchMode
extends Enum<SearchMode> {
    public static final /* enum */ SearchMode Results = new SearchMode();
    public static final /* enum */ SearchMode Home = new SearchMode();
    public static final /* enum */ SearchMode Empty = new SearchMode();
    private static final /* synthetic */ SearchMode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SearchMode() {
        void var2_2;
        void var1_1;
    }

    public static SearchMode[] values() {
        return (SearchMode[])$VALUES.clone();
    }

    public static SearchMode valueOf(String value) {
        String string2;
        return Enum.valueOf(SearchMode.class, string2);
    }

    private static EnumEntries<SearchMode> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SearchMode[] $values() {
        SearchMode[] searchModeArray = new SearchMode[3];
        SearchMode[] searchModeArray2 = searchModeArray;
        searchModeArray[0] = Results;
        searchModeArray2[1] = Home;
        searchModeArray2[2] = Empty;
        return searchModeArray2;
    }

    static {
        SearchMode[] searchModeArray = new SearchMode[3];
        SearchMode[] searchModeArray2 = searchModeArray;
        searchModeArray[0] = Results;
        searchModeArray2[1] = Home;
        searchModeArray2[2] = Empty;
        $VALUES = searchModeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])searchModeArray2);
    }
}

