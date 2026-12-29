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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/ControlMenu;", "", "<init>", "(Ljava/lang/String;I)V", "SPEED", "ANIME_4K", "KawaiiAnimesKMP:composeApp"})
final class ControlMenu
extends Enum<ControlMenu> {
    public static final /* enum */ ControlMenu SPEED = new ControlMenu();
    public static final /* enum */ ControlMenu ANIME_4K = new ControlMenu();
    private static final /* synthetic */ ControlMenu[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ControlMenu() {
        void var2_2;
        void var1_1;
    }

    public static ControlMenu[] values() {
        return (ControlMenu[])$VALUES.clone();
    }

    public static ControlMenu valueOf(String value) {
        String string2;
        return Enum.valueOf(ControlMenu.class, string2);
    }

    private static EnumEntries<ControlMenu> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ControlMenu[] $values() {
        ControlMenu[] controlMenuArray = new ControlMenu[2];
        ControlMenu[] controlMenuArray2 = controlMenuArray;
        controlMenuArray[0] = SPEED;
        controlMenuArray2[1] = ANIME_4K;
        return controlMenuArray2;
    }

    static {
        ControlMenu[] controlMenuArray = new ControlMenu[2];
        ControlMenu[] controlMenuArray2 = controlMenuArray;
        controlMenuArray[0] = SPEED;
        controlMenuArray2[1] = ANIME_4K;
        $VALUES = controlMenuArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])controlMenuArray2);
    }
}

