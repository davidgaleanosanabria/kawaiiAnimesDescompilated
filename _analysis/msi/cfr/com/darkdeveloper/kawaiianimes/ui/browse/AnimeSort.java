/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeSort;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "NameAsc", "NameDesc", "Recent", "Oldest", "Views", "FewestViews", "Rating", "LowestRating", "Episodes", "FewestEpisodes", "Added", "ListAdded", "KawaiiAnimesKMP:composeApp"})
public final class AnimeSort
extends Enum<AnimeSort> {
    private final String label;
    public static final /* enum */ AnimeSort NameAsc = new AnimeSort("A\u2013Z");
    public static final /* enum */ AnimeSort NameDesc = new AnimeSort("Z\u2013A");
    public static final /* enum */ AnimeSort Recent = new AnimeSort("M\u00e1s recientes");
    public static final /* enum */ AnimeSort Oldest = new AnimeSort("M\u00e1s antiguos");
    public static final /* enum */ AnimeSort Views = new AnimeSort("M\u00e1s vistos");
    public static final /* enum */ AnimeSort FewestViews = new AnimeSort("Menos vistos");
    public static final /* enum */ AnimeSort Rating = new AnimeSort("Mejor valorados");
    public static final /* enum */ AnimeSort LowestRating = new AnimeSort("Peor valorados");
    public static final /* enum */ AnimeSort Episodes = new AnimeSort("M\u00e1s episodios");
    public static final /* enum */ AnimeSort FewestEpisodes = new AnimeSort("Menos episodios");
    public static final /* enum */ AnimeSort Added = new AnimeSort("A\u00f1adidos recientemente");
    public static final /* enum */ AnimeSort ListAdded = new AnimeSort("A\u00f1adidos a la lista");
    private static final /* synthetic */ AnimeSort[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AnimeSort(String label) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
    }

    public final String getLabel() {
        return this.label;
    }

    public static AnimeSort[] values() {
        return (AnimeSort[])$VALUES.clone();
    }

    public static AnimeSort valueOf(String value) {
        String string2;
        return Enum.valueOf(AnimeSort.class, string2);
    }

    public static EnumEntries<AnimeSort> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeSort[] $values() {
        AnimeSort[] animeSortArray = new AnimeSort[12];
        AnimeSort[] animeSortArray2 = animeSortArray;
        animeSortArray[0] = NameAsc;
        animeSortArray2[1] = NameDesc;
        animeSortArray2[2] = Recent;
        animeSortArray2[3] = Oldest;
        animeSortArray2[4] = Views;
        animeSortArray2[5] = FewestViews;
        animeSortArray2[6] = Rating;
        animeSortArray2[7] = LowestRating;
        animeSortArray2[8] = Episodes;
        animeSortArray2[9] = FewestEpisodes;
        animeSortArray2[10] = Added;
        animeSortArray2[11] = ListAdded;
        return animeSortArray2;
    }

    static {
        AnimeSort[] animeSortArray = new AnimeSort[12];
        AnimeSort[] animeSortArray2 = animeSortArray;
        animeSortArray[0] = NameAsc;
        animeSortArray2[1] = NameDesc;
        animeSortArray2[2] = Recent;
        animeSortArray2[3] = Oldest;
        animeSortArray2[4] = Views;
        animeSortArray2[5] = FewestViews;
        animeSortArray2[6] = Rating;
        animeSortArray2[7] = LowestRating;
        animeSortArray2[8] = Episodes;
        animeSortArray2[9] = FewestEpisodes;
        animeSortArray2[10] = Added;
        animeSortArray2[11] = ListAdded;
        $VALUES = animeSortArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])animeSortArray2);
    }
}

