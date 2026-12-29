/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Splash", "Home", "Profile", "KawaiiAnimesKMP:composeApp"})
public final class ChristmasSnowStyle
extends Enum<ChristmasSnowStyle> {
    public static final /* enum */ ChristmasSnowStyle Splash = new ChristmasSnowStyle();
    public static final /* enum */ ChristmasSnowStyle Home = new ChristmasSnowStyle();
    public static final /* enum */ ChristmasSnowStyle Profile = new ChristmasSnowStyle();
    private static final /* synthetic */ ChristmasSnowStyle[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ChristmasSnowStyle() {
        void var2_2;
        void var1_1;
    }

    public static ChristmasSnowStyle[] values() {
        return (ChristmasSnowStyle[])$VALUES.clone();
    }

    public static ChristmasSnowStyle valueOf(String value) {
        String string2;
        return Enum.valueOf(ChristmasSnowStyle.class, string2);
    }

    private static EnumEntries<ChristmasSnowStyle> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ChristmasSnowStyle[] $values() {
        ChristmasSnowStyle[] christmasSnowStyleArray = new ChristmasSnowStyle[3];
        ChristmasSnowStyle[] christmasSnowStyleArray2 = christmasSnowStyleArray;
        christmasSnowStyleArray[0] = Splash;
        christmasSnowStyleArray2[1] = Home;
        christmasSnowStyleArray2[2] = Profile;
        return christmasSnowStyleArray2;
    }

    static {
        ChristmasSnowStyle[] christmasSnowStyleArray = new ChristmasSnowStyle[3];
        ChristmasSnowStyle[] christmasSnowStyleArray2 = christmasSnowStyleArray;
        christmasSnowStyleArray[0] = Splash;
        christmasSnowStyleArray2[1] = Home;
        christmasSnowStyleArray2[2] = Profile;
        $VALUES = christmasSnowStyleArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])christmasSnowStyleArray2);
    }
}

