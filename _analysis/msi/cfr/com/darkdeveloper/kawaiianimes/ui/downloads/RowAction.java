/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/RowAction;", "", "<init>", "(Ljava/lang/String;I)V", "Play", "Pause", "Resume", "Retry", "KawaiiAnimesKMP:composeApp"})
public final class RowAction
extends Enum<RowAction> {
    public static final /* enum */ RowAction Play = new RowAction();
    public static final /* enum */ RowAction Pause = new RowAction();
    public static final /* enum */ RowAction Resume = new RowAction();
    public static final /* enum */ RowAction Retry = new RowAction();
    private static final /* synthetic */ RowAction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private RowAction() {
        void var2_2;
        void var1_1;
    }

    public static RowAction[] values() {
        return (RowAction[])$VALUES.clone();
    }

    public static RowAction valueOf(String value) {
        String string2;
        return Enum.valueOf(RowAction.class, string2);
    }

    private static EnumEntries<RowAction> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ RowAction[] $values() {
        RowAction[] rowActionArray = new RowAction[4];
        RowAction[] rowActionArray2 = rowActionArray;
        rowActionArray[0] = Play;
        rowActionArray2[1] = Pause;
        rowActionArray2[2] = Resume;
        rowActionArray2[3] = Retry;
        return rowActionArray2;
    }

    static {
        RowAction[] rowActionArray = new RowAction[4];
        RowAction[] rowActionArray2 = rowActionArray;
        rowActionArray[0] = Play;
        rowActionArray2[1] = Pause;
        rowActionArray2[2] = Resume;
        rowActionArray2[3] = Retry;
        $VALUES = rowActionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])rowActionArray2);
    }
}

