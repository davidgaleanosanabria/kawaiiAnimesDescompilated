/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/StrengthLevel;", "", "label", "", "filled", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getFilled", "()I", "Empty", "Weak", "Fair", "Good", "Strong", "KawaiiAnimesKMP:composeApp"})
public final class StrengthLevel
extends Enum<StrengthLevel> {
    private final String label;
    private final int filled;
    public static final /* enum */ StrengthLevel Empty = new StrengthLevel("", 0);
    public static final /* enum */ StrengthLevel Weak = new StrengthLevel("D\u00e9bil", 1);
    public static final /* enum */ StrengthLevel Fair = new StrengthLevel("Aceptable", 2);
    public static final /* enum */ StrengthLevel Good = new StrengthLevel("Buena", 3);
    public static final /* enum */ StrengthLevel Strong = new StrengthLevel("Excelente", 4);
    private static final /* synthetic */ StrengthLevel[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private StrengthLevel(String label, int filled) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
        this.filled = filled;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getFilled() {
        return this.filled;
    }

    public static StrengthLevel[] values() {
        return (StrengthLevel[])$VALUES.clone();
    }

    public static StrengthLevel valueOf(String value) {
        String string2;
        return Enum.valueOf(StrengthLevel.class, string2);
    }

    private static EnumEntries<StrengthLevel> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StrengthLevel[] $values() {
        StrengthLevel[] strengthLevelArray = new StrengthLevel[5];
        StrengthLevel[] strengthLevelArray2 = strengthLevelArray;
        strengthLevelArray[0] = Empty;
        strengthLevelArray2[1] = Weak;
        strengthLevelArray2[2] = Fair;
        strengthLevelArray2[3] = Good;
        strengthLevelArray2[4] = Strong;
        return strengthLevelArray2;
    }

    static {
        StrengthLevel[] strengthLevelArray = new StrengthLevel[5];
        StrengthLevel[] strengthLevelArray2 = strengthLevelArray;
        strengthLevelArray[0] = Empty;
        strengthLevelArray2[1] = Weak;
        strengthLevelArray2[2] = Fair;
        strengthLevelArray2[3] = Good;
        strengthLevelArray2[4] = Strong;
        $VALUES = strengthLevelArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])strengthLevelArray2);
    }
}

