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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceTarget;", "", "<init>", "(Ljava/lang/String;I)V", "Photo", "Frame", "Style", "Palette", "Color", "ToggleThird", "Effect", "Animations", "Reset", "Cancel", "Save", "KawaiiAnimesKMP:composeApp"})
public final class AppearanceTarget
extends Enum<AppearanceTarget> {
    public static final /* enum */ AppearanceTarget Photo = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Frame = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Style = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Palette = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Color = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget ToggleThird = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Effect = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Animations = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Reset = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Cancel = new AppearanceTarget();
    public static final /* enum */ AppearanceTarget Save = new AppearanceTarget();
    private static final /* synthetic */ AppearanceTarget[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AppearanceTarget() {
        void var2_2;
        void var1_1;
    }

    public static AppearanceTarget[] values() {
        return (AppearanceTarget[])$VALUES.clone();
    }

    public static AppearanceTarget valueOf(String value) {
        String string2;
        return Enum.valueOf(AppearanceTarget.class, string2);
    }

    private static EnumEntries<AppearanceTarget> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AppearanceTarget[] $values() {
        AppearanceTarget[] appearanceTargetArray = new AppearanceTarget[11];
        AppearanceTarget[] appearanceTargetArray2 = appearanceTargetArray;
        appearanceTargetArray[0] = Photo;
        appearanceTargetArray2[1] = Frame;
        appearanceTargetArray2[2] = Style;
        appearanceTargetArray2[3] = Palette;
        appearanceTargetArray2[4] = Color;
        appearanceTargetArray2[5] = ToggleThird;
        appearanceTargetArray2[6] = Effect;
        appearanceTargetArray2[7] = Animations;
        appearanceTargetArray2[8] = Reset;
        appearanceTargetArray2[9] = Cancel;
        appearanceTargetArray2[10] = Save;
        return appearanceTargetArray2;
    }

    static {
        AppearanceTarget[] appearanceTargetArray = new AppearanceTarget[11];
        AppearanceTarget[] appearanceTargetArray2 = appearanceTargetArray;
        appearanceTargetArray[0] = Photo;
        appearanceTargetArray2[1] = Frame;
        appearanceTargetArray2[2] = Style;
        appearanceTargetArray2[3] = Palette;
        appearanceTargetArray2[4] = Color;
        appearanceTargetArray2[5] = ToggleThird;
        appearanceTargetArray2[6] = Effect;
        appearanceTargetArray2[7] = Animations;
        appearanceTargetArray2[8] = Reset;
        appearanceTargetArray2[9] = Cancel;
        appearanceTargetArray2[10] = Save;
        $VALUES = appearanceTargetArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])appearanceTargetArray2);
    }
}

