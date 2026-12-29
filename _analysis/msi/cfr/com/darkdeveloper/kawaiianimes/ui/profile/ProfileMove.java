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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileMove;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "Up", "Down", "KawaiiAnimesKMP:composeApp"})
public final class ProfileMove
extends Enum<ProfileMove> {
    public static final /* enum */ ProfileMove Left = new ProfileMove();
    public static final /* enum */ ProfileMove Right = new ProfileMove();
    public static final /* enum */ ProfileMove Up = new ProfileMove();
    public static final /* enum */ ProfileMove Down = new ProfileMove();
    private static final /* synthetic */ ProfileMove[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ProfileMove() {
        void var2_2;
        void var1_1;
    }

    public static ProfileMove[] values() {
        return (ProfileMove[])$VALUES.clone();
    }

    public static ProfileMove valueOf(String value) {
        String string2;
        return Enum.valueOf(ProfileMove.class, string2);
    }

    private static EnumEntries<ProfileMove> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ProfileMove[] $values() {
        ProfileMove[] profileMoveArray = new ProfileMove[4];
        ProfileMove[] profileMoveArray2 = profileMoveArray;
        profileMoveArray[0] = Left;
        profileMoveArray2[1] = Right;
        profileMoveArray2[2] = Up;
        profileMoveArray2[3] = Down;
        return profileMoveArray2;
    }

    static {
        ProfileMove[] profileMoveArray = new ProfileMove[4];
        ProfileMove[] profileMoveArray2 = profileMoveArray;
        profileMoveArray[0] = Left;
        profileMoveArray2[1] = Right;
        profileMoveArray2[2] = Up;
        profileMoveArray2[3] = Down;
        $VALUES = profileMoveArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])profileMoveArray2);
    }
}

