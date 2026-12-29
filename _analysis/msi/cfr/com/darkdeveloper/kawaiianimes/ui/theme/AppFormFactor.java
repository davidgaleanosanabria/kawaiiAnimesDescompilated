/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/theme/AppFormFactor;", "", "<init>", "(Ljava/lang/String;I)V", "PHONE", "TABLET", "TELEVISION", "DESKTOP", "KawaiiAnimesKMP:composeApp"})
public final class AppFormFactor
extends Enum<AppFormFactor> {
    public static final /* enum */ AppFormFactor PHONE = new AppFormFactor();
    public static final /* enum */ AppFormFactor TABLET = new AppFormFactor();
    public static final /* enum */ AppFormFactor TELEVISION = new AppFormFactor();
    public static final /* enum */ AppFormFactor DESKTOP = new AppFormFactor();
    private static final /* synthetic */ AppFormFactor[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AppFormFactor() {
        void var2_2;
        void var1_1;
    }

    public static AppFormFactor[] values() {
        return (AppFormFactor[])$VALUES.clone();
    }

    public static AppFormFactor valueOf(String value) {
        String string2;
        return Enum.valueOf(AppFormFactor.class, string2);
    }

    private static EnumEntries<AppFormFactor> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AppFormFactor[] $values() {
        AppFormFactor[] appFormFactorArray = new AppFormFactor[4];
        AppFormFactor[] appFormFactorArray2 = appFormFactorArray;
        appFormFactorArray[0] = PHONE;
        appFormFactorArray2[1] = TABLET;
        appFormFactorArray2[2] = TELEVISION;
        appFormFactorArray2[3] = DESKTOP;
        return appFormFactorArray2;
    }

    static {
        AppFormFactor[] appFormFactorArray = new AppFormFactor[4];
        AppFormFactor[] appFormFactorArray2 = appFormFactorArray;
        appFormFactorArray[0] = PHONE;
        appFormFactorArray2[1] = TABLET;
        appFormFactorArray2[2] = TELEVISION;
        appFormFactorArray2[3] = DESKTOP;
        $VALUES = appFormFactorArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])appFormFactorArray2);
    }
}

