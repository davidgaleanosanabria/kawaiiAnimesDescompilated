/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "FIT", "FILL", "CROP", "next", "KawaiiAnimesKMP:composeApp"})
public final class VideoScaleMode
extends Enum<VideoScaleMode> {
    private final String label;
    public static final /* enum */ VideoScaleMode FIT = new VideoScaleMode("Ajustar");
    private static /* enum */ VideoScaleMode FILL = new VideoScaleMode("Llenar");
    private static /* enum */ VideoScaleMode CROP = new VideoScaleMode("Recortar");
    private static final /* synthetic */ VideoScaleMode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private VideoScaleMode(String label) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
    }

    public final String getLabel() {
        return this.label;
    }

    /*
     * WARNING - void declaration
     */
    public final VideoScaleMode next() {
        void var1_1;
        EnumEntries values = $ENTRIES;
        return (VideoScaleMode)((Object)values.get((this.ordinal() + 1) % var1_1.size()));
    }

    public static VideoScaleMode[] values() {
        return (VideoScaleMode[])$VALUES.clone();
    }

    public static VideoScaleMode valueOf(String value) {
        String string2;
        return Enum.valueOf(VideoScaleMode.class, string2);
    }

    public static EnumEntries<VideoScaleMode> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ VideoScaleMode[] $values() {
        VideoScaleMode[] videoScaleModeArray = new VideoScaleMode[3];
        VideoScaleMode[] videoScaleModeArray2 = videoScaleModeArray;
        videoScaleModeArray[0] = FIT;
        videoScaleModeArray2[1] = FILL;
        videoScaleModeArray2[2] = CROP;
        return videoScaleModeArray2;
    }

    static {
        VideoScaleMode[] videoScaleModeArray = new VideoScaleMode[3];
        VideoScaleMode[] videoScaleModeArray2 = videoScaleModeArray;
        videoScaleModeArray[0] = FIT;
        videoScaleModeArray2[1] = FILL;
        videoScaleModeArray2[2] = CROP;
        $VALUES = videoScaleModeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])videoScaleModeArray2);
    }
}

