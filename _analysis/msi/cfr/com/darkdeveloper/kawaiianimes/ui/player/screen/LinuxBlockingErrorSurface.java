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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxBlockingErrorSurface;", "", "<init>", "(Ljava/lang/String;I)V", "PRE_PLAYBACK_WINDOW", "MPV_OVERLAY", "KawaiiAnimesKMP:composeApp"})
public final class LinuxBlockingErrorSurface
extends Enum<LinuxBlockingErrorSurface> {
    public static final /* enum */ LinuxBlockingErrorSurface PRE_PLAYBACK_WINDOW = new LinuxBlockingErrorSurface();
    public static final /* enum */ LinuxBlockingErrorSurface MPV_OVERLAY = new LinuxBlockingErrorSurface();
    private static final /* synthetic */ LinuxBlockingErrorSurface[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private LinuxBlockingErrorSurface() {
        void var2_2;
        void var1_1;
    }

    public static LinuxBlockingErrorSurface[] values() {
        return (LinuxBlockingErrorSurface[])$VALUES.clone();
    }

    public static LinuxBlockingErrorSurface valueOf(String value) {
        String string2;
        return Enum.valueOf(LinuxBlockingErrorSurface.class, string2);
    }

    private static EnumEntries<LinuxBlockingErrorSurface> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ LinuxBlockingErrorSurface[] $values() {
        LinuxBlockingErrorSurface[] linuxBlockingErrorSurfaceArray = new LinuxBlockingErrorSurface[2];
        LinuxBlockingErrorSurface[] linuxBlockingErrorSurfaceArray2 = linuxBlockingErrorSurfaceArray;
        linuxBlockingErrorSurfaceArray[0] = PRE_PLAYBACK_WINDOW;
        linuxBlockingErrorSurfaceArray2[1] = MPV_OVERLAY;
        return linuxBlockingErrorSurfaceArray2;
    }

    static {
        LinuxBlockingErrorSurface[] linuxBlockingErrorSurfaceArray = new LinuxBlockingErrorSurface[2];
        LinuxBlockingErrorSurface[] linuxBlockingErrorSurfaceArray2 = linuxBlockingErrorSurfaceArray;
        linuxBlockingErrorSurfaceArray[0] = PRE_PLAYBACK_WINDOW;
        linuxBlockingErrorSurfaceArray2[1] = MPV_OVERLAY;
        $VALUES = linuxBlockingErrorSurfaceArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])linuxBlockingErrorSurfaceArray2);
    }
}

