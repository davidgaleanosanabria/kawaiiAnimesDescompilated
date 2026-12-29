/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\fH\u00c6\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010%\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010&\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "", "id", "", "name", "", "email", "avatar", "isPremium", "pointKawaii", "lastAdAt", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getEmail", "getAvatar", "getPointKawaii", "getLastAdAt", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class User {
    private final int id;
    private final String name;
    private final String email;
    private final String avatar;
    private final int isPremium;
    private final int pointKawaii;
    private final String lastAdAt;
    private final ProfileAppearance appearance;
    @JvmField
    public static final int $stable = ProfileAppearance.$stable;

    /*
     * WARNING - void declaration
     */
    public User(int id, String name, String email, String avatar, int isPremium2, int pointKawaii, String lastAdAt, ProfileAppearance appearance) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        this.id = var1_1;
        this.name = var2_2;
        this.email = var3_3;
        this.avatar = avatar;
        this.isPremium = isPremium2;
        this.pointKawaii = pointKawaii;
        this.lastAdAt = lastAdAt;
        this.appearance = appearance;
    }

    private /* synthetic */ User(int n, String string2, String string3, String string4, int n2, int n3, String string5, ProfileAppearance profileAppearance, int n4) {
        if ((n4 & 8) != 0) {
            string4 = null;
        }
        if ((n4 & 0x10) != 0) {
            n2 = 0;
        }
        if ((n4 & 0x20) != 0) {
            n3 = 0;
        }
        if ((n4 & 0x40) != 0) {
            string5 = null;
        }
        if ((n4 & 0x80) != 0) {
            profileAppearance = new ProfileAppearance(null, null, null, null, false, 31);
        }
        this(n, string2, string3, string4, n2, n3, string5, profileAppearance);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final int isPremium() {
        return this.isPremium;
    }

    public final int getPointKawaii() {
        return this.pointKawaii;
    }

    public final String getLastAdAt() {
        return this.lastAdAt;
    }

    public final ProfileAppearance getAppearance() {
        return this.appearance;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.email;
    }

    private String component4() {
        return this.avatar;
    }

    private int component5() {
        return this.isPremium;
    }

    private int component6() {
        return this.pointKawaii;
    }

    private String component7() {
        return this.lastAdAt;
    }

    private ProfileAppearance component8() {
        return this.appearance;
    }

    /*
     * WARNING - void declaration
     */
    private static User copy(int id, String name, String email, String avatar, int isPremium2, int pointKawaii, String lastAdAt, ProfileAppearance appearance) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)appearance, (String)"appearance");
        return new User(n, (String)var1_1, (String)var2_2, (String)var3_3, isPremium2, pointKawaii, lastAdAt, appearance);
    }

    public static /* synthetic */ User copy$default$5a04726d(User user, int n, String string2, String string3, String string4, int n2, int n3, String object, ProfileAppearance profileAppearance, int n4) {
        if ((n4 & 1) != 0) {
            n = user.id;
        }
        if ((n4 & 2) != 0) {
            string2 = user.name;
        }
        if ((n4 & 4) != 0) {
            string3 = user.email;
        }
        if ((n4 & 8) != 0) {
            string4 = user.avatar;
        }
        if ((n4 & 0x10) != 0) {
            n2 = user.isPremium;
        }
        if ((n4 & 0x20) != 0) {
            n3 = user.pointKawaii;
        }
        if ((n4 & 0x40) != 0) {
            object = user.lastAdAt;
        }
        if ((n4 & 0x80) != 0) {
            profileAppearance = user.appearance;
        }
        String string5 = string2;
        String string6 = string3;
        int n5 = n2;
        String string7 = object;
        object = profileAppearance;
        String string8 = string7;
        n2 = n3;
        int n6 = n5;
        string3 = string4;
        string2 = string6;
        String string9 = string5;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string9, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"email");
        Intrinsics.checkNotNullParameter((Object)object, (String)"appearance");
        return new User(n7, string9, string2, string3, n6, n2, string8, (ProfileAppearance)object);
    }

    public final String toString() {
        return "User(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", avatar=" + this.avatar + ", isPremium=" + this.isPremium + ", pointKawaii=" + this.pointKawaii + ", lastAdAt=" + this.lastAdAt + ", appearance=" + this.appearance + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.email.hashCode();
        n = n * 31 + (this.avatar == null ? 0 : this.avatar.hashCode());
        n = n * 31 + Integer.hashCode(this.isPremium);
        n = n * 31 + Integer.hashCode(this.pointKawaii);
        n = n * 31 + (this.lastAdAt == null ? 0 : this.lastAdAt.hashCode());
        n = n * 31 + this.appearance.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        User user;
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        user = user;
        if (this.id != user.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)user.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)user.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.avatar, (Object)user.avatar)) {
            return false;
        }
        if (this.isPremium != user.isPremium) {
            return false;
        }
        if (this.pointKawaii != user.pointKawaii) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastAdAt, (Object)user.lastAdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.appearance, (Object)user.appearance);
    }
}

