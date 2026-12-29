/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreBadge;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Views", "Rating", "Episodes", "Metrics", "KawaiiAnimesKMP:composeApp"})
public final class ExploreBadge
extends Enum<ExploreBadge> {
    public static final /* enum */ ExploreBadge None = new ExploreBadge();
    public static final /* enum */ ExploreBadge Views = new ExploreBadge();
    public static final /* enum */ ExploreBadge Rating = new ExploreBadge();
    public static final /* enum */ ExploreBadge Episodes = new ExploreBadge();
    public static final /* enum */ ExploreBadge Metrics = new ExploreBadge();
    private static final /* synthetic */ ExploreBadge[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ExploreBadge() {
        void var2_2;
        void var1_1;
    }

    public static ExploreBadge[] values() {
        return (ExploreBadge[])$VALUES.clone();
    }

    public static ExploreBadge valueOf(String value) {
        String string2;
        return Enum.valueOf(ExploreBadge.class, string2);
    }

    private static EnumEntries<ExploreBadge> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ExploreBadge[] $values() {
        ExploreBadge[] exploreBadgeArray = new ExploreBadge[5];
        ExploreBadge[] exploreBadgeArray2 = exploreBadgeArray;
        exploreBadgeArray[0] = None;
        exploreBadgeArray2[1] = Views;
        exploreBadgeArray2[2] = Rating;
        exploreBadgeArray2[3] = Episodes;
        exploreBadgeArray2[4] = Metrics;
        return exploreBadgeArray2;
    }

    static {
        ExploreBadge[] exploreBadgeArray = new ExploreBadge[5];
        ExploreBadge[] exploreBadgeArray2 = exploreBadgeArray;
        exploreBadgeArray[0] = None;
        exploreBadgeArray2[1] = Views;
        exploreBadgeArray2[2] = Rating;
        exploreBadgeArray2[3] = Episodes;
        exploreBadgeArray2[4] = Metrics;
        $VALUES = exploreBadgeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])exploreBadgeArray2);
    }
}

