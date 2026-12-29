/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "", "<init>", "(Ljava/lang/String;I)V", "Photo", "Frames", "Controls", "Footer", "KawaiiAnimesKMP:composeApp"})
public final class AppearanceZone
extends Enum<AppearanceZone> {
    public static final /* enum */ AppearanceZone Photo = new AppearanceZone();
    public static final /* enum */ AppearanceZone Frames = new AppearanceZone();
    public static final /* enum */ AppearanceZone Controls = new AppearanceZone();
    public static final /* enum */ AppearanceZone Footer = new AppearanceZone();
    private static final /* synthetic */ AppearanceZone[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AppearanceZone() {
        void var2_2;
        void var1_1;
    }

    public static AppearanceZone[] values() {
        return (AppearanceZone[])$VALUES.clone();
    }

    public static AppearanceZone valueOf(String value) {
        String string2;
        return Enum.valueOf(AppearanceZone.class, string2);
    }

    private static EnumEntries<AppearanceZone> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AppearanceZone[] $values() {
        AppearanceZone[] appearanceZoneArray = new AppearanceZone[4];
        AppearanceZone[] appearanceZoneArray2 = appearanceZoneArray;
        appearanceZoneArray[0] = Photo;
        appearanceZoneArray2[1] = Frames;
        appearanceZoneArray2[2] = Controls;
        appearanceZoneArray2[3] = Footer;
        return appearanceZoneArray2;
    }

    static {
        AppearanceZone[] appearanceZoneArray = new AppearanceZone[4];
        AppearanceZone[] appearanceZoneArray2 = appearanceZoneArray;
        appearanceZoneArray[0] = Photo;
        appearanceZoneArray2[1] = Frames;
        appearanceZoneArray2[2] = Controls;
        appearanceZoneArray2[3] = Footer;
        $VALUES = appearanceZoneArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])appearanceZoneArray2);
    }
}

