/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/NavigationSurface;", "", "<init>", "(Ljava/lang/String;I)V", "SPLASH", "VIDEO", "KawaiiAnimesKMP:composeApp"})
final class NavigationSurface
extends Enum<NavigationSurface> {
    public static final /* enum */ NavigationSurface SPLASH = new NavigationSurface();
    public static final /* enum */ NavigationSurface VIDEO = new NavigationSurface();
    private static final /* synthetic */ NavigationSurface[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private NavigationSurface() {
        void var2_2;
        void var1_1;
    }

    public static NavigationSurface[] values() {
        return (NavigationSurface[])$VALUES.clone();
    }

    public static NavigationSurface valueOf(String value) {
        String string2;
        return Enum.valueOf(NavigationSurface.class, string2);
    }

    private static EnumEntries<NavigationSurface> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ NavigationSurface[] $values() {
        NavigationSurface[] navigationSurfaceArray = new NavigationSurface[2];
        NavigationSurface[] navigationSurfaceArray2 = navigationSurfaceArray;
        navigationSurfaceArray[0] = SPLASH;
        navigationSurfaceArray2[1] = VIDEO;
        return navigationSurfaceArray2;
    }

    static {
        NavigationSurface[] navigationSurfaceArray = new NavigationSurface[2];
        NavigationSurface[] navigationSurfaceArray2 = navigationSurfaceArray;
        navigationSurfaceArray[0] = SPLASH;
        navigationSurfaceArray2[1] = VIDEO;
        $VALUES = navigationSurfaceArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])navigationSurfaceArray2);
    }
}

