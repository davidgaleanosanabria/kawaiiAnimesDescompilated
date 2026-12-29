/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackPhase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", "LOADED", "SEEKING", "ACTIVE", "ERROR", "KawaiiAnimesKMP:composeApp"})
final class DesktopPlaybackPhase
extends Enum<DesktopPlaybackPhase> {
    public static final /* enum */ DesktopPlaybackPhase IDLE = new DesktopPlaybackPhase();
    public static final /* enum */ DesktopPlaybackPhase PREPARING = new DesktopPlaybackPhase();
    public static final /* enum */ DesktopPlaybackPhase LOADED = new DesktopPlaybackPhase();
    public static final /* enum */ DesktopPlaybackPhase SEEKING = new DesktopPlaybackPhase();
    public static final /* enum */ DesktopPlaybackPhase ACTIVE = new DesktopPlaybackPhase();
    public static final /* enum */ DesktopPlaybackPhase ERROR = new DesktopPlaybackPhase();
    private static final /* synthetic */ DesktopPlaybackPhase[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private DesktopPlaybackPhase() {
        void var2_2;
        void var1_1;
    }

    public static DesktopPlaybackPhase[] values() {
        return (DesktopPlaybackPhase[])$VALUES.clone();
    }

    public static DesktopPlaybackPhase valueOf(String value) {
        String string2;
        return Enum.valueOf(DesktopPlaybackPhase.class, string2);
    }

    private static EnumEntries<DesktopPlaybackPhase> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ DesktopPlaybackPhase[] $values() {
        DesktopPlaybackPhase[] desktopPlaybackPhaseArray = new DesktopPlaybackPhase[6];
        DesktopPlaybackPhase[] desktopPlaybackPhaseArray2 = desktopPlaybackPhaseArray;
        desktopPlaybackPhaseArray[0] = IDLE;
        desktopPlaybackPhaseArray2[1] = PREPARING;
        desktopPlaybackPhaseArray2[2] = LOADED;
        desktopPlaybackPhaseArray2[3] = SEEKING;
        desktopPlaybackPhaseArray2[4] = ACTIVE;
        desktopPlaybackPhaseArray2[5] = ERROR;
        return desktopPlaybackPhaseArray2;
    }

    static {
        DesktopPlaybackPhase[] desktopPlaybackPhaseArray = new DesktopPlaybackPhase[6];
        DesktopPlaybackPhase[] desktopPlaybackPhaseArray2 = desktopPlaybackPhaseArray;
        desktopPlaybackPhaseArray[0] = IDLE;
        desktopPlaybackPhaseArray2[1] = PREPARING;
        desktopPlaybackPhaseArray2[2] = LOADED;
        desktopPlaybackPhaseArray2[3] = SEEKING;
        desktopPlaybackPhaseArray2[4] = ACTIVE;
        desktopPlaybackPhaseArray2[5] = ERROR;
        $VALUES = desktopPlaybackPhaseArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])desktopPlaybackPhaseArray2);
    }
}

