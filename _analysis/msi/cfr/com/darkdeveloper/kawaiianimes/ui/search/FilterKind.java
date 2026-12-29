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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "", "label", "", "multi", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getMulti", "()Z", "Type", "Status", "Year", "Language", "Genre", "KawaiiAnimesKMP:composeApp"})
public final class FilterKind
extends Enum<FilterKind> {
    private final String label;
    private final boolean multi;
    public static final /* enum */ FilterKind Type = new FilterKind("Tipo", false);
    public static final /* enum */ FilterKind Status = new FilterKind("Estado", false);
    public static final /* enum */ FilterKind Year = new FilterKind("A\u00f1o", false);
    public static final /* enum */ FilterKind Language = new FilterKind("Idioma", true);
    public static final /* enum */ FilterKind Genre = new FilterKind("G\u00e9neros", true);
    private static final /* synthetic */ FilterKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private FilterKind(String label, boolean multi) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
        this.multi = multi;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public static FilterKind[] values() {
        return (FilterKind[])$VALUES.clone();
    }

    public static FilterKind valueOf(String value) {
        String string2;
        return Enum.valueOf(FilterKind.class, string2);
    }

    public static EnumEntries<FilterKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ FilterKind[] $values() {
        FilterKind[] filterKindArray = new FilterKind[5];
        FilterKind[] filterKindArray2 = filterKindArray;
        filterKindArray[0] = Type;
        filterKindArray2[1] = Status;
        filterKindArray2[2] = Year;
        filterKindArray2[3] = Language;
        filterKindArray2[4] = Genre;
        return filterKindArray2;
    }

    static {
        FilterKind[] filterKindArray = new FilterKind[5];
        FilterKind[] filterKindArray2 = filterKindArray;
        filterKindArray[0] = Type;
        filterKindArray2[1] = Status;
        filterKindArray2[2] = Year;
        filterKindArray2[3] = Language;
        filterKindArray2[4] = Genre;
        $VALUES = filterKindArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])filterKindArray2);
    }
}

