/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingKind;", "", "<init>", "(Ljava/lang/String;I)V", "CHRISTMAS", "NEW_YEAR", "KawaiiAnimesKMP:composeApp"})
public final class ChristmasGreetingKind
extends Enum<ChristmasGreetingKind> {
    public static final /* enum */ ChristmasGreetingKind CHRISTMAS = new ChristmasGreetingKind();
    public static final /* enum */ ChristmasGreetingKind NEW_YEAR = new ChristmasGreetingKind();
    private static final /* synthetic */ ChristmasGreetingKind[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ChristmasGreetingKind() {
        void var2_2;
        void var1_1;
    }

    public static ChristmasGreetingKind[] values() {
        return (ChristmasGreetingKind[])$VALUES.clone();
    }

    public static ChristmasGreetingKind valueOf(String value) {
        String string2;
        return Enum.valueOf(ChristmasGreetingKind.class, string2);
    }

    private static EnumEntries<ChristmasGreetingKind> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ChristmasGreetingKind[] $values() {
        ChristmasGreetingKind[] christmasGreetingKindArray = new ChristmasGreetingKind[2];
        ChristmasGreetingKind[] christmasGreetingKindArray2 = christmasGreetingKindArray;
        christmasGreetingKindArray[0] = CHRISTMAS;
        christmasGreetingKindArray2[1] = NEW_YEAR;
        return christmasGreetingKindArray2;
    }

    static {
        ChristmasGreetingKind[] christmasGreetingKindArray = new ChristmasGreetingKind[2];
        ChristmasGreetingKind[] christmasGreetingKindArray2 = christmasGreetingKindArray;
        christmasGreetingKindArray[0] = CHRISTMAS;
        christmasGreetingKindArray2[1] = NEW_YEAR;
        $VALUES = christmasGreetingKindArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])christmasGreetingKindArray2);
    }
}

