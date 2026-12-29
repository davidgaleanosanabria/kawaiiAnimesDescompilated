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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "", "<init>", "(Ljava/lang/String;I)V", "BRIGHTNESS", "VOLUME", "KawaiiAnimesKMP:composeApp"})
public final class PlayerVerticalGesture
extends Enum<PlayerVerticalGesture> {
    public static final /* enum */ PlayerVerticalGesture BRIGHTNESS = new PlayerVerticalGesture();
    public static final /* enum */ PlayerVerticalGesture VOLUME = new PlayerVerticalGesture();
    private static final /* synthetic */ PlayerVerticalGesture[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private PlayerVerticalGesture() {
        void var2_2;
        void var1_1;
    }

    public static PlayerVerticalGesture[] values() {
        return (PlayerVerticalGesture[])$VALUES.clone();
    }

    public static PlayerVerticalGesture valueOf(String value) {
        String string2;
        return Enum.valueOf(PlayerVerticalGesture.class, string2);
    }

    private static EnumEntries<PlayerVerticalGesture> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ PlayerVerticalGesture[] $values() {
        PlayerVerticalGesture[] playerVerticalGestureArray = new PlayerVerticalGesture[2];
        PlayerVerticalGesture[] playerVerticalGestureArray2 = playerVerticalGestureArray;
        playerVerticalGestureArray[0] = BRIGHTNESS;
        playerVerticalGestureArray2[1] = VOLUME;
        return playerVerticalGestureArray2;
    }

    static {
        PlayerVerticalGesture[] playerVerticalGestureArray = new PlayerVerticalGesture[2];
        PlayerVerticalGesture[] playerVerticalGestureArray2 = playerVerticalGestureArray;
        playerVerticalGestureArray[0] = BRIGHTNESS;
        playerVerticalGestureArray2[1] = VOLUME;
        $VALUES = playerVerticalGestureArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])playerVerticalGestureArray2);
    }
}

