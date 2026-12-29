package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/User.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "", "id", "", "name", "", "email", "avatar", "isPremium", "pointKawaii", "lastAdAt", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getEmail", "getAvatar", "getPointKawaii", "getLastAdAt", "getAppearance", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class User {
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

    private static User copy(int id, String name, String email, String avatar, int isPremium, int pointKawaii, String lastAdAt, ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        return new User(id, name, email, avatar, isPremium, pointKawaii, lastAdAt, appearance);
    }

    public final String toString() {
        return "User(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", avatar=" + this.avatar + ", isPremium=" + this.isPremium + ", pointKawaii=" + this.pointKawaii + ", lastAdAt=" + this.lastAdAt + ", appearance=" + this.appearance + ")";
    }

    public final int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.email.hashCode()) * 31) + (this.avatar == null ? 0 : this.avatar.hashCode())) * 31) + Integer.hashCode(this.isPremium)) * 31) + Integer.hashCode(this.pointKawaii)) * 31) + (this.lastAdAt == null ? 0 : this.lastAdAt.hashCode())) * 31) + this.appearance.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return this.id == user.id && Intrinsics.areEqual(this.name, user.name) && Intrinsics.areEqual(this.email, user.email) && Intrinsics.areEqual(this.avatar, user.avatar) && this.isPremium == user.isPremium && this.pointKawaii == user.pointKawaii && Intrinsics.areEqual(this.lastAdAt, user.lastAdAt) && Intrinsics.areEqual(this.appearance, user.appearance);
    }

    public User(int id, String name, String email, String avatar, int isPremium, int pointKawaii, String lastAdAt, ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        this.id = id;
        this.name = name;
        this.email = email;
        this.avatar = avatar;
        this.isPremium = isPremium;
        this.pointKawaii = pointKawaii;
        this.lastAdAt = lastAdAt;
        this.appearance = appearance;
    }

    private /* synthetic */ User(int i, String str, String str2, String str3, int i2, int i3, String str4, ProfileAppearance profileAppearance, int i4) {
        this(i, str, str2, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31) : profileAppearance);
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

    public static /* synthetic */ User copy$default$5a04726d(User user, int i, String str, String str2, String str3, int i2, int i3, String str4, ProfileAppearance profileAppearance, int i4) {
        if ((i4 & 1) != 0) {
            i = user.id;
        }
        if ((i4 & 2) != 0) {
            str = user.name;
        }
        if ((i4 & 4) != 0) {
            str2 = user.email;
        }
        if ((i4 & 8) != 0) {
            str3 = user.avatar;
        }
        if ((i4 & 16) != 0) {
            i2 = user.isPremium;
        }
        if ((i4 & 32) != 0) {
            i3 = user.pointKawaii;
        }
        if ((i4 & 64) != 0) {
            str4 = user.lastAdAt;
        }
        if ((i4 & 128) != 0) {
            profileAppearance = user.appearance;
        }
        String str5 = str;
        String str6 = str2;
        ProfileAppearance profileAppearance2 = profileAppearance;
        Intrinsics.checkNotNullParameter(str5, "name");
        Intrinsics.checkNotNullParameter(str6, "email");
        Intrinsics.checkNotNullParameter(profileAppearance2, "appearance");
        return new User(i, str5, str6, str3, i2, i3, str4, profileAppearance2);
    }
}
