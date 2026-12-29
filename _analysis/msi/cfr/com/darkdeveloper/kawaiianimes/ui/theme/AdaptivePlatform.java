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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/theme/AdaptivePlatform;", "", "<init>", "(Ljava/lang/String;I)V", "MOBILE", "TELEVISION", "DESKTOP", "KawaiiAnimesKMP:composeApp"})
public final class AdaptivePlatform
extends Enum<AdaptivePlatform> {
    public static final /* enum */ AdaptivePlatform MOBILE = new AdaptivePlatform();
    public static final /* enum */ AdaptivePlatform TELEVISION = new AdaptivePlatform();
    public static final /* enum */ AdaptivePlatform DESKTOP = new AdaptivePlatform();
    private static final /* synthetic */ AdaptivePlatform[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AdaptivePlatform() {
        void var2_2;
        void var1_1;
    }

    public static AdaptivePlatform[] values() {
        return (AdaptivePlatform[])$VALUES.clone();
    }

    public static AdaptivePlatform valueOf(String value) {
        String string2;
        return Enum.valueOf(AdaptivePlatform.class, string2);
    }

    private static EnumEntries<AdaptivePlatform> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AdaptivePlatform[] $values() {
        AdaptivePlatform[] adaptivePlatformArray = new AdaptivePlatform[3];
        AdaptivePlatform[] adaptivePlatformArray2 = adaptivePlatformArray;
        adaptivePlatformArray[0] = MOBILE;
        adaptivePlatformArray2[1] = TELEVISION;
        adaptivePlatformArray2[2] = DESKTOP;
        return adaptivePlatformArray2;
    }

    static {
        AdaptivePlatform[] adaptivePlatformArray = new AdaptivePlatform[3];
        AdaptivePlatform[] adaptivePlatformArray2 = adaptivePlatformArray;
        adaptivePlatformArray[0] = MOBILE;
        adaptivePlatformArray2[1] = TELEVISION;
        adaptivePlatformArray2[2] = DESKTOP;
        $VALUES = adaptivePlatformArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])adaptivePlatformArray2);
    }
}

