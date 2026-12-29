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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SectionKind;", "", "<init>", "(Ljava/lang/String;I)V", "Results", "History", "Popular", "KawaiiAnimesKMP:composeApp"})
public final class SectionKind
extends Enum<SectionKind> {
    public static final /* enum */ SectionKind Results = new SectionKind();
    public static final /* enum */ SectionKind History = new SectionKind();
    public static final /* enum */ SectionKind Popular = new SectionKind();
    private static final /* synthetic */ SectionKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private SectionKind() {
        void var2_2;
        void var1_1;
    }

    public static SectionKind[] values() {
        return (SectionKind[])$VALUES.clone();
    }

    public static SectionKind valueOf(String value) {
        String string2;
        return Enum.valueOf(SectionKind.class, string2);
    }

    private static EnumEntries<SectionKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SectionKind[] $values() {
        SectionKind[] sectionKindArray = new SectionKind[3];
        SectionKind[] sectionKindArray2 = sectionKindArray;
        sectionKindArray[0] = Results;
        sectionKindArray2[1] = History;
        sectionKindArray2[2] = Popular;
        return sectionKindArray2;
    }

    static {
        SectionKind[] sectionKindArray = new SectionKind[3];
        SectionKind[] sectionKindArray2 = sectionKindArray;
        sectionKindArray[0] = Results;
        sectionKindArray2[1] = History;
        sectionKindArray2[2] = Popular;
        $VALUES = sectionKindArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])sectionKindArray2);
    }
}

