/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.update;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "", "<init>", "(Ljava/lang/String;I)V", "ANDROID", "WINDOWS", "MACOS", "LINUX", "IOS", "KawaiiAnimesKMP:composeApp"})
public final class UpdatePlatform
extends Enum<UpdatePlatform> {
    public static final /* enum */ UpdatePlatform ANDROID = new UpdatePlatform();
    public static final /* enum */ UpdatePlatform WINDOWS = new UpdatePlatform();
    public static final /* enum */ UpdatePlatform MACOS = new UpdatePlatform();
    public static final /* enum */ UpdatePlatform LINUX = new UpdatePlatform();
    public static final /* enum */ UpdatePlatform IOS = new UpdatePlatform();
    private static final /* synthetic */ UpdatePlatform[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private UpdatePlatform() {
        void var2_2;
        void var1_1;
    }

    public static UpdatePlatform[] values() {
        return (UpdatePlatform[])$VALUES.clone();
    }

    public static UpdatePlatform valueOf(String value) {
        String string2;
        return Enum.valueOf(UpdatePlatform.class, string2);
    }

    private static EnumEntries<UpdatePlatform> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ UpdatePlatform[] $values() {
        UpdatePlatform[] updatePlatformArray = new UpdatePlatform[5];
        UpdatePlatform[] updatePlatformArray2 = updatePlatformArray;
        updatePlatformArray[0] = ANDROID;
        updatePlatformArray2[1] = WINDOWS;
        updatePlatformArray2[2] = MACOS;
        updatePlatformArray2[3] = LINUX;
        updatePlatformArray2[4] = IOS;
        return updatePlatformArray2;
    }

    static {
        UpdatePlatform[] updatePlatformArray = new UpdatePlatform[5];
        UpdatePlatform[] updatePlatformArray2 = updatePlatformArray;
        updatePlatformArray[0] = ANDROID;
        updatePlatformArray2[1] = WINDOWS;
        updatePlatformArray2[2] = MACOS;
        updatePlatformArray2[3] = LINUX;
        updatePlatformArray2[4] = IOS;
        $VALUES = updatePlatformArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])updatePlatformArray2);
    }
}

