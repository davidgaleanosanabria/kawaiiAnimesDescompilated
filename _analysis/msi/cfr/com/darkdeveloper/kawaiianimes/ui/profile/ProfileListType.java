/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "FAVORITES", "WATCHING", "COMPLETED", "WATCH_LATER", "KawaiiAnimesKMP:composeApp"})
public final class ProfileListType
extends Enum<ProfileListType> {
    private final String title;
    public static final /* enum */ ProfileListType FAVORITES = new ProfileListType("Favoritos");
    public static final /* enum */ ProfileListType WATCHING = new ProfileListType("Viendo");
    public static final /* enum */ ProfileListType COMPLETED = new ProfileListType("Terminados");
    public static final /* enum */ ProfileListType WATCH_LATER = new ProfileListType("Ver Despu\u00e9s");
    private static final /* synthetic */ ProfileListType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ProfileListType(String title) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.title = var3_3;
    }

    public final String getTitle() {
        return this.title;
    }

    public static ProfileListType[] values() {
        return (ProfileListType[])$VALUES.clone();
    }

    public static ProfileListType valueOf(String value) {
        String string2;
        return Enum.valueOf(ProfileListType.class, string2);
    }

    public static EnumEntries<ProfileListType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ProfileListType[] $values() {
        ProfileListType[] profileListTypeArray = new ProfileListType[4];
        ProfileListType[] profileListTypeArray2 = profileListTypeArray;
        profileListTypeArray[0] = FAVORITES;
        profileListTypeArray2[1] = WATCHING;
        profileListTypeArray2[2] = COMPLETED;
        profileListTypeArray2[3] = WATCH_LATER;
        return profileListTypeArray2;
    }

    static {
        ProfileListType[] profileListTypeArray = new ProfileListType[4];
        ProfileListType[] profileListTypeArray2 = profileListTypeArray;
        profileListTypeArray[0] = FAVORITES;
        profileListTypeArray2[1] = WATCHING;
        profileListTypeArray2[2] = COMPLETED;
        profileListTypeArray2[3] = WATCH_LATER;
        $VALUES = profileListTypeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])profileListTypeArray2);
    }
}

