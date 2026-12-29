/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/OverlayPhase;", "", "<init>", "(Ljava/lang/String;I)V", "Running", "Success", "Failure", "KawaiiAnimesKMP:composeApp"})
final class OverlayPhase
extends Enum<OverlayPhase> {
    public static final /* enum */ OverlayPhase Running = new OverlayPhase();
    public static final /* enum */ OverlayPhase Success = new OverlayPhase();
    public static final /* enum */ OverlayPhase Failure = new OverlayPhase();
    private static final /* synthetic */ OverlayPhase[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private OverlayPhase() {
        void var2_2;
        void var1_1;
    }

    public static OverlayPhase[] values() {
        return (OverlayPhase[])$VALUES.clone();
    }

    public static OverlayPhase valueOf(String value) {
        String string2;
        return Enum.valueOf(OverlayPhase.class, string2);
    }

    private static EnumEntries<OverlayPhase> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ OverlayPhase[] $values() {
        OverlayPhase[] overlayPhaseArray = new OverlayPhase[3];
        OverlayPhase[] overlayPhaseArray2 = overlayPhaseArray;
        overlayPhaseArray[0] = Running;
        overlayPhaseArray2[1] = Success;
        overlayPhaseArray2[2] = Failure;
        return overlayPhaseArray2;
    }

    static {
        OverlayPhase[] overlayPhaseArray = new OverlayPhase[3];
        OverlayPhase[] overlayPhaseArray2 = overlayPhaseArray;
        overlayPhaseArray[0] = Running;
        overlayPhaseArray2[1] = Success;
        overlayPhaseArray2[2] = Failure;
        $VALUES = overlayPhaseArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])overlayPhaseArray2);
    }
}

