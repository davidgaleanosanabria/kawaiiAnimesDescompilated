/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxPrePlaybackOverlayContent;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "ERROR", "KawaiiAnimesKMP:composeApp"})
public final class LinuxPrePlaybackOverlayContent
extends Enum<LinuxPrePlaybackOverlayContent> {
    public static final /* enum */ LinuxPrePlaybackOverlayContent LOADING = new LinuxPrePlaybackOverlayContent();
    public static final /* enum */ LinuxPrePlaybackOverlayContent ERROR = new LinuxPrePlaybackOverlayContent();
    private static final /* synthetic */ LinuxPrePlaybackOverlayContent[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private LinuxPrePlaybackOverlayContent() {
        void var2_2;
        void var1_1;
    }

    public static LinuxPrePlaybackOverlayContent[] values() {
        return (LinuxPrePlaybackOverlayContent[])$VALUES.clone();
    }

    public static LinuxPrePlaybackOverlayContent valueOf(String value) {
        String string2;
        return Enum.valueOf(LinuxPrePlaybackOverlayContent.class, string2);
    }

    private static EnumEntries<LinuxPrePlaybackOverlayContent> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LinuxPrePlaybackOverlayContent[] $values() {
        LinuxPrePlaybackOverlayContent[] linuxPrePlaybackOverlayContentArray = new LinuxPrePlaybackOverlayContent[2];
        LinuxPrePlaybackOverlayContent[] linuxPrePlaybackOverlayContentArray2 = linuxPrePlaybackOverlayContentArray;
        linuxPrePlaybackOverlayContentArray[0] = LOADING;
        linuxPrePlaybackOverlayContentArray2[1] = ERROR;
        return linuxPrePlaybackOverlayContentArray2;
    }

    static {
        LinuxPrePlaybackOverlayContent[] linuxPrePlaybackOverlayContentArray = new LinuxPrePlaybackOverlayContent[2];
        LinuxPrePlaybackOverlayContent[] linuxPrePlaybackOverlayContentArray2 = linuxPrePlaybackOverlayContentArray;
        linuxPrePlaybackOverlayContentArray[0] = LOADING;
        linuxPrePlaybackOverlayContentArray2[1] = ERROR;
        $VALUES = linuxPrePlaybackOverlayContentArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])linuxPrePlaybackOverlayContentArray2);
    }
}

